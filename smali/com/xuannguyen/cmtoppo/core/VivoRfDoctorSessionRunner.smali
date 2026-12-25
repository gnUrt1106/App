###### Class com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner (com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner)
.class public final Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final HEARTBEATS:Ljava/util/List;

.field public static final RAW_LIVE_LOG_JARGON_RE:Lkotlin/text/Regex;


# instance fields
.field public clockMs:Lkotlin/jvm/functions/Function0;

.field public sleepMs:Lkotlin/jvm/functions/Function2;


# direct methods
.method static constructor <clinit>()V
    .registers 3

    .line 1
    const-string v0, "AI \u0111ang t\u00ednh to\u00e1n c\u1ea5u h\u00ecnh b\u0103ng t\u1ea7n 4G/5G t\u1ed1i \u01b0u cho v\u00f9ng s\u00f3ng hi\u1ec7n t\u1ea1i..."

    .line 2
    .line 3
    const-string v1, "Qu\u00e1 tr\u00ecnh ph\u00e2n t\u00edch AI chuy\u00ean s\u00e2u \u0111ang ti\u1ebfp t\u1ee5c \u2014 vui l\u00f2ng gi\u1eef m\u00e0n h\u00ecnh s\u00e1ng..."

    .line 4
    .line 5
    const-string v2, "Chuy\u00ean gia AI \u0111ang \u0111\u1ed1i chi\u1ebfu \u0111\u1ed9 \u1ed5n \u0111\u1ecbnh t\u00edn hi\u1ec7u thu ph\u00e1t 2 SIM tr\u00ean m\u00e1y..."

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->HEARTBEATS:Ljava/util/List;

    .line 16
    .line 17
    new-instance v0, Lkotlin/text/Regex;

    .line 18
    .line 19
    const-string v1, "\\b(?:-?\\d+(?:\\.\\d+)?\\s*dBm|\\d+(?:\\.\\d+)?\\s*Mbps|\\d+(?:\\.\\d+)?%\\s*m\u1ea5t g\u00f3i|4x4\\s*MIMO|RF139|MTU(?:\\s*\\d+\\s*B)?|RSRP(?:/SINR)?|SINR|FBRX|MIPI|ML1A|ML1B|ML6B|NT00|AA01|EL8L|EPBSEH|E5GOPT|ETXANT|ERAT|0x[0-9a-f]{4}|mml1_utas(?:\\.c(?::\\d+)?)?|ASSERT|CCCI|MIPC|CALIBRAT)\\b"

    .line 20
    .line 21
    sget-object v2, Lkotlin/text/RegexOption;->IGNORE_CASE:Lkotlin/text/RegexOption;

    .line 22
    .line 23
    invoke-direct {v0, v1, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;Lkotlin/text/RegexOption;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->RAW_LIVE_LOG_JARGON_RE:Lkotlin/text/Regex;

    .line 27
    .line 28
    return-void
.end method

.method public static final runInlineOptimization$restoreBaselineJobMarkers(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V
    .registers 8

    .line 1
    const-string v0, "worker.first-failure"

    .line 2
    .line 3
    const-string v1, "vivo.rf_upgrade.failed"

    .line 4
    .line 5
    const-string v2, "worker.failure"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_2c

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/lang/String;

    .line 30
    .line 31
    :try_start_1e
    new-instance v2, Ljava/io/File;

    .line 32
    .line 33
    invoke-direct {v2, p4, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/io/File;->delete()Z
    :try_end_26
    .catchall {:try_start_1e .. :try_end_26} :catchall_27

    .line 37
    .line 38
    .line 39
    goto :goto_12

    .line 40
    :catchall_27
    move-exception v1

    .line 41
    invoke-static {v1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 42
    .line 43
    .line 44
    goto :goto_12

    .line 45
    :cond_2c
    if-eqz p0, :cond_46

    .line 46
    .line 47
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_35

    .line 52
    .line 53
    goto :goto_46

    .line 54
    :cond_35
    :try_start_35
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 55
    .line 56
    new-instance v0, Ljava/io/File;

    .line 57
    .line 58
    const-string v1, "vivo.rf_upgrade.ok"

    .line 59
    .line 60
    invoke-direct {v0, p4, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_41
    .catchall {:try_start_35 .. :try_end_41} :catchall_42

    .line 64
    .line 65
    .line 66
    goto :goto_46

    .line 67
    :catchall_42
    move-exception p0

    .line 68
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 69
    .line 70
    .line 71
    :cond_46
    :goto_46
    if-eqz p1, :cond_60

    .line 72
    .line 73
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-eqz p0, :cond_4f

    .line 78
    .line 79
    goto :goto_60

    .line 80
    :cond_4f
    :try_start_4f
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 81
    .line 82
    new-instance p0, Ljava/io/File;

    .line 83
    .line 84
    const-string v0, "done"

    .line 85
    .line 86
    invoke-direct {p0, p4, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_5b
    .catchall {:try_start_4f .. :try_end_5b} :catchall_5c

    .line 90
    .line 91
    .line 92
    goto :goto_60

    .line 93
    :catchall_5c
    move-exception p0

    .line 94
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 95
    .line 96
    .line 97
    :cond_60
    :goto_60
    if-eqz p2, :cond_7a

    .line 98
    .line 99
    invoke-static {p2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_69

    .line 104
    .line 105
    goto :goto_7a

    .line 106
    :cond_69
    :try_start_69
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 107
    .line 108
    new-instance p0, Ljava/io/File;

    .line 109
    .line 110
    const-string p1, "status.json"

    .line 111
    .line 112
    invoke-direct {p0, p4, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-static {p0, p2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_75
    .catchall {:try_start_69 .. :try_end_75} :catchall_76

    .line 116
    .line 117
    .line 118
    goto :goto_7a

    .line 119
    :catchall_76
    move-exception p0

    .line 120
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 121
    .line 122
    .line 123
    :cond_7a
    :goto_7a
    if-eqz p3, :cond_94

    .line 124
    .line 125
    invoke-static {p3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-eqz p0, :cond_83

    .line 130
    .line 131
    goto :goto_94

    .line 132
    :cond_83
    :try_start_83
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 133
    .line 134
    new-instance p0, Ljava/io/File;

    .line 135
    .line 136
    const-string p1, "engine.step"

    .line 137
    .line 138
    invoke-direct {p0, p4, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-static {p0, p3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_8f
    .catchall {:try_start_83 .. :try_end_8f} :catchall_90

    .line 142
    .line 143
    .line 144
    goto :goto_94

    .line 145
    :catchall_90
    move-exception p0

    .line 146
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 147
    .line 148
    .line 149
    :cond_94
    :goto_94
    return-void
.end method


# virtual methods
.method public final runInlineOptimization(Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 222

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->sleepMs:Lkotlin/jvm/functions/Function2;

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->clockMs:Lkotlin/jvm/functions/Function0;

    const-string v10, "\u0110\u00e3 k\u1ebft n\u1ed1i chuy\u00ean gia AI (m\u00e3 "

    const-string v4, "\u2713 \u0110\u00e3 thu th\u1eadp xong h\u1ed3 s\u01a1 s\u00f3ng th\u1ef1c t\u1ebf ("

    instance-of v5, v3, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;

    if-eqz v5, :cond_24

    move-object v5, v3

    check-cast v5, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;

    iget v6, v5, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    const/high16 v7, -0x80000000

    and-int v11, v6, v7

    if-eqz v11, :cond_24

    sub-int/2addr v6, v7

    iput v6, v5, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    :goto_22
    move-object v11, v5

    goto :goto_2a

    :cond_24
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;

    invoke-direct {v5, v0, v3}, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;-><init>(Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    goto :goto_22

    :goto_2a
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->result:Ljava/lang/Object;

    .line 1
    sget-object v12, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 2
    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    const-string v13, "general_optimize"

    const-string v14, "vivo-rf-probe-results.json"

    const-string v15, "ROLLED_BACK"

    const-wide/16 v16, 0xbb8

    const-string v5, "{"

    const-string v6, "vivo-rf-recipe-verify.json"

    const-string v7, "round"

    move-object/from16 v18, v9

    const-string v9, "\u2713 B\u1ea1n \u0111\u00e3 x\u00e1c nh\u1eadn s\u00f3ng & cu\u1ed9c g\u1ecdi \u1ed5n \u0111\u1ecbnh \u2014 \u0111ang l\u01b0u c\u1ea5u h\u00ecnh t\u1ed1i \u01b0u v\u00e0 d\u1ecdn t\u1ec7p t\u1ea1m b\u1ea3o v\u1ec7 Play Integrity..."

    const/16 v19, 0x5e

    move-object/from16 p0, v13

    const-string v13, "VERIFIED_PASS"

    move-object/from16 p3, v14

    const-string v14, "status"

    move-object/from16 v20, v15

    const-string v15, "ok"

    move-object/from16 v21, v9

    const-string v9, "user"

    move-object/from16 v22, v13

    const-string v13, ": "

    const-wide/32 v23, 0xdbba0

    const-wide/16 v25, 0xfa

    move-object/from16 v27, v14

    const-string v14, "ul_kbps"

    move-object/from16 v28, v15

    const-string v15, "dl_kbps"

    move-object/from16 v29, v9

    const-string v9, "tcp_speed"

    move-object/from16 v30, v13

    const-string v13, "verify_ok"

    move-object/from16 v32, v8

    const-string v8, "AWAITING_USER_VERIFY"

    move-object/from16 v33, v14

    const-string v14, "K\u1ebft lu\u1eadn AI: "

    const-wide/16 v36, 0x1f4

    move-object/from16 v38, v14

    const-string v14, "rsrp"

    move-object/from16 v40, v15

    const-wide/16 v42, 0x3e8

    const/16 v44, 0x6

    move-object/from16 v45, v14

    const-string v46, ""

    const/16 v49, 0x0

    const/16 v50, 0x1

    const/4 v15, 0x0

    packed-switch v3, :pswitch_data_38a2

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    return-object v15

    :pswitch_93
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move v4, v1

    move v10, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 p1, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v53, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v55, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move/from16 v57, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v58, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v59, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v60, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v61, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v62, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v63, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v64, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v65, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_f5
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_f8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f5 .. :try_end_f8} :catch_162
    .catch Ljava/lang/Exception; {:try_start_f5 .. :try_end_f8} :catch_151
    .catchall {:try_start_f5 .. :try_end_f8} :catchall_14c

    move-object/from16 v39, v2

    move-object v2, v1

    move-object/from16 v1, v39

    move-object/from16 v81, v6

    move-object/from16 v77, v7

    move-object/from16 v78, v9

    move/from16 v101, v10

    move-object/from16 v75, v13

    move-wide/from16 v99, v14

    move-object/from16 v52, v33

    move-object/from16 v102, v45

    move-wide/from16 v96, v53

    move-object/from16 v10, v58

    move-object/from16 v53, v59

    move-object/from16 v98, v61

    move-object/from16 v15, v62

    move-object/from16 v7, v64

    move-object/from16 v6, v65

    move-object/from16 v95, v66

    move-object/from16 v82, v67

    move-object/from16 v94, v68

    move-object/from16 v93, v69

    move-object/from16 v64, v70

    move-object/from16 v65, v71

    const/16 v39, 0x4

    move v13, v3

    move-object/from16 v61, v5

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v68, v38

    move-object/from16 v62, v40

    move-wide/from16 v66, v55

    move-object/from16 v28, v72

    move-object/from16 v3, v74

    move-object/from16 v40, p3

    move v5, v4

    move-object/from16 v72, v60

    move-object/from16 v4, v73

    move-object/from16 v73, v8

    move-object v8, v12

    move-object/from16 v12, v32

    move/from16 v60, v57

    move-wide/from16 v56, p1

    goto/16 :goto_373b

    :catchall_14c
    move-exception v0

    move-object/from16 v3, v74

    goto/16 :goto_3875

    :catch_151
    move-exception v0

    move-object/from16 v8, v68

    move-object/from16 v14, v69

    move-object/from16 v9, v70

    move-object/from16 v1, v71

    move-object/from16 v28, v72

    move-object/from16 v15, v73

    move-object/from16 v3, v74

    goto/16 :goto_3812

    :catch_162
    move-exception v0

    move-object/from16 v3, v74

    goto/16 :goto_3874

    :pswitch_167
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move v4, v1

    move v10, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v53, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v55, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v57, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move/from16 v59, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v60, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v61, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v62, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v63, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v64, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v65, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 p1, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 p2, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_1cd
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_1d0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1cd .. :try_end_1d0} :catch_22f
    .catch Ljava/lang/Exception; {:try_start_1cd .. :try_end_1d0} :catch_21e
    .catchall {:try_start_1cd .. :try_end_1d0} :catchall_219

    move-object/from16 v76, v6

    move-object/from16 v77, v7

    move-object/from16 v78, v9

    move/from16 v101, v10

    move-object/from16 v75, v13

    move-wide/from16 v99, v14

    move-object/from16 v102, v45

    move-wide/from16 v96, v55

    move-object/from16 v10, v60

    move-object/from16 v98, v63

    move-object/from16 v15, v64

    move-object/from16 v7, v66

    move-object/from16 v6, v67

    move-object/from16 v95, v68

    move-object/from16 v63, v69

    move-object/from16 v94, v70

    move-object/from16 v93, v71

    move-object/from16 v64, v72

    move-object/from16 v0, v73

    move-object v14, v1

    move-object v1, v2

    move/from16 v68, v3

    move-object/from16 v73, v8

    move-object/from16 v67, v11

    move-object/from16 v2, v32

    move/from16 v60, v59

    move-object/from16 v72, v62

    move-object/from16 v62, v65

    move-object/from16 v3, p2

    move-object/from16 v59, v27

    move-object/from16 v27, v28

    move-wide/from16 v65, v57

    move-wide/from16 v56, v53

    move-object/from16 v53, v61

    move-object/from16 v61, v5

    move v5, v4

    move-object/from16 v4, p1

    goto/16 :goto_1ee2

    :catchall_219
    move-exception v0

    move-object/from16 v3, p2

    goto/16 :goto_3875

    :catch_21e
    move-exception v0

    move-object/from16 v15, p1

    move-object/from16 v3, p2

    move-object/from16 v8, v70

    move-object/from16 v14, v71

    move-object/from16 v9, v72

    move-object/from16 v1, v73

    move-object/from16 v28, v74

    goto/16 :goto_3812

    :catch_22f
    move-exception v0

    move-object/from16 v3, p2

    goto/16 :goto_3874

    :pswitch_234
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$8:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$7:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$6:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$9:J

    move v4, v1

    move v10, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$8:J

    move-wide/from16 v53, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$7:J

    move-wide/from16 v55, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I

    move/from16 v57, v1

    move/from16 v58, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    move-wide/from16 v59, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    move-wide/from16 v61, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J

    move-wide/from16 v63, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v65, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    move/from16 v66, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v68, v1

    move/from16 v67, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v69, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v71, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    move/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 p1, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 p2, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v77, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v78, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v79, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v80, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v81, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v82, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v83, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v84, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v85, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v86, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v87, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v88, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v89, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v90, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_2ca
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_2cd
    .catchall {:try_start_2ca .. :try_end_2cd} :catchall_322

    move/from16 v118, v3

    move-object/from16 v102, v45

    move-wide/from16 v92, v63

    move/from16 v3, v68

    move-wide/from16 v94, v71

    move-object/from16 v71, v75

    move-object/from16 v64, v76

    move-object/from16 v45, v85

    move-object/from16 v63, v88

    move-object/from16 v72, p2

    move-object/from16 v76, v6

    move/from16 v68, v10

    move-object/from16 v75, v13

    move/from16 v10, v73

    move-object v6, v2

    move-object/from16 v73, v8

    move-object/from16 v2, p1

    move-object/from16 v214, v7

    move-object v7, v1

    move-object v1, v12

    move-wide/from16 v12, v69

    move-object/from16 v69, v11

    move/from16 v11, v58

    move-wide/from16 v215, v61

    move-object/from16 v61, v5

    move/from16 v5, v66

    move-object/from16 v62, v82

    move-object/from16 v82, v84

    move-object/from16 v66, v89

    move/from16 v84, v65

    move-object/from16 v65, v78

    move-object/from16 v78, v9

    move-wide/from16 v8, v55

    move-wide/from16 v55, v215

    move-object/from16 v215, v77

    move-object/from16 v77, v214

    move-wide/from16 v216, v14

    move/from16 v14, v57

    move-wide/from16 v57, v53

    move-object/from16 v15, v215

    move-object/from16 v53, v86

    move-object/from16 v54, v87

    move-wide/from16 v85, v216

    goto/16 :goto_1af7

    :catchall_322
    move-exception v0

    move/from16 v91, v73

    move-object/from16 v73, v8

    move v8, v10

    move/from16 v10, v91

    move/from16 v118, v3

    move-object/from16 v102, v45

    move-wide/from16 v92, v63

    move/from16 v3, v68

    move-wide/from16 v94, v71

    move-object/from16 v71, v75

    move-object/from16 v64, v76

    move-object/from16 v68, v80

    move-object/from16 v113, v81

    move-object/from16 v81, v83

    move-object/from16 v45, v85

    move-object/from16 v63, v88

    move-object/from16 v72, p2

    move-object/from16 v76, v6

    move-object/from16 v75, v13

    move/from16 v83, v67

    move-object/from16 v6, v90

    move-wide/from16 v90, v59

    move-wide/from16 v59, v55

    move-wide/from16 v55, v61

    move-object/from16 v62, v82

    move-object/from16 v82, v84

    move-object/from16 v61, v5

    move/from16 v5, v58

    move/from16 v84, v65

    move-object/from16 v65, v78

    move-object/from16 v78, v9

    move-object v9, v11

    move-object/from16 v11, v74

    move-object/from16 v74, p1

    move-object/from16 v214, v7

    move-object v7, v1

    move-object v1, v12

    move-wide/from16 v12, v69

    move-object/from16 v69, v79

    move/from16 v70, v4

    move/from16 v4, v66

    move-object/from16 v66, v89

    move-object/from16 v215, v77

    move-object/from16 v77, v214

    move-wide/from16 v216, v14

    move/from16 v14, v57

    move-wide/from16 v57, v53

    move-object/from16 v15, v215

    move-object/from16 v53, v86

    move-object/from16 v54, v87

    move-wide/from16 v85, v216

    goto/16 :goto_1c7c

    :pswitch_387
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I

    iget-wide v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    move v10, v1

    move/from16 v53, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J

    move-wide/from16 v54, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v56, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    move/from16 v57, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v59, v1

    move/from16 v58, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move-wide/from16 v60, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v62, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v64, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v66, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    move/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    move-object/from16 p1, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v77, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v78, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v79, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v80, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v81, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v82, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v83, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v84, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v85, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v86, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v87, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_410
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_413
    .catch Ljava/util/concurrent/CancellationException; {:try_start_410 .. :try_end_413} :catch_47e
    .catch Ljava/lang/Exception; {:try_start_410 .. :try_end_413} :catch_46d
    .catchall {:try_start_410 .. :try_end_413} :catchall_468

    move v0, v10

    move-object/from16 v102, v45

    move/from16 v145, v56

    move/from16 v144, v57

    move/from16 v146, v58

    move/from16 v143, v59

    move-wide/from16 v141, v60

    move-wide/from16 v139, v62

    move-wide/from16 v57, v64

    move-wide/from16 v59, v66

    move/from16 v138, v68

    move-object/from16 v137, v69

    move-object/from16 v136, v70

    move-object/from16 v135, v71

    move-object/from16 v134, v72

    move-object/from16 v133, v73

    move-object/from16 v64, v74

    move-object/from16 v65, v75

    move-object/from16 v69, v76

    move-object/from16 v68, v77

    move-object/from16 v10, v79

    move-object/from16 v63, p1

    move-object/from16 v62, v2

    move-object/from16 v61, v5

    move-object/from16 v76, v6

    move-object/from16 v77, v7

    move-object/from16 v73, v8

    move-object v8, v11

    move-object v7, v12

    move-object/from16 v75, v13

    move-object/from16 v6, v32

    move/from16 v5, v53

    move-wide/from16 v55, v54

    move-object/from16 v11, v78

    move-object/from16 v2, v84

    move-wide v12, v3

    move-object/from16 v78, v9

    move-wide/from16 v53, v14

    move-object/from16 v14, v82

    move-object/from16 v9, v83

    move-object/from16 v15, v86

    move-object/from16 v3, v87

    move-object v4, v1

    move-object/from16 v1, v85

    goto/16 :goto_17d8

    :catchall_468
    move-exception v0

    move-object/from16 v3, v87

    goto/16 :goto_3875

    :catch_46d
    move-exception v0

    move-object/from16 v8, v81

    move-object/from16 v14, v82

    move-object/from16 v9, v83

    move-object/from16 v1, v84

    move-object/from16 v28, v85

    move-object/from16 v15, v86

    move-object/from16 v3, v87

    goto/16 :goto_3812

    :catch_47e
    move-exception v0

    move-object/from16 v3, v87

    goto/16 :goto_3874

    :pswitch_483
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I

    iget-wide v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    move v10, v1

    move/from16 v53, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J

    move-wide/from16 v54, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v56, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    move/from16 v57, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v59, v1

    move/from16 v58, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move-wide/from16 v60, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v62, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v64, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v66, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    move/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    move-object/from16 p1, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v77, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v78, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v79, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v80, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v81, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v82, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v83, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v84, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v85, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v86, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v87, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_510
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_513
    .catchall {:try_start_510 .. :try_end_513} :catchall_561

    move-object/from16 v89, v76

    move-object/from16 v76, v6

    move-object/from16 v6, v75

    move-object/from16 v75, v13

    move-object/from16 v13, v69

    move-object/from16 v69, v89

    move-wide/from16 v91, v14

    move/from16 v90, v56

    move/from16 v89, v59

    move-object/from16 v113, v78

    move-object/from16 v14, v82

    move-object/from16 v15, v86

    move-object/from16 v78, v9

    move/from16 v56, v53

    move/from16 v53, v10

    move-wide/from16 v214, v62

    move-object/from16 v63, p1

    move-object/from16 v62, v79

    move-wide/from16 v216, v3

    move-object v4, v1

    move-object/from16 v1, v71

    move-object/from16 v71, v72

    move-object/from16 v3, v87

    move-object/from16 v72, v11

    move/from16 v87, v57

    move-wide/from16 v10, v60

    move-wide/from16 v59, v66

    move-object/from16 v57, v2

    move-wide/from16 v66, v216

    move-object/from16 v61, v5

    move-object/from16 v5, v77

    move-object/from16 v2, v84

    move-object/from16 v77, v7

    move-object v7, v12

    move-object/from16 v12, v74

    move-object/from16 v74, v70

    move-object/from16 v70, v73

    move-object/from16 v73, v8

    :goto_55d
    move-wide/from16 v8, v214

    goto/16 :goto_1373

    :catchall_561
    move-exception v0

    move/from16 v90, v56

    move/from16 v88, v58

    move/from16 v89, v59

    move-object/from16 v113, v78

    move-object/from16 v78, v9

    move-wide/from16 v55, v54

    move-object/from16 v9, v83

    move-wide/from16 v214, v62

    move-object/from16 v63, p1

    move-object/from16 v62, v79

    move-wide/from16 v216, v3

    move-object v4, v1

    move-object/from16 v1, v71

    move-object/from16 v71, v72

    move-object/from16 v3, v87

    move-object/from16 v72, v11

    move/from16 v87, v57

    move-wide/from16 v57, v64

    move-object/from16 v64, v74

    move-object/from16 v65, v75

    move-object v11, v2

    move-object/from16 v75, v13

    move-object/from16 v74, v70

    move-object/from16 v70, v73

    move-object/from16 v2, v84

    move-object/from16 v73, v8

    move/from16 v8, v53

    move-wide/from16 v83, v214

    move/from16 v53, v10

    move/from16 v10, v68

    move-object/from16 v68, v77

    move-object/from16 v77, v7

    move-object v7, v12

    move-wide v12, v14

    move-object/from16 v14, v82

    move-object/from16 v15, v86

    move-object/from16 v82, v81

    move-object/from16 v81, v80

    move-object/from16 v80, v69

    move-object/from16 v69, v76

    move-object/from16 v76, v6

    move-wide/from16 v214, v60

    move-object/from16 v61, v5

    move-wide/from16 v5, v214

    move-wide/from16 v59, v66

    move-wide/from16 v66, v216

    goto/16 :goto_14c6

    :pswitch_5bc
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move v4, v1

    move v10, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v53, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v55, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v57, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    check-cast v2, Ljava/io/File;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move/from16 v59, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v60, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v61, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v62, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v63, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v64, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v65, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_626
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_629
    .catch Ljava/util/concurrent/CancellationException; {:try_start_626 .. :try_end_629} :catch_68d
    .catch Ljava/lang/Exception; {:try_start_626 .. :try_end_629} :catch_67c
    .catchall {:try_start_626 .. :try_end_629} :catchall_677

    move-object/from16 v77, v7

    move-object/from16 v78, v9

    move/from16 v101, v10

    move-wide/from16 v99, v14

    move-object/from16 v102, v45

    move-wide/from16 v96, v55

    move-object/from16 v10, v60

    move-object/from16 v98, v63

    move-object/from16 v15, v64

    move-object/from16 v7, v66

    move-object/from16 v95, v68

    move-object/from16 v94, v70

    move-object/from16 v93, v71

    move-object/from16 v64, v72

    move-object/from16 v66, v74

    move-object/from16 v0, v75

    move-object/from16 v63, v2

    move-object/from16 v56, v6

    move-object/from16 v75, v13

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v68, v38

    move/from16 v60, v59

    move-object/from16 v72, v62

    move-object/from16 v62, v65

    move-object/from16 v6, v67

    move-object/from16 v65, v73

    move-object v2, v1

    move-object/from16 v73, v8

    move-object/from16 v67, v11

    move-object/from16 v1, v32

    move-wide/from16 v8, v53

    move-object/from16 v53, v61

    move-object/from16 v11, v69

    move-object/from16 v61, v5

    move-wide/from16 v69, v57

    move v5, v4

    move-object v4, v12

    move v12, v3

    move-object/from16 v3, v76

    goto/16 :goto_266e

    :catchall_677
    move-exception v0

    move-object/from16 v3, v76

    goto/16 :goto_3875

    :catch_67c
    move-exception v0

    move-object/from16 v8, v70

    move-object/from16 v14, v71

    move-object/from16 v9, v72

    move-object/from16 v1, v73

    move-object/from16 v28, v74

    move-object/from16 v15, v75

    move-object/from16 v3, v76

    goto/16 :goto_3812

    :catch_68d
    move-exception v0

    move-object/from16 v3, v76

    goto/16 :goto_3874

    :pswitch_692
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move v4, v1

    move v10, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v53, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v55, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v57, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    check-cast v2, Ljava/io/File;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move/from16 v59, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v60, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v61, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v62, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v63, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v64, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v65, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_6fc
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_6ff
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6fc .. :try_end_6ff} :catch_68d
    .catch Ljava/lang/Exception; {:try_start_6fc .. :try_end_6ff} :catch_67c
    .catchall {:try_start_6fc .. :try_end_6ff} :catchall_677

    move-object v0, v2

    move-object v2, v1

    move-object v1, v0

    move-object/from16 v77, v7

    move-object/from16 v78, v9

    move/from16 v101, v10

    move-wide/from16 v99, v14

    move-object/from16 v7, v32

    move-object/from16 v102, v45

    move-wide/from16 v96, v55

    move-object/from16 v10, v60

    move-object/from16 v0, v62

    move-object/from16 v98, v63

    move-object/from16 v62, v65

    move-object/from16 v95, v68

    move-object/from16 v63, v69

    move-object/from16 v94, v70

    move-object/from16 v93, v71

    move-object/from16 v65, v73

    move v14, v3

    move-object/from16 v56, v6

    move-object/from16 v73, v8

    move-object v15, v12

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v68, v38

    move-wide/from16 v8, v53

    move-wide/from16 v69, v57

    move/from16 v60, v59

    move-object/from16 v53, v61

    move-object/from16 v6, v67

    move-object/from16 v3, v76

    move-object/from16 v61, v5

    move-object/from16 v67, v11

    move v5, v4

    move-object/from16 v4, v75

    move-object/from16 v75, v13

    goto/16 :goto_24b6

    :pswitch_745
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iget v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move v10, v1

    move/from16 v53, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v54, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v56, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    check-cast v2, Ljava/io/File;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    move/from16 v58, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v59, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v60, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v61, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v62, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v63, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v64, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v65, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_7b2
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    check-cast v0, Lkotlin/Result;

    .line 3
    iget-object v0, v0, Lkotlin/Result;->value:Ljava/lang/Object;
    :try_end_7b9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7b2 .. :try_end_7b9} :catch_68d
    .catch Ljava/lang/Exception; {:try_start_7b2 .. :try_end_7b9} :catch_67c
    .catchall {:try_start_7b2 .. :try_end_7b9} :catchall_677

    move-object/from16 p1, v73

    move-object/from16 v73, v8

    move-object/from16 v8, p1

    move-object/from16 v174, v2

    move/from16 v175, v3

    move/from16 v176, v4

    move-object/from16 v77, v7

    move-object/from16 v78, v9

    move/from16 v173, v10

    move-object/from16 v81, v12

    move-wide/from16 v177, v14

    move-object/from16 v102, v45

    move/from16 v7, v53

    move-wide/from16 v171, v54

    move-wide/from16 p1, v56

    move/from16 v170, v58

    move-object/from16 v15, v59

    move-object/from16 v112, v61

    move-object/from16 v169, v63

    move-object/from16 v45, v65

    move-object/from16 v53, v66

    move-object/from16 v4, v68

    move-object/from16 v12, v70

    move-object/from16 v10, v71

    move-object/from16 v9, v72

    move-object/from16 v54, v74

    move-object/from16 v2, v75

    move-object/from16 v3, v76

    move-object/from16 v61, v5

    move-object v14, v6

    move-object v6, v11

    move-object/from16 v75, v13

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v76, v32

    move-object/from16 v68, v38

    move-object/from16 v13, v60

    move-object/from16 v32, v62

    move-object/from16 v38, v64

    move-object/from16 v11, v67

    move-object/from16 v28, v69

    move-object v5, v1

    :goto_80a
    move-object v1, v0

    goto/16 :goto_21d4

    .line 4
    :pswitch_80d
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move v4, v1

    move v10, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v53, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v55, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v57, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    check-cast v2, Ljava/io/File;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move/from16 v59, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v60, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v61, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v62, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v63, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v64, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v65, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_877
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_87a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_877 .. :try_end_87a} :catch_68d
    .catch Ljava/lang/Exception; {:try_start_877 .. :try_end_87a} :catch_67c
    .catchall {:try_start_877 .. :try_end_87a} :catchall_677

    move v0, v3

    move-object/from16 v81, v6

    move-object/from16 v77, v7

    move-object/from16 v78, v9

    move/from16 v101, v10

    move-wide/from16 v99, v14

    move-object/from16 v82, v20

    move-object/from16 v7, v32

    move-object/from16 v102, v45

    move-wide/from16 v96, v55

    move-wide/from16 v55, v57

    move-object/from16 v10, v60

    move-object/from16 v98, v63

    move-object/from16 v15, v64

    move-object/from16 v32, v66

    move-object/from16 v6, v67

    move-object/from16 v95, v68

    move-object/from16 v63, v69

    move-object/from16 v94, v70

    move-object/from16 v93, v71

    move-object/from16 v64, v72

    move-object/from16 v66, v74

    move-object/from16 v3, v76

    move-object/from16 v67, v11

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v68, v38

    move-object/from16 v72, v62

    move-object/from16 v28, v65

    move-object/from16 v65, v73

    move-object/from16 v73, v8

    move-object v8, v12

    move-object/from16 v62, v40

    move-wide/from16 v11, v53

    move-object/from16 v53, v61

    move-object/from16 v61, v5

    move v5, v4

    move-object/from16 v4, v75

    move-object/from16 v75, v13

    move-object/from16 v13, v33

    move-object/from16 v33, v1

    move-object v1, v2

    const/4 v2, 0x4

    :goto_8cb
    move/from16 v60, v59

    goto/16 :goto_2e58

    :pswitch_8cf
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iget v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move v10, v1

    move/from16 v53, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v54, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v56, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    check-cast v2, Ljava/io/File;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;

    move/from16 v58, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v59, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v60, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v61, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v62, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v63, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v64, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v65, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_93a
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    check-cast v0, Lkotlin/Result;

    .line 5
    iget-object v0, v0, Lkotlin/Result;->value:Ljava/lang/Object;
    :try_end_941
    .catch Ljava/util/concurrent/CancellationException; {:try_start_93a .. :try_end_941} :catch_68d
    .catch Ljava/lang/Exception; {:try_start_93a .. :try_end_941} :catch_67c
    .catchall {:try_start_93a .. :try_end_941} :catchall_677

    move/from16 v191, v3

    move/from16 v192, v4

    move-object/from16 v81, v6

    move-object/from16 v77, v7

    move-object/from16 v78, v9

    move/from16 v189, v10

    move-object/from16 v79, v12

    move-wide/from16 v193, v14

    move-object/from16 v82, v20

    move-object/from16 v102, v45

    move/from16 v190, v53

    move-wide/from16 v187, v54

    move-wide/from16 v185, v56

    move/from16 v184, v58

    move-object/from16 v183, v61

    move-object/from16 v182, v62

    move-object/from16 v181, v63

    move-object/from16 v20, v64

    move-object/from16 v12, v67

    move-object/from16 v10, v70

    move-object/from16 v9, v71

    move-object/from16 v6, v72

    move-object/from16 v3, v76

    move-object v4, v1

    move-object v7, v2

    move-object/from16 v61, v5

    move-object v15, v11

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v11, v60

    move-object/from16 v28, v65

    move-object/from16 v2, v68

    move-object/from16 v5, v73

    move-object/from16 v1, v75

    move-object/from16 v73, v8

    move-object/from16 v75, v13

    move-object/from16 v60, v32

    move-object/from16 v68, v38

    move-object/from16 v8, v59

    move-object/from16 v32, v66

    move-object/from16 v38, v69

    move-object/from16 v13, v74

    :goto_992
    move-object v14, v0

    goto/16 :goto_2bb0

    .line 6
    :pswitch_995
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iget v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move v4, v1

    move v10, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v53, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v55, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v57, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move/from16 v59, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v60, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v61, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v62, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v63, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v64, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v65, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_9ff
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_a02
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9ff .. :try_end_a02} :catch_68d
    .catch Ljava/lang/Exception; {:try_start_9ff .. :try_end_a02} :catch_67c
    .catchall {:try_start_9ff .. :try_end_a02} :catchall_677

    move-object/from16 v81, v6

    move-object/from16 v77, v7

    move-object/from16 v78, v9

    move/from16 v101, v10

    move-wide/from16 v99, v14

    move-object/from16 v7, v28

    move-object/from16 v52, v33

    move-object/from16 v102, v45

    move-wide/from16 v96, v55

    move-object/from16 v10, v60

    move-object/from16 v98, v63

    move-object/from16 v15, v64

    move-object/from16 v45, v65

    move-object/from16 v6, v67

    move-object/from16 v95, v68

    move-object/from16 v63, v69

    move-object/from16 v94, v70

    move-object/from16 v93, v71

    move-object/from16 v64, v72

    move-object/from16 v65, v73

    const/16 v39, 0x4

    move/from16 v69, v3

    move-object/from16 v73, v8

    move-object/from16 v71, v27

    move-object/from16 v68, v38

    move/from16 v60, v59

    move-object/from16 v72, v62

    move-object/from16 v3, v76

    move-object/from16 v27, v1

    move-object/from16 v62, v40

    const/4 v1, 0x2

    move-object/from16 v40, p3

    move-wide/from16 v214, v57

    move-object/from16 v58, v2

    move-object v2, v12

    move-object/from16 v12, v32

    move-wide/from16 v56, v53

    move-object/from16 v53, v61

    move-object/from16 v61, v5

    move v5, v4

    move-object/from16 v4, v75

    move-object/from16 v75, v13

    move-wide/from16 v13, v214

    :goto_a55
    move-object/from16 v67, v11

    goto/16 :goto_3596

    :pswitch_a59
    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    iget-wide v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    iget-wide v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J

    iget v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    move-wide/from16 v53, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iget v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    move/from16 v55, v1

    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v57, v1

    move/from16 v56, v2

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move-wide/from16 v58, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v60, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v62, v1

    iget-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v64, v1

    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    move/from16 v66, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    move-object/from16 p1, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v67, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v68, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v69, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v70, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v71, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v72, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v73, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v74, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v75, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v76, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v77, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 v78, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    move-object/from16 v79, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    move-object/from16 v80, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    move-object/from16 v81, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v82, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    move-object/from16 v83, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    move-object/from16 v84, v1

    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    :try_start_ad5
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_ad8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_ad5 .. :try_end_ad8} :catch_b4f
    .catch Ljava/lang/Exception; {:try_start_ad5 .. :try_end_ad8} :catch_b3e
    .catchall {:try_start_ad5 .. :try_end_ad8} :catchall_b39

    move-object/from16 v0, v71

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v28, v0

    move-object/from16 v0, p1

    move-wide/from16 v205, v3

    move/from16 v207, v10

    move-wide/from16 v208, v14

    move-object/from16 v52, v33

    move-object/from16 v102, v45

    move/from16 v199, v55

    move/from16 v204, v56

    move/from16 v202, v57

    move-wide/from16 v210, v58

    move-wide/from16 v200, v60

    move/from16 v198, v66

    move-object/from16 v203, v67

    move-object/from16 v197, v68

    move-object/from16 v196, v69

    move-object/from16 v195, v70

    move-object/from16 v10, v73

    move-object/from16 v4, v76

    move-object/from16 v59, v77

    move-object/from16 v15, v80

    move-object/from16 v14, v83

    move-object/from16 v3, v84

    const/16 v39, 0x4

    move-object/from16 v61, v5

    move-object/from16 v77, v7

    move-object/from16 v73, v8

    move-object/from16 v7, v32

    move-object/from16 v68, v38

    move-wide/from16 v84, v53

    move-wide/from16 v32, v62

    move-wide/from16 v53, v64

    move-object/from16 v38, v72

    move-object/from16 v5, v75

    move-object/from16 v8, v78

    move-object/from16 v78, v9

    move-object v9, v12

    move-object/from16 v75, v13

    move-object/from16 v62, v40

    move-object/from16 v13, v81

    move-object/from16 v40, p3

    move-object v12, v2

    move-object/from16 v81, v6

    move-object/from16 v6, v82

    move-object v2, v1

    move-object/from16 v1, v79

    goto/16 :goto_32ff

    :catchall_b39
    move-exception v0

    move-object/from16 v3, v84

    goto/16 :goto_3875

    :catch_b3e
    move-exception v0

    move-object/from16 v8, v78

    move-object/from16 v14, v79

    move-object/from16 v9, v80

    move-object/from16 v1, v81

    move-object/from16 v28, v82

    move-object/from16 v15, v83

    move-object/from16 v3, v84

    goto/16 :goto_3812

    :catch_b4f
    move-exception v0

    move-object/from16 v3, v84

    goto/16 :goto_3874

    :pswitch_b54
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 7
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 8
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceInfo:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 9
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 10
    iget-object v14, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->modelCode:Ljava/lang/String;

    iget-object v15, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    move-object/from16 v61, v5

    .line 11
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 12
    invoke-static {v0, v14, v5, v15}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->isVivoRfDoctorTierADevice(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_b77

    .line 13
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->activeRfMode:Ljava/lang/String;

    .line 14
    const-string v5, "apply_recipe"

    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b7b

    :cond_b77
    const/16 v51, 0x0

    goto/16 :goto_38a0

    .line 15
    :cond_b7b
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->job:Ljava/io/File;

    move-object/from16 v62, v11

    .line 16
    iget-object v11, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->baselineEvidence:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 17
    const-string v0, "\u2713 \u0110\u00e3 chu\u1ea9n b\u1ecb c\u1ea5u h\u00ecnh s\u00f3ng chu\u1ea9n \u00b7 \u0110ang \u0111o th\u00f4ng s\u1ed1 thu ph\u00e1t 2 SIM th\u1ef1c t\u1ebf..."

    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 18
    new-instance v63, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 19
    sget-object v64, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    invoke-static/range {v50 .. v50}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v67

    .line 21
    sget-object v68, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 22
    invoke-static/range {v49 .. v49}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v74

    const/16 v81, 0x0

    const v82, 0x3ec94c

    const/16 v65, 0x0

    const/16 v66, 0x0

    const/16 v69, 0x0

    .line 23
    const-string v70, ""

    const/16 v71, 0x0

    sget-object v72, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    const/16 v73, 0x0

    const/16 v77, 0x0

    const/16 v78, 0x0

    const/16 v79, 0x0

    const/16 v80, 0x0

    move-object/from16 v75, v68

    move-object/from16 v76, v68

    invoke-direct/range {v63 .. v82}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v63

    .line 24
    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 25
    const-string v0, "vivo.rf_upgrade.ok"

    move-object/from16 v63, v6

    const v6, 0x8000

    invoke-static {v5, v0, v6}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v64

    .line 26
    const-string v0, "done"

    const/16 v6, 0x2000

    invoke-static {v5, v0, v6}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v65

    .line 27
    const-string v0, "status.json"

    const/16 v6, 0x4000

    invoke-static {v5, v0, v6}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v66

    .line 28
    const-string v0, "engine.step"

    const/16 v6, 0x400

    invoke-static {v5, v0, v6}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v67

    .line 29
    :try_start_bde
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 30
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 31
    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->verifyLiveCellular(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;

    move-result-object v0
    :try_end_be6
    .catchall {:try_start_bde .. :try_end_be6} :catchall_be7

    goto :goto_bec

    :catchall_be7
    move-exception v0

    :try_start_be8
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 32
    :goto_bec
    instance-of v6, v0, Lkotlin/Result$Failure;

    if-eqz v6, :cond_bf1

    const/4 v0, 0x0

    .line 33
    :cond_bf1
    move-object/from16 v54, v0

    check-cast v54, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;

    .line 34
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->capturedDiagJson:Ljava/lang/String;
    :try_end_bf7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_be8 .. :try_end_bf7} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_be8 .. :try_end_bf7} :catch_380e
    .catchall {:try_start_be8 .. :try_end_bf7} :catchall_c04

    if-eqz v0, :cond_c1b

    .line 35
    :try_start_bf9
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v6
    :try_end_bfd
    .catch Ljava/util/concurrent/CancellationException; {:try_start_bf9 .. :try_end_bfd} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_bf9 .. :try_end_bfd} :catch_c08
    .catchall {:try_start_bf9 .. :try_end_bfd} :catchall_c04

    if-nez v6, :cond_c00

    goto :goto_c01

    :cond_c00
    const/4 v0, 0x0

    :goto_c01
    if-nez v0, :cond_c4b

    goto :goto_c1b

    :catchall_c04
    move-exception v0

    move-object v3, v2

    goto/16 :goto_3875

    :catch_c08
    move-exception v0

    move-object v3, v2

    move-object v15, v5

    move-object/from16 v28, v11

    move-object/from16 v1, v64

    move-object/from16 v9, v65

    move-object/from16 v14, v66

    move-object/from16 v8, v67

    goto/16 :goto_3812

    :catch_c17
    move-exception v0

    move-object v3, v2

    goto/16 :goto_3874

    .line 36
    :cond_c1b
    :goto_c1b
    :try_start_c1b
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->localDiagFile:Ljava/io/File;

    .line 37
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    move-result v6

    if-eqz v6, :cond_c36

    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v55

    const-wide/16 v57, 0x2

    cmp-long v6, v57, v55

    if-gtz v6, :cond_c36

    const-wide/16 v57, 0x6001

    cmp-long v6, v55, v57

    if-gez v6, :cond_c36

    goto :goto_c37

    :catchall_c34
    move-exception v0

    goto :goto_c40

    :cond_c36
    const/4 v0, 0x0

    :goto_c37
    if-eqz v0, :cond_c3e

    invoke-static {v0}, Lkotlin/io/FilesKt;->readText$default(Ljava/io/File;)Ljava/lang/String;

    move-result-object v0
    :try_end_c3d
    .catchall {:try_start_c1b .. :try_end_c3d} :catchall_c34

    goto :goto_c44

    :cond_c3e
    const/4 v0, 0x0

    goto :goto_c44

    .line 38
    :goto_c40
    :try_start_c40
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 39
    :goto_c44
    instance-of v6, v0, Lkotlin/Result$Failure;

    if-eqz v6, :cond_c49

    const/4 v0, 0x0

    .line 40
    :cond_c49
    check-cast v0, Ljava/lang/String;
    :try_end_c4b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c40 .. :try_end_c4b} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_c40 .. :try_end_c4b} :catch_380e
    .catchall {:try_start_c40 .. :try_end_c4b} :catchall_c04

    :cond_c4b
    if-eqz v54, :cond_c8b

    .line 41
    :try_start_c4d
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->VOICE_REG_RE:Lkotlin/text/Regex;

    .line 42
    iget-object v6, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;
    :try_end_c51
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c4d .. :try_end_c51} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_c4d .. :try_end_c51} :catch_c87
    .catchall {:try_start_c4d .. :try_end_c51} :catchall_c04

    move-object/from16 v68, v5

    .line 43
    :try_start_c53
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootHardware:Ljava/lang/String;

    move-object/from16 v57, v5

    .line 44
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->baseband:Ljava/lang/String;

    move-object/from16 v58, v5

    .line 45
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoSysUVersion:Ljava/lang/String;

    move-object/from16 v55, v6

    .line 46
    iget v6, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentAppliedRev:I

    move-object/from16 v69, v7

    .line 47
    iget-boolean v7, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoRfAolMipc:Z

    .line 48
    invoke-static {v0, v15, v5, v6, v7}, Lkotlin/UnsignedKt;->resolveUVersionActive$app(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)Z

    move-result v59

    .line 49
    iget-boolean v5, v11, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->n41FallbackApplied:Z

    move-object/from16 v53, v0

    move/from16 v60, v5

    move-object/from16 v56, v15

    .line 50
    invoke-static/range {v53 .. v60}, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootVerifier;->buildDiagnosticSnapshotJson(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;

    move-result-object v0

    move-object v5, v0

    goto :goto_c9e

    :catch_c77
    move-exception v0

    :goto_c78
    move-object v3, v2

    move-object/from16 v28, v11

    :goto_c7b
    move-object/from16 v1, v64

    move-object/from16 v9, v65

    move-object/from16 v14, v66

    move-object/from16 v8, v67

    move-object/from16 v15, v68

    goto/16 :goto_3812

    :catch_c87
    move-exception v0

    move-object/from16 v68, v5

    goto :goto_c78

    :cond_c8b
    move-object/from16 v53, v0

    move-object/from16 v68, v5

    move-object/from16 v69, v7

    if-eqz v53, :cond_c9d

    .line 51
    invoke-static/range {v53 .. v53}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0
    :try_end_c97
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c53 .. :try_end_c97} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_c53 .. :try_end_c97} :catch_c77
    .catchall {:try_start_c53 .. :try_end_c97} :catchall_c04

    if-eqz v0, :cond_c9a

    goto :goto_c9d

    :cond_c9a
    move-object/from16 v5, v53

    goto :goto_c9e

    :cond_c9d
    :goto_c9d
    const/4 v5, 0x0

    :goto_c9e
    if-eqz v5, :cond_ca6

    .line 52
    :try_start_ca0
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_caa

    :cond_ca6
    move-object/from16 v54, v11

    goto/16 :goto_37df

    .line 53
    :cond_caa
    invoke-static {v5}, Lkotlin/UnsignedKt;->extractCoreTrigger$app(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    .line 54
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->simOperatorNumeric:Ljava/lang/String;

    .line 55
    invoke-static {v5, v0}, Lkotlin/UnsignedKt;->describeCarriers$app(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 56
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->userSymptom:Ljava/lang/String;

    .line 57
    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    .line 58
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ") \u00b7 \u0110ang k\u1ebft n\u1ed1i chuy\u00ean gia AI ph\u00e2n t\u00edch & \u0111o th\u1eed nghi\u1ec7m..."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 59
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v0
    :try_end_cd6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_ca0 .. :try_end_cd6} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_ca0 .. :try_end_cd6} :catch_37db
    .catchall {:try_start_ca0 .. :try_end_cd6} :catchall_c04

    const/4 v3, 0x2

    if-lt v0, v3, :cond_cde

    .line 60
    :try_start_cd9
    const-string v0, "\u2713 \u0110\u00e3 g\u1eedi k\u00e8m m\u00f4 t\u1ea3 t\u00ecnh tr\u1ea1ng SIM s\u00f3ng c\u1ee7a b\u1ea1n cho chuy\u00ean gia AI \u01b0u ti\u00ean ki\u1ec3m tra."

    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_cde
    .catch Ljava/util/concurrent/CancellationException; {:try_start_cd9 .. :try_end_cde} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_cd9 .. :try_end_cde} :catch_c77
    .catchall {:try_start_cd9 .. :try_end_cde} :catchall_c04

    .line 61
    :cond_cde
    :try_start_cde
    new-instance v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 62
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V
    :try_end_ce3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_cde .. :try_end_ce3} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_cde .. :try_end_ce3} :catch_37db
    .catchall {:try_start_cde .. :try_end_ce3} :catchall_c04

    .line 63
    :try_start_ce3
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    invoke-static/range {v68 .. v68}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->readSessionLicenseProof(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    move-result-object v0
    :try_end_ce9
    .catchall {:try_start_ce3 .. :try_end_ce9} :catchall_cea

    goto :goto_cef

    :catchall_cea
    move-exception v0

    :try_start_ceb
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 64
    :goto_cef
    instance-of v4, v0, Lkotlin/Result$Failure;

    if-eqz v4, :cond_cf4

    const/4 v0, 0x0

    .line 65
    :cond_cf4
    iput-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object v4, v3

    .line 66
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 67
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    .line 68
    iget-boolean v6, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->isDeepReoptimizeRun:Z
    :try_end_cfd
    .catch Ljava/util/concurrent/CancellationException; {:try_start_ceb .. :try_end_cfd} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_ceb .. :try_end_cfd} :catch_37db
    .catchall {:try_start_ceb .. :try_end_cfd} :catchall_c04

    move-object/from16 v53, v4

    move-object v4, v5

    move-object/from16 v54, v11

    move/from16 v55, v14

    move-object/from16 v1, v61

    move-object/from16 v11, v63

    move-object/from16 v14, v69

    move-object v5, v0

    .line 69
    :try_start_d0b
    invoke-virtual/range {v2 .. v7}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->submitDiagnosticSnapshot(Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;ZLjava/lang/String;)Ljava/lang/String;

    move-result-object v75

    .line 70
    new-instance v73, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 71
    const-string v76, "PENDING_AGY"

    const/16 v91, 0x0

    const v92, 0x3ffff3

    const/16 v74, 0x0

    const/16 v77, 0x0

    const/16 v78, 0x0

    const/16 v79, 0x0

    const/16 v80, 0x0

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v86, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v89, 0x0

    const/16 v90, 0x0

    .line 72
    invoke-direct/range {v73 .. v92}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v3, v73

    move-object/from16 v0, v75

    .line 73
    invoke-virtual {v2, v3}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 74
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ") \u2014 qu\u00e1 tr\u00ecnh \u0111o th\u1eed nghi\u1ec7m & tinh ch\u1ec9nh c\u00f3 th\u1ec3 m\u1ea5t v\u00e0i ph\u00fat..."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 75
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    const-wide/32 v5, 0x2932e0

    add-long/2addr v3, v5

    .line 76
    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 77
    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 78
    new-instance v7, Ljava/util/HashSet;

    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    .line 79
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->longValue()J

    move-result-wide v56

    .line 80
    new-instance v10, Lkotlin/jvm/internal/Ref$IntRef;

    .line 81
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    move-wide/from16 v58, v3

    const/4 v3, -0x1

    .line 82
    iput v3, v10, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 83
    new-instance v4, Lkotlin/jvm/internal/Ref$IntRef;

    .line 84
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 85
    iput v3, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I
    :try_end_d8c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d0b .. :try_end_d8c} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_d0b .. :try_end_d8c} :catch_37d5
    .catchall {:try_start_d0b .. :try_end_d8c} :catchall_c04

    move-object/from16 p2, v65

    move-object/from16 v65, v64

    move-object/from16 v64, p2

    move-object/from16 v61, v1

    move-object v3, v2

    move-object v1, v4

    move-object/from16 v63, v15

    move/from16 v101, v49

    move-object/from16 v95, v53

    move-object/from16 v98, v54

    move/from16 v60, v55

    move-object/from16 v93, v66

    move-object/from16 v94, v67

    move-object/from16 v4, v68

    const/16 v53, 0x0

    const-wide/16 v96, 0x0

    const-wide/16 v99, 0x0

    move-object/from16 v2, p1

    move-object v15, v7

    move/from16 v68, v101

    move-object/from16 v66, v98

    move-wide/from16 p1, v58

    move-object/from16 v67, v62

    move-object v7, v5

    move-object/from16 v62, v6

    move/from16 v5, v50

    move-object v6, v0

    .line 86
    :goto_dbd
    :try_start_dbd
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v54
    :try_end_dc7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_dbd .. :try_end_dc7} :catch_379a
    .catch Ljava/lang/Exception; {:try_start_dbd .. :try_end_dc7} :catch_379f
    .catchall {:try_start_dbd .. :try_end_dc7} :catchall_3790

    cmp-long v0, v54, p1

    if-gez v0, :cond_10d4

    .line 87
    :try_start_dcb
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 88
    invoke-virtual {v3, v6, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->pollDiagnosisStatus(Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    move-result-object v0
    :try_end_dd1
    .catchall {:try_start_dcb .. :try_end_dd1} :catchall_dd4

    :goto_dd1
    move-object/from16 v69, v6

    goto :goto_dda

    :catchall_dd4
    move-exception v0

    :try_start_dd5
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    goto :goto_dd1

    .line 89
    :goto_dda
    instance-of v6, v0, Lkotlin/Result$Failure;

    if-eqz v6, :cond_ddf

    const/4 v0, 0x0

    .line 90
    :cond_ddf
    move-object v6, v0

    check-cast v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;
    :try_end_de2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_dd5 .. :try_end_de2} :catch_379a
    .catch Ljava/lang/Exception; {:try_start_dd5 .. :try_end_de2} :catch_379f
    .catchall {:try_start_dd5 .. :try_end_de2} :catchall_3790

    const/16 v0, 0xc

    if-eqz v6, :cond_3629

    move-object/from16 v54, v4

    .line 91
    :try_start_de8
    iget v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->round:I

    if-le v4, v5, :cond_ded

    goto :goto_dee

    :cond_ded
    move v4, v5

    .line 92
    :goto_dee
    iget-object v5, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->conversationTurns:Ljava/util/List;

    .line 93
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5
    :try_end_df4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_de8 .. :try_end_df4} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_de8 .. :try_end_df4} :catch_361a
    .catchall {:try_start_de8 .. :try_end_df4} :catchall_dfb

    if-nez v5, :cond_e10

    .line 94
    :try_start_df6
    iget-object v5, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->conversationTurns:Ljava/util/List;
    :try_end_df8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_df6 .. :try_end_df8} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_df6 .. :try_end_df8} :catch_dfe
    .catchall {:try_start_df6 .. :try_end_df8} :catchall_dfb

    :goto_df8
    move-object/from16 v76, v11

    goto :goto_e13

    :catchall_dfb
    move-exception v0

    goto/16 :goto_3875

    :catch_dfe
    move-exception v0

    move-object/from16 v15, v54

    move-object/from16 v9, v64

    move-object/from16 v1, v65

    move-object/from16 v28, v66

    move-object/from16 v14, v93

    move-object/from16 v8, v94

    goto/16 :goto_3812

    :catch_e0d
    move-exception v0

    goto/16 :goto_3874

    :cond_e10
    move-object/from16 v5, v72

    goto :goto_df8

    .line 95
    :goto_e13
    :try_start_e13
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->lastVerifySummary:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;
    :try_end_e15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e13 .. :try_end_e15} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_e13 .. :try_end_e15} :catch_361a
    .catchall {:try_start_e13 .. :try_end_e15} :catchall_dfb

    if-eqz v11, :cond_e3c

    move-object/from16 v77, v14

    .line 96
    :try_start_e19
    iget v14, v10, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    if-ltz v14, :cond_e20

    :goto_e1d
    move/from16 v73, v14

    goto :goto_e23

    .line 97
    :cond_e20
    iget v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;->dlKbps:I

    goto :goto_e1d

    .line 98
    :goto_e23
    iget v14, v1, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    if-ltz v14, :cond_e2a

    :goto_e27
    move/from16 v74, v14

    goto :goto_e2d

    .line 99
    :cond_e2a
    iget v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;->ulKbps:I

    goto :goto_e27

    :goto_e2d
    const/16 v75, 0x9f

    const/16 v71, 0x0

    const/16 v72, 0x0

    move-object/from16 v70, v11

    .line 100
    invoke-static/range {v70 .. v75}, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;->copy$default(Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;IIIII)Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-result-object v53
    :try_end_e39
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e19 .. :try_end_e39} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_e19 .. :try_end_e39} :catch_dfe
    .catchall {:try_start_e19 .. :try_end_e39} :catchall_dfb

    :goto_e39
    move-object/from16 v112, v53

    goto :goto_e3f

    :cond_e3c
    move-object/from16 v77, v14

    goto :goto_e39

    .line 101
    :goto_e3f
    :try_start_e3f
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->progressLogs:Ljava/util/List;

    .line 102
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    move-object v14, v10

    move-object/from16 v53, v11

    move-wide/from16 v10, v56

    :goto_e4a
    invoke-interface/range {v53 .. v53}, Ljava/util/Iterator;->hasNext()Z

    move-result v55
    :try_end_e4e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e3f .. :try_end_e4e} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_e3f .. :try_end_e4e} :catch_361a
    .catchall {:try_start_e3f .. :try_end_e4e} :catchall_dfb

    if-eqz v55, :cond_e78

    :try_start_e50
    invoke-interface/range {v53 .. v53}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v55

    check-cast v55, Ljava/lang/String;

    move-object/from16 v70, v14

    .line 103
    invoke-static/range {v55 .. v55}, Lkotlin/UnsignedKt;->scrubLiveLogLine$app(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 104
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v55

    if-lez v55, :cond_e75

    invoke-virtual {v7, v14}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v55

    if-eqz v55, :cond_e75

    .line 105
    invoke-virtual {v3, v14}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 106
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->longValue()J

    move-result-wide v10
    :try_end_e75
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e50 .. :try_end_e75} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_e50 .. :try_end_e75} :catch_dfe
    .catchall {:try_start_e50 .. :try_end_e75} :catchall_dfb

    :cond_e75
    move-object/from16 v14, v70

    goto :goto_e4a

    :cond_e78
    move-object/from16 v70, v14

    .line 107
    :try_start_e7a
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentInstallPercent:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 108
    invoke-virtual {v14}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;->invoke()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Integer;
    :try_end_e82
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e7a .. :try_end_e82} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_e7a .. :try_end_e82} :catch_361a
    .catchall {:try_start_e7a .. :try_end_e82} :catchall_dfb

    if-eqz v14, :cond_e89

    :try_start_e84
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14
    :try_end_e88
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e84 .. :try_end_e88} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_e84 .. :try_end_e88} :catch_dfe
    .catchall {:try_start_e84 .. :try_end_e88} :catchall_dfb

    goto :goto_e8b

    :cond_e89
    const/16 v14, 0x3a

    :goto_e8b
    add-int/lit8 v14, v14, 0x1

    move-wide/from16 v71, v10

    const/16 v10, 0x56

    :try_start_e91
    invoke-static {v10, v14}, Ljava/lang/Math;->min(II)I

    move-result v10

    .line 109
    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v106

    .line 110
    iget-boolean v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->voiceCallConsent:Z

    .line 111
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v107

    .line 112
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_ea8

    move-object/from16 v111, v5

    goto :goto_eaa

    :cond_ea8
    const/16 v111, 0x0

    .line 113
    :goto_eaa
    iget-boolean v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->canFollowUp:Z

    .line 114
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v116

    .line 115
    iget v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->followUpRemaining:I

    .line 116
    invoke-static {v11}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v117

    .line 117
    iget-boolean v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rfTelemetryDegraded:Z

    .line 118
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v118

    .line 119
    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v120

    .line 120
    new-instance v102, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    const/16 v103, 0x0

    const/16 v104, 0x0

    const/16 v105, 0x0

    const/16 v108, 0x0

    const/16 v109, 0x0

    const/16 v110, 0x0

    const/16 v113, 0x0

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v119, 0x0

    const v121, 0x11f3cf

    invoke-direct/range {v102 .. v121}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v11, v102

    .line 121
    invoke-virtual {v3, v11}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 122
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->status:Ljava/lang/String;

    .line 123
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    move-result v14
    :try_end_ee7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e91 .. :try_end_ee7} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_e91 .. :try_end_ee7} :catch_361a
    .catchall {:try_start_e91 .. :try_end_ee7} :catchall_dfb

    const/16 v53, 0x5c

    move/from16 v55, v14

    const-string v14, "ai"

    sparse-switch v55, :sswitch_data_38c0

    :cond_ef0
    :goto_ef0
    move v10, v4

    move-object/from16 p2, v5

    move-object v11, v6

    move-object/from16 v82, v20

    move-object/from16 v68, v38

    :goto_ef8
    move-object/from16 v1, v63

    move-object/from16 v38, v64

    move-object/from16 v32, v65

    move-object/from16 v28, v66

    move-object/from16 v45, v93

    move-object/from16 v64, v94

    move-object/from16 v55, v98

    move-object/from16 v20, v14

    :goto_f08
    move-object/from16 v14, v54

    goto/16 :goto_2f64

    :sswitch_f0c
    :try_start_f0c
    const-string v10, "AWAITING_DEEP_APPROVAL"

    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_ef0

    if-nez v68, :cond_f9d

    .line 124
    new-instance v113, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    const-string v116, "AWAITING_DEEP_APPROVAL"

    const/16 v131, 0x0

    const v132, 0x3ffff7

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v120, 0x0

    const/16 v121, 0x0

    const/16 v122, 0x0

    const/16 v123, 0x0

    const/16 v124, 0x0

    const/16 v125, 0x0

    const/16 v126, 0x0

    const/16 v127, 0x0

    const/16 v128, 0x0

    const/16 v129, 0x0

    const/16 v130, 0x0

    invoke-direct/range {v113 .. v132}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v6, v113

    invoke-virtual {v3, v6}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 125
    const-string v6, "\u0110ang ch\u1edd Qu\u1ea3n tr\u1ecb vi\u00ean x\u00e1c nh\u1eadn y\u00eau c\u1ea7u t\u1ed1i \u01b0u s\u00f3ng chuy\u00ean s\u00e2u \u2014 vui l\u00f2ng gi\u1eef m\u00e0n h\u00ecnh s\u00e1ng..."

    invoke-virtual {v3, v6}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 126
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    move-object/from16 v84, v1

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move-object v8, v12

    move-object/from16 v75, v13

    move-object/from16 v71, v27

    move-object/from16 v7, v28

    move-object/from16 v12, v32

    move-object/from16 v52, v33

    move-object/from16 v68, v38

    move-object/from16 v102, v45

    move/from16 v13, v50

    move-object/from16 v14, v54

    move-object/from16 v54, v62

    move-object/from16 v82, v63

    move-object/from16 v38, v64

    move-object/from16 v32, v65

    move-object/from16 v28, v66

    move-object/from16 v6, v67

    move-object/from16 v81, v76

    move-object/from16 v45, v93

    move-object/from16 v64, v94

    move-object/from16 v65, v95

    move-wide/from16 v79, v96

    move-object/from16 v55, v98

    move-wide/from16 v212, v99

    const/16 v39, 0x4

    move-wide/from16 v66, p1

    move-object/from16 v63, v2

    move v9, v4

    move-object v2, v15

    move-object/from16 v62, v40

    :goto_f95
    move/from16 v15, v101

    move-object/from16 v4, v112

    :goto_f99
    move-object/from16 v40, p3

    goto/16 :goto_367b

    .line 127
    :cond_f9d
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    sub-long v10, v10, v71

    const-wide/32 v55, 0x8ca0

    cmp-long v6, v10, v55

    if-ltz v6, :cond_fff

    .line 128
    const-string v6, "V\u1eabn \u0111ang ch\u1edd Qu\u1ea3n tr\u1ecb vi\u00ean x\u00e1c nh\u1eadn y\u00eau c\u1ea7u t\u1ed1i \u01b0u s\u00f3ng chuy\u00ean s\u00e2u \u2014 vui l\u00f2ng gi\u1eef m\u00e0n h\u00ecnh s\u00e1ng..."

    invoke-virtual {v3, v6}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 129
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    move-object/from16 v84, v1

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move-object v8, v12

    move-object/from16 v75, v13

    move-object/from16 v71, v27

    move-object/from16 v7, v28

    move-object/from16 v12, v32

    move-object/from16 v52, v33

    move-object/from16 v102, v45

    move-object/from16 v14, v54

    move-object/from16 v54, v62

    move-object/from16 v82, v63

    move-object/from16 v32, v65

    move-object/from16 v28, v66

    move-object/from16 v6, v67

    move/from16 v13, v68

    move-object/from16 v81, v76

    move-object/from16 v45, v93

    move-object/from16 v65, v95

    move-wide/from16 v79, v96

    move-object/from16 v55, v98

    move-wide/from16 v212, v99

    const/16 v39, 0x4

    move-wide/from16 v66, p1

    move-object/from16 v63, v2

    move v9, v4

    move-object v2, v15

    move-object/from16 v68, v38

    move-object/from16 v62, v40

    move-object/from16 v38, v64

    move-object/from16 v64, v94

    goto :goto_f95

    :cond_fff
    move-object v6, v15

    move-object v15, v1

    move-object/from16 v1, v63

    move-object/from16 v63, v2

    move-object v2, v6

    move-object/from16 v11, p3

    move v10, v4

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move-object v8, v12

    move-object/from16 v75, v13

    move-object/from16 v82, v20

    move-object/from16 v7, v32

    move-object/from16 v13, v33

    move-object/from16 v102, v45

    move-object/from16 v53, v54

    move/from16 v9, v60

    move-object/from16 v54, v62

    move-object/from16 v32, v65

    move-object/from16 v6, v67

    move/from16 v12, v68

    move-wide/from16 v56, v71

    move-object/from16 v81, v76

    move-object/from16 v45, v93

    move-object/from16 v65, v95

    move-object/from16 v55, v98

    move-wide/from16 v58, v99

    move/from16 v76, v101

    const/16 v39, 0x4

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v68, v38

    move-object/from16 v62, v40

    move-object/from16 v38, v64

    move-object/from16 v28, v66

    move-object/from16 v64, v94

    move-wide/from16 v66, p1

    move-object/from16 p2, v5

    move-wide/from16 v4, v96

    goto/16 :goto_2ee8

    .line 130
    :sswitch_104c
    invoke-virtual {v11, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_1054

    goto/16 :goto_ef0

    .line 131
    :cond_1054
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->pendingUserPrompt:Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    if-nez v11, :cond_10c2

    .line 132
    new-instance v78, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    .line 133
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v73, v8

    const-string v8, "rfver_default_"

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v79

    .line 134
    const-string v80, "VERIFY_OUTCOME"

    .line 135
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "C\u1ea5u h\u00ecnh t\u1ed1i \u01b0u V\u00f2ng "

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v11, " \u0111\u00e3 k\u00edch ho\u1ea1t \u2014 m\u1eddi b\u1ea1n th\u1eed g\u1ecdi ho\u1eb7c m\u1edf m\u1ea1ng 4G/5G ki\u1ec3m tra th\u1ef1c t\u1ebf. M\u00e1y d\u00f9ng \u0111\u00e3 \u1ed5n ch\u01b0a?"

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v81

    .line 136
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    const-string v11, "\u2705 \u0110\u00e3 \u1ed5n \u0111\u1ecbnh, ch\u1ed1t c\u1ea5u h\u00ecnh n\u00e0y"

    move/from16 v74, v10

    const/4 v10, 0x4

    invoke-direct {v8, v13, v10, v11}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 137
    new-instance v10, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    const-string v11, "verify_voice_fail"

    move-object/from16 v75, v13

    const-string v13, "\ud83d\udcde Nghe g\u1ecdi v\u1eabn l\u1ed7i / thu\u00ea bao"

    move-object/from16 v84, v1

    const/16 v1, 0x8

    invoke-direct {v10, v11, v1, v13}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 138
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    const-string v11, "verify_data_fail"

    const-string v13, "\ud83c\udf10 M\u1ea1ng 4G/5G v\u1eabn ch\u1eadm / treo"

    invoke-direct {v1, v11, v0, v13}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 139
    new-instance v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    const-string v13, "verify_indoor_move"

    move-object/from16 v85, v7

    const-string v7, "\ud83c\udfe0 T\u00f4i v\u1eeba v\u00e0o g\u00f3c s\u00f3ng y\u1ebfu h\u01a1n, \u0111o l\u1ea1i"

    invoke-direct {v11, v13, v0, v7}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    filled-new-array {v8, v10, v1, v11}, [Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    move-result-object v0

    .line 140
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v82

    const/16 v83, 0x12c

    .line 141
    invoke-direct/range {v78 .. v83}, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V

    move-object/from16 v11, v78

    goto :goto_10cc

    :cond_10c2
    move-object/from16 v84, v1

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move/from16 v74, v10

    move-object/from16 v75, v13

    .line 142
    :goto_10cc
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->promptId:Ljava/lang/String;

    .line 143
    invoke-virtual {v15, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10da

    :cond_10d4
    :goto_10d4
    move-object/from16 v33, v3

    move-object/from16 v55, v98

    goto/16 :goto_37a5

    .line 144
    :cond_10da
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_10e1

    goto :goto_1106

    .line 145
    :cond_10e1
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_10e5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1106

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    .line 146
    iget-object v7, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->role:Ljava/lang/String;

    .line 147
    invoke-static {v7, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_10e5

    .line 148
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->textVi:Ljava/lang/String;

    .line 149
    iget-object v7, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->questionVi:Ljava/lang/String;

    .line 150
    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10e5

    :goto_1103
    move-object/from16 v111, v5

    goto :goto_1118

    .line 151
    :cond_1106
    :goto_1106
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    .line 152
    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->questionVi:Ljava/lang/String;

    .line 153
    invoke-direct {v0, v14, v4, v1}, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    invoke-static {v5, v0}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    const/16 v1, 0x10

    invoke-static {v1, v0}, Lkotlin/collections/CollectionsKt;->takeLast(ILjava/util/List;)Ljava/util/List;

    move-result-object v5

    goto :goto_1103

    .line 154
    :goto_1118
    iget v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->idleAutoCommitSec:I

    const/16 v1, 0x1e

    const/16 v5, 0x384

    .line 155
    invoke-static {v0, v1, v5}, Lkotlin/UnsignedKt;->coerceIn(III)I

    move-result v0

    int-to-long v0, v0

    mul-long v0, v0, v42

    .line 156
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    add-long v13, v7, v0

    .line 157
    new-instance v102, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 158
    const-string v105, "AWAITING_USER_VERIFY"

    .line 159
    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v106

    move-wide/from16 v55, v7

    .line 160
    div-long v7, v0, v42

    long-to-int v5, v7

    invoke-static {v5}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v113

    .line 161
    invoke-static/range {v53 .. v53}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v120

    const v121, 0x1fe2e7

    const/16 v103, 0x0

    const/16 v104, 0x0

    const/16 v107, 0x0

    const/16 v108, 0x0

    const/16 v109, 0x0

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v116, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    move-object/from16 v110, v11

    .line 162
    invoke-direct/range {v102 .. v121}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v5, v102

    move-object/from16 v7, v112

    .line 163
    invoke-virtual {v3, v5}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 164
    new-instance v5, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 165
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V
    :try_end_1170
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f0c .. :try_end_1170} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_f0c .. :try_end_1170} :catch_dfe
    .catchall {:try_start_f0c .. :try_end_1170} :catchall_dfb

    move/from16 v146, v4

    move-object/from16 v137, v6

    move-object/from16 v134, v7

    move-object/from16 v78, v9

    move-object/from16 v79, v12

    move/from16 v138, v60

    move-object/from16 v7, v62

    move-object/from16 v9, v64

    move-object/from16 v8, v67

    move/from16 v143, v68

    move-object/from16 v11, v69

    move-object/from16 v135, v70

    move-wide/from16 v139, v71

    move/from16 v145, v74

    move-object/from16 v136, v84

    move-object/from16 v6, v85

    move-object/from16 v12, v94

    move-object/from16 v10, v95

    move-wide/from16 v57, v96

    move-object/from16 v64, v98

    move-wide/from16 v141, v99

    move/from16 v144, v101

    move-object/from16 v133, v111

    move-wide/from16 v59, p1

    move-object v4, v2

    move-object/from16 v62, v5

    move-wide/from16 p1, v13

    move/from16 v5, v49

    move-object/from16 v13, v63

    move-object/from16 v2, v65

    move-object/from16 v14, v93

    move-object/from16 v63, v110

    move-object/from16 v65, v15

    move-object/from16 v15, v54

    move-wide/from16 v53, v55

    move-wide/from16 v55, v0

    move-object/from16 v1, v66

    const/4 v0, -0x1

    .line 166
    :goto_11ba
    :try_start_11ba
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v66

    check-cast v66, Ljava/lang/Number;

    invoke-virtual/range {v66 .. v66}, Ljava/lang/Number;->longValue()J

    move-result-wide v66
    :try_end_11c4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11ba .. :try_end_11c4} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_11ba .. :try_end_11c4} :catch_2026
    .catchall {:try_start_11ba .. :try_end_11c4} :catchall_2022

    cmp-long v66, v66, p1

    if-gez v66, :cond_186e

    .line 167
    :try_start_11c8
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v66

    check-cast v66, Ljava/lang/Number;

    invoke-virtual/range {v66 .. v66}, Ljava/lang/Number;->longValue()J

    move-result-wide v66

    sub-long v66, p1, v66

    const-wide/16 v68, 0x3e7

    add-long v66, v66, v68

    move-object/from16 v68, v6

    move-object/from16 v69, v7

    div-long v6, v66, v42

    long-to-int v6, v6

    move/from16 v7, v49

    invoke-static {v6, v7}, Lkotlin/UnsignedKt;->coerceAtLeast(II)I

    move-result v6
    :try_end_11e5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11c8 .. :try_end_11e5} :catch_1819
    .catch Ljava/lang/Exception; {:try_start_11c8 .. :try_end_11e5} :catch_1862
    .catchall {:try_start_11c8 .. :try_end_11e5} :catchall_1807

    if-eq v6, v0, :cond_1223

    .line 168
    :try_start_11e7
    new-instance v80, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    invoke-static {v6}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v91

    const/16 v98, 0x0

    const v99, 0x3fefff

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v86, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v89, 0x0

    const/16 v90, 0x0

    const/16 v92, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v95, 0x0

    const/16 v96, 0x0

    const/16 v97, 0x0

    invoke-direct/range {v80 .. v99}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v80

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V
    :try_end_121a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11e7 .. :try_end_121a} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_11e7 .. :try_end_121a} :catch_121c
    .catchall {:try_start_11e7 .. :try_end_121a} :catchall_dfb

    move v7, v6

    goto :goto_1224

    :catch_121c
    move-exception v0

    move-object/from16 v28, v1

    move-object v1, v2

    :goto_1220
    move-object v8, v12

    goto/16 :goto_3812

    :cond_1223
    move v7, v0

    .line 169
    :goto_1224
    :try_start_1224
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$rfSpec:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

    .line 170
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;->pollUserReplyCommand:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 171
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;
    :try_end_122e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1224 .. :try_end_122e} :catch_185e
    .catch Ljava/lang/Exception; {:try_start_1224 .. :try_end_122e} :catch_1850
    .catchall {:try_start_1224 .. :try_end_122e} :catchall_184c

    if-eqz v0, :cond_16b5

    move/from16 v66, v6

    .line 172
    :try_start_1232
    iget-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->quickRecheckOnly:Z
    :try_end_1234
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1232 .. :try_end_1234} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_1232 .. :try_end_1234} :catch_165e
    .catchall {:try_start_1232 .. :try_end_1234} :catchall_dfb

    if-eqz v6, :cond_1668

    const/4 v6, 0x3

    if-ge v5, v6, :cond_124c

    add-int/lit8 v5, v5, 0x1

    .line 173
    :try_start_123b
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v70
    :try_end_1245
    .catch Ljava/util/concurrent/CancellationException; {:try_start_123b .. :try_end_1245} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_123b .. :try_end_1245} :catch_121c
    .catchall {:try_start_123b .. :try_end_1245} :catchall_dfb

    add-long v70, v70, v55

    move/from16 v67, v7

    move-wide/from16 v6, v70

    goto :goto_1250

    :cond_124c
    move/from16 v67, v7

    move-wide/from16 v6, p1

    .line 174
    :goto_1250
    :try_start_1250
    new-instance v80, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 175
    sget-object v92, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/16 v98, 0x0

    const v99, 0x3fdfff

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v86, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v89, 0x0

    const/16 v90, 0x0

    const/16 v91, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v95, 0x0

    const/16 v96, 0x0

    const/16 v97, 0x0

    .line 176
    invoke-direct/range {v80 .. v99}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v80

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 177
    const-string v0, "\ud83d\udd04 \u0110ang \u0111o ki\u1ec3m tra l\u1ea1i t\u1ed1c \u0111\u1ed9 4G/5G th\u1ef1c t\u1ebf & \u0111\u1ed9 \u1ed5n \u0111\u1ecbnh \u0111\u01b0\u1eddng truy\u1ec1n ngay th\u1eddi \u0111i\u1ec3m hi\u1ec7n t\u1ea1i..."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_1286
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1250 .. :try_end_1286} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_1250 .. :try_end_1286} :catch_165e
    .catchall {:try_start_1250 .. :try_end_1286} :catchall_dfb

    .line 178
    :try_start_1286
    iput-object v4, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    iput-object v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v2, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    iput-object v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    iput-object v13, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    iput-object v10, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;
    :try_end_129c
    .catchall {:try_start_1286 .. :try_end_129c} :catchall_14c2

    move-object/from16 v113, v11

    move-object/from16 v11, v68

    :try_start_12a0
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;
    :try_end_12a2
    .catchall {:try_start_12a0 .. :try_end_12a2} :catchall_14be

    move-object/from16 v68, v11

    move-object/from16 v11, v69

    :try_start_12a6
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;
    :try_end_12a8
    .catchall {:try_start_12a6 .. :try_end_12a8} :catchall_14ba

    move-object/from16 v69, v11

    move-object/from16 v11, v65

    :try_start_12ac
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;
    :try_end_12ae
    .catchall {:try_start_12ac .. :try_end_12ae} :catchall_14b6

    move-object/from16 v65, v11

    move-object/from16 v11, v64

    :try_start_12b2
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
    :try_end_12b4
    .catchall {:try_start_12b2 .. :try_end_12b4} :catchall_14a8

    move-object/from16 v64, v11

    move-object/from16 v11, v133

    :try_start_12b8
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;
    :try_end_12ba
    .catchall {:try_start_12b8 .. :try_end_12ba} :catchall_149a

    move-object/from16 v70, v11

    move-object/from16 v11, v134

    :try_start_12be
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;
    :try_end_12c0
    .catchall {:try_start_12be .. :try_end_12c0} :catchall_148c

    move-object/from16 v71, v11

    move-object/from16 v11, v135

    :try_start_12c4
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;
    :try_end_12c6
    .catchall {:try_start_12c4 .. :try_end_12c6} :catchall_147e

    move-object/from16 v72, v11

    move-object/from16 v11, v136

    :try_start_12ca
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;
    :try_end_12cc
    .catchall {:try_start_12ca .. :try_end_12cc} :catchall_1470

    move-object/from16 v74, v11

    move-object/from16 v11, v137

    :try_start_12d0
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;
    :try_end_12d2
    .catchall {:try_start_12d0 .. :try_end_12d2} :catchall_146c

    move-object/from16 v80, v11

    move-object/from16 v11, v63

    :try_start_12d6
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;
    :try_end_12d8
    .catchall {:try_start_12d6 .. :try_end_12d8} :catchall_1449

    move-object/from16 v63, v11

    move-object/from16 v11, v62

    :try_start_12dc
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;
    :try_end_12de
    .catchall {:try_start_12dc .. :try_end_12de} :catchall_1445

    move-object/from16 v62, v10

    const/4 v10, 0x0

    :try_start_12e1
    iput-object v10, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;
    :try_end_12e3
    .catchall {:try_start_12e1 .. :try_end_12e3} :catchall_143b

    move/from16 v10, v138

    :try_start_12e5
    iput-boolean v10, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z
    :try_end_12e7
    .catchall {:try_start_12e5 .. :try_end_12e7} :catchall_1435

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-wide/from16 v12, v59

    :try_start_12ed
    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J
    :try_end_12ef
    .catchall {:try_start_12ed .. :try_end_12ef} :catchall_1431

    move-wide/from16 v59, v12

    move-wide/from16 v12, v57

    :try_start_12f3
    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J
    :try_end_12f5
    .catchall {:try_start_12f3 .. :try_end_12f5} :catchall_1429

    move-wide/from16 v57, v12

    move-wide/from16 v12, v139

    :try_start_12f9
    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J
    :try_end_12fb
    .catchall {:try_start_12f9 .. :try_end_12fb} :catchall_1421

    move-wide/from16 v83, v12

    move-wide/from16 v12, v141

    :try_start_12ff
    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J
    :try_end_1301
    .catchall {:try_start_12ff .. :try_end_1301} :catchall_1419

    move-wide/from16 v85, v12

    move/from16 v12, v143

    :try_start_1305
    iput v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I
    :try_end_1307
    .catchall {:try_start_1305 .. :try_end_1307} :catchall_1411

    move/from16 v13, v144

    :try_start_1309
    iput v13, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I
    :try_end_130b
    .catchall {:try_start_1309 .. :try_end_130b} :catchall_1405

    move/from16 v87, v13

    move/from16 v13, v146

    :try_start_130f
    iput v13, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I
    :try_end_1311
    .catchall {:try_start_130f .. :try_end_1311} :catchall_13fb

    move/from16 v88, v13

    move/from16 v13, v145

    :try_start_1315
    iput v13, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I
    :try_end_1317
    .catchall {:try_start_1315 .. :try_end_1317} :catchall_13f5

    move/from16 v89, v12

    move/from16 v90, v13

    move-wide/from16 v12, v55

    :try_start_131d
    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J
    :try_end_131f
    .catchall {:try_start_131d .. :try_end_131f} :catchall_13ef

    move-wide/from16 v55, v12

    move-wide/from16 v12, v53

    :try_start_1323
    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    iput-wide v6, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    iput v5, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I
    :try_end_1329
    .catchall {:try_start_1323 .. :try_end_1329} :catchall_13e9

    move-wide/from16 v53, v6

    move/from16 v6, v67

    :try_start_132d
    iput v6, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I

    move/from16 v0, v66

    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$6:I

    const/4 v7, 0x0

    iput v7, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$7:I

    const/16 v7, 0x8

    iput v7, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    move/from16 v7, v50

    invoke-virtual {v3, v7, v8}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->captureFreshDiagnosticSnapshot(ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/io/Serializable;

    move-result-object v0
    :try_end_1340
    .catchall {:try_start_132d .. :try_end_1340} :catchall_13d5

    move-object/from16 v7, v79

    if-ne v0, v7, :cond_1347

    :goto_1344
    move-object v8, v7

    goto/16 :goto_3710

    :cond_1347
    move-wide/from16 v91, v12

    move-wide/from16 v66, v53

    move-wide/from16 v54, v55

    move-object/from16 v12, v64

    move-object/from16 v13, v80

    move-object/from16 v80, v81

    move-object/from16 v81, v82

    move/from16 v56, v5

    move/from16 v53, v6

    move-object/from16 v6, v65

    move-object/from16 v5, v68

    move/from16 v68, v10

    move-wide/from16 v64, v57

    move/from16 v58, v88

    move-object/from16 v57, v11

    move-wide/from16 v10, v85

    move-object/from16 v85, v1

    move-object/from16 v1, v72

    move-object/from16 v72, v8

    move-wide/from16 v214, v83

    move-object/from16 v83, v9

    goto/16 :goto_55d

    :goto_1373
    :try_start_1373
    check-cast v0, Ljava/lang/String;
    :try_end_1375
    .catchall {:try_start_1373 .. :try_end_1375} :catchall_13ad

    move-wide/from16 v139, v8

    move-wide/from16 v141, v10

    move-object/from16 v137, v13

    move/from16 v146, v58

    move-object/from16 v10, v62

    move/from16 v138, v68

    move-object/from16 v13, v80

    move-object/from16 v9, v83

    move/from16 v68, v56

    move-object/from16 v62, v57

    move-wide/from16 v57, v64

    move-object/from16 v65, v6

    move-object/from16 v64, v12

    move-wide/from16 v55, v54

    move-object/from16 v12, v81

    move-object v6, v5

    move-object/from16 p2, v2

    move-object/from16 v133, v70

    move-object/from16 v8, v72

    move-object/from16 p1, v85

    move/from16 v144, v87

    move/from16 v143, v89

    move/from16 v145, v90

    move-object/from16 v11, v113

    move-object v2, v1

    move-object/from16 v1, v71

    move-object/from16 v54, v4

    move-object/from16 v4, v74

    goto/16 :goto_14f9

    :catchall_13ad
    move-exception v0

    move-wide/from16 v214, v8

    move-object/from16 v9, v83

    move-wide/from16 v83, v214

    move/from16 v8, v56

    move/from16 v88, v58

    move-object/from16 v82, v81

    move-wide/from16 v55, v54

    move-object/from16 v81, v80

    move-object/from16 v80, v13

    move/from16 v214, v68

    move-object/from16 v68, v5

    move-wide/from16 v215, v64

    move-object/from16 v65, v6

    move-wide v5, v10

    move-object/from16 v64, v12

    move-object/from16 v11, v57

    move-wide/from16 v57, v215

    move/from16 v10, v214

    move-wide/from16 v12, v91

    goto/16 :goto_14c6

    :catchall_13d5
    move-exception v0

    :goto_13d6
    move-object/from16 v7, v79

    :goto_13d8
    move-wide/from16 v66, v53

    move/from16 v53, v6

    move-wide/from16 v214, v85

    move-object/from16 v85, v1

    move-object/from16 v1, v72

    move-object/from16 v72, v8

    move v8, v5

    move-wide/from16 v5, v214

    goto/16 :goto_14c6

    :catchall_13e9
    move-exception v0

    :goto_13ea
    move-wide/from16 v53, v6

    move/from16 v6, v67

    goto :goto_13d6

    :catchall_13ef
    move-exception v0

    move-wide/from16 v55, v12

    :goto_13f2
    move-wide/from16 v12, v53

    goto :goto_13ea

    :catchall_13f5
    move-exception v0

    move/from16 v89, v12

    move/from16 v90, v13

    goto :goto_13f2

    :catchall_13fb
    move-exception v0

    move/from16 v89, v12

    move/from16 v88, v13

    move-wide/from16 v12, v53

    move/from16 v90, v145

    goto :goto_13ea

    :catchall_1405
    move-exception v0

    move/from16 v89, v12

    move/from16 v87, v13

    move-wide/from16 v12, v53

    :goto_140c
    move/from16 v90, v145

    move/from16 v88, v146

    goto :goto_13ea

    :catchall_1411
    move-exception v0

    move/from16 v89, v12

    move-wide/from16 v12, v53

    :goto_1416
    move/from16 v87, v144

    goto :goto_140c

    :catchall_1419
    move-exception v0

    move-wide/from16 v85, v12

    move-wide/from16 v12, v53

    :goto_141e
    move/from16 v89, v143

    goto :goto_1416

    :catchall_1421
    move-exception v0

    move-wide/from16 v83, v12

    move-wide/from16 v12, v53

    :goto_1426
    move-wide/from16 v85, v141

    goto :goto_141e

    :catchall_1429
    move-exception v0

    move-wide/from16 v57, v12

    :goto_142c
    move-wide/from16 v12, v53

    :goto_142e
    move-wide/from16 v83, v139

    goto :goto_1426

    :catchall_1431
    move-exception v0

    move-wide/from16 v59, v12

    goto :goto_142c

    :catchall_1435
    move-exception v0

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    goto :goto_142c

    :catchall_143b
    move-exception v0

    :goto_143c
    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-wide/from16 v12, v53

    move/from16 v10, v138

    goto :goto_142e

    :catchall_1445
    move-exception v0

    move-object/from16 v62, v10

    goto :goto_143c

    :catchall_1449
    move-exception v0

    move-object/from16 v63, v11

    :goto_144c
    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-wide/from16 v12, v53

    move-object/from16 v11, v62

    :goto_1454
    move-wide/from16 v83, v139

    move-wide/from16 v85, v141

    move/from16 v89, v143

    move/from16 v87, v144

    move/from16 v90, v145

    move/from16 v88, v146

    move-wide/from16 v53, v6

    move-object/from16 v62, v10

    move/from16 v6, v67

    move-object/from16 v7, v79

    move/from16 v10, v138

    goto/16 :goto_13d8

    :catchall_146c
    move-exception v0

    move-object/from16 v80, v11

    goto :goto_144c

    :catchall_1470
    move-exception v0

    move-object/from16 v74, v11

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-wide/from16 v12, v53

    move-object/from16 v11, v62

    :goto_147b
    move-object/from16 v80, v137

    goto :goto_1454

    :catchall_147e
    move-exception v0

    move-object/from16 v72, v11

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-wide/from16 v12, v53

    move-object/from16 v11, v62

    :goto_1489
    move-object/from16 v74, v136

    goto :goto_147b

    :catchall_148c
    move-exception v0

    move-object/from16 v71, v11

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-wide/from16 v12, v53

    move-object/from16 v11, v62

    :goto_1497
    move-object/from16 v72, v135

    goto :goto_1489

    :catchall_149a
    move-exception v0

    move-object/from16 v70, v11

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-wide/from16 v12, v53

    move-object/from16 v11, v62

    :goto_14a5
    move-object/from16 v71, v134

    goto :goto_1497

    :catchall_14a8
    move-exception v0

    move-object/from16 v64, v11

    :goto_14ab
    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-wide/from16 v12, v53

    move-object/from16 v11, v62

    move-object/from16 v70, v133

    goto :goto_14a5

    :catchall_14b6
    move-exception v0

    move-object/from16 v65, v11

    goto :goto_14ab

    :catchall_14ba
    move-exception v0

    move-object/from16 v69, v11

    goto :goto_14ab

    :catchall_14be
    move-exception v0

    move-object/from16 v68, v11

    goto :goto_14ab

    :catchall_14c2
    move-exception v0

    move-object/from16 v113, v11

    goto :goto_14ab

    .line 179
    :goto_14c6
    :try_start_14c6
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0
    :try_end_14ca
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14c6 .. :try_end_14ca} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_14c6 .. :try_end_14ca} :catch_1656
    .catchall {:try_start_14c6 .. :try_end_14ca} :catchall_dfb

    move-wide/from16 v141, v5

    move/from16 v138, v10

    move-wide/from16 v91, v12

    move-object/from16 v10, v62

    move-object/from16 v6, v68

    move-object/from16 v137, v80

    move-object/from16 v13, v81

    move-object/from16 v12, v82

    move-wide/from16 v139, v83

    move/from16 v146, v88

    move/from16 v68, v8

    move-object/from16 v62, v11

    move-object/from16 p2, v2

    move-object/from16 v54, v4

    move-object/from16 v133, v70

    move-object/from16 v4, v74

    move-object/from16 p1, v85

    move/from16 v144, v87

    move/from16 v143, v89

    move/from16 v145, v90

    move-object v2, v1

    move-object/from16 v1, v71

    move-object/from16 v8, v72

    move-object/from16 v11, v113

    .line 180
    :goto_14f9
    :try_start_14f9
    instance-of v5, v0, Lkotlin/Result$Failure;

    if-eqz v5, :cond_14fe

    const/4 v0, 0x0

    .line 181
    :cond_14fe
    check-cast v0, Ljava/lang/String;
    :try_end_1500
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14f9 .. :try_end_1500} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_14f9 .. :try_end_1500} :catch_1574
    .catchall {:try_start_14f9 .. :try_end_1500} :catchall_dfb

    if-eqz v0, :cond_151d

    .line 182
    :try_start_1502
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1507
    .catchall {:try_start_1502 .. :try_end_1507} :catchall_1509

    move-object v0, v5

    goto :goto_150e

    :catchall_1509
    move-exception v0

    :try_start_150a
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 183
    :goto_150e
    instance-of v5, v0, Lkotlin/Result$Failure;

    if-eqz v5, :cond_1513

    const/4 v0, 0x0

    .line 184
    :cond_1513
    check-cast v0, Lorg/json/JSONObject;

    goto :goto_151e

    :catch_1516
    move-exception v0

    :goto_1517
    move-object/from16 v28, p1

    move-object/from16 v1, p2

    goto/16 :goto_1220

    :cond_151d
    const/4 v0, 0x0

    :goto_151e
    if-eqz v0, :cond_1527

    .line 185
    const-string v5, "radio_health"

    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v5

    goto :goto_1528

    :cond_1527
    const/4 v5, 0x0

    :goto_1528
    if-eqz v0, :cond_1533

    move-object/from16 v70, v6

    .line 186
    const-string v6, "pdn_health"

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    goto :goto_1536

    :cond_1533
    move-object/from16 v70, v6

    const/4 v6, 0x0

    :goto_1536
    if-eqz v0, :cond_1541

    move-object/from16 v79, v7

    move-object/from16 v7, v78

    .line 187
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    goto :goto_1546

    :cond_1541
    move-object/from16 v79, v7

    move-object/from16 v7, v78

    const/4 v0, 0x0

    :goto_1546
    if-eqz v5, :cond_1556

    move-object/from16 v78, v7

    move-object/from16 v7, v45

    move-object/from16 v45, v8

    const/16 v8, -0x3e7

    .line 188
    invoke-virtual {v5, v7, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v5
    :try_end_1554
    .catch Ljava/util/concurrent/CancellationException; {:try_start_150a .. :try_end_1554} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_150a .. :try_end_1554} :catch_1516
    .catchall {:try_start_150a .. :try_end_1554} :catchall_dfb

    move v8, v5

    goto :goto_155e

    :cond_1556
    move-object/from16 v78, v7

    move-object/from16 v7, v45

    move-object/from16 v45, v8

    const/16 v8, -0x3e7

    :goto_155e
    if-eqz v6, :cond_1578

    .line 189
    :try_start_1560
    const-string v5, "inet_loss_pct"
    :try_end_1562
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1560 .. :try_end_1562} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_1560 .. :try_end_1562} :catch_1574
    .catchall {:try_start_1560 .. :try_end_1562} :catchall_dfb

    move-object/from16 v71, v9

    const/4 v9, -0x1

    :try_start_1565
    invoke-virtual {v6, v5, v9}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v5

    goto :goto_157b

    :catch_156a
    move-exception v0

    move-object/from16 v28, p1

    move-object/from16 v1, p2

    move-object v8, v12

    move-object/from16 v9, v71

    goto/16 :goto_3812

    :catch_1574
    move-exception v0

    move-object/from16 v71, v9

    goto :goto_1517

    :cond_1578
    move-object/from16 v71, v9

    const/4 v5, -0x1

    :goto_157b
    if-eqz v0, :cond_1589

    move-object/from16 v6, v40

    const/4 v9, -0x1

    .line 190
    invoke-virtual {v0, v6, v9}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v52

    move/from16 v40, v5

    move/from16 v5, v52

    goto :goto_158f

    :cond_1589
    move-object/from16 v6, v40

    const/4 v9, -0x1

    move/from16 v40, v5

    move v5, v9

    :goto_158f
    if-eqz v0, :cond_159a

    move-object/from16 v102, v7

    move-object/from16 v7, v33

    .line 191
    invoke-virtual {v0, v7, v9}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    goto :goto_159f

    :cond_159a
    move-object/from16 v102, v7

    move-object/from16 v7, v33

    const/4 v0, -0x1

    :goto_159f
    if-ltz v5, :cond_15a3

    .line 192
    iput v5, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    :cond_15a3
    if-ltz v0, :cond_15a7

    .line 193
    iput v0, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    :cond_15a7
    if-nez v1, :cond_15bd

    .line 194
    new-instance v80, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    const/16 v85, 0x0

    const/16 v86, 0xff

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    invoke-direct/range {v80 .. v86}, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;-><init>(ZIIIII)V

    :goto_15ba
    const/16 v9, -0x3e7

    goto :goto_15c0

    :cond_15bd
    move-object/from16 v80, v1

    goto :goto_15ba

    :goto_15c0
    if-le v8, v9, :cond_15c5

    :goto_15c2
    move/from16 v82, v8

    goto :goto_15cc

    :cond_15c5
    if-eqz v1, :cond_15ca

    .line 195
    iget v8, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;->postRsrp:I

    goto :goto_15c2

    :cond_15ca
    const/16 v82, -0x3e7

    :goto_15cc
    if-ltz v40, :cond_15d1

    move/from16 v81, v40

    goto :goto_15da

    :cond_15d1
    if-eqz v1, :cond_15d8

    .line 196
    iget v8, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;->postLossPct:I

    move/from16 v81, v8

    goto :goto_15da

    :cond_15d8
    const/16 v81, -0x1

    :goto_15da
    if-ltz v5, :cond_15df

    :goto_15dc
    move/from16 v83, v5

    goto :goto_15e7

    :cond_15df
    if-eqz v1, :cond_15e4

    .line 197
    iget v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;->dlKbps:I

    goto :goto_15dc

    .line 198
    :cond_15e4
    iget v5, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    goto :goto_15dc

    :goto_15e7
    if-ltz v0, :cond_15ec

    :goto_15e9
    move/from16 v84, v0

    goto :goto_15f4

    :cond_15ec
    if-eqz v1, :cond_15f1

    .line 199
    iget v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;->ulKbps:I

    goto :goto_15e9

    .line 200
    :cond_15f1
    iget v0, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    goto :goto_15e9

    :goto_15f4
    const/16 v85, 0x8b

    .line 201
    invoke-static/range {v80 .. v85}, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;->copy$default(Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;IIIII)Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-result-object v113

    .line 202
    const-string v0, "\u2713 \u0110\u00e3 ho\u00e0n t\u1ea5t \u0111o ki\u1ec3m tra l\u1ea1i t\u00edn hi\u1ec7u s\u00f3ng & \u0111\u1ed9 \u1ed5n \u0111\u1ecbnh \u0111\u01b0\u1eddng truy\u1ec1n (Wi\u2011Fi gi\u1eef nguy\u00ean)."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 203
    new-instance v103, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 204
    sget-object v115, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v121, 0x0

    const v122, 0x3fd7ff

    const/16 v104, 0x0

    const/16 v105, 0x0

    const/16 v106, 0x0

    const/16 v107, 0x0

    const/16 v108, 0x0

    const/16 v109, 0x0

    const/16 v110, 0x0

    const/16 v111, 0x0

    const/16 v112, 0x0

    const/16 v114, 0x0

    const/16 v116, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v120, 0x0

    .line 205
    invoke-direct/range {v103 .. v122}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v103

    .line 206
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V
    :try_end_162e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1565 .. :try_end_162e} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_1565 .. :try_end_162e} :catch_156a
    .catchall {:try_start_1565 .. :try_end_162e} :catchall_dfb

    move-object/from16 v1, p1

    move-object/from16 v135, v2

    move-object/from16 v136, v4

    move-object/from16 v40, v6

    move-object/from16 v33, v7

    move-object/from16 v8, v45

    move/from16 v0, v53

    move-object/from16 v4, v54

    move/from16 v5, v68

    move-object/from16 v7, v69

    move-object/from16 v6, v70

    move-object/from16 v9, v71

    move-wide/from16 v53, v91

    move-object/from16 v45, v102

    move-object/from16 v134, v113

    const/16 v49, 0x0

    const/16 v50, 0x1

    move-object/from16 v2, p2

    move-wide/from16 p1, v66

    goto/16 :goto_11ba

    :catch_1656
    move-exception v0

    move-object v1, v2

    move-object/from16 v8, v82

    move-object/from16 v28, v85

    goto/16 :goto_3812

    :catch_165e
    move-exception v0

    move-object/from16 v82, v12

    :goto_1661
    move-object/from16 v28, v1

    move-object v1, v2

    :goto_1664
    move-object/from16 v8, v82

    goto/16 :goto_3812

    :cond_1668
    move v6, v7

    move-object/from16 v113, v11

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-object/from16 v7, v40

    move-object/from16 v102, v45

    move-wide/from16 v12, v53

    move-object/from16 v11, v62

    move-object/from16 v70, v133

    move-object/from16 v71, v134

    move-object/from16 v72, v135

    move-object/from16 v74, v136

    move-object/from16 v80, v137

    move-wide/from16 v83, v139

    move-wide/from16 v85, v141

    move/from16 v89, v143

    move/from16 v87, v144

    move/from16 v90, v145

    move/from16 v88, v146

    move-object/from16 v62, v10

    move/from16 v10, v138

    .line 207
    :try_start_1691
    iput-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;
    :try_end_1693
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1691 .. :try_end_1693} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_1691 .. :try_end_1693} :catch_16b3
    .catchall {:try_start_1691 .. :try_end_1693} :catchall_dfb

    move-object/from16 v54, v2

    move-object/from16 v112, v3

    move-object/from16 v66, v4

    move-object/from16 v40, v7

    move-object/from16 v53, v9

    move-object/from16 v45, v14

    move-wide/from16 v3, v55

    move-object/from16 v9, v63

    move-object/from16 v14, v70

    move/from16 v2, v88

    move-object/from16 v63, v1

    move-wide/from16 v55, v12

    move/from16 v1, v90

    :goto_16ad
    move-object/from16 v7, v79

    move-wide/from16 v12, p1

    goto/16 :goto_18ab

    :catch_16b3
    move-exception v0

    goto :goto_1661

    :cond_16b5
    move v0, v6

    move v6, v7

    move-object/from16 v113, v11

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-object/from16 v102, v45

    move-wide/from16 v12, v53

    move-object/from16 v11, v62

    move-object/from16 v70, v133

    move-object/from16 v71, v134

    move-object/from16 v72, v135

    move-object/from16 v74, v136

    move-object/from16 v80, v137

    move-wide/from16 v83, v139

    move-wide/from16 v85, v141

    move/from16 v89, v143

    move/from16 v87, v144

    move/from16 v90, v145

    move/from16 v88, v146

    move-object/from16 v62, v10

    move/from16 v10, v138

    .line 208
    :try_start_16dd
    invoke-static/range {v25 .. v26}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    move-result-object v7

    iput-object v4, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    iput-object v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v2, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_16ef
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16dd .. :try_end_16ef} :catch_1819
    .catch Ljava/lang/Exception; {:try_start_16dd .. :try_end_16ef} :catch_1840
    .catchall {:try_start_16dd .. :try_end_16ef} :catchall_1807

    move-object/from16 v45, v14

    move-object/from16 v14, v82

    :try_start_16f3
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;
    :try_end_16f5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16f3 .. :try_end_16f5} :catch_1819
    .catch Ljava/lang/Exception; {:try_start_16f3 .. :try_end_16f5} :catch_1834
    .catchall {:try_start_16f3 .. :try_end_16f5} :catchall_1807

    move-object/from16 v82, v14

    move-object/from16 v14, v81

    :try_start_16f9
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v81, v14

    move-object/from16 v14, v62

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v62, v14

    move-object/from16 v14, v113

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v113, v14

    move-object/from16 v14, v68

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v68, v14

    move-object/from16 v14, v69

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v69, v14

    move-object/from16 v14, v65

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v65, v14

    move-object/from16 v14, v64

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v64, v14

    move-object/from16 v14, v70

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;
    :try_end_1725
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16f9 .. :try_end_1725} :catch_1819
    .catch Ljava/lang/Exception; {:try_start_16f9 .. :try_end_1725} :catch_1828
    .catchall {:try_start_16f9 .. :try_end_1725} :catchall_1807

    move-object/from16 v53, v9

    move-object/from16 v9, v71

    :try_start_1729
    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v71, v9

    move-object/from16 v9, v72

    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v72, v9

    move-object/from16 v9, v74

    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v74, v9

    move-object/from16 v9, v80

    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    move-object/from16 v80, v9

    move-object/from16 v9, v63

    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;
    :try_end_1745
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1729 .. :try_end_1745} :catch_1819
    .catch Ljava/lang/Exception; {:try_start_1729 .. :try_end_1745} :catch_1822
    .catchall {:try_start_1729 .. :try_end_1745} :catchall_1807

    move-object/from16 v54, v2

    const/4 v2, 0x0

    :try_start_1748
    iput-object v2, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    iput-boolean v10, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z
    :try_end_174c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1748 .. :try_end_174c} :catch_1819
    .catch Ljava/lang/Exception; {:try_start_1748 .. :try_end_174c} :catch_181e
    .catchall {:try_start_1748 .. :try_end_174c} :catchall_1807

    move-object/from16 v63, v1

    move-wide/from16 v1, v59

    :try_start_1750
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v59, v1

    move-wide/from16 v1, v57

    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v57, v1

    move-wide/from16 v1, v83

    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v83, v1

    move-wide/from16 v1, v85

    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move-wide/from16 v85, v1

    move/from16 v1, v89

    iput v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v2, v87

    iput v2, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    move/from16 v87, v2

    move/from16 v2, v88

    iput v2, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v89, v1

    move/from16 v1, v90

    iput v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I
    :try_end_177a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1750 .. :try_end_177a} :catch_1819
    .catch Ljava/lang/Exception; {:try_start_1750 .. :try_end_177a} :catch_180c
    .catchall {:try_start_1750 .. :try_end_177a} :catchall_1807

    move-object/from16 v112, v3

    move-object/from16 v66, v4

    move-wide/from16 v3, v55

    :try_start_1780
    iput-wide v3, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J

    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    move-wide/from16 v55, v12

    move-wide/from16 v12, p1

    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    iput v5, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I

    iput v6, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I

    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$6:I

    const/16 v0, 0x9

    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    move/from16 v67, v6

    move-object/from16 v6, v32

    invoke-interface {v6, v7, v8}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_179c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1780 .. :try_end_179c} :catch_1802
    .catch Ljava/lang/Exception; {:try_start_1780 .. :try_end_179c} :catch_17f3
    .catchall {:try_start_1780 .. :try_end_179c} :catchall_17ee

    move-object/from16 v7, v79

    if-ne v0, v7, :cond_17a2

    goto/16 :goto_1344

    :cond_17a2
    move/from16 v145, v1

    move/from16 v146, v2

    move/from16 v138, v10

    move-object/from16 v133, v14

    move-object/from16 v14, v45

    move-object/from16 v2, v54

    move-object/from16 v10, v62

    move-object/from16 v1, v63

    move/from16 v0, v67

    move-object/from16 v134, v71

    move-object/from16 v135, v72

    move-object/from16 v136, v74

    move-object/from16 v137, v80

    move-object/from16 v80, v81

    move-object/from16 v81, v82

    move-wide/from16 v139, v83

    move-wide/from16 v141, v85

    move/from16 v144, v87

    move/from16 v143, v89

    move-object/from16 v63, v9

    move-object/from16 v62, v11

    move-object/from16 v9, v53

    move-wide/from16 v53, v55

    move-object/from16 v11, v113

    move-wide/from16 v55, v3

    move-object/from16 v4, v66

    move-object/from16 v3, v112

    :goto_17d8
    move-object/from16 v32, v6

    move-object/from16 v79, v7

    move-wide/from16 p1, v12

    move-object/from16 v6, v68

    move-object/from16 v7, v69

    move-object/from16 v13, v80

    move-object/from16 v12, v81

    move-object/from16 v45, v102

    const/16 v49, 0x0

    const/16 v50, 0x1

    goto/16 :goto_11ba

    :catchall_17ee
    move-exception v0

    :goto_17ef
    move-object/from16 v3, v112

    goto/16 :goto_3875

    :catch_17f3
    move-exception v0

    :goto_17f4
    move-object/from16 v14, v45

    move-object/from16 v9, v53

    move-object/from16 v1, v54

    move-object/from16 v28, v63

    move-object/from16 v8, v82

    move-object/from16 v3, v112

    goto/16 :goto_3812

    :catch_1802
    move-exception v0

    :goto_1803
    move-object/from16 v3, v112

    goto/16 :goto_3874

    :catchall_1807
    move-exception v0

    move-object/from16 v112, v3

    goto/16 :goto_3875

    :catch_180c
    move-exception v0

    :goto_180d
    move-object/from16 v112, v3

    :goto_180f
    move-object/from16 v14, v45

    move-object/from16 v9, v53

    :goto_1813
    move-object/from16 v1, v54

    move-object/from16 v28, v63

    goto/16 :goto_1664

    :catch_1819
    move-exception v0

    move-object/from16 v112, v3

    goto/16 :goto_3874

    :catch_181e
    move-exception v0

    move-object/from16 v63, v1

    goto :goto_180d

    :catch_1822
    move-exception v0

    move-object/from16 v63, v1

    move-object/from16 v54, v2

    goto :goto_180d

    :catch_1828
    move-exception v0

    move-object/from16 v63, v1

    move-object/from16 v54, v2

    move-object/from16 v112, v3

    move-object/from16 v53, v9

    :goto_1831
    move-object/from16 v14, v45

    goto :goto_1813

    :catch_1834
    move-exception v0

    move-object/from16 v63, v1

    move-object/from16 v54, v2

    move-object/from16 v112, v3

    move-object/from16 v53, v9

    move-object/from16 v82, v14

    goto :goto_1831

    :catch_1840
    move-exception v0

    move-object/from16 v63, v1

    move-object/from16 v54, v2

    move-object/from16 v112, v3

    move-object/from16 v53, v9

    :goto_1849
    move-object/from16 v45, v14

    goto :goto_1813

    :catchall_184c
    move-exception v0

    move-object/from16 v112, v3

    goto :goto_17ef

    :catch_1850
    move-exception v0

    move-object/from16 v63, v1

    move-object/from16 v54, v2

    move-object/from16 v112, v3

    move-object/from16 v53, v9

    move-object/from16 v82, v12

    move-object/from16 v45, v14

    goto :goto_17f4

    :catch_185e
    move-exception v0

    move-object/from16 v112, v3

    goto :goto_1803

    :catch_1862
    move-exception v0

    move-object/from16 v63, v1

    move-object/from16 v54, v2

    move-object/from16 v112, v3

    move-object/from16 v53, v9

    move-object/from16 v82, v12

    goto :goto_1849

    :cond_186e
    move-object/from16 v112, v3

    move-object/from16 v66, v4

    move-object/from16 v68, v6

    move-object/from16 v69, v7

    move-object/from16 v113, v11

    move-object/from16 v82, v12

    move-object/from16 v81, v13

    move-object/from16 v102, v45

    move-wide/from16 v3, v55

    move-object/from16 v11, v62

    move-object/from16 v71, v134

    move-object/from16 v72, v135

    move-object/from16 v74, v136

    move-object/from16 v80, v137

    move-wide/from16 v83, v139

    move-wide/from16 v85, v141

    move/from16 v89, v143

    move/from16 v87, v144

    move-object/from16 v62, v10

    move-object/from16 v45, v14

    move-wide/from16 v55, v53

    move-object/from16 v14, v133

    move/from16 v10, v138

    move-object/from16 v54, v2

    move-object/from16 v53, v9

    move-object/from16 v9, v63

    move/from16 v2, v146

    move-object/from16 v63, v1

    move/from16 v1, v145

    move v6, v0

    goto/16 :goto_16ad

    .line 209
    :goto_18ab
    :try_start_18ab
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v90

    move/from16 v67, v6

    move-object/from16 v79, v7

    sub-long v6, v90, v55

    move-wide/from16 v90, v12

    const-wide/16 v12, 0x0

    invoke-static {v6, v7, v12, v13}, Lkotlin/UnsignedKt;->coerceAtLeast(JJ)J

    move-result-wide v6

    move-wide/from16 v92, v3

    sub-long v3, v23, v57

    .line 210
    invoke-static {v3, v4, v12, v13}, Lkotlin/UnsignedKt;->coerceAtLeast(JJ)J

    move-result-wide v3

    .line 211
    invoke-static {v6, v7, v3, v4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v12

    move-wide/from16 p1, v12

    add-long v12, v57, p1

    move-wide/from16 v57, v3

    add-long v3, v59, p1

    .line 212
    iget-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-wide/from16 v59, v6

    if-nez v0, :cond_18df

    const/4 v6, 0x1

    goto :goto_18e0

    :cond_18df
    const/4 v6, 0x0

    .line 213
    :goto_18e0
    iget-object v0, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->options:Ljava/util/List;

    .line 214
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_18e6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7
    :try_end_18ea
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18ab .. :try_end_18ea} :catch_1f50
    .catch Ljava/lang/Exception; {:try_start_18ab .. :try_end_18ea} :catch_1f4a
    .catchall {:try_start_18ab .. :try_end_18ea} :catchall_1f46

    if-eqz v7, :cond_1908

    :try_start_18ec
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    .line 215
    iget-object v9, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->id:Ljava/lang/String;

    move-object/from16 v70, v7

    .line 216
    iget-object v7, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v7, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;

    if-eqz v7, :cond_1900

    .line 217
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->selectedOptionId:Ljava/lang/String;

    goto :goto_1901

    :cond_1900
    const/4 v7, 0x0

    .line 218
    :goto_1901
    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7
    :try_end_1905
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18ec .. :try_end_1905} :catch_1802
    .catch Ljava/lang/Exception; {:try_start_18ec .. :try_end_1905} :catch_17f3
    .catchall {:try_start_18ec .. :try_end_1905} :catchall_17ee

    if-eqz v7, :cond_18e6

    goto :goto_190a

    :cond_1908
    const/16 v70, 0x0

    :goto_190a
    :try_start_190a
    move-object/from16 v0, v70

    check-cast v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;
    :try_end_190e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_190a .. :try_end_190e} :catch_1f50
    .catch Ljava/lang/Exception; {:try_start_190a .. :try_end_190e} :catch_1f4a
    .catchall {:try_start_190a .. :try_end_190e} :catchall_1f46

    if-nez v6, :cond_194e

    .line 219
    :try_start_1910
    iget-object v7, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object v9, v7

    check-cast v9, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;

    if-eqz v9, :cond_191f

    .line 220
    iget-boolean v9, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->resolved:Z

    move-object/from16 v70, v7

    const/4 v7, 0x1

    if-ne v9, v7, :cond_1921

    goto :goto_194e

    :cond_191f
    move-object/from16 v70, v7

    :cond_1921
    if-eqz v0, :cond_1929

    .line 221
    iget-boolean v7, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->resolvesVerifyPass:Z

    const/4 v9, 0x1

    if-ne v7, v9, :cond_1929

    goto :goto_194e

    .line 222
    :cond_1929
    move-object/from16 v7, v70

    check-cast v7, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;

    if-eqz v7, :cond_1932

    .line 223
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->selectedOptionId:Ljava/lang/String;

    goto :goto_1933

    :cond_1932
    const/4 v7, 0x0

    :goto_1933
    if-eqz v7, :cond_193b

    .line 224
    invoke-static {v7}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_194c

    :cond_193b
    iget-object v7, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v7, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;

    if-eqz v7, :cond_1944

    .line 225
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->freeTextVi:Ljava/lang/String;

    goto :goto_1945

    :cond_1944
    const/4 v7, 0x0

    .line 226
    :goto_1945
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunnerKt;->isAffirmativeVerifyReplyVi(Ljava/lang/String;)Z

    move-result v7
    :try_end_1949
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1910 .. :try_end_1949} :catch_1802
    .catch Ljava/lang/Exception; {:try_start_1910 .. :try_end_1949} :catch_17f3
    .catchall {:try_start_1910 .. :try_end_1949} :catchall_17ee

    if-eqz v7, :cond_194c

    goto :goto_194e

    :cond_194c
    const/4 v7, 0x0

    goto :goto_194f

    :cond_194e
    :goto_194e
    const/4 v7, 0x1

    :goto_194f
    if-nez v7, :cond_1954

    const/4 v9, 0x4

    if-lt v2, v9, :cond_1960

    :cond_1954
    move/from16 v118, v6

    move-object/from16 v7, v66

    move-object/from16 v6, v112

    move-object/from16 v66, v15

    move-object/from16 v15, v64

    goto/16 :goto_1f54

    .line 227
    :cond_1960
    :try_start_1960
    iget-object v9, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object/from16 v70, v9

    move-object/from16 v9, v70

    check-cast v9, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;
    :try_end_1968
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1960 .. :try_end_1968} :catch_1f50
    .catch Ljava/lang/Exception; {:try_start_1960 .. :try_end_1968} :catch_1f4a
    .catchall {:try_start_1960 .. :try_end_1968} :catchall_1f46

    if-eqz v9, :cond_1972

    .line 228
    :try_start_196a
    iget-boolean v9, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->grantVoiceCallConsent:Z

    move/from16 v88, v7

    const/4 v7, 0x1

    if-ne v9, v7, :cond_1974

    goto :goto_197b

    :cond_1972
    move/from16 v88, v7

    :cond_1974
    if-eqz v0, :cond_197d

    .line 229
    iget-boolean v7, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->grantsVoiceCallTest:Z
    :try_end_1978
    .catch Ljava/util/concurrent/CancellationException; {:try_start_196a .. :try_end_1978} :catch_1802
    .catch Ljava/lang/Exception; {:try_start_196a .. :try_end_1978} :catch_17f3
    .catchall {:try_start_196a .. :try_end_1978} :catchall_17ee

    const/4 v9, 0x1

    if-ne v7, v9, :cond_197d

    :goto_197b
    const/4 v7, 0x1

    goto :goto_197e

    :cond_197d
    const/4 v7, 0x0

    .line 230
    :goto_197e
    :try_start_197e
    move-object/from16 v9, v70

    check-cast v9, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;
    :try_end_1982
    .catch Ljava/util/concurrent/CancellationException; {:try_start_197e .. :try_end_1982} :catch_1f50
    .catch Ljava/lang/Exception; {:try_start_197e .. :try_end_1982} :catch_1f4a
    .catchall {:try_start_197e .. :try_end_1982} :catchall_1f46

    if-eqz v9, :cond_198f

    .line 231
    :try_start_1984
    iget-object v9, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->freeTextVi:Ljava/lang/String;

    .line 232
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    goto :goto_1990

    :cond_198f
    const/4 v9, 0x0

    :goto_1990
    if-nez v9, :cond_1994

    move-object/from16 v9, v46

    :cond_1994
    if-eqz v0, :cond_19b7

    .line 233
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v70

    if-lez v70, :cond_19b7

    .line 234
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->labelVi:Ljava/lang/String;

    move/from16 v70, v7

    .line 235
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v118, v6

    move-object/from16 v6, v30

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_19cc

    :cond_19b7
    move/from16 v118, v6

    move/from16 v70, v7

    move-object/from16 v6, v30

    if-eqz v0, :cond_19c2

    .line 236
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->labelVi:Ljava/lang/String;
    :try_end_19c1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1984 .. :try_end_19c1} :catch_1802
    .catch Ljava/lang/Exception; {:try_start_1984 .. :try_end_19c1} :catch_17f3
    .catchall {:try_start_1984 .. :try_end_19c1} :catchall_17ee

    goto :goto_19cc

    .line 237
    :cond_19c2
    :try_start_19c2
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_19ca

    move-object v0, v9

    goto :goto_19cc

    .line 238
    :cond_19ca
    const-string v0, "S\u00f3ng th\u1ef1c t\u1ebf v\u1eabn ch\u01b0a \u1ed5n \u0111\u1ecbnh"

    .line 239
    :goto_19cc
    new-instance v7, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    move-object/from16 v30, v6

    move-object/from16 v6, v29

    invoke-direct {v7, v6, v2, v0}, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    invoke-static {v14, v7}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    const/16 v7, 0x10

    invoke-static {v7, v0}, Lkotlin/collections/CollectionsKt;->takeLast(ILjava/util/List;)Ljava/util/List;

    move-result-object v14

    add-int/lit8 v0, v2, 0x1

    .line 240
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v29, v6

    const-string v6, "\ud83d\udd04 \u0110ang ch\u1ee5p th\u00f4ng s\u1ed1 s\u00f3ng ngay th\u1eddi \u0111i\u1ec3m b\u1ea1n v\u1eeba th\u1eed m\u00e1y \u0111\u1ec3 chuy\u00ean gia AI m\u1edf V\u00f2ng "

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "/4..."

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_19f9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19c2 .. :try_end_19f9} :catch_1f50
    .catch Ljava/lang/Exception; {:try_start_19c2 .. :try_end_19f9} :catch_1f4a
    .catchall {:try_start_19c2 .. :try_end_19f9} :catchall_1f46

    move-object/from16 v6, v112

    :try_start_19fb
    invoke-virtual {v6, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_19fe
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19fb .. :try_end_19fe} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_19fb .. :try_end_19fe} :catch_1f40
    .catchall {:try_start_19fb .. :try_end_19fe} :catchall_1f2a

    move-object/from16 v7, v66

    .line 241
    :try_start_1a00
    iput-object v7, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v6, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;
    :try_end_1a06
    .catchall {:try_start_1a00 .. :try_end_1a06} :catchall_1c72

    move-object/from16 v66, v15

    move-object/from16 v15, v63

    :try_start_1a0a
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
    :try_end_1a0c
    .catchall {:try_start_1a0a .. :try_end_1a0c} :catchall_1c68

    move-object/from16 v63, v15

    move-object/from16 v15, v54

    :try_start_1a10
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;
    :try_end_1a12
    .catchall {:try_start_1a10 .. :try_end_1a12} :catchall_1c5e

    move-object/from16 v54, v15

    move-object/from16 v15, v53

    :try_start_1a16
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;
    :try_end_1a18
    .catchall {:try_start_1a16 .. :try_end_1a18} :catchall_1c54

    move-object/from16 v53, v15

    move-object/from16 v15, v45

    :try_start_1a1c
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_1a1e
    .catchall {:try_start_1a1c .. :try_end_1a1e} :catchall_1c4a

    move-object/from16 v45, v15

    move-object/from16 v15, v82

    :try_start_1a22
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;
    :try_end_1a24
    .catchall {:try_start_1a22 .. :try_end_1a24} :catchall_1c40

    move-object/from16 v82, v15

    move-object/from16 v15, v81

    :try_start_1a28
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;
    :try_end_1a2a
    .catchall {:try_start_1a28 .. :try_end_1a2a} :catchall_1c36

    move-object/from16 v81, v15

    move-object/from16 v15, v62

    :try_start_1a2e
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;
    :try_end_1a30
    .catchall {:try_start_1a2e .. :try_end_1a30} :catchall_1c2c

    move-object/from16 v62, v15

    move-object/from16 v15, v113

    :try_start_1a34
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;
    :try_end_1a36
    .catchall {:try_start_1a34 .. :try_end_1a36} :catchall_1c22

    move-object/from16 v113, v15

    move-object/from16 v15, v68

    :try_start_1a3a
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;
    :try_end_1a3c
    .catchall {:try_start_1a3a .. :try_end_1a3c} :catchall_1c18

    move-object/from16 v68, v15

    move-object/from16 v15, v69

    :try_start_1a40
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;
    :try_end_1a42
    .catchall {:try_start_1a40 .. :try_end_1a42} :catchall_1c0e

    move-object/from16 v69, v15

    move-object/from16 v15, v65

    :try_start_1a46
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;
    :try_end_1a48
    .catchall {:try_start_1a46 .. :try_end_1a48} :catchall_1bf5

    move-object/from16 v65, v15

    move-object/from16 v15, v64

    :try_start_1a4c
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;
    :try_end_1a50
    .catchall {:try_start_1a4c .. :try_end_1a50} :catchall_1beb

    move-object/from16 v64, v14

    move-object/from16 v14, v71

    :try_start_1a54
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;
    :try_end_1a56
    .catchall {:try_start_1a54 .. :try_end_1a56} :catchall_1be1

    move-object/from16 v71, v14

    move-object/from16 v14, v72

    :try_start_1a5a
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;
    :try_end_1a5c
    .catchall {:try_start_1a5a .. :try_end_1a5c} :catchall_1bd7

    move-object/from16 v72, v14

    move-object/from16 v14, v74

    :try_start_1a60
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;
    :try_end_1a62
    .catchall {:try_start_1a60 .. :try_end_1a62} :catchall_1bcd

    move-object/from16 v74, v14

    const/4 v14, 0x0

    :try_start_1a65
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    iput-boolean v10, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iput-wide v3, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    iput-wide v12, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J
    :try_end_1a73
    .catchall {:try_start_1a65 .. :try_end_1a73} :catchall_1bc5

    move-wide/from16 v94, v3

    move-wide/from16 v3, v83

    :try_start_1a77
    iput-wide v3, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v3, v85

    iput-wide v3, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J
    :try_end_1a7d
    .catchall {:try_start_1a77 .. :try_end_1a7d} :catchall_1bb5

    move/from16 v3, v89

    :try_start_1a7f
    iput v3, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I
    :try_end_1a81
    .catchall {:try_start_1a7f .. :try_end_1a81} :catchall_1ba9

    move/from16 v4, v87

    :try_start_1a83
    iput v4, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iput v2, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iput v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I
    :try_end_1a89
    .catchall {:try_start_1a83 .. :try_end_1a89} :catchall_1ba3

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v1, v92

    :try_start_1a8f
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J
    :try_end_1a91
    .catchall {:try_start_1a8f .. :try_end_1a91} :catchall_1b9f

    move-wide/from16 v92, v1

    move-wide/from16 v1, v55

    :try_start_1a95
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J
    :try_end_1a97
    .catchall {:try_start_1a95 .. :try_end_1a97} :catchall_1b9b

    move-wide/from16 v55, v1

    move-wide/from16 v1, v90

    :try_start_1a9b
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    iput v5, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I
    :try_end_1a9f
    .catchall {:try_start_1a9b .. :try_end_1a9f} :catchall_1b95

    move/from16 v14, v67

    :try_start_1aa1
    iput v14, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I
    :try_end_1aa3
    .catchall {:try_start_1aa1 .. :try_end_1aa3} :catchall_1b91

    move-wide/from16 v90, v1

    move-wide/from16 v1, v59

    :try_start_1aa7
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$7:J
    :try_end_1aa9
    .catchall {:try_start_1aa7 .. :try_end_1aa9} :catchall_1b8d

    move-wide/from16 v59, v1

    move-wide/from16 v1, v57

    :try_start_1aad
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$8:J
    :try_end_1aaf
    .catchall {:try_start_1aad .. :try_end_1aaf} :catchall_1b89

    move-wide/from16 v57, v1

    move-wide/from16 v1, p1

    :try_start_1ab3
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$9:J
    :try_end_1ab5
    .catchall {:try_start_1ab3 .. :try_end_1ab5} :catchall_1b85

    move-wide/from16 p1, v1

    move/from16 v1, v118

    :try_start_1ab9
    iput v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$6:I
    :try_end_1abb
    .catchall {:try_start_1ab9 .. :try_end_1abb} :catchall_1b7d

    move/from16 v2, v88

    :try_start_1abd
    iput v2, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$7:I
    :try_end_1abf
    .catchall {:try_start_1abd .. :try_end_1abf} :catchall_1b79

    move/from16 v118, v1

    move/from16 v1, v70

    :try_start_1ac3
    iput v1, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$8:I

    const/16 v0, 0xa

    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    invoke-static {v6, v8}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->captureFreshDiagnosticSnapshot$default(Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;)Ljava/io/Serializable;

    move-result-object v0
    :try_end_1acd
    .catchall {:try_start_1ac3 .. :try_end_1acd} :catchall_1b6a

    move/from16 v70, v1

    move-object/from16 v1, v79

    if-ne v0, v1, :cond_1ad6

    :goto_1ad3
    move-object v8, v1

    goto/16 :goto_3710

    :cond_1ad6
    move-wide/from16 v85, p1

    move-object/from16 v80, v68

    move-object/from16 v79, v69

    move/from16 v67, v83

    move/from16 v68, v2

    move-object/from16 v69, v8

    move-object/from16 v2, v74

    move-object/from16 v83, v81

    move-object/from16 v81, v113

    move-object/from16 v74, v11

    move v11, v5

    move v5, v4

    move/from16 v4, v70

    move-wide/from16 v214, v90

    move-object/from16 v90, v6

    move-object v6, v9

    move-wide/from16 v8, v59

    move-wide/from16 v59, v214

    :goto_1af7
    :try_start_1af7
    check-cast v0, Ljava/lang/String;
    :try_end_1af9
    .catchall {:try_start_1af7 .. :try_end_1af9} :catchall_1b4a

    move/from16 p1, v4

    move-object/from16 v107, v6

    move-wide/from16 v150, v8

    move/from16 v152, v11

    move-wide/from16 v153, v12

    move/from16 v155, v14

    move-object/from16 v6, v53

    move-wide/from16 v160, v59

    move/from16 v162, v68

    move-object/from16 v13, v74

    move-object/from16 v11, v79

    move-object/from16 v104, v81

    move-object/from16 v9, v83

    move-object/from16 v103, v90

    move-object/from16 v79, v1

    move/from16 v53, v5

    move-object v14, v7

    move-object/from16 v7, v45

    move-object/from16 v5, v54

    move-object/from16 v1, v69

    move-object/from16 v54, v2

    move/from16 v45, v10

    move-object/from16 v10, v80

    move/from16 v149, v3

    move-wide/from16 v156, v55

    move-wide/from16 v158, v57

    move-object/from16 v4, v63

    move-object/from16 v89, v64

    move-object/from16 v12, v65

    move-object/from16 v3, v66

    move-object/from16 v56, v71

    move-object/from16 v55, v72

    move-object/from16 v8, v82

    move/from16 v163, v84

    move-wide/from16 v164, v85

    move-wide/from16 v166, v92

    move-wide/from16 v147, v94

    move/from16 v168, v118

    move-object/from16 v57, v15

    move-object/from16 v2, v62

    goto/16 :goto_1ccf

    :catchall_1b4a
    move-exception v0

    move/from16 v70, v4

    move v4, v5

    move v5, v11

    move-object/from16 v11, v74

    move-object/from16 v113, v81

    move-object/from16 v81, v83

    move-object/from16 v74, v2

    move-object v2, v6

    move/from16 v83, v67

    move-object/from16 v6, v90

    move-wide/from16 v90, v59

    move-wide/from16 v59, v8

    move/from16 v8, v68

    move-object/from16 v9, v69

    move-object/from16 v69, v79

    move-object/from16 v68, v80

    goto/16 :goto_1c7c

    :catchall_1b6a
    move-exception v0

    move/from16 v70, v1

    :goto_1b6d
    move-object/from16 v1, v79

    :goto_1b6f
    move-object/from16 v85, v8

    move v8, v2

    move-object v2, v9

    move-object/from16 v9, v85

    move-wide/from16 v85, p1

    goto/16 :goto_1c7c

    :catchall_1b79
    move-exception v0

    move/from16 v118, v1

    goto :goto_1b6d

    :catchall_1b7d
    move-exception v0

    move/from16 v118, v1

    :goto_1b80
    move-object/from16 v1, v79

    :goto_1b82
    move/from16 v2, v88

    goto :goto_1b6f

    :catchall_1b85
    move-exception v0

    move-wide/from16 p1, v1

    goto :goto_1b80

    :catchall_1b89
    move-exception v0

    move-wide/from16 v57, v1

    goto :goto_1b80

    :catchall_1b8d
    move-exception v0

    move-wide/from16 v59, v1

    goto :goto_1b80

    :catchall_1b91
    move-exception v0

    move-wide/from16 v90, v1

    goto :goto_1b80

    :catchall_1b95
    move-exception v0

    move-wide/from16 v90, v1

    :goto_1b98
    move/from16 v14, v67

    goto :goto_1b80

    :catchall_1b9b
    move-exception v0

    move-wide/from16 v55, v1

    goto :goto_1b98

    :catchall_1b9f
    move-exception v0

    move-wide/from16 v92, v1

    goto :goto_1b98

    :catchall_1ba3
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    goto :goto_1b98

    :catchall_1ba9
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move/from16 v14, v67

    move-object/from16 v1, v79

    move/from16 v4, v87

    goto :goto_1b82

    :catchall_1bb5
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    :goto_1bba
    move/from16 v14, v67

    move-object/from16 v1, v79

    move/from16 v4, v87

    move/from16 v2, v88

    move/from16 v3, v89

    goto :goto_1b6f

    :catchall_1bc5
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    goto :goto_1bba

    :catchall_1bcd
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v74, v14

    goto :goto_1bba

    :catchall_1bd7
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v72, v14

    goto :goto_1bba

    :catchall_1be1
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v71, v14

    goto :goto_1bba

    :catchall_1beb
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v64, v14

    goto :goto_1bba

    :catchall_1bf5
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v65, v15

    :goto_1bfe
    move-object/from16 v15, v64

    move-object/from16 v1, v79

    move/from16 v4, v87

    move/from16 v2, v88

    move/from16 v3, v89

    move-object/from16 v64, v14

    move/from16 v14, v67

    goto/16 :goto_1b6f

    :catchall_1c0e
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v69, v15

    goto :goto_1bfe

    :catchall_1c18
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v68, v15

    goto :goto_1bfe

    :catchall_1c22
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v113, v15

    goto :goto_1bfe

    :catchall_1c2c
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v62, v15

    goto :goto_1bfe

    :catchall_1c36
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v81, v15

    goto :goto_1bfe

    :catchall_1c40
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v82, v15

    goto :goto_1bfe

    :catchall_1c4a
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v45, v15

    goto :goto_1bfe

    :catchall_1c54
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v53, v15

    goto :goto_1bfe

    :catchall_1c5e
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v54, v15

    goto :goto_1bfe

    :catchall_1c68
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v63, v15

    goto :goto_1bfe

    :catchall_1c72
    move-exception v0

    move/from16 v84, v1

    move/from16 v83, v2

    move-wide/from16 v94, v3

    move-object/from16 v66, v15

    goto :goto_1bfe

    :goto_1c7c
    :try_start_1c7c
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0
    :try_end_1c80
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1c7c .. :try_end_1c80} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_1c7c .. :try_end_1c80} :catch_1f2e
    .catchall {:try_start_1c7c .. :try_end_1c80} :catchall_1f2a

    move-object/from16 v79, v1

    move-object/from16 v107, v2

    move/from16 v152, v5

    move-object/from16 v103, v6

    move/from16 v162, v8

    move-object v1, v9

    move-wide/from16 v153, v12

    move/from16 v155, v14

    move-object/from16 v6, v53

    move-object/from16 v5, v54

    move-wide/from16 v150, v59

    move/from16 p1, v70

    move-object/from16 v54, v74

    move-object/from16 v9, v81

    move/from16 v67, v83

    move-wide/from16 v160, v90

    move-object/from16 v104, v113

    move/from16 v53, v4

    move-object v14, v7

    move-object v13, v11

    move-object/from16 v7, v45

    move-object/from16 v11, v69

    move/from16 v45, v10

    move-object/from16 v10, v68

    move/from16 v149, v3

    move-wide/from16 v156, v55

    move-wide/from16 v158, v57

    move-object/from16 v2, v62

    move-object/from16 v89, v64

    move-object/from16 v12, v65

    move-object/from16 v3, v66

    move-object/from16 v56, v71

    move-object/from16 v55, v72

    move-object/from16 v8, v82

    move/from16 v163, v84

    move-wide/from16 v164, v85

    move-wide/from16 v166, v92

    move-wide/from16 v147, v94

    move/from16 v168, v118

    move-object/from16 v57, v15

    move-object/from16 v4, v63

    .line 242
    :goto_1ccf
    :try_start_1ccf
    instance-of v15, v0, Lkotlin/Result$Failure;

    if-eqz v15, :cond_1cd4

    const/4 v0, 0x0

    .line 243
    :cond_1cd4
    move-object/from16 v111, v0

    check-cast v111, Ljava/lang/String;
    :try_end_1cd8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1ccf .. :try_end_1cd8} :catch_1f25
    .catch Ljava/lang/Exception; {:try_start_1ccf .. :try_end_1cd8} :catch_1f1f
    .catchall {:try_start_1ccf .. :try_end_1cd8} :catchall_1f1a

    .line 244
    :try_start_1cd8
    iget-object v0, v14, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 245
    iget-object v13, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v13, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;

    if-eqz v13, :cond_1ceb

    .line 246
    iget-object v13, v13, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->selectedOptionId:Ljava/lang/String;

    move-object/from16 v106, v13

    goto :goto_1ced

    :catchall_1ce5
    move-exception v0

    move-object/from16 v15, v103

    move-object/from16 v13, v104

    goto :goto_1d0b

    :cond_1ceb
    const/16 v106, 0x0

    :goto_1ced
    if-eqz p1, :cond_1cf2

    const/16 v110, 0x1

    goto :goto_1cf4

    :cond_1cf2
    const/16 v110, 0x0

    .line 247
    :goto_1cf4
    iget-object v13, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object/from16 v112, v13

    check-cast v112, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    const/16 v108, 0x0

    const/16 v109, 0x0

    move-object/from16 v105, v0

    .line 248
    invoke-virtual/range {v103 .. v112}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->submitUserReply(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_1d04
    .catchall {:try_start_1cd8 .. :try_end_1d04} :catchall_1ce5

    move-object/from16 v15, v103

    move-object/from16 v13, v104

    :goto_1d08
    move-object/from16 v58, v12

    goto :goto_1d10

    .line 249
    :goto_1d0b
    :try_start_1d0b
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    goto :goto_1d08

    .line 250
    :goto_1d10
    instance-of v12, v0, Lkotlin/Result$Failure;

    if-eqz v12, :cond_1d15

    const/4 v0, 0x0

    .line 251
    :cond_1d15
    check-cast v0, Lorg/json/JSONObject;

    if-eqz v0, :cond_1d24

    move-object/from16 v12, v28

    move-object/from16 v28, v11

    const/4 v11, 0x0

    .line 252
    invoke-virtual {v0, v12, v11}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v59

    if-nez v59, :cond_1d28

    :cond_1d24
    move-object/from16 v45, v3

    goto/16 :goto_1f10

    :cond_1d28
    move-object/from16 v11, v27

    move-object/from16 v27, v12

    .line 253
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v59, v11

    move-object/from16 v11, v22

    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12
    :try_end_1d38
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1d0b .. :try_end_1d38} :catch_1d92
    .catch Ljava/lang/Exception; {:try_start_1d0b .. :try_end_1d38} :catch_1f0c
    .catchall {:try_start_1d0b .. :try_end_1d38} :catchall_1d83

    if-eqz v12, :cond_1d96

    .line 254
    :try_start_1d3a
    invoke-interface/range {v89 .. v89}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1d43

    move-object/from16 v31, v89

    goto :goto_1d45

    :cond_1d43
    const/16 v31, 0x0

    .line 255
    :goto_1d45
    new-instance v22, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 256
    const-string v25, "VERIFIED_PASS"

    const/16 v49, 0x0

    .line 257
    invoke-static/range {v49 .. v49}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v33

    .line 258
    sget-object v36, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 259
    invoke-static/range {v44 .. v44}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v37

    .line 260
    invoke-static/range {v19 .. v19}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v40

    const v41, 0x1929f7

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    .line 261
    invoke-direct/range {v22 .. v41}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v22

    .line 262
    invoke-virtual {v15, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    move-object/from16 v12, v21

    .line 263
    invoke-virtual {v15, v12}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_1d81
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1d3a .. :try_end_1d81} :catch_1d92
    .catch Ljava/lang/Exception; {:try_start_1d3a .. :try_end_1d81} :catch_1d87
    .catchall {:try_start_1d3a .. :try_end_1d81} :catchall_1d83

    goto/16 :goto_1f15

    :catchall_1d83
    move-exception v0

    :goto_1d84
    move-object v3, v15

    goto/16 :goto_3875

    :catch_1d87
    move-exception v0

    move-object v1, v15

    move-object v15, v3

    move-object v3, v1

    move-object/from16 v28, v4

    move-object v1, v5

    move-object v9, v6

    move-object v14, v7

    goto/16 :goto_3812

    :catch_1d92
    move-exception v0

    :goto_1d93
    move-object v3, v15

    goto/16 :goto_3874

    :cond_1d96
    move-object/from16 v22, v11

    move-object/from16 v12, v21

    const/16 v50, 0x1

    add-int/lit8 v11, v67, 0x1

    move-object/from16 v12, v77

    .line 264
    :try_start_1da0
    invoke-virtual {v0, v12, v11}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    invoke-static {v0, v11}, Lkotlin/UnsignedKt;->coerceAtLeast(II)I

    move-result v0

    .line 265
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    move-object/from16 v77, v12

    invoke-virtual {v11}, Ljava/lang/Number;->longValue()J

    move-result-wide v11
    :try_end_1db4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1da0 .. :try_end_1db4} :catch_1d92
    .catch Ljava/lang/Exception; {:try_start_1da0 .. :try_end_1db4} :catch_1f0c
    .catchall {:try_start_1da0 .. :try_end_1db4} :catchall_1d83

    if-eqz p1, :cond_1dbb

    .line 266
    :try_start_1db6
    sget-object v60, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_1db8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1db6 .. :try_end_1db8} :catch_1d92
    .catch Ljava/lang/Exception; {:try_start_1db6 .. :try_end_1db8} :catch_1d87
    .catchall {:try_start_1db6 .. :try_end_1db8} :catchall_1d83

    move-object/from16 v85, v60

    goto :goto_1dbd

    :cond_1dbb
    const/16 v85, 0x0

    .line 267
    :goto_1dbd
    :try_start_1dbd
    new-instance v80, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 268
    const-string v83, "PENDING_AGY"

    .line 269
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v84

    const/16 v49, 0x0

    .line 270
    invoke-static/range {v49 .. v49}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v91

    const/16 v60, 0x42

    .line 271
    invoke-static/range {v60 .. v60}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v98

    const v99, 0x1fe9c7

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v86, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v90, 0x0

    const/16 v92, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v95, 0x0

    const/16 v96, 0x0

    const/16 v97, 0x0

    .line 272
    invoke-direct/range {v80 .. v99}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-wide/from16 v62, v11

    move-object/from16 v12, v80

    move-object/from16 v11, v89

    .line 273
    invoke-virtual {v15, v12}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 274
    invoke-static/range {v36 .. v37}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    move-result-object v12

    iput-object v14, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v15, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v3, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    iput-object v4, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v5, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    iput-object v8, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    iput-object v9, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v13, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    iput-object v10, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v60, v2

    move-object/from16 v2, v28

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v28, v2

    move-object/from16 v2, v58

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v58, v2

    move-object/from16 v2, v57

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v11, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v57, v2

    move-object/from16 v2, v56

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v56, v2

    move-object/from16 v2, v55

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v55, v2

    move-object/from16 v2, v54

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v54, v2

    const/4 v2, 0x0

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    move/from16 v2, v45

    iput-boolean v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z
    :try_end_1e49
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1dbd .. :try_end_1e49} :catch_1d92
    .catch Ljava/lang/Exception; {:try_start_1dbd .. :try_end_1e49} :catch_1f0c
    .catchall {:try_start_1dbd .. :try_end_1e49} :catchall_1d83

    move/from16 v64, v2

    move-object/from16 v45, v3

    move-wide/from16 v2, v147

    :try_start_1e4f
    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v65, v2

    move-wide/from16 v2, v153

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v67, v2

    move-wide/from16 v2, v62

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v62, v2

    const-wide/16 v2, 0x0

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move/from16 v3, v149

    iput v3, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v2, v53

    iput v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iput v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v53, v2

    move/from16 v2, v163

    iput v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    move/from16 v69, v3

    move-wide/from16 v2, v166

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J

    move-wide/from16 v2, v156

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    move-wide/from16 v2, v160

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    move/from16 v2, v152

    iput v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I

    move/from16 v2, v155

    iput v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I

    move-wide/from16 v2, v150

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$7:J

    move-wide/from16 v2, v158

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$8:J

    move-wide/from16 v2, v164

    iput-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$9:J

    move/from16 v2, v168

    iput v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$6:I

    move/from16 v2, v162

    iput v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$7:I

    move/from16 v2, p1

    iput v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$8:I

    const/16 v2, 0xb

    iput v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    move-object/from16 v2, v32

    invoke-interface {v2, v12, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v12, v79

    if-ne v3, v12, :cond_1eb2

    move-object v8, v12

    goto/16 :goto_3710

    :cond_1eb2
    move-object v3, v5

    move v5, v0

    move-object v0, v3

    move-object/from16 v74, v4

    move-object/from16 v93, v7

    move-object/from16 v94, v8

    move-object v7, v10

    move-object/from16 v72, v11

    move-object v3, v15

    move-object/from16 v4, v45

    move/from16 v101, v53

    move-object/from16 v10, v55

    move-object/from16 v53, v56

    move-object/from16 v98, v57

    move-object/from16 v15, v58

    move-object/from16 v95, v60

    move-wide/from16 v56, v62

    move/from16 v60, v64

    move-wide/from16 v96, v67

    move/from16 v68, v69

    const-wide/16 v99, 0x0

    move-object/from16 v67, v1

    move-object/from16 v64, v6

    move-object/from16 v63, v9

    move-object v6, v13

    move-object/from16 v62, v28

    move-object/from16 v1, v54

    :goto_1ee2
    move-object/from16 v32, v2

    move-object v2, v14

    move-object/from16 v28, v27

    move-object/from16 v27, v59

    move-wide/from16 p1, v65

    move-object/from16 v8, v73

    move-object/from16 v66, v74

    move-object/from16 v13, v75

    move-object/from16 v11, v76

    move-object/from16 v14, v77

    move-object/from16 v9, v78

    move-object/from16 v45, v102

    const/16 v49, 0x0

    const/16 v50, 0x1

    move-object/from16 v65, v0

    goto/16 :goto_dbd

    :catch_1f01
    move-exception v0

    :goto_1f02
    move-object/from16 v28, v4

    move-object v1, v5

    move-object v9, v6

    move-object v14, v7

    move-object v3, v15

    move-object/from16 v15, v45

    goto/16 :goto_3812

    :catch_1f0c
    move-exception v0

    move-object/from16 v45, v3

    goto :goto_1f02

    .line 275
    :goto_1f10
    const-string v0, "K\u1ebft n\u1ed1i ph\u1ea3n h\u1ed3i m\u00e1y ch\u1ee7 AI t\u1ea1m gi\u00e1n \u0111o\u1ea1n \u2014 h\u1ec7 th\u1ed1ng gi\u1eef c\u1ea5u h\u00ecnh \u0111\u00e3 v\u01b0\u1ee3t qua 6 C\u1ed5ng nghi\u1ec7m thu an to\u00e0n."

    invoke-virtual {v15, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_1f15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1e4f .. :try_end_1f15} :catch_1d92
    .catch Ljava/lang/Exception; {:try_start_1e4f .. :try_end_1f15} :catch_1f01
    .catchall {:try_start_1e4f .. :try_end_1f15} :catchall_1d83

    :goto_1f15
    move-object v3, v15

    :cond_1f16
    :goto_1f16
    move-object/from16 v98, v57

    goto/16 :goto_37a9

    :catchall_1f1a
    move-exception v0

    move-object/from16 v15, v103

    goto/16 :goto_1d84

    :catch_1f1f
    move-exception v0

    move-object/from16 v45, v3

    move-object/from16 v15, v103

    goto :goto_1f02

    :catch_1f25
    move-exception v0

    move-object/from16 v15, v103

    goto/16 :goto_1d93

    :catchall_1f2a
    move-exception v0

    :goto_1f2b
    move-object v3, v6

    goto/16 :goto_3875

    :catch_1f2e
    move-exception v0

    move-object v3, v6

    move-object/from16 v14, v45

    move-object/from16 v9, v53

    move-object/from16 v1, v54

    move-object/from16 v28, v63

    move-object/from16 v15, v66

    goto/16 :goto_1664

    :catch_1f3c
    move-exception v0

    :goto_1f3d
    move-object v3, v6

    goto/16 :goto_3874

    :catch_1f40
    move-exception v0

    move-object/from16 v66, v15

    :goto_1f43
    move-object v3, v6

    goto/16 :goto_180f

    :catchall_1f46
    move-exception v0

    move-object/from16 v6, v112

    goto :goto_1f2b

    :catch_1f4a
    move-exception v0

    move-object/from16 v66, v15

    move-object/from16 v6, v112

    goto :goto_1f43

    :catch_1f50
    move-exception v0

    move-object/from16 v6, v112

    goto :goto_1f3d

    .line 276
    :goto_1f54
    :try_start_1f54
    iget-object v0, v7, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 277
    iget-object v1, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;

    if-eqz v2, :cond_1f67

    .line 278
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->selectedOptionId:Ljava/lang/String;

    if-nez v2, :cond_1f62

    goto :goto_1f67

    :cond_1f62
    move-object/from16 v115, v2

    goto :goto_1f70

    :catchall_1f65
    move-exception v0

    goto :goto_1fa3

    :cond_1f67
    :goto_1f67
    if-eqz v118, :cond_1f6e

    .line 279
    const-string v13, "verify_auto_timeout"

    move-object/from16 v115, v13

    goto :goto_1f70

    :cond_1f6e
    move-object/from16 v115, v75

    .line 280
    :goto_1f70
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;

    if-eqz v1, :cond_1f7f

    .line 281
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->freeTextVi:Ljava/lang/String;

    .line 282
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_1f80

    :cond_1f7f
    const/4 v1, 0x0

    :goto_1f80
    if-nez v1, :cond_1f87

    move-object/from16 v116, v46

    :goto_1f84
    move-object/from16 v10, v62

    goto :goto_1f8a

    :cond_1f87
    move-object/from16 v116, v1

    goto :goto_1f84

    .line 283
    :goto_1f8a
    iget-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object/from16 v121, v1

    check-cast v121, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;
    :try_end_1f90
    .catchall {:try_start_1f54 .. :try_end_1f90} :catchall_1f65

    const/16 v117, 0x1

    const/16 v119, 0x0

    const/16 v120, 0x0

    move-object/from16 v114, v0

    move-object/from16 v112, v6

    .line 284
    :try_start_1f9a
    invoke-virtual/range {v112 .. v121}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->submitUserReply(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;
    :try_end_1f9d
    .catchall {:try_start_1f9a .. :try_end_1f9d} :catchall_1fa0

    :goto_1f9d
    move-object/from16 v9, v80

    goto :goto_1fa7

    :catchall_1fa0
    move-exception v0

    move-object/from16 v6, v112

    .line 285
    :goto_1fa3
    :try_start_1fa3
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    goto :goto_1f9d

    .line 286
    :goto_1fa7
    iget-boolean v0, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rfTelemetryDegraded:Z

    .line 287
    iget-object v1, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->unprovisionedVolteSims:Ljava/util/List;

    .line 288
    invoke-interface {v14}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1fb4

    move-object/from16 v92, v14

    goto :goto_1fb6

    :cond_1fb4
    const/16 v92, 0x0

    .line 289
    :goto_1fb6
    new-instance v83, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 290
    const-string v86, "VERIFIED_PASS"

    const/16 v49, 0x0

    .line 291
    invoke-static/range {v49 .. v49}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v94

    .line 292
    sget-object v97, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 293
    invoke-static/range {v44 .. v44}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v98

    .line 294
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v99

    .line 295
    invoke-static/range {v19 .. v19}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v101

    const v102, 0x129f7

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v89, 0x0

    const/16 v90, 0x0

    const/16 v91, 0x0

    const/16 v93, 0x0

    const/16 v95, 0x0

    const/16 v96, 0x0

    move-object/from16 v100, v1

    .line 296
    invoke-direct/range {v83 .. v102}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v83

    .line 297
    invoke-virtual {v6, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    if-eqz v118, :cond_1ff7

    .line 298
    const-string v0, "\u2713 \u0110\u00e3 h\u1ebft th\u1eddi gian ch\u1edd x\u00e1c nh\u1eadn \u2014 h\u1ec7 th\u1ed1ng t\u1ef1 \u0111\u1ed9ng ch\u1ed1t c\u1ea5u h\u00ecnh \u0111\u00e3 \u0111\u1ea1t 6 C\u1ed5ng nghi\u1ec7m thu v\u00e0 d\u1ecdn t\u1ec7p t\u1ea1m b\u1ea3o v\u1ec7 Play Integrity."

    invoke-virtual {v6, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    goto :goto_1ffc

    :cond_1ff7
    move-object/from16 v12, v21

    .line 299
    invoke-virtual {v6, v12}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 300
    :goto_1ffc
    iget-object v0, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    if-eqz v0, :cond_201d

    .line 301
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2007

    goto :goto_201d

    .line 302
    :cond_2007
    iget-object v0, v9, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    .line 303
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v7, v38

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_201d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1fa3 .. :try_end_201d} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_1fa3 .. :try_end_201d} :catch_1f2e
    .catchall {:try_start_1fa3 .. :try_end_201d} :catchall_1f2a

    :cond_201d
    :goto_201d
    move-object v3, v6

    move-object/from16 v98, v15

    goto/16 :goto_37a9

    :catchall_2022
    move-exception v0

    move-object v6, v3

    goto/16 :goto_3875

    :catch_2026
    move-exception v0

    move-object/from16 v63, v1

    move-object/from16 v54, v2

    move-object v6, v3

    move-object/from16 v53, v9

    move-object/from16 v82, v12

    move-object/from16 v45, v14

    move-object/from16 v66, v15

    goto/16 :goto_1813

    :catch_2036
    move-exception v0

    move-object v6, v3

    goto/16 :goto_3874

    :sswitch_203a
    move-object/from16 v84, v1

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move/from16 v74, v10

    move-object v10, v11

    move-object v1, v12

    move-object/from16 v75, v13

    move-object/from16 v12, v21

    move-object/from16 v11, v27

    move-object/from16 v27, v28

    move-object/from16 v7, v38

    move-object/from16 v102, v45

    move-object/from16 v9, v112

    move-object v8, v6

    move-object/from16 v6, v32

    .line 304
    :try_start_2057
    const-string v0, "READY_TO_APPLY"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2069

    move v10, v4

    move-object/from16 p2, v5

    move-object/from16 v68, v7

    move-object v11, v8

    move-object/from16 v82, v20

    goto/16 :goto_ef8

    .line 305
    :cond_2069
    iget-object v10, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->recipe:Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;
    :try_end_206b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2057 .. :try_end_206b} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2057 .. :try_end_206b} :catch_27bd
    .catchall {:try_start_2057 .. :try_end_206b} :catchall_dfb

    if-nez v10, :cond_2074

    .line 306
    :try_start_206d
    const-string v0, "\u2713 AI x\u00e1c nh\u1eadn c\u1ea5u h\u00ecnh s\u00f3ng & b\u0103ng t\u1ea7n hi\u1ec7n t\u1ea1i \u0111\u00e3 \u1ed5n \u0111\u1ecbnh."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_2072
    .catch Ljava/util/concurrent/CancellationException; {:try_start_206d .. :try_end_2072} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_206d .. :try_end_2072} :catch_dfe
    .catchall {:try_start_206d .. :try_end_2072} :catchall_dfb

    goto/16 :goto_10d4

    .line 307
    :cond_2074
    :try_start_2074
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->status:Ljava/lang/String;

    .line 308
    iget-object v13, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rootCauseCategory:Ljava/lang/String;

    if-nez v13, :cond_207d

    move-object/from16 v109, v46

    goto :goto_207f

    :cond_207d
    move-object/from16 v109, v13

    .line 309
    :goto_207f
    iget-object v13, v8, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;
    :try_end_2081
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2074 .. :try_end_2081} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2074 .. :try_end_2081} :catch_27bd
    .catchall {:try_start_2074 .. :try_end_2081} :catchall_dfb

    if-eqz v13, :cond_208c

    .line 310
    :try_start_2083
    invoke-static {v13}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v14
    :try_end_2087
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2083 .. :try_end_2087} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2083 .. :try_end_2087} :catch_dfe
    .catchall {:try_start_2083 .. :try_end_2087} :catchall_dfb

    if-nez v14, :cond_208c

    move-object/from16 v110, v13

    goto :goto_208e

    :cond_208c
    const/16 v110, 0x0

    .line 311
    :goto_208e
    :try_start_208e
    new-instance v103, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    const/16 v13, 0x58

    .line 312
    invoke-static {v13}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v121

    const v122, 0x1ffd37

    const/16 v104, 0x0

    const/16 v105, 0x0

    const/16 v107, 0x0

    const/16 v108, 0x0

    const/16 v111, 0x0

    const/16 v112, 0x0

    const/16 v113, 0x0

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v116, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v120, 0x0

    move-object/from16 v106, v0

    .line 313
    invoke-direct/range {v103 .. v122}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v103

    .line 314
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 315
    const-string v0, "\u2713 AI \u0111\u00e3 c\u1ea5p c\u1ea5u h\u00ecnh tinh ch\u1ec9nh ri\u00eang \u00b7 \u0110ang n\u1ea1p v\u00e0o m\u00e1y & ki\u1ec3m \u0111\u1ecbnh t\u1ef1 \u0111\u1ed9ng..."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 316
    new-instance v0, Ljava/io/File;
    :try_end_20c6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_208e .. :try_end_20c6} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_208e .. :try_end_20c6} :catch_27bd
    .catchall {:try_start_208e .. :try_end_20c6} :catchall_dfb

    move-object/from16 v13, v54

    move-object/from16 v14, v76

    :try_start_20ca
    invoke-direct {v0, v13, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_20cd
    .catch Ljava/util/concurrent/CancellationException; {:try_start_20ca .. :try_end_20cd} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_20ca .. :try_end_20cd} :catch_27af
    .catchall {:try_start_20ca .. :try_end_20cd} :catchall_dfb

    .line 317
    :try_start_20cd
    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_20d0
    .catchall {:try_start_20cd .. :try_end_20d0} :catchall_20d1

    goto :goto_20d5

    :catchall_20d1
    move-exception v0

    :try_start_20d2
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 318
    :goto_20d5
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoFlashOrchestrator;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoFlashOrchestrator;

    .line 319
    const-string v54, "apply_recipe"

    .line 320
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->stockOrigin:Ljava/lang/String;

    move-object/from16 v58, v10

    .line 321
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->rfVerifiedProfiles:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;
    :try_end_20df
    .catch Ljava/util/concurrent/CancellationException; {:try_start_20d2 .. :try_end_20df} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_20d2 .. :try_end_20df} :catch_27af
    .catchall {:try_start_20d2 .. :try_end_20df} :catchall_dfb

    const/16 v55, 0x1

    const/16 v59, 0x0

    move-object/from16 v56, v0

    move-object/from16 v57, v10

    move-object/from16 v53, v13

    .line 322
    :try_start_20e9
    invoke-static/range {v53 .. v59}, Lcom/xuannguyen/cmtoppo/core/VivoFlashOrchestrator;->stageRfRuntimeInputs(Ljava/io/File;Ljava/lang/String;ZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;)V
    :try_end_20ec
    .catch Ljava/util/concurrent/CancellationException; {:try_start_20e9 .. :try_end_20ec} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_20e9 .. :try_end_20ec} :catch_27b9
    .catchall {:try_start_20e9 .. :try_end_20ec} :catchall_dfb

    .line 323
    :try_start_20ec
    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v10, v67

    iput-object v2, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v13, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;
    :try_end_20fb
    .catch Ljava/util/concurrent/CancellationException; {:try_start_20ec .. :try_end_20fb} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_20ec .. :try_end_20fb} :catch_27af
    .catchall {:try_start_20ec .. :try_end_20fb} :catchall_dfb

    move-object/from16 v21, v12

    move-object/from16 v12, v66

    :try_start_20ff
    iput-object v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
    :try_end_2101
    .catch Ljava/util/concurrent/CancellationException; {:try_start_20ff .. :try_end_2101} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_20ff .. :try_end_2101} :catch_27a5
    .catchall {:try_start_20ff .. :try_end_2101} :catchall_dfb

    move-object/from16 v28, v12

    move-object/from16 v12, v65

    :try_start_2105
    iput-object v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;
    :try_end_2107
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2105 .. :try_end_2107} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2105 .. :try_end_2107} :catch_279d
    .catchall {:try_start_2105 .. :try_end_2107} :catchall_dfb

    move-object/from16 v32, v12

    move-object/from16 v12, v64

    :try_start_210b
    iput-object v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;
    :try_end_210d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_210b .. :try_end_210d} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_210b .. :try_end_210d} :catch_2795
    .catchall {:try_start_210b .. :try_end_210d} :catchall_dfb

    move-object/from16 v38, v12

    move-object/from16 v12, v93

    :try_start_2111
    iput-object v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_2113
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2111 .. :try_end_2113} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2111 .. :try_end_2113} :catch_278d
    .catchall {:try_start_2111 .. :try_end_2113} :catchall_dfb

    move-object/from16 v45, v12

    move-object/from16 v12, v94

    :try_start_2117
    iput-object v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;
    :try_end_2119
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2117 .. :try_end_2119} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2117 .. :try_end_2119} :catch_2789
    .catchall {:try_start_2117 .. :try_end_2119} :catchall_dfb

    move-object/from16 v64, v12

    move-object/from16 v12, v63

    :try_start_211d
    iput-object v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v63, v2

    move-object/from16 v2, v95

    iput-object v2, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v65, v2

    move-object/from16 v2, v69

    iput-object v2, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v69, v2

    move-object/from16 v2, v85

    iput-object v2, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v85, v2

    move-object/from16 v2, v62

    iput-object v2, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    iput-object v15, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v62, v15

    move-object/from16 v15, v98

    iput-object v15, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v5, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    iput-object v9, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v112, v9

    move-object/from16 v9, v70

    iput-object v9, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v70, v9

    move-object/from16 v9, v84

    iput-object v9, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    iput-object v8, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    move-object/from16 v84, v9

    const/4 v9, 0x0

    iput-object v9, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v9, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v9, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    move/from16 v9, v60

    iput-boolean v9, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z
    :try_end_215e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_211d .. :try_end_215e} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_211d .. :try_end_215e} :catch_2785
    .catchall {:try_start_211d .. :try_end_215e} :catchall_dfb

    move-object/from16 v60, v12

    move-object/from16 v54, v13

    move-wide/from16 v12, p1

    :try_start_2164
    iput-wide v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v66, v12

    move-wide/from16 v12, v96

    iput-wide v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v79, v12

    move-wide/from16 v12, v71

    iput-wide v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v12, v99

    iput-wide v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move-wide/from16 v55, v12

    move/from16 v12, v68

    iput v12, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v13, v101

    iput v13, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iput v4, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 p1, v4

    move/from16 v4, v74

    iput v4, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    move/from16 v74, v4

    const/4 v4, 0x5

    iput v4, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    invoke-virtual {v3, v0, v10}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->runStagedRfJob-gIAlu-s(Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/io/Serializable;

    move-result-object v0
    :try_end_2191
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2164 .. :try_end_2191} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2164 .. :try_end_2191} :catch_2778
    .catchall {:try_start_2164 .. :try_end_2191} :catchall_dfb

    if-ne v0, v1, :cond_2195

    goto/16 :goto_1ad3

    :cond_2195
    move-object/from16 v81, v1

    move-object/from16 v76, v6

    move-object/from16 v68, v7

    move-object/from16 v174, v8

    move/from16 v170, v9

    move-object v6, v10

    move-object/from16 v71, v11

    move/from16 v176, v12

    move/from16 v175, v13

    move-object/from16 v169, v15

    move-object/from16 v8, v32

    move-object/from16 v9, v38

    move-object/from16 v10, v45

    move-wide/from16 v177, v55

    move-object/from16 v38, v62

    move-object/from16 v12, v64

    move-object/from16 v4, v65

    move-object/from16 v11, v69

    move-object/from16 v13, v70

    move/from16 v173, v74

    move-wide/from16 v171, v79

    move-object/from16 v15, v84

    move-object/from16 v53, v85

    move/from16 v7, p1

    move-object/from16 v45, v2

    move-object/from16 v32, v5

    move-object/from16 v2, v54

    move-object/from16 v5, v63

    move-wide/from16 p1, v66

    move-object/from16 v54, v28

    move-object/from16 v28, v60

    goto/16 :goto_80a

    .line 324
    :goto_21d4
    :try_start_21d4
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->readSessionLicenseProof(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    move-result-object v0
    :try_end_21d8
    .catchall {:try_start_21d4 .. :try_end_21d8} :catchall_21db

    :goto_21d8
    move-object/from16 v55, v6

    goto :goto_21e1

    :catchall_21db
    move-exception v0

    :try_start_21dc
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    goto :goto_21d8

    .line 325
    :goto_21e1
    instance-of v6, v0, Lkotlin/Result$Failure;

    if-eqz v6, :cond_21e6

    const/4 v0, 0x0

    .line 326
    :cond_21e6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    if-eqz v0, :cond_21ec

    iput-object v0, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 327
    :cond_21ec
    instance-of v0, v1, Lkotlin/Result$Failure;

    if-eqz v0, :cond_21f2

    const/4 v0, 0x0

    goto :goto_21f3

    :cond_21f2
    move-object v0, v1

    .line 328
    :goto_21f3
    check-cast v0, Ljava/lang/String;
    :try_end_21f5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_21dc .. :try_end_21f5} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_21dc .. :try_end_21f5} :catch_276d
    .catchall {:try_start_21dc .. :try_end_21f5} :catchall_dfb

    if-eqz v0, :cond_21fe

    .line 329
    :try_start_21f7
    iget-object v6, v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 330
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->observer:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 331
    invoke-virtual {v6, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->onLog(Ljava/lang/String;)V
    :try_end_21fe
    .catch Ljava/util/concurrent/CancellationException; {:try_start_21f7 .. :try_end_21fe} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_21f7 .. :try_end_21fe} :catch_222c
    .catchall {:try_start_21f7 .. :try_end_21fe} :catchall_dfb

    :cond_21fe
    const/16 v6, 0x2000

    goto :goto_2209

    :goto_2201
    move-object v15, v2

    move-object v1, v8

    move-object v14, v10

    move-object v8, v12

    move-object/from16 v28, v54

    goto/16 :goto_3812

    .line 332
    :goto_2209
    :try_start_2209
    invoke-static {v2, v14, v6}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0
    :try_end_220d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2209 .. :try_end_220d} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2209 .. :try_end_220d} :catch_276d
    .catchall {:try_start_2209 .. :try_end_220d} :catchall_dfb

    if-eqz v0, :cond_2232

    .line 333
    :try_start_220f
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2232

    .line 334
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v6

    move-object/from16 v56, v14

    const/4 v14, 0x2

    if-lt v6, v14, :cond_222e

    move-object/from16 v6, v61

    invoke-static {v0, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v14
    :try_end_2228
    .catch Ljava/util/concurrent/CancellationException; {:try_start_220f .. :try_end_2228} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_220f .. :try_end_2228} :catch_222c
    .catchall {:try_start_220f .. :try_end_2228} :catchall_dfb

    if-eqz v14, :cond_2230

    move-object v14, v0

    goto :goto_2235

    :catch_222c
    move-exception v0

    goto :goto_2201

    :cond_222e
    :goto_222e
    move-object/from16 v6, v61

    :cond_2230
    const/4 v14, 0x0

    goto :goto_2235

    :cond_2232
    move-object/from16 v56, v14

    goto :goto_222e

    :goto_2235
    if-eqz v14, :cond_224e

    .line 335
    :try_start_2237
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, v14}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_223c
    .catchall {:try_start_2237 .. :try_end_223c} :catchall_223f

    :goto_223c
    move-object/from16 v61, v6

    goto :goto_2245

    :catchall_223f
    move-exception v0

    :try_start_2240
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    goto :goto_223c

    .line 336
    :goto_2245
    instance-of v6, v0, Lkotlin/Result$Failure;

    if-eqz v6, :cond_224a

    const/4 v0, 0x0

    .line 337
    :cond_224a
    check-cast v0, Lorg/json/JSONObject;
    :try_end_224c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2240 .. :try_end_224c} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2240 .. :try_end_224c} :catch_222c
    .catchall {:try_start_2240 .. :try_end_224c} :catchall_dfb

    move-object v6, v0

    goto :goto_2251

    :cond_224e
    move-object/from16 v61, v6

    const/4 v6, 0x0

    .line 338
    :goto_2251
    :try_start_2251
    instance-of v0, v1, Lkotlin/Result$Failure;
    :try_end_2253
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2251 .. :try_end_2253} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2251 .. :try_end_2253} :catch_276d
    .catchall {:try_start_2251 .. :try_end_2253} :catchall_dfb

    if-nez v0, :cond_2268

    if-eqz v6, :cond_2264

    .line 339
    :try_start_2257
    const-string v0, "rolled_back"

    move-object/from16 v57, v1

    const/4 v1, 0x0

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0
    :try_end_2260
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2257 .. :try_end_2260} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2257 .. :try_end_2260} :catch_222c
    .catchall {:try_start_2257 .. :try_end_2260} :catchall_dfb

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2266

    goto :goto_226a

    :cond_2264
    move-object/from16 v57, v1

    :cond_2266
    const/4 v1, 0x0

    goto :goto_226b

    :cond_2268
    move-object/from16 v57, v1

    :goto_226a
    const/4 v1, 0x1

    .line 340
    :goto_226b
    :try_start_226b
    invoke-static/range {v57 .. v57}, Lkotlin/Result;->isSuccess-impl(Ljava/lang/Object;)Z

    move-result v0
    :try_end_226f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_226b .. :try_end_226f} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_226b .. :try_end_226f} :catch_276d
    .catchall {:try_start_226b .. :try_end_226f} :catchall_dfb

    if-eqz v0, :cond_2284

    if-eqz v6, :cond_2284

    .line 341
    :try_start_2273
    const-string v0, "all_6_gates_pass"

    move/from16 v58, v1

    const/4 v1, 0x0

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0
    :try_end_227c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2273 .. :try_end_227c} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2273 .. :try_end_227c} :catch_222c
    .catchall {:try_start_2273 .. :try_end_227c} :catchall_dfb

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2286

    if-nez v58, :cond_2286

    const/16 v83, 0x1

    goto :goto_2288

    :cond_2284
    move/from16 v58, v1

    :cond_2286
    const/16 v83, 0x0

    .line 342
    :goto_2288
    :try_start_2288
    invoke-static/range {v57 .. v57}, Lkotlin/Result;->isSuccess-impl(Ljava/lang/Object;)Z

    move-result v0
    :try_end_228c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2288 .. :try_end_228c} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2288 .. :try_end_228c} :catch_276d
    .catchall {:try_start_2288 .. :try_end_228c} :catchall_dfb

    if-eqz v0, :cond_22a7

    if-nez v58, :cond_22a7

    .line 343
    :try_start_2290
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 344
    iget-object v0, v5, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 345
    invoke-static {v0, v2}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->parseVivoRfUpgradeOk$app(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-result-object v0
    :try_end_2298
    .catchall {:try_start_2290 .. :try_end_2298} :catchall_2299

    goto :goto_229e

    :catchall_2299
    move-exception v0

    :try_start_229a
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 346
    :goto_229e
    instance-of v1, v0, Lkotlin/Result$Failure;

    if-eqz v1, :cond_22a3

    const/4 v0, 0x0

    .line 347
    :cond_22a3
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
    :try_end_22a5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_229a .. :try_end_22a5} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_229a .. :try_end_22a5} :catch_222c
    .catchall {:try_start_229a .. :try_end_22a5} :catchall_dfb

    move-object v1, v0

    goto :goto_22a8

    :cond_22a7
    const/4 v1, 0x0

    :goto_22a8
    if-eqz v83, :cond_22ac

    if-nez v1, :cond_22af

    .line 348
    :cond_22ac
    :try_start_22ac
    invoke-static {v8, v9, v10, v12, v2}, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->runInlineOptimization$restoreBaselineJobMarkers(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V
    :try_end_22af
    .catch Ljava/util/concurrent/CancellationException; {:try_start_22ac .. :try_end_22af} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_22ac .. :try_end_22af} :catch_276d
    .catchall {:try_start_22ac .. :try_end_22af} :catchall_dfb

    :cond_22af
    if-eqz v6, :cond_2337

    .line 349
    :try_start_22b1
    const-string v0, "before"

    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    move-object/from16 v57, v1

    .line 350
    const-string v1, "after"

    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    .line 351
    new-instance v82, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;
    :try_end_22c1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_22b1 .. :try_end_22c1} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_22b1 .. :try_end_22c1} :catch_2333
    .catchall {:try_start_22b1 .. :try_end_22c1} :catchall_dfb

    .line 352
    const-string v6, "loss_pct"

    if-eqz v0, :cond_22d9

    move-object/from16 v59, v12

    const/4 v12, -0x1

    :try_start_22c8
    invoke-virtual {v0, v6, v12}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v52

    move/from16 v84, v52

    goto :goto_22de

    :catch_22cf
    move-exception v0

    :goto_22d0
    move-object v15, v2

    move-object v1, v8

    move-object v14, v10

    move-object/from16 v28, v54

    :goto_22d5
    move-object/from16 v8, v59

    goto/16 :goto_3812

    :cond_22d9
    move-object/from16 v59, v12

    const/4 v12, -0x1

    move/from16 v84, v12

    :goto_22de
    if-eqz v1, :cond_22e7

    .line 353
    invoke-virtual {v1, v6, v12}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v6

    move/from16 v85, v6

    goto :goto_22e9

    :cond_22e7
    const/16 v85, -0x1

    :goto_22e9
    if-eqz v0, :cond_22f6

    move-object/from16 v12, v102

    const/16 v6, -0x3e7

    .line 354
    invoke-virtual {v0, v12, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    move/from16 v86, v0

    goto :goto_22fc

    :cond_22f6
    move-object/from16 v12, v102

    const/16 v6, -0x3e7

    move/from16 v86, v6

    :goto_22fc
    if-eqz v1, :cond_2305

    .line 355
    invoke-virtual {v1, v12, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    move/from16 v87, v0

    goto :goto_2307

    :cond_2305
    move/from16 v87, v6

    .line 356
    :goto_2307
    iget v0, v13, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 357
    iget v6, v15, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    if-eqz v1, :cond_2322

    move/from16 v89, v6

    .line 358
    const-string v6, "ims_clean"

    move-object/from16 v102, v12

    const/4 v12, 0x1

    invoke-virtual {v1, v6, v12}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    if-nez v1, :cond_231e

    const/4 v1, 0x1

    const/16 v50, 0x1

    goto :goto_2327

    :cond_231e
    :goto_231e
    const/4 v1, 0x1

    const/16 v50, 0x0

    goto :goto_2327

    :cond_2322
    move/from16 v89, v6

    move-object/from16 v102, v12

    goto :goto_231e

    :goto_2327
    xor-int/lit8 v90, v50, 0x1

    move/from16 v88, v0

    .line 359
    invoke-direct/range {v82 .. v90}, Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;-><init>(ZIIIIIIZ)V

    move/from16 v1, v83

    move-object/from16 v6, v82

    goto :goto_233f

    :catch_2333
    move-exception v0

    move-object/from16 v59, v12

    goto :goto_22d0

    :cond_2337
    move-object/from16 v57, v1

    move-object/from16 v59, v12

    move/from16 v1, v83

    move-object/from16 v6, v112

    :goto_233f
    if-eqz v14, :cond_2360

    .line 360
    invoke-static {v14}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0
    :try_end_2345
    .catch Ljava/util/concurrent/CancellationException; {:try_start_22c8 .. :try_end_2345} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_22c8 .. :try_end_2345} :catch_22cf
    .catchall {:try_start_22c8 .. :try_end_2345} :catchall_dfb

    if-eqz v0, :cond_2348

    goto :goto_2360

    .line 361
    :cond_2348
    :try_start_2348
    iget-object v0, v5, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 362
    iget-object v12, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v12, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    invoke-virtual {v3, v11, v0, v14, v12}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->submitDiagnosisVerify(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_2352
    .catchall {:try_start_2348 .. :try_end_2352} :catchall_2353

    goto :goto_2358

    :catchall_2353
    move-exception v0

    .line 363
    :try_start_2354
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 364
    :goto_2358
    instance-of v12, v0, Lkotlin/Result$Failure;

    if-eqz v12, :cond_235d

    const/4 v0, 0x0

    .line 365
    :cond_235d
    check-cast v0, Lorg/json/JSONObject;

    goto :goto_2361

    :cond_2360
    :goto_2360
    const/4 v0, 0x0

    :goto_2361
    if-eqz v0, :cond_2370

    .line 366
    const-string v12, "requeuedForNextRound"

    move-object/from16 v60, v14

    const/4 v14, 0x0

    invoke-virtual {v0, v12, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v12

    const/4 v14, 0x1

    if-ne v12, v14, :cond_2372

    goto :goto_237e

    :cond_2370
    move-object/from16 v60, v14

    :cond_2372
    if-eqz v0, :cond_2380

    .line 367
    const-string v12, "requeuedForRound2"

    const/4 v14, 0x0

    invoke-virtual {v0, v12, v14}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v12
    :try_end_237b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2354 .. :try_end_237b} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2354 .. :try_end_237b} :catch_22cf
    .catchall {:try_start_2354 .. :try_end_237b} :catchall_dfb

    const/4 v14, 0x1

    if-ne v12, v14, :cond_2380

    :goto_237e
    const/4 v12, 0x1

    goto :goto_2381

    :cond_2380
    const/4 v12, 0x0

    :goto_2381
    if-nez v1, :cond_24fb

    if-eqz v12, :cond_24fb

    const/4 v14, 0x4

    if-ge v7, v14, :cond_24fb

    .line 368
    :try_start_2388
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Number;

    invoke-virtual {v14}, Ljava/lang/Number;->longValue()J

    move-result-wide v62
    :try_end_2392
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2388 .. :try_end_2392} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2388 .. :try_end_2392} :catch_24f5
    .catchall {:try_start_2388 .. :try_end_2392} :catchall_dfb

    sub-long v62, p1, v62

    const-wide/32 v64, 0xea60

    cmp-long v14, v62, v64

    if-lez v14, :cond_24fb

    if-eqz v0, :cond_23ac

    add-int/lit8 v14, v7, 0x1

    move/from16 v62, v12

    move-object/from16 v12, v77

    .line 369
    :try_start_23a3
    invoke-virtual {v0, v12, v14}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    invoke-static {v0, v14}, Lkotlin/UnsignedKt;->coerceAtLeast(II)I

    move-result v0
    :try_end_23ab
    .catch Ljava/util/concurrent/CancellationException; {:try_start_23a3 .. :try_end_23ab} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_23a3 .. :try_end_23ab} :catch_22cf
    .catchall {:try_start_23a3 .. :try_end_23ab} :catchall_dfb

    goto :goto_23b2

    :cond_23ac
    move/from16 v62, v12

    move-object/from16 v12, v77

    add-int/lit8 v0, v7, 0x1

    .line 370
    :goto_23b2
    :try_start_23b2
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Number;

    move-object/from16 v63, v15

    invoke-virtual {v14}, Ljava/lang/Number;->longValue()J

    move-result-wide v14

    move-object/from16 v77, v12

    .line 371
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v64, v1

    const-string v1, "C\u1ea5u h\u00ecnh v\u00f2ng "

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " ch\u01b0a v\u01b0\u1ee3t qua C\u1ed5ng nghi\u1ec7m thu s\u00f3ng s\u1ed1ng t\u1ea1i v\u1ecb tr\u00ed n\u00e0y -> \u0110\u00e3 kh\u00f4i ph\u1ee5c m\u1ed1c chu\u1ea9n & y\u00eau c\u1ea7u AI tinh ch\u1ec9nh l\u1ea1i v\u00f2ng "

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "..."

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 372
    invoke-static/range {v16 .. v17}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    move-result-object v1

    move-object/from16 v12, v55

    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;
    :try_end_23ef
    .catch Ljava/util/concurrent/CancellationException; {:try_start_23b2 .. :try_end_23ef} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_23b2 .. :try_end_23ef} :catch_24f5
    .catchall {:try_start_23b2 .. :try_end_23ef} :catchall_dfb

    move-object/from16 v55, v2

    move-object/from16 v2, v54

    :try_start_23f3
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    iput-object v9, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_23fb
    .catch Ljava/util/concurrent/CancellationException; {:try_start_23f3 .. :try_end_23fb} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_23f3 .. :try_end_23fb} :catch_24f1
    .catchall {:try_start_23f3 .. :try_end_23fb} :catchall_dfb

    move-object/from16 v54, v10

    move-object/from16 v10, v59

    :try_start_23ff
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;
    :try_end_2401
    .catch Ljava/util/concurrent/CancellationException; {:try_start_23ff .. :try_end_2401} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_23ff .. :try_end_2401} :catch_24ed
    .catchall {:try_start_23ff .. :try_end_2401} :catchall_dfb

    move-object/from16 v59, v10

    move-object/from16 v10, v28

    :try_start_2405
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v28, v11

    move-object/from16 v11, v53

    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v53, v11

    move-object/from16 v11, v45

    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v45, v11

    move-object/from16 v11, v38

    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v38, v11

    move-object/from16 v11, v169

    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v65, v11

    move-object/from16 v11, v32

    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v89, v6

    move-object/from16 v6, v63

    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v63, v6

    const/4 v6, 0x0

    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    move/from16 v6, v170

    iput-boolean v6, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    move-object/from16 v32, v10

    move-object/from16 v66, v11

    move-wide/from16 v10, p1

    iput-wide v10, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v69, v10

    move-wide/from16 v10, v171

    iput-wide v10, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    iput-wide v14, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 p1, v14

    const-wide/16 v14, 0x0

    iput-wide v14, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move/from16 v14, v176

    iput v14, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v15, v175

    iput v15, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v67, v15

    move/from16 v15, v173

    iput v15, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    move/from16 v15, v58

    iput v15, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I

    move/from16 v15, v64

    iput v15, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I

    move/from16 v15, v62

    iput v15, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$6:I

    iput v7, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$7:I

    move/from16 v7, v44

    iput v7, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    move-object/from16 v7, v76

    invoke-interface {v7, v1, v12}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v15, v81

    if-ne v1, v15, :cond_2487

    move-object v8, v15

    goto/16 :goto_3710

    :cond_2487
    move-object/from16 v74, v2

    move-object/from16 v95, v4

    move-object v2, v5

    move/from16 v60, v6

    move-object/from16 v72, v9

    move-wide/from16 v96, v10

    move-object v10, v13

    move-object/from16 v6, v28

    move-object/from16 v64, v38

    move-object/from16 v62, v45

    move-object/from16 v93, v54

    move-object/from16 v4, v55

    move-object/from16 v94, v59

    move-object/from16 v1, v63

    move-object/from16 v98, v65

    move/from16 v101, v67

    const-wide/16 v99, 0x0

    move v5, v0

    move-object/from16 v65, v8

    move-object/from16 v67, v12

    move-object/from16 v63, v32

    move-object/from16 v0, v66

    move-wide/from16 v8, p1

    move-object/from16 v66, v53

    move-object/from16 v53, v89

    :goto_24b6
    move-object/from16 v32, v7

    move-object v12, v15

    move-object/from16 v28, v27

    move-object/from16 v11, v56

    move-object/from16 v15, v64

    move-object/from16 v7, v66

    move-object/from16 v38, v68

    move-wide/from16 p1, v69

    move-object/from16 v27, v71

    move-object/from16 v64, v72

    move-object/from16 v66, v74

    move-object/from16 v13, v75

    move-object/from16 v45, v102

    const/16 v44, 0x6

    const/16 v49, 0x0

    const/16 v50, 0x1

    move-object/from16 v72, v0

    move-wide/from16 v56, v8

    move/from16 v68, v14

    move-object/from16 v8, v73

    move-object/from16 v14, v77

    move-object/from16 v9, v78

    goto/16 :goto_dbd

    :catch_24e3
    move-exception v0

    :goto_24e4
    move-object/from16 v28, v2

    move-object v1, v8

    move-object/from16 v14, v54

    move-object/from16 v15, v55

    goto/16 :goto_22d5

    :catch_24ed
    move-exception v0

    move-object/from16 v59, v10

    goto :goto_24e4

    :catch_24f1
    move-exception v0

    :goto_24f2
    move-object/from16 v54, v10

    goto :goto_24e4

    :catch_24f5
    move-exception v0

    move-object/from16 v55, v2

    move-object/from16 v2, v54

    goto :goto_24f2

    :cond_24fb
    move-wide/from16 v69, p1

    move-object/from16 v89, v6

    move/from16 v180, v12

    move-object/from16 v63, v15

    move-object/from16 v66, v32

    move-object/from16 v12, v55

    move-object/from16 v179, v81

    move-object/from16 v65, v169

    move/from16 v6, v170

    move/from16 v15, v173

    move/from16 v67, v175

    move/from16 v14, v176

    move-object/from16 v55, v2

    move-object/from16 v32, v28

    move-object/from16 v2, v54

    move-object/from16 v54, v10

    move-object/from16 v28, v11

    move-wide/from16 v10, v171

    if-eqz v57, :cond_2528

    if-nez v1, :cond_2532

    if-nez v58, :cond_2528

    if-nez v60, :cond_2528

    goto :goto_2532

    :cond_2528
    move-object/from16 p1, v55

    move-object/from16 v1, v174

    move-object/from16 v55, v2

    move-object/from16 v2, v32

    goto/16 :goto_272f

    :cond_2532
    :goto_2532
    if-eqz v0, :cond_253d

    move/from16 v64, v1

    move-object/from16 v1, v71

    .line 373
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_253c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2405 .. :try_end_253c} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2405 .. :try_end_253c} :catch_24e3
    .catchall {:try_start_2405 .. :try_end_253c} :catchall_dfb

    goto :goto_2542

    :cond_253d
    move/from16 v64, v1

    move-object/from16 v1, v71

    const/4 v0, 0x0

    :goto_2542
    if-nez v0, :cond_2546

    move-object/from16 v0, v46

    :cond_2546
    move-object/from16 v71, v1

    move-object/from16 v1, v73

    .line 374
    :try_start_254a
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26ba

    .line 375
    new-instance v79, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 376
    const-string v82, "AWAITING_USER_VERIFY"

    const/16 v0, 0x5b

    .line 377
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v97

    const v98, 0x1ff7f7

    const/16 v80, 0x0

    const/16 v81, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v86, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v90, 0x0

    const/16 v91, 0x0

    const/16 v92, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v95, 0x0

    const/16 v96, 0x0

    .line 378
    invoke-direct/range {v79 .. v98}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v73, v1

    move-object/from16 v0, v79

    move-object/from16 v1, v89

    .line 379
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 380
    const-string v0, "\u2713 \u0110\u00e3 n\u1ea1p c\u1ea5u h\u00ecnh AI v\u00e0 v\u01b0\u1ee3t qua 6 C\u1ed5ng nghi\u1ec7m thu s\u00f3ng s\u1ed1ng \u2014 m\u1eddi b\u1ea1n th\u1eed g\u1ecdi/l\u01b0\u1edbt m\u1ea1ng th\u1ef1c t\u1ebf v\u00e0 b\u1ea5m x\u00e1c nh\u1eadn b\u00ean d\u01b0\u1edbi..."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 381
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    move/from16 v62, v14

    move/from16 v60, v15

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v14

    .line 382
    invoke-static/range {v36 .. v37}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;
    :try_end_25a2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_254a .. :try_end_25a2} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_254a .. :try_end_25a2} :catch_26b4
    .catchall {:try_start_254a .. :try_end_25a2} :catchall_dfb

    move-object/from16 v72, v5

    move-object/from16 v5, v55

    :try_start_25a6
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    iput-object v9, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;
    :try_end_25ae
    .catch Ljava/util/concurrent/CancellationException; {:try_start_25a6 .. :try_end_25ae} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_25a6 .. :try_end_25ae} :catch_26b0
    .catchall {:try_start_25a6 .. :try_end_25ae} :catchall_dfb

    move-object/from16 v55, v2

    move-object/from16 v2, v54

    :try_start_25b2
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_25b4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_25b2 .. :try_end_25b4} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_25b2 .. :try_end_25b4} :catch_26ac
    .catchall {:try_start_25b2 .. :try_end_25b4} :catchall_dfb

    move-object/from16 v54, v2

    move-object/from16 v2, v59

    :try_start_25b8
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;
    :try_end_25ba
    .catch Ljava/util/concurrent/CancellationException; {:try_start_25b8 .. :try_end_25ba} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_25b8 .. :try_end_25ba} :catch_26a8
    .catchall {:try_start_25b8 .. :try_end_25ba} :catchall_dfb

    move-object/from16 v59, v2

    move-object/from16 v2, v32

    :try_start_25be
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v32, v4

    move-object/from16 v4, v28

    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v28, v4

    move-object/from16 v4, v53

    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v53, v4

    move-object/from16 v4, v45

    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v45, v4

    move-object/from16 v4, v38

    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v38, v4

    move-object/from16 v4, v57

    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v57, v4

    move-object/from16 v4, v66

    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v89, v1

    move-object/from16 v1, v63

    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v63, v1

    const/4 v1, 0x0

    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    iput-boolean v6, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z
    :try_end_25fd
    .catch Ljava/util/concurrent/CancellationException; {:try_start_25be .. :try_end_25fd} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_25be .. :try_end_25fd} :catch_26a4
    .catchall {:try_start_25be .. :try_end_25fd} :catchall_dfb

    move-object/from16 v66, v4

    move-object v1, v5

    move-wide/from16 v4, v69

    :try_start_2602
    iput-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    iput-wide v10, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    iput-wide v14, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v69, v4

    move-wide/from16 v4, v177

    iput-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J
    :try_end_260e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2602 .. :try_end_260e} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2602 .. :try_end_260e} :catch_26a0
    .catchall {:try_start_2602 .. :try_end_260e} :catchall_dfb

    move-object/from16 p1, v1

    move/from16 v1, v62

    :try_start_2612
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v62, v1

    move/from16 v1, v67

    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iput v7, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v67, v1

    move/from16 v1, v60

    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    move/from16 v1, v58

    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I

    move/from16 v1, v64

    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$5:I

    move/from16 v1, v180

    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$6:I

    const/4 v1, 0x7

    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    move-object/from16 v1, v76

    invoke-interface {v1, v0, v12}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-wide/from16 v64, v4

    move-object/from16 v4, v179

    if-ne v0, v4, :cond_2640

    move-object v8, v4

    goto/16 :goto_3710

    :cond_2640
    move-object/from16 v0, p1

    move/from16 v60, v6

    move v5, v7

    move-wide/from16 v96, v10

    move-object v10, v13

    move-object/from16 v6, v28

    move-object/from16 v95, v32

    move-object/from16 v7, v53

    move-object/from16 v93, v54

    move-object/from16 v98, v57

    move-object/from16 v94, v59

    move-wide/from16 v99, v64

    move/from16 v101, v67

    move-object/from16 v53, v89

    move-object v11, v2

    move-object/from16 v65, v8

    move-object/from16 v64, v9

    move-object/from16 v67, v12

    move-wide v8, v14

    move-object/from16 v15, v38

    move/from16 v12, v62

    move-object/from16 v2, v72

    move-object/from16 v62, v45

    move-object/from16 v72, v66

    move-object/from16 v66, v55

    :goto_266e
    move-object/from16 v32, v1

    move-object/from16 v28, v27

    move-object/from16 v1, v63

    move-object/from16 v38, v68

    move-wide/from16 p1, v69

    move-object/from16 v27, v71

    move-object/from16 v13, v75

    move-object/from16 v14, v77

    move-object/from16 v45, v102

    const/16 v44, 0x6

    const/16 v49, 0x0

    const/16 v50, 0x1

    move-object/from16 v63, v11

    move/from16 v68, v12

    move-object/from16 v11, v56

    move-object v12, v4

    move-wide/from16 v56, v8

    move-object/from16 v8, v73

    move-object/from16 v9, v78

    move-object v4, v0

    goto/16 :goto_dbd

    :catch_2696
    move-exception v0

    :goto_2697
    move-object/from16 v15, p1

    move-object v1, v8

    move-object/from16 v14, v54

    move-object/from16 v28, v55

    goto/16 :goto_22d5

    :catch_26a0
    move-exception v0

    move-object/from16 p1, v1

    goto :goto_2697

    :catch_26a4
    move-exception v0

    :goto_26a5
    move-object/from16 p1, v5

    goto :goto_2697

    :catch_26a8
    move-exception v0

    move-object/from16 v59, v2

    goto :goto_26a5

    :catch_26ac
    move-exception v0

    move-object/from16 v54, v2

    goto :goto_26a5

    :catch_26b0
    move-exception v0

    move-object/from16 v55, v2

    goto :goto_26a5

    :catch_26b4
    move-exception v0

    move-object/from16 p1, v55

    move-object/from16 v55, v2

    goto :goto_2697

    :cond_26ba
    move-object/from16 p1, v55

    move-object/from16 v1, v174

    move-object/from16 v55, v2

    .line 383
    iget v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->followUpRemaining:I

    const/4 v7, 0x6

    .line 384
    invoke-static {v0, v7}, Lkotlin/UnsignedKt;->coerceAtLeast(II)I

    move-result v0

    .line 385
    iget-boolean v2, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rfTelemetryDegraded:Z

    .line 386
    invoke-interface/range {v66 .. v66}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_26d2

    move-object/from16 v20, v66

    goto :goto_26d4

    :cond_26d2
    const/16 v20, 0x0

    .line 387
    :goto_26d4
    new-instance v11, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 388
    const-string v14, "VERIFIED_PASS"

    .line 389
    sget-object v24, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 390
    sget-object v25, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 391
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v26

    .line 392
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v27

    const/16 v0, 0x5d

    .line 393
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v29

    const v30, 0x1031f7

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v28, 0x0

    move-object/from16 v21, v89

    .line 394
    invoke-direct/range {v11 .. v30}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    .line 395
    invoke-virtual {v3, v11}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 396
    const-string v0, "\u2713 \u0110\u00e3 n\u1ea1p c\u1ea5u h\u00ecnh AI v\u00e0 v\u01b0\u1ee3t qua ki\u1ec3m \u0111\u1ecbnh s\u00f3ng s\u1ed1ng (4G/5G & nghe g\u1ecdi \u1ed5n \u0111\u1ecbnh)!"

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 397
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    if-eqz v0, :cond_1f16

    .line 398
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2717

    goto/16 :goto_1f16

    .line 399
    :cond_2717
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    .line 400
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v6, v68

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    goto/16 :goto_1f16

    .line 401
    :goto_272f
    new-instance v10, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 402
    const-string v13, "ROLLED_BACK"

    .line 403
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rootCauseCategory:Ljava/lang/String;

    move-object/from16 v11, v20

    .line 404
    invoke-static {v11, v0, v2}, Lkotlin/UnsignedKt;->computeEscalationRecommended$app(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    .line 405
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v23

    const/16 v28, 0x0

    const v29, 0x3e3df7

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    .line 406
    invoke-direct/range {v10 .. v29}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    .line 407
    invoke-virtual {v3, v10}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 408
    const-string v0, "C\u1ea5u h\u00ecnh th\u1eed nghi\u1ec7m ch\u01b0a \u0111\u1ea1t ng\u01b0\u1ee1ng t\u1ea1i v\u00f9ng s\u00f3ng n\u00e0y -> H\u1ec7 th\u1ed1ng \u0111\u00e3 gi\u1eef nguy\u00ean c\u1ea5u h\u00ecnh s\u00f3ng chu\u1ea9n \u1ed5n \u0111\u1ecbnh nh\u1ea5t."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_2769
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2612 .. :try_end_2769} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2612 .. :try_end_2769} :catch_2696
    .catchall {:try_start_2612 .. :try_end_2769} :catchall_dfb

    move-object/from16 v98, v65

    goto/16 :goto_37a9

    :catch_276d
    move-exception v0

    move-object/from16 p1, v2

    move-object/from16 v59, v12

    move-object/from16 v55, v54

    move-object/from16 v54, v10

    goto/16 :goto_2697

    :catch_2778
    move-exception v0

    :goto_2779
    move-object/from16 v1, v32

    move-object/from16 v9, v38

    move-object/from16 v14, v45

    move-object/from16 v15, v54

    :goto_2781
    move-object/from16 v8, v64

    goto/16 :goto_3812

    :catch_2785
    move-exception v0

    :goto_2786
    move-object/from16 v54, v13

    goto :goto_2779

    :catch_2789
    move-exception v0

    move-object/from16 v64, v12

    goto :goto_2786

    :catch_278d
    move-exception v0

    move-object/from16 v45, v12

    move-object/from16 v54, v13

    :goto_2792
    move-object/from16 v64, v94

    goto :goto_2779

    :catch_2795
    move-exception v0

    move-object/from16 v38, v12

    move-object/from16 v54, v13

    :goto_279a
    move-object/from16 v45, v93

    goto :goto_2792

    :catch_279d
    move-exception v0

    move-object/from16 v32, v12

    move-object/from16 v54, v13

    move-object/from16 v38, v64

    goto :goto_279a

    :catch_27a5
    move-exception v0

    move-object/from16 v28, v12

    move-object/from16 v54, v13

    move-object/from16 v38, v64

    move-object/from16 v32, v65

    goto :goto_279a

    :catch_27af
    move-exception v0

    move-object/from16 v54, v13

    :goto_27b2
    move-object/from16 v38, v64

    move-object/from16 v32, v65

    move-object/from16 v28, v66

    goto :goto_279a

    :catch_27b9
    move-exception v0

    move-object/from16 v54, v53

    goto :goto_27b2

    :catch_27bd
    move-exception v0

    goto :goto_27b2

    :sswitch_27bf
    move-object/from16 v84, v1

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move-object v10, v11

    move-object/from16 v75, v13

    move-object/from16 v82, v20

    move-object/from16 v1, v32

    move-object/from16 v102, v45

    move/from16 v9, v60

    move-object/from16 v60, v63

    move-object/from16 v32, v65

    move-object/from16 v81, v76

    move-object/from16 v45, v93

    move-object/from16 v65, v95

    move-wide/from16 v79, v96

    move-wide/from16 v7, v99

    move/from16 v76, v101

    move-object/from16 v63, v2

    move-object/from16 v20, v14

    move-object/from16 v2, v62

    move-wide/from16 v13, v71

    move-object/from16 v62, v15

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v28, v66

    move-object/from16 v15, v98

    move-wide/from16 v214, p1

    move/from16 p1, v4

    move-object/from16 p2, v6

    move-object v4, v12

    move-object/from16 v6, v67

    move/from16 v12, v68

    move-wide/from16 v66, v214

    move-object/from16 v68, v38

    move-object/from16 v38, v64

    move-object/from16 v64, v94

    .line 409
    :try_start_2807
    const-string v11, "AWAITING_OWNER_APPROVAL"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_281d

    move/from16 v10, p1

    move-object/from16 v11, p2

    move-object/from16 p2, v5

    move-object/from16 v55, v15

    move-object/from16 v14, v54

    move-object/from16 v1, v60

    goto/16 :goto_2f64

    :cond_281d
    const-wide/16 v47, 0x0

    cmp-long v10, v7, v47

    if-nez v10, :cond_2896

    .line 410
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    move-object/from16 v11, p2

    .line 411
    iget-object v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    if-eqz v10, :cond_286d

    .line 412
    invoke-static {v10}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_283a

    goto :goto_286d

    .line 413
    :cond_283a
    new-instance v113, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 414
    iget-object v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    const/16 v131, 0x0

    const v132, 0x3fff7f

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v116, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v121, 0x0

    const/16 v122, 0x0

    const/16 v123, 0x0

    const/16 v124, 0x0

    const/16 v125, 0x0

    const/16 v126, 0x0

    const/16 v127, 0x0

    const/16 v128, 0x0

    const/16 v129, 0x0

    const/16 v130, 0x0

    move-object/from16 v120, v10

    .line 415
    invoke-direct/range {v113 .. v132}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v10, v113

    invoke-virtual {v3, v10}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 416
    :cond_286d
    :goto_286d
    const-string v10, "AI ph\u00e1t hi\u1ec7n bi\u1ebfn th\u1ec3 s\u00f3ng \u0111\u1eb7c th\u00f9 \u2014 \u0111ang ch\u1edd x\u00e1c nh\u1eadn an to\u00e0n b\u1ed5 sung..."

    invoke-virtual {v3, v10}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    move-wide/from16 v212, v7

    move-wide v10, v13

    move-object/from16 v55, v15

    move-object/from16 v7, v27

    move-object/from16 v52, v33

    move-object/from16 v14, v54

    move/from16 v15, v76

    move-object/from16 v20, v82

    const/16 v39, 0x4

    move-object/from16 v54, v2

    move-object v8, v4

    move v13, v12

    move-object/from16 v82, v60

    move-object/from16 v2, v62

    move-object/from16 v4, v112

    move-object v12, v1

    move/from16 v60, v9

    move-object/from16 v62, v40

    move/from16 v9, p1

    goto/16 :goto_f99

    :cond_2896
    move-object/from16 v11, p2

    .line 417
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->longValue()J

    move-result-wide v55

    sub-long v55, v55, v7

    const-wide/32 v57, 0x493e0

    cmp-long v10, v55, v57

    if-ltz v10, :cond_2909

    .line 418
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->status:Ljava/lang/String;

    .line 419
    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rootCauseCategory:Ljava/lang/String;

    if-nez v1, :cond_28b4

    move-object/from16 v119, v46

    goto :goto_28b6

    :cond_28b4
    move-object/from16 v119, v1

    .line 420
    :goto_28b6
    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    if-eqz v1, :cond_28c3

    .line 421
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_28c3

    move-object/from16 v120, v1

    goto :goto_28c5

    :cond_28c3
    const/16 v120, 0x0

    .line 422
    :goto_28c5
    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->status:Ljava/lang/String;

    .line 423
    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rootCauseCategory:Ljava/lang/String;

    move-object/from16 v10, v60

    .line 424
    invoke-static {v1, v2, v10}, Lkotlin/UnsignedKt;->computeEscalationRecommended$app(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    .line 425
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v126

    .line 426
    new-instance v113, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v121, 0x0

    const/16 v122, 0x0

    const/16 v123, 0x0

    const/16 v124, 0x0

    const/16 v125, 0x0

    const/16 v127, 0x0

    const/16 v128, 0x0

    const/16 v129, 0x0

    const/16 v130, 0x0

    const/16 v131, 0x0

    const v132, 0x3eff37

    move-object/from16 v116, v0

    invoke-direct/range {v113 .. v132}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v113

    .line 427
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 428
    const-string v0, "\u2713 \u0110\u00e3 \u00e1p d\u1ee5ng c\u1ea5u h\u00ecnh s\u00f3ng & b\u0103ng t\u1ea7n chu\u1ea9n an to\u00e0n nh\u1ea5t trong l\u00fac ch\u1edd c\u1ea5u h\u00ecnh m\u1edf r\u1ed9ng."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    move-object/from16 v33, v3

    move-object/from16 v55, v15

    goto/16 :goto_37a5

    :cond_2909
    move/from16 v10, p1

    move-object/from16 v11, p3

    move-object/from16 p2, v5

    move-wide/from16 v58, v7

    move-wide/from16 v56, v13

    move-object/from16 v55, v15

    move-object/from16 v13, v33

    move-object/from16 v53, v54

    move-object/from16 v15, v84

    const/16 v39, 0x4

    move-object v7, v1

    move-object/from16 v54, v2

    move-object v8, v4

    move-object/from16 v1, v60

    move-object/from16 v2, v62

    move-wide/from16 v4, v79

    :goto_2927
    move-object/from16 v62, v40

    goto/16 :goto_2ee8

    :sswitch_292b
    move-object/from16 v84, v1

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move-object v10, v11

    move-object/from16 v179, v12

    move-object/from16 v75, v13

    move-object/from16 v82, v20

    move-object/from16 v102, v45

    move/from16 v9, v60

    move-object/from16 v1, v63

    move/from16 v12, v68

    move-object/from16 v81, v76

    move-object/from16 v45, v93

    move-wide/from16 v79, v96

    move-wide/from16 v7, v99

    move/from16 v76, v101

    move-object/from16 v63, v2

    move-object v11, v6

    move-object/from16 v20, v14

    move-object/from16 v60, v32

    move-object/from16 v68, v38

    move-object/from16 v2, v62

    move-object/from16 v38, v64

    move-object/from16 v32, v65

    move-object/from16 v6, v67

    move-wide/from16 v13, v71

    move-object/from16 v64, v94

    move-object/from16 v65, v95

    move-object/from16 v62, v15

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v28, v66

    move-object/from16 v15, v98

    move-wide/from16 v66, p1

    move/from16 p1, v4

    .line 429
    const-string v4, "PENDING_AGY"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2981

    :goto_2979
    move/from16 v10, p1

    move-object/from16 p2, v5

    move-object/from16 v55, v15

    goto/16 :goto_f08

    .line 430
    :cond_2981
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    sub-long/2addr v10, v13

    const-wide/16 v55, 0x5dc0

    cmp-long v4, v10, v55

    if-ltz v4, :cond_29d4

    .line 431
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->HEARTBEATS:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v10

    rem-int v10, v76, v10

    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v3, v4}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    add-int/lit8 v101, v76, 0x1

    .line 432
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v10
    :try_end_29af
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2807 .. :try_end_29af} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2807 .. :try_end_29af} :catch_2778
    .catchall {:try_start_2807 .. :try_end_29af} :catchall_dfb

    move-wide/from16 v212, v7

    move v13, v12

    move-object/from16 v55, v15

    move-object/from16 v7, v27

    move-object/from16 v52, v33

    move-object/from16 v14, v54

    move-object/from16 v12, v60

    move-object/from16 v20, v82

    move/from16 v15, v101

    move-object/from16 v4, v112

    move-object/from16 v8, v179

    const/16 v39, 0x4

    move-object/from16 v82, v1

    move-object/from16 v54, v2

    move/from16 v60, v9

    move-object/from16 v2, v62

    move/from16 v9, p1

    move-object/from16 v62, v40

    goto/16 :goto_f99

    :cond_29d4
    move/from16 v10, p1

    move-object/from16 v11, p3

    move-object/from16 p2, v5

    move-wide/from16 v58, v7

    move-wide/from16 v56, v13

    move-object/from16 v55, v15

    move-object/from16 v13, v33

    move-object/from16 v53, v54

    move-object/from16 v7, v60

    move-wide/from16 v4, v79

    move-object/from16 v15, v84

    move-object/from16 v8, v179

    const/16 v39, 0x4

    move-object/from16 v54, v2

    move-object/from16 v2, v62

    goto/16 :goto_2927

    :sswitch_29f4
    move-object/from16 v84, v1

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move/from16 v74, v10

    move-object v10, v11

    move-object/from16 v179, v12

    move-object/from16 v75, v13

    move-object/from16 v82, v20

    move-object/from16 v102, v45

    move/from16 v9, v60

    move-object/from16 v1, v63

    move/from16 v12, v68

    move-object/from16 v81, v76

    move-object/from16 v45, v93

    move-wide/from16 v79, v96

    move-wide/from16 v7, v99

    move/from16 v76, v101

    move-object/from16 v63, v2

    move-object v11, v6

    move-object/from16 v20, v14

    move-object/from16 v60, v32

    move-object/from16 v68, v38

    move-object/from16 v2, v62

    move-object/from16 v38, v64

    move-object/from16 v32, v65

    move-object/from16 v6, v67

    move-wide/from16 v13, v71

    move-object/from16 v64, v94

    move-object/from16 v65, v95

    move-object/from16 v62, v15

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v28, v66

    move-object/from16 v15, v98

    move-wide/from16 v66, p1

    move/from16 p1, v4

    .line 433
    :try_start_2a3c
    const-string v4, "PROBE_REQUESTED"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2a46

    goto/16 :goto_2979

    .line 434
    :cond_2a46
    iget-object v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->probePlan:Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;

    if-eqz v4, :cond_29d4

    .line 435
    iget-object v10, v4, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;->probeId:Ljava/lang/String;

    .line 436
    invoke-virtual {v2, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_29d4

    .line 437
    new-instance v113, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 438
    const-string v116, "PROBE_REQUESTED"

    const/16 v0, 0x48

    .line 439
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v131

    const v132, 0x1ffdf7

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v120, 0x0

    const/16 v121, 0x0

    const/16 v122, 0x0

    const/16 v123, 0x0

    const/16 v124, 0x0

    const/16 v125, 0x0

    const/16 v126, 0x0

    const/16 v127, 0x0

    const/16 v128, 0x0

    const/16 v129, 0x0

    const/16 v130, 0x0

    .line 440
    invoke-direct/range {v113 .. v132}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v113

    .line 441
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 442
    iget v0, v4, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;->count:I
    :try_end_2a89
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2a3c .. :try_end_2a89} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2a3c .. :try_end_2a89} :catch_2ee4
    .catchall {:try_start_2a3c .. :try_end_2a89} :catchall_dfb

    if-nez v0, :cond_2a95

    .line 443
    :try_start_2a8b
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;->wire:Ljava/lang/String;

    .line 444
    invoke-static {v0}, Lkotlin/UnsignedKt;->describeOpsOnlyProbe$app(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_2a94
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2a8b .. :try_end_2a94} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2a8b .. :try_end_2a94} :catch_2778
    .catchall {:try_start_2a8b .. :try_end_2a94} :catchall_dfb

    goto :goto_2aae

    .line 445
    :cond_2a95
    :try_start_2a95
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "\ud83d\udd2c AI b\u1eaft \u0111\u1ea7u \u0111o th\u1eed nghi\u1ec7m th\u1ef1c t\u1ebf "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " ph\u01b0\u01a1ng \u00e1n b\u0103ng t\u1ea7n & \u0103ng-ten ngay t\u1ea1i v\u1ecb tr\u00ed c\u1ee7a b\u1ea1n (Wi-Fi gi\u1eef nguy\u00ean k\u1ebft n\u1ed1i)..."

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 446
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 447
    :goto_2aae
    new-instance v0, Ljava/io/File;
    :try_end_2ab0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2a95 .. :try_end_2ab0} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2a95 .. :try_end_2ab0} :catch_2ee4
    .catchall {:try_start_2a95 .. :try_end_2ab0} :catchall_dfb

    move-object/from16 v11, p3

    move-object/from16 v10, v54

    :try_start_2ab4
    invoke-direct {v0, v10, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_2ab7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2ab4 .. :try_end_2ab7} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2ab4 .. :try_end_2ab7} :catch_2ecc
    .catchall {:try_start_2ab4 .. :try_end_2ab7} :catchall_dfb

    .line 448
    :try_start_2ab7
    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_2aba
    .catchall {:try_start_2ab7 .. :try_end_2aba} :catchall_2abb

    goto :goto_2abf

    :catchall_2abb
    move-exception v0

    :try_start_2abc
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 449
    :goto_2abf
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoFlashOrchestrator;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoFlashOrchestrator;

    .line 450
    const-string v54, "run_probe"

    move-object/from16 v59, v4

    move-object/from16 v4, v63

    .line 451
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->stockOrigin:Ljava/lang/String;
    :try_end_2ac9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2abc .. :try_end_2ac9} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2abc .. :try_end_2ac9} :catch_2ecc
    .catchall {:try_start_2abc .. :try_end_2ac9} :catchall_dfb

    move-object/from16 v53, v10

    .line 452
    :try_start_2acb
    iget-object v10, v4, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->rfVerifiedProfiles:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    const/16 v55, 0x1

    const/16 v58, 0x0

    move-object/from16 v56, v0

    move-object/from16 v57, v10

    .line 453
    invoke-static/range {v53 .. v59}, Lcom/xuannguyen/cmtoppo/core/VivoFlashOrchestrator;->stageRfRuntimeInputs(Ljava/io/File;Ljava/lang/String;ZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;Lcom/xuannguyen/cmtoppo/core/VivoSignedRfRecipeBundle;Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;)V
    :try_end_2ad8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2acb .. :try_end_2ad8} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2acb .. :try_end_2ad8} :catch_2ec1
    .catchall {:try_start_2acb .. :try_end_2ad8} :catchall_dfb

    move-object/from16 p3, v11

    move-object/from16 v10, v53

    move-object/from16 v11, v59

    .line 454
    :try_start_2ade
    invoke-virtual {v10}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;
    :try_end_2aeb
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2ade .. :try_end_2aeb} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2ade .. :try_end_2aeb} :catch_2ecc
    .catchall {:try_start_2ade .. :try_end_2aeb} :catchall_dfb

    move-object/from16 v63, v4

    move-object/from16 v4, v28

    :try_start_2aef
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
    :try_end_2af1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2aef .. :try_end_2af1} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2aef .. :try_end_2af1} :catch_2ee0
    .catchall {:try_start_2aef .. :try_end_2af1} :catchall_dfb

    move-object/from16 v28, v4

    move-object/from16 v4, v32

    :try_start_2af5
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;
    :try_end_2af7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2af5 .. :try_end_2af7} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2af5 .. :try_end_2af7} :catch_2edc
    .catchall {:try_start_2af5 .. :try_end_2af7} :catchall_dfb

    move-object/from16 v32, v4

    move-object/from16 v4, v38

    :try_start_2afb
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;
    :try_end_2afd
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2afb .. :try_end_2afd} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2afb .. :try_end_2afd} :catch_2ed8
    .catchall {:try_start_2afb .. :try_end_2afd} :catchall_dfb

    move-object/from16 v38, v4

    move-object/from16 v4, v45

    :try_start_2b01
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_2b03
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2b01 .. :try_end_2b03} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2b01 .. :try_end_2b03} :catch_2ed4
    .catchall {:try_start_2b01 .. :try_end_2b03} :catchall_dfb

    move-object/from16 v45, v4

    move-object/from16 v4, v64

    :try_start_2b07
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    iput-object v1, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;
    :try_end_2b0b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2b07 .. :try_end_2b0b} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2b07 .. :try_end_2b0b} :catch_2ed0
    .catchall {:try_start_2b07 .. :try_end_2b0b} :catchall_dfb

    move-object/from16 v64, v4

    move-object/from16 v4, v65

    :try_start_2b0f
    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v65, v4

    move-object/from16 v4, v69

    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v69, v4

    move-object/from16 v4, v85

    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v54, v2

    move-object/from16 v2, v62

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v55, v15

    move-object/from16 v15, v112

    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v112, v15

    move-object/from16 v15, v70

    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v70, v15

    move-object/from16 v15, v84

    iput-object v15, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;
    :try_end_2b3b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2b0f .. :try_end_2b3b} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2b0f .. :try_end_2b3b} :catch_2ecc
    .catchall {:try_start_2b0f .. :try_end_2b3b} :catchall_dfb

    move-object/from16 v53, v10

    const/4 v10, 0x0

    :try_start_2b3e
    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v11, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v10, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    iput-boolean v9, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    move-object/from16 v85, v4

    move-object/from16 p2, v5

    move-wide/from16 v4, v66

    iput-wide v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v66, v4

    move-wide/from16 v4, v79

    iput-wide v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    iput-wide v13, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    iput-wide v7, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    iput v12, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v10, v76

    iput v10, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    move/from16 v13, p1

    iput v13, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v14, v74

    iput v14, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    move-wide/from16 v58, v7

    const/4 v7, 0x3

    iput v7, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    invoke-virtual {v3, v0, v6}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->runStagedRfJob-gIAlu-s(Ljava/lang/String;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/io/Serializable;

    move-result-object v0
    :try_end_2b71
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2b3e .. :try_end_2b71} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2b3e .. :try_end_2b71} :catch_2ec1
    .catchall {:try_start_2b3e .. :try_end_2b71} :catchall_dfb

    move-object/from16 v8, v179

    if-ne v0, v8, :cond_2b77

    goto/16 :goto_3710

    :cond_2b77
    move-object/from16 v182, p2

    move-object/from16 v20, v2

    move-wide/from16 v187, v4

    move-object/from16 v79, v8

    move/from16 v184, v9

    move/from16 v191, v10

    move-object v7, v11

    move/from16 v192, v12

    move/from16 v190, v13

    move/from16 v189, v14

    move-object v8, v15

    move-object/from16 v13, v28

    move-object/from16 v5, v32

    move-object/from16 v9, v45

    move-object/from16 v28, v54

    move-object/from16 v181, v55

    move-wide/from16 v193, v58

    move-object/from16 v4, v63

    move-object/from16 v10, v64

    move-object/from16 v2, v65

    move-wide/from16 v185, v66

    move-object/from16 v12, v69

    move-object/from16 v11, v70

    move-object/from16 v32, v85

    move-object/from16 v183, v112

    move-object v15, v6

    move-object/from16 v6, v38

    move-object/from16 v38, v1

    move-object/from16 v1, v53

    goto/16 :goto_992

    .line 455
    :goto_2bb0
    :try_start_2bb0
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->readSessionLicenseProof(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    move-result-object v0
    :try_end_2bb4
    .catchall {:try_start_2bb0 .. :try_end_2bb4} :catchall_2bb7

    :goto_2bb4
    move-object/from16 v45, v13

    goto :goto_2bbd

    :catchall_2bb7
    move-exception v0

    :try_start_2bb8
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0
    :try_end_2bbc
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2bb8 .. :try_end_2bbc} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2bb8 .. :try_end_2bbc} :catch_2ebc
    .catchall {:try_start_2bb8 .. :try_end_2bbc} :catchall_dfb

    goto :goto_2bb4

    .line 456
    :goto_2bbd
    :try_start_2bbd
    instance-of v13, v0, Lkotlin/Result$Failure;

    if-eqz v13, :cond_2bc2

    const/4 v0, 0x0

    .line 457
    :cond_2bc2
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    if-eqz v0, :cond_2bc8

    iput-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 458
    :cond_2bc8
    instance-of v0, v14, Lkotlin/Result$Failure;

    if-eqz v0, :cond_2bce

    const/4 v0, 0x0

    goto :goto_2bcf

    :cond_2bce
    move-object v0, v14

    .line 459
    :goto_2bcf
    check-cast v0, Ljava/lang/String;
    :try_end_2bd1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2bbd .. :try_end_2bd1} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2bbd .. :try_end_2bd1} :catch_2eaa
    .catchall {:try_start_2bbd .. :try_end_2bd1} :catchall_dfb

    if-eqz v0, :cond_2be4

    .line 460
    :try_start_2bd3
    iget-object v13, v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 461
    iget-object v13, v13, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->observer:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 462
    invoke-virtual {v13, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->onLog(Ljava/lang/String;)V
    :try_end_2bda
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2bd3 .. :try_end_2bda} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2bd3 .. :try_end_2bda} :catch_2bf5
    .catchall {:try_start_2bd3 .. :try_end_2bda} :catchall_dfb

    goto :goto_2be4

    :goto_2bdb
    move-object v15, v1

    move-object v1, v5

    move-object v14, v9

    move-object v8, v10

    move-object/from16 v28, v45

    :goto_2be1
    move-object v9, v6

    goto/16 :goto_3812

    .line 463
    :cond_2be4
    :goto_2be4
    :try_start_2be4
    instance-of v0, v14, Lkotlin/Result$Failure;
    :try_end_2be6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2be4 .. :try_end_2be6} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2be4 .. :try_end_2be6} :catch_2eaa
    .catchall {:try_start_2be4 .. :try_end_2be6} :catchall_dfb

    if-eqz v0, :cond_2c22

    .line 464
    :try_start_2be8
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    invoke-static {v14}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_2bf7

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    goto :goto_2bf8

    :catch_2bf5
    move-exception v0

    goto :goto_2bdb

    :cond_2bf7
    const/4 v0, 0x0

    :goto_2bf8
    if-nez v0, :cond_2bfc

    move-object/from16 v0, v46

    :cond_2bfc
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v13, 0xa0

    invoke-static {v13, v0}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "VIVO_RF_PROBE_FALLBACK "

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 465
    iget-object v13, v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 466
    iget-object v13, v13, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->observer:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 467
    invoke-virtual {v13, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->onLog(Ljava/lang/String;)V

    .line 468
    invoke-static {v5, v6, v9, v10, v1}, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->runInlineOptimization$restoreBaselineJobMarkers(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V
    :try_end_2c21
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2be8 .. :try_end_2c21} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2be8 .. :try_end_2c21} :catch_2bf5
    .catchall {:try_start_2be8 .. :try_end_2c21} :catchall_dfb

    goto :goto_2c3c

    .line 469
    :cond_2c22
    :try_start_2c22
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->HEX64:Lkotlin/text/Regex;

    .line 470
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 471
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->parseVivoRfUpgradeOk$app(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-result-object v0
    :try_end_2c2a
    .catchall {:try_start_2c22 .. :try_end_2c2a} :catchall_2c2b

    goto :goto_2c30

    :catchall_2c2b
    move-exception v0

    :try_start_2c2c
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 472
    :goto_2c30
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v13
    :try_end_2c34
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2c2c .. :try_end_2c34} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2c2c .. :try_end_2c34} :catch_2eaa
    .catchall {:try_start_2c2c .. :try_end_2c34} :catchall_dfb

    if-eqz v13, :cond_2c39

    :try_start_2c36
    invoke-static {v5, v6, v9, v10, v1}, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->runInlineOptimization$restoreBaselineJobMarkers(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V
    :try_end_2c39
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2c36 .. :try_end_2c39} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2c36 .. :try_end_2c39} :catch_2bf5
    .catchall {:try_start_2c36 .. :try_end_2c39} :catchall_dfb

    :cond_2c39
    :try_start_2c39
    invoke-static {v0}, Lkotlin/Result;->box-impl(Ljava/lang/Object;)Lkotlin/Result;

    :goto_2c3c
    const/16 v0, 0x6000

    move-object/from16 v13, p3

    .line 473
    invoke-static {v1, v13, v0}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0
    :try_end_2c44
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2c39 .. :try_end_2c44} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2c39 .. :try_end_2c44} :catch_2eaa
    .catchall {:try_start_2c39 .. :try_end_2c44} :catchall_dfb

    if-eqz v0, :cond_2c67

    .line 474
    :try_start_2c46
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2c67

    .line 475
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v14

    move-object/from16 p3, v13

    const/4 v13, 0x2

    if-lt v14, v13, :cond_2c63

    move-object/from16 v13, v61

    invoke-static {v0, v13}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v14
    :try_end_2c5f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2c46 .. :try_end_2c5f} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2c46 .. :try_end_2c5f} :catch_2bf5
    .catchall {:try_start_2c46 .. :try_end_2c5f} :catchall_dfb

    if-eqz v14, :cond_2c65

    move-object v14, v0

    goto :goto_2c6a

    :cond_2c63
    :goto_2c63
    move-object/from16 v13, v61

    :cond_2c65
    const/4 v14, 0x0

    goto :goto_2c6a

    :cond_2c67
    move-object/from16 p3, v13

    goto :goto_2c63

    :goto_2c6a
    if-eqz v14, :cond_2c72

    .line 476
    :try_start_2c6c
    invoke-static {v14}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0
    :try_end_2c70
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2c6c .. :try_end_2c70} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2c6c .. :try_end_2c70} :catch_2eaa
    .catchall {:try_start_2c6c .. :try_end_2c70} :catchall_dfb

    if-eqz v0, :cond_2c78

    :cond_2c72
    move-object v14, v9

    move-object v4, v10

    move-object/from16 v9, v45

    goto/16 :goto_2ea7

    .line 477
    :cond_2c78
    :try_start_2c78
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, v14}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_2c7d
    .catchall {:try_start_2c78 .. :try_end_2c7d} :catchall_2cd7

    move-object/from16 v61, v13

    .line 478
    :try_start_2c7f
    const-string v13, "diag_ops"

    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_2c85
    .catchall {:try_start_2c7f .. :try_end_2c85} :catchall_2cd3

    if-eqz v0, :cond_2c9b

    move-object/from16 v13, v78

    :try_start_2c89
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_2c8d
    .catchall {:try_start_2c89 .. :try_end_2c8d} :catchall_2c8e

    goto :goto_2c9e

    :catchall_2c8e
    move-exception v0

    move-object/from16 v52, v9

    move-object/from16 v78, v13

    :goto_2c93
    move-object/from16 v13, v33

    move-object/from16 v62, v40

    move-object/from16 v40, v10

    const/4 v10, -0x1

    goto :goto_2cdd

    :cond_2c9b
    move-object/from16 v13, v78

    const/4 v0, 0x0

    :goto_2c9e
    if-eqz v0, :cond_2cc7

    move-object/from16 v52, v9

    move-object/from16 v78, v13

    move-object/from16 v13, v40

    move-object/from16 v40, v10

    const/4 v10, -0x1

    .line 479
    :try_start_2ca9
    invoke-virtual {v0, v13, v10}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v9
    :try_end_2cad
    .catchall {:try_start_2ca9 .. :try_end_2cad} :catchall_2cc1

    move-object/from16 v62, v13

    move-object/from16 v13, v33

    .line 480
    :try_start_2cb1
    invoke-virtual {v0, v13, v10}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    if-ltz v9, :cond_2cbc

    .line 481
    iput v9, v11, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    goto :goto_2cbc

    :catchall_2cba
    move-exception v0

    goto :goto_2cdd

    :cond_2cbc
    :goto_2cbc
    if-ltz v0, :cond_2ce0

    .line 482
    iput v0, v8, Lkotlin/jvm/internal/Ref$IntRef;->element:I
    :try_end_2cc0
    .catchall {:try_start_2cb1 .. :try_end_2cc0} :catchall_2cba

    goto :goto_2ce0

    :catchall_2cc1
    move-exception v0

    move-object/from16 v62, v13

    move-object/from16 v13, v33

    goto :goto_2cdd

    :cond_2cc7
    move-object/from16 v52, v9

    move-object/from16 v78, v13

    move-object/from16 v13, v33

    move-object/from16 v62, v40

    move-object/from16 v40, v10

    const/4 v10, -0x1

    goto :goto_2ce0

    :catchall_2cd3
    move-exception v0

    move-object/from16 v52, v9

    goto :goto_2c93

    :catchall_2cd7
    move-exception v0

    move-object/from16 v52, v9

    move-object/from16 v61, v13

    goto :goto_2c93

    .line 483
    :goto_2cdd
    :try_start_2cdd
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;
    :try_end_2ce0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2cdd .. :try_end_2ce0} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2cdd .. :try_end_2ce0} :catch_2e9b
    .catchall {:try_start_2cdd .. :try_end_2ce0} :catchall_dfb

    .line 484
    :cond_2ce0
    :goto_2ce0
    :try_start_2ce0
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 485
    iget-object v9, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v9, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;

    invoke-virtual {v3, v12, v0, v14, v9}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->submitProbeResult(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Z

    move-result v0

    .line 486
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_2cee
    .catchall {:try_start_2ce0 .. :try_end_2cee} :catchall_2cef

    goto :goto_2cf4

    :catchall_2cef
    move-exception v0

    .line 487
    :try_start_2cf0
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 488
    :goto_2cf4
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 489
    instance-of v14, v0, Lkotlin/Result$Failure;

    if-eqz v14, :cond_2cfb

    move-object v0, v9

    .line 490
    :cond_2cfb
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2ea1

    .line 491
    new-instance v103, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    const-string v106, "PENDING_AGY"

    const/16 v121, 0x0

    const v122, 0x3ffff7

    const/16 v104, 0x0

    const/16 v105, 0x0

    const/16 v107, 0x0

    const/16 v108, 0x0

    const/16 v109, 0x0

    const/16 v110, 0x0

    const/16 v111, 0x0

    const/16 v112, 0x0

    const/16 v113, 0x0

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v116, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v120, 0x0

    invoke-direct/range {v103 .. v122}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v103

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 492
    iget v0, v7, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;->count:I
    :try_end_2d36
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2cf0 .. :try_end_2d36} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2cf0 .. :try_end_2d36} :catch_2e9b
    .catchall {:try_start_2cf0 .. :try_end_2d36} :catchall_dfb

    .line 493
    iget v7, v7, Lcom/xuannguyen/cmtoppo/core/VivoSignedRfProbeBundle;->step:I

    if-nez v0, :cond_2d60

    .line 494
    :try_start_2d3a
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "\u2713 \u0110\u00e3 g\u1eedi k\u1ebft qu\u1ea3 \u0111o th\u1ef1c t\u1ebf (b\u01b0\u1edbc "

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, ") v\u1ec1 cho AI ph\u00e2n t\u00edch..."

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 495
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_2d53
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2d3a .. :try_end_2d53} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2d3a .. :try_end_2d53} :catch_2d54
    .catchall {:try_start_2d3a .. :try_end_2d53} :catchall_dfb

    goto :goto_2d81

    :catch_2d54
    move-exception v0

    move-object v15, v1

    move-object v1, v5

    move-object v9, v6

    move-object/from16 v8, v40

    move-object/from16 v28, v45

    move-object/from16 v14, v52

    goto/16 :goto_3812

    .line 496
    :cond_2d60
    :try_start_2d60
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "\u2713 \u0110\u00e3 g\u1eedi b\u1ea3ng \u0111o th\u1ef1c nghi\u1ec7m "

    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " k\u1ecbch b\u1ea3n (b\u01b0\u1edbc "

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") v\u1ec1 cho AI \u0111\u1ed1i chi\u1ebfu & ch\u1ed1t c\u1ea5u h\u00ecnh t\u1ed1i \u01b0u..."

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 497
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 498
    :goto_2d81
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    move-object v7, v11

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    .line 499
    invoke-static/range {v42 .. v43}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v4, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v1, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;
    :try_end_2d96
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2d60 .. :try_end_2d96} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2d60 .. :try_end_2d96} :catch_2e9b
    .catchall {:try_start_2d60 .. :try_end_2d96} :catchall_dfb

    move-object/from16 v9, v45

    :try_start_2d98
    iput-object v9, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v5, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    iput-object v6, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;
    :try_end_2d9e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2d98 .. :try_end_2d9e} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2d98 .. :try_end_2d9e} :catch_2e95
    .catchall {:try_start_2d98 .. :try_end_2d9e} :catchall_dfb

    move-object/from16 v14, v52

    :try_start_2da0
    iput-object v14, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_2da2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2da0 .. :try_end_2da2} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2da0 .. :try_end_2da2} :catch_2e91
    .catchall {:try_start_2da0 .. :try_end_2da2} :catchall_dfb

    move-object/from16 v33, v4

    move-object/from16 v4, v40

    :try_start_2da6
    iput-object v4, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    move-object/from16 p2, v7

    move-object/from16 v7, v38

    iput-object v7, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v12, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v38, v2

    move-object/from16 v2, v32

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v32, v2

    move-object/from16 v2, v28

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v28, v2

    move-object/from16 v2, v20

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v20, v2

    move-object/from16 v2, v181

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v40, v2

    move-object/from16 v2, v182

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v45, v2

    move-object/from16 v2, v183

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v52, v2

    move-object/from16 v2, p2

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    iput-object v8, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 p2, v2

    const/4 v2, 0x0

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    move/from16 v2, v184

    iput-boolean v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    move-object/from16 v54, v7

    move-object/from16 v53, v8

    move-wide/from16 v7, v185

    iput-wide v7, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v55, v7

    move-wide/from16 v7, v187

    iput-wide v7, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    iput-wide v10, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v57, v7

    move-wide/from16 v7, v193

    iput-wide v7, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move/from16 v59, v2

    move/from16 v2, v192

    iput v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v63, v2

    move/from16 v2, v191

    iput v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    move/from16 v64, v2

    move/from16 v2, v190

    iput v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v65, v2

    move/from16 v2, v189

    iput v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    const/4 v2, 0x4

    iput v2, v15, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    move-wide/from16 v66, v7

    move-object/from16 v7, v60

    invoke-interface {v7, v0, v15}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v8, v79

    if-ne v0, v8, :cond_2e2c

    goto/16 :goto_3710

    :cond_2e2c
    move/from16 v0, v65

    move-object/from16 v65, v5

    move v5, v0

    move-object/from16 v94, v4

    move-object/from16 v93, v14

    move-object/from16 v95, v38

    move-object/from16 v98, v40

    move-object/from16 v72, v45

    move-wide/from16 v96, v57

    move/from16 v0, v63

    move/from16 v101, v64

    move-wide/from16 v99, v66

    move-object v4, v1

    move-object/from16 v64, v6

    move-object/from16 v66, v9

    move-object v6, v12

    move-object/from16 v67, v15

    move-object/from16 v15, v20

    move-object/from16 v1, v53

    move-object/from16 v63, v54

    move-wide v11, v10

    move-object/from16 v53, v52

    move-object/from16 v10, p2

    goto/16 :goto_8cb

    :goto_2e58
    move-object/from16 p1, v32

    move-object/from16 v32, v7

    move-object/from16 v7, p1

    move-object/from16 v2, v33

    move-wide/from16 p1, v55

    move-object/from16 v40, v62

    move-object/from16 v38, v68

    move-object/from16 v14, v77

    move-object/from16 v9, v78

    move-object/from16 v20, v82

    move-object/from16 v45, v102

    const/16 v44, 0x6

    const/16 v49, 0x0

    const/16 v50, 0x1

    move/from16 v68, v0

    move-wide/from16 v56, v11

    move-object/from16 v33, v13

    move-object/from16 v62, v28

    move-object/from16 v13, v75

    move-object/from16 v11, v81

    move-object v12, v8

    move-object/from16 v28, v27

    move-object/from16 v27, v71

    move-object/from16 v8, v73

    goto/16 :goto_dbd

    :catch_2e89
    move-exception v0

    :goto_2e8a
    move-object v15, v1

    move-object v8, v4

    move-object v1, v5

    move-object/from16 v28, v9

    goto/16 :goto_2be1

    :catch_2e91
    move-exception v0

    move-object/from16 v4, v40

    goto :goto_2e8a

    :catch_2e95
    move-exception v0

    move-object/from16 v4, v40

    :goto_2e98
    move-object/from16 v14, v52

    goto :goto_2e8a

    :catch_2e9b
    move-exception v0

    move-object/from16 v4, v40

    move-object/from16 v9, v45

    goto :goto_2e98

    :cond_2ea1
    move-object/from16 v4, v40

    move-object/from16 v9, v45

    move-object/from16 v14, v52

    :goto_2ea7
    move-object/from16 v40, v181

    goto :goto_2eb0

    :catch_2eaa
    move-exception v0

    move-object v14, v9

    move-object v4, v10

    move-object/from16 v9, v45

    goto :goto_2e8a

    .line 500
    :goto_2eb0
    invoke-static {v5, v6, v14, v4, v1}, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->runInlineOptimization$restoreBaselineJobMarkers(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V

    .line 501
    const-string v0, "\u0110o th\u1eed nghi\u1ec7m tr\u1ef1c ti\u1ebfp g\u1eb7p gi\u1edbi h\u1ea1n t\u1ea1i v\u00f9ng s\u00f3ng n\u00e0y -> H\u1ec7 th\u1ed1ng gi\u1eef nguy\u00ean c\u1ea5u h\u00ecnh s\u00f3ng chu\u1ea9n \u1ed5n \u0111\u1ecbnh nh\u1ea5t."

    .line 502
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_2eb8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2da6 .. :try_end_2eb8} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2da6 .. :try_end_2eb8} :catch_2e89
    .catchall {:try_start_2da6 .. :try_end_2eb8} :catchall_dfb

    move-object/from16 v98, v40

    goto/16 :goto_37a9

    :catch_2ebc
    move-exception v0

    move-object v14, v9

    move-object v4, v10

    move-object v9, v13

    goto :goto_2e8a

    :catch_2ec1
    move-exception v0

    :goto_2ec2
    move-object/from16 v1, v32

    move-object/from16 v9, v38

    move-object/from16 v14, v45

    move-object/from16 v15, v53

    goto/16 :goto_2781

    :catch_2ecc
    move-exception v0

    :goto_2ecd
    move-object/from16 v53, v10

    goto :goto_2ec2

    :catch_2ed0
    move-exception v0

    move-object/from16 v64, v4

    goto :goto_2ecd

    :catch_2ed4
    move-exception v0

    move-object/from16 v45, v4

    goto :goto_2ecd

    :catch_2ed8
    move-exception v0

    move-object/from16 v38, v4

    goto :goto_2ecd

    :catch_2edc
    move-exception v0

    move-object/from16 v32, v4

    goto :goto_2ecd

    :catch_2ee0
    move-exception v0

    move-object/from16 v28, v4

    goto :goto_2ecd

    :catch_2ee4
    move-exception v0

    move-object/from16 v53, v54

    goto :goto_2ec2

    :goto_2ee8
    move-wide/from16 v79, v4

    move/from16 v60, v9

    move v9, v10

    move-object/from16 v40, v11

    move-object/from16 v52, v13

    move-object/from16 v84, v15

    move-object/from16 v14, v53

    move-wide/from16 v10, v56

    move-wide/from16 v212, v58

    move/from16 v15, v76

    move-object/from16 v20, v82

    move-object/from16 v4, v112

    move-object/from16 v5, p2

    move-object/from16 v82, v1

    move v13, v12

    move-object v12, v7

    move-object/from16 v7, v27

    goto/16 :goto_367b

    :sswitch_2f09
    move-object/from16 v39, v15

    move-object v15, v1

    move-object/from16 v1, v63

    move-object/from16 v63, v2

    move-object/from16 v2, v39

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move/from16 v74, v10

    move-object v8, v12

    move-object/from16 v75, v13

    move-object/from16 v82, v20

    move-object/from16 v7, v32

    move-object/from16 v52, v33

    move-object/from16 v102, v45

    move/from16 v9, v60

    move-object/from16 v32, v65

    move/from16 v33, v68

    move-wide/from16 v56, v71

    move-object/from16 v81, v76

    move-object/from16 v45, v93

    move-object/from16 v65, v95

    move-object/from16 v55, v98

    move-wide/from16 v58, v99

    move/from16 v76, v101

    const/16 v39, 0x4

    move v10, v4

    move-object v12, v11

    move-object/from16 v20, v14

    move-object/from16 v71, v27

    move-object/from16 v27, v28

    move-object/from16 v68, v38

    move-object/from16 v14, v54

    move-object/from16 v54, v62

    move-object/from16 v38, v64

    move-object/from16 v28, v66

    move-object/from16 v64, v94

    move-object v11, v6

    move-object/from16 v62, v40

    move-object/from16 v6, v67

    move-wide/from16 v66, p1

    move-object/from16 v40, p3

    move-object/from16 p2, v5

    move-wide/from16 v4, v96

    .line 503
    :try_start_2f5c
    const-string v13, "AWAITING_USER_INPUT"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_3091

    .line 504
    :goto_2f64
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->status:Ljava/lang/String;

    .line 505
    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rootCauseCategory:Ljava/lang/String;

    .line 506
    invoke-static {v0, v2, v1}, Lkotlin/UnsignedKt;->computeEscalationRecommended$app(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    .line 507
    iget-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    if-eqz v1, :cond_2f83

    .line 508
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2f84

    :catch_2f79
    move-exception v0

    :goto_2f7a
    move-object v15, v14

    move-object/from16 v1, v32

    :goto_2f7d
    move-object/from16 v9, v38

    move-object/from16 v14, v45

    goto/16 :goto_2781

    :cond_2f83
    const/4 v1, 0x0

    :goto_2f84
    if-nez v1, :cond_2f88

    move-object/from16 v1, v46

    .line 509
    :cond_2f88
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_2fb9

    .line 510
    invoke-interface/range {p2 .. p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2f97

    :cond_2f94
    move-object/from16 v12, v20

    goto :goto_2fbf

    .line 511
    :cond_2f97
    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2f9b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2f94

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    .line 512
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->role:Ljava/lang/String;

    move-object/from16 v12, v20

    .line 513
    invoke-static {v5, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2fbc

    .line 514
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->textVi:Ljava/lang/String;

    .line 515
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2fbc

    :cond_2fb9
    move-object/from16 v13, p2

    goto :goto_2fd1

    :cond_2fbc
    move-object/from16 v20, v12

    goto :goto_2f9b

    .line 516
    :goto_2fbf
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    invoke-direct {v2, v12, v10, v1}, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    move-object/from16 v13, p2

    invoke-static {v13, v2}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v2

    const/16 v4, 0x18

    invoke-static {v4, v2}, Lkotlin/collections/CollectionsKt;->takeLast(ILjava/util/List;)Ljava/util/List;

    move-result-object v5

    goto :goto_2fd2

    :goto_2fd1
    move-object v5, v13

    .line 517
    :goto_2fd2
    iget-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->status:Ljava/lang/String;

    .line 518
    iget-object v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rootCauseCategory:Ljava/lang/String;

    if-nez v4, :cond_2fdb

    move-object/from16 v89, v46

    goto :goto_2fdd

    :cond_2fdb
    move-object/from16 v89, v4

    .line 519
    :goto_2fdd
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_2fe6

    move-object/from16 v90, v1

    goto :goto_2fe8

    :cond_2fe6
    const/16 v90, 0x0

    .line 520
    :goto_2fe8
    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->canFollowUp:Z

    if-nez v1, :cond_3006

    .line 521
    const-string v1, "DIAGNOSED_NO_RECIPE"

    move-object/from16 v6, v22

    move-object/from16 v4, v82

    filled-new-array {v1, v6, v4}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    .line 522
    iget-object v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->status:Ljava/lang/String;

    .line 523
    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3003

    goto :goto_3006

    :cond_3003
    const/16 v50, 0x0

    goto :goto_3008

    :cond_3006
    :goto_3006
    const/16 v50, 0x1

    .line 524
    :goto_3008
    iget v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->followUpRemaining:I

    .line 525
    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v4

    if-lez v4, :cond_3015

    goto :goto_3016

    :cond_3015
    const/4 v1, 0x0

    :goto_3016
    if-eqz v1, :cond_301d

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v15

    goto :goto_301e

    :cond_301d
    const/4 v15, 0x6

    .line 526
    :goto_301e
    iget-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->rfTelemetryDegraded:Z

    .line 527
    iget-object v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->unprovisionedVolteSims:Ljava/util/List;

    .line 528
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_302b

    move-object/from16 v92, v5

    goto :goto_302d

    :cond_302b
    const/16 v92, 0x0

    .line 529
    :goto_302d
    new-instance v83, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 530
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v96

    .line 531
    invoke-static/range {v50 .. v50}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v97

    .line 532
    invoke-static {v15}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v98

    .line 533
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v99

    .line 534
    invoke-static/range {v53 .. v53}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v101

    const v102, 0xf937

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v91, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v95, 0x0

    move-object/from16 v86, v2

    move-object/from16 v100, v4

    .line 535
    invoke-direct/range {v83 .. v102}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v1, v83

    .line 536
    invoke-virtual {v3, v1}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    if-eqz v0, :cond_3067

    .line 537
    const-string v0, "\u2713 Chuy\u00ean gia AI \u0111\u00e3 ho\u00e0n t\u1ea5t ch\u1ea9n \u0111o\u00e1n v\u00e0 khuy\u1ebfn ngh\u1ecb li\u00ean h\u1ec7 h\u1ed7 tr\u1ee3 k\u1ef9 thu\u1eadt k\u00e8m m\u00e3 ch\u1ea9n \u0111o\u00e1n b\u00ean d\u01b0\u1edbi."

    goto :goto_3069

    .line 538
    :cond_3067
    const-string v0, "\u2713 Chuy\u00ean gia AI x\u00e1c nh\u1eadn c\u1ea5u h\u00ecnh s\u00f3ng tr\u00ean m\u00e1y \u0111\u00e3 \u0111\u1ea1t \u0111\u1ed9 \u1ed5n \u0111\u1ecbnh t\u1ed1i \u01b0u t\u1ea1i v\u1ecb tr\u00ed c\u1ee7a b\u1ea1n."

    .line 539
    :goto_3069
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    .line 540
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    if-eqz v0, :cond_308d

    .line 541
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3077

    goto :goto_308d

    .line 542
    :cond_3077
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->customerSummaryVi:Ljava/lang/String;

    .line 543
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v2, v68

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    :cond_308d
    :goto_308d
    move-object/from16 v33, v3

    goto/16 :goto_37a5

    :cond_3091
    move-object/from16 v13, p2

    move-object/from16 v12, v20

    move-object/from16 v20, v82

    .line 544
    iget-object v11, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;->pendingUserPrompt:Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    if-nez v11, :cond_30f0

    .line 545
    new-instance v86, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;

    .line 546
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    move-wide/from16 v79, v4

    const-string v4, "rfask_default_"

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v87

    .line 547
    const-string v88, "ASK_SYMPTOM_OR_CONSENT"

    .line 548
    const-string v89, "B\u1ea1n \u0111ang g\u1eb7p t\u00ecnh tr\u1ea1ng g\u00ec v\u1ec1 SIM s\u00f3ng \u0111\u1ec3 chuy\u00ean gia AI \u01b0u ti\u00ean \u0111o \u0111\u00fang \u0111i\u1ec3m ngh\u1ebdn?"

    .line 549
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    .line 550
    const-string v5, "voice_consent_900"

    .line 551
    const-string v11, "\ud83d\udcde L\u1ed7i nghe g\u1ecdi / thu\u00ea bao (Cho ph\u00e9p g\u1ecdi th\u1eed 900 3s)"

    move/from16 v60, v9

    const/16 v9, 0x8

    .line 552
    invoke-direct {v4, v5, v9, v11}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 553
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    const-string v11, "data_slow"

    const-string v9, "\ud83c\udf10 M\u1ea1ng 4G/5G ch\u1eadm ho\u1eb7c b\u1ecb treo"

    invoke-direct {v5, v11, v0, v9}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 554
    new-instance v9, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    const-string v11, "indoor_weak"

    move-object/from16 v84, v15

    const-string v15, "\ud83c\udfe0 S\u00f3ng y\u1ebfu khi \u1edf trong ph\u00f2ng k\u00edn"

    invoke-direct {v9, v11, v0, v15}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 555
    new-instance v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    const-string v15, "\u2728 Ki\u1ec3m tra & t\u1ed1i \u01b0u t\u1ed5ng th\u1ec3"

    move-object/from16 v82, v1

    move-object/from16 v1, p0

    invoke-direct {v11, v1, v0, v15}, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    filled-new-array {v4, v5, v9, v11}, [Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    move-result-object v0

    .line 556
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v90

    const/16 v91, 0xf0

    .line 557
    invoke-direct/range {v86 .. v91}, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V

    move-object/from16 v11, v86

    goto :goto_30fa

    :cond_30f0
    move-object/from16 v82, v1

    move-wide/from16 v79, v4

    move/from16 v60, v9

    move-object/from16 v84, v15

    move-object/from16 v1, p0

    .line 558
    :goto_30fa
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->promptId:Ljava/lang/String;

    .line 559
    invoke-virtual {v2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3108

    .line 560
    const-string v0, "\u2713 \u0110\u00e3 gi\u1eef nguy\u00ean c\u1ea5u h\u00ecnh s\u00f3ng & b\u0103ng t\u1ea7n chu\u1ea9n \u1ed5n \u0111\u1ecbnh nh\u1ea5t tr\u00ean m\u00e1y."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V

    goto :goto_308d

    .line 561
    :cond_3108
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_310f

    goto :goto_3134

    .line 562
    :cond_310f
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3113
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3134

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    .line 563
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->role:Ljava/lang/String;

    .line 564
    invoke-static {v5, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3113

    .line 565
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->textVi:Ljava/lang/String;

    .line 566
    iget-object v5, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->questionVi:Ljava/lang/String;

    .line 567
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3113

    move-object/from16 v122, v13

    goto :goto_3147

    .line 568
    :cond_3134
    :goto_3134
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    .line 569
    iget-object v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->questionVi:Ljava/lang/String;

    .line 570
    invoke-direct {v0, v12, v10, v4}, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    invoke-static {v13, v0}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    const/16 v4, 0x10

    invoke-static {v4, v0}, Lkotlin/collections/CollectionsKt;->takeLast(ILjava/util/List;)Ljava/util/List;

    move-result-object v5

    move-object/from16 v122, v5

    .line 571
    :goto_3147
    new-instance v113, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 572
    const-string v116, "AWAITING_USER_INPUT"

    const/16 v131, 0x0

    const v132, 0x3ffaf7

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v120, 0x0

    const/16 v123, 0x0

    const/16 v124, 0x0

    const/16 v125, 0x0

    const/16 v126, 0x0

    const/16 v127, 0x0

    const/16 v128, 0x0

    const/16 v129, 0x0

    const/16 v130, 0x0

    move-object/from16 v121, v11

    .line 573
    invoke-direct/range {v113 .. v132}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v113

    .line 574
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    .line 575
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v4

    .line 576
    iget v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->idleAutoCommitSec:I

    const/16 v9, 0x3c

    const/16 v12, 0x258

    .line 577
    invoke-static {v0, v9, v12}, Lkotlin/UnsignedKt;->coerceIn(III)I

    move-result v0

    int-to-long v12, v0

    mul-long v12, v12, v42

    add-long v86, v4, v12

    .line 578
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 579
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V
    :try_end_3194
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2f5c .. :try_end_3194} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_2f5c .. :try_end_3194} :catch_2f79
    .catchall {:try_start_2f5c .. :try_end_3194} :catchall_dfb

    move-object/from16 p0, v1

    move-wide/from16 v208, v4

    move-object/from16 v179, v8

    move/from16 v199, v10

    move-wide/from16 v205, v12

    move-object/from16 v13, v32

    move/from16 v202, v33

    move-object/from16 v15, v38

    move-object/from16 v1, v45

    move-object/from16 v10, v54

    move-wide/from16 v200, v56

    move-wide/from16 v210, v58

    move/from16 v198, v60

    move-object/from16 v8, v64

    move-object/from16 v4, v65

    move-wide/from16 v53, v66

    move-object/from16 v5, v69

    move-object/from16 v197, v70

    move/from16 v207, v74

    move/from16 v204, v76

    move-wide/from16 v32, v79

    move-object/from16 v203, v84

    move-object/from16 v9, v85

    move-wide/from16 p2, v86

    move-object/from16 v196, v112

    move-object/from16 v195, v122

    move-object v12, v0

    move-object/from16 v38, v2

    move-object/from16 v74, v7

    move-object v0, v11

    move-object/from16 v2, v63

    move-object/from16 v7, v82

    move-object v11, v6

    move-object/from16 v6, v28

    move-object/from16 v28, v55

    .line 580
    :goto_31d7
    :try_start_31d7
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v45

    check-cast v45, Ljava/lang/Number;

    invoke-virtual/range {v45 .. v45}, Ljava/lang/Number;->longValue()J

    move-result-wide v55
    :try_end_31e1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_31d7 .. :try_end_31e1} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_31d7 .. :try_end_31e1} :catch_3608
    .catchall {:try_start_31d7 .. :try_end_31e1} :catchall_2022

    cmp-long v45, v55, p2

    if-gez v45, :cond_3324

    move-object/from16 v45, v10

    .line 581
    :try_start_31e7
    iget-object v10, v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->$rfSpec:Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;

    .line 582
    iget-object v10, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfLaunchSpec;->pollUserReplyCommand:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 583
    invoke-virtual {v10}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;
    :try_end_31f1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_31e7 .. :try_end_31f1} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_31e7 .. :try_end_31f1} :catch_331e
    .catchall {:try_start_31e7 .. :try_end_31f1} :catchall_dfb

    if-eqz v10, :cond_322c

    move-object/from16 v55, v9

    .line 584
    :try_start_31f5
    iget-boolean v9, v10, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->quickRecheckOnly:Z

    if-nez v9, :cond_322e

    .line 585
    iput-object v10, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;
    :try_end_31fb
    .catch Ljava/util/concurrent/CancellationException; {:try_start_31f5 .. :try_end_31fb} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_31f5 .. :try_end_31fb} :catch_3223
    .catchall {:try_start_31f5 .. :try_end_31fb} :catchall_dfb

    :goto_31fb
    move-wide/from16 v84, p2

    move-object/from16 v89, v5

    move-object/from16 v70, v6

    move-object/from16 v59, v7

    move-object/from16 v60, v8

    move-object/from16 v7, v74

    move-object/from16 v9, v179

    move-object/from16 v5, v195

    move-object/from16 v56, v196

    move-object/from16 v57, v197

    move/from16 v10, v198

    move/from16 v8, v199

    move/from16 v69, v202

    move-object/from16 v58, v203

    move/from16 v67, v204

    move-wide/from16 v82, v205

    move/from16 v72, v207

    move-wide/from16 v79, v208

    move-wide/from16 v65, v210

    goto/16 :goto_332a

    :catch_3223
    move-exception v0

    move-object/from16 v28, v6

    move-object v9, v15

    :goto_3227
    move-object v15, v14

    move-object v14, v1

    move-object v1, v13

    goto/16 :goto_3812

    :cond_322c
    move-object/from16 v55, v9

    .line 586
    :cond_322e
    :try_start_322e
    invoke-static/range {v25 .. v26}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    move-result-object v9

    iput-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v14, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;

    iput-object v6, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v13, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    iput-object v15, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;

    iput-object v8, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;

    iput-object v7, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    iput-object v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v5, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v10, v55

    iput-object v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v89, v5

    move-object/from16 v5, v45

    iput-object v5, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v45, v5

    move-object/from16 v5, v38

    iput-object v5, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v38, v5

    move-object/from16 v5, v28

    iput-object v5, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    move-object/from16 v28, v5

    move-object/from16 v5, v195

    iput-object v5, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v55, v10

    move-object/from16 v10, v196

    iput-object v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v56, v10

    move-object/from16 v10, v197

    iput-object v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v57, v10

    move-object/from16 v10, v203

    iput-object v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v58, v10

    const/4 v10, 0x0

    iput-object v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v0, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v12, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    move/from16 v10, v198

    iput-boolean v10, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z
    :try_end_3285
    .catch Ljava/util/concurrent/CancellationException; {:try_start_322e .. :try_end_3285} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_322e .. :try_end_3285} :catch_3317
    .catchall {:try_start_322e .. :try_end_3285} :catchall_dfb

    move-object/from16 v59, v7

    move-object/from16 v60, v8

    move-wide/from16 v7, v53

    :try_start_328b
    iput-wide v7, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v53, v7

    move-wide/from16 v7, v32

    iput-wide v7, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    move-wide/from16 v32, v7

    move-wide/from16 v7, v200

    iput-wide v7, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v63, v7

    move-wide/from16 v7, v210

    iput-wide v7, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move-wide/from16 v65, v7

    move/from16 v7, v202

    iput v7, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v8, v204

    iput v8, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    move/from16 v67, v8

    move/from16 v8, v199

    iput v8, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v69, v7

    move/from16 v7, v207

    iput v7, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I
    :try_end_32b5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_328b .. :try_end_32b5} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_328b .. :try_end_32b5} :catch_3313
    .catchall {:try_start_328b .. :try_end_32b5} :catchall_dfb

    move-object/from16 v70, v6

    move/from16 v72, v7

    move-wide/from16 v6, v208

    :try_start_32bb
    iput-wide v6, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J

    move-wide/from16 v79, v6

    move-wide/from16 v6, v205

    iput-wide v6, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    move-wide/from16 v82, v6

    move-wide/from16 v6, p2

    iput-wide v6, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    move-wide/from16 v84, v6

    const/4 v6, 0x1

    iput v6, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    move-object/from16 v7, v74

    invoke-interface {v7, v9, v11}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6
    :try_end_32d4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_32bb .. :try_end_32d4} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_32bb .. :try_end_32d4} :catch_330b
    .catchall {:try_start_32bb .. :try_end_32d4} :catchall_dfb

    move-object/from16 v9, v179

    if-ne v6, v9, :cond_32db

    move-object v8, v9

    goto/16 :goto_3710

    :cond_32db
    move-object/from16 v195, v5

    move/from16 v199, v8

    move/from16 v198, v10

    move-object/from16 v10, v45

    move-object/from16 v74, v55

    move-object/from16 v196, v56

    move-object/from16 v197, v57

    move-object/from16 v203, v58

    move-object/from16 v8, v60

    move-wide/from16 v200, v63

    move-wide/from16 v210, v65

    move/from16 v204, v67

    move/from16 v202, v69

    move-object/from16 v6, v70

    move/from16 v207, v72

    move-wide/from16 v208, v79

    move-wide/from16 v205, v82

    move-object/from16 v5, v89

    :goto_32ff
    move-object/from16 v179, v9

    move-object/from16 v9, v74

    move-wide/from16 p2, v84

    move-object/from16 v74, v7

    move-object/from16 v7, v59

    goto/16 :goto_31d7

    :catch_330b
    move-exception v0

    :goto_330c
    move-object v9, v15

    move-object/from16 v8, v60

    :goto_330f
    move-object/from16 v28, v70

    goto/16 :goto_3227

    :catch_3313
    move-exception v0

    move-object/from16 v70, v6

    goto :goto_330c

    :catch_3317
    move-exception v0

    move-object/from16 v70, v6

    move-object/from16 v60, v8

    move-object v9, v15

    goto :goto_330f

    :catch_331e
    move-exception v0

    move-object/from16 v70, v6

    move-object/from16 v60, v8

    goto :goto_330c

    :cond_3324
    move-object/from16 v55, v9

    move-object/from16 v45, v10

    goto/16 :goto_31fb

    .line 587
    :goto_332a
    :try_start_332a
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v63

    move-object/from16 v74, v7

    sub-long v6, v63, v79

    move-object/from16 v179, v9

    move/from16 v63, v10

    const-wide/16 v9, 0x0

    invoke-static {v6, v7, v9, v10}, Lkotlin/UnsignedKt;->coerceAtLeast(JJ)J

    move-result-wide v6
    :try_end_3342
    .catch Ljava/util/concurrent/CancellationException; {:try_start_332a .. :try_end_3342} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_332a .. :try_end_3342} :catch_35ff
    .catchall {:try_start_332a .. :try_end_3342} :catchall_2022

    move-object/from16 v48, v13

    move-object/from16 v47, v14

    sub-long v13, v23, v32

    .line 588
    :try_start_3348
    invoke-static {v13, v14, v9, v10}, Lkotlin/UnsignedKt;->coerceAtLeast(JJ)J

    move-result-wide v13

    .line 589
    invoke-static {v6, v7, v13, v14}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v9

    move-wide/from16 p2, v9

    add-long v9, v32, p2

    move-wide/from16 v32, v13

    add-long v13, v53, p2

    move-wide/from16 v53, v6

    .line 590
    iget-object v6, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object v7, v6

    check-cast v7, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;
    :try_end_335f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3348 .. :try_end_335f} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_3348 .. :try_end_335f} :catch_35f8
    .catchall {:try_start_3348 .. :try_end_335f} :catchall_2022

    if-eqz v7, :cond_3373

    .line 591
    :try_start_3361
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->selectedOptionId:Ljava/lang/String;
    :try_end_3363
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3361 .. :try_end_3363} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_3361 .. :try_end_3363} :catch_3366
    .catchall {:try_start_3361 .. :try_end_3363} :catchall_dfb

    if-nez v7, :cond_3379

    goto :goto_3373

    :catch_3366
    move-exception v0

    move-object v14, v1

    move-object v9, v15

    move-object/from16 v15, v47

    move-object/from16 v1, v48

    move-object/from16 v8, v60

    :goto_336f
    move-object/from16 v28, v70

    goto/16 :goto_3812

    :cond_3373
    :goto_3373
    if-nez v6, :cond_3378

    move-object/from16 v7, p0

    goto :goto_3379

    :cond_3378
    const/4 v7, 0x0

    .line 592
    :cond_3379
    :goto_3379
    :try_start_3379
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;->options:Ljava/util/List;

    .line 593
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_337f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6
    :try_end_3383
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3379 .. :try_end_3383} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_3379 .. :try_end_3383} :catch_35f8
    .catchall {:try_start_3379 .. :try_end_3383} :catchall_2022

    if-eqz v6, :cond_3398

    :try_start_3385
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v64, v6

    move-object/from16 v6, v64

    check-cast v6, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    .line 594
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->id:Ljava/lang/String;

    .line 595
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6
    :try_end_3395
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3385 .. :try_end_3395} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_3385 .. :try_end_3395} :catch_3366
    .catchall {:try_start_3385 .. :try_end_3395} :catchall_dfb

    if-eqz v6, :cond_337f

    goto :goto_339a

    :cond_3398
    const/16 v64, 0x0

    :goto_339a
    :try_start_339a
    move-object/from16 v0, v64

    check-cast v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;

    .line 596
    iget-object v6, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object/from16 v64, v6

    move-object/from16 v6, v64

    check-cast v6, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;
    :try_end_33a6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_339a .. :try_end_33a6} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_339a .. :try_end_33a6} :catch_35f8
    .catchall {:try_start_339a .. :try_end_33a6} :catchall_2022

    if-eqz v6, :cond_33b0

    .line 597
    :try_start_33a8
    iget-boolean v6, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->grantVoiceCallConsent:Z

    move-object/from16 v91, v7

    const/4 v7, 0x1

    if-ne v6, v7, :cond_33b2

    goto :goto_33b9

    :cond_33b0
    move-object/from16 v91, v7

    :cond_33b2
    if-eqz v0, :cond_33bc

    .line 598
    iget-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->grantsVoiceCallTest:Z
    :try_end_33b6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_33a8 .. :try_end_33b6} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_33a8 .. :try_end_33b6} :catch_3366
    .catchall {:try_start_33a8 .. :try_end_33b6} :catchall_dfb

    const/4 v7, 0x1

    if-ne v6, v7, :cond_33bd

    :goto_33b9
    move/from16 v95, v7

    goto :goto_33bf

    :cond_33bc
    const/4 v7, 0x1

    :cond_33bd
    const/16 v95, 0x0

    .line 599
    :goto_33bf
    :try_start_33bf
    move-object/from16 v6, v64

    check-cast v6, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;
    :try_end_33c3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_33bf .. :try_end_33c3} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_33bf .. :try_end_33c3} :catch_35f8
    .catchall {:try_start_33bf .. :try_end_33c3} :catchall_2022

    if-eqz v6, :cond_33d0

    .line 600
    :try_start_33c5
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfUserReplyCommand;->freeTextVi:Ljava/lang/String;

    .line 601
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    goto :goto_33d1

    :cond_33d0
    const/4 v6, 0x0

    :goto_33d1
    if-nez v6, :cond_33d5

    move-object/from16 v6, v46

    :cond_33d5
    if-eqz v0, :cond_33f6

    .line 602
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v50

    if-lez v50, :cond_33f6

    .line 603
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->labelVi:Ljava/lang/String;

    .line 604
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v98, v9

    move-object/from16 v9, v30

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_3409

    :cond_33f6
    move-wide/from16 v98, v9

    move-object/from16 v9, v30

    if-eqz v0, :cond_33ff

    .line 605
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/VivoRfPromptOptionUi;->labelVi:Ljava/lang/String;
    :try_end_33fe
    .catch Ljava/util/concurrent/CancellationException; {:try_start_33c5 .. :try_end_33fe} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_33c5 .. :try_end_33fe} :catch_3366
    .catchall {:try_start_33c5 .. :try_end_33fe} :catchall_dfb

    goto :goto_3409

    .line 606
    :cond_33ff
    :try_start_33ff
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_3407

    move-object v0, v6

    goto :goto_3409

    .line 607
    :cond_3407
    const-string v0, "Ki\u1ec3m tra & t\u1ed1i \u01b0u t\u1ed5ng th\u1ec3"

    .line 608
    :goto_3409
    new-instance v7, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    move-object/from16 v10, v29

    invoke-direct {v7, v10, v8, v0}, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    invoke-static {v5, v7}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    const/16 v7, 0x10

    invoke-static {v7, v0}, Lkotlin/collections/CollectionsKt;->takeLast(ILjava/util/List;)Ljava/util/List;

    move-result-object v112

    .line 609
    new-instance v103, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 610
    const-string v106, "PENDING_AGY"
    :try_end_341e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_33ff .. :try_end_341e} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_33ff .. :try_end_341e} :catch_35f8
    .catchall {:try_start_33ff .. :try_end_341e} :catchall_2022

    if-eqz v95, :cond_3425

    .line 611
    :try_start_3420
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_3422
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3420 .. :try_end_3422} :catch_e0d
    .catch Ljava/lang/Exception; {:try_start_3420 .. :try_end_3422} :catch_3366
    .catchall {:try_start_3420 .. :try_end_3422} :catchall_dfb

    move-object/from16 v108, v0

    goto :goto_3427

    :cond_3425
    const/16 v108, 0x0

    :goto_3427
    const/16 v121, 0x0

    const v122, 0x3ff9d7

    const/16 v104, 0x0

    const/16 v105, 0x0

    const/16 v107, 0x0

    const/16 v109, 0x0

    const/16 v110, 0x0

    const/16 v111, 0x0

    const/16 v113, 0x0

    const/16 v114, 0x0

    const/16 v115, 0x0

    const/16 v116, 0x0

    const/16 v117, 0x0

    const/16 v118, 0x0

    const/16 v119, 0x0

    const/16 v120, 0x0

    .line 612
    :try_start_3448
    invoke-direct/range {v103 .. v122}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    move-object/from16 v0, v103

    move-object/from16 v5, v112

    .line 613
    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V
    :try_end_3452
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3448 .. :try_end_3452} :catch_2036
    .catch Ljava/lang/Exception; {:try_start_3448 .. :try_end_3452} :catch_35f8
    .catchall {:try_start_3448 .. :try_end_3452} :catchall_2022

    .line 614
    :try_start_3452
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 615
    iget-object v12, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    if-nez v12, :cond_345b

    const/16 v94, 0x1

    goto :goto_345d

    :cond_345b
    const/16 v94, 0x0

    .line 616
    :goto_345d
    iget-object v12, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    move-object/from16 v97, v12

    check-cast v97, Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;
    :try_end_3463
    .catchall {:try_start_3452 .. :try_end_3463} :catchall_3480

    const/16 v93, 0x0

    const/16 v96, 0x0

    move-object/from16 v90, v0

    move-object/from16 v88, v3

    move-object/from16 v92, v6

    .line 617
    :try_start_346d
    invoke-virtual/range {v88 .. v97}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->submitUserReply(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoSessionLicenseProof;)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_3471
    .catchall {:try_start_346d .. :try_end_3471} :catchall_3478

    move-object/from16 v6, v88

    move-object/from16 v3, v89

    move/from16 v12, v95

    goto :goto_3487

    :catchall_3478
    move-exception v0

    move-object/from16 v6, v88

    :goto_347b
    move-object/from16 v3, v89

    move/from16 v12, v95

    goto :goto_3483

    :catchall_3480
    move-exception v0

    move-object v6, v3

    goto :goto_347b

    .line 618
    :goto_3483
    :try_start_3483
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 619
    :goto_3487
    instance-of v7, v0, Lkotlin/Result$Failure;

    if-eqz v7, :cond_348c

    const/4 v0, 0x0

    .line 620
    :cond_348c
    check-cast v0, Lorg/json/JSONObject;

    if-eqz v0, :cond_349b

    move-object/from16 v30, v9

    move-object/from16 v7, v27

    const/4 v9, 0x0

    .line 621
    invoke-virtual {v0, v7, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_34a1

    :cond_349b
    move-object/from16 v63, v48

    move-object/from16 v48, v1

    goto/16 :goto_35ee

    .line 622
    :cond_34a1
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    move-object/from16 v29, v10

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v9

    .line 623
    invoke-static/range {v36 .. v37}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v6, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;
    :try_end_34b5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3483 .. :try_end_34b5} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_3483 .. :try_end_34b5} :catch_35ec
    .catchall {:try_start_3483 .. :try_end_34b5} :catchall_1f2a

    move-object/from16 v27, v2

    move-object/from16 v2, v47

    :try_start_34b9
    iput-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;
    :try_end_34bb
    .catch Ljava/util/concurrent/CancellationException; {:try_start_34b9 .. :try_end_34bb} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_34b9 .. :try_end_34bb} :catch_35e8
    .catchall {:try_start_34b9 .. :try_end_34bb} :catchall_1f2a

    move-object/from16 v47, v2

    move-object/from16 v2, v70

    :try_start_34bf
    iput-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
    :try_end_34c1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_34bf .. :try_end_34c1} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_34bf .. :try_end_34c1} :catch_35e0
    .catchall {:try_start_34bf .. :try_end_34c1} :catchall_1f2a

    move-object/from16 v70, v2

    move-object/from16 v2, v48

    :try_start_34c5
    iput-object v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;

    iput-object v15, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_34cb
    .catch Ljava/util/concurrent/CancellationException; {:try_start_34c5 .. :try_end_34cb} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_34c5 .. :try_end_34cb} :catch_35dc
    .catchall {:try_start_34c5 .. :try_end_34cb} :catchall_1f2a

    move-object/from16 v48, v1

    move-object/from16 v1, v60

    :try_start_34cf
    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;
    :try_end_34d1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_34cf .. :try_end_34d1} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_34cf .. :try_end_34d1} :catch_35d8
    .catchall {:try_start_34cf .. :try_end_34d1} :catchall_1f2a

    move-object/from16 v60, v1

    move-object/from16 v1, v59

    :try_start_34d5
    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    iput-object v4, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v3, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v59, v1

    move-object/from16 v1, v55

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v55, v1

    move-object/from16 v1, v45

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    move-object/from16 v45, v1

    move-object/from16 v1, v38

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v38, v1

    move-object/from16 v1, v28

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v5, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    move-object/from16 v28, v1

    move-object/from16 v1, v56

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v56, v1

    move-object/from16 v1, v57

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v57, v1

    move-object/from16 v1, v58

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v58, v1

    const/4 v1, 0x0

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    move/from16 v1, v63

    iput-boolean v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    iput-wide v13, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J
    :try_end_3518
    .catch Ljava/util/concurrent/CancellationException; {:try_start_34d5 .. :try_end_3518} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_34d5 .. :try_end_3518} :catch_35d4
    .catchall {:try_start_34d5 .. :try_end_3518} :catchall_1f2a

    move/from16 v64, v1

    move-object/from16 v63, v2

    move-wide/from16 v1, v98

    :try_start_351e
    iput-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    iput-wide v9, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v98, v1

    move-wide/from16 v1, v65

    iput-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    move-wide/from16 v65, v1

    move/from16 v1, v69

    iput v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    move/from16 v2, v67

    iput v2, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iput v8, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    move/from16 v69, v1

    move/from16 v1, v72

    iput v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$3:I

    move/from16 v67, v2

    move-wide/from16 v1, v79

    iput-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$4:J

    move-wide/from16 v1, v82

    iput-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$5:J

    move-wide/from16 v1, v84

    iput-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$6:J

    move-wide/from16 v1, v53

    iput-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$7:J

    move-wide/from16 v1, v32

    iput-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$8:J

    move-wide/from16 v1, p2

    iput-wide v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$9:J

    iput v12, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$4:I

    const/4 v1, 0x2

    iput v1, v11, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    move-object/from16 v12, v74

    invoke-interface {v12, v0, v11}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v2, v179

    if-ne v0, v2, :cond_3566

    move-object v8, v2

    goto/16 :goto_3710

    :cond_3566
    move-object/from16 v53, v6

    move-object v6, v3

    move-object/from16 v3, v53

    move-object/from16 v95, v4

    move-object/from16 v72, v5

    move v5, v8

    move-object/from16 v4, v47

    move-object/from16 v93, v48

    move-object/from16 v53, v56

    move-object/from16 v94, v60

    move/from16 v60, v64

    move/from16 v101, v67

    move-object/from16 v74, v70

    move-wide/from16 v96, v98

    move-object/from16 v64, v15

    move-object/from16 v98, v28

    move-object/from16 v15, v38

    move-wide/from16 v99, v65

    move-object/from16 v66, v55

    move-object/from16 v65, v63

    move-object/from16 v63, v59

    move-wide/from16 v214, v9

    move-object/from16 v10, v57

    move-wide/from16 v56, v214

    goto/16 :goto_a55

    :goto_3596
    move-object/from16 v28, v7

    move-object/from16 v32, v12

    move-wide/from16 p1, v13

    move-object/from16 p3, v40

    move-object/from16 v33, v52

    move-object/from16 v1, v58

    move-object/from16 v40, v62

    move-object/from16 v7, v66

    move-object/from16 v38, v68

    move/from16 v68, v69

    move-object/from16 v8, v73

    move-object/from16 v66, v74

    move-object/from16 v13, v75

    move-object/from16 v14, v77

    move-object/from16 v9, v78

    move-object/from16 v11, v81

    const/16 v44, 0x6

    const/16 v49, 0x0

    const/16 v50, 0x1

    move-object v12, v2

    move-object/from16 v2, v27

    move-object/from16 v62, v45

    move-object/from16 v27, v71

    move-object/from16 v45, v102

    goto/16 :goto_dbd

    :catch_35c7
    move-exception v0

    :goto_35c8
    move-object v3, v6

    :goto_35c9
    move-object v9, v15

    move-object/from16 v15, v47

    move-object/from16 v14, v48

    move-object/from16 v8, v60

    :goto_35d0
    move-object/from16 v1, v63

    goto/16 :goto_336f

    :catch_35d4
    move-exception v0

    :goto_35d5
    move-object/from16 v63, v2

    goto :goto_35c8

    :catch_35d8
    move-exception v0

    move-object/from16 v60, v1

    goto :goto_35d5

    :catch_35dc
    move-exception v0

    move-object/from16 v48, v1

    goto :goto_35d5

    :catch_35e0
    move-exception v0

    move-object/from16 v70, v2

    :goto_35e3
    move-object/from16 v63, v48

    move-object/from16 v48, v1

    goto :goto_35c8

    :catch_35e8
    move-exception v0

    move-object/from16 v47, v2

    goto :goto_35e3

    :catch_35ec
    move-exception v0

    goto :goto_35e3

    .line 624
    :goto_35ee
    const-string v0, "K\u1ebft n\u1ed1i ph\u1ea3n h\u1ed3i m\u00e1y ch\u1ee7 AI t\u1ea1m gi\u00e1n \u0111o\u1ea1n \u2014 h\u1ec7 th\u1ed1ng gi\u1eef nguy\u00ean c\u1ea5u h\u00ecnh s\u00f3ng & tho\u1ea1i chu\u1ea9n an to\u00e0n."

    invoke-virtual {v6, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_35f3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_351e .. :try_end_35f3} :catch_1f3c
    .catch Ljava/lang/Exception; {:try_start_351e .. :try_end_35f3} :catch_35c7
    .catchall {:try_start_351e .. :try_end_35f3} :catchall_1f2a

    move-object v3, v6

    move-object/from16 v98, v28

    goto/16 :goto_37a9

    :catch_35f8
    move-exception v0

    move-object v6, v3

    move-object/from16 v63, v48

    move-object/from16 v48, v1

    goto :goto_35c9

    :catch_35ff
    move-exception v0

    move-object/from16 v48, v1

    move-object v6, v3

    move-object/from16 v63, v13

    move-object/from16 v47, v14

    goto :goto_35c9

    :catch_3608
    move-exception v0

    move-object/from16 v48, v1

    move-object/from16 v70, v6

    move-object/from16 v60, v8

    move-object/from16 v63, v13

    move-object/from16 v47, v14

    move-object v6, v3

    move-object v9, v15

    move-object/from16 v15, v47

    move-object/from16 v14, v48

    goto :goto_35d0

    :catch_361a
    move-exception v0

    move-object/from16 v14, v54

    :goto_361d
    move-object/from16 v38, v64

    move-object/from16 v32, v65

    move-object/from16 v28, v66

    move-object/from16 v45, v93

    move-object/from16 v64, v94

    goto/16 :goto_2f7a

    :cond_3629
    move-object/from16 v84, v1

    move-object/from16 v85, v7

    move-object/from16 v73, v8

    move-object/from16 v78, v9

    move-object/from16 v70, v10

    move-object/from16 v81, v11

    move-object v8, v12

    move-object/from16 v75, v13

    move-object/from16 v77, v14

    move-object/from16 v71, v27

    move-object/from16 v7, v28

    move-object/from16 v12, v32

    move-object/from16 v52, v33

    move-object/from16 v102, v45

    move-object/from16 v54, v62

    move-object/from16 v82, v63

    move-object/from16 v32, v65

    move-object/from16 v28, v66

    move-object/from16 v6, v67

    move/from16 v33, v68

    move-object/from16 v45, v93

    move-object/from16 v65, v95

    move-wide/from16 v79, v96

    move-object/from16 v55, v98

    move-wide/from16 v58, v99

    move/from16 v76, v101

    const/16 v39, 0x4

    move-wide/from16 v66, p1

    move-object/from16 v63, v2

    move-object v14, v4

    move-object v2, v15

    move-object/from16 v68, v38

    move-object/from16 v62, v40

    move-object/from16 v38, v64

    move-object/from16 v64, v94

    move-object/from16 v40, p3

    move v9, v5

    move/from16 v13, v33

    move-object/from16 v4, v53

    move-wide/from16 v10, v56

    move-wide/from16 v212, v58

    move-object/from16 v5, v72

    move/from16 v15, v76

    .line 625
    :goto_367b
    :try_start_367b
    invoke-static/range {v16 .. v17}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    move-result-object v1

    move-object/from16 v27, v7

    move-object/from16 v7, v63

    iput-object v7, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$2:Ljava/io/File;
    :try_end_3689
    .catch Ljava/util/concurrent/CancellationException; {:try_start_367b .. :try_end_3689} :catch_379a
    .catch Ljava/lang/Exception; {:try_start_367b .. :try_end_3689} :catch_3795
    .catchall {:try_start_367b .. :try_end_3689} :catchall_3790

    move-object/from16 v33, v3

    move-object/from16 v3, v28

    :try_start_368d
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;
    :try_end_368f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_368d .. :try_end_368f} :catch_3777
    .catch Ljava/lang/Exception; {:try_start_368d .. :try_end_368f} :catch_378c
    .catchall {:try_start_368d .. :try_end_368f} :catchall_376a

    move-object/from16 v28, v3

    move-object/from16 v3, v32

    :try_start_3693
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$4:Ljava/lang/String;
    :try_end_3695
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3693 .. :try_end_3695} :catch_3777
    .catch Ljava/lang/Exception; {:try_start_3693 .. :try_end_3695} :catch_3788
    .catchall {:try_start_3693 .. :try_end_3695} :catchall_376a

    move-object/from16 v32, v3

    move-object/from16 v3, v38

    :try_start_3699
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$5:Ljava/lang/String;
    :try_end_369b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3699 .. :try_end_369b} :catch_3777
    .catch Ljava/lang/Exception; {:try_start_3699 .. :try_end_369b} :catch_3784
    .catchall {:try_start_3699 .. :try_end_369b} :catchall_376a

    move-object/from16 v38, v3

    move-object/from16 v3, v45

    :try_start_369f
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$6:Ljava/lang/String;
    :try_end_36a1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_369f .. :try_end_36a1} :catch_3777
    .catch Ljava/lang/Exception; {:try_start_369f .. :try_end_36a1} :catch_3780
    .catchall {:try_start_369f .. :try_end_36a1} :catchall_376a

    move-object/from16 v45, v3

    move-object/from16 v3, v64

    :try_start_36a5
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$7:Ljava/lang/String;
    :try_end_36a7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_36a5 .. :try_end_36a7} :catch_3777
    .catch Ljava/lang/Exception; {:try_start_36a5 .. :try_end_36a7} :catch_377c
    .catchall {:try_start_36a5 .. :try_end_36a7} :catchall_376a

    move-object/from16 v64, v3

    move-object/from16 v3, v82

    :try_start_36ab
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$11:Ljava/lang/String;

    move-object/from16 v82, v3

    move-object/from16 v3, v65

    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

    move-object/from16 v65, v3

    move-object/from16 v3, v69

    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$15:Ljava/lang/String;

    move-object/from16 v69, v3

    move-object/from16 v3, v85

    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$16:Ljava/util/HashSet;

    move-object/from16 v85, v3

    move-object/from16 v3, v54

    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$17:Ljava/util/HashSet;

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$18:Ljava/util/HashSet;

    move-object/from16 v47, v2

    move-object/from16 v2, v55

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$20:Ljava/util/List;

    iput-object v4, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

    move-object/from16 v55, v2

    move-object/from16 v2, v70

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$22:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v70, v2

    move-object/from16 v2, v84

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$23:Lkotlin/jvm/internal/Ref$IntRef;

    move-object/from16 v84, v2

    const/4 v2, 0x0

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$25:Ljava/lang/Object;

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->L$28:Ljava/lang/String;

    move/from16 v2, v60

    iput-boolean v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->Z$0:Z

    move/from16 v60, v2

    move-object/from16 v54, v3

    move-wide/from16 v2, v66

    iput-wide v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$0:J

    move-wide/from16 v66, v2

    move-wide/from16 v2, v79

    iput-wide v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$1:J

    iput-wide v10, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$2:J

    move-wide/from16 v79, v2

    move-wide/from16 v2, v212

    iput-wide v2, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->J$3:J

    iput v13, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$0:I

    iput v15, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$1:I

    iput v9, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->I$2:I

    iput v0, v6, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    invoke-interface {v12, v1, v6}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_370e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_36ab .. :try_end_370e} :catch_3777
    .catch Ljava/lang/Exception; {:try_start_36ab .. :try_end_370e} :catch_376f
    .catchall {:try_start_36ab .. :try_end_370e} :catchall_376a

    if-ne v0, v8, :cond_3711

    :goto_3710
    return-object v8

    :cond_3711
    move-wide/from16 v99, v2

    move-object/from16 v53, v4

    move-object/from16 v72, v5

    move-object v2, v7

    move v5, v9

    move-wide/from16 v56, v10

    move-object v4, v14

    move/from16 v101, v15

    move-object/from16 v3, v33

    move-object/from16 v93, v45

    move-object/from16 v15, v47

    move-object/from16 v63, v54

    move-object/from16 v98, v55

    move-object/from16 v94, v64

    move-object/from16 v95, v65

    move-object/from16 v10, v70

    move-wide/from16 v96, v79

    move-object/from16 v1, v84

    move-object/from16 v7, v85

    move-object v11, v6

    move-object/from16 v65, v32

    move-object/from16 v64, v38

    move-object/from16 v6, v69

    :goto_373b
    move-object/from16 v32, v12

    move-object/from16 p3, v40

    move-object/from16 v33, v52

    move-object/from16 v40, v62

    move-object/from16 v62, v63

    move-wide/from16 p1, v66

    move-object/from16 v38, v68

    move-object/from16 v14, v77

    move-object/from16 v9, v78

    move-object/from16 v63, v82

    move-object/from16 v45, v102

    const/16 v44, 0x6

    const/16 v49, 0x0

    const/16 v50, 0x1

    move-object v12, v8

    move-object/from16 v67, v11

    move/from16 v68, v13

    move-object/from16 v66, v28

    move-object/from16 v8, v73

    move-object/from16 v13, v75

    move-object/from16 v11, v81

    move-object/from16 v28, v27

    move-object/from16 v27, v71

    goto/16 :goto_dbd

    :catchall_376a
    move-exception v0

    move-object/from16 v3, v33

    goto/16 :goto_3875

    :catch_376f
    move-exception v0

    :goto_3770
    move-object v15, v14

    move-object/from16 v1, v32

    move-object/from16 v3, v33

    goto/16 :goto_2f7d

    :catch_3777
    move-exception v0

    move-object/from16 v3, v33

    goto/16 :goto_3874

    :catch_377c
    move-exception v0

    move-object/from16 v64, v3

    goto :goto_3770

    :catch_3780
    move-exception v0

    move-object/from16 v45, v3

    goto :goto_3770

    :catch_3784
    move-exception v0

    move-object/from16 v38, v3

    goto :goto_3770

    :catch_3788
    move-exception v0

    move-object/from16 v32, v3

    goto :goto_3770

    :catch_378c
    move-exception v0

    move-object/from16 v28, v3

    goto :goto_3770

    :catchall_3790
    move-exception v0

    move-object/from16 v33, v3

    goto/16 :goto_3875

    :catch_3795
    move-exception v0

    move-object/from16 v33, v3

    goto/16 :goto_2f7a

    :catch_379a
    move-exception v0

    move-object/from16 v33, v3

    goto/16 :goto_3874

    :catch_379f
    move-exception v0

    move-object/from16 v33, v3

    move-object v14, v4

    goto/16 :goto_361d

    :goto_37a5
    move-object/from16 v3, v33

    move-object/from16 v98, v55

    .line 626
    :goto_37a9
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 627
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v49, 0x0

    .line 628
    invoke-static/range {v49 .. v49}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v22, 0x0

    const v23, 0x3fcdfe

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v16, v5

    .line 629
    invoke-direct/range {v4 .. v23}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    .line 630
    invoke-virtual {v3, v4}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    goto/16 :goto_3873

    :catch_37d5
    move-exception v0

    :goto_37d6
    move-object v3, v2

    move-object/from16 v28, v54

    goto/16 :goto_c7b

    :catch_37db
    move-exception v0

    :goto_37dc
    move-object/from16 v54, v11

    goto :goto_37d6

    .line 631
    :goto_37df
    :try_start_37df
    const-string v0, "\u2713 \u0110\u00e3 ho\u00e0n t\u1ea5t k\u00edch ho\u1ea1t c\u1ea5u h\u00ecnh s\u00f3ng & b\u0103ng t\u1ea7n chu\u1ea9n tr\u00ean m\u00e1y."

    invoke-virtual {v2, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_37e4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_37df .. :try_end_37e4} :catch_c17
    .catch Ljava/lang/Exception; {:try_start_37df .. :try_end_37e4} :catch_37d5
    .catchall {:try_start_37df .. :try_end_37e4} :catchall_c04

    .line 632
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 633
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v49, 0x0

    .line 634
    invoke-static/range {v49 .. v49}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v14

    const/16 v21, 0x0

    const v22, 0x3fcdfe

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object v15, v4

    .line 635
    invoke-direct/range {v3 .. v22}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    .line 636
    invoke-virtual {v2, v3}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    return-object v54

    :catch_380e
    move-exception v0

    move-object/from16 v68, v5

    goto :goto_37dc

    .line 637
    :goto_3812
    :try_start_3812
    invoke-static {v1, v9, v14, v8, v15}, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->runInlineOptimization$restoreBaselineJobMarkers(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V

    .line 638
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_381e

    goto :goto_3820

    :cond_381e
    move-object/from16 v46, v0

    :goto_3820
    invoke-static/range {v46 .. v46}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0xc8

    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "VIVO_RF_INLINE_AI_FALLBACK "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 639
    iget-object v1, v3, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->this$0:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;

    .line 640
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator;->observer:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 641
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->onLog(Ljava/lang/String;)V

    .line 642
    const-string v0, "K\u1ebft n\u1ed1i m\u00e1y ch\u1ee7 AI t\u1ea1m th\u1eddi gi\u00e1n \u0111o\u1ea1n \u2014 h\u1ec7 th\u1ed1ng gi\u1eef nguy\u00ean c\u1ea5u h\u00ecnh s\u00f3ng & tho\u1ea1i chu\u1ea9n an to\u00e0n."

    invoke-virtual {v3, v0}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onLiveLog(Ljava/lang/String;)V
    :try_end_3847
    .catchall {:try_start_3812 .. :try_end_3847} :catchall_dfb

    .line 643
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 644
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v49, 0x0

    .line 645
    invoke-static/range {v49 .. v49}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v22, 0x0

    const v23, 0x3fcdfe

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v16, v5

    .line 646
    invoke-direct/range {v4 .. v23}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    .line 647
    invoke-virtual {v3, v4}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    move-object/from16 v98, v28

    :goto_3873
    return-object v98

    .line 648
    :goto_3874
    :try_start_3874
    throw v0
    :try_end_3875
    .catchall {:try_start_3874 .. :try_end_3875} :catchall_dfb

    .line 649
    :goto_3875
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;

    .line 650
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v49, 0x0

    .line 651
    invoke-static/range {v49 .. v49}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v22, 0x0

    const v23, 0x3fcdfe

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v16, v5

    .line 652
    invoke-direct/range {v4 .. v23}, Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/VivoRfPendingUserPrompt;Ljava/util/List;Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;I)V

    .line 653
    invoke-virtual {v3, v4}, Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;->onAiUiUpdate(Lcom/xuannguyen/cmtoppo/core/VivoRfAiUiUpdate;)V

    throw v0

    :goto_38a0
    return-object v51

    nop

    :pswitch_data_38a2
    .packed-switch 0x0
        :pswitch_b54
        :pswitch_a59
        :pswitch_995
        :pswitch_8cf
        :pswitch_80d
        :pswitch_745
        :pswitch_692
        :pswitch_5bc
        :pswitch_483
        :pswitch_387
        :pswitch_234
        :pswitch_167
        :pswitch_93
    .end packed-switch

    :sswitch_data_38c0
    .sparse-switch
        -0x72dac677 -> :sswitch_2f09
        -0x63cec2a1 -> :sswitch_29f4
        -0x3d3d51d5 -> :sswitch_292b
        -0x36e147be -> :sswitch_27bf
        0x24e843c6 -> :sswitch_203a
        0x2d32de7a -> :sswitch_104c
        0x3e7ce003 -> :sswitch_f0c
    .end sparse-switch
.end method

###### Class com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner.SessionInput (com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner$SessionInput)
.class public final Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final activeRfMode:Ljava/lang/String;

.field public final baselineEvidence:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

.field public final capturedDiagJson:Ljava/lang/String;

.field public final currentAppliedRev:I

.field public final currentInstallPercent:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

.field public final deviceHash:Ljava/lang/String;

.field public final deviceInfo:Lcom/xuannguyen/cmtoppo/DeviceInfo;

.field public final isDeepReoptimizeRun:Z

.field public final job:Ljava/io/File;

.field public final localDiagFile:Ljava/io/File;

.field public final profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public final rfVerifiedProfiles:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

.field public final stockOrigin:Ljava/lang/String;

.field public final userSymptom:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;Ljava/lang/String;Ljava/lang/String;ILcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;)V
    .registers 15

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->job:Ljava/io/File;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceInfo:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 24
    .line 25
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 26
    .line 27
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->activeRfMode:Ljava/lang/String;

    .line 28
    .line 29
    iput-boolean p6, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->isDeepReoptimizeRun:Z

    .line 30
    .line 31
    iput-object p7, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->userSymptom:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p8, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->localDiagFile:Ljava/io/File;

    .line 34
    .line 35
    iput-object p9, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->rfVerifiedProfiles:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    .line 36
    .line 37
    iput-object p10, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->baselineEvidence:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 38
    .line 39
    iput-object p11, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->capturedDiagJson:Ljava/lang/String;

    .line 40
    .line 41
    iput-object p12, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->stockOrigin:Ljava/lang/String;

    .line 42
    .line 43
    iput p13, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentAppliedRev:I

    .line 44
    .line 45
    iput-object p14, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentInstallPercent:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_4

    .line 3
    .line 4
    return v0

    .line 5
    :cond_4
    instance-of v1, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_b

    .line 9
    .line 10
    goto/16 :goto_96

    .line 11
    .line 12
    :cond_b
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->job:Ljava/io/File;

    .line 15
    .line 16
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->job:Ljava/io/File;

    .line 17
    .line 18
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_19

    .line 23
    .line 24
    goto/16 :goto_96

    .line 25
    .line 26
    :cond_19
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 27
    .line 28
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 29
    .line 30
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_25

    .line 35
    .line 36
    goto/16 :goto_96

    .line 37
    .line 38
    :cond_25
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceInfo:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 39
    .line 40
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceInfo:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 41
    .line 42
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_31

    .line 47
    .line 48
    goto/16 :goto_96

    .line 49
    .line 50
    :cond_31
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_3c

    .line 59
    .line 60
    goto :goto_96

    .line 61
    :cond_3c
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->activeRfMode:Ljava/lang/String;

    .line 62
    .line 63
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->activeRfMode:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_47

    .line 70
    .line 71
    goto :goto_96

    .line 72
    :cond_47
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->isDeepReoptimizeRun:Z

    .line 73
    .line 74
    iget-boolean v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->isDeepReoptimizeRun:Z

    .line 75
    .line 76
    if-eq v1, v3, :cond_4e

    .line 77
    .line 78
    goto :goto_96

    .line 79
    :cond_4e
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->userSymptom:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->userSymptom:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_59

    .line 88
    .line 89
    goto :goto_96

    .line 90
    :cond_59
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->localDiagFile:Ljava/io/File;

    .line 91
    .line 92
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->localDiagFile:Ljava/io/File;

    .line 93
    .line 94
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_64

    .line 99
    .line 100
    goto :goto_96

    .line 101
    :cond_64
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->rfVerifiedProfiles:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    .line 102
    .line 103
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->rfVerifiedProfiles:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    .line 104
    .line 105
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_6f

    .line 110
    .line 111
    goto :goto_96

    .line 112
    :cond_6f
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->baselineEvidence:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 113
    .line 114
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->baselineEvidence:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 115
    .line 116
    invoke-virtual {v1, v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_7a

    .line 121
    .line 122
    goto :goto_96

    .line 123
    :cond_7a
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->capturedDiagJson:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->capturedDiagJson:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_85

    .line 132
    .line 133
    goto :goto_96

    .line 134
    :cond_85
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->stockOrigin:Ljava/lang/String;

    .line 135
    .line 136
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->stockOrigin:Ljava/lang/String;

    .line 137
    .line 138
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_90

    .line 143
    .line 144
    goto :goto_96

    .line 145
    :cond_90
    iget v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentAppliedRev:I

    .line 146
    .line 147
    iget v3, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentAppliedRev:I

    .line 148
    .line 149
    if-eq v1, v3, :cond_97

    .line 150
    .line 151
    :goto_96
    return v2

    .line 152
    :cond_97
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentInstallPercent:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 153
    .line 154
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentInstallPercent:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 155
    .line 156
    if-eq p0, p1, :cond_9e

    .line 157
    .line 158
    return v2

    .line 159
    :cond_9e
    return v0
.end method

.method public final hashCode()I
    .registers 5

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->job:Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/File;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceInfo:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/DeviceInfo;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->activeRfMode:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->isDeepReoptimizeRun:Z

    .line 39
    .line 40
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->userSymptom:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->localDiagFile:Ljava/io/File;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/io/File;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    add-int/2addr v2, v0

    .line 57
    mul-int/2addr v2, v1

    .line 58
    const/4 v0, 0x0

    .line 59
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->rfVerifiedProfiles:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    .line 60
    .line 61
    if-nez v3, :cond_40

    .line 62
    .line 63
    move v3, v0

    .line 64
    goto :goto_44

    .line 65
    :cond_40
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;->hashCode()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    :goto_44
    add-int/2addr v2, v3

    .line 70
    mul-int/2addr v2, v1

    .line 71
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->baselineEvidence:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 72
    .line 73
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    add-int/2addr v3, v2

    .line 78
    mul-int/2addr v3, v1

    .line 79
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->capturedDiagJson:Ljava/lang/String;

    .line 80
    .line 81
    if-nez v2, :cond_54

    .line 82
    .line 83
    move v2, v0

    .line 84
    goto :goto_58

    .line 85
    :cond_54
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    :goto_58
    add-int/2addr v3, v2

    .line 90
    mul-int/2addr v3, v1

    .line 91
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->stockOrigin:Ljava/lang/String;

    .line 92
    .line 93
    if-nez v2, :cond_5f

    .line 94
    .line 95
    goto :goto_63

    .line 96
    :cond_5f
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    :goto_63
    add-int/2addr v3, v0

    .line 101
    mul-int/2addr v3, v1

    .line 102
    iget v0, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentAppliedRev:I

    .line 103
    .line 104
    invoke-static {v0, v3, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(III)I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentInstallPercent:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 109
    .line 110
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    add-int/2addr p0, v0

    .line 115
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "SessionInput(job="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->job:Ljava/io/File;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", profile="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", deviceInfo="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceInfo:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", deviceHash="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->deviceHash:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", activeRfMode="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v1, ", isDeepReoptimizeRun="

    .line 49
    .line 50
    const-string v2, ", userSymptom="

    .line 51
    .line 52
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->activeRfMode:Ljava/lang/String;

    .line 53
    .line 54
    iget-boolean v4, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->isDeepReoptimizeRun:Z

    .line 55
    .line 56
    invoke-static {v0, v3, v1, v4, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->userSymptom:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v1, ", localDiagFile="

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->localDiagFile:Ljava/io/File;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, ", rfVerifiedProfiles="

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->rfVerifiedProfiles:Lcom/xuannguyen/cmtoppo/core/VivoVerifiedBomsBundle;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v1, ", baselineEvidence="

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->baselineEvidence:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v1, ", capturedDiagJson="

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v1, ", stockOrigin="

    .line 100
    .line 101
    const-string v2, ", currentAppliedRev="

    .line 102
    .line 103
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->capturedDiagJson:Ljava/lang/String;

    .line 104
    .line 105
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->stockOrigin:Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {v0, v3, v1, v4, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget v1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentAppliedRev:I

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v1, ", currentInstallPercent="

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;->currentInstallPercent:Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;

    .line 121
    .line 122
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string p0, ")"

    .line 126
    .line 127
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner.AnonymousClass1 (com.xuannguyen.cmtoppo.core.VivoRfDoctorSessionRunner$runInlineOptimization$1)
.class public final Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public I$1:I

.field public I$2:I

.field public I$3:I

.field public I$4:I

.field public I$5:I

.field public I$6:I

.field public I$7:I

.field public I$8:I

.field public J$0:J

.field public J$1:J

.field public J$2:J

.field public J$3:J

.field public J$4:J

.field public J$5:J

.field public J$6:J

.field public J$7:J

.field public J$8:J

.field public J$9:J

.field public L$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;

.field public L$1:Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;

.field public L$11:Ljava/lang/String;

.field public L$14:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$15:Ljava/lang/String;

.field public L$16:Ljava/util/HashSet;

.field public L$17:Ljava/util/HashSet;

.field public L$18:Ljava/util/HashSet;

.field public L$19:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

.field public L$2:Ljava/io/File;

.field public L$20:Ljava/util/List;

.field public L$21:Lcom/xuannguyen/cmtoppo/core/VivoRfVerifySummary;

.field public L$22:Lkotlin/jvm/internal/Ref$IntRef;

.field public L$23:Lkotlin/jvm/internal/Ref$IntRef;

.field public L$24:Lcom/xuannguyen/cmtoppo/core/VivoRfDiagnosisPollResult;

.field public L$25:Ljava/lang/Object;

.field public L$26:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$28:Ljava/lang/String;

.field public L$3:Lcom/xuannguyen/cmtoppo/core/InstallCompletion$VivoRfUpgradeEvidence;

.field public L$4:Ljava/lang/String;

.field public L$5:Ljava/lang/String;

.field public L$6:Ljava/lang/String;

.field public L$7:Ljava/lang/String;

.field public Z$0:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->this$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$runInlineOptimization$1;->this$0:Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner;->runInlineOptimization(Lcom/xuannguyen/cmtoppo/core/VivoRfDoctorSessionRunner$SessionInput;Lcom/xuannguyen/cmtoppo/core/FlashLaunchCoordinator$launchVivoRfUpgrade$outcome$13$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
