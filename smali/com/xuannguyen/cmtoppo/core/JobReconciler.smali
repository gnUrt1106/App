###### Class com.xuannguyen.cmtoppo.core.JobReconciler (com.xuannguyen.cmtoppo.core.JobReconciler)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final TERMINAL_PRE_ADMISSION_OBSERVER_CAUSES:Ljava/util/Set;


# instance fields
.field public armedPostbootWatchJobId:Ljava/lang/String;

.field public diskSnapshot$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

.field public engineBootStamp$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

.field public flashTiming:Lcom/xuannguyen/cmtoppo/core/FlashTiming;

.field public lastTerminalProbeAtMs:J

.field public lastTerminalProbeCause:Ljava/lang/String;

.field public lastTerminalProbeKey:Ljava/lang/String;

.field public logs$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

.field public mappedImages$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

.field public mappedWorker$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

.field public nowMillis:Lkotlin/jvm/functions/Function0;

.field public volatile pinnedProfileHash:Ljava/lang/String;

.field public profileEpoch:Ljava/util/concurrent/atomic/AtomicLong;

.field public sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

.field public timelineGateway:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

.field public timingWorker:Ljava/lang/String;

.field public workerObservation$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

.field public workerRuntime:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;


# direct methods
.method static constructor <clinit>()V
    .registers 3

    .line 1
    const-string v0, "CMT_ROOT_RESTART_REQUIRED"

    .line 2
    .line 3
    const-string v1, "CMT_WORKER_EXISTING_ACCESS_UNAVAILABLE"

    .line 4
    .line 5
    const-string v2, "RETAINED_OBSERVER_UNAVAILABLE"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->TERMINAL_PRE_ADMISSION_OBSERVER_CAUSES:Ljava/util/Set;

    .line 16
    .line 17
    return-void
.end method

.method public static appendTimelineEvent(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ZZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/Pair;Z)Z
    .registers 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v10, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual/range {p7 .. p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const/4 v11, 0x0

    .line 19
    if-eqz p3, :cond_c7

    .line 20
    .line 21
    if-nez v0, :cond_18

    .line 22
    .line 23
    goto/16 :goto_c7

    .line 24
    .line 25
    :cond_18
    :try_start_18
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->EVENT_NAMES:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->read(Ljava/io/File;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v3
    :try_end_22
    .catchall {:try_start_18 .. :try_end_22} :catchall_b4

    .line 35
    const-string v12, "CATALOG_PINNED"

    .line 36
    .line 37
    const-string v13, "IDENTITY_CAPTURED"

    .line 38
    .line 39
    const-string v14, "SESSION_CREATED"

    .line 40
    .line 41
    if-eqz v3, :cond_2b

    .line 42
    .line 43
    goto :goto_48

    .line 44
    :cond_2b
    :try_start_2b
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    :cond_2f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_48

    .line 53
    .line 54
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Lorg/json/JSONObject;

    .line 59
    .line 60
    const-string v4, "name"

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-static {v3, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_2f

    .line 71
    .line 72
    goto :goto_86

    .line 73
    :cond_48
    :goto_48
    const/4 v2, 0x0

    .line 74
    if-eqz p5, :cond_55

    .line 75
    .line 76
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Number;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz p4, :cond_55

    .line 81
    .line 82
    if-lez v3, :cond_55

    .line 83
    .line 84
    move-object/from16 v2, p5

    .line 85
    .line 86
    :cond_55
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->EVENT_NAMES:Ljava/util/List;

    .line 87
    .line 88
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v0, v9, v1, v2}, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->pin(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 91
    .line 92
    .line 93
    invoke-static {v0, v9, v10}, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->context(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Ctx;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    filled-new-array {v14, v13, v12}, [Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object v15

    .line 109
    :goto_6c
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_86

    .line 114
    .line 115
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Ljava/lang/String;

    .line 120
    .line 121
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->EVENT_NAMES:Ljava/util/List;

    .line 122
    .line 123
    const-string v3, "PREPARE"

    .line 124
    .line 125
    const/4 v7, 0x1

    .line 126
    const/16 v8, 0x170

    .line 127
    .line 128
    const/4 v4, 0x0

    .line 129
    const/4 v5, 0x0

    .line 130
    const/4 v6, 0x0

    .line 131
    invoke-static/range {v0 .. v8}, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->append$default(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Ctx;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/Pair;ZI)Z

    .line 132
    .line 133
    .line 134
    goto :goto_6c

    .line 135
    :cond_86
    :goto_86
    filled-new-array {v14, v13, v12}, [Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    move-object/from16 v2, p6

    .line 144
    .line 145
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-nez v1, :cond_af

    .line 150
    .line 151
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->EVENT_NAMES:Ljava/util/List;

    .line 152
    .line 153
    invoke-static {v0, v9, v10}, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->context(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Ctx;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    const/16 v8, 0x100

    .line 158
    .line 159
    move-object/from16 v3, p7

    .line 160
    .line 161
    move-object/from16 v4, p8

    .line 162
    .line 163
    move-object/from16 v5, p9

    .line 164
    .line 165
    move-object/from16 v6, p10

    .line 166
    .line 167
    move/from16 v7, p11

    .line 168
    .line 169
    invoke-static/range {v0 .. v8}, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->append$default(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Ctx;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/Pair;ZI)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_af

    .line 174
    .line 175
    const/4 v11, 0x1

    .line 176
    :cond_af
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 177
    .line 178
    .line 179
    move-result-object v0
    :try_end_b3
    .catchall {:try_start_2b .. :try_end_b3} :catchall_b4

    .line 180
    goto :goto_b9

    .line 181
    :catchall_b4
    move-exception v0

    .line 182
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    :goto_b9
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 187
    .line 188
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 189
    .line 190
    if-eqz v2, :cond_c0

    .line 191
    .line 192
    move-object v0, v1

    .line 193
    :cond_c0
    check-cast v0, Ljava/lang/Boolean;

    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    return v0

    .line 200
    :cond_c7
    :goto_c7
    return v11
.end method

.method public static buildCommittedObligations(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;ZZ)Ljava/util/ArrayList;
    .registers 42

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v11, p5

    .line 10
    .line 11
    iget-object v12, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 12
    .line 13
    iget-boolean v13, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    .line 14
    .line 15
    iget-boolean v14, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 16
    .line 17
    iget-boolean v15, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 18
    .line 19
    iget-object v4, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v5, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    .line 22
    .line 23
    iget-boolean v6, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->keepObservationRequested:Z

    .line 24
    .line 25
    iget v7, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 26
    .line 27
    iget-boolean v8, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->busy:Z

    .line 28
    .line 29
    iget-boolean v9, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->connectionReady:Z

    .line 30
    .line 31
    new-instance v10, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    move-object/from16 v16, v5

    .line 37
    .line 38
    iget-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->cmtopus:Z

    .line 39
    .line 40
    if-nez v5, :cond_33

    .line 41
    .line 42
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getCapacityGuard()Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_30

    .line 47
    .line 48
    goto :goto_33

    .line 49
    :cond_30
    move/from16 v17, v6

    .line 50
    .line 51
    goto :goto_70

    .line 52
    :cond_33
    :goto_33
    if-nez v11, :cond_30

    .line 53
    .line 54
    if-eqz p6, :cond_30

    .line 55
    .line 56
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 57
    .line 58
    move/from16 v17, v6

    .line 59
    .line 60
    sget-object v6, Lcom/xuannguyen/cmtoppo/CompletionBoot;->AwaitingReboot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 61
    .line 62
    if-ne v5, v6, :cond_70

    .line 63
    .line 64
    if-eqz v9, :cond_70

    .line 65
    .line 66
    if-nez v8, :cond_70

    .line 67
    .line 68
    iget-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->rootBusy:Z

    .line 69
    .line 70
    if-nez v5, :cond_70

    .line 71
    .line 72
    iget-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->prebootFinalizationDue:Z

    .line 73
    .line 74
    if-eqz v5, :cond_70

    .line 75
    .line 76
    iget-boolean v5, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->awaitingCommitAutoRetire:Z

    .line 77
    .line 78
    if-nez v5, :cond_70

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {v0, v12, v11}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->pendingPrebootWork(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Z)Lcom/xuannguyen/cmtoppo/core/KeepCompletion$PendingPrebootWork;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    iget-boolean v6, v5, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$PendingPrebootWork;->display:Z

    .line 88
    .line 89
    if-nez v6, :cond_63

    .line 90
    .line 91
    iget-boolean v5, v5, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$PendingPrebootWork;->ota:Z

    .line 92
    .line 93
    if-eqz v5, :cond_5f

    .line 94
    .line 95
    goto :goto_63

    .line 96
    :cond_5f
    iget-boolean v5, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->keepCleanupSettled:Z

    .line 97
    .line 98
    if-nez v5, :cond_70

    .line 99
    .line 100
    :cond_63
    :goto_63
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/JobObligation$RunPrebootFinalization;

    .line 101
    .line 102
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object v0, v5, Lcom/xuannguyen/cmtoppo/core/JobObligation$RunPrebootFinalization;->jobDir:Ljava/io/File;

    .line 106
    .line 107
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :cond_70
    :goto_70
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->receipt:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 114
    .line 115
    iget-boolean v6, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->archivedSpaceTrial:Z

    .line 116
    .line 117
    move-object/from16 v18, v10

    .line 118
    .line 119
    iget-boolean v10, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->installCommitted:Z

    .line 120
    .line 121
    move/from16 p6, v10

    .line 122
    .line 123
    iget v10, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->writtenBootCount:I

    .line 124
    .line 125
    const-string v19, "[A-Z][A-Z0-9]+_\\d+\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)"

    .line 126
    .line 127
    const/16 v20, 0x0

    .line 128
    .line 129
    if-eqz v5, :cond_be

    .line 130
    .line 131
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    .line 132
    .line 133
    .line 134
    move-result v21

    .line 135
    if-nez v21, :cond_be

    .line 136
    .line 137
    move/from16 v21, v6

    .line 138
    .line 139
    iget-boolean v6, v5, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->wipeData:Z

    .line 140
    .line 141
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    .line 142
    .line 143
    .line 144
    move-result v22

    .line 145
    if-eqz v22, :cond_bb

    .line 146
    .line 147
    if-nez v6, :cond_bb

    .line 148
    .line 149
    if-eqz v15, :cond_98

    .line 150
    .line 151
    if-eqz v14, :cond_bb

    .line 152
    .line 153
    :cond_98
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSameSlot()Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-nez v6, :cond_bb

    .line 158
    .line 159
    if-nez v13, :cond_bb

    .line 160
    .line 161
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    .line 162
    .line 163
    .line 164
    move-result v6

    .line 165
    if-lez v6, :cond_bb

    .line 166
    .line 167
    invoke-static/range {v19 .. v19}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v6, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->matches()Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-eqz v6, :cond_bb

    .line 186
    .line 187
    goto :goto_c1

    .line 188
    :cond_bb
    :goto_bb
    move-object/from16 v5, v20

    .line 189
    .line 190
    goto :goto_c1

    .line 191
    :cond_be
    move/from16 v21, v6

    .line 192
    .line 193
    goto :goto_bb

    .line 194
    :goto_c1
    const/16 v22, 0x0

    .line 195
    .line 196
    const/4 v6, 0x1

    .line 197
    if-eqz v5, :cond_c9

    .line 198
    .line 199
    move/from16 v23, v6

    .line 200
    .line 201
    goto :goto_cb

    .line 202
    :cond_c9
    move/from16 v23, v22

    .line 203
    .line 204
    :goto_cb
    if-ltz v10, :cond_d6

    .line 205
    .line 206
    if-le v7, v10, :cond_d6

    .line 207
    .line 208
    move/from16 v25, v6

    .line 209
    .line 210
    move/from16 v24, v8

    .line 211
    .line 212
    move/from16 v8, v25

    .line 213
    .line 214
    goto :goto_dc

    .line 215
    :cond_d6
    move/from16 v25, v6

    .line 216
    .line 217
    move/from16 v24, v8

    .line 218
    .line 219
    move/from16 v8, v22

    .line 220
    .line 221
    :goto_dc
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->targetSlot:Ljava/lang/String;

    .line 222
    .line 223
    move-object/from16 v26, v5

    .line 224
    .line 225
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 226
    .line 227
    move/from16 v27, v7

    .line 228
    .line 229
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->targetFingerprint:Ljava/lang/String;

    .line 230
    .line 231
    move/from16 v28, v9

    .line 232
    .line 233
    invoke-static {v12}, Lcom/xuannguyen/cmtoppo/DeviceKt;->allowUnlockedBoot(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    move-object/from16 v29, v5

    .line 238
    .line 239
    const/4 v5, 0x1

    .line 240
    move/from16 v30, v10

    .line 241
    .line 242
    const/4 v10, 0x0

    .line 243
    move-object/from16 v32, v18

    .line 244
    .line 245
    move/from16 v33, v21

    .line 246
    .line 247
    move-object/from16 v11, v26

    .line 248
    .line 249
    move/from16 v31, v27

    .line 250
    .line 251
    move/from16 v34, v30

    .line 252
    .line 253
    move/from16 v18, p6

    .line 254
    .line 255
    move-object/from16 p6, v4

    .line 256
    .line 257
    move/from16 v21, v13

    .line 258
    .line 259
    move-object/from16 v13, v29

    .line 260
    .line 261
    move-object/from16 v4, p4

    .line 262
    .line 263
    invoke-static/range {v4 .. v10}, Lcom/xuannguyen/cmtoppo/DeviceKt;->completionBoot(Lcom/xuannguyen/cmtoppo/DeviceInfo;ZLjava/lang/String;Ljava/lang/String;ZZZ)Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    iget-boolean v6, v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 268
    .line 269
    sget-object v7, Lcom/xuannguyen/cmtoppo/CompletionBoot;->BootedTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 270
    .line 271
    if-ne v5, v7, :cond_112

    .line 272
    .line 273
    const/4 v5, 0x1

    .line 274
    goto :goto_114

    .line 275
    :cond_112
    move/from16 v5, v22

    .line 276
    .line 277
    :goto_114
    if-eqz v11, :cond_1ce

    .line 278
    .line 279
    if-eqz v5, :cond_1ce

    .line 280
    .line 281
    invoke-static {v0, v12, v4}, Landroidx/compose/ui/unit/DpKt;->verified(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;)Z

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    if-nez v5, :cond_1ce

    .line 286
    .line 287
    iget-boolean v5, v11, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->wipeData:Z

    .line 288
    .line 289
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    .line 290
    .line 291
    .line 292
    move-result v8

    .line 293
    if-eqz v8, :cond_1ae

    .line 294
    .line 295
    if-nez v5, :cond_1ae

    .line 296
    .line 297
    if-eqz v15, :cond_12c

    .line 298
    .line 299
    if-eqz v14, :cond_1ae

    .line 300
    .line 301
    :cond_12c
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSameSlot()Z

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    if-nez v5, :cond_1ae

    .line 306
    .line 307
    if-nez v21, :cond_1ae

    .line 308
    .line 309
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    if-lez v5, :cond_1ae

    .line 314
    .line 315
    invoke-static/range {v19 .. v19}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 320
    .line 321
    .line 322
    invoke-virtual/range {p6 .. p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 323
    .line 324
    .line 325
    move-object/from16 v8, p6

    .line 326
    .line 327
    invoke-virtual {v5, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    if-eqz v5, :cond_1ae

    .line 336
    .line 337
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 338
    .line 339
    move-object/from16 v9, v16

    .line 340
    .line 341
    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    if-eqz v5, :cond_1ae

    .line 346
    .line 347
    iget-object v5, v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;->cachedVersion:Ljava/lang/String;

    .line 348
    .line 349
    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v5

    .line 353
    if-nez v5, :cond_163

    .line 354
    .line 355
    goto :goto_1ae

    .line 356
    :cond_163
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 357
    .line 358
    new-instance v5, Ljava/io/File;

    .line 359
    .line 360
    const-string v10, "keep-display.json"

    .line 361
    .line 362
    invoke-direct {v5, v0, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    new-instance v10, Lorg/json/JSONObject;

    .line 366
    .line 367
    invoke-direct {v10}, Lorg/json/JSONObject;-><init>()V

    .line 368
    .line 369
    .line 370
    const-string v14, "schema"

    .line 371
    .line 372
    const/4 v15, 0x1

    .line 373
    invoke-virtual {v10, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 374
    .line 375
    .line 376
    move-result-object v10

    .line 377
    const-string v14, "outcome"

    .line 378
    .line 379
    const-string v15, "VERIFIED"

    .line 380
    .line 381
    invoke-virtual {v10, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 382
    .line 383
    .line 384
    move-result-object v10

    .line 385
    const-string v14, "profileSha256"

    .line 386
    .line 387
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 388
    .line 389
    invoke-virtual {v10, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 390
    .line 391
    .line 392
    move-result-object v10

    .line 393
    const-string v14, "planSha256"

    .line 394
    .line 395
    iget-object v15, v11, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->hash:Ljava/lang/String;

    .line 396
    .line 397
    invoke-virtual {v10, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 398
    .line 399
    .line 400
    move-result-object v10

    .line 401
    const-string v14, "targetFingerprint"

    .line 402
    .line 403
    invoke-virtual {v10, v14, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 404
    .line 405
    .line 406
    move-result-object v9

    .line 407
    const-string v10, "targetVersion"

    .line 408
    .line 409
    invoke-virtual {v9, v10, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 410
    .line 411
    .line 412
    move-result-object v8

    .line 413
    const-string v9, "observation"

    .line 414
    .line 415
    const-string v10, "read_only"

    .line 416
    .line 417
    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 418
    .line 419
    .line 420
    move-result-object v8

    .line 421
    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v8

    .line 425
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    invoke-static {v5, v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    :cond_1ae
    :goto_1ae
    invoke-static {v0, v12, v4}, Landroidx/compose/ui/unit/DpKt;->verified(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;)Z

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    if-nez v5, :cond_1ce

    .line 436
    .line 437
    if-eqz v28, :cond_1ce

    .line 438
    .line 439
    if-nez v24, :cond_1ce

    .line 440
    .line 441
    iget-boolean v5, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->keepDisplayObservationDue:Z

    .line 442
    .line 443
    if-eqz v5, :cond_1ce

    .line 444
    .line 445
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/JobObligation$ObserveKeepDisplay;

    .line 446
    .line 447
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 448
    .line 449
    .line 450
    iput-object v0, v5, Lcom/xuannguyen/cmtoppo/core/JobObligation$ObserveKeepDisplay;->jobDir:Ljava/io/File;

    .line 451
    .line 452
    iput-object v11, v5, Lcom/xuannguyen/cmtoppo/core/JobObligation$ObserveKeepDisplay;->receipt:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 453
    .line 454
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 455
    .line 456
    .line 457
    move-object/from16 v8, v32

    .line 458
    .line 459
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    goto :goto_1d0

    .line 463
    :cond_1ce
    move-object/from16 v8, v32

    .line 464
    .line 465
    :goto_1d0
    if-eqz v23, :cond_1da

    .line 466
    .line 467
    invoke-static {v0, v12, v4}, Landroidx/compose/ui/unit/DpKt;->verified(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;)Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-nez v5, :cond_1da

    .line 472
    .line 473
    const/4 v5, 0x1

    .line 474
    goto :goto_1dc

    .line 475
    :cond_1da
    move/from16 v5, v22

    .line 476
    .line 477
    :goto_1dc
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 478
    .line 479
    .line 480
    move-result v9

    .line 481
    if-eqz v9, :cond_1ed

    .line 482
    .line 483
    if-nez p5, :cond_1ed

    .line 484
    .line 485
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 486
    .line 487
    .line 488
    move-result v9

    .line 489
    if-eqz v9, :cond_1f2

    .line 490
    .line 491
    if-eqz v18, :cond_1ed

    .line 492
    .line 493
    goto :goto_1f2

    .line 494
    :cond_1ed
    move/from16 v10, v31

    .line 495
    .line 496
    move/from16 v11, v34

    .line 497
    .line 498
    goto :goto_239

    .line 499
    :cond_1f2
    :goto_1f2
    iget-boolean v9, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->bootDiagnosticAttempted:Z

    .line 500
    .line 501
    if-eqz v9, :cond_1f8

    .line 502
    .line 503
    if-eqz v17, :cond_1ed

    .line 504
    .line 505
    :cond_1f8
    invoke-static {v12}, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->requiresObservation(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 506
    .line 507
    .line 508
    move-result v9

    .line 509
    if-nez v9, :cond_205

    .line 510
    .line 511
    move/from16 v9, v33

    .line 512
    .line 513
    if-nez v9, :cond_207

    .line 514
    .line 515
    if-eqz v17, :cond_1ed

    .line 516
    .line 517
    goto :goto_207

    .line 518
    :cond_205
    move/from16 v9, v33

    .line 519
    .line 520
    :cond_207
    :goto_207
    if-eq v13, v7, :cond_216

    .line 521
    .line 522
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->recoveryPolicy:Lorg/json/JSONObject;

    .line 523
    .line 524
    if-eqz v10, :cond_1ed

    .line 525
    .line 526
    move/from16 v10, v31

    .line 527
    .line 528
    move/from16 v11, v34

    .line 529
    .line 530
    if-le v10, v11, :cond_239

    .line 531
    .line 532
    if-eqz v6, :cond_239

    .line 533
    .line 534
    goto :goto_21a

    .line 535
    :cond_216
    move/from16 v10, v31

    .line 536
    .line 537
    move/from16 v11, v34

    .line 538
    .line 539
    :goto_21a
    invoke-static {v12, v0}, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 540
    .line 541
    .line 542
    move-result v14

    .line 543
    if-nez v14, :cond_239

    .line 544
    .line 545
    if-eqz v28, :cond_239

    .line 546
    .line 547
    if-nez v24, :cond_239

    .line 548
    .line 549
    if-nez v17, :cond_22a

    .line 550
    .line 551
    iget-boolean v14, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->keepLabBootObservationDue:Z

    .line 552
    .line 553
    if-eqz v14, :cond_239

    .line 554
    .line 555
    :cond_22a
    new-instance v14, Lcom/xuannguyen/cmtoppo/core/JobObligation$ObserveKeepLabBoot;

    .line 556
    .line 557
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 558
    .line 559
    .line 560
    iput-object v0, v14, Lcom/xuannguyen/cmtoppo/core/JobObligation$ObserveKeepLabBoot;->jobDir:Ljava/io/File;

    .line 561
    .line 562
    iput-boolean v9, v14, Lcom/xuannguyen/cmtoppo/core/JobObligation$ObserveKeepLabBoot;->archivedSpaceTrial:Z

    .line 563
    .line 564
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    :cond_239
    :goto_239
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 571
    .line 572
    .line 573
    move-result v9

    .line 574
    if-nez v9, :cond_255

    .line 575
    .line 576
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    .line 577
    .line 578
    .line 579
    move-result v9

    .line 580
    if-nez v9, :cond_255

    .line 581
    .line 582
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v9

    .line 586
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 587
    .line 588
    .line 589
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 590
    .line 591
    .line 592
    move-result v9

    .line 593
    if-lez v9, :cond_253

    .line 594
    .line 595
    goto :goto_255

    .line 596
    :cond_253
    :goto_253
    const/4 v15, 0x1

    .line 597
    goto :goto_272

    .line 598
    :cond_255
    :goto_255
    if-le v10, v11, :cond_253

    .line 599
    .line 600
    if-eqz v6, :cond_253

    .line 601
    .line 602
    if-eqz v28, :cond_253

    .line 603
    .line 604
    if-eq v13, v7, :cond_253

    .line 605
    .line 606
    iget-boolean v6, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->simPostbootPollDue:Z

    .line 607
    .line 608
    if-eqz v6, :cond_253

    .line 609
    .line 610
    new-instance v6, Lcom/xuannguyen/cmtoppo/core/JobObligation$PollSimPostboot;

    .line 611
    .line 612
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 613
    .line 614
    .line 615
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 616
    .line 617
    .line 618
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/core/JobObligation$PollSimPostboot;->jobDir:Ljava/io/File;

    .line 619
    .line 620
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 621
    .line 622
    .line 623
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 624
    .line 625
    .line 626
    goto :goto_253

    .line 627
    :goto_272
    invoke-virtual {v12, v15}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->restoresOtaFor(Z)Z

    .line 628
    .line 629
    .line 630
    move-result v6

    .line 631
    if-eqz v6, :cond_2a8

    .line 632
    .line 633
    if-eqz v18, :cond_2a8

    .line 634
    .line 635
    if-ne v13, v7, :cond_2a8

    .line 636
    .line 637
    if-eqz v28, :cond_2a8

    .line 638
    .line 639
    if-nez v24, :cond_2a8

    .line 640
    .line 641
    iget-boolean v6, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->otaRestoreDue:Z

    .line 642
    .line 643
    if-eqz v6, :cond_2a8

    .line 644
    .line 645
    const-string v6, "RESTORED"

    .line 646
    .line 647
    const-string v9, "NOT_BLOCKED"

    .line 648
    .line 649
    filled-new-array {v6, v9}, [Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v6

    .line 653
    invoke-static {v6}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 654
    .line 655
    .line 656
    move-result-object v6

    .line 657
    iget-object v9, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->otaRestoreOutcome:Ljava/lang/String;

    .line 658
    .line 659
    invoke-interface {v6, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 660
    .line 661
    .line 662
    move-result v6

    .line 663
    if-nez v6, :cond_2a8

    .line 664
    .line 665
    new-instance v6, Lcom/xuannguyen/cmtoppo/core/JobObligation$RestoreStockOta;

    .line 666
    .line 667
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 668
    .line 669
    .line 670
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 671
    .line 672
    .line 673
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/core/JobObligation$RestoreStockOta;->jobDir:Ljava/io/File;

    .line 674
    .line 675
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 676
    .line 677
    .line 678
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 679
    .line 680
    .line 681
    :cond_2a8
    if-nez v5, :cond_304

    .line 682
    .line 683
    iget-boolean v2, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->keepPostbootPending:Z

    .line 684
    .line 685
    if-eqz v2, :cond_2b6

    .line 686
    .line 687
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 688
    .line 689
    .line 690
    move-result v2

    .line 691
    if-eqz v2, :cond_304

    .line 692
    .line 693
    if-eqz v18, :cond_304

    .line 694
    .line 695
    :cond_2b6
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 696
    .line 697
    .line 698
    move-result v2

    .line 699
    if-eqz v2, :cond_2c2

    .line 700
    .line 701
    invoke-static {v12, v0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 702
    .line 703
    .line 704
    move-result v2

    .line 705
    if-eqz v2, :cond_304

    .line 706
    .line 707
    :cond_2c2
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 708
    .line 709
    .line 710
    move-result v2

    .line 711
    if-nez v2, :cond_2db

    .line 712
    .line 713
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    .line 714
    .line 715
    .line 716
    move-result v2

    .line 717
    if-nez v2, :cond_2db

    .line 718
    .line 719
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getX10Policy()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v2

    .line 723
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 724
    .line 725
    .line 726
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 727
    .line 728
    .line 729
    move-result v2

    .line 730
    if-lez v2, :cond_2dd

    .line 731
    .line 732
    :cond_2db
    if-ne v13, v7, :cond_304

    .line 733
    .line 734
    :cond_2dd
    iget-boolean v2, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->activationBusy:Z

    .line 735
    .line 736
    if-nez v2, :cond_304

    .line 737
    .line 738
    if-nez v24, :cond_304

    .line 739
    .line 740
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->serviceReceipt:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 741
    .line 742
    if-eqz v1, :cond_2ea

    .line 743
    .line 744
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 745
    .line 746
    goto :goto_2ec

    .line 747
    :cond_2ea
    move-object/from16 v1, v20

    .line 748
    .line 749
    :goto_2ec
    sget-object v2, Lcom/xuannguyen/cmtoppo/service/Access;->Active:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 750
    .line 751
    if-ne v1, v2, :cond_304

    .line 752
    .line 753
    iget-boolean v1, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->completionReportDue:Z

    .line 754
    .line 755
    if-eqz v1, :cond_304

    .line 756
    .line 757
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$ReportOrderCompletion;

    .line 758
    .line 759
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 760
    .line 761
    .line 762
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 763
    .line 764
    .line 765
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$ReportOrderCompletion;->jobDir:Ljava/io/File;

    .line 766
    .line 767
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 771
    .line 772
    .line 773
    :cond_304
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    .line 774
    .line 775
    .line 776
    move-result v1

    .line 777
    if-eqz v1, :cond_324

    .line 778
    .line 779
    if-ne v13, v7, :cond_324

    .line 780
    .line 781
    if-eqz v28, :cond_324

    .line 782
    .line 783
    if-nez v24, :cond_324

    .line 784
    .line 785
    iget-boolean v1, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->vivoStage2VerifyDue:Z

    .line 786
    .line 787
    if-eqz v1, :cond_324

    .line 788
    .line 789
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$VerifyVivoStage2Postboot;

    .line 790
    .line 791
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 792
    .line 793
    .line 794
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 795
    .line 796
    .line 797
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$VerifyVivoStage2Postboot;->jobDir:Ljava/io/File;

    .line 798
    .line 799
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 800
    .line 801
    .line 802
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 803
    .line 804
    .line 805
    :cond_324
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 806
    .line 807
    .line 808
    move-result v1

    .line 809
    if-eqz v1, :cond_370

    .line 810
    .line 811
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 812
    .line 813
    .line 814
    move-result-object v1

    .line 815
    const-string v2, "cn_to_global"

    .line 816
    .line 817
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 818
    .line 819
    .line 820
    move-result v1

    .line 821
    if-nez v1, :cond_35a

    .line 822
    .line 823
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    .line 824
    .line 825
    .line 826
    move-result v1

    .line 827
    if-nez v1, :cond_35a

    .line 828
    .line 829
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 830
    .line 831
    .line 832
    move-result v1

    .line 833
    if-nez v1, :cond_35a

    .line 834
    .line 835
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoPreloadStage2()Z

    .line 836
    .line 837
    .line 838
    move-result v1

    .line 839
    if-nez v1, :cond_35a

    .line 840
    .line 841
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 842
    .line 843
    .line 844
    move-result v1

    .line 845
    if-nez v1, :cond_35a

    .line 846
    .line 847
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    .line 848
    .line 849
    .line 850
    move-result v1

    .line 851
    if-nez v1, :cond_35a

    .line 852
    .line 853
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 854
    .line 855
    .line 856
    move-result v1

    .line 857
    if-eqz v1, :cond_370

    .line 858
    .line 859
    :cond_35a
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoOverseas:Ljava/lang/String;

    .line 860
    .line 861
    const-string v2, "yes"

    .line 862
    .line 863
    invoke-static {v1, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 864
    .line 865
    .line 866
    move-result v1

    .line 867
    if-nez v1, :cond_36e

    .line 868
    .line 869
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;->region:Ljava/lang/String;

    .line 870
    .line 871
    const-string v2, "GLO"

    .line 872
    .line 873
    invoke-static {v1, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 874
    .line 875
    .line 876
    move-result v1

    .line 877
    if-eqz v1, :cond_370

    .line 878
    .line 879
    :cond_36e
    move/from16 v22, v15

    .line 880
    .line 881
    :cond_370
    if-eqz v22, :cond_3a2

    .line 882
    .line 883
    if-ne v13, v7, :cond_3a2

    .line 884
    .line 885
    if-eqz v28, :cond_3a2

    .line 886
    .line 887
    if-nez v24, :cond_3a2

    .line 888
    .line 889
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 890
    .line 891
    .line 892
    move-result v1

    .line 893
    if-nez v1, :cond_3a2

    .line 894
    .line 895
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    .line 896
    .line 897
    .line 898
    move-result v1

    .line 899
    if-nez v1, :cond_3a2

    .line 900
    .line 901
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 902
    .line 903
    .line 904
    move-result v1

    .line 905
    if-nez v1, :cond_3a2

    .line 906
    .line 907
    iget-boolean v1, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->isRfStockRestore:Z

    .line 908
    .line 909
    if-nez v1, :cond_3a2

    .line 910
    .line 911
    iget-boolean v1, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->vivoAutoGnssDue:Z

    .line 912
    .line 913
    if-eqz v1, :cond_3a2

    .line 914
    .line 915
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$RunVivoAutoGnssQuickFix;

    .line 916
    .line 917
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 918
    .line 919
    .line 920
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 921
    .line 922
    .line 923
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$RunVivoAutoGnssQuickFix;->jobDir:Ljava/io/File;

    .line 924
    .line 925
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 926
    .line 927
    .line 928
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 929
    .line 930
    .line 931
    :cond_3a2
    if-eqz v22, :cond_3c4

    .line 932
    .line 933
    if-ne v13, v7, :cond_3c4

    .line 934
    .line 935
    if-eqz v28, :cond_3c4

    .line 936
    .line 937
    if-nez v24, :cond_3c4

    .line 938
    .line 939
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 940
    .line 941
    .line 942
    move-result v1

    .line 943
    if-nez v1, :cond_3c4

    .line 944
    .line 945
    iget-boolean v1, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->vivoZaloAudioVerifyDue:Z

    .line 946
    .line 947
    if-eqz v1, :cond_3c4

    .line 948
    .line 949
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$ProbeVivoZaloAudioPostboot;

    .line 950
    .line 951
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 952
    .line 953
    .line 954
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 955
    .line 956
    .line 957
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$ProbeVivoZaloAudioPostboot;->jobDir:Ljava/io/File;

    .line 958
    .line 959
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 960
    .line 961
    .line 962
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 963
    .line 964
    .line 965
    :cond_3c4
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 966
    .line 967
    .line 968
    move-result v1

    .line 969
    if-eqz v1, :cond_3e4

    .line 970
    .line 971
    if-ne v13, v7, :cond_3e4

    .line 972
    .line 973
    if-eqz v28, :cond_3e4

    .line 974
    .line 975
    if-nez v24, :cond_3e4

    .line 976
    .line 977
    iget-boolean v1, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->vivoDeviceNoticeVerifyDue:Z

    .line 978
    .line 979
    if-eqz v1, :cond_3e4

    .line 980
    .line 981
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$VerifyVivoDeviceNoticePostboot;

    .line 982
    .line 983
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 984
    .line 985
    .line 986
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 987
    .line 988
    .line 989
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$VerifyVivoDeviceNoticePostboot;->jobDir:Ljava/io/File;

    .line 990
    .line 991
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 992
    .line 993
    .line 994
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 995
    .line 996
    .line 997
    :cond_3e4
    invoke-virtual {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 998
    .line 999
    .line 1000
    move-result v1

    .line 1001
    if-eqz v1, :cond_40b

    .line 1002
    .line 1003
    if-ne v13, v7, :cond_40b

    .line 1004
    .line 1005
    if-eqz v28, :cond_40b

    .line 1006
    .line 1007
    if-nez v24, :cond_40b

    .line 1008
    .line 1009
    iget-boolean v1, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->vivoRfVerifyDue:Z

    .line 1010
    .line 1011
    if-eqz v1, :cond_40b

    .line 1012
    .line 1013
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$VerifyVivoRfPostboot;

    .line 1014
    .line 1015
    iget-object v2, v12, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 1016
    .line 1017
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1018
    .line 1019
    .line 1020
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1021
    .line 1022
    .line 1023
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 1024
    .line 1025
    .line 1026
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$VerifyVivoRfPostboot;->jobDir:Ljava/io/File;

    .line 1027
    .line 1028
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/JobObligation$VerifyVivoRfPostboot;->deviceId:Ljava/lang/String;

    .line 1029
    .line 1030
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1031
    .line 1032
    .line 1033
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1034
    .line 1035
    .line 1036
    :cond_40b
    return-object v8
.end method

.method public static deriveCommittedStatusText(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;I)Lcom/xuannguyen/cmtoppo/UiText;
    .registers 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v11, p5

    .line 10
    .line 11
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 12
    .line 13
    iget-boolean v13, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->rebootPending:Z

    .line 14
    .line 15
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->keepPostbootSummary:Lcom/xuannguyen/cmtoppo/core/KeepPostbootSummary;

    .line 16
    .line 17
    iget v14, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->writtenBootCount:I

    .line 18
    .line 19
    iget-object v15, v4, Lcom/xuannguyen/cmtoppo/core/KeepPostbootSummary;->users:Ljava/util/List;

    .line 20
    .line 21
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->receipt:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    iget-object v6, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 28
    .line 29
    const/4 v7, 0x1

    .line 30
    const/4 v8, 0x0

    .line 31
    if-nez v5, :cond_61

    .line 32
    .line 33
    if-eqz v4, :cond_61

    .line 34
    .line 35
    iget-boolean v4, v4, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->wipeData:Z

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_61

    .line 42
    .line 43
    if-nez v4, :cond_61

    .line 44
    .line 45
    iget-boolean v4, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 46
    .line 47
    if-eqz v4, :cond_34

    .line 48
    .line 49
    iget-boolean v4, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 50
    .line 51
    if-eqz v4, :cond_61

    .line 52
    .line 53
    :cond_34
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSameSlot()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_61

    .line 58
    .line 59
    iget-boolean v4, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    .line 60
    .line 61
    if-nez v4, :cond_61

    .line 62
    .line 63
    iget-object v4, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-lez v4, :cond_61

    .line 70
    .line 71
    const-string v4, "[A-Z][A-Z0-9]+_\\d+\\.\\d+\\.\\d+\\.\\d+\\([A-Za-z0-9]+\\)"

    .line 72
    .line 73
    invoke-static {v4}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    iget-object v5, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_61

    .line 94
    .line 95
    move/from16 v16, v7

    .line 96
    .line 97
    goto :goto_63

    .line 98
    :cond_61
    move/from16 v16, v8

    .line 99
    .line 100
    :goto_63
    if-ltz v14, :cond_6b

    .line 101
    .line 102
    if-le v11, v14, :cond_6b

    .line 103
    .line 104
    move v4, v8

    .line 105
    move v8, v7

    .line 106
    :goto_69
    move-object v5, v6

    .line 107
    goto :goto_6d

    .line 108
    :cond_6b
    move v4, v8

    .line 109
    goto :goto_69

    .line 110
    :goto_6d
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->targetSlot:Ljava/lang/String;

    .line 111
    .line 112
    move v9, v7

    .line 113
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->targetFingerprint:Ljava/lang/String;

    .line 114
    .line 115
    move v10, v9

    .line 116
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/DeviceKt;->allowUnlockedBoot(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 117
    .line 118
    .line 119
    move-result v9

    .line 120
    move-object/from16 v17, v5

    .line 121
    .line 122
    const/4 v5, 0x1

    .line 123
    move/from16 v18, v10

    .line 124
    .line 125
    const/4 v10, 0x0

    .line 126
    move/from16 v19, v13

    .line 127
    .line 128
    move v13, v4

    .line 129
    move-object/from16 v4, p4

    .line 130
    .line 131
    invoke-static/range {v4 .. v10}, Lcom/xuannguyen/cmtoppo/DeviceKt;->completionBoot(Lcom/xuannguyen/cmtoppo/DeviceInfo;ZLjava/lang/String;Ljava/lang/String;ZZZ)Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    sget-object v6, Lcom/xuannguyen/cmtoppo/CompletionBoot;->BootedTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 136
    .line 137
    if-ne v5, v6, :cond_8c

    .line 138
    .line 139
    const/4 v7, 0x1

    .line 140
    goto :goto_8d

    .line 141
    :cond_8c
    move v7, v13

    .line 142
    :goto_8d
    if-eqz v16, :cond_97

    .line 143
    .line 144
    invoke-static {v0, v3, v4}, Landroidx/compose/ui/unit/DpKt;->verified(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;)Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-nez v5, :cond_97

    .line 149
    .line 150
    const/4 v5, 0x1

    .line 151
    goto :goto_98

    .line 152
    :cond_97
    move v5, v13

    .line 153
    :goto_98
    iget-boolean v8, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->archivedSpaceTrial:Z

    .line 154
    .line 155
    const-string v9, "FAILED"

    .line 156
    .line 157
    if-eqz v8, :cond_d7

    .line 158
    .line 159
    if-ne v12, v6, :cond_d7

    .line 160
    .line 161
    iget-boolean v2, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->keepPostbootPending:Z

    .line 162
    .line 163
    if-eqz v2, :cond_d7

    .line 164
    .line 165
    if-eqz v15, :cond_ad

    .line 166
    .line 167
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_ad

    .line 172
    .line 173
    goto :goto_cd

    .line 174
    :cond_ad
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    :cond_b1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_cd

    .line 183
    .line 184
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;

    .line 189
    .line 190
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;->checks:Ljava/util/LinkedHashMap;

    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-interface {v1, v9}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_b1

    .line 201
    .line 202
    const v9, 0x7f0b0228

    .line 203
    .line 204
    .line 205
    goto :goto_d0

    .line 206
    :cond_cd
    :goto_cd
    const v9, 0x7f0b0224

    .line 207
    .line 208
    .line 209
    :goto_d0
    new-array v0, v13, [Ljava/lang/Object;

    .line 210
    .line 211
    invoke-static {v9, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    return-object v0

    .line 216
    :cond_d7
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    const v20, 0x7f0b0057

    .line 221
    .line 222
    .line 223
    const v21, 0x7f0b005b

    .line 224
    .line 225
    .line 226
    const/16 p2, 0x0

    .line 227
    .line 228
    const/4 v8, 0x3

    .line 229
    const/4 v10, 0x2

    .line 230
    if-eqz v2, :cond_131

    .line 231
    .line 232
    invoke-static {v3, v0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_127

    .line 237
    .line 238
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_116

    .line 243
    .line 244
    const/4 v9, 0x1

    .line 245
    if-eq v0, v9, :cond_113

    .line 246
    .line 247
    if-eq v0, v10, :cond_101

    .line 248
    .line 249
    if-ne v0, v8, :cond_fd

    .line 250
    .line 251
    :goto_fa
    move/from16 v0, v20

    .line 252
    .line 253
    goto :goto_120

    .line 254
    :cond_fd
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$1()V

    .line 255
    .line 256
    .line 257
    return-object p2

    .line 258
    :cond_101
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_10f

    .line 263
    .line 264
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->keepDataVerified:Z

    .line 265
    .line 266
    if-eqz v0, :cond_10f

    .line 267
    .line 268
    const v20, 0x7f0b010a

    .line 269
    .line 270
    .line 271
    goto :goto_fa

    .line 272
    :cond_10f
    const v20, 0x7f0b021d

    .line 273
    .line 274
    .line 275
    goto :goto_fa

    .line 276
    :cond_113
    move/from16 v0, v21

    .line 277
    .line 278
    goto :goto_120

    .line 279
    :cond_116
    if-eqz v19, :cond_11c

    .line 280
    .line 281
    const v20, 0x7f0b0220

    .line 282
    .line 283
    .line 284
    goto :goto_fa

    .line 285
    :cond_11c
    const v20, 0x7f0b021e

    .line 286
    .line 287
    .line 288
    goto :goto_fa

    .line 289
    :goto_120
    new-array v1, v13, [Ljava/lang/Object;

    .line 290
    .line 291
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    return-object v0

    .line 296
    :cond_127
    const v0, 0x7f0b0223

    .line 297
    .line 298
    .line 299
    new-array v1, v13, [Ljava/lang/Object;

    .line 300
    .line 301
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    return-object v0

    .line 306
    :cond_131
    if-eqz v5, :cond_13f

    .line 307
    .line 308
    if-eqz v7, :cond_13f

    .line 309
    .line 310
    const v0, 0x7f0b021c

    .line 311
    .line 312
    .line 313
    new-array v1, v13, [Ljava/lang/Object;

    .line 314
    .line 315
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    return-object v0

    .line 320
    :cond_13f
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    if-eqz v1, :cond_213

    .line 325
    .line 326
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getInstallCommittedCompletion()Z

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    if-nez v1, :cond_213

    .line 331
    .line 332
    if-eq v12, v6, :cond_157

    .line 333
    .line 334
    iget-object v1, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->recoveryPolicy:Lorg/json/JSONObject;

    .line 335
    .line 336
    if-eqz v1, :cond_213

    .line 337
    .line 338
    if-le v11, v14, :cond_213

    .line 339
    .line 340
    iget-boolean v1, v4, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 341
    .line 342
    if-eqz v1, :cond_213

    .line 343
    .line 344
    :cond_157
    invoke-static {v3, v0}, Lcom/xuannguyen/cmtoppo/core/KeepLabAcceptance;->accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    if-nez v0, :cond_213

    .line 349
    .line 350
    if-eqz v17, :cond_189

    .line 351
    .line 352
    if-eqz v15, :cond_168

    .line 353
    .line 354
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    if-eqz v0, :cond_168

    .line 359
    .line 360
    goto :goto_189

    .line 361
    :cond_168
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    :cond_16c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    if-eqz v1, :cond_189

    .line 370
    .line 371
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;

    .line 376
    .line 377
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;->checks:Ljava/util/LinkedHashMap;

    .line 378
    .line 379
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    invoke-interface {v1, v9}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v1

    .line 387
    if-eqz v1, :cond_16c

    .line 388
    .line 389
    const v9, 0x7f0b0228

    .line 390
    .line 391
    .line 392
    goto/16 :goto_20c

    .line 393
    .line 394
    :cond_189
    :goto_189
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;

    .line 395
    .line 396
    const-string v1, "UNOBSERVED"

    .line 397
    .line 398
    const-string v2, "ce"

    .line 399
    .line 400
    if-nez v0, :cond_199

    .line 401
    .line 402
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 403
    .line 404
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    if-eqz v0, :cond_1cc

    .line 409
    .line 410
    :cond_199
    if-eqz v15, :cond_1a2

    .line 411
    .line 412
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 413
    .line 414
    .line 415
    move-result v0

    .line 416
    if-eqz v0, :cond_1a2

    .line 417
    .line 418
    goto :goto_1cc

    .line 419
    :cond_1a2
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    :cond_1a6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 424
    .line 425
    .line 426
    move-result v3

    .line 427
    if-eqz v3, :cond_1cc

    .line 428
    .line 429
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v3

    .line 433
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;

    .line 434
    .line 435
    iget v4, v3, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;->id:I

    .line 436
    .line 437
    const/16 v5, 0xa

    .line 438
    .line 439
    if-gt v5, v4, :cond_1a6

    .line 440
    .line 441
    const/16 v5, 0x3e3

    .line 442
    .line 443
    if-ge v4, v5, :cond_1a6

    .line 444
    .line 445
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;->checks:Ljava/util/LinkedHashMap;

    .line 446
    .line 447
    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v3

    .line 451
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result v3

    .line 455
    if-eqz v3, :cond_1a6

    .line 456
    .line 457
    const v9, 0x7f0b0234

    .line 458
    .line 459
    .line 460
    goto :goto_20c

    .line 461
    :cond_1cc
    :goto_1cc
    if-eqz v17, :cond_209

    .line 462
    .line 463
    if-eqz v15, :cond_1d7

    .line 464
    .line 465
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 466
    .line 467
    .line 468
    move-result v0

    .line 469
    if-eqz v0, :cond_1d7

    .line 470
    .line 471
    goto :goto_209

    .line 472
    :cond_1d7
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    :cond_1db
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 477
    .line 478
    .line 479
    move-result v3

    .line 480
    if-eqz v3, :cond_209

    .line 481
    .line 482
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v3

    .line 486
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;

    .line 487
    .line 488
    iget v4, v3, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;->id:I

    .line 489
    .line 490
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/KeepUserStatus;->checks:Ljava/util/LinkedHashMap;

    .line 491
    .line 492
    if-eqz v4, :cond_1db

    .line 493
    .line 494
    const-string v4, "identity"

    .line 495
    .line 496
    invoke-virtual {v3, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    const-string v5, "PASSED"

    .line 501
    .line 502
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    move-result v4

    .line 506
    if-eqz v4, :cond_1db

    .line 507
    .line 508
    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v3

    .line 512
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v3

    .line 516
    if-eqz v3, :cond_1db

    .line 517
    .line 518
    const v9, 0x7f0b0229

    .line 519
    .line 520
    .line 521
    goto :goto_20c

    .line 522
    :cond_209
    :goto_209
    const v9, 0x7f0b0224

    .line 523
    .line 524
    .line 525
    :goto_20c
    new-array v0, v13, [Ljava/lang/Object;

    .line 526
    .line 527
    invoke-static {v9, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    return-object v0

    .line 532
    :cond_213
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    if-eqz v0, :cond_225

    .line 537
    .line 538
    if-ne v12, v6, :cond_225

    .line 539
    .line 540
    const v0, 0x7f0b0659

    .line 541
    .line 542
    .line 543
    new-array v1, v13, [Ljava/lang/Object;

    .line 544
    .line 545
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    return-object v0

    .line 550
    :cond_225
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    .line 551
    .line 552
    .line 553
    move-result v0

    .line 554
    if-eqz v0, :cond_240

    .line 555
    .line 556
    const/4 v9, 0x1

    .line 557
    if-eq v0, v9, :cond_23d

    .line 558
    .line 559
    if-eq v0, v10, :cond_239

    .line 560
    .line 561
    if-ne v0, v8, :cond_235

    .line 562
    .line 563
    :goto_232
    move/from16 v0, v20

    .line 564
    .line 565
    goto :goto_24a

    .line 566
    :cond_235
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$1()V

    .line 567
    .line 568
    .line 569
    return-object p2

    .line 570
    :cond_239
    const v20, 0x7f0b005a

    .line 571
    .line 572
    .line 573
    goto :goto_232

    .line 574
    :cond_23d
    move/from16 v0, v21

    .line 575
    .line 576
    goto :goto_24a

    .line 577
    :cond_240
    if-eqz v19, :cond_246

    .line 578
    .line 579
    const v20, 0x7f0b0679

    .line 580
    .line 581
    .line 582
    goto :goto_232

    .line 583
    :cond_246
    const v20, 0x7f0b0689

    .line 584
    .line 585
    .line 586
    goto :goto_232

    .line 587
    :goto_24a
    new-array v1, v13, [Ljava/lang/Object;

    .line 588
    .line 589
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    return-object v0
.end method

.method public static preAdmissionProbeKey(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 1
    if-nez p2, :cond_4

    .line 2
    .line 3
    const-string p2, ""

    .line 4
    .line 5
    :cond_4
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p0, ":"

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method


# virtual methods
.method public final computeFlashTelemetry(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;JLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 54

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v0, p6

    .line 8
    .line 9
    instance-of v6, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;

    .line 10
    .line 11
    if-eqz v6, :cond_1b

    .line 12
    .line 13
    move-object v6, v0

    .line 14
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;

    .line 15
    .line 16
    iget v7, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->label:I

    .line 17
    .line 18
    const/high16 v8, -0x80000000

    .line 19
    .line 20
    and-int v9, v7, v8

    .line 21
    .line 22
    if-eqz v9, :cond_1b

    .line 23
    .line 24
    sub-int/2addr v7, v8

    .line 25
    iput v7, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->label:I

    .line 26
    .line 27
    goto :goto_20

    .line 28
    :cond_1b
    new-instance v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;

    .line 29
    .line 30
    invoke-direct {v6, v1, v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 31
    .line 32
    .line 33
    :goto_20
    iget-object v0, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v7, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 36
    .line 37
    iget v8, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->label:I

    .line 38
    .line 39
    const-string v9, ""

    .line 40
    .line 41
    const-string v12, "image"

    .line 42
    .line 43
    sget-object v22, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 44
    .line 45
    const/4 v15, 0x1

    .line 46
    const/high16 p6, 0x42c80000    # 100.0f

    .line 47
    .line 48
    const/4 v11, 0x0

    .line 49
    if-eqz v8, :cond_5a

    .line 50
    .line 51
    if-ne v8, v15, :cond_54

    .line 52
    .line 53
    iget v2, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->I$1:I

    .line 54
    .line 55
    iget-wide v3, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->J$2:J

    .line 56
    .line 57
    iget-wide v7, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->J$1:J

    .line 58
    .line 59
    iget-object v5, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$8:Lcom/xuannguyen/cmtoppo/UiText;

    .line 60
    .line 61
    iget-object v15, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$6:Ljava/lang/String;

    .line 62
    .line 63
    iget-object v13, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$4:Lorg/json/JSONObject;

    .line 64
    .line 65
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$2:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 66
    .line 67
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$1:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 68
    .line 69
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object/from16 v23, v9

    .line 73
    .line 74
    move-object/from16 v25, v12

    .line 75
    .line 76
    move-wide/from16 v45, v3

    .line 77
    .line 78
    move v3, v2

    .line 79
    move-object v2, v6

    .line 80
    move-wide v6, v7

    .line 81
    move-wide/from16 v8, v45

    .line 82
    .line 83
    goto/16 :goto_1d7

    .line 84
    .line 85
    :cond_54
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 86
    .line 87
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-object v11

    .line 91
    :cond_5a
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object v8, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->rawStatusJsonText:Ljava/lang/String;

    .line 95
    .line 96
    if-nez v8, :cond_65

    .line 97
    .line 98
    :goto_61
    move-object/from16 v20, v11

    .line 99
    .line 100
    goto/16 :goto_da5

    .line 101
    .line 102
    :cond_65
    :try_start_65
    new-instance v0, Lorg/json/JSONObject;

    .line 103
    .line 104
    invoke-direct {v0, v8}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_6a
    .catchall {:try_start_65 .. :try_end_6a} :catchall_6b

    .line 105
    .line 106
    .line 107
    goto :goto_70

    .line 108
    :catchall_6b
    move-exception v0

    .line 109
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    :goto_70
    instance-of v10, v0, Lkotlin/Result$Failure;

    .line 114
    .line 115
    if-eqz v10, :cond_75

    .line 116
    .line 117
    move-object v0, v11

    .line 118
    :cond_75
    move-object v13, v0

    .line 119
    check-cast v13, Lorg/json/JSONObject;

    .line 120
    .line 121
    if-nez v13, :cond_7b

    .line 122
    .line 123
    goto :goto_61

    .line 124
    :cond_7b
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 125
    .line 126
    iget-boolean v10, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->isFlashScreen:Z

    .line 127
    .line 128
    iget-boolean v15, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->rootBusy:Z

    .line 129
    .line 130
    iget-boolean v11, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->busy:Z

    .line 131
    .line 132
    const-string v14, "phase"

    .line 133
    .line 134
    invoke-virtual {v13, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v14

    .line 138
    invoke-static {v8}, Landroidx/compose/ui/unit/DpKt;->parse(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/CoreEvent;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    if-eqz v11, :cond_10e

    .line 143
    .line 144
    if-nez v15, :cond_10e

    .line 145
    .line 146
    if-nez v10, :cond_10e

    .line 147
    .line 148
    move/from16 v23, v10

    .line 149
    .line 150
    const-string v10, "reading_source"

    .line 151
    .line 152
    invoke-static {v14, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    if-nez v10, :cond_b3

    .line 157
    .line 158
    const-string v10, "hashing"

    .line 159
    .line 160
    invoke-static {v14, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    if-nez v10, :cond_b3

    .line 165
    .line 166
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    const-string v10, "sim_"

    .line 170
    .line 171
    move/from16 v24, v11

    .line 172
    .line 173
    const/4 v11, 0x0

    .line 174
    invoke-static {v14, v10, v11}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 175
    .line 176
    .line 177
    move-result v10

    .line 178
    if-eqz v10, :cond_112

    .line 179
    .line 180
    :cond_b3
    new-instance v13, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;

    .line 181
    .line 182
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    iget v15, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentFlashStep:I

    .line 186
    .line 187
    iget v1, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentProgress:F

    .line 188
    .line 189
    iget-object v4, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentPhaseProgress:Ljava/lang/Float;

    .line 190
    .line 191
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentUeInstallPercent:Ljava/lang/Integer;

    .line 192
    .line 193
    if-eqz v8, :cond_d5

    .line 194
    .line 195
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 200
    .line 201
    .line 202
    move-result v6

    .line 203
    const/4 v11, 0x0

    .line 204
    invoke-virtual {v8, v5, v6, v11}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->displaySummary(ZZZ)Lcom/xuannguyen/cmtoppo/UiText;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    const/16 v6, 0xf

    .line 209
    .line 210
    const/4 v7, 0x0

    .line 211
    :goto_d2
    move-object/from16 v19, v5

    .line 212
    .line 213
    goto :goto_df

    .line 214
    :cond_d5
    const/4 v11, 0x0

    .line 215
    new-instance v5, Lcom/xuannguyen/cmtoppo/UiText;

    .line 216
    .line 217
    const/16 v6, 0xf

    .line 218
    .line 219
    const/4 v7, 0x0

    .line 220
    invoke-direct {v5, v11, v7, v7, v6}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 221
    .line 222
    .line 223
    goto :goto_d2

    .line 224
    :goto_df
    if-eqz v8, :cond_f4

    .line 225
    .line 226
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_ed

    .line 231
    .line 232
    new-instance v0, Lcom/xuannguyen/cmtoppo/UiText;

    .line 233
    .line 234
    invoke-direct {v0, v11, v7, v7, v6}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 235
    .line 236
    .line 237
    goto :goto_f1

    .line 238
    :cond_ed
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->getDetail()Lcom/xuannguyen/cmtoppo/UiText;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    :goto_f1
    move-object/from16 v20, v0

    .line 243
    .line 244
    goto :goto_fa

    .line 245
    :cond_f4
    new-instance v0, Lcom/xuannguyen/cmtoppo/UiText;

    .line 246
    .line 247
    invoke-direct {v0, v11, v7, v7, v6}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 248
    .line 249
    .line 250
    goto :goto_f1

    .line 251
    :goto_fa
    iget-wide v5, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->flashStartedAtMs:J

    .line 252
    .line 253
    const/16 v26, 0x0

    .line 254
    .line 255
    const/16 v21, 0x0

    .line 256
    .line 257
    const/16 v23, 0x0

    .line 258
    .line 259
    move/from16 v16, v1

    .line 260
    .line 261
    move-object/from16 v18, v3

    .line 262
    .line 263
    move-object/from16 v17, v4

    .line 264
    .line 265
    move-wide/from16 v24, v5

    .line 266
    .line 267
    invoke-direct/range {v13 .. v26}, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;-><init>(Ljava/lang/String;IFLjava/lang/Float;Ljava/lang/Integer;Lcom/xuannguyen/cmtoppo/UiText;Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/Long;JZ)V

    .line 268
    .line 269
    .line 270
    return-object v13

    .line 271
    :cond_10e
    move/from16 v23, v10

    .line 272
    .line 273
    move/from16 v24, v11

    .line 274
    .line 275
    :cond_112
    if-nez v15, :cond_120

    .line 276
    .line 277
    if-eqz v23, :cond_120

    .line 278
    .line 279
    iget-boolean v10, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->workerRunning:Z

    .line 280
    .line 281
    if-nez v10, :cond_124

    .line 282
    .line 283
    iget-boolean v10, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->launching:Z

    .line 284
    .line 285
    if-nez v10, :cond_124

    .line 286
    .line 287
    if-nez v24, :cond_124

    .line 288
    .line 289
    :cond_120
    const/16 v20, 0x0

    .line 290
    .line 291
    goto/16 :goto_da5

    .line 292
    .line 293
    :cond_124
    if-eqz v8, :cond_145

    .line 294
    .line 295
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 296
    .line 297
    .line 298
    move-result v10

    .line 299
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 300
    .line 301
    .line 302
    move-result v11

    .line 303
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 304
    .line 305
    .line 306
    move-result v15

    .line 307
    if-eqz v15, :cond_13a

    .line 308
    .line 309
    iget-boolean v15, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->isRfStockRestore:Z

    .line 310
    .line 311
    if-eqz v15, :cond_13a

    .line 312
    .line 313
    const/4 v15, 0x1

    .line 314
    goto :goto_13b

    .line 315
    :cond_13a
    const/4 v15, 0x0

    .line 316
    :goto_13b
    invoke-virtual {v8, v10, v11, v15}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->displaySummary(ZZZ)Lcom/xuannguyen/cmtoppo/UiText;

    .line 317
    .line 318
    .line 319
    move-result-object v10

    .line 320
    const/4 v4, 0x0

    .line 321
    const/16 v11, 0xf

    .line 322
    .line 323
    const/4 v15, 0x0

    .line 324
    :goto_143
    move-object v5, v10

    .line 325
    goto :goto_14f

    .line 326
    :cond_145
    new-instance v10, Lcom/xuannguyen/cmtoppo/UiText;

    .line 327
    .line 328
    const/4 v4, 0x0

    .line 329
    const/16 v11, 0xf

    .line 330
    .line 331
    const/4 v15, 0x0

    .line 332
    invoke-direct {v10, v15, v4, v4, v11}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 333
    .line 334
    .line 335
    goto :goto_143

    .line 336
    :goto_14f
    if-eqz v8, :cond_162

    .line 337
    .line 338
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 339
    .line 340
    .line 341
    move-result v10

    .line 342
    if-eqz v10, :cond_15d

    .line 343
    .line 344
    new-instance v10, Lcom/xuannguyen/cmtoppo/UiText;

    .line 345
    .line 346
    invoke-direct {v10, v15, v4, v4, v11}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 347
    .line 348
    .line 349
    goto :goto_167

    .line 350
    :cond_15d
    invoke-virtual {v8}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->getDetail()Lcom/xuannguyen/cmtoppo/UiText;

    .line 351
    .line 352
    .line 353
    move-result-object v10

    .line 354
    goto :goto_167

    .line 355
    :cond_162
    new-instance v10, Lcom/xuannguyen/cmtoppo/UiText;

    .line 356
    .line 357
    invoke-direct {v10, v15, v4, v4, v11}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 358
    .line 359
    .line 360
    :goto_167
    iget v4, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentFlashStep:I

    .line 361
    .line 362
    const-string v11, "bytes"

    .line 363
    .line 364
    move-object v15, v10

    .line 365
    invoke-virtual {v13, v11}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    .line 366
    .line 367
    .line 368
    move-result-wide v10

    .line 369
    move-object/from16 v35, v15

    .line 370
    .line 371
    const-string v15, "total"

    .line 372
    .line 373
    move-object/from16 v24, v8

    .line 374
    .line 375
    move-object/from16 v23, v9

    .line 376
    .line 377
    const-wide/16 v8, 0x1

    .line 378
    .line 379
    invoke-virtual {v13, v15, v8, v9}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 380
    .line 381
    .line 382
    move-result-wide v25

    .line 383
    cmp-long v15, v25, v8

    .line 384
    .line 385
    if-gez v15, :cond_183

    .line 386
    .line 387
    goto :goto_185

    .line 388
    :cond_183
    move-wide/from16 v8, v25

    .line 389
    .line 390
    :goto_185
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 391
    .line 392
    .line 393
    move-result v15

    .line 394
    if-eqz v15, :cond_299

    .line 395
    .line 396
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 397
    .line 398
    .line 399
    invoke-static {v4, v14}, Lkotlin/UnsignedKt;->engineStep(ILjava/lang/String;)I

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    iget-boolean v4, v3, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->cmtopus:Z

    .line 404
    .line 405
    if-eqz v4, :cond_1e0

    .line 406
    .line 407
    const-string v4, "engine_verifying"

    .line 408
    .line 409
    const-string v15, "engine_installing"

    .line 410
    .line 411
    filled-new-array {v4, v15}, [Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v4

    .line 415
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 416
    .line 417
    .line 418
    move-result-object v4

    .line 419
    invoke-interface {v4, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    if-eqz v4, :cond_1e0

    .line 424
    .line 425
    sget-object v4, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 426
    .line 427
    sget-object v4, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 428
    .line 429
    new-instance v15, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 430
    .line 431
    move-object/from16 v19, v7

    .line 432
    .line 433
    move-object/from16 v25, v12

    .line 434
    .line 435
    const/4 v7, 0x0

    .line 436
    const/4 v12, 0x1

    .line 437
    invoke-direct {v15, v1, v7, v12}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 438
    .line 439
    .line 440
    iput-object v2, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$1:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 441
    .line 442
    iput-object v3, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$2:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 443
    .line 444
    iput-object v13, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$4:Lorg/json/JSONObject;

    .line 445
    .line 446
    iput-object v14, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$6:Ljava/lang/String;

    .line 447
    .line 448
    iput-object v5, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->L$8:Lcom/xuannguyen/cmtoppo/UiText;

    .line 449
    .line 450
    iput-wide v10, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->J$1:J

    .line 451
    .line 452
    iput-wide v8, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->J$2:J

    .line 453
    .line 454
    iput v0, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->I$1:I

    .line 455
    .line 456
    iput v12, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->label:I

    .line 457
    .line 458
    invoke-static {v4, v15, v6}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v4

    .line 462
    move-object/from16 v6, v19

    .line 463
    .line 464
    if-ne v4, v6, :cond_1d2

    .line 465
    .line 466
    return-object v6

    .line 467
    :cond_1d2
    move-wide v6, v10

    .line 468
    move-object v15, v14

    .line 469
    move-object v10, v3

    .line 470
    move v3, v0

    .line 471
    move-object v0, v4

    .line 472
    :goto_1d7
    check-cast v0, Lorg/json/JSONObject;

    .line 473
    .line 474
    move-object v14, v15

    .line 475
    move v15, v3

    .line 476
    :goto_1db
    move-object/from16 v19, v5

    .line 477
    .line 478
    move-object/from16 v12, v25

    .line 479
    .line 480
    goto :goto_1e7

    .line 481
    :cond_1e0
    move-object/from16 v25, v12

    .line 482
    .line 483
    move v15, v0

    .line 484
    move-wide v6, v10

    .line 485
    const/4 v0, 0x0

    .line 486
    move-object v10, v3

    .line 487
    goto :goto_1db

    .line 488
    :goto_1e7
    invoke-virtual {v13, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    const-string v4, "FINALIZING"

    .line 493
    .line 494
    const-string v5, "UPDATED_NEED_REBOOT"

    .line 495
    .line 496
    const-string v11, "DOWNLOADING"

    .line 497
    .line 498
    const-string v12, "VERIFYING"

    .line 499
    .line 500
    filled-new-array {v11, v12, v4, v5}, [Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v4

    .line 504
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 505
    .line 506
    .line 507
    move-result-object v4

    .line 508
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v4

    .line 512
    if-eqz v4, :cond_202

    .line 513
    .line 514
    goto :goto_203

    .line 515
    :cond_202
    const/4 v3, 0x0

    .line 516
    :goto_203
    if-eqz v0, :cond_217

    .line 517
    .line 518
    const-string v4, "status"

    .line 519
    .line 520
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    if-eqz v4, :cond_217

    .line 525
    .line 526
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 527
    .line 528
    .line 529
    move-result v5

    .line 530
    if-nez v5, :cond_214

    .line 531
    .line 532
    goto :goto_215

    .line 533
    :cond_214
    const/4 v4, 0x0

    .line 534
    :goto_215
    if-nez v4, :cond_218

    .line 535
    .line 536
    :cond_217
    move-object v4, v3

    .line 537
    :cond_218
    if-eqz v0, :cond_231

    .line 538
    .line 539
    const-string v5, "progress"

    .line 540
    .line 541
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 542
    .line 543
    .line 544
    move-result v11

    .line 545
    if-nez v11, :cond_223

    .line 546
    .line 547
    goto :goto_224

    .line 548
    :cond_223
    const/4 v0, 0x0

    .line 549
    :goto_224
    if-eqz v0, :cond_231

    .line 550
    .line 551
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;)D

    .line 552
    .line 553
    .line 554
    move-result-wide v5

    .line 555
    double-to-float v0, v5

    .line 556
    new-instance v3, Ljava/lang/Float;

    .line 557
    .line 558
    invoke-direct {v3, v0}, Ljava/lang/Float;-><init>(F)V

    .line 559
    .line 560
    .line 561
    goto :goto_24b

    .line 562
    :cond_231
    if-eqz v3, :cond_24a

    .line 563
    .line 564
    const-wide/16 v11, 0x3e8

    .line 565
    .line 566
    cmp-long v0, v8, v11

    .line 567
    .line 568
    if-nez v0, :cond_24a

    .line 569
    .line 570
    long-to-float v0, v6

    .line 571
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 572
    .line 573
    div-float/2addr v0, v3

    .line 574
    const/4 v3, 0x0

    .line 575
    const/high16 v5, 0x3f800000    # 1.0f

    .line 576
    .line 577
    invoke-static {v0, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 578
    .line 579
    .line 580
    move-result v0

    .line 581
    new-instance v3, Ljava/lang/Float;

    .line 582
    .line 583
    invoke-direct {v3, v0}, Ljava/lang/Float;-><init>(F)V

    .line 584
    .line 585
    .line 586
    goto :goto_24b

    .line 587
    :cond_24a
    const/4 v3, 0x0

    .line 588
    :goto_24b
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/UeEngineProgress;->STATUS_LINE:Lkotlin/text/Regex;

    .line 589
    .line 590
    iget-object v0, v10, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentUeInstallPercent:Ljava/lang/Integer;

    .line 591
    .line 592
    if-eqz v0, :cond_256

    .line 593
    .line 594
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 595
    .line 596
    .line 597
    move-result v0

    .line 598
    goto :goto_257

    .line 599
    :cond_256
    const/4 v0, 0x0

    .line 600
    :goto_257
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 601
    .line 602
    .line 603
    invoke-static {v0, v14, v4, v3}, Lcom/xuannguyen/cmtoppo/core/UeEngineProgress;->overallPercent(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Float;)I

    .line 604
    .line 605
    .line 606
    move-result v0

    .line 607
    int-to-float v3, v0

    .line 608
    div-float v3, v3, p6

    .line 609
    .line 610
    const/4 v4, 0x0

    .line 611
    const/high16 v5, 0x3f800000    # 1.0f

    .line 612
    .line 613
    invoke-static {v3, v4, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 614
    .line 615
    .line 616
    move-result v3

    .line 617
    move-object/from16 v6, v23

    .line 618
    .line 619
    iput-object v6, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->timingWorker:Ljava/lang/String;

    .line 620
    .line 621
    const/4 v7, 0x0

    .line 622
    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->flashTiming:Lcom/xuannguyen/cmtoppo/core/FlashTiming;

    .line 623
    .line 624
    new-instance v13, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;

    .line 625
    .line 626
    new-instance v1, Ljava/lang/Float;

    .line 627
    .line 628
    invoke-direct {v1, v3}, Ljava/lang/Float;-><init>(F)V

    .line 629
    .line 630
    .line 631
    new-instance v4, Ljava/lang/Integer;

    .line 632
    .line 633
    invoke-direct {v4, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 634
    .line 635
    .line 636
    new-instance v0, Lcom/xuannguyen/cmtoppo/UiText;

    .line 637
    .line 638
    const/4 v5, 0x0

    .line 639
    const/16 v11, 0xf

    .line 640
    .line 641
    invoke-direct {v0, v5, v7, v7, v11}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 642
    .line 643
    .line 644
    iget-wide v5, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->flashStartedAtMs:J

    .line 645
    .line 646
    const/16 v26, 0x1

    .line 647
    .line 648
    const/16 v21, 0x0

    .line 649
    .line 650
    const/16 v23, 0x0

    .line 651
    .line 652
    move-object/from16 v20, v0

    .line 653
    .line 654
    move-object/from16 v17, v1

    .line 655
    .line 656
    move/from16 v16, v3

    .line 657
    .line 658
    move-object/from16 v18, v4

    .line 659
    .line 660
    move-wide/from16 v24, v5

    .line 661
    .line 662
    invoke-direct/range {v13 .. v26}, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;-><init>(Ljava/lang/String;IFLjava/lang/Float;Ljava/lang/Integer;Lcom/xuannguyen/cmtoppo/UiText;Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/Long;JZ)V

    .line 663
    .line 664
    .line 665
    return-object v13

    .line 666
    :cond_299
    move-object/from16 v6, v23

    .line 667
    .line 668
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 669
    .line 670
    .line 671
    move-result v7

    .line 672
    const-string v15, "wipe_scheduled"

    .line 673
    .line 674
    const v25, 0x3ecccccd    # 0.4f

    .line 675
    .line 676
    .line 677
    const v26, 0x3ee66666    # 0.45f

    .line 678
    .line 679
    .line 680
    const/high16 v37, 0x3f400000    # 0.75f

    .line 681
    .line 682
    move-object/from16 v29, v5

    .line 683
    .line 684
    const/16 v27, 0x4

    .line 685
    .line 686
    const-string v5, "vivo_nv_backup"

    .line 687
    .line 688
    move/from16 v28, v7

    .line 689
    .line 690
    const-string v7, "checking_source"

    .line 691
    .line 692
    move/from16 v39, v4

    .line 693
    .line 694
    const-string v4, "preflight_complete"

    .line 695
    .line 696
    move-object/from16 v40, v0

    .line 697
    .line 698
    const-string v0, "session_ready"

    .line 699
    .line 700
    const-string v2, "vivo_done"

    .line 701
    .line 702
    const-string v1, "vivo_nv_backup_verified"

    .line 703
    .line 704
    move-object/from16 v30, v6

    .line 705
    .line 706
    const-string v6, "ready_to_reboot"

    .line 707
    .line 708
    if-eqz v28, :cond_3b5

    .line 709
    .line 710
    const-string v3, "vivo_rf_upgrade_at"

    .line 711
    .line 712
    move-object/from16 v28, v15

    .line 713
    .line 714
    const-string v15, "vivo_rf_upgrade_done"

    .line 715
    .line 716
    move-object/from16 v31, v12

    .line 717
    .line 718
    const-string v12, "vivo_rf_autotune_stage"

    .line 719
    .line 720
    if-eqz v14, :cond_328

    .line 721
    .line 722
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 723
    .line 724
    .line 725
    move-result v32

    .line 726
    sparse-switch v32, :sswitch_data_da6

    .line 727
    .line 728
    .line 729
    goto :goto_328

    .line 730
    :sswitch_2d9
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 731
    .line 732
    .line 733
    move-result v32

    .line 734
    if-nez v32, :cond_325

    .line 735
    .line 736
    goto :goto_328

    .line 737
    :sswitch_2e0
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    move-result v32

    .line 741
    if-nez v32, :cond_31b

    .line 742
    .line 743
    goto :goto_328

    .line 744
    :sswitch_2e7
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 745
    .line 746
    .line 747
    move-result v32

    .line 748
    if-nez v32, :cond_311

    .line 749
    .line 750
    goto :goto_328

    .line 751
    :sswitch_2ee
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 752
    .line 753
    .line 754
    move-result v32

    .line 755
    if-nez v32, :cond_311

    .line 756
    .line 757
    goto :goto_328

    .line 758
    :sswitch_2f5
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 759
    .line 760
    .line 761
    move-result v32

    .line 762
    if-nez v32, :cond_31b

    .line 763
    .line 764
    goto :goto_328

    .line 765
    :sswitch_2fc
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 766
    .line 767
    .line 768
    move-result v32

    .line 769
    if-nez v32, :cond_31b

    .line 770
    .line 771
    goto :goto_328

    .line 772
    :sswitch_303
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 773
    .line 774
    .line 775
    move-result v32

    .line 776
    if-eqz v32, :cond_328

    .line 777
    .line 778
    goto :goto_31b

    .line 779
    :sswitch_30a
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 780
    .line 781
    .line 782
    move-result v32

    .line 783
    if-nez v32, :cond_311

    .line 784
    .line 785
    goto :goto_328

    .line 786
    :cond_311
    move/from16 v32, v27

    .line 787
    .line 788
    goto :goto_32a

    .line 789
    :sswitch_314
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v32

    .line 793
    if-nez v32, :cond_31b

    .line 794
    .line 795
    goto :goto_328

    .line 796
    :cond_31b
    :goto_31b
    const/16 v32, 0x1

    .line 797
    .line 798
    goto :goto_32a

    .line 799
    :sswitch_31e
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 800
    .line 801
    .line 802
    move-result v32

    .line 803
    if-nez v32, :cond_325

    .line 804
    .line 805
    goto :goto_328

    .line 806
    :cond_325
    const/16 v32, 0x2

    .line 807
    .line 808
    goto :goto_32a

    .line 809
    :cond_328
    :goto_328
    move/from16 v32, v39

    .line 810
    .line 811
    :goto_32a
    if-eqz v14, :cond_397

    .line 812
    .line 813
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 814
    .line 815
    .line 816
    move-result v33

    .line 817
    sparse-switch v33, :sswitch_data_dd0

    .line 818
    .line 819
    .line 820
    goto/16 :goto_397

    .line 821
    .line 822
    :sswitch_335
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 823
    .line 824
    .line 825
    move-result v0

    .line 826
    if-nez v0, :cond_33d

    .line 827
    .line 828
    goto/16 :goto_397

    .line 829
    .line 830
    :cond_33d
    long-to-float v0, v10

    .line 831
    long-to-float v1, v8

    .line 832
    div-float/2addr v0, v1

    .line 833
    const/4 v3, 0x0

    .line 834
    const/high16 v5, 0x3f800000    # 1.0f

    .line 835
    .line 836
    invoke-static {v0, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 837
    .line 838
    .line 839
    move-result v0

    .line 840
    mul-float v0, v0, v26

    .line 841
    .line 842
    add-float v0, v0, v26

    .line 843
    .line 844
    goto :goto_3a1

    .line 845
    :sswitch_34c
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 846
    .line 847
    .line 848
    move-result v0

    .line 849
    if-nez v0, :cond_38a

    .line 850
    .line 851
    goto :goto_397

    .line 852
    :sswitch_353
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 853
    .line 854
    .line 855
    move-result v0

    .line 856
    if-nez v0, :cond_380

    .line 857
    .line 858
    goto :goto_397

    .line 859
    :sswitch_35a
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 860
    .line 861
    .line 862
    move-result v0

    .line 863
    if-nez v0, :cond_380

    .line 864
    .line 865
    goto :goto_397

    .line 866
    :sswitch_361
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    move-result v0

    .line 870
    if-nez v0, :cond_375

    .line 871
    .line 872
    goto :goto_397

    .line 873
    :sswitch_368
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 874
    .line 875
    .line 876
    move-result v0

    .line 877
    if-nez v0, :cond_375

    .line 878
    .line 879
    goto :goto_397

    .line 880
    :sswitch_36f
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 881
    .line 882
    .line 883
    move-result v0

    .line 884
    if-eqz v0, :cond_397

    .line 885
    .line 886
    :cond_375
    const v0, 0x3e4ccccd    # 0.2f

    .line 887
    .line 888
    .line 889
    goto :goto_3a1

    .line 890
    :sswitch_379
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 891
    .line 892
    .line 893
    move-result v0

    .line 894
    if-nez v0, :cond_380

    .line 895
    .line 896
    goto :goto_397

    .line 897
    :cond_380
    const/high16 v0, 0x3f800000    # 1.0f

    .line 898
    .line 899
    goto :goto_3a1

    .line 900
    :sswitch_383
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 901
    .line 902
    .line 903
    move-result v0

    .line 904
    if-nez v0, :cond_38a

    .line 905
    .line 906
    goto :goto_397

    .line 907
    :cond_38a
    move/from16 v0, v25

    .line 908
    .line 909
    goto :goto_3a1

    .line 910
    :sswitch_38d
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 911
    .line 912
    .line 913
    move-result v0

    .line 914
    if-nez v0, :cond_394

    .line 915
    .line 916
    goto :goto_397

    .line 917
    :cond_394
    move/from16 v0, v37

    .line 918
    .line 919
    goto :goto_3a1

    .line 920
    :cond_397
    :goto_397
    long-to-float v0, v10

    .line 921
    long-to-float v1, v8

    .line 922
    div-float/2addr v0, v1

    .line 923
    const/4 v3, 0x0

    .line 924
    const/high16 v5, 0x3f800000    # 1.0f

    .line 925
    .line 926
    invoke-static {v0, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 927
    .line 928
    .line 929
    move-result v0

    .line 930
    :goto_3a1
    invoke-static/range {v32 .. v32}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    .line 931
    .line 932
    .line 933
    move-result-object v1

    .line 934
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    .line 935
    .line 936
    .line 937
    move-result-object v0

    .line 938
    invoke-static {v1, v0}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 939
    .line 940
    .line 941
    move-result-object v0

    .line 942
    move-object/from16 v34, v13

    .line 943
    .line 944
    move-object/from16 v3, v28

    .line 945
    .line 946
    move-wide v12, v8

    .line 947
    move-wide v8, v10

    .line 948
    goto/16 :goto_82c

    .line 949
    .line 950
    :cond_3b5
    move-object/from16 v31, v12

    .line 951
    .line 952
    move-object/from16 v28, v15

    .line 953
    .line 954
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    .line 955
    .line 956
    .line 957
    move-result v3

    .line 958
    if-eqz v3, :cond_50a

    .line 959
    .line 960
    const-string v3, "vivo_sm31_md1_wait"

    .line 961
    .line 962
    const-string v12, "vivo_sm31_backup"

    .line 963
    .line 964
    const-string v15, "vivo_sm31_purge"

    .line 965
    .line 966
    move-object/from16 v34, v13

    .line 967
    .line 968
    const-string v13, "vivo_sm31_restore"

    .line 969
    .line 970
    move-wide/from16 v41, v8

    .line 971
    .line 972
    const-string v8, "vivo_sm31_discover"

    .line 973
    .line 974
    const-string v9, "vivo_sm31_done"

    .line 975
    .line 976
    move-wide/from16 v43, v10

    .line 977
    .line 978
    const-string v10, "vivo_sm31_mint"

    .line 979
    .line 980
    if-eqz v14, :cond_44c

    .line 981
    .line 982
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 983
    .line 984
    .line 985
    move-result v11

    .line 986
    sparse-switch v11, :sswitch_data_dfa

    .line 987
    .line 988
    .line 989
    goto/16 :goto_44c

    .line 990
    .line 991
    :sswitch_3de
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 992
    .line 993
    .line 994
    move-result v11

    .line 995
    if-nez v11, :cond_3fd

    .line 996
    .line 997
    goto/16 :goto_44c

    .line 998
    .line 999
    :sswitch_3e6
    invoke-virtual {v14, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1000
    .line 1001
    .line 1002
    move-result v11

    .line 1003
    if-nez v11, :cond_414

    .line 1004
    .line 1005
    goto/16 :goto_44c

    .line 1006
    .line 1007
    :sswitch_3ee
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1008
    .line 1009
    .line 1010
    move-result v11

    .line 1011
    if-nez v11, :cond_3fd

    .line 1012
    .line 1013
    goto/16 :goto_44c

    .line 1014
    .line 1015
    :sswitch_3f6
    invoke-virtual {v14, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1016
    .line 1017
    .line 1018
    move-result v11

    .line 1019
    if-nez v11, :cond_3fd

    .line 1020
    .line 1021
    goto :goto_44c

    .line 1022
    :cond_3fd
    const/4 v11, 0x2

    .line 1023
    goto :goto_44e

    .line 1024
    :sswitch_3ff
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1025
    .line 1026
    .line 1027
    move-result v11

    .line 1028
    if-nez v11, :cond_441

    .line 1029
    .line 1030
    goto :goto_44c

    .line 1031
    :sswitch_406
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1032
    .line 1033
    .line 1034
    move-result v11

    .line 1035
    if-nez v11, :cond_414

    .line 1036
    .line 1037
    goto :goto_44c

    .line 1038
    :sswitch_40d
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1039
    .line 1040
    .line 1041
    move-result v11

    .line 1042
    if-nez v11, :cond_414

    .line 1043
    .line 1044
    goto :goto_44c

    .line 1045
    :cond_414
    move/from16 v11, v27

    .line 1046
    .line 1047
    goto :goto_44e

    .line 1048
    :sswitch_417
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1049
    .line 1050
    .line 1051
    move-result v11

    .line 1052
    if-nez v11, :cond_441

    .line 1053
    .line 1054
    goto :goto_44c

    .line 1055
    :sswitch_41e
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1056
    .line 1057
    .line 1058
    move-result v11

    .line 1059
    if-nez v11, :cond_441

    .line 1060
    .line 1061
    goto :goto_44c

    .line 1062
    :sswitch_425
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1063
    .line 1064
    .line 1065
    move-result v11

    .line 1066
    if-nez v11, :cond_441

    .line 1067
    .line 1068
    goto :goto_44c

    .line 1069
    :sswitch_42c
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1070
    .line 1071
    .line 1072
    move-result v11

    .line 1073
    if-nez v11, :cond_44a

    .line 1074
    .line 1075
    goto :goto_44c

    .line 1076
    :sswitch_433
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1077
    .line 1078
    .line 1079
    move-result v11

    .line 1080
    if-nez v11, :cond_441

    .line 1081
    .line 1082
    goto :goto_44c

    .line 1083
    :sswitch_43a
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1084
    .line 1085
    .line 1086
    move-result v11

    .line 1087
    if-nez v11, :cond_441

    .line 1088
    .line 1089
    goto :goto_44c

    .line 1090
    :cond_441
    const/4 v11, 0x1

    .line 1091
    goto :goto_44e

    .line 1092
    :sswitch_443
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1093
    .line 1094
    .line 1095
    move-result v11

    .line 1096
    if-nez v11, :cond_44a

    .line 1097
    .line 1098
    goto :goto_44c

    .line 1099
    :cond_44a
    const/4 v11, 0x3

    .line 1100
    goto :goto_44e

    .line 1101
    :cond_44c
    :goto_44c
    move/from16 v11, v39

    .line 1102
    .line 1103
    :goto_44e
    if-eqz v14, :cond_457

    .line 1104
    .line 1105
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 1106
    .line 1107
    .line 1108
    move-result v23

    .line 1109
    sparse-switch v23, :sswitch_data_e34

    .line 1110
    .line 1111
    .line 1112
    :cond_457
    :goto_457
    move-wide/from16 v8, v43

    .line 1113
    .line 1114
    goto/16 :goto_4ee

    .line 1115
    .line 1116
    :sswitch_45b
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1117
    .line 1118
    .line 1119
    move-result v0

    .line 1120
    if-nez v0, :cond_462

    .line 1121
    .line 1122
    goto :goto_457

    .line 1123
    :cond_462
    const v0, 0x3f19999a    # 0.6f

    .line 1124
    .line 1125
    .line 1126
    :goto_465
    move-wide/from16 v12, v41

    .line 1127
    .line 1128
    move-wide/from16 v8, v43

    .line 1129
    .line 1130
    goto/16 :goto_4fa

    .line 1131
    .line 1132
    :sswitch_46b
    invoke-virtual {v14, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1133
    .line 1134
    .line 1135
    move-result v0

    .line 1136
    if-nez v0, :cond_49b

    .line 1137
    .line 1138
    goto :goto_457

    .line 1139
    :sswitch_472
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1140
    .line 1141
    .line 1142
    move-result v0

    .line 1143
    if-nez v0, :cond_479

    .line 1144
    .line 1145
    goto :goto_457

    .line 1146
    :cond_479
    move/from16 v0, v26

    .line 1147
    .line 1148
    goto :goto_465

    .line 1149
    :sswitch_47c
    invoke-virtual {v14, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1150
    .line 1151
    .line 1152
    move-result v0

    .line 1153
    if-nez v0, :cond_483

    .line 1154
    .line 1155
    goto :goto_457

    .line 1156
    :cond_483
    move/from16 v0, v37

    .line 1157
    .line 1158
    goto :goto_465

    .line 1159
    :sswitch_486
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1160
    .line 1161
    .line 1162
    move-result v0

    .line 1163
    if-nez v0, :cond_4d9

    .line 1164
    .line 1165
    goto :goto_457

    .line 1166
    :sswitch_48d
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1167
    .line 1168
    .line 1169
    move-result v0

    .line 1170
    if-nez v0, :cond_49b

    .line 1171
    .line 1172
    goto :goto_457

    .line 1173
    :sswitch_494
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1174
    .line 1175
    .line 1176
    move-result v0

    .line 1177
    if-nez v0, :cond_49b

    .line 1178
    .line 1179
    goto :goto_457

    .line 1180
    :cond_49b
    move-wide/from16 v12, v41

    .line 1181
    .line 1182
    move-wide/from16 v8, v43

    .line 1183
    .line 1184
    const/high16 v0, 0x3f800000    # 1.0f

    .line 1185
    .line 1186
    goto :goto_4fa

    .line 1187
    :sswitch_4a2
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1188
    .line 1189
    .line 1190
    move-result v0

    .line 1191
    if-nez v0, :cond_4b7

    .line 1192
    .line 1193
    goto :goto_457

    .line 1194
    :sswitch_4a9
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1195
    .line 1196
    .line 1197
    move-result v0

    .line 1198
    if-nez v0, :cond_4b7

    .line 1199
    .line 1200
    goto :goto_457

    .line 1201
    :sswitch_4b0
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1202
    .line 1203
    .line 1204
    move-result v0

    .line 1205
    if-nez v0, :cond_4b7

    .line 1206
    .line 1207
    goto :goto_457

    .line 1208
    :cond_4b7
    move-wide/from16 v12, v41

    .line 1209
    .line 1210
    move-wide/from16 v8, v43

    .line 1211
    .line 1212
    const v0, 0x3e19999a    # 0.15f

    .line 1213
    .line 1214
    .line 1215
    goto :goto_4fa

    .line 1216
    :sswitch_4bf
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1217
    .line 1218
    .line 1219
    move-result v0

    .line 1220
    if-nez v0, :cond_4c6

    .line 1221
    .line 1222
    goto :goto_457

    .line 1223
    :cond_4c6
    const v0, 0x3f733333    # 0.95f

    .line 1224
    .line 1225
    .line 1226
    goto :goto_465

    .line 1227
    :sswitch_4ca
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1228
    .line 1229
    .line 1230
    move-result v0

    .line 1231
    if-nez v0, :cond_4d9

    .line 1232
    .line 1233
    goto :goto_457

    .line 1234
    :sswitch_4d1
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1235
    .line 1236
    .line 1237
    move-result v0

    .line 1238
    if-nez v0, :cond_4d9

    .line 1239
    .line 1240
    goto/16 :goto_457

    .line 1241
    .line 1242
    :cond_4d9
    move-wide/from16 v12, v41

    .line 1243
    .line 1244
    move-wide/from16 v8, v43

    .line 1245
    .line 1246
    const v0, 0x3e99999a    # 0.3f

    .line 1247
    .line 1248
    .line 1249
    goto :goto_4fa

    .line 1250
    :sswitch_4e1
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1251
    .line 1252
    .line 1253
    move-result v0

    .line 1254
    if-nez v0, :cond_4e9

    .line 1255
    .line 1256
    goto/16 :goto_457

    .line 1257
    .line 1258
    :cond_4e9
    const v0, 0x3f59999a    # 0.85f

    .line 1259
    .line 1260
    .line 1261
    goto/16 :goto_465

    .line 1262
    .line 1263
    :goto_4ee
    long-to-float v0, v8

    .line 1264
    move-wide/from16 v12, v41

    .line 1265
    .line 1266
    long-to-float v1, v12

    .line 1267
    div-float/2addr v0, v1

    .line 1268
    const/4 v3, 0x0

    .line 1269
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1270
    .line 1271
    invoke-static {v0, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 1272
    .line 1273
    .line 1274
    move-result v0

    .line 1275
    :goto_4fa
    invoke-static {v11}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v1

    .line 1279
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    .line 1280
    .line 1281
    .line 1282
    move-result-object v0

    .line 1283
    invoke-static {v1, v0}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v0

    .line 1287
    :goto_506
    move-object/from16 v3, v28

    .line 1288
    .line 1289
    goto/16 :goto_82c

    .line 1290
    .line 1291
    :cond_50a
    move-object/from16 v34, v13

    .line 1292
    .line 1293
    move-wide v12, v8

    .line 1294
    move-wide v8, v10

    .line 1295
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoPreloadStage2()Z

    .line 1296
    .line 1297
    .line 1298
    move-result v3

    .line 1299
    if-eqz v3, :cond_5d6

    .line 1300
    .line 1301
    const-string v3, "vivo_preload_stage2"

    .line 1302
    .line 1303
    const-string v10, "vivo_preload_stage2_done"

    .line 1304
    .line 1305
    if-eqz v14, :cond_568

    .line 1306
    .line 1307
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 1308
    .line 1309
    .line 1310
    move-result v11

    .line 1311
    sparse-switch v11, :sswitch_data_e6e

    .line 1312
    .line 1313
    .line 1314
    goto :goto_568

    .line 1315
    :sswitch_522
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1316
    .line 1317
    .line 1318
    move-result v11

    .line 1319
    if-nez v11, :cond_566

    .line 1320
    .line 1321
    goto :goto_568

    .line 1322
    :sswitch_529
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1323
    .line 1324
    .line 1325
    move-result v11

    .line 1326
    if-nez v11, :cond_553

    .line 1327
    .line 1328
    goto :goto_568

    .line 1329
    :sswitch_530
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1330
    .line 1331
    .line 1332
    move-result v11

    .line 1333
    if-nez v11, :cond_553

    .line 1334
    .line 1335
    goto :goto_568

    .line 1336
    :sswitch_537
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1337
    .line 1338
    .line 1339
    move-result v11

    .line 1340
    if-nez v11, :cond_566

    .line 1341
    .line 1342
    goto :goto_568

    .line 1343
    :sswitch_53e
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1344
    .line 1345
    .line 1346
    move-result v11

    .line 1347
    if-nez v11, :cond_566

    .line 1348
    .line 1349
    goto :goto_568

    .line 1350
    :sswitch_545
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1351
    .line 1352
    .line 1353
    move-result v11

    .line 1354
    if-nez v11, :cond_566

    .line 1355
    .line 1356
    goto :goto_568

    .line 1357
    :sswitch_54c
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1358
    .line 1359
    .line 1360
    move-result v11

    .line 1361
    if-nez v11, :cond_553

    .line 1362
    .line 1363
    goto :goto_568

    .line 1364
    :cond_553
    move/from16 v11, v27

    .line 1365
    .line 1366
    goto :goto_56a

    .line 1367
    :sswitch_556
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1368
    .line 1369
    .line 1370
    move-result v11

    .line 1371
    if-nez v11, :cond_55d

    .line 1372
    .line 1373
    goto :goto_568

    .line 1374
    :cond_55d
    const/4 v11, 0x2

    .line 1375
    goto :goto_56a

    .line 1376
    :sswitch_55f
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1377
    .line 1378
    .line 1379
    move-result v11

    .line 1380
    if-nez v11, :cond_566

    .line 1381
    .line 1382
    goto :goto_568

    .line 1383
    :cond_566
    const/4 v11, 0x1

    .line 1384
    goto :goto_56a

    .line 1385
    :cond_568
    :goto_568
    move/from16 v11, v39

    .line 1386
    .line 1387
    :goto_56a
    if-eqz v14, :cond_5bc

    .line 1388
    .line 1389
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 1390
    .line 1391
    .line 1392
    move-result v15

    .line 1393
    sparse-switch v15, :sswitch_data_e94

    .line 1394
    .line 1395
    .line 1396
    goto :goto_5bc

    .line 1397
    :sswitch_574
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1398
    .line 1399
    .line 1400
    move-result v0

    .line 1401
    if-nez v0, :cond_5c8

    .line 1402
    .line 1403
    goto :goto_5bc

    .line 1404
    :sswitch_57b
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1405
    .line 1406
    .line 1407
    move-result v0

    .line 1408
    if-nez v0, :cond_5a9

    .line 1409
    .line 1410
    goto :goto_5bc

    .line 1411
    :sswitch_582
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1412
    .line 1413
    .line 1414
    move-result v0

    .line 1415
    if-nez v0, :cond_5a9

    .line 1416
    .line 1417
    goto :goto_5bc

    .line 1418
    :sswitch_589
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1419
    .line 1420
    .line 1421
    move-result v0

    .line 1422
    if-nez v0, :cond_59e

    .line 1423
    .line 1424
    goto :goto_5bc

    .line 1425
    :sswitch_590
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1426
    .line 1427
    .line 1428
    move-result v0

    .line 1429
    if-nez v0, :cond_59e

    .line 1430
    .line 1431
    goto :goto_5bc

    .line 1432
    :sswitch_597
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1433
    .line 1434
    .line 1435
    move-result v0

    .line 1436
    if-nez v0, :cond_59e

    .line 1437
    .line 1438
    goto :goto_5bc

    .line 1439
    :cond_59e
    const v25, 0x3e4ccccd    # 0.2f

    .line 1440
    .line 1441
    .line 1442
    goto :goto_5c8

    .line 1443
    :sswitch_5a2
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1444
    .line 1445
    .line 1446
    move-result v0

    .line 1447
    if-nez v0, :cond_5a9

    .line 1448
    .line 1449
    goto :goto_5bc

    .line 1450
    :cond_5a9
    const/high16 v25, 0x3f800000    # 1.0f

    .line 1451
    .line 1452
    goto :goto_5c8

    .line 1453
    :sswitch_5ac
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1454
    .line 1455
    .line 1456
    move-result v0

    .line 1457
    if-nez v0, :cond_5b3

    .line 1458
    .line 1459
    goto :goto_5bc

    .line 1460
    :cond_5b3
    move/from16 v25, v37

    .line 1461
    .line 1462
    goto :goto_5c8

    .line 1463
    :sswitch_5b6
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1464
    .line 1465
    .line 1466
    move-result v0

    .line 1467
    if-nez v0, :cond_5c8

    .line 1468
    .line 1469
    :cond_5bc
    :goto_5bc
    long-to-float v0, v8

    .line 1470
    long-to-float v1, v12

    .line 1471
    div-float/2addr v0, v1

    .line 1472
    const/4 v3, 0x0

    .line 1473
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1474
    .line 1475
    invoke-static {v0, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 1476
    .line 1477
    .line 1478
    move-result v0

    .line 1479
    move/from16 v25, v0

    .line 1480
    .line 1481
    :cond_5c8
    :goto_5c8
    invoke-static {v11}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    .line 1482
    .line 1483
    .line 1484
    move-result-object v0

    .line 1485
    invoke-static/range {v25 .. v25}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    .line 1486
    .line 1487
    .line 1488
    move-result-object v1

    .line 1489
    invoke-static {v0, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 1490
    .line 1491
    .line 1492
    move-result-object v0

    .line 1493
    goto/16 :goto_506

    .line 1494
    .line 1495
    :cond_5d6
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 1496
    .line 1497
    .line 1498
    move-result v3

    .line 1499
    if-eqz v3, :cond_6ce

    .line 1500
    .line 1501
    move-object/from16 v10, v31

    .line 1502
    .line 1503
    move-object/from16 v3, v34

    .line 1504
    .line 1505
    invoke-virtual {v3, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1506
    .line 1507
    .line 1508
    move-result-object v11

    .line 1509
    const-string v15, "vivo_cn_camera_done"

    .line 1510
    .line 1511
    const-string v3, "verified"

    .line 1512
    .line 1513
    const-string v10, "vivo_cn_camera"

    .line 1514
    .line 1515
    if-eqz v14, :cond_645

    .line 1516
    .line 1517
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 1518
    .line 1519
    .line 1520
    move-result v23

    .line 1521
    sparse-switch v23, :sswitch_data_eba

    .line 1522
    .line 1523
    .line 1524
    goto :goto_645

    .line 1525
    :sswitch_5f4
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1526
    .line 1527
    .line 1528
    move-result v23

    .line 1529
    if-nez v23, :cond_642

    .line 1530
    .line 1531
    goto :goto_645

    .line 1532
    :sswitch_5fb
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1533
    .line 1534
    .line 1535
    move-result v23

    .line 1536
    if-nez v23, :cond_638

    .line 1537
    .line 1538
    goto :goto_645

    .line 1539
    :sswitch_602
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1540
    .line 1541
    .line 1542
    move-result v23

    .line 1543
    if-nez v23, :cond_638

    .line 1544
    .line 1545
    goto :goto_645

    .line 1546
    :sswitch_609
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1547
    .line 1548
    .line 1549
    move-result v23

    .line 1550
    if-nez v23, :cond_642

    .line 1551
    .line 1552
    goto :goto_645

    .line 1553
    :sswitch_610
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1554
    .line 1555
    .line 1556
    move-result v23

    .line 1557
    if-nez v23, :cond_642

    .line 1558
    .line 1559
    goto :goto_645

    .line 1560
    :sswitch_617
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1561
    .line 1562
    .line 1563
    move-result v23

    .line 1564
    if-nez v23, :cond_61e

    .line 1565
    .line 1566
    goto :goto_645

    .line 1567
    :cond_61e
    invoke-static {v11, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1568
    .line 1569
    .line 1570
    move-result v23

    .line 1571
    if-eqz v23, :cond_627

    .line 1572
    .line 1573
    const/16 v23, 0x3

    .line 1574
    .line 1575
    goto :goto_647

    .line 1576
    :cond_627
    const/16 v23, 0x2

    .line 1577
    .line 1578
    goto :goto_647

    .line 1579
    :sswitch_62a
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1580
    .line 1581
    .line 1582
    move-result v23

    .line 1583
    if-eqz v23, :cond_645

    .line 1584
    .line 1585
    goto :goto_642

    .line 1586
    :sswitch_631
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1587
    .line 1588
    .line 1589
    move-result v23

    .line 1590
    if-nez v23, :cond_638

    .line 1591
    .line 1592
    goto :goto_645

    .line 1593
    :cond_638
    move/from16 v23, v27

    .line 1594
    .line 1595
    goto :goto_647

    .line 1596
    :sswitch_63b
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1597
    .line 1598
    .line 1599
    move-result v23

    .line 1600
    if-nez v23, :cond_642

    .line 1601
    .line 1602
    goto :goto_645

    .line 1603
    :cond_642
    :goto_642
    const/16 v23, 0x1

    .line 1604
    .line 1605
    goto :goto_647

    .line 1606
    :cond_645
    :goto_645
    move/from16 v23, v39

    .line 1607
    .line 1608
    :goto_647
    if-eqz v14, :cond_6b6

    .line 1609
    .line 1610
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 1611
    .line 1612
    .line 1613
    move-result v26

    .line 1614
    sparse-switch v26, :sswitch_data_ee0

    .line 1615
    .line 1616
    .line 1617
    goto/16 :goto_6b6

    .line 1618
    .line 1619
    :sswitch_652
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1620
    .line 1621
    .line 1622
    move-result v0

    .line 1623
    if-nez v0, :cond_6b2

    .line 1624
    .line 1625
    goto/16 :goto_6b6

    .line 1626
    .line 1627
    :sswitch_65a
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1628
    .line 1629
    .line 1630
    move-result v0

    .line 1631
    if-nez v0, :cond_6a8

    .line 1632
    .line 1633
    goto :goto_6b6

    .line 1634
    :sswitch_661
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1635
    .line 1636
    .line 1637
    move-result v0

    .line 1638
    if-nez v0, :cond_6a8

    .line 1639
    .line 1640
    goto :goto_6b6

    .line 1641
    :sswitch_668
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1642
    .line 1643
    .line 1644
    move-result v0

    .line 1645
    if-nez v0, :cond_69d

    .line 1646
    .line 1647
    goto :goto_6b6

    .line 1648
    :sswitch_66f
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1649
    .line 1650
    .line 1651
    move-result v0

    .line 1652
    if-nez v0, :cond_69d

    .line 1653
    .line 1654
    goto :goto_6b6

    .line 1655
    :sswitch_676
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1656
    .line 1657
    .line 1658
    move-result v0

    .line 1659
    if-nez v0, :cond_67d

    .line 1660
    .line 1661
    goto :goto_6b6

    .line 1662
    :cond_67d
    invoke-static {v11, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1663
    .line 1664
    .line 1665
    move-result v0

    .line 1666
    if-eqz v0, :cond_687

    .line 1667
    .line 1668
    const v0, 0x3f6b851f    # 0.92f

    .line 1669
    .line 1670
    .line 1671
    goto :goto_6c0

    .line 1672
    :cond_687
    long-to-float v0, v8

    .line 1673
    long-to-float v1, v12

    .line 1674
    div-float/2addr v0, v1

    .line 1675
    const/4 v3, 0x0

    .line 1676
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1677
    .line 1678
    invoke-static {v0, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 1679
    .line 1680
    .line 1681
    move-result v0

    .line 1682
    const/high16 v1, 0x3f000000    # 0.5f

    .line 1683
    .line 1684
    mul-float/2addr v0, v1

    .line 1685
    add-float v0, v0, v25

    .line 1686
    .line 1687
    goto :goto_6c0

    .line 1688
    :sswitch_697
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1689
    .line 1690
    .line 1691
    move-result v0

    .line 1692
    if-eqz v0, :cond_6b6

    .line 1693
    .line 1694
    :cond_69d
    const v0, 0x3e19999a    # 0.15f

    .line 1695
    .line 1696
    .line 1697
    goto :goto_6c0

    .line 1698
    :sswitch_6a1
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1699
    .line 1700
    .line 1701
    move-result v0

    .line 1702
    if-nez v0, :cond_6a8

    .line 1703
    .line 1704
    goto :goto_6b6

    .line 1705
    :cond_6a8
    const/high16 v0, 0x3f800000    # 1.0f

    .line 1706
    .line 1707
    goto :goto_6c0

    .line 1708
    :sswitch_6ab
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1709
    .line 1710
    .line 1711
    move-result v0

    .line 1712
    if-nez v0, :cond_6b2

    .line 1713
    .line 1714
    goto :goto_6b6

    .line 1715
    :cond_6b2
    const v0, 0x3eb33333    # 0.35f

    .line 1716
    .line 1717
    .line 1718
    goto :goto_6c0

    .line 1719
    :cond_6b6
    :goto_6b6
    long-to-float v0, v8

    .line 1720
    long-to-float v1, v12

    .line 1721
    div-float/2addr v0, v1

    .line 1722
    const/4 v3, 0x0

    .line 1723
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1724
    .line 1725
    invoke-static {v0, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 1726
    .line 1727
    .line 1728
    move-result v0

    .line 1729
    :goto_6c0
    invoke-static/range {v23 .. v23}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    .line 1730
    .line 1731
    .line 1732
    move-result-object v1

    .line 1733
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v0

    .line 1737
    invoke-static {v1, v0}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 1738
    .line 1739
    .line 1740
    move-result-object v0

    .line 1741
    goto/16 :goto_506

    .line 1742
    .line 1743
    :cond_6ce
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    .line 1744
    .line 1745
    .line 1746
    move-result v3

    .line 1747
    if-eqz v3, :cond_829

    .line 1748
    .line 1749
    if-eqz v14, :cond_6dd

    .line 1750
    .line 1751
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 1752
    .line 1753
    .line 1754
    move-result v3

    .line 1755
    sparse-switch v3, :sswitch_data_f06

    .line 1756
    .line 1757
    .line 1758
    :cond_6dd
    :goto_6dd
    move-object/from16 v3, v28

    .line 1759
    .line 1760
    goto/16 :goto_76c

    .line 1761
    .line 1762
    :sswitch_6e1
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1763
    .line 1764
    .line 1765
    move-result v3

    .line 1766
    if-nez v3, :cond_75d

    .line 1767
    .line 1768
    goto :goto_6dd

    .line 1769
    :sswitch_6e8
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1770
    .line 1771
    .line 1772
    move-result v3

    .line 1773
    if-nez v3, :cond_744

    .line 1774
    .line 1775
    goto :goto_6dd

    .line 1776
    :sswitch_6ef
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1777
    .line 1778
    .line 1779
    move-result v3

    .line 1780
    if-nez v3, :cond_744

    .line 1781
    .line 1782
    goto :goto_6dd

    .line 1783
    :sswitch_6f6
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1784
    .line 1785
    .line 1786
    move-result v3

    .line 1787
    if-nez v3, :cond_75d

    .line 1788
    .line 1789
    goto :goto_6dd

    .line 1790
    :sswitch_6fd
    const-string v3, "vivo_post_fix_local_prop"

    .line 1791
    .line 1792
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1793
    .line 1794
    .line 1795
    move-result v3

    .line 1796
    if-nez v3, :cond_752

    .line 1797
    .line 1798
    goto :goto_6dd

    .line 1799
    :sswitch_706
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1800
    .line 1801
    .line 1802
    move-result v3

    .line 1803
    if-nez v3, :cond_75d

    .line 1804
    .line 1805
    goto :goto_6dd

    .line 1806
    :sswitch_70d
    const-string v3, "vivo_post_fix_reserved"

    .line 1807
    .line 1808
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1809
    .line 1810
    .line 1811
    move-result v3

    .line 1812
    if-nez v3, :cond_716

    .line 1813
    .line 1814
    goto :goto_6dd

    .line 1815
    :cond_716
    move-object/from16 v3, v28

    .line 1816
    .line 1817
    goto :goto_76a

    .line 1818
    :sswitch_719
    const-string v3, "vivo_post_fix_started"

    .line 1819
    .line 1820
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1821
    .line 1822
    .line 1823
    move-result v3

    .line 1824
    if-nez v3, :cond_752

    .line 1825
    .line 1826
    goto :goto_6dd

    .line 1827
    :sswitch_722
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1828
    .line 1829
    .line 1830
    move-result v3

    .line 1831
    if-nez v3, :cond_75d

    .line 1832
    .line 1833
    goto :goto_6dd

    .line 1834
    :sswitch_729
    const-string v3, "vivo_stage"

    .line 1835
    .line 1836
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1837
    .line 1838
    .line 1839
    move-result v3

    .line 1840
    if-nez v3, :cond_752

    .line 1841
    .line 1842
    goto :goto_6dd

    .line 1843
    :sswitch_732
    const-string v3, "vivo_post_fix"

    .line 1844
    .line 1845
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1846
    .line 1847
    .line 1848
    move-result v3

    .line 1849
    if-nez v3, :cond_752

    .line 1850
    .line 1851
    goto :goto_6dd

    .line 1852
    :sswitch_73b
    const-string v3, "vivo_post_fix_passed"

    .line 1853
    .line 1854
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1855
    .line 1856
    .line 1857
    move-result v3

    .line 1858
    if-nez v3, :cond_744

    .line 1859
    .line 1860
    goto :goto_6dd

    .line 1861
    :cond_744
    move/from16 v10, v27

    .line 1862
    .line 1863
    move-object/from16 v3, v28

    .line 1864
    .line 1865
    goto :goto_76e

    .line 1866
    :sswitch_749
    const-string v3, "vivo_staging"

    .line 1867
    .line 1868
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1869
    .line 1870
    .line 1871
    move-result v3

    .line 1872
    if-nez v3, :cond_752

    .line 1873
    .line 1874
    goto :goto_6dd

    .line 1875
    :cond_752
    move-object/from16 v3, v28

    .line 1876
    .line 1877
    const/4 v10, 0x2

    .line 1878
    goto :goto_76e

    .line 1879
    :sswitch_756
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1880
    .line 1881
    .line 1882
    move-result v3

    .line 1883
    if-nez v3, :cond_75d

    .line 1884
    .line 1885
    goto :goto_6dd

    .line 1886
    :cond_75d
    move-object/from16 v3, v28

    .line 1887
    .line 1888
    const/4 v10, 0x1

    .line 1889
    goto :goto_76e

    .line 1890
    :sswitch_761
    move-object/from16 v3, v28

    .line 1891
    .line 1892
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1893
    .line 1894
    .line 1895
    move-result v10

    .line 1896
    if-nez v10, :cond_76a

    .line 1897
    .line 1898
    goto :goto_76c

    .line 1899
    :cond_76a
    :goto_76a
    const/4 v10, 0x3

    .line 1900
    goto :goto_76e

    .line 1901
    :goto_76c
    move/from16 v10, v39

    .line 1902
    .line 1903
    :goto_76e
    if-eqz v14, :cond_812

    .line 1904
    .line 1905
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 1906
    .line 1907
    .line 1908
    move-result v11

    .line 1909
    sparse-switch v11, :sswitch_data_f44

    .line 1910
    .line 1911
    .line 1912
    goto/16 :goto_812

    .line 1913
    .line 1914
    :sswitch_779
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1915
    .line 1916
    .line 1917
    move-result v0

    .line 1918
    if-nez v0, :cond_803

    .line 1919
    .line 1920
    goto/16 :goto_812

    .line 1921
    .line 1922
    :sswitch_781
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1923
    .line 1924
    .line 1925
    move-result v0

    .line 1926
    if-nez v0, :cond_7ed

    .line 1927
    .line 1928
    goto/16 :goto_812

    .line 1929
    .line 1930
    :sswitch_789
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1931
    .line 1932
    .line 1933
    move-result v0

    .line 1934
    if-nez v0, :cond_7ed

    .line 1935
    .line 1936
    goto/16 :goto_812

    .line 1937
    .line 1938
    :sswitch_791
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1939
    .line 1940
    .line 1941
    move-result v0

    .line 1942
    if-nez v0, :cond_7ce

    .line 1943
    .line 1944
    goto/16 :goto_812

    .line 1945
    .line 1946
    :sswitch_799
    const-string v0, "vivo_post_fix_local_prop"

    .line 1947
    .line 1948
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1949
    .line 1950
    .line 1951
    move-result v0

    .line 1952
    if-nez v0, :cond_7a3

    .line 1953
    .line 1954
    goto/16 :goto_812

    .line 1955
    .line 1956
    :cond_7a3
    const v0, 0x3f266666    # 0.65f

    .line 1957
    .line 1958
    .line 1959
    goto/16 :goto_81c

    .line 1960
    .line 1961
    :sswitch_7a8
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1962
    .line 1963
    .line 1964
    move-result v0

    .line 1965
    if-nez v0, :cond_7ce

    .line 1966
    .line 1967
    goto/16 :goto_812

    .line 1968
    .line 1969
    :sswitch_7b0
    const-string v0, "vivo_post_fix_reserved"

    .line 1970
    .line 1971
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1972
    .line 1973
    .line 1974
    move-result v0

    .line 1975
    if-nez v0, :cond_7b9

    .line 1976
    .line 1977
    goto :goto_812

    .line 1978
    :cond_7b9
    const v0, 0x3f4ccccd    # 0.8f

    .line 1979
    .line 1980
    .line 1981
    goto/16 :goto_81c

    .line 1982
    .line 1983
    :sswitch_7be
    const-string v0, "vivo_post_fix_started"

    .line 1984
    .line 1985
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1986
    .line 1987
    .line 1988
    move-result v0

    .line 1989
    if-nez v0, :cond_7f9

    .line 1990
    .line 1991
    goto :goto_812

    .line 1992
    :sswitch_7c7
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1993
    .line 1994
    .line 1995
    move-result v0

    .line 1996
    if-nez v0, :cond_7ce

    .line 1997
    .line 1998
    goto :goto_812

    .line 1999
    :cond_7ce
    const v0, 0x3e19999a    # 0.15f

    .line 2000
    .line 2001
    .line 2002
    goto :goto_81c

    .line 2003
    :sswitch_7d2
    const-string v0, "vivo_stage"

    .line 2004
    .line 2005
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2006
    .line 2007
    .line 2008
    move-result v0

    .line 2009
    if-nez v0, :cond_7f9

    .line 2010
    .line 2011
    goto :goto_812

    .line 2012
    :sswitch_7db
    const-string v0, "vivo_post_fix"

    .line 2013
    .line 2014
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2015
    .line 2016
    .line 2017
    move-result v0

    .line 2018
    if-nez v0, :cond_7f9

    .line 2019
    .line 2020
    goto :goto_812

    .line 2021
    :sswitch_7e4
    const-string v0, "vivo_post_fix_passed"

    .line 2022
    .line 2023
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2024
    .line 2025
    .line 2026
    move-result v0

    .line 2027
    if-nez v0, :cond_7ed

    .line 2028
    .line 2029
    goto :goto_812

    .line 2030
    :cond_7ed
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2031
    .line 2032
    goto :goto_81c

    .line 2033
    :sswitch_7f0
    const-string v0, "vivo_staging"

    .line 2034
    .line 2035
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2036
    .line 2037
    .line 2038
    move-result v0

    .line 2039
    if-nez v0, :cond_7f9

    .line 2040
    .line 2041
    goto :goto_812

    .line 2042
    :cond_7f9
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2043
    .line 2044
    goto :goto_81c

    .line 2045
    :sswitch_7fc
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2046
    .line 2047
    .line 2048
    move-result v0

    .line 2049
    if-nez v0, :cond_803

    .line 2050
    .line 2051
    goto :goto_812

    .line 2052
    :cond_803
    const v0, 0x3e99999a    # 0.3f

    .line 2053
    .line 2054
    .line 2055
    goto :goto_81c

    .line 2056
    :sswitch_807
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2057
    .line 2058
    .line 2059
    move-result v0

    .line 2060
    if-nez v0, :cond_80e

    .line 2061
    .line 2062
    goto :goto_812

    .line 2063
    :cond_80e
    const v0, 0x3f666666    # 0.9f

    .line 2064
    .line 2065
    .line 2066
    goto :goto_81c

    .line 2067
    :cond_812
    :goto_812
    long-to-float v0, v8

    .line 2068
    long-to-float v1, v12

    .line 2069
    div-float/2addr v0, v1

    .line 2070
    const/4 v4, 0x0

    .line 2071
    const/high16 v5, 0x3f800000    # 1.0f

    .line 2072
    .line 2073
    invoke-static {v0, v4, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 2074
    .line 2075
    .line 2076
    move-result v0

    .line 2077
    :goto_81c
    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    .line 2078
    .line 2079
    .line 2080
    move-result-object v1

    .line 2081
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    .line 2082
    .line 2083
    .line 2084
    move-result-object v0

    .line 2085
    invoke-static {v1, v0}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 2086
    .line 2087
    .line 2088
    move-result-object v0

    .line 2089
    goto :goto_82c

    .line 2090
    :cond_829
    move-object/from16 v3, v28

    .line 2091
    .line 2092
    const/4 v0, 0x0

    .line 2093
    :goto_82c
    if-eqz v0, :cond_896

    .line 2094
    .line 2095
    iget-object v1, v0, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 2096
    .line 2097
    check-cast v1, Ljava/lang/Number;

    .line 2098
    .line 2099
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 2100
    .line 2101
    .line 2102
    move-result v15

    .line 2103
    iget-object v0, v0, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 2104
    .line 2105
    check-cast v0, Ljava/lang/Number;

    .line 2106
    .line 2107
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 2108
    .line 2109
    .line 2110
    move-result v0

    .line 2111
    move-object/from16 v1, p3

    .line 2112
    .line 2113
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentUeInstallPercent:Ljava/lang/Integer;

    .line 2114
    .line 2115
    if-eqz v1, :cond_849

    .line 2116
    .line 2117
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 2118
    .line 2119
    .line 2120
    move-result v1

    .line 2121
    goto :goto_84a

    .line 2122
    :cond_849
    const/4 v1, 0x0

    .line 2123
    :goto_84a
    mul-float v0, v0, p6

    .line 2124
    .line 2125
    float-to-int v0, v0

    .line 2126
    const/16 v2, 0x64

    .line 2127
    .line 2128
    const/4 v11, 0x0

    .line 2129
    invoke-static {v0, v11, v2}, Lkotlin/UnsignedKt;->coerceIn(III)I

    .line 2130
    .line 2131
    .line 2132
    move-result v0

    .line 2133
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 2134
    .line 2135
    .line 2136
    move-result v0

    .line 2137
    int-to-float v1, v0

    .line 2138
    div-float v1, v1, p6

    .line 2139
    .line 2140
    const/4 v3, 0x0

    .line 2141
    const/high16 v5, 0x3f800000    # 1.0f

    .line 2142
    .line 2143
    invoke-static {v1, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 2144
    .line 2145
    .line 2146
    move-result v16

    .line 2147
    move-object/from16 v2, p0

    .line 2148
    .line 2149
    move-object/from16 v6, v30

    .line 2150
    .line 2151
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->timingWorker:Ljava/lang/String;

    .line 2152
    .line 2153
    const/4 v7, 0x0

    .line 2154
    iput-object v7, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->flashTiming:Lcom/xuannguyen/cmtoppo/core/FlashTiming;

    .line 2155
    .line 2156
    new-instance v13, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;

    .line 2157
    .line 2158
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2159
    .line 2160
    .line 2161
    invoke-static/range {v16 .. v16}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    .line 2162
    .line 2163
    .line 2164
    move-result-object v17

    .line 2165
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    .line 2166
    .line 2167
    .line 2168
    move-result-object v0

    .line 2169
    new-instance v1, Lcom/xuannguyen/cmtoppo/UiText;

    .line 2170
    .line 2171
    const/4 v5, 0x0

    .line 2172
    const/16 v11, 0xf

    .line 2173
    .line 2174
    invoke-direct {v1, v5, v7, v7, v11}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 2175
    .line 2176
    .line 2177
    move-object/from16 v4, p2

    .line 2178
    .line 2179
    iget-wide v2, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->flashStartedAtMs:J

    .line 2180
    .line 2181
    const/16 v26, 0x1

    .line 2182
    .line 2183
    const/16 v21, 0x0

    .line 2184
    .line 2185
    const/16 v23, 0x0

    .line 2186
    .line 2187
    move-object/from16 v18, v0

    .line 2188
    .line 2189
    move-object/from16 v20, v1

    .line 2190
    .line 2191
    move-wide/from16 v24, v2

    .line 2192
    .line 2193
    move-object/from16 v19, v29

    .line 2194
    .line 2195
    invoke-direct/range {v13 .. v26}, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;-><init>(Ljava/lang/String;IFLjava/lang/Float;Ljava/lang/Integer;Lcom/xuannguyen/cmtoppo/UiText;Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/Long;JZ)V

    .line 2196
    .line 2197
    .line 2198
    return-object v13

    .line 2199
    :cond_896
    move-object/from16 v2, p0

    .line 2200
    .line 2201
    move-object/from16 v4, p2

    .line 2202
    .line 2203
    move-object/from16 v1, p3

    .line 2204
    .line 2205
    move-object/from16 v10, v29

    .line 2206
    .line 2207
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getCapacityGuard()Z

    .line 2208
    .line 2209
    .line 2210
    move-result v0

    .line 2211
    if-nez v0, :cond_8b0

    .line 2212
    .line 2213
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getDevicePolicy()Z

    .line 2214
    .line 2215
    .line 2216
    move-result v0

    .line 2217
    if-nez v0, :cond_8b0

    .line 2218
    .line 2219
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 2220
    .line 2221
    .line 2222
    move-result v0

    .line 2223
    if-eqz v0, :cond_8be

    .line 2224
    .line 2225
    :cond_8b0
    move-object v7, v1

    .line 2226
    move-object v1, v4

    .line 2227
    move-object/from16 v29, v10

    .line 2228
    .line 2229
    move-wide v10, v12

    .line 2230
    move-object/from16 v30, v35

    .line 2231
    .line 2232
    move/from16 v4, v39

    .line 2233
    .line 2234
    const/4 v13, 0x2

    .line 2235
    const/16 v38, 0x3

    .line 2236
    .line 2237
    goto/16 :goto_d38

    .line 2238
    .line 2239
    :cond_8be
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->receipt:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 2240
    .line 2241
    if-eqz v0, :cond_8c6

    .line 2242
    .line 2243
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->images:Ljava/util/List;

    .line 2244
    .line 2245
    if-nez v0, :cond_8c9

    .line 2246
    .line 2247
    :cond_8c6
    move-object/from16 v0, v40

    .line 2248
    .line 2249
    goto :goto_8cd

    .line 2250
    :cond_8c9
    move-object v5, v0

    .line 2251
    move-object/from16 v0, v40

    .line 2252
    .line 2253
    goto :goto_8cf

    .line 2254
    :goto_8cd
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 2255
    .line 2256
    :goto_8cf
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 2257
    .line 2258
    .line 2259
    move-result v7

    .line 2260
    const-string v11, "image_verified"

    .line 2261
    .line 2262
    if-eqz v7, :cond_950

    .line 2263
    .line 2264
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2265
    .line 2266
    .line 2267
    move-result-object v7

    .line 2268
    const/4 v15, 0x0

    .line 2269
    :goto_8dc
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 2270
    .line 2271
    .line 2272
    move-result v16

    .line 2273
    if-eqz v16, :cond_90e

    .line 2274
    .line 2275
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2276
    .line 2277
    .line 2278
    move-result-object v16

    .line 2279
    move-object/from16 p6, v7

    .line 2280
    .line 2281
    move-object/from16 v7, v16

    .line 2282
    .line 2283
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 2284
    .line 2285
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 2286
    .line 2287
    move-wide/from16 v43, v8

    .line 2288
    .line 2289
    move-object/from16 v18, v10

    .line 2290
    .line 2291
    move-object/from16 v9, v31

    .line 2292
    .line 2293
    move-object/from16 v8, v34

    .line 2294
    .line 2295
    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 2296
    .line 2297
    .line 2298
    move-result-object v10

    .line 2299
    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2300
    .line 2301
    .line 2302
    move-result v7

    .line 2303
    if-eqz v7, :cond_901

    .line 2304
    .line 2305
    goto :goto_917

    .line 2306
    :cond_901
    add-int/lit8 v15, v15, 0x1

    .line 2307
    .line 2308
    move-object/from16 v7, p6

    .line 2309
    .line 2310
    move-object/from16 v34, v8

    .line 2311
    .line 2312
    move-object/from16 v31, v9

    .line 2313
    .line 2314
    move-object/from16 v10, v18

    .line 2315
    .line 2316
    move-wide/from16 v8, v43

    .line 2317
    .line 2318
    goto :goto_8dc

    .line 2319
    :cond_90e
    move-wide/from16 v43, v8

    .line 2320
    .line 2321
    move-object/from16 v18, v10

    .line 2322
    .line 2323
    move-object/from16 v9, v31

    .line 2324
    .line 2325
    move-object/from16 v8, v34

    .line 2326
    .line 2327
    const/4 v15, -0x1

    .line 2328
    :goto_917
    const-string v7, "sim_rebooting"

    .line 2329
    .line 2330
    invoke-static {v14, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2331
    .line 2332
    .line 2333
    move-result v7

    .line 2334
    if-eqz v7, :cond_924

    .line 2335
    .line 2336
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 2337
    .line 2338
    .line 2339
    move-result v7

    .line 2340
    goto :goto_92e

    .line 2341
    :cond_924
    invoke-static {v14, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2342
    .line 2343
    .line 2344
    move-result v7

    .line 2345
    add-int/2addr v7, v15

    .line 2346
    const/4 v15, 0x0

    .line 2347
    invoke-static {v7, v15}, Lkotlin/UnsignedKt;->coerceAtLeast(II)I

    .line 2348
    .line 2349
    .line 2350
    move-result v7

    .line 2351
    :goto_92e
    invoke-static {v5, v7}, Lkotlin/collections/CollectionsKt;->take(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 2352
    .line 2353
    .line 2354
    move-result-object v7

    .line 2355
    new-instance v10, Ljava/util/LinkedHashSet;

    .line 2356
    .line 2357
    invoke-direct {v10}, Ljava/util/LinkedHashSet;-><init>()V

    .line 2358
    .line 2359
    .line 2360
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2361
    .line 2362
    .line 2363
    move-result-object v7

    .line 2364
    :goto_93b
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 2365
    .line 2366
    .line 2367
    move-result v15

    .line 2368
    if-eqz v15, :cond_94d

    .line 2369
    .line 2370
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2371
    .line 2372
    .line 2373
    move-result-object v15

    .line 2374
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 2375
    .line 2376
    iget-object v15, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 2377
    .line 2378
    invoke-interface {v10, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 2379
    .line 2380
    .line 2381
    goto :goto_93b

    .line 2382
    :cond_94d
    :goto_94d
    move-object/from16 v32, v10

    .line 2383
    .line 2384
    goto :goto_95b

    .line 2385
    :cond_950
    move-wide/from16 v43, v8

    .line 2386
    .line 2387
    move-object/from16 v18, v10

    .line 2388
    .line 2389
    move-object/from16 v9, v31

    .line 2390
    .line 2391
    move-object/from16 v8, v34

    .line 2392
    .line 2393
    iget-object v10, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->verifiedImageNames:Ljava/util/Set;

    .line 2394
    .line 2395
    goto :goto_94d

    .line 2396
    :goto_95b
    invoke-interface/range {v32 .. v32}, Ljava/util/Set;->size()I

    .line 2397
    .line 2398
    .line 2399
    move-result v7

    .line 2400
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 2401
    .line 2402
    .line 2403
    move-result v10

    .line 2404
    const-string v15, "resume_verified"

    .line 2405
    .line 2406
    move/from16 p6, v10

    .line 2407
    .line 2408
    const-string v10, "readback"

    .line 2409
    .line 2410
    move-wide/from16 v41, v12

    .line 2411
    .line 2412
    const-string v12, "writing"

    .line 2413
    .line 2414
    if-eqz p6, :cond_9c9

    .line 2415
    .line 2416
    if-eqz v24, :cond_9c2

    .line 2417
    .line 2418
    move-object/from16 v3, v24

    .line 2419
    .line 2420
    iget-object v6, v3, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->image:Ljava/lang/String;

    .line 2421
    .line 2422
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 2423
    .line 2424
    const-string v13, "sim_rebooting"

    .line 2425
    .line 2426
    invoke-static {v3, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2427
    .line 2428
    .line 2429
    move-result v13

    .line 2430
    if-eqz v13, :cond_980

    .line 2431
    .line 2432
    goto :goto_9ba

    .line 2433
    :cond_980
    const-string v13, "sim_bootchain"

    .line 2434
    .line 2435
    invoke-static {v3, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2436
    .line 2437
    .line 2438
    move-result v13

    .line 2439
    if-eqz v13, :cond_989

    .line 2440
    .line 2441
    goto :goto_9b5

    .line 2442
    :cond_989
    const-string v13, "sim_committing"

    .line 2443
    .line 2444
    invoke-static {v3, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2445
    .line 2446
    .line 2447
    move-result v13

    .line 2448
    if-eqz v13, :cond_992

    .line 2449
    .line 2450
    goto :goto_9b2

    .line 2451
    :cond_992
    filled-new-array {v12, v10, v11}, [Ljava/lang/String;

    .line 2452
    .line 2453
    .line 2454
    move-result-object v13

    .line 2455
    invoke-static {v13}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 2456
    .line 2457
    .line 2458
    move-result-object v13

    .line 2459
    invoke-interface {v13, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2460
    .line 2461
    .line 2462
    move-result v3

    .line 2463
    if-eqz v3, :cond_9b8

    .line 2464
    .line 2465
    const-string v3, "efisp"

    .line 2466
    .line 2467
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2468
    .line 2469
    .line 2470
    move-result v3

    .line 2471
    if-nez v3, :cond_9b5

    .line 2472
    .line 2473
    const-string v3, "abl_"

    .line 2474
    .line 2475
    const/4 v13, 0x0

    .line 2476
    invoke-static {v6, v3, v13}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2477
    .line 2478
    .line 2479
    move-result v3

    .line 2480
    if-eqz v3, :cond_9b2

    .line 2481
    .line 2482
    goto :goto_9b5

    .line 2483
    :cond_9b2
    :goto_9b2
    const/16 v27, 0x2

    .line 2484
    .line 2485
    goto :goto_9ba

    .line 2486
    :cond_9b5
    :goto_9b5
    const/16 v27, 0x1

    .line 2487
    .line 2488
    goto :goto_9ba

    .line 2489
    :cond_9b8
    move/from16 v27, v39

    .line 2490
    .line 2491
    :goto_9ba
    move/from16 p6, v7

    .line 2492
    .line 2493
    move/from16 v1, v27

    .line 2494
    .line 2495
    move/from16 v4, v39

    .line 2496
    .line 2497
    goto/16 :goto_a6b

    .line 2498
    .line 2499
    :cond_9c2
    move/from16 p6, v7

    .line 2500
    .line 2501
    move/from16 v1, v39

    .line 2502
    .line 2503
    move v4, v1

    .line 2504
    goto/16 :goto_a6b

    .line 2505
    .line 2506
    :cond_9c9
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2507
    .line 2508
    .line 2509
    iget-boolean v13, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->quarantineOk:Z

    .line 2510
    .line 2511
    move/from16 v16, v13

    .line 2512
    .line 2513
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 2514
    .line 2515
    .line 2516
    move-result v13

    .line 2517
    if-ne v7, v13, :cond_9da

    .line 2518
    .line 2519
    const/4 v13, 0x1

    .line 2520
    :goto_9d7
    move/from16 p6, v7

    .line 2521
    .line 2522
    goto :goto_9dc

    .line 2523
    :cond_9da
    const/4 v13, 0x0

    .line 2524
    goto :goto_9d7

    .line 2525
    :goto_9dc
    iget-boolean v7, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->verifiedOk:Z

    .line 2526
    .line 2527
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSeparateFinalVerification()Z

    .line 2528
    .line 2529
    .line 2530
    move-result v23

    .line 2531
    move/from16 v24, v7

    .line 2532
    .line 2533
    const-string v7, "activated"

    .line 2534
    .line 2535
    if-eqz v23, :cond_a03

    .line 2536
    .line 2537
    move/from16 v23, v13

    .line 2538
    .line 2539
    const-string v13, "resizing_super"

    .line 2540
    .line 2541
    const-string v4, "resize_verified"

    .line 2542
    .line 2543
    const-string v1, "checking_resize_cow"

    .line 2544
    .line 2545
    filled-new-array {v7, v1, v13, v4, v6}, [Ljava/lang/String;

    .line 2546
    .line 2547
    .line 2548
    move-result-object v1

    .line 2549
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 2550
    .line 2551
    .line 2552
    move-result-object v1

    .line 2553
    invoke-interface {v1, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2554
    .line 2555
    .line 2556
    move-result v1

    .line 2557
    if-eqz v1, :cond_a05

    .line 2558
    .line 2559
    const/4 v1, 0x5

    .line 2560
    :goto_9ff
    move/from16 v4, v39

    .line 2561
    .line 2562
    goto/16 :goto_a65

    .line 2563
    .line 2564
    :cond_a03
    move/from16 v23, v13

    .line 2565
    .line 2566
    :cond_a05
    if-nez v24, :cond_a62

    .line 2567
    .line 2568
    const-string v1, "finalized"

    .line 2569
    .line 2570
    filled-new-array {v1, v3, v7, v6}, [Ljava/lang/String;

    .line 2571
    .line 2572
    .line 2573
    move-result-object v1

    .line 2574
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 2575
    .line 2576
    .line 2577
    move-result-object v1

    .line 2578
    invoke-interface {v1, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2579
    .line 2580
    .line 2581
    move-result v1

    .line 2582
    if-eqz v1, :cond_a18

    .line 2583
    .line 2584
    goto :goto_a62

    .line 2585
    :cond_a18
    if-nez v23, :cond_a5e

    .line 2586
    .line 2587
    const-string v1, "verifying"

    .line 2588
    .line 2589
    const-string v3, "verification_complete"

    .line 2590
    .line 2591
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 2592
    .line 2593
    .line 2594
    move-result-object v1

    .line 2595
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 2596
    .line 2597
    .line 2598
    move-result-object v1

    .line 2599
    invoke-interface {v1, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2600
    .line 2601
    .line 2602
    move-result v1

    .line 2603
    if-eqz v1, :cond_a2d

    .line 2604
    .line 2605
    goto :goto_a5e

    .line 2606
    :cond_a2d
    const-string v1, "write_complete"

    .line 2607
    .line 2608
    filled-new-array {v12, v10, v11, v15, v1}, [Ljava/lang/String;

    .line 2609
    .line 2610
    .line 2611
    move-result-object v1

    .line 2612
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 2613
    .line 2614
    .line 2615
    move-result-object v1

    .line 2616
    invoke-interface {v1, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2617
    .line 2618
    .line 2619
    move-result v1

    .line 2620
    if-eqz v1, :cond_a41

    .line 2621
    .line 2622
    move/from16 v4, v39

    .line 2623
    .line 2624
    const/4 v1, 0x2

    .line 2625
    goto :goto_a65

    .line 2626
    :cond_a41
    if-nez v16, :cond_a5a

    .line 2627
    .line 2628
    const-string v1, "prepared"

    .line 2629
    .line 2630
    const-string v3, "target_quarantined"

    .line 2631
    .line 2632
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 2633
    .line 2634
    .line 2635
    move-result-object v1

    .line 2636
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 2637
    .line 2638
    .line 2639
    move-result-object v1

    .line 2640
    invoke-interface {v1, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2641
    .line 2642
    .line 2643
    move-result v1

    .line 2644
    if-eqz v1, :cond_a56

    .line 2645
    .line 2646
    goto :goto_a5a

    .line 2647
    :cond_a56
    move/from16 v4, v39

    .line 2648
    .line 2649
    const/4 v1, 0x0

    .line 2650
    goto :goto_a65

    .line 2651
    :cond_a5a
    :goto_a5a
    move/from16 v4, v39

    .line 2652
    .line 2653
    const/4 v1, 0x1

    .line 2654
    goto :goto_a65

    .line 2655
    :cond_a5e
    :goto_a5e
    move/from16 v4, v39

    .line 2656
    .line 2657
    const/4 v1, 0x3

    .line 2658
    goto :goto_a65

    .line 2659
    :cond_a62
    :goto_a62
    move/from16 v1, v27

    .line 2660
    .line 2661
    goto :goto_9ff

    .line 2662
    :goto_a65
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 2663
    .line 2664
    .line 2665
    move-result v27

    .line 2666
    move/from16 v1, v27

    .line 2667
    .line 2668
    :goto_a6b
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2669
    .line 2670
    .line 2671
    move-result-object v3

    .line 2672
    const-string v6, "pid"

    .line 2673
    .line 2674
    invoke-virtual {v8, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 2675
    .line 2676
    .line 2677
    move-result v6

    .line 2678
    new-instance v7, Ljava/lang/StringBuilder;

    .line 2679
    .line 2680
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 2681
    .line 2682
    .line 2683
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2684
    .line 2685
    .line 2686
    const-string v3, ":"

    .line 2687
    .line 2688
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2689
    .line 2690
    .line 2691
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2692
    .line 2693
    .line 2694
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2695
    .line 2696
    .line 2697
    move-result-object v3

    .line 2698
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->timingWorker:Ljava/lang/String;

    .line 2699
    .line 2700
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2701
    .line 2702
    .line 2703
    move-result v6

    .line 2704
    if-eqz v6, :cond_a99

    .line 2705
    .line 2706
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->flashTiming:Lcom/xuannguyen/cmtoppo/core/FlashTiming;

    .line 2707
    .line 2708
    if-nez v6, :cond_a96

    .line 2709
    .line 2710
    goto :goto_a99

    .line 2711
    :cond_a96
    move/from16 v39, v4

    .line 2712
    .line 2713
    goto :goto_ab0

    .line 2714
    :cond_a99
    :goto_a99
    iput-object v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->timingWorker:Ljava/lang/String;

    .line 2715
    .line 2716
    new-instance v6, Lcom/xuannguyen/cmtoppo/core/FlashTiming;

    .line 2717
    .line 2718
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceSizes:Ljava/util/List;

    .line 2719
    .line 2720
    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->userspaceCow:Z

    .line 2721
    .line 2722
    move/from16 v39, v4

    .line 2723
    .line 2724
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSeparateFinalVerification()Z

    .line 2725
    .line 2726
    .line 2727
    move-result v4

    .line 2728
    invoke-static {v5, v7, v13, v4}, Landroidx/core/os/BundleKt;->work(Ljava/util/List;Ljava/util/List;ZZ)Ljava/util/ArrayList;

    .line 2729
    .line 2730
    .line 2731
    move-result-object v4

    .line 2732
    invoke-direct {v6, v4}, Lcom/xuannguyen/cmtoppo/core/FlashTiming;-><init>(Ljava/util/ArrayList;)V

    .line 2733
    .line 2734
    .line 2735
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->flashTiming:Lcom/xuannguyen/cmtoppo/core/FlashTiming;

    .line 2736
    .line 2737
    :goto_ab0
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->mappedImages$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 2738
    .line 2739
    invoke-virtual {v4}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 2740
    .line 2741
    .line 2742
    move-result-object v4

    .line 2743
    check-cast v4, Ljava/util/Set;

    .line 2744
    .line 2745
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->mappedWorker$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 2746
    .line 2747
    invoke-virtual {v6}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 2748
    .line 2749
    .line 2750
    move-result-object v6

    .line 2751
    check-cast v6, Ljava/lang/String;

    .line 2752
    .line 2753
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2754
    .line 2755
    .line 2756
    move-result v3

    .line 2757
    if-eqz v3, :cond_ac7

    .line 2758
    .line 2759
    goto :goto_ac8

    .line 2760
    :cond_ac7
    const/4 v4, 0x0

    .line 2761
    :goto_ac8
    if-nez v4, :cond_acc

    .line 2762
    .line 2763
    sget-object v4, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 2764
    .line 2765
    :cond_acc
    iget-boolean v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->userspaceCow:Z

    .line 2766
    .line 2767
    if-eqz v3, :cond_b9f

    .line 2768
    .line 2769
    const/4 v3, 0x2

    .line 2770
    if-ne v1, v3, :cond_b9f

    .line 2771
    .line 2772
    new-instance v3, Ljava/util/ArrayList;

    .line 2773
    .line 2774
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 2775
    .line 2776
    .line 2777
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2778
    .line 2779
    .line 2780
    move-result-object v6

    .line 2781
    :cond_adc
    :goto_adc
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 2782
    .line 2783
    .line 2784
    move-result v7

    .line 2785
    if-eqz v7, :cond_af1

    .line 2786
    .line 2787
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2788
    .line 2789
    .line 2790
    move-result-object v7

    .line 2791
    move-object v13, v7

    .line 2792
    check-cast v13, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 2793
    .line 2794
    iget-boolean v13, v13, Lcom/xuannguyen/cmtoppo/core/RomImage;->logical:Z

    .line 2795
    .line 2796
    if-eqz v13, :cond_adc

    .line 2797
    .line 2798
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2799
    .line 2800
    .line 2801
    goto :goto_adc

    .line 2802
    :cond_af1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 2803
    .line 2804
    .line 2805
    move-result v6

    .line 2806
    const/4 v7, 0x0

    .line 2807
    const/4 v13, 0x0

    .line 2808
    :goto_af7
    if-ge v13, v6, :cond_b1b

    .line 2809
    .line 2810
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2811
    .line 2812
    .line 2813
    move-result-object v16

    .line 2814
    add-int/lit8 v13, v13, 0x1

    .line 2815
    .line 2816
    move/from16 v23, v1

    .line 2817
    .line 2818
    move-object/from16 v1, v16

    .line 2819
    .line 2820
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 2821
    .line 2822
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 2823
    .line 2824
    move-object/from16 v30, v5

    .line 2825
    .line 2826
    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 2827
    .line 2828
    .line 2829
    move-result-object v5

    .line 2830
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2831
    .line 2832
    .line 2833
    move-result v1

    .line 2834
    if-eqz v1, :cond_b14

    .line 2835
    .line 2836
    goto :goto_b20

    .line 2837
    :cond_b14
    add-int/lit8 v7, v7, 0x1

    .line 2838
    .line 2839
    move/from16 v1, v23

    .line 2840
    .line 2841
    move-object/from16 v5, v30

    .line 2842
    .line 2843
    goto :goto_af7

    .line 2844
    :cond_b1b
    move/from16 v23, v1

    .line 2845
    .line 2846
    move-object/from16 v30, v5

    .line 2847
    .line 2848
    const/4 v7, -0x1

    .line 2849
    :goto_b20
    move-object v1, v4

    .line 2850
    check-cast v1, Ljava/util/Collection;

    .line 2851
    .line 2852
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 2853
    .line 2854
    .line 2855
    move-result v1

    .line 2856
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2857
    .line 2858
    .line 2859
    move-result v5

    .line 2860
    if-nez v5, :cond_b38

    .line 2861
    .line 2862
    invoke-static {v14, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2863
    .line 2864
    .line 2865
    move-result v5

    .line 2866
    if-eqz v5, :cond_b36

    .line 2867
    .line 2868
    if-nez v1, :cond_b36

    .line 2869
    .line 2870
    goto :goto_b38

    .line 2871
    :cond_b36
    const/4 v15, 0x0

    .line 2872
    goto :goto_b69

    .line 2873
    :cond_b38
    :goto_b38
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2874
    .line 2875
    .line 2876
    move-result v1

    .line 2877
    add-int/2addr v1, v7

    .line 2878
    const/4 v15, 0x0

    .line 2879
    invoke-static {v1, v15}, Lkotlin/UnsignedKt;->coerceAtLeast(II)I

    .line 2880
    .line 2881
    .line 2882
    move-result v1

    .line 2883
    invoke-static {v3, v1}, Lkotlin/collections/CollectionsKt;->take(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 2884
    .line 2885
    .line 2886
    move-result-object v1

    .line 2887
    new-instance v5, Ljava/util/ArrayList;

    .line 2888
    .line 2889
    invoke-static {v1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 2890
    .line 2891
    .line 2892
    move-result v6

    .line 2893
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 2894
    .line 2895
    .line 2896
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2897
    .line 2898
    .line 2899
    move-result-object v1

    .line 2900
    :goto_b53
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 2901
    .line 2902
    .line 2903
    move-result v6

    .line 2904
    if-eqz v6, :cond_b65

    .line 2905
    .line 2906
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2907
    .line 2908
    .line 2909
    move-result-object v6

    .line 2910
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 2911
    .line 2912
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 2913
    .line 2914
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2915
    .line 2916
    .line 2917
    goto :goto_b53

    .line 2918
    :cond_b65
    invoke-static {v4, v5}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 2919
    .line 2920
    .line 2921
    move-result-object v4

    .line 2922
    :goto_b69
    const-string v1, "write_complete"

    .line 2923
    .line 2924
    invoke-static {v14, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2925
    .line 2926
    .line 2927
    move-result v1

    .line 2928
    if-nez v1, :cond_b85

    .line 2929
    .line 2930
    if-gez v7, :cond_b82

    .line 2931
    .line 2932
    filled-new-array {v12, v10, v11}, [Ljava/lang/String;

    .line 2933
    .line 2934
    .line 2935
    move-result-object v1

    .line 2936
    invoke-static {v1}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 2937
    .line 2938
    .line 2939
    move-result-object v1

    .line 2940
    invoke-interface {v1, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2941
    .line 2942
    .line 2943
    move-result v1

    .line 2944
    if-eqz v1, :cond_b82

    .line 2945
    .line 2946
    goto :goto_b85

    .line 2947
    :cond_b82
    :goto_b82
    move-object/from16 v33, v4

    .line 2948
    .line 2949
    goto :goto_ba5

    .line 2950
    :cond_b85
    :goto_b85
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 2951
    .line 2952
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 2953
    .line 2954
    .line 2955
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 2956
    .line 2957
    .line 2958
    move-result v1

    .line 2959
    move v11, v15

    .line 2960
    :goto_b8f
    if-ge v11, v1, :cond_b82

    .line 2961
    .line 2962
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2963
    .line 2964
    .line 2965
    move-result-object v5

    .line 2966
    add-int/lit8 v11, v11, 0x1

    .line 2967
    .line 2968
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 2969
    .line 2970
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 2971
    .line 2972
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 2973
    .line 2974
    .line 2975
    goto :goto_b8f

    .line 2976
    :cond_b9f
    move/from16 v23, v1

    .line 2977
    .line 2978
    move-object/from16 v30, v5

    .line 2979
    .line 2980
    const/4 v15, 0x0

    .line 2981
    goto :goto_b82

    .line 2982
    :goto_ba5
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2983
    .line 2984
    .line 2985
    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 2986
    .line 2987
    .line 2988
    move-result-object v25

    .line 2989
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2990
    .line 2991
    .line 2992
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceSizes:Ljava/util/List;

    .line 2993
    .line 2994
    iget-boolean v3, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->userspaceCow:Z

    .line 2995
    .line 2996
    move-object/from16 v31, v1

    .line 2997
    .line 2998
    move/from16 v34, v3

    .line 2999
    .line 3000
    move-object/from16 v24, v14

    .line 3001
    .line 3002
    move-wide/from16 v28, v41

    .line 3003
    .line 3004
    move-wide/from16 v26, v43

    .line 3005
    .line 3006
    invoke-static/range {v23 .. v34}, Lkotlin/UnsignedKt;->of(ILjava/lang/String;Ljava/lang/String;JJLjava/util/List;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;Z)Ljava/lang/Float;

    .line 3007
    .line 3008
    .line 3009
    move-result-object v1

    .line 3010
    move/from16 v5, v23

    .line 3011
    .line 3012
    move-wide/from16 v8, v26

    .line 3013
    .line 3014
    move-wide/from16 v10, v28

    .line 3015
    .line 3016
    move-object/from16 v3, v32

    .line 3017
    .line 3018
    move/from16 v4, v39

    .line 3019
    .line 3020
    if-ne v5, v4, :cond_bea

    .line 3021
    .line 3022
    move-object/from16 v7, p3

    .line 3023
    .line 3024
    iget-object v4, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentPhaseProgress:Ljava/lang/Float;

    .line 3025
    .line 3026
    if-eqz v1, :cond_be8

    .line 3027
    .line 3028
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 3029
    .line 3030
    .line 3031
    move-result v1

    .line 3032
    if-eqz v4, :cond_bde

    .line 3033
    .line 3034
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 3035
    .line 3036
    .line 3037
    move-result v13

    .line 3038
    goto :goto_bdf

    .line 3039
    :cond_bde
    const/4 v13, 0x0

    .line 3040
    :goto_bdf
    invoke-static {v1, v13}, Ljava/lang/Math;->max(FF)F

    .line 3041
    .line 3042
    .line 3043
    move-result v1

    .line 3044
    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    .line 3045
    .line 3046
    .line 3047
    move-result-object v1

    .line 3048
    goto :goto_bec

    .line 3049
    :cond_be8
    move-object v1, v4

    .line 3050
    goto :goto_bec

    .line 3051
    :cond_bea
    move-object/from16 v7, p3

    .line 3052
    .line 3053
    :goto_bec
    new-instance v4, Ljava/util/ArrayList;

    .line 3054
    .line 3055
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 3056
    .line 3057
    .line 3058
    invoke-interface/range {v30 .. v30}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 3059
    .line 3060
    .line 3061
    move-result-object v6

    .line 3062
    :goto_bf5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 3063
    .line 3064
    .line 3065
    move-result v13

    .line 3066
    if-eqz v13, :cond_c0f

    .line 3067
    .line 3068
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 3069
    .line 3070
    .line 3071
    move-result-object v13

    .line 3072
    move-object v15, v13

    .line 3073
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 3074
    .line 3075
    iget-object v15, v15, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 3076
    .line 3077
    invoke-interface {v3, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 3078
    .line 3079
    .line 3080
    move-result v15

    .line 3081
    if-eqz v15, :cond_c0d

    .line 3082
    .line 3083
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3084
    .line 3085
    .line 3086
    :cond_c0d
    const/4 v15, 0x0

    .line 3087
    goto :goto_bf5

    .line 3088
    :cond_c0f
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 3089
    .line 3090
    .line 3091
    move-result v3

    .line 3092
    const-wide/16 v15, 0x0

    .line 3093
    .line 3094
    move-wide/from16 v23, v15

    .line 3095
    .line 3096
    const/4 v6, 0x0

    .line 3097
    :goto_c18
    if-ge v6, v3, :cond_c2f

    .line 3098
    .line 3099
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 3100
    .line 3101
    .line 3102
    move-result-object v13

    .line 3103
    add-int/lit8 v6, v6, 0x1

    .line 3104
    .line 3105
    check-cast v13, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 3106
    .line 3107
    move/from16 v17, v3

    .line 3108
    .line 3109
    move-object/from16 p1, v4

    .line 3110
    .line 3111
    iget-wide v3, v13, Lcom/xuannguyen/cmtoppo/core/RomImage;->bytes:J

    .line 3112
    .line 3113
    add-long v23, v23, v3

    .line 3114
    .line 3115
    move-object/from16 v4, p1

    .line 3116
    .line 3117
    move/from16 v3, v17

    .line 3118
    .line 3119
    goto :goto_c18

    .line 3120
    :cond_c2f
    invoke-interface/range {v30 .. v30}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 3121
    .line 3122
    .line 3123
    move-result-object v3

    .line 3124
    move-object/from16 p1, v3

    .line 3125
    .line 3126
    move-wide v3, v15

    .line 3127
    :goto_c36
    invoke-interface/range {p1 .. p1}, Ljava/util/Iterator;->hasNext()Z

    .line 3128
    .line 3129
    .line 3130
    move-result v6

    .line 3131
    if-eqz v6, :cond_c4e

    .line 3132
    .line 3133
    invoke-interface/range {p1 .. p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 3134
    .line 3135
    .line 3136
    move-result-object v6

    .line 3137
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 3138
    .line 3139
    move-object/from16 v40, v0

    .line 3140
    .line 3141
    move-object/from16 v27, v1

    .line 3142
    .line 3143
    iget-wide v0, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->bytes:J

    .line 3144
    .line 3145
    add-long/2addr v3, v0

    .line 3146
    move-object/from16 v1, v27

    .line 3147
    .line 3148
    move-object/from16 v0, v40

    .line 3149
    .line 3150
    goto :goto_c36

    .line 3151
    :cond_c4e
    move-object/from16 v40, v0

    .line 3152
    .line 3153
    move-object/from16 v27, v1

    .line 3154
    .line 3155
    const-wide/16 v0, 0x1

    .line 3156
    .line 3157
    invoke-static {v3, v4, v0, v1}, Lkotlin/UnsignedKt;->coerceAtLeast(JJ)J

    .line 3158
    .line 3159
    .line 3160
    move-result-wide v0

    .line 3161
    iget v3, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentProgress:F

    .line 3162
    .line 3163
    if-eqz v5, :cond_ca0

    .line 3164
    .line 3165
    const/4 v4, 0x1

    .line 3166
    if-eq v5, v4, :cond_c9c

    .line 3167
    .line 3168
    const/4 v13, 0x2

    .line 3169
    if-eq v5, v13, :cond_c77

    .line 3170
    .line 3171
    const/4 v4, 0x3

    .line 3172
    if-eq v5, v4, :cond_c69

    .line 3173
    .line 3174
    const v0, 0x3f7851ec    # 0.97f

    .line 3175
    .line 3176
    .line 3177
    goto :goto_ca3

    .line 3178
    :cond_c69
    const-wide v0, 0x3fc999999999999aL    # 0.2

    .line 3179
    .line 3180
    .line 3181
    .line 3182
    .line 3183
    long-to-double v8, v8

    .line 3184
    mul-double/2addr v8, v0

    .line 3185
    long-to-double v0, v10

    .line 3186
    div-double/2addr v8, v0

    .line 3187
    const-wide/high16 v0, 0x3fe8000000000000L    # 0.75

    .line 3188
    .line 3189
    add-double/2addr v8, v0

    .line 3190
    double-to-float v0, v8

    .line 3191
    goto :goto_ca3

    .line 3192
    :cond_c77
    invoke-static {v14, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 3193
    .line 3194
    .line 3195
    move-result v4

    .line 3196
    if-eqz v4, :cond_c7f

    .line 3197
    .line 3198
    move-wide v10, v8

    .line 3199
    goto :goto_c80

    .line 3200
    :cond_c7f
    move-wide v10, v15

    .line 3201
    :goto_c80
    add-long v8, v23, v10

    .line 3202
    .line 3203
    long-to-double v8, v8

    .line 3204
    const-wide v10, 0x3fe4cccccccccccdL    # 0.65

    .line 3205
    .line 3206
    .line 3207
    .line 3208
    .line 3209
    mul-double/2addr v8, v10

    .line 3210
    long-to-double v0, v0

    .line 3211
    div-double/2addr v8, v0

    .line 3212
    const-wide v0, 0x3fb999999999999aL    # 0.1

    .line 3213
    .line 3214
    .line 3215
    .line 3216
    .line 3217
    add-double/2addr v8, v0

    .line 3218
    double-to-float v0, v8

    .line 3219
    cmpl-float v1, v0, v37

    .line 3220
    .line 3221
    if-lez v1, :cond_c97

    .line 3222
    .line 3223
    goto :goto_c99

    .line 3224
    :cond_c97
    move/from16 v37, v0

    .line 3225
    .line 3226
    :goto_c99
    move/from16 v0, v37

    .line 3227
    .line 3228
    goto :goto_ca3

    .line 3229
    :cond_c9c
    const v0, 0x3da3d70a    # 0.08f

    .line 3230
    .line 3231
    .line 3232
    goto :goto_ca3

    .line 3233
    :cond_ca0
    const v0, 0x3ca3d70a    # 0.02f

    .line 3234
    .line 3235
    .line 3236
    :goto_ca3
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    .line 3237
    .line 3238
    .line 3239
    move-result v0

    .line 3240
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 3241
    .line 3242
    .line 3243
    move-result v1

    .line 3244
    if-nez v1, :cond_d14

    .line 3245
    .line 3246
    move-object/from16 v1, p2

    .line 3247
    .line 3248
    iget-boolean v3, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasWorkerRequested:Z

    .line 3249
    .line 3250
    if-eqz v3, :cond_d11

    .line 3251
    .line 3252
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->flashTiming:Lcom/xuannguyen/cmtoppo/core/FlashTiming;

    .line 3253
    .line 3254
    if-eqz v0, :cond_d09

    .line 3255
    .line 3256
    move-wide/from16 v2, p4

    .line 3257
    .line 3258
    move-object/from16 v4, v27

    .line 3259
    .line 3260
    invoke-virtual {v0, v5, v4, v2, v3}, Lcom/xuannguyen/cmtoppo/core/FlashTiming;->update(ILjava/lang/Float;J)V

    .line 3261
    .line 3262
    .line 3263
    invoke-virtual {v0, v2, v3}, Lcom/xuannguyen/cmtoppo/core/FlashTiming;->remaining(J)Ljava/util/ArrayList;

    .line 3264
    .line 3265
    .line 3266
    move-result-object v2

    .line 3267
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 3268
    .line 3269
    .line 3270
    move-result v3

    .line 3271
    if-eqz v3, :cond_cc9

    .line 3272
    .line 3273
    goto :goto_cdd

    .line 3274
    :cond_cc9
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 3275
    .line 3276
    .line 3277
    move-result v3

    .line 3278
    const/4 v11, 0x0

    .line 3279
    :goto_cce
    if-ge v11, v3, :cond_cdd

    .line 3280
    .line 3281
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 3282
    .line 3283
    .line 3284
    move-result-object v6

    .line 3285
    add-int/lit8 v11, v11, 0x1

    .line 3286
    .line 3287
    check-cast v6, Ljava/lang/Long;

    .line 3288
    .line 3289
    if-eqz v6, :cond_cdb

    .line 3290
    .line 3291
    goto :goto_cce

    .line 3292
    :cond_cdb
    const/4 v3, 0x0

    .line 3293
    goto :goto_cde

    .line 3294
    :cond_cdd
    :goto_cdd
    move-object v3, v2

    .line 3295
    :goto_cde
    if-eqz v3, :cond_cfd

    .line 3296
    .line 3297
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 3298
    .line 3299
    .line 3300
    move-result v6

    .line 3301
    const/4 v8, 0x0

    .line 3302
    :goto_ce5
    if-ge v8, v6, :cond_cf8

    .line 3303
    .line 3304
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 3305
    .line 3306
    .line 3307
    move-result-object v9

    .line 3308
    add-int/lit8 v8, v8, 0x1

    .line 3309
    .line 3310
    check-cast v9, Ljava/lang/Long;

    .line 3311
    .line 3312
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3313
    .line 3314
    .line 3315
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 3316
    .line 3317
    .line 3318
    move-result-wide v9

    .line 3319
    add-long/2addr v15, v9

    .line 3320
    goto :goto_ce5

    .line 3321
    :cond_cf8
    invoke-static/range {v15 .. v16}, Lkotlin/coroutines/jvm/internal/Boxing;->boxLong(J)Ljava/lang/Long;

    .line 3322
    .line 3323
    .line 3324
    move-result-object v11

    .line 3325
    goto :goto_cfe

    .line 3326
    :cond_cfd
    const/4 v11, 0x0

    .line 3327
    :goto_cfe
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/FlashTiming;->getProgress()F

    .line 3328
    .line 3329
    .line 3330
    move-result v0

    .line 3331
    move-object/from16 v32, v2

    .line 3332
    .line 3333
    move-object/from16 v33, v11

    .line 3334
    .line 3335
    :goto_d06
    move/from16 v26, v0

    .line 3336
    .line 3337
    goto :goto_d1c

    .line 3338
    :cond_d09
    const-string v0, "Required value was null."

    .line 3339
    .line 3340
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3341
    .line 3342
    .line 3343
    const/16 v20, 0x0

    .line 3344
    .line 3345
    return-object v20

    .line 3346
    :cond_d11
    :goto_d11
    move-object/from16 v4, v27

    .line 3347
    .line 3348
    goto :goto_d17

    .line 3349
    :cond_d14
    move-object/from16 v1, p2

    .line 3350
    .line 3351
    goto :goto_d11

    .line 3352
    :goto_d17
    move-object/from16 v32, v22

    .line 3353
    .line 3354
    const/16 v33, 0x0

    .line 3355
    .line 3356
    goto :goto_d06

    .line 3357
    :goto_d1c
    new-instance v23, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;

    .line 3358
    .line 3359
    iget-object v0, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentUeInstallPercent:Ljava/lang/Integer;

    .line 3360
    .line 3361
    iget-wide v1, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->flashStartedAtMs:J

    .line 3362
    .line 3363
    const/16 v36, 0x0

    .line 3364
    .line 3365
    move/from16 v31, p6

    .line 3366
    .line 3367
    move-object/from16 v28, v0

    .line 3368
    .line 3369
    move-object/from16 v27, v4

    .line 3370
    .line 3371
    move/from16 v25, v5

    .line 3372
    .line 3373
    move-object/from16 v24, v14

    .line 3374
    .line 3375
    move-object/from16 v29, v18

    .line 3376
    .line 3377
    move-object/from16 v30, v35

    .line 3378
    .line 3379
    move-wide/from16 v34, v1

    .line 3380
    .line 3381
    invoke-direct/range {v23 .. v36}, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;-><init>(Ljava/lang/String;IFLjava/lang/Float;Ljava/lang/Integer;Lcom/xuannguyen/cmtoppo/UiText;Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/Long;JZ)V

    .line 3382
    .line 3383
    .line 3384
    return-object v23

    .line 3385
    :goto_d38
    if-eqz v14, :cond_d73

    .line 3386
    .line 3387
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 3388
    .line 3389
    .line 3390
    move-result v0

    .line 3391
    sparse-switch v0, :sswitch_data_f82

    .line 3392
    .line 3393
    .line 3394
    goto :goto_d73

    .line 3395
    :sswitch_d42
    const-string v0, "resize_verified"

    .line 3396
    .line 3397
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3398
    .line 3399
    .line 3400
    move-result v0

    .line 3401
    if-nez v0, :cond_d70

    .line 3402
    .line 3403
    goto :goto_d73

    .line 3404
    :sswitch_d4b
    const-string v0, "capacity_writing"

    .line 3405
    .line 3406
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3407
    .line 3408
    .line 3409
    move-result v0

    .line 3410
    if-nez v0, :cond_d67

    .line 3411
    .line 3412
    goto :goto_d73

    .line 3413
    :sswitch_d54
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3414
    .line 3415
    .line 3416
    move-result v0

    .line 3417
    if-nez v0, :cond_d5b

    .line 3418
    .line 3419
    goto :goto_d73

    .line 3420
    :cond_d5b
    move/from16 v15, v27

    .line 3421
    .line 3422
    goto :goto_d7c

    .line 3423
    :sswitch_d5e
    const-string v0, "resizing_super"

    .line 3424
    .line 3425
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3426
    .line 3427
    .line 3428
    move-result v0

    .line 3429
    if-nez v0, :cond_d67

    .line 3430
    .line 3431
    goto :goto_d73

    .line 3432
    :cond_d67
    move v15, v13

    .line 3433
    goto :goto_d7c

    .line 3434
    :sswitch_d69
    invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3435
    .line 3436
    .line 3437
    move-result v0

    .line 3438
    if-nez v0, :cond_d70

    .line 3439
    .line 3440
    goto :goto_d73

    .line 3441
    :cond_d70
    move/from16 v15, v38

    .line 3442
    .line 3443
    goto :goto_d7c

    .line 3444
    :cond_d73
    :goto_d73
    invoke-virtual/range {v40 .. v40}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 3445
    .line 3446
    .line 3447
    move-result v0

    .line 3448
    if-eqz v0, :cond_d7b

    .line 3449
    .line 3450
    move v15, v4

    .line 3451
    goto :goto_d7c

    .line 3452
    :cond_d7b
    const/4 v15, 0x0

    .line 3453
    :goto_d7c
    long-to-float v0, v8

    .line 3454
    long-to-float v2, v10

    .line 3455
    div-float/2addr v0, v2

    .line 3456
    const/4 v3, 0x0

    .line 3457
    const/high16 v5, 0x3f800000    # 1.0f

    .line 3458
    .line 3459
    invoke-static {v0, v3, v5}, Lkotlin/UnsignedKt;->coerceIn(FFF)F

    .line 3460
    .line 3461
    .line 3462
    move-result v16

    .line 3463
    new-instance v13, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;

    .line 3464
    .line 3465
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3466
    .line 3467
    .line 3468
    invoke-static/range {v16 .. v16}, Lkotlin/coroutines/jvm/internal/Boxing;->boxFloat(F)Ljava/lang/Float;

    .line 3469
    .line 3470
    .line 3471
    move-result-object v17

    .line 3472
    iget-object v0, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentUeInstallPercent:Ljava/lang/Integer;

    .line 3473
    .line 3474
    iget-wide v1, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->flashStartedAtMs:J

    .line 3475
    .line 3476
    const/16 v26, 0x0

    .line 3477
    .line 3478
    const/16 v21, 0x0

    .line 3479
    .line 3480
    const/16 v23, 0x0

    .line 3481
    .line 3482
    move-object/from16 v18, v0

    .line 3483
    .line 3484
    move-wide/from16 v24, v1

    .line 3485
    .line 3486
    move-object/from16 v19, v29

    .line 3487
    .line 3488
    move-object/from16 v20, v30

    .line 3489
    .line 3490
    invoke-direct/range {v13 .. v26}, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;-><init>(Ljava/lang/String;IFLjava/lang/Float;Ljava/lang/Integer;Lcom/xuannguyen/cmtoppo/UiText;Lcom/xuannguyen/cmtoppo/UiText;ILjava/util/List;Ljava/lang/Long;JZ)V

    .line 3491
    .line 3492
    .line 3493
    return-object v13

    .line 3494
    :goto_da5
    return-object v20

    :sswitch_data_da6
    .sparse-switch
        -0x7d921e32 -> :sswitch_31e
        -0x6857dbba -> :sswitch_314
        -0x618201a3 -> :sswitch_30a
        -0xff039e0 -> :sswitch_303
        -0x2ecd0db -> :sswitch_2fc
        0xbdff6ba -> :sswitch_2f5
        0x17d9ab35 -> :sswitch_2ee
        0x2bf41a4d -> :sswitch_2e7
        0x33da9aa1 -> :sswitch_2e0
        0x758c1f7e -> :sswitch_2d9
    .end sparse-switch

    :sswitch_data_dd0
    .sparse-switch
        -0x7d921e32 -> :sswitch_38d
        -0x6857dbba -> :sswitch_383
        -0x618201a3 -> :sswitch_379
        -0xff039e0 -> :sswitch_36f
        -0x2ecd0db -> :sswitch_368
        0xbdff6ba -> :sswitch_361
        0x17d9ab35 -> :sswitch_35a
        0x2bf41a4d -> :sswitch_353
        0x33da9aa1 -> :sswitch_34c
        0x758c1f7e -> :sswitch_335
    .end sparse-switch

    :sswitch_data_dfa
    .sparse-switch
        -0x7406c312 -> :sswitch_443
        -0x6857dbba -> :sswitch_43a
        -0x29e0696a -> :sswitch_433
        -0x110f5aa9 -> :sswitch_42c
        -0xff039e0 -> :sswitch_425
        -0x2ecd0db -> :sswitch_41e
        0xbdff6ba -> :sswitch_417
        0x17d9ab35 -> :sswitch_40d
        0x2bf41a4d -> :sswitch_406
        0x33da9aa1 -> :sswitch_3ff
        0x43efcc3a -> :sswitch_3f6
        0x5e62b3bd -> :sswitch_3ee
        0x6ac86956 -> :sswitch_3e6
        0x6acc6a36 -> :sswitch_3de
    .end sparse-switch

    :sswitch_data_e34
    .sparse-switch
        -0x7406c312 -> :sswitch_4e1
        -0x6857dbba -> :sswitch_4d1
        -0x29e0696a -> :sswitch_4ca
        -0x110f5aa9 -> :sswitch_4bf
        -0xff039e0 -> :sswitch_4b0
        -0x2ecd0db -> :sswitch_4a9
        0xbdff6ba -> :sswitch_4a2
        0x17d9ab35 -> :sswitch_494
        0x2bf41a4d -> :sswitch_48d
        0x33da9aa1 -> :sswitch_486
        0x43efcc3a -> :sswitch_47c
        0x5e62b3bd -> :sswitch_472
        0x6ac86956 -> :sswitch_46b
        0x6acc6a36 -> :sswitch_45b
    .end sparse-switch

    :sswitch_data_e6e
    .sparse-switch
        -0x6857dbba -> :sswitch_55f
        -0x43bd3c23 -> :sswitch_556
        -0x2378055c -> :sswitch_54c
        -0xff039e0 -> :sswitch_545
        -0x2ecd0db -> :sswitch_53e
        0xbdff6ba -> :sswitch_537
        0x17d9ab35 -> :sswitch_530
        0x2bf41a4d -> :sswitch_529
        0x33da9aa1 -> :sswitch_522
    .end sparse-switch

    :sswitch_data_e94
    .sparse-switch
        -0x6857dbba -> :sswitch_5b6
        -0x43bd3c23 -> :sswitch_5ac
        -0x2378055c -> :sswitch_5a2
        -0xff039e0 -> :sswitch_597
        -0x2ecd0db -> :sswitch_590
        0xbdff6ba -> :sswitch_589
        0x17d9ab35 -> :sswitch_582
        0x2bf41a4d -> :sswitch_57b
        0x33da9aa1 -> :sswitch_574
    .end sparse-switch

    :sswitch_data_eba
    .sparse-switch
        -0x6857dbba -> :sswitch_63b
        -0x13f5d185 -> :sswitch_631
        -0xff039e0 -> :sswitch_62a
        -0x498ba5a -> :sswitch_617
        -0x2ecd0db -> :sswitch_610
        0xbdff6ba -> :sswitch_609
        0x17d9ab35 -> :sswitch_602
        0x2bf41a4d -> :sswitch_5fb
        0x33da9aa1 -> :sswitch_5f4
    .end sparse-switch

    :sswitch_data_ee0
    .sparse-switch
        -0x6857dbba -> :sswitch_6ab
        -0x13f5d185 -> :sswitch_6a1
        -0xff039e0 -> :sswitch_697
        -0x498ba5a -> :sswitch_676
        -0x2ecd0db -> :sswitch_66f
        0xbdff6ba -> :sswitch_668
        0x17d9ab35 -> :sswitch_661
        0x2bf41a4d -> :sswitch_65a
        0x33da9aa1 -> :sswitch_652
    .end sparse-switch

    :sswitch_data_f06
    .sparse-switch
        -0x748a014b -> :sswitch_761
        -0x6857dbba -> :sswitch_756
        -0x63547058 -> :sswitch_749
        -0x381edcba -> :sswitch_73b
        -0x27f285d7 -> :sswitch_732
        -0x1bcece55 -> :sswitch_729
        -0xff039e0 -> :sswitch_722
        -0xd9bd795 -> :sswitch_719
        -0x93e5f82 -> :sswitch_70d
        -0x2ecd0db -> :sswitch_706
        0xa77f8d -> :sswitch_6fd
        0xbdff6ba -> :sswitch_6f6
        0x17d9ab35 -> :sswitch_6ef
        0x2bf41a4d -> :sswitch_6e8
        0x33da9aa1 -> :sswitch_6e1
    .end sparse-switch

    :sswitch_data_f44
    .sparse-switch
        -0x748a014b -> :sswitch_807
        -0x6857dbba -> :sswitch_7fc
        -0x63547058 -> :sswitch_7f0
        -0x381edcba -> :sswitch_7e4
        -0x27f285d7 -> :sswitch_7db
        -0x1bcece55 -> :sswitch_7d2
        -0xff039e0 -> :sswitch_7c7
        -0xd9bd795 -> :sswitch_7be
        -0x93e5f82 -> :sswitch_7b0
        -0x2ecd0db -> :sswitch_7a8
        0xa77f8d -> :sswitch_799
        0xbdff6ba -> :sswitch_791
        0x17d9ab35 -> :sswitch_789
        0x2bf41a4d -> :sswitch_781
        0x33da9aa1 -> :sswitch_779
    .end sparse-switch

    :sswitch_data_f82
    .sparse-switch
        -0x748a014b -> :sswitch_d69
        0x42c562d -> :sswitch_d5e
        0x2bf41a4d -> :sswitch_d54
        0x35755a57 -> :sswitch_d4b
        0x516abdf3 -> :sswitch_d42
    .end sparse-switch
.end method

.method public final getDiskSnapshot()Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;
    .registers 1

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->diskSnapshot$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getEngineBootStamp()Ljava/lang/String;
    .registers 1

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->engineBootStamp$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;
    .registers 1

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->workerObservation$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 8
    .line 9
    return-object p0
.end method

.method public final isSupersededProfile(JLjava/lang/String;)Z
    .registers 6

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->profileEpoch:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    cmp-long p1, v0, p1

    .line 8
    .line 9
    if-eqz p1, :cond_1c

    .line 10
    .line 11
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->pinnedProfileHash:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-lez p1, :cond_1c

    .line 18
    .line 19
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->pinnedProfileHash:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {p0, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-nez p0, :cond_1c

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_1c
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final probeWorkerNow(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ILcom/xuannguyen/cmtoppo/service/Access;ZJZLjava/util/List;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p12

    .line 4
    .line 5
    instance-of v2, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;

    .line 6
    .line 7
    if-eqz v2, :cond_18

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_18

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->label:I

    .line 22
    .line 23
    :goto_16
    move-object v12, v2

    .line 24
    goto :goto_1e

    .line 25
    :cond_18
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;

    .line 26
    .line 27
    invoke-direct {v2, v1, v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 28
    .line 29
    .line 30
    goto :goto_16

    .line 31
    :goto_1e
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v13, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 34
    .line 35
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->label:I

    .line 36
    .line 37
    const/4 v14, 0x2

    .line 38
    const/4 v3, 0x1

    .line 39
    const/4 v15, 0x0

    .line 40
    if-eqz v2, :cond_4d

    .line 41
    .line 42
    if-eq v2, v3, :cond_39

    .line 43
    .line 44
    if-ne v2, v14, :cond_33

    .line 45
    .line 46
    iget-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$7:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-object v1

    .line 52
    :cond_33
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v15

    .line 58
    :cond_39
    iget-boolean v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$2:Z

    .line 59
    .line 60
    iget-boolean v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$1:Z

    .line 61
    .line 62
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->J$0:J

    .line 63
    .line 64
    iget-boolean v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$0:Z

    .line 65
    .line 66
    iget v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->I$0:I

    .line 67
    .line 68
    iget-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$4:Ljava/util/List;

    .line 69
    .line 70
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$2:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 71
    .line 72
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 73
    .line 74
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    goto :goto_9a

    .line 78
    :cond_4d
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    move-object/from16 v2, p2

    .line 82
    .line 83
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 84
    .line 85
    move-object/from16 v5, p3

    .line 86
    .line 87
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$2:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 88
    .line 89
    move-object/from16 v0, p10

    .line 90
    .line 91
    iput-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$4:Ljava/util/List;

    .line 92
    .line 93
    move/from16 v4, p4

    .line 94
    .line 95
    iput v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->I$0:I

    .line 96
    .line 97
    move/from16 v8, p6

    .line 98
    .line 99
    iput-boolean v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$0:Z

    .line 100
    .line 101
    move-wide/from16 v9, p7

    .line 102
    .line 103
    iput-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->J$0:J

    .line 104
    .line 105
    move/from16 v6, p9

    .line 106
    .line 107
    iput-boolean v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$1:Z

    .line 108
    .line 109
    move/from16 v7, p11

    .line 110
    .line 111
    iput-boolean v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$2:Z

    .line 112
    .line 113
    iput v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->label:I

    .line 114
    .line 115
    sget-object v3, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 116
    .line 117
    sget-object v3, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 118
    .line 119
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$executeWorkerProbe$2;

    .line 120
    .line 121
    const/4 v11, 0x0

    .line 122
    move-object v14, v3

    .line 123
    move v6, v7

    .line 124
    move-object/from16 v3, p1

    .line 125
    .line 126
    move-object/from16 v7, p5

    .line 127
    .line 128
    invoke-direct/range {v0 .. v11}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$executeWorkerProbe$2;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;ILcom/xuannguyen/cmtoppo/DeviceInfo;ZLcom/xuannguyen/cmtoppo/service/Access;ZJLkotlin/coroutines/Continuation;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v14, v0, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-ne v0, v13, :cond_8a

    .line 136
    .line 137
    goto/16 :goto_10b

    .line 138
    .line 139
    :cond_8a
    move-object/from16 v10, p2

    .line 140
    .line 141
    move-object/from16 v9, p3

    .line 142
    .line 143
    move/from16 v7, p4

    .line 144
    .line 145
    move/from16 v6, p6

    .line 146
    .line 147
    move-wide/from16 v4, p7

    .line 148
    .line 149
    move/from16 v3, p9

    .line 150
    .line 151
    move-object/from16 v8, p10

    .line 152
    .line 153
    move/from16 v2, p11

    .line 154
    .line 155
    :goto_9a
    check-cast v0, Lkotlin/Triple;

    .line 156
    .line 157
    iget-object v11, v0, Lkotlin/Triple;->first:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v11, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 160
    .line 161
    iget-object v14, v0, Lkotlin/Triple;->second:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v14, Ljava/lang/String;

    .line 164
    .line 165
    iget-object v0, v0, Lkotlin/Triple;->third:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v0, Ljava/lang/String;

    .line 168
    .line 169
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 170
    .line 171
    .line 172
    move-result-object v15

    .line 173
    move-object/from16 p6, v8

    .line 174
    .line 175
    instance-of v8, v15, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 176
    .line 177
    if-eqz v8, :cond_b6

    .line 178
    .line 179
    move-object v8, v15

    .line 180
    check-cast v8, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 181
    .line 182
    goto :goto_b7

    .line 183
    :cond_b6
    const/4 v8, 0x0

    .line 184
    :goto_b7
    if-eqz v8, :cond_11d

    .line 185
    .line 186
    const/4 v15, 0x0

    .line 187
    invoke-virtual {v8, v15, v15}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    if-eqz v8, :cond_11d

    .line 192
    .line 193
    :try_start_c0
    invoke-virtual {v8}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 194
    .line 195
    .line 196
    move-result-object v15
    :try_end_c4
    .catchall {:try_start_c0 .. :try_end_c4} :catchall_114

    .line 197
    if-eqz v14, :cond_ce

    .line 198
    .line 199
    move-object/from16 p1, v8

    .line 200
    .line 201
    :try_start_c8
    iget-object v8, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->engineBootStamp$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 202
    .line 203
    invoke-virtual {v8, v14}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    goto :goto_d0

    .line 207
    :cond_ce
    move-object/from16 p1, v8

    .line 208
    .line 209
    :goto_d0
    invoke-virtual {v1, v11}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->setWorkerObservation(Lcom/xuannguyen/cmtoppo/core/WorkerObservation;)V
    :try_end_d3
    .catchall {:try_start_c8 .. :try_end_d3} :catchall_10f

    .line 210
    .line 211
    .line 212
    :try_start_d3
    invoke-static {v15}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_d6
    .catchall {:try_start_d3 .. :try_end_d6} :catchall_10d

    .line 213
    .line 214
    .line 215
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 216
    .line 217
    .line 218
    move-result-object v8

    .line 219
    invoke-virtual {v8}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 220
    .line 221
    .line 222
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 223
    .line 224
    .line 225
    const/4 v15, 0x0

    .line 226
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 227
    .line 228
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$2:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 229
    .line 230
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$4:Ljava/util/List;

    .line 231
    .line 232
    iput-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->L$7:Ljava/lang/String;

    .line 233
    .line 234
    iput v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->I$0:I

    .line 235
    .line 236
    iput-boolean v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$0:Z

    .line 237
    .line 238
    iput-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->J$0:J

    .line 239
    .line 240
    iput-boolean v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$1:Z

    .line 241
    .line 242
    iput-boolean v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->Z$2:Z

    .line 243
    .line 244
    const/4 v2, 0x2

    .line 245
    iput v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->label:I

    .line 246
    .line 247
    const/4 v2, 0x0

    .line 248
    move-object/from16 p1, v1

    .line 249
    .line 250
    move/from16 p7, v2

    .line 251
    .line 252
    move/from16 p5, v3

    .line 253
    .line 254
    move/from16 p4, v7

    .line 255
    .line 256
    move-object/from16 p3, v9

    .line 257
    .line 258
    move-object/from16 p2, v10

    .line 259
    .line 260
    move-object/from16 p8, v12

    .line 261
    .line 262
    invoke-virtual/range {p1 .. p8}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->syncDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;IZLjava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    if-ne v1, v13, :cond_10c

    .line 267
    .line 268
    :goto_10b
    return-object v13

    .line 269
    :cond_10c
    return-object v0

    .line 270
    :catchall_10d
    move-exception v0

    .line 271
    goto :goto_117

    .line 272
    :catchall_10f
    move-exception v0

    .line 273
    :try_start_110
    invoke-static {v15}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 274
    .line 275
    .line 276
    throw v0
    :try_end_114
    .catchall {:try_start_110 .. :try_end_114} :catchall_10d

    .line 277
    :catchall_114
    move-exception v0

    .line 278
    move-object/from16 p1, v8

    .line 279
    .line 280
    :goto_117
    :try_start_117
    throw v0
    :try_end_118
    .catchall {:try_start_117 .. :try_end_118} :catchall_118

    .line 281
    :catchall_118
    move-exception v0

    .line 282
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 283
    .line 284
    .line 285
    throw v0

    .line 286
    :cond_11d
    const-string v0, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 287
    .line 288
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    const/16 v16, 0x0

    .line 292
    .line 293
    return-object v16
.end method

.method public final publishDisk(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)V
    .registers 5

    .line 1
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_c

    .line 9
    .line 10
    check-cast v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 11
    .line 12
    goto :goto_d

    .line 13
    :cond_c
    move-object v0, v2

    .line 14
    :goto_d
    if-eqz v0, :cond_39

    .line 15
    .line 16
    invoke-virtual {v0, v2, v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_39

    .line 21
    .line 22
    :try_start_15
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 23
    .line 24
    .line 25
    move-result-object v1
    :try_end_19
    .catchall {:try_start_15 .. :try_end_19} :catchall_2c

    .line 26
    :try_start_19
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->diskSnapshot$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V
    :try_end_1e
    .catchall {:try_start_19 .. :try_end_1e} :catchall_2e

    .line 29
    .line 30
    .line 31
    :try_start_1e
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_21
    .catchall {:try_start_1e .. :try_end_21} :catchall_2c

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_2c
    move-exception p0

    .line 46
    goto :goto_33

    .line 47
    :catchall_2e
    move-exception p0

    .line 48
    :try_start_2f
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 49
    .line 50
    .line 51
    throw p0
    :try_end_33
    .catchall {:try_start_2f .. :try_end_33} :catchall_2c

    .line 52
    :goto_33
    :try_start_33
    throw p0
    :try_end_34
    .catchall {:try_start_33 .. :try_end_34} :catchall_34

    .line 53
    :catchall_34
    move-exception p0

    .line 54
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_39
    const-string p0, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 59
    .line 60
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final reconcile(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 74

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    instance-of v2, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;

    .line 8
    .line 9
    if-eqz v2, :cond_1a

    .line 10
    .line 11
    move-object v2, v0

    .line 12
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;

    .line 13
    .line 14
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v3, v5

    .line 19
    .line 20
    if-eqz v6, :cond_1a

    .line 21
    .line 22
    sub-int/2addr v3, v5

    .line 23
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 24
    .line 25
    :goto_18
    move-object v12, v2

    .line 26
    goto :goto_20

    .line 27
    :cond_1a
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;

    .line 28
    .line 29
    invoke-direct {v2, v1, v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 30
    .line 31
    .line 32
    goto :goto_18

    .line 33
    :goto_20
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v13, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 36
    .line 37
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 38
    .line 39
    iget-object v8, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 40
    .line 41
    const-string v16, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 42
    .line 43
    const/4 v11, 0x0

    .line 44
    packed-switch v2, :pswitch_data_12ba

    .line 45
    .line 46
    .line 47
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object v11

    .line 53
    :pswitch_34
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$6:I

    .line 54
    .line 55
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$5:I

    .line 56
    .line 57
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 58
    .line 59
    iget-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$16:Lcom/xuannguyen/cmtoppo/UiText;

    .line 60
    .line 61
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$15:Lcom/xuannguyen/cmtoppo/UiText;

    .line 62
    .line 63
    iget-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$14:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 64
    .line 65
    iget-object v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v13, Ljava/util/List;

    .line 68
    .line 69
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 70
    .line 71
    check-cast v15, Ljava/lang/Boolean;

    .line 72
    .line 73
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 74
    .line 75
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 76
    .line 77
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v11, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 80
    .line 81
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 82
    .line 83
    move-object/from16 v20, v0

    .line 84
    .line 85
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 86
    .line 87
    move-object/from16 v16, v0

    .line 88
    .line 89
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 90
    .line 91
    check-cast v0, Ljava/io/File;

    .line 92
    .line 93
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 94
    .line 95
    iget-object v12, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 96
    .line 97
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    move-object/from16 v19, v6

    .line 101
    .line 102
    move-object v6, v1

    .line 103
    move-object v1, v12

    .line 104
    move-object v12, v10

    .line 105
    move-object/from16 v10, v19

    .line 106
    .line 107
    move-object/from16 v19, v15

    .line 108
    .line 109
    move-object v15, v9

    .line 110
    move-object/from16 v9, v19

    .line 111
    .line 112
    move/from16 v19, v3

    .line 113
    .line 114
    move-wide/from16 v27, v4

    .line 115
    .line 116
    move-object v4, v8

    .line 117
    move-object v5, v14

    .line 118
    move-object/from16 v3, v16

    .line 119
    .line 120
    const/16 v26, 0x1

    .line 121
    .line 122
    move-object v14, v0

    .line 123
    move-object v8, v7

    .line 124
    move-object/from16 v0, v20

    .line 125
    .line 126
    move-object/from16 v20, v13

    .line 127
    .line 128
    :goto_7f
    move-object/from16 v16, v11

    .line 129
    .line 130
    goto/16 :goto_112e

    .line 131
    .line 132
    :pswitch_83
    move-object/from16 v20, v0

    .line 133
    .line 134
    iget-boolean v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->Z$0:Z

    .line 135
    .line 136
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 137
    .line 138
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 139
    .line 140
    iget v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 141
    .line 142
    iget v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 143
    .line 144
    iget-wide v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 145
    .line 146
    iget-wide v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 147
    .line 148
    iget-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 149
    .line 150
    check-cast v6, Ljava/lang/Boolean;

    .line 151
    .line 152
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 153
    .line 154
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 155
    .line 156
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v15, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 159
    .line 160
    move/from16 p1, v0

    .line 161
    .line 162
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 163
    .line 164
    move-object/from16 v23, v0

    .line 165
    .line 166
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 167
    .line 168
    move-object/from16 v24, v0

    .line 169
    .line 170
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 171
    .line 172
    move-object/from16 v25, v0

    .line 173
    .line 174
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 175
    .line 176
    check-cast v0, Ljava/io/File;

    .line 177
    .line 178
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 179
    .line 180
    move-object/from16 v26, v0

    .line 181
    .line 182
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 183
    .line 184
    move-object/from16 v27, v0

    .line 185
    .line 186
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 187
    .line 188
    move-object/from16 v28, v0

    .line 189
    .line 190
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 191
    .line 192
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    move/from16 v19, v2

    .line 196
    .line 197
    move-object/from16 v29, v7

    .line 198
    .line 199
    move-wide/from16 v30, v10

    .line 200
    .line 201
    move-object/from16 v51, v14

    .line 202
    .line 203
    move-object/from16 v53, v15

    .line 204
    .line 205
    move-object/from16 v2, v25

    .line 206
    .line 207
    move-object/from16 v14, v26

    .line 208
    .line 209
    const/16 v26, 0x1

    .line 210
    .line 211
    move/from16 v7, p1

    .line 212
    .line 213
    move-wide v10, v8

    .line 214
    move-object v8, v12

    .line 215
    move-object v15, v13

    .line 216
    move-object/from16 v9, v27

    .line 217
    .line 218
    move-object v13, v6

    .line 219
    move v6, v5

    .line 220
    move-object v5, v0

    .line 221
    move-object/from16 v0, v20

    .line 222
    .line 223
    goto/16 :goto_d40

    .line 224
    .line 225
    :pswitch_e0
    move-object/from16 v20, v0

    .line 226
    .line 227
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 228
    .line 229
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 230
    .line 231
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 232
    .line 233
    iget v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 234
    .line 235
    iget-wide v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 236
    .line 237
    iget-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 238
    .line 239
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 240
    .line 241
    check-cast v7, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 242
    .line 243
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 244
    .line 245
    check-cast v11, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 246
    .line 247
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 248
    .line 249
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 250
    .line 251
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v15, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 254
    .line 255
    move/from16 v23, v0

    .line 256
    .line 257
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 258
    .line 259
    move-object/from16 v24, v0

    .line 260
    .line 261
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 262
    .line 263
    move-object/from16 v25, v0

    .line 264
    .line 265
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 266
    .line 267
    move-object/from16 v26, v0

    .line 268
    .line 269
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 270
    .line 271
    check-cast v0, Ljava/io/File;

    .line 272
    .line 273
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 274
    .line 275
    move-object/from16 v27, v0

    .line 276
    .line 277
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 278
    .line 279
    move-object/from16 v28, v0

    .line 280
    .line 281
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 282
    .line 283
    move-object/from16 p1, v0

    .line 284
    .line 285
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 286
    .line 287
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    move-object/from16 v21, v8

    .line 291
    .line 292
    move-object v1, v13

    .line 293
    move-object/from16 v18, v14

    .line 294
    .line 295
    move-object/from16 v19, v15

    .line 296
    .line 297
    move-object/from16 v15, v24

    .line 298
    .line 299
    move-object/from16 v8, v25

    .line 300
    .line 301
    move-object/from16 v14, v27

    .line 302
    .line 303
    move/from16 v25, v2

    .line 304
    .line 305
    move v13, v4

    .line 306
    move/from16 v2, v23

    .line 307
    .line 308
    move-object v4, v0

    .line 309
    move-object/from16 v23, v11

    .line 310
    .line 311
    move-object/from16 v0, v20

    .line 312
    .line 313
    move v11, v3

    .line 314
    move-object/from16 v3, v28

    .line 315
    .line 316
    move-wide/from16 v27, v9

    .line 317
    .line 318
    move-wide v9, v5

    .line 319
    move-object v6, v7

    .line 320
    move-object/from16 v7, v26

    .line 321
    .line 322
    const/16 v26, 0x1

    .line 323
    .line 324
    move-object/from16 v5, p1

    .line 325
    .line 326
    goto/16 :goto_be5

    .line 327
    .line 328
    :pswitch_147
    move-object/from16 v20, v0

    .line 329
    .line 330
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 331
    .line 332
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 333
    .line 334
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 335
    .line 336
    iget v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 337
    .line 338
    iget-wide v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 339
    .line 340
    iget-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 341
    .line 342
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 343
    .line 344
    check-cast v7, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 345
    .line 346
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 347
    .line 348
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 349
    .line 350
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 351
    .line 352
    check-cast v15, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 353
    .line 354
    move/from16 v23, v0

    .line 355
    .line 356
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 357
    .line 358
    move-object/from16 v24, v0

    .line 359
    .line 360
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 361
    .line 362
    move-object/from16 v25, v0

    .line 363
    .line 364
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 365
    .line 366
    move-object/from16 v26, v0

    .line 367
    .line 368
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 369
    .line 370
    check-cast v0, Ljava/io/File;

    .line 371
    .line 372
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 373
    .line 374
    move-object/from16 v27, v0

    .line 375
    .line 376
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 377
    .line 378
    move-object/from16 v28, v0

    .line 379
    .line 380
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 381
    .line 382
    move-object/from16 p1, v0

    .line 383
    .line 384
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 385
    .line 386
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    move-object/from16 v21, v8

    .line 390
    .line 391
    move-wide/from16 v49, v9

    .line 392
    .line 393
    move-object/from16 v51, v11

    .line 394
    .line 395
    move-object v1, v13

    .line 396
    move-object/from16 v52, v14

    .line 397
    .line 398
    move-object/from16 v53, v15

    .line 399
    .line 400
    move/from16 v9, v23

    .line 401
    .line 402
    move-object/from16 v15, v24

    .line 403
    .line 404
    move-object/from16 v8, v25

    .line 405
    .line 406
    move-object/from16 v14, v27

    .line 407
    .line 408
    move v10, v2

    .line 409
    move v11, v3

    .line 410
    move v13, v4

    .line 411
    move-object/from16 v3, v28

    .line 412
    .line 413
    move-object/from16 v2, p1

    .line 414
    .line 415
    move-object v4, v0

    .line 416
    move-object v0, v7

    .line 417
    move-object/from16 v7, v26

    .line 418
    .line 419
    const/16 v26, 0x1

    .line 420
    .line 421
    goto/16 :goto_b76

    .line 422
    .line 423
    :pswitch_1a6
    move-object/from16 v20, v0

    .line 424
    .line 425
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 426
    .line 427
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 428
    .line 429
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 430
    .line 431
    iget v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 432
    .line 433
    iget-wide v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 434
    .line 435
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 436
    .line 437
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 438
    .line 439
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 440
    .line 441
    check-cast v10, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 442
    .line 443
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 444
    .line 445
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 446
    .line 447
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 448
    .line 449
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 450
    .line 451
    check-cast v15, Ljava/io/File;

    .line 452
    .line 453
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 454
    .line 455
    move/from16 v23, v0

    .line 456
    .line 457
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 458
    .line 459
    move-object/from16 v24, v0

    .line 460
    .line 461
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 462
    .line 463
    move-object/from16 v25, v0

    .line 464
    .line 465
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 466
    .line 467
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 468
    .line 469
    .line 470
    move/from16 v18, v4

    .line 471
    .line 472
    move-object v4, v1

    .line 473
    move-object v1, v11

    .line 474
    move-object v11, v7

    .line 475
    move-wide v6, v5

    .line 476
    move-object v5, v13

    .line 477
    move-object v13, v9

    .line 478
    move/from16 v9, v18

    .line 479
    .line 480
    move/from16 v18, v2

    .line 481
    .line 482
    move-object/from16 v21, v8

    .line 483
    .line 484
    move-object/from16 v8, v24

    .line 485
    .line 486
    move-object/from16 v19, v25

    .line 487
    .line 488
    const/16 v26, 0x1

    .line 489
    .line 490
    move-object v2, v0

    .line 491
    move-object/from16 v0, v20

    .line 492
    .line 493
    goto/16 :goto_aa6

    .line 494
    .line 495
    :pswitch_1ee
    move-object/from16 v20, v0

    .line 496
    .line 497
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 498
    .line 499
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 500
    .line 501
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 502
    .line 503
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 504
    .line 505
    iget-wide v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 506
    .line 507
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 508
    .line 509
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 510
    .line 511
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 512
    .line 513
    check-cast v11, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 514
    .line 515
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 516
    .line 517
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 518
    .line 519
    move/from16 v23, v0

    .line 520
    .line 521
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 522
    .line 523
    move-object/from16 v24, v0

    .line 524
    .line 525
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 526
    .line 527
    check-cast v0, Ljava/io/File;

    .line 528
    .line 529
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 530
    .line 531
    move-object/from16 v25, v0

    .line 532
    .line 533
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 534
    .line 535
    move-object/from16 v26, v0

    .line 536
    .line 537
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 538
    .line 539
    move-object/from16 v27, v0

    .line 540
    .line 541
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 542
    .line 543
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    move-object v1, v15

    .line 547
    move-object v15, v13

    .line 548
    move-object v13, v1

    .line 549
    move/from16 v19, v2

    .line 550
    .line 551
    move-object/from16 v21, v8

    .line 552
    .line 553
    move-object v1, v14

    .line 554
    move/from16 v18, v23

    .line 555
    .line 556
    move-object/from16 v14, v24

    .line 557
    .line 558
    move-object/from16 v8, v26

    .line 559
    .line 560
    const/16 v26, 0x1

    .line 561
    .line 562
    move-object v2, v0

    .line 563
    move-object/from16 v0, v25

    .line 564
    .line 565
    goto/16 :goto_9fb

    .line 566
    .line 567
    :pswitch_236
    move-object/from16 v20, v0

    .line 568
    .line 569
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 570
    .line 571
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 572
    .line 573
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 574
    .line 575
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 576
    .line 577
    iget-wide v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 578
    .line 579
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 580
    .line 581
    check-cast v9, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 582
    .line 583
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 584
    .line 585
    check-cast v10, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 586
    .line 587
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 588
    .line 589
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 590
    .line 591
    check-cast v11, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 592
    .line 593
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 594
    .line 595
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 596
    .line 597
    move/from16 v23, v0

    .line 598
    .line 599
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 600
    .line 601
    move-object/from16 v24, v0

    .line 602
    .line 603
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 604
    .line 605
    check-cast v0, Ljava/io/File;

    .line 606
    .line 607
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 608
    .line 609
    move-object/from16 v25, v0

    .line 610
    .line 611
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 612
    .line 613
    move-object/from16 v26, v0

    .line 614
    .line 615
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 616
    .line 617
    move-object/from16 v27, v0

    .line 618
    .line 619
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 620
    .line 621
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    move/from16 v19, v2

    .line 625
    .line 626
    move-object/from16 v21, v8

    .line 627
    .line 628
    move-object v1, v13

    .line 629
    move-object v8, v14

    .line 630
    move/from16 v18, v23

    .line 631
    .line 632
    move-object/from16 v14, v24

    .line 633
    .line 634
    move-object v2, v0

    .line 635
    move/from16 v23, v3

    .line 636
    .line 637
    move-object v3, v9

    .line 638
    move-object v13, v10

    .line 639
    move-object/from16 v24, v15

    .line 640
    .line 641
    move-object/from16 v0, v20

    .line 642
    .line 643
    move-wide v9, v6

    .line 644
    move-object v15, v11

    .line 645
    move-object/from16 v11, v25

    .line 646
    .line 647
    move-object/from16 v7, v26

    .line 648
    .line 649
    const/16 v26, 0x1

    .line 650
    .line 651
    goto/16 :goto_955

    .line 652
    .line 653
    :pswitch_28c
    move-object/from16 v20, v0

    .line 654
    .line 655
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 656
    .line 657
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 658
    .line 659
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 660
    .line 661
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 662
    .line 663
    iget-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 664
    .line 665
    check-cast v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 666
    .line 667
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 668
    .line 669
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 670
    .line 671
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 672
    .line 673
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 674
    .line 675
    check-cast v11, Ljava/io/File;

    .line 676
    .line 677
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 678
    .line 679
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 680
    .line 681
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 682
    .line 683
    move/from16 v23, v0

    .line 684
    .line 685
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 686
    .line 687
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 688
    .line 689
    .line 690
    move-object/from16 v24, v7

    .line 691
    .line 692
    move-object/from16 v21, v8

    .line 693
    .line 694
    move-object/from16 v25, v13

    .line 695
    .line 696
    move/from16 v7, v23

    .line 697
    .line 698
    move v8, v2

    .line 699
    move-object v13, v6

    .line 700
    move-object v6, v9

    .line 701
    move-object v2, v15

    .line 702
    move v15, v3

    .line 703
    move-object v3, v14

    .line 704
    move-object v14, v10

    .line 705
    move-wide v9, v4

    .line 706
    const/4 v5, 0x6

    .line 707
    move-object v4, v0

    .line 708
    move-object/from16 v0, v20

    .line 709
    .line 710
    goto/16 :goto_8e2

    .line 711
    .line 712
    :pswitch_2c7
    move-object/from16 v20, v0

    .line 713
    .line 714
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 715
    .line 716
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 717
    .line 718
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 719
    .line 720
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 721
    .line 722
    iget-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 723
    .line 724
    check-cast v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 725
    .line 726
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 727
    .line 728
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 729
    .line 730
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 731
    .line 732
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 733
    .line 734
    check-cast v11, Ljava/io/File;

    .line 735
    .line 736
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 737
    .line 738
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 739
    .line 740
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 741
    .line 742
    move/from16 v23, v0

    .line 743
    .line 744
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 745
    .line 746
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 747
    .line 748
    .line 749
    move v1, v3

    .line 750
    move-object/from16 v21, v8

    .line 751
    .line 752
    move-object v8, v13

    .line 753
    move/from16 v3, v23

    .line 754
    .line 755
    move-object/from16 v23, v0

    .line 756
    .line 757
    move-object/from16 v0, v20

    .line 758
    .line 759
    goto/16 :goto_7d4

    .line 760
    .line 761
    :pswitch_2f8
    move-object/from16 v20, v0

    .line 762
    .line 763
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 764
    .line 765
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 766
    .line 767
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 768
    .line 769
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 770
    .line 771
    iget-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 772
    .line 773
    check-cast v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 774
    .line 775
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 776
    .line 777
    check-cast v7, Ljava/lang/String;

    .line 778
    .line 779
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 780
    .line 781
    check-cast v7, Ljava/lang/String;

    .line 782
    .line 783
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 784
    .line 785
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 786
    .line 787
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 788
    .line 789
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 790
    .line 791
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 792
    .line 793
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 794
    .line 795
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 796
    .line 797
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 798
    .line 799
    check-cast v11, Ljava/io/File;

    .line 800
    .line 801
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 802
    .line 803
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 804
    .line 805
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 806
    .line 807
    move/from16 v23, v0

    .line 808
    .line 809
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 810
    .line 811
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 812
    .line 813
    .line 814
    move-object/from16 v21, v8

    .line 815
    .line 816
    move-object v8, v13

    .line 817
    move-wide/from16 v68, v4

    .line 818
    .line 819
    move-object v4, v0

    .line 820
    move-object v5, v14

    .line 821
    move-object/from16 v0, v20

    .line 822
    .line 823
    move-wide/from16 v13, v68

    .line 824
    .line 825
    goto/16 :goto_729

    .line 826
    .line 827
    :pswitch_33a
    move-object/from16 v20, v0

    .line 828
    .line 829
    iget v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 830
    .line 831
    iget v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 832
    .line 833
    iget v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 834
    .line 835
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 836
    .line 837
    iget-wide v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 838
    .line 839
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 840
    .line 841
    check-cast v9, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 842
    .line 843
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 844
    .line 845
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 846
    .line 847
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 848
    .line 849
    check-cast v11, Ljava/io/File;

    .line 850
    .line 851
    iget-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 852
    .line 853
    iget-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 854
    .line 855
    iget-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 856
    .line 857
    move/from16 v23, v0

    .line 858
    .line 859
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 860
    .line 861
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 862
    .line 863
    .line 864
    move-wide/from16 v34, v4

    .line 865
    .line 866
    move-object/from16 v21, v8

    .line 867
    .line 868
    move-object v5, v15

    .line 869
    move-object v4, v0

    .line 870
    move v8, v2

    .line 871
    move-object v15, v9

    .line 872
    move-object v2, v10

    .line 873
    move-object v9, v13

    .line 874
    move-object/from16 v0, v20

    .line 875
    .line 876
    move v10, v3

    .line 877
    move-object v3, v14

    .line 878
    move-wide v13, v6

    .line 879
    move/from16 v7, v23

    .line 880
    .line 881
    goto/16 :goto_645

    .line 882
    .line 883
    :pswitch_372
    move-object/from16 v20, v0

    .line 884
    .line 885
    iget-wide v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 886
    .line 887
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 888
    .line 889
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 890
    .line 891
    check-cast v0, Ljava/io/File;

    .line 892
    .line 893
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 894
    .line 895
    iget-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 896
    .line 897
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 898
    .line 899
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 900
    .line 901
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 902
    .line 903
    .line 904
    move-object v11, v6

    .line 905
    move-object v6, v0

    .line 906
    move-object/from16 v0, v20

    .line 907
    .line 908
    goto/16 :goto_42f

    .line 909
    .line 910
    :pswitch_38d
    move-object/from16 v20, v0

    .line 911
    .line 912
    iget-wide v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 913
    .line 914
    iget-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 915
    .line 916
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 917
    .line 918
    iget-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 919
    .line 920
    iget-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 921
    .line 922
    iget-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 923
    .line 924
    iget-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 925
    .line 926
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 927
    .line 928
    .line 929
    move-object v11, v7

    .line 930
    move-object v14, v9

    .line 931
    move-object v7, v0

    .line 932
    move-object/from16 v0, v20

    .line 933
    .line 934
    move-wide/from16 v68, v4

    .line 935
    .line 936
    move-object v4, v10

    .line 937
    move-wide/from16 v9, v68

    .line 938
    .line 939
    const/4 v5, 0x1

    .line 940
    goto :goto_3f8

    .line 941
    :pswitch_3ac
    move-object/from16 v20, v0

    .line 942
    .line 943
    invoke-static/range {v20 .. v20}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 944
    .line 945
    .line 946
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->profileEpoch:Ljava/util/concurrent/atomic/AtomicLong;

    .line 947
    .line 948
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 949
    .line 950
    .line 951
    move-result-wide v9

    .line 952
    iget-object v2, v4, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 953
    .line 954
    new-instance v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 955
    .line 956
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 957
    .line 958
    .line 959
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->device:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 960
    .line 961
    iput-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 962
    .line 963
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 964
    .line 965
    .line 966
    move-result-wide v14

    .line 967
    new-instance v7, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 968
    .line 969
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 970
    .line 971
    .line 972
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 973
    .line 974
    .line 975
    sget-object v11, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 976
    .line 977
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 978
    .line 979
    const/4 v5, 0x0

    .line 980
    const/4 v6, 0x4

    .line 981
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 982
    .line 983
    .line 984
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 985
    .line 986
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 987
    .line 988
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 989
    .line 990
    iput-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 991
    .line 992
    iput-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 993
    .line 994
    iput-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 995
    .line 996
    iput-wide v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 997
    .line 998
    const/4 v5, 0x1

    .line 999
    iput v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 1000
    .line 1001
    invoke-static {v11, v0, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v0

    .line 1005
    if-ne v0, v13, :cond_3f1

    .line 1006
    .line 1007
    :goto_3ee
    move-object v1, v13

    .line 1008
    goto/16 :goto_111c

    .line 1009
    .line 1010
    :cond_3f1
    move-object v11, v3

    .line 1011
    move-object v6, v7

    .line 1012
    move-wide/from16 v68, v14

    .line 1013
    .line 1014
    move-object v14, v2

    .line 1015
    move-wide/from16 v2, v68

    .line 1016
    .line 1017
    :goto_3f8
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1018
    .line 1019
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1020
    .line 1021
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1022
    .line 1023
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->jobDir:Ljava/io/File;

    .line 1024
    .line 1025
    if-nez v0, :cond_404

    .line 1026
    .line 1027
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->diagnosticsFallbackDir:Ljava/io/File;

    .line 1028
    .line 1029
    :cond_404
    if-eqz v0, :cond_48f

    .line 1030
    .line 1031
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 1032
    .line 1033
    .line 1034
    sget-object v7, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1035
    .line 1036
    new-instance v15, Lcom/xuannguyen/cmtoppo/MainViewModel$checkWorker$1;

    .line 1037
    .line 1038
    const/4 v5, 0x0

    .line 1039
    invoke-direct {v15, v1, v0, v14, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$checkWorker$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/coroutines/Continuation;)V

    .line 1040
    .line 1041
    .line 1042
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 1043
    .line 1044
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1045
    .line 1046
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1047
    .line 1048
    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1049
    .line 1050
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1051
    .line 1052
    iput-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 1053
    .line 1054
    iput-wide v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 1055
    .line 1056
    const/4 v0, 0x2

    .line 1057
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 1058
    .line 1059
    invoke-static {v7, v15, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    if-ne v0, v13, :cond_429

    .line 1064
    .line 1065
    goto :goto_3ee

    .line 1066
    :cond_429
    move-wide/from16 v68, v9

    .line 1067
    .line 1068
    move-object v9, v4

    .line 1069
    move-wide/from16 v4, v68

    .line 1070
    .line 1071
    move-object v7, v14

    .line 1072
    :goto_42f
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/LogTailResult;

    .line 1073
    .line 1074
    iget-boolean v10, v0, Lcom/xuannguyen/cmtoppo/core/LogTailResult;->changed:Z

    .line 1075
    .line 1076
    if-eqz v10, :cond_486

    .line 1077
    .line 1078
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v10

    .line 1082
    instance-of v14, v10, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1083
    .line 1084
    if-eqz v14, :cond_440

    .line 1085
    .line 1086
    check-cast v10, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1087
    .line 1088
    goto :goto_441

    .line 1089
    :cond_440
    const/4 v10, 0x0

    .line 1090
    :goto_441
    if-eqz v10, :cond_480

    .line 1091
    .line 1092
    const/4 v14, 0x0

    .line 1093
    invoke-virtual {v10, v14, v14}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v10

    .line 1097
    if-eqz v10, :cond_480

    .line 1098
    .line 1099
    :try_start_44a
    invoke-virtual {v10}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v14
    :try_end_44e
    .catchall {:try_start_44a .. :try_end_44e} :catchall_473

    .line 1103
    :try_start_44e
    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/LogTailResult;->mappedWorker:Ljava/lang/String;

    .line 1104
    .line 1105
    move-wide/from16 v23, v2

    .line 1106
    .line 1107
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->mappedWorker$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 1108
    .line 1109
    invoke-virtual {v2, v15}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 1110
    .line 1111
    .line 1112
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/LogTailResult;->mappedImages:Ljava/util/Set;

    .line 1113
    .line 1114
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->mappedImages$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 1115
    .line 1116
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 1117
    .line 1118
    .line 1119
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/LogTailResult;->lines:Ljava/util/List;

    .line 1120
    .line 1121
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->logs$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 1122
    .line 1123
    invoke-virtual {v2, v0}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V
    :try_end_465
    .catchall {:try_start_44e .. :try_end_465} :catchall_475

    .line 1124
    .line 1125
    .line 1126
    :try_start_465
    invoke-static {v14}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_468
    .catchall {:try_start_465 .. :try_end_468} :catchall_473

    .line 1127
    .line 1128
    .line 1129
    invoke-virtual {v10}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 1130
    .line 1131
    .line 1132
    move-result-object v0

    .line 1133
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 1134
    .line 1135
    .line 1136
    invoke-virtual {v10}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 1137
    .line 1138
    .line 1139
    goto :goto_488

    .line 1140
    :catchall_473
    move-exception v0

    .line 1141
    goto :goto_47a

    .line 1142
    :catchall_475
    move-exception v0

    .line 1143
    :try_start_476
    invoke-static {v14}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 1144
    .line 1145
    .line 1146
    throw v0
    :try_end_47a
    .catchall {:try_start_476 .. :try_end_47a} :catchall_473

    .line 1147
    :goto_47a
    :try_start_47a
    throw v0
    :try_end_47b
    .catchall {:try_start_47a .. :try_end_47b} :catchall_47b

    .line 1148
    :catchall_47b
    move-exception v0

    .line 1149
    invoke-virtual {v10}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 1150
    .line 1151
    .line 1152
    throw v0

    .line 1153
    :cond_480
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1154
    .line 1155
    .line 1156
    const/16 v18, 0x0

    .line 1157
    .line 1158
    return-object v18

    .line 1159
    :cond_486
    move-wide/from16 v23, v2

    .line 1160
    .line 1161
    :goto_488
    move-wide v14, v4

    .line 1162
    move-object v2, v9

    .line 1163
    move-wide/from16 v4, v23

    .line 1164
    .line 1165
    :goto_48c
    move-object v0, v6

    .line 1166
    move-object v9, v11

    .line 1167
    goto :goto_497

    .line 1168
    :cond_48f
    move-wide/from16 v68, v2

    .line 1169
    .line 1170
    move-object v2, v4

    .line 1171
    move-wide/from16 v4, v68

    .line 1172
    .line 1173
    move-object v7, v14

    .line 1174
    move-wide v14, v9

    .line 1175
    goto :goto_48c

    .line 1176
    :goto_497
    iget-object v3, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1177
    .line 1178
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1179
    .line 1180
    iget-object v10, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->jobDir:Ljava/io/File;

    .line 1181
    .line 1182
    if-eqz v10, :cond_4a3

    .line 1183
    .line 1184
    iget-boolean v6, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasJob:Z

    .line 1185
    .line 1186
    if-nez v6, :cond_4af

    .line 1187
    .line 1188
    :cond_4a3
    move-object v6, v1

    .line 1189
    move-object/from16 v23, v2

    .line 1190
    .line 1191
    move-wide v1, v4

    .line 1192
    move-object/from16 v21, v8

    .line 1193
    .line 1194
    move-object v11, v9

    .line 1195
    move-wide v4, v14

    .line 1196
    move-object v14, v0

    .line 1197
    move-object v15, v7

    .line 1198
    goto/16 :goto_128c

    .line 1199
    .line 1200
    :cond_4af
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->getEffectiveCleanRecovery()Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v3

    .line 1204
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getUsesUeFlowUi()Z

    .line 1205
    .line 1206
    .line 1207
    move-result v6

    .line 1208
    if-eqz v6, :cond_4df

    .line 1209
    .line 1210
    iget-object v6, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1211
    .line 1212
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1213
    .line 1214
    iget-boolean v11, v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->completedSession:Z

    .line 1215
    .line 1216
    if-nez v11, :cond_4df

    .line 1217
    .line 1218
    iget-boolean v11, v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineOwned:Z

    .line 1219
    .line 1220
    if-nez v11, :cond_4c9

    .line 1221
    .line 1222
    iget-boolean v11, v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasProbeBoot:Z

    .line 1223
    .line 1224
    if-eqz v11, :cond_4df

    .line 1225
    .line 1226
    :cond_4c9
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 1227
    .line 1228
    sget-object v11, Lcom/xuannguyen/cmtoppo/core/EngineResume;->TARGET_UNCOMMITTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 1229
    .line 1230
    if-eq v6, v11, :cond_4df

    .line 1231
    .line 1232
    iget-boolean v6, v2, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->launching:Z

    .line 1233
    .line 1234
    if-nez v6, :cond_4df

    .line 1235
    .line 1236
    iget-boolean v6, v2, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->busy:Z

    .line 1237
    .line 1238
    if-nez v6, :cond_4df

    .line 1239
    .line 1240
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isActive()Z

    .line 1241
    .line 1242
    .line 1243
    move-result v6

    .line 1244
    if-nez v6, :cond_4df

    .line 1245
    .line 1246
    const/4 v11, 0x1

    .line 1247
    goto :goto_4e0

    .line 1248
    :cond_4df
    const/4 v11, 0x0

    .line 1249
    :goto_4e0
    iget-object v6, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1250
    .line 1251
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1252
    .line 1253
    move-object/from16 p1, v3

    .line 1254
    .line 1255
    iget-boolean v3, v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->completedSession:Z

    .line 1256
    .line 1257
    if-nez v3, :cond_512

    .line 1258
    .line 1259
    iget-boolean v3, v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineOwned:Z

    .line 1260
    .line 1261
    if-nez v3, :cond_512

    .line 1262
    .line 1263
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isActive()Z

    .line 1264
    .line 1265
    .line 1266
    move-result v3

    .line 1267
    if-nez v3, :cond_512

    .line 1268
    .line 1269
    iget-boolean v3, v2, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->launching:Z

    .line 1270
    .line 1271
    if-nez v3, :cond_512

    .line 1272
    .line 1273
    iget-boolean v3, v2, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->busy:Z

    .line 1274
    .line 1275
    if-nez v3, :cond_512

    .line 1276
    .line 1277
    iget-boolean v3, v2, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->checksBusy:Z

    .line 1278
    .line 1279
    if-nez v3, :cond_512

    .line 1280
    .line 1281
    iget-object v3, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1282
    .line 1283
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1284
    .line 1285
    iget-boolean v6, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasWorkerRequested:Z

    .line 1286
    .line 1287
    if-nez v6, :cond_510

    .line 1288
    .line 1289
    iget-boolean v6, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasQuarantineRequested:Z

    .line 1290
    .line 1291
    if-nez v6, :cond_510

    .line 1292
    .line 1293
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->rawStatusJsonText:Ljava/lang/String;

    .line 1294
    .line 1295
    if-eqz v3, :cond_512

    .line 1296
    .line 1297
    :cond_510
    const/4 v3, 0x1

    .line 1298
    goto :goto_513

    .line 1299
    :cond_512
    const/4 v3, 0x0

    .line 1300
    :goto_513
    invoke-virtual {v10}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v6

    .line 1304
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1305
    .line 1306
    .line 1307
    move/from16 v20, v3

    .line 1308
    .line 1309
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 1310
    .line 1311
    move-object/from16 v23, v2

    .line 1312
    .line 1313
    iget-object v2, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1314
    .line 1315
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1316
    .line 1317
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->rawStatusJsonText:Ljava/lang/String;

    .line 1318
    .line 1319
    invoke-static {v6, v3, v2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->preAdmissionProbeKey(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v2

    .line 1323
    iget-object v3, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1324
    .line 1325
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1326
    .line 1327
    iget-boolean v6, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineOwned:Z

    .line 1328
    .line 1329
    if-nez v6, :cond_571

    .line 1330
    .line 1331
    iget-boolean v6, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasWorkerRequested:Z

    .line 1332
    .line 1333
    if-nez v6, :cond_571

    .line 1334
    .line 1335
    iget-boolean v3, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasQuarantineRequested:Z

    .line 1336
    .line 1337
    if-nez v3, :cond_571

    .line 1338
    .line 1339
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v3

    .line 1343
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1344
    .line 1345
    if-ne v3, v6, :cond_571

    .line 1346
    .line 1347
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->lastTerminalProbeKey:Ljava/lang/String;

    .line 1348
    .line 1349
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1350
    .line 1351
    .line 1352
    move-result v3

    .line 1353
    if-lez v3, :cond_571

    .line 1354
    .line 1355
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->lastTerminalProbeKey:Ljava/lang/String;

    .line 1356
    .line 1357
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1358
    .line 1359
    .line 1360
    move-result v3

    .line 1361
    if-eqz v3, :cond_571

    .line 1362
    .line 1363
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->nowMillis:Lkotlin/jvm/functions/Function0;

    .line 1364
    .line 1365
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v3

    .line 1369
    check-cast v3, Ljava/lang/Number;

    .line 1370
    .line 1371
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 1372
    .line 1373
    .line 1374
    move-result-wide v24

    .line 1375
    move-object v6, v2

    .line 1376
    iget-wide v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->lastTerminalProbeAtMs:J

    .line 1377
    .line 1378
    sub-long v24, v24, v2

    .line 1379
    .line 1380
    const-wide/16 v2, 0x0

    .line 1381
    .line 1382
    cmp-long v2, v2, v24

    .line 1383
    .line 1384
    if-gtz v2, :cond_572

    .line 1385
    .line 1386
    const-wide/16 v2, 0x7530

    .line 1387
    .line 1388
    cmp-long v2, v24, v2

    .line 1389
    .line 1390
    if-gez v2, :cond_572

    .line 1391
    .line 1392
    const/4 v2, 0x1

    .line 1393
    goto :goto_573

    .line 1394
    :cond_571
    move-object v6, v2

    .line 1395
    :cond_572
    const/4 v2, 0x0

    .line 1396
    :goto_573
    if-nez v11, :cond_58c

    .line 1397
    .line 1398
    if-eqz v20, :cond_578

    .line 1399
    .line 1400
    goto :goto_58c

    .line 1401
    :cond_578
    move/from16 v37, v2

    .line 1402
    .line 1403
    move-wide/from16 v34, v4

    .line 1404
    .line 1405
    move-object v2, v7

    .line 1406
    move-object/from16 v21, v8

    .line 1407
    .line 1408
    move-object/from16 v18, v9

    .line 1409
    .line 1410
    move/from16 v29, v11

    .line 1411
    .line 1412
    move-object v8, v13

    .line 1413
    move-wide/from16 v32, v14

    .line 1414
    .line 1415
    move/from16 v36, v20

    .line 1416
    .line 1417
    move-object v14, v0

    .line 1418
    move-object v13, v6

    .line 1419
    goto/16 :goto_74d

    .line 1420
    .line 1421
    :cond_58c
    :goto_58c
    if-nez v2, :cond_578

    .line 1422
    .line 1423
    iget-object v3, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1424
    .line 1425
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1426
    .line 1427
    iget-object v1, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1428
    .line 1429
    check-cast v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 1430
    .line 1431
    move-object/from16 v19, v8

    .line 1432
    .line 1433
    move-object/from16 v24, v13

    .line 1434
    .line 1435
    move/from16 v8, v20

    .line 1436
    .line 1437
    move/from16 v20, v2

    .line 1438
    .line 1439
    move-object v13, v6

    .line 1440
    move-object/from16 v2, v23

    .line 1441
    .line 1442
    const/16 v23, 0x1

    .line 1443
    .line 1444
    move-object v6, v3

    .line 1445
    move-object v3, v1

    .line 1446
    move-object/from16 v1, p0

    .line 1447
    .line 1448
    invoke-virtual/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->toLiveState(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)Lcom/xuannguyen/cmtoppo/core/SessionLiveState;

    .line 1449
    .line 1450
    .line 1451
    move-result-object v3

    .line 1452
    move-object v1, v2

    .line 1453
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1454
    .line 1455
    .line 1456
    invoke-static {v6, v3}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->project(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionLiveState;)Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v2

    .line 1460
    iget-object v3, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1461
    .line 1462
    check-cast v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 1463
    .line 1464
    iget v6, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 1465
    .line 1466
    move-object/from16 p1, v3

    .line 1467
    .line 1468
    iget-object v3, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1469
    .line 1470
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 1471
    .line 1472
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->serviceReceipt:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1473
    .line 1474
    if-eqz v3, :cond_5c8

    .line 1475
    .line 1476
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 1477
    .line 1478
    :goto_5c5
    move-object/from16 v25, v3

    .line 1479
    .line 1480
    goto :goto_5cb

    .line 1481
    :cond_5c8
    sget-object v3, Lcom/xuannguyen/cmtoppo/service/Access;->None:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 1482
    .line 1483
    goto :goto_5c5

    .line 1484
    :goto_5cb
    iget-boolean v3, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootStateAllowedForProfile:Z

    .line 1485
    .line 1486
    move/from16 v26, v3

    .line 1487
    .line 1488
    iget-wide v2, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->bootWaitSeconds:J

    .line 1489
    .line 1490
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 1491
    .line 1492
    iput-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1493
    .line 1494
    iput-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1495
    .line 1496
    iput-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1497
    .line 1498
    move-object/from16 v27, v1

    .line 1499
    .line 1500
    const/4 v1, 0x0

    .line 1501
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1502
    .line 1503
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 1504
    .line 1505
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 1506
    .line 1507
    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 1508
    .line 1509
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 1510
    .line 1511
    iput-wide v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 1512
    .line 1513
    iput-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 1514
    .line 1515
    iput v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 1516
    .line 1517
    iput v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 1518
    .line 1519
    move/from16 v1, v20

    .line 1520
    .line 1521
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 1522
    .line 1523
    move-object/from16 v20, v0

    .line 1524
    .line 1525
    const/4 v0, 0x3

    .line 1526
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 1527
    .line 1528
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 1529
    .line 1530
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1531
    .line 1532
    move-object/from16 v28, v0

    .line 1533
    .line 1534
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$executeWorkerProbe$2;

    .line 1535
    .line 1536
    move/from16 v29, v11

    .line 1537
    .line 1538
    const/4 v11, 0x0

    .line 1539
    move-wide/from16 v30, v4

    .line 1540
    .line 1541
    move v4, v6

    .line 1542
    const/4 v6, 0x0

    .line 1543
    move-object/from16 v5, p1

    .line 1544
    .line 1545
    move/from16 v37, v1

    .line 1546
    .line 1547
    move/from16 v36, v8

    .line 1548
    .line 1549
    move-object/from16 v18, v9

    .line 1550
    .line 1551
    move-wide/from16 v32, v14

    .line 1552
    .line 1553
    move-object/from16 v21, v19

    .line 1554
    .line 1555
    move-object/from16 v14, v20

    .line 1556
    .line 1557
    move/from16 v8, v26

    .line 1558
    .line 1559
    move-object/from16 v23, v27

    .line 1560
    .line 1561
    move-object/from16 v15, v28

    .line 1562
    .line 1563
    move-wide/from16 v34, v30

    .line 1564
    .line 1565
    move-object/from16 v1, p0

    .line 1566
    .line 1567
    move-wide/from16 v68, v2

    .line 1568
    .line 1569
    move-object v2, v7

    .line 1570
    move-object v3, v10

    .line 1571
    move-object/from16 v7, v25

    .line 1572
    .line 1573
    move-wide/from16 v9, v68

    .line 1574
    .line 1575
    invoke-direct/range {v0 .. v11}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$executeWorkerProbe$2;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;ILcom/xuannguyen/cmtoppo/DeviceInfo;ZLcom/xuannguyen/cmtoppo/service/Access;ZJLkotlin/coroutines/Continuation;)V

    .line 1576
    .line 1577
    .line 1578
    move-object v10, v3

    .line 1579
    invoke-static {v15, v0, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1580
    .line 1581
    .line 1582
    move-result-object v0

    .line 1583
    move-object/from16 v9, v24

    .line 1584
    .line 1585
    if-ne v0, v9, :cond_635

    .line 1586
    .line 1587
    move-object v1, v9

    .line 1588
    goto/16 :goto_111c

    .line 1589
    .line 1590
    :cond_635
    move-object v5, v2

    .line 1591
    move-object v2, v10

    .line 1592
    move-object v15, v13

    .line 1593
    move-object v11, v14

    .line 1594
    move-object/from16 v3, v18

    .line 1595
    .line 1596
    move-object/from16 v4, v23

    .line 1597
    .line 1598
    move/from16 v10, v29

    .line 1599
    .line 1600
    move-wide/from16 v13, v32

    .line 1601
    .line 1602
    move/from16 v8, v36

    .line 1603
    .line 1604
    move/from16 v7, v37

    .line 1605
    .line 1606
    :goto_645
    check-cast v0, Lkotlin/Triple;

    .line 1607
    .line 1608
    iget-object v6, v0, Lkotlin/Triple;->first:Ljava/lang/Object;

    .line 1609
    .line 1610
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1611
    .line 1612
    move-object/from16 p1, v2

    .line 1613
    .line 1614
    iget-object v2, v0, Lkotlin/Triple;->second:Ljava/lang/Object;

    .line 1615
    .line 1616
    check-cast v2, Ljava/lang/String;

    .line 1617
    .line 1618
    iget-object v0, v0, Lkotlin/Triple;->third:Ljava/lang/Object;

    .line 1619
    .line 1620
    check-cast v0, Ljava/lang/String;

    .line 1621
    .line 1622
    move-object/from16 p2, v0

    .line 1623
    .line 1624
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1625
    .line 1626
    .line 1627
    move-result-object v0

    .line 1628
    if-ne v6, v0, :cond_66d

    .line 1629
    .line 1630
    if-eqz v2, :cond_66a

    .line 1631
    .line 1632
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 1633
    .line 1634
    .line 1635
    move-result-object v0

    .line 1636
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1637
    .line 1638
    .line 1639
    move-result v0

    .line 1640
    if-nez v0, :cond_66a

    .line 1641
    .line 1642
    goto :goto_66d

    .line 1643
    :cond_66a
    const/16 v18, 0x0

    .line 1644
    .line 1645
    goto :goto_66f

    .line 1646
    :cond_66d
    :goto_66d
    const/16 v18, 0x1

    .line 1647
    .line 1648
    :goto_66f
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 1649
    .line 1650
    .line 1651
    move-result-object v0

    .line 1652
    move-object/from16 v23, v3

    .line 1653
    .line 1654
    instance-of v3, v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1655
    .line 1656
    if-eqz v3, :cond_67c

    .line 1657
    .line 1658
    check-cast v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1659
    .line 1660
    goto :goto_67d

    .line 1661
    :cond_67c
    const/4 v0, 0x0

    .line 1662
    :goto_67d
    if-eqz v0, :cond_747

    .line 1663
    .line 1664
    const/4 v3, 0x0

    .line 1665
    invoke-virtual {v0, v3, v3}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1666
    .line 1667
    .line 1668
    move-result-object v24

    .line 1669
    if-eqz v24, :cond_747

    .line 1670
    .line 1671
    :try_start_686
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 1672
    .line 1673
    .line 1674
    move-result-object v3
    :try_end_68a
    .catchall {:try_start_686 .. :try_end_68a} :catchall_73a

    .line 1675
    if-eqz v2, :cond_691

    .line 1676
    .line 1677
    :try_start_68c
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->engineBootStamp$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 1678
    .line 1679
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 1680
    .line 1681
    .line 1682
    :cond_691
    invoke-virtual {v1, v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->setWorkerObservation(Lcom/xuannguyen/cmtoppo/core/WorkerObservation;)V
    :try_end_694
    .catchall {:try_start_68c .. :try_end_694} :catchall_73c

    .line 1683
    .line 1684
    .line 1685
    :try_start_694
    invoke-static {v3}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_697
    .catchall {:try_start_694 .. :try_end_697} :catchall_73a

    .line 1686
    .line 1687
    .line 1688
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 1689
    .line 1690
    .line 1691
    move-result-object v0

    .line 1692
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 1693
    .line 1694
    .line 1695
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 1696
    .line 1697
    .line 1698
    if-nez v18, :cond_6b7

    .line 1699
    .line 1700
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1701
    .line 1702
    .line 1703
    move v1, v10

    .line 1704
    move v10, v7

    .line 1705
    move-object v7, v15

    .line 1706
    move v15, v1

    .line 1707
    move-object v2, v4

    .line 1708
    move-object v3, v5

    .line 1709
    move-wide v4, v13

    .line 1710
    move-object/from16 v1, v23

    .line 1711
    .line 1712
    move-object/from16 v14, p1

    .line 1713
    .line 1714
    move v13, v8

    .line 1715
    move-object v8, v9

    .line 1716
    move-object/from16 v9, p2

    .line 1717
    .line 1718
    goto/16 :goto_806

    .line 1719
    .line 1720
    :cond_6b7
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 1721
    .line 1722
    .line 1723
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1724
    .line 1725
    move-object v2, v0

    .line 1726
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 1727
    .line 1728
    move-object v3, v2

    .line 1729
    move-object v2, v5

    .line 1730
    const/4 v5, 0x0

    .line 1731
    const/4 v6, 0x0

    .line 1732
    move-object/from16 v41, v3

    .line 1733
    .line 1734
    move-object/from16 v25, v9

    .line 1735
    .line 1736
    move/from16 v26, v10

    .line 1737
    .line 1738
    move/from16 v40, v18

    .line 1739
    .line 1740
    move-object/from16 v3, v23

    .line 1741
    .line 1742
    move-object/from16 v9, p1

    .line 1743
    .line 1744
    move-object/from16 v10, p2

    .line 1745
    .line 1746
    move/from16 v18, v7

    .line 1747
    .line 1748
    move/from16 v23, v8

    .line 1749
    .line 1750
    move-wide/from16 v7, v34

    .line 1751
    .line 1752
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 1753
    .line 1754
    .line 1755
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 1756
    .line 1757
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1758
    .line 1759
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1760
    .line 1761
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1762
    .line 1763
    const/4 v5, 0x0

    .line 1764
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1765
    .line 1766
    iput-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 1767
    .line 1768
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 1769
    .line 1770
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 1771
    .line 1772
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 1773
    .line 1774
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1775
    .line 1776
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1777
    .line 1778
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 1779
    .line 1780
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 1781
    .line 1782
    iput-wide v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 1783
    .line 1784
    iput-wide v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 1785
    .line 1786
    move/from16 v5, v26

    .line 1787
    .line 1788
    iput v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 1789
    .line 1790
    move/from16 v6, v23

    .line 1791
    .line 1792
    iput v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 1793
    .line 1794
    move/from16 v7, v18

    .line 1795
    .line 1796
    iput v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 1797
    .line 1798
    move/from16 v8, v40

    .line 1799
    .line 1800
    iput v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 1801
    .line 1802
    const/4 v8, 0x4

    .line 1803
    iput v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 1804
    .line 1805
    move-object/from16 v8, v41

    .line 1806
    .line 1807
    invoke-static {v8, v0, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1808
    .line 1809
    .line 1810
    move-result-object v0

    .line 1811
    move-object/from16 v8, v25

    .line 1812
    .line 1813
    if-ne v0, v8, :cond_719

    .line 1814
    .line 1815
    :goto_716
    move-object v1, v8

    .line 1816
    goto/16 :goto_111c

    .line 1817
    .line 1818
    :cond_719
    move/from16 v23, v5

    .line 1819
    .line 1820
    move-object v5, v3

    .line 1821
    move/from16 v3, v23

    .line 1822
    .line 1823
    move-object/from16 v23, v10

    .line 1824
    .line 1825
    move-object v10, v9

    .line 1826
    move-object/from16 v9, v23

    .line 1827
    .line 1828
    move/from16 v23, v7

    .line 1829
    .line 1830
    move-object v7, v15

    .line 1831
    move-object v15, v2

    .line 1832
    move v2, v6

    .line 1833
    move-object v6, v11

    .line 1834
    :goto_729
    iput-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1835
    .line 1836
    move-object v1, v15

    .line 1837
    move v15, v3

    .line 1838
    move-object v3, v1

    .line 1839
    move-object v1, v5

    .line 1840
    move-wide/from16 v68, v13

    .line 1841
    .line 1842
    move v13, v2

    .line 1843
    move-object v2, v4

    .line 1844
    move-object v14, v10

    .line 1845
    move-wide/from16 v4, v68

    .line 1846
    .line 1847
    move/from16 v10, v23

    .line 1848
    .line 1849
    goto/16 :goto_806

    .line 1850
    .line 1851
    :catchall_73a
    move-exception v0

    .line 1852
    goto :goto_741

    .line 1853
    :catchall_73c
    move-exception v0

    .line 1854
    :try_start_73d
    invoke-static {v3}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 1855
    .line 1856
    .line 1857
    throw v0
    :try_end_741
    .catchall {:try_start_73d .. :try_end_741} :catchall_73a

    .line 1858
    :goto_741
    :try_start_741
    throw v0
    :try_end_742
    .catchall {:try_start_741 .. :try_end_742} :catchall_742

    .line 1859
    :catchall_742
    move-exception v0

    .line 1860
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 1861
    .line 1862
    .line 1863
    throw v0

    .line 1864
    :cond_747
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1865
    .line 1866
    .line 1867
    :goto_74a
    const/16 v20, 0x0

    .line 1868
    .line 1869
    return-object v20

    .line 1870
    :goto_74d
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isRetryableAbortOrReboot()Z

    .line 1871
    .line 1872
    .line 1873
    move-result v0

    .line 1874
    const-string v9, ""

    .line 1875
    .line 1876
    if-eqz v0, :cond_7f2

    .line 1877
    .line 1878
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1879
    .line 1880
    .line 1881
    move-result-object v0

    .line 1882
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1883
    .line 1884
    if-ne v0, v3, :cond_7f2

    .line 1885
    .line 1886
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 1887
    .line 1888
    .line 1889
    move-result-object v0

    .line 1890
    instance-of v3, v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1891
    .line 1892
    if-eqz v3, :cond_769

    .line 1893
    .line 1894
    move-object v11, v0

    .line 1895
    check-cast v11, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1896
    .line 1897
    goto :goto_76a

    .line 1898
    :cond_769
    const/4 v11, 0x0

    .line 1899
    :goto_76a
    if-eqz v11, :cond_7ed

    .line 1900
    .line 1901
    const/4 v5, 0x0

    .line 1902
    invoke-virtual {v11, v5, v5}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 1903
    .line 1904
    .line 1905
    move-result-object v3

    .line 1906
    if-eqz v3, :cond_7ed

    .line 1907
    .line 1908
    :try_start_773
    invoke-virtual {v3}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 1909
    .line 1910
    .line 1911
    move-result-object v4
    :try_end_777
    .catchall {:try_start_773 .. :try_end_777} :catchall_7e0

    .line 1912
    :try_start_777
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1913
    .line 1914
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->setWorkerObservation(Lcom/xuannguyen/cmtoppo/core/WorkerObservation;)V
    :try_end_77c
    .catchall {:try_start_777 .. :try_end_77c} :catchall_7e2

    .line 1915
    .line 1916
    .line 1917
    :try_start_77c
    invoke-static {v4}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_77f
    .catchall {:try_start_77c .. :try_end_77f} :catchall_7e0

    .line 1918
    .line 1919
    .line 1920
    invoke-virtual {v3}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 1921
    .line 1922
    .line 1923
    move-result-object v0

    .line 1924
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 1925
    .line 1926
    .line 1927
    invoke-virtual {v3}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 1928
    .line 1929
    .line 1930
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 1931
    .line 1932
    .line 1933
    sget-object v7, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 1934
    .line 1935
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 1936
    .line 1937
    const/4 v5, 0x0

    .line 1938
    const/4 v6, 0x2

    .line 1939
    move-object/from16 v3, v18

    .line 1940
    .line 1941
    move-object/from16 v4, v23

    .line 1942
    .line 1943
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 1944
    .line 1945
    .line 1946
    move-object v15, v2

    .line 1947
    move-object v11, v3

    .line 1948
    move-object v2, v4

    .line 1949
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 1950
    .line 1951
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 1952
    .line 1953
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1954
    .line 1955
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1956
    .line 1957
    const/4 v5, 0x0

    .line 1958
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1959
    .line 1960
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 1961
    .line 1962
    iput-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 1963
    .line 1964
    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 1965
    .line 1966
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 1967
    .line 1968
    move-wide/from16 v4, v32

    .line 1969
    .line 1970
    iput-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 1971
    .line 1972
    move-object/from16 v23, v2

    .line 1973
    .line 1974
    move-wide/from16 v1, v34

    .line 1975
    .line 1976
    iput-wide v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 1977
    .line 1978
    move/from16 v1, v29

    .line 1979
    .line 1980
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 1981
    .line 1982
    move/from16 v2, v36

    .line 1983
    .line 1984
    iput v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 1985
    .line 1986
    move/from16 v3, v37

    .line 1987
    .line 1988
    iput v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 1989
    .line 1990
    const/4 v6, 0x5

    .line 1991
    iput v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 1992
    .line 1993
    invoke-static {v7, v0, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1994
    .line 1995
    .line 1996
    move-result-object v0

    .line 1997
    if-ne v0, v8, :cond_7d0

    .line 1998
    .line 1999
    goto/16 :goto_716

    .line 2000
    .line 2001
    :cond_7d0
    move-object v7, v13

    .line 2002
    move-object v6, v14

    .line 2003
    move-object v14, v11

    .line 2004
    move-object v11, v6

    .line 2005
    :goto_7d4
    iput-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2006
    .line 2007
    move-object v13, v15

    .line 2008
    move v15, v1

    .line 2009
    move-object v1, v14

    .line 2010
    move-object v14, v10

    .line 2011
    move v10, v3

    .line 2012
    move-object v3, v13

    .line 2013
    :goto_7dc
    move v13, v2

    .line 2014
    move-object/from16 v2, v23

    .line 2015
    .line 2016
    goto :goto_806

    .line 2017
    :catchall_7e0
    move-exception v0

    .line 2018
    goto :goto_7e7

    .line 2019
    :catchall_7e2
    move-exception v0

    .line 2020
    :try_start_7e3
    invoke-static {v4}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 2021
    .line 2022
    .line 2023
    throw v0
    :try_end_7e7
    .catchall {:try_start_7e3 .. :try_end_7e7} :catchall_7e0

    .line 2024
    :goto_7e7
    :try_start_7e7
    throw v0
    :try_end_7e8
    .catchall {:try_start_7e7 .. :try_end_7e8} :catchall_7e8

    .line 2025
    :catchall_7e8
    move-exception v0

    .line 2026
    invoke-virtual {v3}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 2027
    .line 2028
    .line 2029
    throw v0

    .line 2030
    :cond_7ed
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2031
    .line 2032
    .line 2033
    goto/16 :goto_74a

    .line 2034
    .line 2035
    :cond_7f2
    move-object v15, v2

    .line 2036
    move-object/from16 v11, v18

    .line 2037
    .line 2038
    move/from16 v1, v29

    .line 2039
    .line 2040
    move-wide/from16 v4, v32

    .line 2041
    .line 2042
    move/from16 v2, v36

    .line 2043
    .line 2044
    move/from16 v3, v37

    .line 2045
    .line 2046
    move-object v7, v15

    .line 2047
    move v15, v1

    .line 2048
    move-object v1, v11

    .line 2049
    move-object v11, v14

    .line 2050
    move-object v14, v10

    .line 2051
    move v10, v3

    .line 2052
    move-object v3, v7

    .line 2053
    move-object v7, v13

    .line 2054
    goto :goto_7dc

    .line 2055
    :goto_806
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2056
    .line 2057
    .line 2058
    move-result-wide v23

    .line 2059
    new-instance v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2060
    .line 2061
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 2062
    .line 2063
    .line 2064
    iget-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2065
    .line 2066
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 2067
    .line 2068
    move-object/from16 p1, v0

    .line 2069
    .line 2070
    iget-object v0, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2071
    .line 2072
    check-cast v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2073
    .line 2074
    move-wide/from16 v42, v4

    .line 2075
    .line 2076
    move-object/from16 v25, v8

    .line 2077
    .line 2078
    move/from16 v18, v10

    .line 2079
    .line 2080
    move-wide/from16 v4, v23

    .line 2081
    .line 2082
    move-object v8, v1

    .line 2083
    move-object v10, v3

    .line 2084
    move/from16 v23, v13

    .line 2085
    .line 2086
    move-object/from16 v1, p0

    .line 2087
    .line 2088
    move-object v3, v0

    .line 2089
    move-object v13, v6

    .line 2090
    move-object/from16 v6, p1

    .line 2091
    .line 2092
    invoke-virtual/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->toLiveState(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)Lcom/xuannguyen/cmtoppo/core/SessionLiveState;

    .line 2093
    .line 2094
    .line 2095
    move-result-object v0

    .line 2096
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2097
    .line 2098
    .line 2099
    invoke-static {v6, v0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->project(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionLiveState;)Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 2100
    .line 2101
    .line 2102
    move-result-object v0

    .line 2103
    iput-object v0, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2104
    .line 2105
    iget-boolean v0, v2, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->cmtopus:Z

    .line 2106
    .line 2107
    if-eqz v0, :cond_883

    .line 2108
    .line 2109
    const-string v0, "done"

    .line 2110
    .line 2111
    if-eqz v14, :cond_883

    .line 2112
    .line 2113
    :try_start_840
    new-instance v3, Ljava/io/File;

    .line 2114
    .line 2115
    invoke-direct {v3, v14, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 2116
    .line 2117
    .line 2118
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 2119
    .line 2120
    .line 2121
    move-result-object v0

    .line 2122
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 2123
    .line 2124
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 2125
    .line 2126
    .line 2127
    move-result-object v3

    .line 2128
    invoke-static {v0, v3}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 2129
    .line 2130
    .line 2131
    move-result v0

    .line 2132
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2133
    .line 2134
    .line 2135
    move-result-object v0
    :try_end_857
    .catchall {:try_start_840 .. :try_end_857} :catchall_858

    .line 2136
    goto :goto_85d

    .line 2137
    :catchall_858
    move-exception v0

    .line 2138
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 2139
    .line 2140
    .line 2141
    move-result-object v0

    .line 2142
    :goto_85d
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2143
    .line 2144
    instance-of v6, v0, Lkotlin/Result$Failure;

    .line 2145
    .line 2146
    if-eqz v6, :cond_864

    .line 2147
    .line 2148
    move-object v0, v3

    .line 2149
    :cond_864
    check-cast v0, Ljava/lang/Boolean;

    .line 2150
    .line 2151
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2152
    .line 2153
    .line 2154
    move-result v0

    .line 2155
    if-eqz v0, :cond_883

    .line 2156
    .line 2157
    iget-object v0, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2158
    .line 2159
    check-cast v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2160
    .line 2161
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 2162
    .line 2163
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 2164
    .line 2165
    .line 2166
    move-result v0

    .line 2167
    if-nez v0, :cond_88b

    .line 2168
    .line 2169
    iget-object v0, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2170
    .line 2171
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 2172
    .line 2173
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 2174
    .line 2175
    sget-object v3, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 2176
    .line 2177
    if-ne v0, v3, :cond_883

    .line 2178
    .line 2179
    goto :goto_88b

    .line 2180
    :cond_883
    move-object/from16 v24, v7

    .line 2181
    .line 2182
    move-object/from16 v7, v25

    .line 2183
    .line 2184
    const/16 v26, 0x1

    .line 2185
    .line 2186
    goto/16 :goto_97f

    .line 2187
    .line 2188
    :cond_88b
    :goto_88b
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 2189
    .line 2190
    .line 2191
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 2192
    .line 2193
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$fresh$1;

    .line 2194
    .line 2195
    move/from16 v19, v15

    .line 2196
    .line 2197
    const/4 v6, 0x1

    .line 2198
    const/4 v15, 0x0

    .line 2199
    invoke-direct {v3, v1, v15, v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$fresh$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/Continuation;B)V

    .line 2200
    .line 2201
    .line 2202
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 2203
    .line 2204
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2205
    .line 2206
    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2207
    .line 2208
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2209
    .line 2210
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2211
    .line 2212
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 2213
    .line 2214
    iput-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 2215
    .line 2216
    iput-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 2217
    .line 2218
    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 2219
    .line 2220
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2221
    .line 2222
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2223
    .line 2224
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 2225
    .line 2226
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 2227
    .line 2228
    move-object/from16 v24, v7

    .line 2229
    .line 2230
    move-wide/from16 v6, v42

    .line 2231
    .line 2232
    iput-wide v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 2233
    .line 2234
    iput-wide v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 2235
    .line 2236
    move/from16 v15, v19

    .line 2237
    .line 2238
    iput v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 2239
    .line 2240
    move/from16 v4, v23

    .line 2241
    .line 2242
    iput v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 2243
    .line 2244
    move/from16 v5, v18

    .line 2245
    .line 2246
    iput v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 2247
    .line 2248
    const/4 v5, 0x6

    .line 2249
    iput v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 2250
    .line 2251
    invoke-static {v0, v3, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2252
    .line 2253
    .line 2254
    move-result-object v0

    .line 2255
    move-object/from16 v3, v25

    .line 2256
    .line 2257
    if-ne v0, v3, :cond_8d5

    .line 2258
    .line 2259
    move-object v1, v3

    .line 2260
    goto/16 :goto_111c

    .line 2261
    .line 2262
    :cond_8d5
    move-object/from16 v25, v3

    .line 2263
    .line 2264
    move-object v3, v8

    .line 2265
    move v8, v4

    .line 2266
    move-object v4, v2

    .line 2267
    move-object v2, v10

    .line 2268
    move-wide/from16 v68, v6

    .line 2269
    .line 2270
    move-object v6, v9

    .line 2271
    move-wide/from16 v9, v68

    .line 2272
    .line 2273
    move/from16 v7, v18

    .line 2274
    .line 2275
    :goto_8e2
    check-cast v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2276
    .line 2277
    iput-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2278
    .line 2279
    move-object/from16 p1, v6

    .line 2280
    .line 2281
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2282
    .line 2283
    .line 2284
    move-result-wide v5

    .line 2285
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 2286
    .line 2287
    .line 2288
    move-wide/from16 v18, v5

    .line 2289
    .line 2290
    sget-object v5, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 2291
    .line 2292
    move-object v6, v0

    .line 2293
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 2294
    .line 2295
    move-object/from16 v23, v5

    .line 2296
    .line 2297
    const/4 v5, 0x0

    .line 2298
    move-object/from16 v27, v6

    .line 2299
    .line 2300
    const/4 v6, 0x3

    .line 2301
    move-wide/from16 v45, v18

    .line 2302
    .line 2303
    move-object/from16 v47, v23

    .line 2304
    .line 2305
    move-object/from16 v44, v25

    .line 2306
    .line 2307
    const/16 v26, 0x1

    .line 2308
    .line 2309
    move/from16 v18, v7

    .line 2310
    .line 2311
    move/from16 v19, v8

    .line 2312
    .line 2313
    move/from16 v23, v15

    .line 2314
    .line 2315
    move-object/from16 v8, v24

    .line 2316
    .line 2317
    move-object/from16 v15, v27

    .line 2318
    .line 2319
    move-object/from16 v7, p1

    .line 2320
    .line 2321
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 2322
    .line 2323
    .line 2324
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 2325
    .line 2326
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2327
    .line 2328
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2329
    .line 2330
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2331
    .line 2332
    const/4 v5, 0x0

    .line 2333
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2334
    .line 2335
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 2336
    .line 2337
    iput-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 2338
    .line 2339
    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 2340
    .line 2341
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 2342
    .line 2343
    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2344
    .line 2345
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2346
    .line 2347
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 2348
    .line 2349
    iput-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 2350
    .line 2351
    move-wide/from16 v5, v45

    .line 2352
    .line 2353
    iput-wide v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 2354
    .line 2355
    move/from16 v1, v23

    .line 2356
    .line 2357
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 2358
    .line 2359
    move/from16 v1, v19

    .line 2360
    .line 2361
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 2362
    .line 2363
    move/from16 v1, v18

    .line 2364
    .line 2365
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 2366
    .line 2367
    const/4 v1, 0x7

    .line 2368
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 2369
    .line 2370
    move-object/from16 v1, v47

    .line 2371
    .line 2372
    invoke-static {v1, v0, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2373
    .line 2374
    .line 2375
    move-result-object v0

    .line 2376
    move-object/from16 v1, v44

    .line 2377
    .line 2378
    if-ne v0, v1, :cond_94d

    .line 2379
    .line 2380
    goto/16 :goto_111c

    .line 2381
    .line 2382
    :cond_94d
    move-object/from16 v27, v2

    .line 2383
    .line 2384
    move-object v2, v4

    .line 2385
    move-wide v4, v5

    .line 2386
    move-object/from16 v24, v7

    .line 2387
    .line 2388
    move-object v7, v3

    .line 2389
    move-object v3, v11

    .line 2390
    :goto_955
    iput-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2391
    .line 2392
    iget-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2393
    .line 2394
    move-object v6, v0

    .line 2395
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 2396
    .line 2397
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2398
    .line 2399
    move-object v3, v0

    .line 2400
    check-cast v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2401
    .line 2402
    move-object v0, v7

    .line 2403
    move-object v7, v1

    .line 2404
    move-object/from16 v1, p0

    .line 2405
    .line 2406
    invoke-virtual/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->toLiveState(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)Lcom/xuannguyen/cmtoppo/core/SessionLiveState;

    .line 2407
    .line 2408
    .line 2409
    move-result-object v3

    .line 2410
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2411
    .line 2412
    .line 2413
    invoke-static {v6, v3}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->project(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionLiveState;)Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 2414
    .line 2415
    .line 2416
    move-result-object v3

    .line 2417
    iput-object v3, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2418
    .line 2419
    move-object v1, v15

    .line 2420
    move/from16 v15, v23

    .line 2421
    .line 2422
    move-object/from16 v3, v24

    .line 2423
    .line 2424
    move-object/from16 v24, v7

    .line 2425
    .line 2426
    move-object v7, v8

    .line 2427
    move-object v8, v0

    .line 2428
    move-object/from16 v0, v27

    .line 2429
    .line 2430
    :goto_97d
    move-wide v5, v4

    .line 2431
    goto :goto_98c

    .line 2432
    :goto_97f
    move-object/from16 v0, v24

    .line 2433
    .line 2434
    move-object/from16 v24, v7

    .line 2435
    .line 2436
    move-object v7, v0

    .line 2437
    move-object v3, v9

    .line 2438
    move-object v0, v10

    .line 2439
    move/from16 v19, v23

    .line 2440
    .line 2441
    move-wide/from16 v9, v42

    .line 2442
    .line 2443
    const/4 v1, 0x0

    .line 2444
    goto :goto_97d

    .line 2445
    :goto_98c
    new-instance v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2446
    .line 2447
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 2448
    .line 2449
    .line 2450
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 2451
    .line 2452
    .line 2453
    move-result v23

    .line 2454
    if-eqz v23, :cond_a0a

    .line 2455
    .line 2456
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 2457
    .line 2458
    .line 2459
    move/from16 v23, v15

    .line 2460
    .line 2461
    sget-object v15, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 2462
    .line 2463
    move-object/from16 p1, v15

    .line 2464
    .line 2465
    new-instance v15, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$16$1;

    .line 2466
    .line 2467
    move-wide/from16 v27, v5

    .line 2468
    .line 2469
    const/16 v5, 0x13

    .line 2470
    .line 2471
    const/4 v6, 0x0

    .line 2472
    invoke-direct {v15, v14, v4, v6, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$16$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 2473
    .line 2474
    .line 2475
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 2476
    .line 2477
    iput-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2478
    .line 2479
    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2480
    .line 2481
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2482
    .line 2483
    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2484
    .line 2485
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 2486
    .line 2487
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 2488
    .line 2489
    iput-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 2490
    .line 2491
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 2492
    .line 2493
    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2494
    .line 2495
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2496
    .line 2497
    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 2498
    .line 2499
    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 2500
    .line 2501
    iput-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 2502
    .line 2503
    move-wide/from16 v5, v27

    .line 2504
    .line 2505
    iput-wide v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 2506
    .line 2507
    move-object/from16 p2, v0

    .line 2508
    .line 2509
    move/from16 v0, v23

    .line 2510
    .line 2511
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 2512
    .line 2513
    move/from16 v0, v19

    .line 2514
    .line 2515
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 2516
    .line 2517
    move/from16 v0, v18

    .line 2518
    .line 2519
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 2520
    .line 2521
    const/16 v0, 0x8

    .line 2522
    .line 2523
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 2524
    .line 2525
    move-object/from16 v0, p1

    .line 2526
    .line 2527
    invoke-static {v0, v15, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2528
    .line 2529
    .line 2530
    move-result-object v0

    .line 2531
    move-object/from16 v15, v24

    .line 2532
    .line 2533
    if-ne v0, v15, :cond_9e9

    .line 2534
    .line 2535
    :goto_9e6
    move-object v1, v15

    .line 2536
    goto/16 :goto_111c

    .line 2537
    .line 2538
    :cond_9e9
    move-object/from16 v27, p2

    .line 2539
    .line 2540
    move-object v0, v11

    .line 2541
    move-object v11, v1

    .line 2542
    move-object v1, v7

    .line 2543
    move-object/from16 v68, v13

    .line 2544
    .line 2545
    move-object v13, v3

    .line 2546
    move/from16 v3, v23

    .line 2547
    .line 2548
    move-wide/from16 v69, v9

    .line 2549
    .line 2550
    move-object v9, v4

    .line 2551
    move-wide v4, v5

    .line 2552
    move-wide/from16 v6, v69

    .line 2553
    .line 2554
    move-object/from16 v10, v68

    .line 2555
    .line 2556
    :goto_9fb
    move-object/from16 p1, v11

    .line 2557
    .line 2558
    move-object/from16 v24, v15

    .line 2559
    .line 2560
    move-object v11, v9

    .line 2561
    move-object v15, v14

    .line 2562
    move-object v14, v1

    .line 2563
    move-object v1, v13

    .line 2564
    move-object v13, v10

    .line 2565
    move-wide v9, v4

    .line 2566
    move v5, v3

    .line 2567
    move-object v3, v0

    .line 2568
    move-object/from16 v0, v27

    .line 2569
    .line 2570
    goto :goto_a1c

    .line 2571
    :cond_a0a
    move-object/from16 p2, v0

    .line 2572
    .line 2573
    move/from16 v23, v15

    .line 2574
    .line 2575
    move-object/from16 p1, v1

    .line 2576
    .line 2577
    move-object v1, v3

    .line 2578
    move-object v3, v11

    .line 2579
    move-object v15, v14

    .line 2580
    move-object v11, v4

    .line 2581
    move-object v14, v7

    .line 2582
    move-wide/from16 v68, v5

    .line 2583
    .line 2584
    move/from16 v5, v23

    .line 2585
    .line 2586
    move-wide v6, v9

    .line 2587
    move-wide/from16 v9, v68

    .line 2588
    .line 2589
    :goto_a1c
    iget-object v4, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2590
    .line 2591
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 2592
    .line 2593
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 2594
    .line 2595
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/core/EngineResume;->getSupportOnly()Z

    .line 2596
    .line 2597
    .line 2598
    move-result v4

    .line 2599
    if-nez v4, :cond_a3f

    .line 2600
    .line 2601
    iget-object v4, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2602
    .line 2603
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 2604
    .line 2605
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 2606
    .line 2607
    move/from16 v23, v5

    .line 2608
    .line 2609
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CANCELLED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 2610
    .line 2611
    if-eq v4, v5, :cond_a41

    .line 2612
    .line 2613
    iget-object v4, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2614
    .line 2615
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 2616
    .line 2617
    iget-boolean v4, v4, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->isCommittedForRebootScreen:Z

    .line 2618
    .line 2619
    if-eqz v4, :cond_a41

    .line 2620
    .line 2621
    move/from16 v4, v26

    .line 2622
    .line 2623
    goto :goto_a42

    .line 2624
    :cond_a3f
    move/from16 v23, v5

    .line 2625
    .line 2626
    :cond_a41
    const/4 v4, 0x0

    .line 2627
    :goto_a42
    if-eqz v4, :cond_c49

    .line 2628
    .line 2629
    if-nez p1, :cond_ac5

    .line 2630
    .line 2631
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 2632
    .line 2633
    .line 2634
    sget-object v5, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 2635
    .line 2636
    move-object/from16 p1, v5

    .line 2637
    .line 2638
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$fresh$1;

    .line 2639
    .line 2640
    move/from16 p2, v4

    .line 2641
    .line 2642
    move-wide/from16 v27, v9

    .line 2643
    .line 2644
    const/4 v9, 0x0

    .line 2645
    const/4 v10, 0x0

    .line 2646
    move-object/from16 v4, p0

    .line 2647
    .line 2648
    invoke-direct {v5, v4, v10, v9}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$fresh$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/Continuation;B)V

    .line 2649
    .line 2650
    .line 2651
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 2652
    .line 2653
    iput-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2654
    .line 2655
    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2656
    .line 2657
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2658
    .line 2659
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2660
    .line 2661
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 2662
    .line 2663
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 2664
    .line 2665
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 2666
    .line 2667
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 2668
    .line 2669
    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2670
    .line 2671
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2672
    .line 2673
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 2674
    .line 2675
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 2676
    .line 2677
    iput-wide v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 2678
    .line 2679
    move-wide/from16 v9, v27

    .line 2680
    .line 2681
    iput-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 2682
    .line 2683
    move/from16 v9, v23

    .line 2684
    .line 2685
    iput v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 2686
    .line 2687
    move/from16 v10, v19

    .line 2688
    .line 2689
    iput v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 2690
    .line 2691
    move-object/from16 v19, v0

    .line 2692
    .line 2693
    move/from16 v0, v18

    .line 2694
    .line 2695
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 2696
    .line 2697
    move/from16 v0, p2

    .line 2698
    .line 2699
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 2700
    .line 2701
    const/16 v0, 0x9

    .line 2702
    .line 2703
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 2704
    .line 2705
    move-object/from16 v0, p1

    .line 2706
    .line 2707
    invoke-static {v0, v5, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2708
    .line 2709
    .line 2710
    move-result-object v0

    .line 2711
    move-object/from16 v5, v24

    .line 2712
    .line 2713
    if-ne v0, v5, :cond_a9d

    .line 2714
    .line 2715
    move-object v1, v5

    .line 2716
    goto/16 :goto_111c

    .line 2717
    .line 2718
    :cond_a9d
    move-object/from16 v23, v15

    .line 2719
    .line 2720
    move-object v15, v3

    .line 2721
    move v3, v10

    .line 2722
    move-object v10, v14

    .line 2723
    move-object/from16 v14, v23

    .line 2724
    .line 2725
    move/from16 v23, p2

    .line 2726
    .line 2727
    :goto_aa6
    check-cast v0, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2728
    .line 2729
    iput-object v0, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2730
    .line 2731
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2732
    .line 2733
    .line 2734
    move-result-wide v24

    .line 2735
    move-object/from16 v30, v2

    .line 2736
    .line 2737
    move-object/from16 v31, v13

    .line 2738
    .line 2739
    move-object/from16 v29, v14

    .line 2740
    .line 2741
    move-object/from16 v32, v15

    .line 2742
    .line 2743
    move-wide/from16 v13, v24

    .line 2744
    .line 2745
    move-object v2, v0

    .line 2746
    move-object v0, v8

    .line 2747
    move-object v15, v10

    .line 2748
    move-object v8, v11

    .line 2749
    move-wide v10, v6

    .line 2750
    move/from16 v7, v23

    .line 2751
    .line 2752
    move v6, v3

    .line 2753
    move-object/from16 v28, v19

    .line 2754
    .line 2755
    move/from16 v3, v18

    .line 2756
    .line 2757
    goto :goto_aec

    .line 2758
    :cond_ac5
    move/from16 p2, v19

    .line 2759
    .line 2760
    move-object/from16 v19, v0

    .line 2761
    .line 2762
    move/from16 v0, p2

    .line 2763
    .line 2764
    move/from16 p2, v4

    .line 2765
    .line 2766
    move-object/from16 v5, v24

    .line 2767
    .line 2768
    move-object/from16 v4, p0

    .line 2769
    .line 2770
    move-object/from16 v30, v2

    .line 2771
    .line 2772
    move-object/from16 v32, v3

    .line 2773
    .line 2774
    move-object/from16 v31, v13

    .line 2775
    .line 2776
    move-object/from16 v29, v15

    .line 2777
    .line 2778
    move-object/from16 v2, p1

    .line 2779
    .line 2780
    move-object v15, v14

    .line 2781
    move-wide v13, v9

    .line 2782
    move/from16 v9, v23

    .line 2783
    .line 2784
    move-wide/from16 v68, v6

    .line 2785
    .line 2786
    move/from16 v7, p2

    .line 2787
    .line 2788
    move v6, v0

    .line 2789
    move-object v0, v8

    .line 2790
    move-object v8, v11

    .line 2791
    move-wide/from16 v10, v68

    .line 2792
    .line 2793
    move/from16 v3, v18

    .line 2794
    .line 2795
    move-object/from16 v28, v19

    .line 2796
    .line 2797
    :goto_aec
    new-instance v33, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 2798
    .line 2799
    invoke-direct/range {v33 .. v33}, Ljava/lang/Object;-><init>()V

    .line 2800
    .line 2801
    .line 2802
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 2803
    .line 2804
    .line 2805
    sget-object v4, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 2806
    .line 2807
    new-instance v27, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;

    .line 2808
    .line 2809
    const/16 v34, 0x0

    .line 2810
    .line 2811
    invoke-direct/range {v27 .. v34}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/coroutines/Continuation;)V

    .line 2812
    .line 2813
    .line 2814
    move/from16 v19, v3

    .line 2815
    .line 2816
    move-object/from16 p1, v4

    .line 2817
    .line 2818
    move-object/from16 v24, v5

    .line 2819
    .line 2820
    move/from16 v23, v6

    .line 2821
    .line 2822
    move/from16 v18, v7

    .line 2823
    .line 2824
    move/from16 v25, v9

    .line 2825
    .line 2826
    move-object/from16 v48, v27

    .line 2827
    .line 2828
    move-object/from16 v5, v28

    .line 2829
    .line 2830
    move-object/from16 v3, v29

    .line 2831
    .line 2832
    move-object/from16 v4, v30

    .line 2833
    .line 2834
    move-object/from16 v6, v31

    .line 2835
    .line 2836
    move-object/from16 v9, v32

    .line 2837
    .line 2838
    move-object/from16 v7, v33

    .line 2839
    .line 2840
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 2841
    .line 2842
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2843
    .line 2844
    iput-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2845
    .line 2846
    iput-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2847
    .line 2848
    const/4 v4, 0x0

    .line 2849
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2850
    .line 2851
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 2852
    .line 2853
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 2854
    .line 2855
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 2856
    .line 2857
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 2858
    .line 2859
    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2860
    .line 2861
    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2862
    .line 2863
    iput-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 2864
    .line 2865
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 2866
    .line 2867
    iput-wide v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 2868
    .line 2869
    iput-wide v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 2870
    .line 2871
    move/from16 v4, v25

    .line 2872
    .line 2873
    iput v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 2874
    .line 2875
    move-object/from16 v25, v0

    .line 2876
    .line 2877
    move/from16 v0, v23

    .line 2878
    .line 2879
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 2880
    .line 2881
    move/from16 v0, v19

    .line 2882
    .line 2883
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 2884
    .line 2885
    move/from16 v0, v18

    .line 2886
    .line 2887
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 2888
    .line 2889
    const/16 v0, 0xa

    .line 2890
    .line 2891
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 2892
    .line 2893
    move-object/from16 v0, p1

    .line 2894
    .line 2895
    move-object/from16 v27, v1

    .line 2896
    .line 2897
    move-object/from16 v1, v48

    .line 2898
    .line 2899
    invoke-static {v0, v1, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2900
    .line 2901
    .line 2902
    move-result-object v0

    .line 2903
    move-object/from16 v1, v24

    .line 2904
    .line 2905
    if-ne v0, v1, :cond_b5c

    .line 2906
    .line 2907
    goto/16 :goto_111c

    .line 2908
    .line 2909
    :cond_b5c
    move-object/from16 v53, v2

    .line 2910
    .line 2911
    move-object v2, v5

    .line 2912
    move-object/from16 v52, v6

    .line 2913
    .line 2914
    move-object v0, v7

    .line 2915
    move-object/from16 v51, v8

    .line 2916
    .line 2917
    move-wide/from16 v49, v10

    .line 2918
    .line 2919
    move-wide v5, v13

    .line 2920
    move/from16 v10, v19

    .line 2921
    .line 2922
    move/from16 v11, v23

    .line 2923
    .line 2924
    move-object/from16 v8, v27

    .line 2925
    .line 2926
    move-object v7, v3

    .line 2927
    move v13, v4

    .line 2928
    move-object v14, v9

    .line 2929
    move/from16 v9, v18

    .line 2930
    .line 2931
    move-object/from16 v3, v25

    .line 2932
    .line 2933
    move-object/from16 v4, v30

    .line 2934
    .line 2935
    :goto_b76
    iget-boolean v0, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 2936
    .line 2937
    if-eqz v0, :cond_bfd

    .line 2938
    .line 2939
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()V

    .line 2940
    .line 2941
    .line 2942
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 2943
    .line 2944
    move-object/from16 v18, v0

    .line 2945
    .line 2946
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 2947
    .line 2948
    move-wide/from16 v23, v5

    .line 2949
    .line 2950
    const/4 v5, 0x0

    .line 2951
    const/4 v6, 0x1

    .line 2952
    move-object/from16 v54, v1

    .line 2953
    .line 2954
    move/from16 v19, v9

    .line 2955
    .line 2956
    move/from16 v25, v10

    .line 2957
    .line 2958
    move-object/from16 v55, v18

    .line 2959
    .line 2960
    move-wide/from16 v9, v23

    .line 2961
    .line 2962
    move-object/from16 v1, p0

    .line 2963
    .line 2964
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 2965
    .line 2966
    .line 2967
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 2968
    .line 2969
    iput-object v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 2970
    .line 2971
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2972
    .line 2973
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2974
    .line 2975
    const/4 v5, 0x0

    .line 2976
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2977
    .line 2978
    iput-object v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 2979
    .line 2980
    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 2981
    .line 2982
    iput-object v15, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 2983
    .line 2984
    move-object/from16 v1, v53

    .line 2985
    .line 2986
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 2987
    .line 2988
    move-object/from16 v6, v52

    .line 2989
    .line 2990
    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2991
    .line 2992
    move-object/from16 v18, v1

    .line 2993
    .line 2994
    move-object/from16 v1, v51

    .line 2995
    .line 2996
    iput-object v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2997
    .line 2998
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 2999
    .line 3000
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 3001
    .line 3002
    move-object/from16 v23, v1

    .line 3003
    .line 3004
    move-object v5, v2

    .line 3005
    move-wide/from16 v1, v49

    .line 3006
    .line 3007
    iput-wide v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 3008
    .line 3009
    iput-wide v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 3010
    .line 3011
    iput v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 3012
    .line 3013
    iput v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 3014
    .line 3015
    move-wide/from16 v27, v1

    .line 3016
    .line 3017
    move/from16 v1, v25

    .line 3018
    .line 3019
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 3020
    .line 3021
    move/from16 v2, v19

    .line 3022
    .line 3023
    iput v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 3024
    .line 3025
    const/16 v1, 0xb

    .line 3026
    .line 3027
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 3028
    .line 3029
    move-object/from16 v1, v55

    .line 3030
    .line 3031
    invoke-static {v1, v0, v12}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 3032
    .line 3033
    .line 3034
    move-result-object v0

    .line 3035
    move-object/from16 v1, v54

    .line 3036
    .line 3037
    if-ne v0, v1, :cond_be0

    .line 3038
    .line 3039
    goto/16 :goto_111c

    .line 3040
    .line 3041
    :cond_be0
    move-object/from16 v19, v18

    .line 3042
    .line 3043
    move-object/from16 v18, v6

    .line 3044
    .line 3045
    move-object v6, v14

    .line 3046
    :goto_be5
    iput-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3047
    .line 3048
    move-object/from16 v52, v18

    .line 3049
    .line 3050
    move-object/from16 v53, v19

    .line 3051
    .line 3052
    move-object v0, v5

    .line 3053
    move-object/from16 v51, v23

    .line 3054
    .line 3055
    move-wide/from16 v49, v27

    .line 3056
    .line 3057
    move-object/from16 v18, v15

    .line 3058
    .line 3059
    move-object v15, v7

    .line 3060
    move-object v7, v3

    .line 3061
    move-wide/from16 v68, v9

    .line 3062
    .line 3063
    :goto_bf6
    move v9, v2

    .line 3064
    move-object v2, v4

    .line 3065
    move-wide/from16 v4, v68

    .line 3066
    .line 3067
    move/from16 v10, v25

    .line 3068
    .line 3069
    goto :goto_c13

    .line 3070
    :cond_bfd
    move/from16 v25, v10

    .line 3071
    .line 3072
    move-wide/from16 v27, v49

    .line 3073
    .line 3074
    move-object/from16 v23, v51

    .line 3075
    .line 3076
    move-object/from16 v18, v53

    .line 3077
    .line 3078
    move-wide/from16 v68, v5

    .line 3079
    .line 3080
    move-object v5, v2

    .line 3081
    move v2, v9

    .line 3082
    move-object/from16 v6, v52

    .line 3083
    .line 3084
    move-wide/from16 v9, v68

    .line 3085
    .line 3086
    move-object v0, v5

    .line 3087
    move-object/from16 v18, v15

    .line 3088
    .line 3089
    move-object v15, v7

    .line 3090
    move-object v7, v3

    .line 3091
    goto :goto_bf6

    .line 3092
    :goto_c13
    iget-object v3, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3093
    .line 3094
    move-object v6, v3

    .line 3095
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3096
    .line 3097
    iget-object v3, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3098
    .line 3099
    check-cast v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3100
    .line 3101
    move-object/from16 p1, v0

    .line 3102
    .line 3103
    move-object/from16 v24, v1

    .line 3104
    .line 3105
    move-object/from16 v0, v52

    .line 3106
    .line 3107
    move-object/from16 v1, p0

    .line 3108
    .line 3109
    invoke-virtual/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->toLiveState(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)Lcom/xuannguyen/cmtoppo/core/SessionLiveState;

    .line 3110
    .line 3111
    .line 3112
    move-result-object v3

    .line 3113
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3114
    .line 3115
    .line 3116
    invoke-static {v6, v3}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->project(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionLiveState;)Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3117
    .line 3118
    .line 3119
    move-result-object v1

    .line 3120
    iput-object v1, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3121
    .line 3122
    move-object v3, v0

    .line 3123
    move-object/from16 p2, v15

    .line 3124
    .line 3125
    move-object/from16 v0, p1

    .line 3126
    .line 3127
    move v15, v10

    .line 3128
    move/from16 p1, v11

    .line 3129
    .line 3130
    move-object/from16 v11, v18

    .line 3131
    .line 3132
    move-object v10, v8

    .line 3133
    move/from16 v18, v13

    .line 3134
    .line 3135
    move-object/from16 v8, v53

    .line 3136
    .line 3137
    move v13, v9

    .line 3138
    move-object v9, v7

    .line 3139
    move-wide v6, v4

    .line 3140
    move-object/from16 v4, v51

    .line 3141
    .line 3142
    move-object v5, v2

    .line 3143
    move-wide/from16 v1, v49

    .line 3144
    .line 3145
    goto :goto_c6e

    .line 3146
    :cond_c49
    move/from16 p2, v19

    .line 3147
    .line 3148
    move-object/from16 v19, v0

    .line 3149
    .line 3150
    move/from16 v0, p2

    .line 3151
    .line 3152
    move/from16 p2, v4

    .line 3153
    .line 3154
    move-object v5, v2

    .line 3155
    move-object v4, v11

    .line 3156
    move-object v11, v14

    .line 3157
    move-object v14, v3

    .line 3158
    move-object v3, v13

    .line 3159
    move/from16 v13, p2

    .line 3160
    .line 3161
    move-object/from16 p2, v15

    .line 3162
    .line 3163
    move/from16 v15, v18

    .line 3164
    .line 3165
    move/from16 v18, v23

    .line 3166
    .line 3167
    move-object/from16 v68, v8

    .line 3168
    .line 3169
    move-object/from16 v8, p1

    .line 3170
    .line 3171
    move/from16 p1, v0

    .line 3172
    .line 3173
    move-object/from16 v0, v19

    .line 3174
    .line 3175
    move-wide/from16 v69, v9

    .line 3176
    .line 3177
    move-object v10, v1

    .line 3178
    move-wide v1, v6

    .line 3179
    move-object/from16 v9, v68

    .line 3180
    .line 3181
    move-wide/from16 v6, v69

    .line 3182
    .line 3183
    :goto_c6e
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    .line 3184
    .line 3185
    .line 3186
    move-result v19

    .line 3187
    if-eqz v19, :cond_c9e

    .line 3188
    .line 3189
    move/from16 v19, v13

    .line 3190
    .line 3191
    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 3192
    .line 3193
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 3194
    .line 3195
    .line 3196
    move-result-object v29

    .line 3197
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3198
    .line 3199
    .line 3200
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 3201
    .line 3202
    .line 3203
    move-result-object v30

    .line 3204
    move-object/from16 v27, v13

    .line 3205
    .line 3206
    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 3207
    .line 3208
    move/from16 v31, v13

    .line 3209
    .line 3210
    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 3211
    .line 3212
    move/from16 v32, v13

    .line 3213
    .line 3214
    iget-object v13, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3215
    .line 3216
    check-cast v13, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3217
    .line 3218
    iget-object v13, v13, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->jobPolicyText:Ljava/lang/String;

    .line 3219
    .line 3220
    move-object/from16 v28, v27

    .line 3221
    .line 3222
    move-object/from16 v33, v13

    .line 3223
    .line 3224
    invoke-static/range {v27 .. v33}, Landroidx/tracing/Trace;->resolveRefreshedWipePolicy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)Ljava/lang/Boolean;

    .line 3225
    .line 3226
    .line 3227
    move-result-object v13

    .line 3228
    :goto_c9b
    move/from16 v21, v15

    .line 3229
    .line 3230
    goto :goto_ca2

    .line 3231
    :cond_c9e
    move/from16 v19, v13

    .line 3232
    .line 3233
    const/4 v13, 0x0

    .line 3234
    goto :goto_c9b

    .line 3235
    :goto_ca2
    iget-object v15, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3236
    .line 3237
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3238
    .line 3239
    iget-object v15, v15, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->receipt:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 3240
    .line 3241
    if-eqz v15, :cond_cb0

    .line 3242
    .line 3243
    iget-boolean v15, v15, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->wipeData:Z

    .line 3244
    .line 3245
    move-wide/from16 v27, v6

    .line 3246
    .line 3247
    :goto_cae
    move v7, v15

    .line 3248
    goto :goto_cc4

    .line 3249
    :cond_cb0
    iget-boolean v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 3250
    .line 3251
    move-wide/from16 v27, v6

    .line 3252
    .line 3253
    iget-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 3254
    .line 3255
    if-eqz v13, :cond_cbd

    .line 3256
    .line 3257
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 3258
    .line 3259
    .line 3260
    move-result v7

    .line 3261
    goto :goto_cbf

    .line 3262
    :cond_cbd
    iget-boolean v7, v5, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->selectedWipe:Z

    .line 3263
    .line 3264
    :goto_cbf
    invoke-static {v15, v6, v7}, Landroidx/tracing/Trace;->effectiveWipePolicy(ZZZ)Z

    .line 3265
    .line 3266
    .line 3267
    move-result v15

    .line 3268
    goto :goto_cae

    .line 3269
    :goto_cc4
    iget-boolean v6, v5, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->cmtopus:Z

    .line 3270
    .line 3271
    if-eqz v6, :cond_d5d

    .line 3272
    .line 3273
    iget-object v6, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3274
    .line 3275
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3276
    .line 3277
    iget-object v15, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3278
    .line 3279
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3280
    .line 3281
    move-object/from16 v23, v6

    .line 3282
    .line 3283
    iget-object v6, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3284
    .line 3285
    check-cast v6, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3286
    .line 3287
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 3288
    .line 3289
    iput-object v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 3290
    .line 3291
    iput-object v9, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3292
    .line 3293
    iput-object v14, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3294
    .line 3295
    move-object/from16 v25, v5

    .line 3296
    .line 3297
    const/4 v5, 0x0

    .line 3298
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3299
    .line 3300
    move-object/from16 v5, p2

    .line 3301
    .line 3302
    iput-object v5, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 3303
    .line 3304
    iput-object v10, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 3305
    .line 3306
    iput-object v11, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 3307
    .line 3308
    iput-object v8, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 3309
    .line 3310
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3311
    .line 3312
    iput-object v4, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3313
    .line 3314
    iput-object v13, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 3315
    .line 3316
    move-object/from16 v29, v3

    .line 3317
    .line 3318
    const/4 v3, 0x0

    .line 3319
    iput-object v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 3320
    .line 3321
    iput-wide v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 3322
    .line 3323
    move-object/from16 p2, v0

    .line 3324
    .line 3325
    move-wide/from16 v30, v1

    .line 3326
    .line 3327
    move-wide/from16 v0, v27

    .line 3328
    .line 3329
    iput-wide v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 3330
    .line 3331
    move/from16 v2, v18

    .line 3332
    .line 3333
    iput v2, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 3334
    .line 3335
    move/from16 v3, p1

    .line 3336
    .line 3337
    iput v3, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 3338
    .line 3339
    move/from16 v0, v21

    .line 3340
    .line 3341
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 3342
    .line 3343
    move/from16 v1, v19

    .line 3344
    .line 3345
    iput v1, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 3346
    .line 3347
    iput-boolean v7, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->Z$0:Z

    .line 3348
    .line 3349
    const/16 v0, 0xc

    .line 3350
    .line 3351
    iput v0, v12, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 3352
    .line 3353
    move v0, v3

    .line 3354
    move-object/from16 v51, v4

    .line 3355
    .line 3356
    move-object/from16 v53, v8

    .line 3357
    .line 3358
    move-object v8, v12

    .line 3359
    move-object v4, v15

    .line 3360
    move-object/from16 v3, v23

    .line 3361
    .line 3362
    move-object/from16 v15, v24

    .line 3363
    .line 3364
    move-object/from16 v1, p0

    .line 3365
    .line 3366
    move/from16 v23, v2

    .line 3367
    .line 3368
    move-object v2, v5

    .line 3369
    move-object/from16 v5, v25

    .line 3370
    .line 3371
    invoke-virtual/range {v1 .. v8}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->syncTimelineInternal(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 3372
    .line 3373
    .line 3374
    move-result-object v3

    .line 3375
    if-ne v3, v15, :cond_d32

    .line 3376
    .line 3377
    goto/16 :goto_9e6

    .line 3378
    .line 3379
    :cond_d32
    move v4, v0

    .line 3380
    move-object v0, v3

    .line 3381
    move-object/from16 v24, v10

    .line 3382
    .line 3383
    move/from16 v3, v21

    .line 3384
    .line 3385
    move/from16 v6, v23

    .line 3386
    .line 3387
    move-object/from16 v23, v11

    .line 3388
    .line 3389
    move-wide/from16 v10, v27

    .line 3390
    .line 3391
    move-object/from16 v28, p2

    .line 3392
    .line 3393
    :goto_d40
    check-cast v0, Ljava/util/List;

    .line 3394
    .line 3395
    move-object/from16 p1, v0

    .line 3396
    .line 3397
    move/from16 v37, v7

    .line 3398
    .line 3399
    move-object/from16 v63, v13

    .line 3400
    .line 3401
    move-object/from16 v13, v23

    .line 3402
    .line 3403
    move-object/from16 v0, v28

    .line 3404
    .line 3405
    move-object v7, v5

    .line 3406
    move/from16 v5, v19

    .line 3407
    .line 3408
    move-wide/from16 v18, v10

    .line 3409
    .line 3410
    move v11, v3

    .line 3411
    move-object/from16 v32, v2

    .line 3412
    .line 3413
    move-object/from16 v25, v15

    .line 3414
    .line 3415
    move-object/from16 v12, v51

    .line 3416
    .line 3417
    move-object/from16 v10, v29

    .line 3418
    .line 3419
    move-wide/from16 v2, v30

    .line 3420
    .line 3421
    goto :goto_d93

    .line 3422
    :cond_d5d
    move-wide/from16 v30, v1

    .line 3423
    .line 3424
    move-object/from16 v29, v3

    .line 3425
    .line 3426
    move-object/from16 v51, v4

    .line 3427
    .line 3428
    move-object/from16 v53, v8

    .line 3429
    .line 3430
    move-object v8, v12

    .line 3431
    move/from16 v23, v18

    .line 3432
    .line 3433
    move-object/from16 v15, v24

    .line 3434
    .line 3435
    move-object/from16 v1, p0

    .line 3436
    .line 3437
    move-object/from16 v2, p2

    .line 3438
    .line 3439
    move-object/from16 p2, v0

    .line 3440
    .line 3441
    move/from16 v0, p1

    .line 3442
    .line 3443
    sget-object v3, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 3444
    .line 3445
    move v4, v0

    .line 3446
    move-object/from16 p1, v3

    .line 3447
    .line 3448
    move/from16 v37, v7

    .line 3449
    .line 3450
    move-object/from16 v24, v10

    .line 3451
    .line 3452
    move-object/from16 v63, v13

    .line 3453
    .line 3454
    move/from16 v6, v23

    .line 3455
    .line 3456
    move-object/from16 v0, p2

    .line 3457
    .line 3458
    move-object v7, v5

    .line 3459
    move-object v13, v11

    .line 3460
    move/from16 v5, v19

    .line 3461
    .line 3462
    move/from16 v11, v21

    .line 3463
    .line 3464
    move-wide/from16 v18, v27

    .line 3465
    .line 3466
    move-object/from16 v32, v2

    .line 3467
    .line 3468
    move-object/from16 v25, v15

    .line 3469
    .line 3470
    move-object/from16 v10, v29

    .line 3471
    .line 3472
    move-wide/from16 v2, v30

    .line 3473
    .line 3474
    move-object/from16 v12, v51

    .line 3475
    .line 3476
    :goto_d93
    iget-object v15, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3477
    .line 3478
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3479
    .line 3480
    move/from16 v21, v5

    .line 3481
    .line 3482
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 3483
    .line 3484
    invoke-virtual {v1, v2, v3, v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->isSupersededProfile(JLjava/lang/String;)Z

    .line 3485
    .line 3486
    .line 3487
    move-result v5

    .line 3488
    if-nez v5, :cond_da4

    .line 3489
    .line 3490
    invoke-virtual {v1, v15}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->publishDisk(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)V

    .line 3491
    .line 3492
    .line 3493
    :cond_da4
    iget-object v5, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3494
    .line 3495
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3496
    .line 3497
    iget-object v15, v5, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 3498
    .line 3499
    move/from16 v23, v11

    .line 3500
    .line 3501
    sget-object v11, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CANCELLED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 3502
    .line 3503
    if-ne v15, v11, :cond_e14

    .line 3504
    .line 3505
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 3506
    .line 3507
    .line 3508
    move-result-object v0

    .line 3509
    instance-of v2, v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 3510
    .line 3511
    if-eqz v2, :cond_dbc

    .line 3512
    .line 3513
    move-object v11, v0

    .line 3514
    check-cast v11, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 3515
    .line 3516
    goto :goto_dbd

    .line 3517
    :cond_dbc
    const/4 v11, 0x0

    .line 3518
    :goto_dbd
    if-eqz v11, :cond_e0f

    .line 3519
    .line 3520
    const/4 v5, 0x0

    .line 3521
    invoke-virtual {v11, v5, v5}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 3522
    .line 3523
    .line 3524
    move-result-object v2

    .line 3525
    if-eqz v2, :cond_e0f

    .line 3526
    .line 3527
    :try_start_dc6
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 3528
    .line 3529
    .line 3530
    move-result-object v3
    :try_end_dca
    .catchall {:try_start_dc6 .. :try_end_dca} :catchall_e02

    .line 3531
    :try_start_dca
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 3532
    .line 3533
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->setWorkerObservation(Lcom/xuannguyen/cmtoppo/core/WorkerObservation;)V
    :try_end_dcf
    .catchall {:try_start_dca .. :try_end_dcf} :catchall_e04

    .line 3534
    .line 3535
    .line 3536
    :try_start_dcf
    invoke-static {v3}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_dd2
    .catchall {:try_start_dcf .. :try_end_dd2} :catchall_e02

    .line 3537
    .line 3538
    .line 3539
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 3540
    .line 3541
    .line 3542
    move-result-object v0

    .line 3543
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 3544
    .line 3545
    .line 3546
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 3547
    .line 3548
    .line 3549
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;

    .line 3550
    .line 3551
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobDisposition$EngineCancelled;

    .line 3552
    .line 3553
    iget-object v2, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3554
    .line 3555
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3556
    .line 3557
    const v3, 0x7f0b0106

    .line 3558
    .line 3559
    .line 3560
    const/4 v9, 0x0

    .line 3561
    new-array v4, v9, [Ljava/lang/Object;

    .line 3562
    .line 3563
    invoke-static {v3, v4}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 3564
    .line 3565
    .line 3566
    move-result-object v3

    .line 3567
    invoke-direct {v1, v2, v3}, Lcom/xuannguyen/cmtoppo/core/JobDisposition$EngineCancelled;-><init>(Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 3568
    .line 3569
    .line 3570
    iget-object v2, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3571
    .line 3572
    move-object v7, v2

    .line 3573
    check-cast v7, Ljava/lang/String;

    .line 3574
    .line 3575
    move-object/from16 v5, p1

    .line 3576
    .line 3577
    move-wide/from16 v3, v18

    .line 3578
    .line 3579
    move-object/from16 v6, v24

    .line 3580
    .line 3581
    move-object/from16 v2, v53

    .line 3582
    .line 3583
    invoke-direct/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;-><init>(Lcom/xuannguyen/cmtoppo/core/JobDisposition;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 3584
    .line 3585
    .line 3586
    return-object v0

    .line 3587
    :catchall_e02
    move-exception v0

    .line 3588
    goto :goto_e09

    .line 3589
    :catchall_e04
    move-exception v0

    .line 3590
    :try_start_e05
    invoke-static {v3}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 3591
    .line 3592
    .line 3593
    throw v0
    :try_end_e09
    .catchall {:try_start_e05 .. :try_end_e09} :catchall_e02

    .line 3594
    :goto_e09
    :try_start_e09
    throw v0
    :try_end_e0a
    .catchall {:try_start_e09 .. :try_end_e0a} :catchall_e0a

    .line 3595
    :catchall_e0a
    move-exception v0

    .line 3596
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 3597
    .line 3598
    .line 3599
    throw v0

    .line 3600
    :cond_e0f
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3601
    .line 3602
    .line 3603
    goto/16 :goto_74a

    .line 3604
    .line 3605
    :cond_e14
    move-object/from16 v11, p1

    .line 3606
    .line 3607
    move v15, v6

    .line 3608
    move-wide/from16 v27, v18

    .line 3609
    .line 3610
    move-object/from16 p2, v24

    .line 3611
    .line 3612
    move-object/from16 p1, v53

    .line 3613
    .line 3614
    iget-boolean v6, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->cancellingEngine:Z

    .line 3615
    .line 3616
    if-nez v6, :cond_e2d

    .line 3617
    .line 3618
    iget-boolean v5, v5, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasCancelIntent:Z

    .line 3619
    .line 3620
    if-eqz v5, :cond_e35

    .line 3621
    .line 3622
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 3623
    .line 3624
    .line 3625
    move-result-object v5

    .line 3626
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 3627
    .line 3628
    if-ne v5, v6, :cond_e35

    .line 3629
    .line 3630
    :cond_e2d
    move-object/from16 v9, p2

    .line 3631
    .line 3632
    move-object v4, v7

    .line 3633
    move-object v8, v11

    .line 3634
    move-object/from16 v11, p1

    .line 3635
    .line 3636
    goto/16 :goto_1233

    .line 3637
    .line 3638
    :cond_e35
    iget-object v5, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3639
    .line 3640
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3641
    .line 3642
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 3643
    .line 3644
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/EngineResume;->getSupportOnly()Z

    .line 3645
    .line 3646
    .line 3647
    move-result v5

    .line 3648
    if-eqz v5, :cond_e92

    .line 3649
    .line 3650
    iget-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3651
    .line 3652
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3653
    .line 3654
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 3655
    .line 3656
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 3657
    .line 3658
    .line 3659
    move-result v0

    .line 3660
    const/4 v5, 0x6

    .line 3661
    if-eq v0, v5, :cond_e65

    .line 3662
    .line 3663
    const/4 v1, 0x7

    .line 3664
    if-eq v0, v1, :cond_e61

    .line 3665
    .line 3666
    iget-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3667
    .line 3668
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3669
    .line 3670
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasCancelIntent:Z

    .line 3671
    .line 3672
    if-eqz v0, :cond_e5d

    .line 3673
    .line 3674
    const v0, 0x7f0b0104

    .line 3675
    .line 3676
    .line 3677
    goto :goto_e68

    .line 3678
    :cond_e5d
    const v0, 0x7f0b010f

    .line 3679
    .line 3680
    .line 3681
    goto :goto_e68

    .line 3682
    :cond_e61
    const v0, 0x7f0b0118

    .line 3683
    .line 3684
    .line 3685
    goto :goto_e68

    .line 3686
    :cond_e65
    const v0, 0x7f0b0116

    .line 3687
    .line 3688
    .line 3689
    :goto_e68
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;

    .line 3690
    .line 3691
    move-object v2, v1

    .line 3692
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobDisposition$SupportRequired;

    .line 3693
    .line 3694
    iget-object v3, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3695
    .line 3696
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3697
    .line 3698
    iget-object v4, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3699
    .line 3700
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3701
    .line 3702
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 3703
    .line 3704
    const/4 v9, 0x0

    .line 3705
    new-array v5, v9, [Ljava/lang/Object;

    .line 3706
    .line 3707
    invoke-static {v0, v5}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 3708
    .line 3709
    .line 3710
    move-result-object v0

    .line 3711
    invoke-direct {v1, v3, v4, v0}, Lcom/xuannguyen/cmtoppo/core/JobDisposition$SupportRequired;-><init>(Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/EngineResume;Lcom/xuannguyen/cmtoppo/UiText;)V

    .line 3712
    .line 3713
    .line 3714
    iget-object v0, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3715
    .line 3716
    move-object v7, v0

    .line 3717
    check-cast v7, Ljava/lang/String;

    .line 3718
    .line 3719
    move-object/from16 v6, p2

    .line 3720
    .line 3721
    move-object v0, v2

    .line 3722
    move-object v5, v11

    .line 3723
    move-wide/from16 v3, v27

    .line 3724
    .line 3725
    move-object/from16 v2, p1

    .line 3726
    .line 3727
    invoke-direct/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;-><init>(Lcom/xuannguyen/cmtoppo/core/JobDisposition;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 3728
    .line 3729
    .line 3730
    return-object v0

    .line 3731
    :cond_e92
    move-object/from16 v6, p2

    .line 3732
    .line 3733
    move-object v5, v11

    .line 3734
    iget-object v11, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3735
    .line 3736
    check-cast v11, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3737
    .line 3738
    iget-boolean v11, v11, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->isCommittedForRebootScreen:Z

    .line 3739
    .line 3740
    if-eqz v11, :cond_fec

    .line 3741
    .line 3742
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 3743
    .line 3744
    .line 3745
    move-result-object v2

    .line 3746
    instance-of v3, v2, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 3747
    .line 3748
    if-eqz v3, :cond_ea9

    .line 3749
    .line 3750
    move-object v11, v2

    .line 3751
    check-cast v11, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 3752
    .line 3753
    goto :goto_eaa

    .line 3754
    :cond_ea9
    const/4 v11, 0x0

    .line 3755
    :goto_eaa
    if-eqz v11, :cond_fe7

    .line 3756
    .line 3757
    const/4 v3, 0x0

    .line 3758
    invoke-virtual {v11, v3, v3}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 3759
    .line 3760
    .line 3761
    move-result-object v2

    .line 3762
    if-eqz v2, :cond_fe7

    .line 3763
    .line 3764
    :try_start_eb3
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 3765
    .line 3766
    .line 3767
    move-result-object v3
    :try_end_eb7
    .catchall {:try_start_eb3 .. :try_end_eb7} :catchall_fda

    .line 3768
    :try_start_eb7
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 3769
    .line 3770
    invoke-virtual {v1, v4}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->setWorkerObservation(Lcom/xuannguyen/cmtoppo/core/WorkerObservation;)V
    :try_end_ebc
    .catchall {:try_start_eb7 .. :try_end_ebc} :catchall_fdc

    .line 3771
    .line 3772
    .line 3773
    :try_start_ebc
    invoke-static {v3}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_ebf
    .catchall {:try_start_ebc .. :try_end_ebf} :catchall_fda

    .line 3774
    .line 3775
    .line 3776
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 3777
    .line 3778
    .line 3779
    move-result-object v3

    .line 3780
    invoke-virtual {v3}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 3781
    .line 3782
    .line 3783
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 3784
    .line 3785
    .line 3786
    iget-object v2, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3787
    .line 3788
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3789
    .line 3790
    iget-boolean v2, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->installCommitted:Z

    .line 3791
    .line 3792
    if-nez v2, :cond_ee9

    .line 3793
    .line 3794
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 3795
    .line 3796
    .line 3797
    move-result v2

    .line 3798
    if-eqz v2, :cond_edf

    .line 3799
    .line 3800
    iget-object v2, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3801
    .line 3802
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3803
    .line 3804
    iget-boolean v2, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasSuperSyncVerified:Z

    .line 3805
    .line 3806
    if-nez v2, :cond_ee9

    .line 3807
    .line 3808
    :cond_edf
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getCapacityGuard()Z

    .line 3809
    .line 3810
    .line 3811
    move-result v2

    .line 3812
    if-eqz v2, :cond_ee6

    .line 3813
    .line 3814
    goto :goto_ee9

    .line 3815
    :cond_ee6
    const/16 v38, 0x0

    .line 3816
    .line 3817
    goto :goto_eeb

    .line 3818
    :cond_ee9
    :goto_ee9
    move/from16 v38, v26

    .line 3819
    .line 3820
    :goto_eeb
    iget-boolean v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->cmtopus:Z

    .line 3821
    .line 3822
    if-eqz v2, :cond_f5a

    .line 3823
    .line 3824
    if-nez v37, :cond_f5a

    .line 3825
    .line 3826
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 3827
    .line 3828
    .line 3829
    move-result v2

    .line 3830
    if-nez v2, :cond_f5a

    .line 3831
    .line 3832
    if-eqz v38, :cond_f5a

    .line 3833
    .line 3834
    iget-object v2, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3835
    .line 3836
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3837
    .line 3838
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 3839
    .line 3840
    sget-object v3, Lcom/xuannguyen/cmtoppo/CompletionBoot;->AwaitingReboot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 3841
    .line 3842
    if-ne v2, v3, :cond_f5a

    .line 3843
    .line 3844
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->armedPostbootWatchJobId:Ljava/lang/String;

    .line 3845
    .line 3846
    invoke-virtual/range {v32 .. v32}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 3847
    .line 3848
    .line 3849
    move-result-object v3

    .line 3850
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 3851
    .line 3852
    .line 3853
    move-result v2

    .line 3854
    if-nez v2, :cond_f5a

    .line 3855
    .line 3856
    invoke-virtual/range {v32 .. v32}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 3857
    .line 3858
    .line 3859
    move-result-object v2

    .line 3860
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3861
    .line 3862
    .line 3863
    iput-object v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->armedPostbootWatchJobId:Ljava/lang/String;

    .line 3864
    .line 3865
    invoke-virtual/range {v32 .. v32}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 3866
    .line 3867
    .line 3868
    move-result-object v16

    .line 3869
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3870
    .line 3871
    .line 3872
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 3873
    .line 3874
    iget-object v3, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3875
    .line 3876
    check-cast v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3877
    .line 3878
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 3879
    .line 3880
    iget-object v4, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3881
    .line 3882
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3883
    .line 3884
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->targetFingerprint:Ljava/lang/String;

    .line 3885
    .line 3886
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 3887
    .line 3888
    iget-object v11, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3889
    .line 3890
    check-cast v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3891
    .line 3892
    iget v11, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->writtenBootCount:I

    .line 3893
    .line 3894
    iget-object v13, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->installationHash:Ljava/lang/String;

    .line 3895
    .line 3896
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3897
    .line 3898
    .line 3899
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3900
    .line 3901
    .line 3902
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3903
    .line 3904
    .line 3905
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3906
    .line 3907
    .line 3908
    sget v15, Lcom/xuannguyen/cmtoppo/core/PostbootCompletionReceiver;->$r8$clinit:I

    .line 3909
    .line 3910
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->timelineGateway:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 3911
    .line 3912
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 3913
    .line 3914
    iget-object v15, v1, Lcom/xuannguyen/cmtoppo/MainViewModel;->app:Landroid/app/Application;

    .line 3915
    .line 3916
    move-object/from16 v17, v2

    .line 3917
    .line 3918
    move-object/from16 v18, v3

    .line 3919
    .line 3920
    move-object/from16 v19, v4

    .line 3921
    .line 3922
    move-object/from16 v20, v8

    .line 3923
    .line 3924
    move/from16 v21, v11

    .line 3925
    .line 3926
    move-object/from16 v22, v13

    .line 3927
    .line 3928
    invoke-static/range {v15 .. v22}, Landroidx/core/os/BundleKt;->armKeepPostbootWatch(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 3929
    .line 3930
    .line 3931
    :cond_f5a
    iget-object v1, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3932
    .line 3933
    move-object/from16 v33, v1

    .line 3934
    .line 3935
    check-cast v33, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3936
    .line 3937
    iget-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3938
    .line 3939
    move-object/from16 v34, v1

    .line 3940
    .line 3941
    check-cast v34, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3942
    .line 3943
    iget-object v1, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3944
    .line 3945
    move-object/from16 v36, v1

    .line 3946
    .line 3947
    check-cast v36, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3948
    .line 3949
    move-object/from16 v35, v7

    .line 3950
    .line 3951
    invoke-static/range {v32 .. v38}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->buildCommittedObligations(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;ZZ)Ljava/util/ArrayList;

    .line 3952
    .line 3953
    .line 3954
    move-result-object v64

    .line 3955
    iget-object v1, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3956
    .line 3957
    move-object/from16 v33, v1

    .line 3958
    .line 3959
    check-cast v33, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3960
    .line 3961
    iget-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3962
    .line 3963
    move-object/from16 v34, v1

    .line 3964
    .line 3965
    check-cast v34, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3966
    .line 3967
    iget-object v1, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3968
    .line 3969
    move-object/from16 v36, v1

    .line 3970
    .line 3971
    check-cast v36, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3972
    .line 3973
    iget v1, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 3974
    .line 3975
    move-object/from16 v35, v0

    .line 3976
    .line 3977
    move/from16 v37, v1

    .line 3978
    .line 3979
    invoke-static/range {v32 .. v37}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->deriveCommittedStatusText(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;I)Lcom/xuannguyen/cmtoppo/UiText;

    .line 3980
    .line 3981
    .line 3982
    move-result-object v58

    .line 3983
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;

    .line 3984
    .line 3985
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobDisposition$Committed;

    .line 3986
    .line 3987
    iget-object v2, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3988
    .line 3989
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 3990
    .line 3991
    iget-object v3, v2, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 3992
    .line 3993
    iget-object v4, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 3994
    .line 3995
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 3996
    .line 3997
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->rebootBlockedText:Ljava/lang/String;

    .line 3998
    .line 3999
    sget-object v7, Lcom/xuannguyen/cmtoppo/CompletionBoot;->BootedTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 4000
    .line 4001
    sget-object v8, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 4002
    .line 4003
    filled-new-array {v7, v8}, [Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 4004
    .line 4005
    .line 4006
    move-result-object v7

    .line 4007
    invoke-static {v7}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 4008
    .line 4009
    .line 4010
    move-result-object v7

    .line 4011
    iget-object v8, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4012
    .line 4013
    check-cast v8, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 4014
    .line 4015
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 4016
    .line 4017
    invoke-interface {v7, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 4018
    .line 4019
    .line 4020
    move-result v60

    .line 4021
    iget-object v7, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4022
    .line 4023
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4024
    .line 4025
    iget-boolean v8, v7, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->keepCleanupSettled:Z

    .line 4026
    .line 4027
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->keepPostbootSummary:Lcom/xuannguyen/cmtoppo/core/KeepPostbootSummary;

    .line 4028
    .line 4029
    move-object/from16 v54, v1

    .line 4030
    .line 4031
    move-object/from16 v55, v2

    .line 4032
    .line 4033
    move-object/from16 v57, v3

    .line 4034
    .line 4035
    move-object/from16 v59, v4

    .line 4036
    .line 4037
    move-object/from16 v62, v7

    .line 4038
    .line 4039
    move/from16 v61, v8

    .line 4040
    .line 4041
    move-object/from16 v56, v32

    .line 4042
    .line 4043
    invoke-direct/range {v54 .. v64}, Lcom/xuannguyen/cmtoppo/core/JobDisposition$Committed;-><init>(Lcom/xuannguyen/cmtoppo/core/SessionProjection;Ljava/io/File;Lcom/xuannguyen/cmtoppo/CompletionBoot;Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/String;ZZLcom/xuannguyen/cmtoppo/core/KeepPostbootSummary;Ljava/lang/Boolean;Ljava/util/ArrayList;)V

    .line 4044
    .line 4045
    .line 4046
    iget-object v2, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4047
    .line 4048
    move-object v7, v2

    .line 4049
    check-cast v7, Ljava/lang/String;

    .line 4050
    .line 4051
    move-object/from16 v2, p1

    .line 4052
    .line 4053
    move-wide/from16 v3, v27

    .line 4054
    .line 4055
    invoke-direct/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;-><init>(Lcom/xuannguyen/cmtoppo/core/JobDisposition;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 4056
    .line 4057
    .line 4058
    return-object v0

    .line 4059
    :catchall_fda
    move-exception v0

    .line 4060
    goto :goto_fe1

    .line 4061
    :catchall_fdc
    move-exception v0

    .line 4062
    :try_start_fdd
    invoke-static {v3}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 4063
    .line 4064
    .line 4065
    throw v0
    :try_end_fe1
    .catchall {:try_start_fdd .. :try_end_fe1} :catchall_fda

    .line 4066
    :goto_fe1
    :try_start_fe1
    throw v0
    :try_end_fe2
    .catchall {:try_start_fe1 .. :try_end_fe2} :catchall_fe2

    .line 4067
    :catchall_fe2
    move-exception v0

    .line 4068
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 4069
    .line 4070
    .line 4071
    throw v0

    .line 4072
    :cond_fe7
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 4073
    .line 4074
    .line 4075
    goto/16 :goto_74a

    .line 4076
    .line 4077
    :cond_fec
    move-object/from16 v11, p1

    .line 4078
    .line 4079
    move/from16 v16, v4

    .line 4080
    .line 4081
    move-object v9, v6

    .line 4082
    move-wide/from16 v65, v27

    .line 4083
    .line 4084
    move-object/from16 v6, v32

    .line 4085
    .line 4086
    move/from16 v67, v37

    .line 4087
    .line 4088
    move-object/from16 v0, v63

    .line 4089
    .line 4090
    iget-object v4, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4091
    .line 4092
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4093
    .line 4094
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->getEffectiveCleanRecovery()Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 4095
    .line 4096
    .line 4097
    move-result-object v4

    .line 4098
    move/from16 v18, v15

    .line 4099
    .line 4100
    iget-object v15, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4101
    .line 4102
    check-cast v15, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4103
    .line 4104
    iget v15, v15, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->writtenBootCount:I

    .line 4105
    .line 4106
    move-wide/from16 v27, v2

    .line 4107
    .line 4108
    if-ltz v15, :cond_1014

    .line 4109
    .line 4110
    iget v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 4111
    .line 4112
    if-le v2, v15, :cond_1014

    .line 4113
    .line 4114
    move/from16 v2, v26

    .line 4115
    .line 4116
    goto :goto_1015

    .line 4117
    :cond_1014
    const/4 v2, 0x0

    .line 4118
    :goto_1015
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isRetryableAbortOrReboot()Z

    .line 4119
    .line 4120
    .line 4121
    move-result v3

    .line 4122
    if-eqz v3, :cond_1024

    .line 4123
    .line 4124
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->VIVO_UE_PRE_KSUCCESS_REBOOT:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 4125
    .line 4126
    if-eq v4, v3, :cond_1021

    .line 4127
    .line 4128
    if-eqz v2, :cond_1024

    .line 4129
    .line 4130
    :cond_1021
    move/from16 v15, v26

    .line 4131
    .line 4132
    goto :goto_1025

    .line 4133
    :cond_1024
    const/4 v15, 0x0

    .line 4134
    :goto_1025
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->VIVO_UE_PRE_KSUCCESS_REBOOT:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 4135
    .line 4136
    if-ne v4, v2, :cond_1034

    .line 4137
    .line 4138
    iget-boolean v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->launching:Z

    .line 4139
    .line 4140
    if-nez v2, :cond_1034

    .line 4141
    .line 4142
    iget-boolean v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->busy:Z

    .line 4143
    .line 4144
    if-nez v2, :cond_1034

    .line 4145
    .line 4146
    move/from16 v2, v26

    .line 4147
    .line 4148
    goto :goto_1035

    .line 4149
    :cond_1034
    const/4 v2, 0x0

    .line 4150
    :goto_1035
    if-eqz v2, :cond_1047

    .line 4151
    .line 4152
    const v3, 0x7f0b0b20

    .line 4153
    .line 4154
    .line 4155
    move/from16 p1, v2

    .line 4156
    .line 4157
    move/from16 v19, v15

    .line 4158
    .line 4159
    const/4 v2, 0x0

    .line 4160
    new-array v15, v2, [Ljava/lang/Object;

    .line 4161
    .line 4162
    invoke-static {v3, v15}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4163
    .line 4164
    .line 4165
    move-result-object v2

    .line 4166
    move-object v15, v2

    .line 4167
    goto :goto_104c

    .line 4168
    :cond_1047
    move/from16 p1, v2

    .line 4169
    .line 4170
    move/from16 v19, v15

    .line 4171
    .line 4172
    const/4 v15, 0x0

    .line 4173
    :goto_104c
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 4174
    .line 4175
    .line 4176
    move-result-object v2

    .line 4177
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 4178
    .line 4179
    if-ne v2, v3, :cond_107d

    .line 4180
    .line 4181
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->lastTerminalProbeCause:Ljava/lang/String;

    .line 4182
    .line 4183
    move-object/from16 v22, v15

    .line 4184
    .line 4185
    const-string v15, "CMT_ROOT_RESTART_REQUIRED"

    .line 4186
    .line 4187
    invoke-static {v2, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4188
    .line 4189
    .line 4190
    move-result v2

    .line 4191
    if-eqz v2, :cond_107f

    .line 4192
    .line 4193
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->lastTerminalProbeKey:Ljava/lang/String;

    .line 4194
    .line 4195
    invoke-static {v2, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4196
    .line 4197
    .line 4198
    move-result v2

    .line 4199
    if-eqz v2, :cond_107f

    .line 4200
    .line 4201
    iget-object v2, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4202
    .line 4203
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4204
    .line 4205
    iget-boolean v13, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineOwned:Z

    .line 4206
    .line 4207
    if-nez v13, :cond_107f

    .line 4208
    .line 4209
    iget-boolean v13, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasWorkerRequested:Z

    .line 4210
    .line 4211
    if-nez v13, :cond_107f

    .line 4212
    .line 4213
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->ledger:Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 4214
    .line 4215
    iget-boolean v2, v2, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->crossedWriteBoundary:Z

    .line 4216
    .line 4217
    if-nez v2, :cond_107f

    .line 4218
    .line 4219
    move/from16 v2, v26

    .line 4220
    .line 4221
    goto :goto_1080

    .line 4222
    :cond_107d
    move-object/from16 v22, v15

    .line 4223
    .line 4224
    :cond_107f
    const/4 v2, 0x0

    .line 4225
    :goto_1080
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 4226
    .line 4227
    .line 4228
    move-result-object v13

    .line 4229
    sget-object v15, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_OTHER_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 4230
    .line 4231
    if-ne v13, v15, :cond_1094

    .line 4232
    .line 4233
    const v2, 0x7f0b0b34

    .line 4234
    .line 4235
    .line 4236
    const/4 v13, 0x0

    .line 4237
    new-array v3, v13, [Ljava/lang/Object;

    .line 4238
    .line 4239
    invoke-static {v2, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4240
    .line 4241
    .line 4242
    move-result-object v2

    .line 4243
    :goto_1092
    move-object v13, v2

    .line 4244
    goto :goto_10b2

    .line 4245
    :cond_1094
    const/4 v13, 0x0

    .line 4246
    if-eqz v2, :cond_10a1

    .line 4247
    .line 4248
    const v2, 0x7f0b0172

    .line 4249
    .line 4250
    .line 4251
    new-array v3, v13, [Ljava/lang/Object;

    .line 4252
    .line 4253
    invoke-static {v2, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4254
    .line 4255
    .line 4256
    move-result-object v2

    .line 4257
    goto :goto_1092

    .line 4258
    :cond_10a1
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 4259
    .line 4260
    .line 4261
    move-result-object v2

    .line 4262
    if-ne v2, v3, :cond_10b1

    .line 4263
    .line 4264
    const v2, 0x7f0b0b36

    .line 4265
    .line 4266
    .line 4267
    new-array v3, v13, [Ljava/lang/Object;

    .line 4268
    .line 4269
    invoke-static {v2, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4270
    .line 4271
    .line 4272
    move-result-object v2

    .line 4273
    goto :goto_1092

    .line 4274
    :cond_10b1
    const/4 v13, 0x0

    .line 4275
    :goto_10b2
    iget-object v2, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4276
    .line 4277
    move-object v3, v2

    .line 4278
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4279
    .line 4280
    iput-object v7, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 4281
    .line 4282
    const/4 v15, 0x0

    .line 4283
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 4284
    .line 4285
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4286
    .line 4287
    iput-object v14, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4288
    .line 4289
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4290
    .line 4291
    iput-object v6, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$5:Ljava/io/File;

    .line 4292
    .line 4293
    iput-object v9, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$6:Ljava/lang/String;

    .line 4294
    .line 4295
    iput-object v15, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$8:Ljava/lang/String;

    .line 4296
    .line 4297
    iput-object v11, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$9:Ljava/lang/Object;

    .line 4298
    .line 4299
    iput-object v10, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4300
    .line 4301
    iput-object v12, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 4302
    .line 4303
    iput-object v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$12:Ljava/io/Serializable;

    .line 4304
    .line 4305
    iput-object v5, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$13:Ljava/lang/Object;

    .line 4306
    .line 4307
    iput-object v4, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$14:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 4308
    .line 4309
    move-object/from16 v2, v22

    .line 4310
    .line 4311
    iput-object v2, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$15:Lcom/xuannguyen/cmtoppo/UiText;

    .line 4312
    .line 4313
    iput-object v13, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->L$16:Lcom/xuannguyen/cmtoppo/UiText;

    .line 4314
    .line 4315
    move-object/from16 v63, v0

    .line 4316
    .line 4317
    move-wide/from16 v0, v27

    .line 4318
    .line 4319
    iput-wide v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$0:J

    .line 4320
    .line 4321
    move-wide/from16 v1, v65

    .line 4322
    .line 4323
    iput-wide v1, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->J$1:J

    .line 4324
    .line 4325
    move/from16 v0, v18

    .line 4326
    .line 4327
    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$0:I

    .line 4328
    .line 4329
    move/from16 v0, v16

    .line 4330
    .line 4331
    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$1:I

    .line 4332
    .line 4333
    move/from16 v0, v23

    .line 4334
    .line 4335
    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$2:I

    .line 4336
    .line 4337
    move/from16 v0, v21

    .line 4338
    .line 4339
    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$3:I

    .line 4340
    .line 4341
    move/from16 v0, v67

    .line 4342
    .line 4343
    iput-boolean v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->Z$0:Z

    .line 4344
    .line 4345
    move/from16 v0, v19

    .line 4346
    .line 4347
    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$5:I

    .line 4348
    .line 4349
    move/from16 v15, p1

    .line 4350
    .line 4351
    iput v15, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->I$6:I

    .line 4352
    .line 4353
    const/16 v0, 0xd

    .line 4354
    .line 4355
    iput v0, v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 4356
    .line 4357
    move-object v0, v4

    .line 4358
    move-object v4, v7

    .line 4359
    move-object v7, v8

    .line 4360
    move-object v8, v5

    .line 4361
    move-wide/from16 v68, v1

    .line 4362
    .line 4363
    move-object/from16 v1, p0

    .line 4364
    .line 4365
    move-object v2, v6

    .line 4366
    move-wide/from16 v5, v68

    .line 4367
    .line 4368
    invoke-virtual/range {v1 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->computeFlashTelemetry(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;JLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 4369
    .line 4370
    .line 4371
    move-result-object v3

    .line 4372
    move-object/from16 v32, v2

    .line 4373
    .line 4374
    move-wide/from16 v27, v5

    .line 4375
    .line 4376
    move-object v6, v1

    .line 4377
    move-object/from16 v1, v25

    .line 4378
    .line 4379
    if-ne v3, v1, :cond_111d

    .line 4380
    .line 4381
    :goto_111c
    return-object v1

    .line 4382
    :cond_111d
    move-object v1, v4

    .line 4383
    move-object/from16 v20, v8

    .line 4384
    .line 4385
    move-object v5, v10

    .line 4386
    move-object v10, v13

    .line 4387
    move v2, v15

    .line 4388
    move-object/from16 v8, v22

    .line 4389
    .line 4390
    move-object v4, v0

    .line 4391
    move-object v0, v3

    .line 4392
    move-object v15, v9

    .line 4393
    move-object/from16 v3, v32

    .line 4394
    .line 4395
    move-object/from16 v9, v63

    .line 4396
    .line 4397
    goto/16 :goto_7f

    .line 4398
    .line 4399
    :goto_112e
    move-object v11, v0

    .line 4400
    check-cast v11, Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;

    .line 4401
    .line 4402
    iget-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4403
    .line 4404
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4405
    .line 4406
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->sanitizedFailureRaw:Ljava/lang/String;

    .line 4407
    .line 4408
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->VIVO_UE_OVERHEAT_ABORT:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 4409
    .line 4410
    sget-object v13, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->PRE_WRITE_INTERRUPTED:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 4411
    .line 4412
    filled-new-array {v7, v13}, [Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 4413
    .line 4414
    .line 4415
    move-result-object v7

    .line 4416
    invoke-static {v7}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    .line 4417
    .line 4418
    .line 4419
    move-result-object v7

    .line 4420
    invoke-interface {v7, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 4421
    .line 4422
    .line 4423
    move-result v7

    .line 4424
    if-eqz v7, :cond_1165

    .line 4425
    .line 4426
    if-eqz v0, :cond_1165

    .line 4427
    .line 4428
    iget-boolean v7, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->isFlashScreen:Z

    .line 4429
    .line 4430
    if-nez v7, :cond_1162

    .line 4431
    .line 4432
    iget-boolean v7, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->rootProbed:Z

    .line 4433
    .line 4434
    if-nez v7, :cond_1165

    .line 4435
    .line 4436
    iget-object v7, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4437
    .line 4438
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4439
    .line 4440
    iget v7, v7, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->writtenBootCount:I

    .line 4441
    .line 4442
    if-ltz v7, :cond_1162

    .line 4443
    .line 4444
    move-object/from16 v21, v0

    .line 4445
    .line 4446
    iget v0, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 4447
    .line 4448
    if-gt v0, v7, :cond_116b

    .line 4449
    .line 4450
    goto :goto_1168

    .line 4451
    :cond_1162
    move-object/from16 v21, v0

    .line 4452
    .line 4453
    goto :goto_1168

    .line 4454
    :cond_1165
    move-object/from16 v21, v0

    .line 4455
    .line 4456
    goto :goto_116b

    .line 4457
    :goto_1168
    move/from16 v0, v26

    .line 4458
    .line 4459
    goto :goto_116c

    .line 4460
    :cond_116b
    :goto_116b
    const/4 v0, 0x0

    .line 4461
    :goto_116c
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 4462
    .line 4463
    .line 4464
    move-result-object v7

    .line 4465
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->getAllowsPreparation()Z

    .line 4466
    .line 4467
    .line 4468
    move-result v7

    .line 4469
    if-nez v7, :cond_1185

    .line 4470
    .line 4471
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isRetryableAbortOrReboot()Z

    .line 4472
    .line 4473
    .line 4474
    move-result v7

    .line 4475
    if-eqz v7, :cond_11a4

    .line 4476
    .line 4477
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 4478
    .line 4479
    .line 4480
    move-result-object v6

    .line 4481
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 4482
    .line 4483
    if-eq v6, v7, :cond_1185

    .line 4484
    .line 4485
    goto :goto_11a4

    .line 4486
    :cond_1185
    iget-boolean v6, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->busy:Z

    .line 4487
    .line 4488
    if-nez v6, :cond_11a4

    .line 4489
    .line 4490
    iget-boolean v6, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->launching:Z

    .line 4491
    .line 4492
    if-nez v6, :cond_11a4

    .line 4493
    .line 4494
    iget-boolean v6, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->isFlashScreen:Z

    .line 4495
    .line 4496
    if-eqz v6, :cond_119f

    .line 4497
    .line 4498
    iget-object v6, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4499
    .line 4500
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4501
    .line 4502
    iget-boolean v7, v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->pendingWorker:Z

    .line 4503
    .line 4504
    if-nez v7, :cond_11a1

    .line 4505
    .line 4506
    iget-boolean v6, v6, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->resumable:Z

    .line 4507
    .line 4508
    if-nez v6, :cond_11a1

    .line 4509
    .line 4510
    if-eq v4, v13, :cond_11a1

    .line 4511
    .line 4512
    :cond_119f
    if-eqz v0, :cond_11a4

    .line 4513
    .line 4514
    :cond_11a1
    move/from16 v0, v26

    .line 4515
    .line 4516
    goto :goto_11a5

    .line 4517
    :cond_11a4
    :goto_11a4
    const/4 v0, 0x0

    .line 4518
    :goto_11a5
    if-eqz v0, :cond_11f2

    .line 4519
    .line 4520
    iget-boolean v1, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->isFlashScreen:Z

    .line 4521
    .line 4522
    if-eqz v1, :cond_11f2

    .line 4523
    .line 4524
    iget-object v1, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4525
    .line 4526
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4527
    .line 4528
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 4529
    .line 4530
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/EngineResume;->getSupportOnly()Z

    .line 4531
    .line 4532
    .line 4533
    move-result v1

    .line 4534
    if-eqz v1, :cond_11c7

    .line 4535
    .line 4536
    const/4 v13, 0x0

    .line 4537
    new-array v1, v13, [Ljava/lang/Object;

    .line 4538
    .line 4539
    const v6, 0x7f0b010f

    .line 4540
    .line 4541
    .line 4542
    invoke-static {v6, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4543
    .line 4544
    .line 4545
    move-result-object v1

    .line 4546
    :goto_11c1
    move-object/from16 v68, v12

    .line 4547
    .line 4548
    move-object v12, v1

    .line 4549
    move-object/from16 v1, v68

    .line 4550
    .line 4551
    goto :goto_11f5

    .line 4552
    :cond_11c7
    const/4 v13, 0x0

    .line 4553
    iget-object v1, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4554
    .line 4555
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4556
    .line 4557
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 4558
    .line 4559
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CONTINUE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 4560
    .line 4561
    if-ne v1, v6, :cond_11dc

    .line 4562
    .line 4563
    const v1, 0x7f0b0109

    .line 4564
    .line 4565
    .line 4566
    new-array v6, v13, [Ljava/lang/Object;

    .line 4567
    .line 4568
    invoke-static {v1, v6}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4569
    .line 4570
    .line 4571
    move-result-object v1

    .line 4572
    goto :goto_11c1

    .line 4573
    :cond_11dc
    if-eqz v21, :cond_11e8

    .line 4574
    .line 4575
    const v1, 0x7f0b0686

    .line 4576
    .line 4577
    .line 4578
    new-array v6, v13, [Ljava/lang/Object;

    .line 4579
    .line 4580
    invoke-static {v1, v6}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4581
    .line 4582
    .line 4583
    move-result-object v1

    .line 4584
    goto :goto_11c1

    .line 4585
    :cond_11e8
    const v1, 0x7f0b067b

    .line 4586
    .line 4587
    .line 4588
    new-array v6, v13, [Ljava/lang/Object;

    .line 4589
    .line 4590
    invoke-static {v1, v6}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 4591
    .line 4592
    .line 4593
    move-result-object v1

    .line 4594
    goto :goto_11c1

    .line 4595
    :cond_11f2
    const/4 v13, 0x0

    .line 4596
    move-object v1, v12

    .line 4597
    const/4 v12, 0x0

    .line 4598
    :goto_11f5
    move/from16 v39, v13

    .line 4599
    .line 4600
    if-eqz v0, :cond_11fc

    .line 4601
    .line 4602
    move-object/from16 v13, v21

    .line 4603
    .line 4604
    goto :goto_11fd

    .line 4605
    :cond_11fc
    const/4 v13, 0x0

    .line 4606
    :goto_11fd
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;

    .line 4607
    .line 4608
    move-object v6, v1

    .line 4609
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobDisposition$ActiveOrPreparing;

    .line 4610
    .line 4611
    iget-object v5, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4612
    .line 4613
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 4614
    .line 4615
    move v7, v2

    .line 4616
    move-object v2, v5

    .line 4617
    if-eqz v19, :cond_120d

    .line 4618
    .line 4619
    move/from16 v5, v26

    .line 4620
    .line 4621
    goto :goto_120f

    .line 4622
    :cond_120d
    move/from16 v5, v39

    .line 4623
    .line 4624
    :goto_120f
    move-object v14, v6

    .line 4625
    if-eqz v19, :cond_1215

    .line 4626
    .line 4627
    move/from16 v6, v26

    .line 4628
    .line 4629
    goto :goto_1217

    .line 4630
    :cond_1215
    move/from16 v6, v39

    .line 4631
    .line 4632
    :goto_1217
    if-eqz v7, :cond_121c

    .line 4633
    .line 4634
    move/from16 v7, v26

    .line 4635
    .line 4636
    goto :goto_121e

    .line 4637
    :cond_121c
    move/from16 v7, v39

    .line 4638
    .line 4639
    :goto_121e
    invoke-direct/range {v1 .. v13}, Lcom/xuannguyen/cmtoppo/core/JobDisposition$ActiveOrPreparing;-><init>(Lcom/xuannguyen/cmtoppo/core/SessionProjection;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/CleanRecovery;ZZZLcom/xuannguyen/cmtoppo/UiText;Ljava/lang/Boolean;Lcom/xuannguyen/cmtoppo/UiText;Lcom/xuannguyen/cmtoppo/core/FlashTelemetry;Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/String;)V

    .line 4640
    .line 4641
    .line 4642
    iget-object v2, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4643
    .line 4644
    move-object v11, v2

    .line 4645
    check-cast v11, Ljava/lang/String;

    .line 4646
    .line 4647
    move-object v4, v0

    .line 4648
    move-object v5, v1

    .line 4649
    move-object v10, v15

    .line 4650
    move-object/from16 v6, v16

    .line 4651
    .line 4652
    move-object/from16 v9, v20

    .line 4653
    .line 4654
    move-wide/from16 v7, v27

    .line 4655
    .line 4656
    invoke-direct/range {v4 .. v11}, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;-><init>(Lcom/xuannguyen/cmtoppo/core/JobDisposition;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 4657
    .line 4658
    .line 4659
    return-object v4

    .line 4660
    :goto_1233
    iget-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4661
    .line 4662
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4663
    .line 4664
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->rawStatusJsonText:Ljava/lang/String;

    .line 4665
    .line 4666
    if-eqz v0, :cond_1259

    .line 4667
    .line 4668
    :try_start_123b
    invoke-static {v0}, Landroidx/compose/ui/unit/DpKt;->parse(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/CoreEvent;

    .line 4669
    .line 4670
    .line 4671
    move-result-object v0
    :try_end_123f
    .catchall {:try_start_123b .. :try_end_123f} :catchall_1240

    .line 4672
    goto :goto_1245

    .line 4673
    :catchall_1240
    move-exception v0

    .line 4674
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 4675
    .line 4676
    .line 4677
    move-result-object v0

    .line 4678
    :goto_1245
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 4679
    .line 4680
    if-eqz v1, :cond_124a

    .line 4681
    .line 4682
    const/4 v0, 0x0

    .line 4683
    :cond_124a
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;

    .line 4684
    .line 4685
    if-eqz v0, :cond_1259

    .line 4686
    .line 4687
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 4688
    .line 4689
    const-string v2, "engine_cancel"

    .line 4690
    .line 4691
    invoke-static {v1, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4692
    .line 4693
    .line 4694
    move-result v1

    .line 4695
    if-eqz v1, :cond_1259

    .line 4696
    .line 4697
    goto :goto_125a

    .line 4698
    :cond_1259
    const/4 v0, 0x0

    .line 4699
    :goto_125a
    iget-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4700
    .line 4701
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 4702
    .line 4703
    if-eqz v0, :cond_1265

    .line 4704
    .line 4705
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->getLabel()Lcom/xuannguyen/cmtoppo/UiText;

    .line 4706
    .line 4707
    .line 4708
    move-result-object v2

    .line 4709
    goto :goto_1266

    .line 4710
    :cond_1265
    const/4 v2, 0x0

    .line 4711
    :goto_1266
    if-eqz v0, :cond_1275

    .line 4712
    .line 4713
    iget v3, v4, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->currentFlashStep:I

    .line 4714
    .line 4715
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 4716
    .line 4717
    invoke-static {v3, v0}, Lkotlin/UnsignedKt;->engineStep(ILjava/lang/String;)I

    .line 4718
    .line 4719
    .line 4720
    move-result v0

    .line 4721
    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    .line 4722
    .line 4723
    .line 4724
    move-result-object v0

    .line 4725
    goto :goto_1276

    .line 4726
    :cond_1275
    const/4 v0, 0x0

    .line 4727
    :goto_1276
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/JobDisposition$CancellingInFlight;

    .line 4728
    .line 4729
    invoke-direct {v3, v1, v2, v0}, Lcom/xuannguyen/cmtoppo/core/JobDisposition$CancellingInFlight;-><init>(Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/Integer;)V

    .line 4730
    .line 4731
    .line 4732
    iget-object v0, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4733
    .line 4734
    move-object v7, v0

    .line 4735
    check-cast v7, Ljava/lang/String;

    .line 4736
    .line 4737
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;

    .line 4738
    .line 4739
    move-object v1, v3

    .line 4740
    move-object v5, v8

    .line 4741
    move-object v6, v9

    .line 4742
    move-object v2, v11

    .line 4743
    move-wide/from16 v3, v27

    .line 4744
    .line 4745
    invoke-direct/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;-><init>(Lcom/xuannguyen/cmtoppo/core/JobDisposition;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 4746
    .line 4747
    .line 4748
    return-object v0

    .line 4749
    :goto_128c
    iget-object v0, v15, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 4750
    .line 4751
    invoke-virtual {v6, v4, v5, v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->isSupersededProfile(JLjava/lang/String;)Z

    .line 4752
    .line 4753
    .line 4754
    move-result v0

    .line 4755
    if-nez v0, :cond_1297

    .line 4756
    .line 4757
    invoke-virtual {v6, v3}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->publishDisk(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)V

    .line 4758
    .line 4759
    .line 4760
    :cond_1297
    iget-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4761
    .line 4762
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 4763
    .line 4764
    iget-object v3, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 4765
    .line 4766
    check-cast v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 4767
    .line 4768
    move-wide v4, v1

    .line 4769
    move-object v1, v6

    .line 4770
    move-object/from16 v2, v23

    .line 4771
    .line 4772
    move-object v6, v0

    .line 4773
    invoke-virtual/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->toLiveState(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)Lcom/xuannguyen/cmtoppo/core/SessionLiveState;

    .line 4774
    .line 4775
    .line 4776
    move-result-object v0

    .line 4777
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4778
    .line 4779
    .line 4780
    invoke-static {v6, v0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->project(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionLiveState;)Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 4781
    .line 4782
    .line 4783
    move-result-object v0

    .line 4784
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;

    .line 4785
    .line 4786
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobDisposition$NoActiveJob;

    .line 4787
    .line 4788
    invoke-direct {v2, v0}, Lcom/xuannguyen/cmtoppo/core/JobDisposition$NoActiveJob;-><init>(Lcom/xuannguyen/cmtoppo/core/SessionProjection;)V

    .line 4789
    .line 4790
    .line 4791
    invoke-direct {v1, v2, v4, v5}, Lcom/xuannguyen/cmtoppo/core/JobReconcileOutcome;-><init>(Lcom/xuannguyen/cmtoppo/core/JobDisposition$NoActiveJob;J)V

    .line 4792
    .line 4793
    .line 4794
    return-object v1

    :pswitch_data_12ba
    .packed-switch 0x0
        :pswitch_3ac
        :pswitch_38d
        :pswitch_372
        :pswitch_33a
        :pswitch_2f8
        :pswitch_2c7
        :pswitch_28c
        :pswitch_236
        :pswitch_1ee
        :pswitch_1a6
        :pswitch_147
        :pswitch_e0
        :pswitch_83
        :pswitch_34
    .end packed-switch
.end method

.method public final recordObservedBootStamp(Ljava/lang/String;)V
    .registers 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_53

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_53

    .line 21
    .line 22
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v1, v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    if-eqz v1, :cond_21

    .line 30
    .line 31
    check-cast v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 32
    .line 33
    goto :goto_22

    .line 34
    :cond_21
    move-object v0, v2

    .line 35
    :goto_22
    if-eqz v0, :cond_4e

    .line 36
    .line 37
    invoke-virtual {v0, v2, v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_4e

    .line 42
    .line 43
    :try_start_2a
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 44
    .line 45
    .line 46
    move-result-object v1
    :try_end_2e
    .catchall {:try_start_2a .. :try_end_2e} :catchall_41

    .line 47
    :try_start_2e
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->engineBootStamp$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V
    :try_end_33
    .catchall {:try_start_2e .. :try_end_33} :catchall_43

    .line 50
    .line 51
    .line 52
    :try_start_33
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_36
    .catchall {:try_start_33 .. :try_end_36} :catchall_41

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :catchall_41
    move-exception p0

    .line 67
    goto :goto_48

    .line 68
    :catchall_43
    move-exception p0

    .line 69
    :try_start_44
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 70
    .line 71
    .line 72
    throw p0
    :try_end_48
    .catchall {:try_start_44 .. :try_end_48} :catchall_41

    .line 73
    :goto_48
    :try_start_48
    throw p0
    :try_end_49
    .catchall {:try_start_48 .. :try_end_49} :catchall_49

    .line 74
    :catchall_49
    move-exception p0

    .line 75
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_4e
    const-string p0, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 80
    .line 81
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_53
    return-void
.end method

.method public final resetLogCursorSync()V
    .registers 5

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->cacheLock:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    const/4 v2, 0x0

    .line 7
    :try_start_6
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->logCursor:Lcom/xuannguyen/cmtoppo/core/SessionStateStore$LogTailCursor;
    :try_end_8
    .catchall {:try_start_6 .. :try_end_8} :catchall_5d

    .line 8
    .line 9
    monitor-exit v1

    .line 10
    const-string v0, ""

    .line 11
    .line 12
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->timingWorker:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->flashTiming:Lcom/xuannguyen/cmtoppo/core/FlashTiming;

    .line 15
    .line 16
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v1, v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 21
    .line 22
    if-eqz v1, :cond_1a

    .line 23
    .line 24
    check-cast v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 25
    .line 26
    goto :goto_1b

    .line 27
    :cond_1a
    move-object v0, v2

    .line 28
    :goto_1b
    if-eqz v0, :cond_57

    .line 29
    .line 30
    invoke-virtual {v0, v2, v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_57

    .line 35
    .line 36
    :try_start_23
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 37
    .line 38
    .line 39
    move-result-object v1
    :try_end_27
    .catchall {:try_start_23 .. :try_end_27} :catchall_4a

    .line 40
    :try_start_27
    sget-object v2, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->logs$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 43
    .line 44
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const-string v2, ""

    .line 48
    .line 49
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->mappedWorker$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 50
    .line 51
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget-object v2, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 55
    .line 56
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->mappedImages$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V
    :try_end_3c
    .catchall {:try_start_27 .. :try_end_3c} :catchall_4c

    .line 59
    .line 60
    .line 61
    :try_start_3c
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_3f
    .catchall {:try_start_3c .. :try_end_3f} :catchall_4a

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :catchall_4a
    move-exception p0

    .line 76
    goto :goto_51

    .line 77
    :catchall_4c
    move-exception p0

    .line 78
    :try_start_4d
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 79
    .line 80
    .line 81
    throw p0
    :try_end_51
    .catchall {:try_start_4d .. :try_end_51} :catchall_4a

    .line 82
    :goto_51
    :try_start_51
    throw p0
    :try_end_52
    .catchall {:try_start_51 .. :try_end_52} :catchall_52

    .line 83
    :catchall_52
    move-exception p0

    .line 84
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 85
    .line 86
    .line 87
    throw p0

    .line 88
    :cond_57
    const-string p0, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 89
    .line 90
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :catchall_5d
    move-exception p0

    .line 95
    monitor-exit v1

    .line 96
    throw p0
.end method

.method public final setWorkerObservation(Lcom/xuannguyen/cmtoppo/core/WorkerObservation;)V
    .registers 2

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->workerObservation$delegate:Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/ParcelableSnapshotMutableState;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final syncDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;IZLjava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    instance-of v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;

    .line 6
    .line 7
    if-eqz v2, :cond_17

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->label:I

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
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->label:I

    .line 22
    .line 23
    goto :goto_1c

    .line 24
    :cond_17
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_1c
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 32
    .line 33
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v4, :cond_37

    .line 38
    .line 39
    if-ne v4, v5, :cond_31

    .line 40
    .line 41
    iget-wide v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->J$0:J

    .line 42
    .line 43
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->L$0:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 44
    .line 45
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object v10, v2

    .line 49
    goto :goto_79

    .line 50
    :cond_31
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-object v6

    .line 56
    :cond_37
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->profileEpoch:Ljava/util/concurrent/atomic/AtomicLong;

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 62
    .line 63
    .line 64
    move-result-wide v7

    .line 65
    new-instance v9, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 68
    .line 69
    .line 70
    move-result-object v13

    .line 71
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v14

    .line 75
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 76
    .line 77
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->currentBootStamp()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v15

    .line 81
    move-object/from16 v10, p1

    .line 82
    .line 83
    move-object/from16 v11, p2

    .line 84
    .line 85
    move/from16 v12, p3

    .line 86
    .line 87
    move/from16 v16, p4

    .line 88
    .line 89
    move-object/from16 v17, p5

    .line 90
    .line 91
    move/from16 v18, p6

    .line 92
    .line 93
    invoke-direct/range {v9 .. v18}, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ILcom/xuannguyen/cmtoppo/core/WorkerObservation;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V

    .line 94
    .line 95
    .line 96
    sget-object v1, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 97
    .line 98
    sget-object v1, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 99
    .line 100
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;

    .line 101
    .line 102
    const/4 v10, 0x2

    .line 103
    invoke-direct {v4, v0, v9, v6, v10}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 104
    .line 105
    .line 106
    move-object/from16 v10, p1

    .line 107
    .line 108
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->L$0:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 109
    .line 110
    iput-wide v7, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->J$0:J

    .line 111
    .line 112
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->label:I

    .line 113
    .line 114
    invoke-static {v1, v4, v2}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-ne v1, v3, :cond_78

    .line 119
    .line 120
    return-object v3

    .line 121
    :cond_78
    move-wide v3, v7

    .line 122
    :goto_79
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 123
    .line 124
    iget-object v2, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v0, v3, v4, v2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->isSupersededProfile(JLjava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-nez v2, :cond_86

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->publishDisk(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)V

    .line 133
    .line 134
    .line 135
    :cond_86
    return-object v1
.end method

.method public final syncTimelineInternal(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 36

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v11, p2

    .line 6
    .line 7
    move-object/from16 v12, p3

    .line 8
    .line 9
    move-object/from16 v9, p4

    .line 10
    .line 11
    move-object/from16 v8, p5

    .line 12
    .line 13
    move-object/from16 v0, p7

    .line 14
    .line 15
    iget-object v2, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->timelineGateway:Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;

    .line 16
    .line 17
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$1;->this$0:Lcom/xuannguyen/cmtoppo/MainViewModel;

    .line 18
    .line 19
    instance-of v2, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;

    .line 20
    .line 21
    if-eqz v2, :cond_26

    .line 22
    .line 23
    move-object v2, v0

    .line 24
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;

    .line 25
    .line 26
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->label:I

    .line 27
    .line 28
    const/high16 v4, -0x80000000

    .line 29
    .line 30
    and-int v5, v3, v4

    .line 31
    .line 32
    if-eqz v5, :cond_26

    .line 33
    .line 34
    sub-int/2addr v3, v4

    .line 35
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->label:I

    .line 36
    .line 37
    :goto_24
    move-object v14, v2

    .line 38
    goto :goto_2c

    .line 39
    :cond_26
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;

    .line 40
    .line 41
    invoke-direct {v2, v6, v0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 42
    .line 43
    .line 44
    goto :goto_24

    .line 45
    :goto_2c
    iget-object v0, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->result:Ljava/lang/Object;

    .line 46
    .line 47
    sget-object v15, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 48
    .line 49
    iget v2, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->label:I

    .line 50
    .line 51
    const/16 v16, 0x0

    .line 52
    .line 53
    const/16 v17, 0x0

    .line 54
    .line 55
    const/4 v3, 0x2

    .line 56
    const/4 v4, 0x1

    .line 57
    const/4 v5, 0x0

    .line 58
    if-eqz v2, :cond_71

    .line 59
    .line 60
    if-eq v2, v4, :cond_4c

    .line 61
    .line 62
    if-ne v2, v3, :cond_46

    .line 63
    .line 64
    iget-object v1, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$7:Ljava/util/List;

    .line 65
    .line 66
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_2d2

    .line 70
    .line 71
    :cond_46
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 72
    .line 73
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-object v16

    .line 77
    :cond_4c
    iget-boolean v1, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->Z$1:Z

    .line 78
    .line 79
    iget v2, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->I$0:I

    .line 80
    .line 81
    iget-boolean v7, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->Z$0:Z

    .line 82
    .line 83
    iget-object v8, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$5:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 84
    .line 85
    iget-object v9, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$4:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 86
    .line 87
    iget-object v10, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$3:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 88
    .line 89
    iget-object v11, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$2:Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 90
    .line 91
    iget-object v12, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$1:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 92
    .line 93
    iget-object v3, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$0:Ljava/io/File;

    .line 94
    .line 95
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move-object v5, v15

    .line 99
    move v15, v4

    .line 100
    move-object v4, v5

    .line 101
    move-object v5, v12

    .line 102
    move-object v12, v11

    .line 103
    move-object v11, v5

    .line 104
    move v5, v1

    .line 105
    move-object v1, v3

    .line 106
    move v3, v7

    .line 107
    move-object v7, v8

    .line 108
    move-object v8, v9

    .line 109
    move-object v9, v10

    .line 110
    move-object/from16 v18, v13

    .line 111
    .line 112
    goto/16 :goto_144

    .line 113
    .line 114
    :cond_71
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iget-object v7, v9, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 118
    .line 119
    iget-boolean v0, v9, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->launching:Z

    .line 120
    .line 121
    if-nez v0, :cond_7e

    .line 122
    .line 123
    iget-boolean v0, v9, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->busy:Z

    .line 124
    .line 125
    if-eqz v0, :cond_9c

    .line 126
    .line 127
    :cond_7e
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 128
    .line 129
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 130
    .line 131
    if-ne v0, v2, :cond_9c

    .line 132
    .line 133
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 134
    .line 135
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->currentBootStamp()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_9c

    .line 144
    .line 145
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_9c

    .line 154
    .line 155
    :cond_9a
    move-object v2, v5

    .line 156
    goto :goto_c1

    .line 157
    :cond_9c
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 158
    .line 159
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/EngineResume;->getSupportOnly()Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_ac

    .line 164
    .line 165
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->engineResume:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 166
    .line 167
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    :goto_aa
    move-object v2, v0

    .line 172
    goto :goto_c1

    .line 173
    :cond_ac
    iget-boolean v0, v9, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->startupHydrated:Z

    .line 174
    .line 175
    if-eqz v0, :cond_9a

    .line 176
    .line 177
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 178
    .line 179
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-nez v0, :cond_9a

    .line 184
    .line 185
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 186
    .line 187
    sget-object v2, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 188
    .line 189
    if-ne v0, v2, :cond_9a

    .line 190
    .line 191
    const-string v0, "NEEDS_SUPPORT"

    .line 192
    .line 193
    goto :goto_aa

    .line 194
    :goto_c1
    iget-boolean v0, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->installCommitted:Z

    .line 195
    .line 196
    if-nez v0, :cond_105

    .line 197
    .line 198
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_100

    .line 203
    .line 204
    const-string v0, "done"

    .line 205
    .line 206
    if-eqz v1, :cond_100

    .line 207
    .line 208
    :try_start_cf
    new-instance v3, Ljava/io/File;

    .line 209
    .line 210
    invoke-direct {v3, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 218
    .line 219
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    invoke-static {v0, v3}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 228
    .line 229
    .line 230
    move-result-object v0
    :try_end_e6
    .catchall {:try_start_cf .. :try_end_e6} :catchall_e7

    .line 231
    goto :goto_ec

    .line 232
    :catchall_e7
    move-exception v0

    .line 233
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    :goto_ec
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 238
    .line 239
    instance-of v10, v0, Lkotlin/Result$Failure;

    .line 240
    .line 241
    if-eqz v10, :cond_f3

    .line 242
    .line 243
    move-object v0, v3

    .line 244
    :cond_f3
    check-cast v0, Ljava/lang/Boolean;

    .line 245
    .line 246
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-eqz v0, :cond_100

    .line 251
    .line 252
    iget-boolean v0, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->hasSuperSyncVerified:Z

    .line 253
    .line 254
    if-eqz v0, :cond_100

    .line 255
    .line 256
    goto :goto_105

    .line 257
    :cond_100
    move-object v3, v2

    .line 258
    move/from16 v2, v17

    .line 259
    .line 260
    :goto_103
    move-object v10, v5

    .line 261
    goto :goto_108

    .line 262
    :cond_105
    :goto_105
    move-object v3, v2

    .line 263
    move v2, v4

    .line 264
    goto :goto_103

    .line 265
    :goto_108
    invoke-virtual {v7, v4}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->restoresOtaFor(Z)Z

    .line 266
    .line 267
    .line 268
    move-result v5

    .line 269
    sget-object v0, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 270
    .line 271
    sget-object v0, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 272
    .line 273
    move-object/from16 v18, v0

    .line 274
    .line 275
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$updatePreloadSession$migrated$1;

    .line 276
    .line 277
    move-object/from16 v19, v10

    .line 278
    .line 279
    const/4 v10, 0x0

    .line 280
    move-object/from16 p7, v18

    .line 281
    .line 282
    move-object/from16 v18, v13

    .line 283
    .line 284
    move-object/from16 v13, p7

    .line 285
    .line 286
    move-object/from16 p7, v15

    .line 287
    .line 288
    move v15, v4

    .line 289
    move-object v4, v3

    .line 290
    move/from16 v3, p6

    .line 291
    .line 292
    invoke-direct/range {v0 .. v10}, Lcom/xuannguyen/cmtoppo/MainViewModel$updatePreloadSession$migrated$1;-><init>(Ljava/io/File;ZZLjava/lang/String;ZLcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;)V

    .line 293
    .line 294
    .line 295
    iput-object v1, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$0:Ljava/io/File;

    .line 296
    .line 297
    iput-object v11, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$1:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 298
    .line 299
    iput-object v12, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$2:Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 300
    .line 301
    iput-object v9, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$3:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 302
    .line 303
    iput-object v8, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$4:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 304
    .line 305
    iput-object v7, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$5:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 306
    .line 307
    iput-boolean v3, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->Z$0:Z

    .line 308
    .line 309
    iput v2, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->I$0:I

    .line 310
    .line 311
    iput-boolean v5, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->Z$1:Z

    .line 312
    .line 313
    iput v15, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->label:I

    .line 314
    .line 315
    invoke-static {v13, v0, v14}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    move-object/from16 v4, p7

    .line 320
    .line 321
    if-ne v0, v4, :cond_144

    .line 322
    .line 323
    goto/16 :goto_2d0

    .line 324
    .line 325
    :cond_144
    :goto_144
    move-object v10, v0

    .line 326
    check-cast v10, Ljava/util/List;

    .line 327
    .line 328
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    if-eqz v0, :cond_150

    .line 333
    .line 334
    sget-object v0, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_150
    const-string v0, "TARGET_FINGERPRINT_SEEN"

    .line 338
    .line 339
    invoke-interface {v10, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    if-eqz v0, :cond_180

    .line 344
    .line 345
    sget v0, Lcom/xuannguyen/cmtoppo/core/PostbootCompletionReceiver;->$r8$clinit:I

    .line 346
    .line 347
    move-object/from16 v13, v18

    .line 348
    .line 349
    iget-object v0, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->app:Landroid/app/Application;

    .line 350
    .line 351
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 352
    .line 353
    .line 354
    :try_start_161
    new-instance v6, Ljava/io/File;

    .line 355
    .line 356
    invoke-virtual {v0}, Landroid/content/Context;->createDeviceProtectedStorageContext()Landroid/content/Context;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-virtual {v0}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    const-string v7, "postboot-watch-ue.json"

    .line 365
    .line 366
    invoke-direct {v6, v0, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v6}, Ljava/io/File;->delete()Z
    :try_end_173
    .catchall {:try_start_161 .. :try_end_173} :catchall_174

    .line 370
    .line 371
    .line 372
    goto :goto_178

    .line 373
    :catchall_174
    move-exception v0

    .line 374
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 375
    .line 376
    .line 377
    :goto_178
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;->FingerprintSeen:Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;

    .line 378
    .line 379
    move-object/from16 p2, v1

    .line 380
    .line 381
    move-object/from16 p7, v4

    .line 382
    .line 383
    goto/16 :goto_242

    .line 384
    .line 385
    :cond_180
    move-object/from16 v13, v18

    .line 386
    .line 387
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-eqz v0, :cond_18d

    .line 392
    .line 393
    :cond_188
    move-object/from16 p2, v1

    .line 394
    .line 395
    move-object/from16 p7, v4

    .line 396
    .line 397
    goto :goto_1c5

    .line 398
    :cond_18d
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    :goto_191
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 403
    .line 404
    .line 405
    move-result v18

    .line 406
    if-eqz v18, :cond_188

    .line 407
    .line 408
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v18

    .line 412
    move-object/from16 v15, v18

    .line 413
    .line 414
    check-cast v15, Ljava/lang/String;

    .line 415
    .line 416
    move-object/from16 p1, v0

    .line 417
    .line 418
    const-string v0, "ADMIN_SUPPORT_REQUIRED"

    .line 419
    .line 420
    move-object/from16 p2, v1

    .line 421
    .line 422
    const-string v1, "ROOT_CLEANUP_FAILED"

    .line 423
    .line 424
    move-object/from16 p7, v4

    .line 425
    .line 426
    const-string v4, "ENGINE_FAILED"

    .line 427
    .line 428
    filled-new-array {v4, v0, v1}, [Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    invoke-interface {v0, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    if-eqz v0, :cond_1bd

    .line 441
    .line 442
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;->Failure:Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;

    .line 443
    .line 444
    goto/16 :goto_242

    .line 445
    .line 446
    :cond_1bd
    move-object/from16 v0, p1

    .line 447
    .line 448
    move-object/from16 v1, p2

    .line 449
    .line 450
    move-object/from16 v4, p7

    .line 451
    .line 452
    const/4 v15, 0x1

    .line 453
    goto :goto_191

    .line 454
    :goto_1c5
    const-string v0, "COMPLETED"

    .line 455
    .line 456
    invoke-interface {v10, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    if-eqz v0, :cond_241

    .line 461
    .line 462
    if-nez v3, :cond_239

    .line 463
    .line 464
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 465
    .line 466
    .line 467
    move-result v0

    .line 468
    if-nez v0, :cond_239

    .line 469
    .line 470
    iget-object v0, v12, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 471
    .line 472
    sget-object v1, Lcom/xuannguyen/cmtoppo/CompletionBoot;->BootedTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 473
    .line 474
    if-eq v0, v1, :cond_239

    .line 475
    .line 476
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->receipt:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 477
    .line 478
    if-eqz v0, :cond_1f1

    .line 479
    .line 480
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->sourceFingerprint:Ljava/lang/String;

    .line 481
    .line 482
    if-eqz v0, :cond_1f1

    .line 483
    .line 484
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 485
    .line 486
    .line 487
    move-result v1

    .line 488
    if-nez v1, :cond_1ea

    .line 489
    .line 490
    goto :goto_1eb

    .line 491
    :cond_1ea
    const/4 v0, 0x0

    .line 492
    :goto_1eb
    if-nez v0, :cond_1ee

    .line 493
    .line 494
    goto :goto_1f1

    .line 495
    :cond_1ee
    :goto_1ee
    move-object/from16 v23, v0

    .line 496
    .line 497
    goto :goto_200

    .line 498
    :cond_1f1
    :goto_1f1
    iget-object v0, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->probeSourceFingerprint:Ljava/lang/String;

    .line 499
    .line 500
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 501
    .line 502
    .line 503
    move-result v1

    .line 504
    if-nez v1, :cond_1fa

    .line 505
    .line 506
    goto :goto_1fb

    .line 507
    :cond_1fa
    const/4 v0, 0x0

    .line 508
    :goto_1fb
    if-nez v0, :cond_1ee

    .line 509
    .line 510
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 511
    .line 512
    goto :goto_1ee

    .line 513
    :goto_200
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 518
    .line 519
    .line 520
    iput-object v0, v6, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->armedPostbootWatchJobId:Ljava/lang/String;

    .line 521
    .line 522
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v21

    .line 526
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 527
    .line 528
    .line 529
    iget-object v0, v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 530
    .line 531
    iget-object v1, v12, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->targetFingerprint:Ljava/lang/String;

    .line 532
    .line 533
    iget-object v4, v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 534
    .line 535
    iget v6, v11, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->writtenBootCount:I

    .line 536
    .line 537
    iget-object v7, v9, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->installationHash:Ljava/lang/String;

    .line 538
    .line 539
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 540
    .line 541
    .line 542
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 543
    .line 544
    .line 545
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 546
    .line 547
    .line 548
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 549
    .line 550
    .line 551
    sget v8, Lcom/xuannguyen/cmtoppo/core/PostbootCompletionReceiver;->$r8$clinit:I

    .line 552
    .line 553
    iget-object v8, v13, Lcom/xuannguyen/cmtoppo/MainViewModel;->app:Landroid/app/Application;

    .line 554
    .line 555
    move-object/from16 v22, v0

    .line 556
    .line 557
    move-object/from16 v24, v1

    .line 558
    .line 559
    move-object/from16 v25, v4

    .line 560
    .line 561
    move/from16 v26, v6

    .line 562
    .line 563
    move-object/from16 v27, v7

    .line 564
    .line 565
    move-object/from16 v20, v8

    .line 566
    .line 567
    invoke-static/range {v20 .. v27}, Landroidx/core/os/BundleKt;->armKeepPostbootWatch(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 568
    .line 569
    .line 570
    :cond_239
    if-eqz v3, :cond_23e

    .line 571
    .line 572
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;->Committed:Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;

    .line 573
    .line 574
    goto :goto_242

    .line 575
    :cond_23e
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;->RebootRequested:Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;

    .line 576
    .line 577
    goto :goto_242

    .line 578
    :cond_241
    const/4 v0, 0x0

    .line 579
    :goto_242
    if-eqz v0, :cond_2d3

    .line 580
    .line 581
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline;->EVENT_NAMES:Ljava/util/List;

    .line 582
    .line 583
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 584
    .line 585
    .line 586
    move-result v1

    .line 587
    if-eqz v1, :cond_265

    .line 588
    .line 589
    const/4 v15, 0x1

    .line 590
    const/4 v4, 0x2

    .line 591
    if-eq v1, v15, :cond_25f

    .line 592
    .line 593
    if-eq v1, v4, :cond_262

    .line 594
    .line 595
    const/4 v6, 0x3

    .line 596
    if-eq v1, v6, :cond_25d

    .line 597
    .line 598
    const/4 v6, 0x4

    .line 599
    if-ne v1, v6, :cond_259

    .line 600
    .line 601
    goto :goto_25f

    .line 602
    :cond_259
    invoke-static {}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$1()V

    .line 603
    .line 604
    .line 605
    return-object v16

    .line 606
    :cond_25d
    if-nez v3, :cond_268

    .line 607
    .line 608
    :cond_25f
    :goto_25f
    move/from16 v17, v15

    .line 609
    .line 610
    goto :goto_268

    .line 611
    :cond_262
    move/from16 v17, v3

    .line 612
    .line 613
    goto :goto_268

    .line 614
    :cond_265
    const/4 v4, 0x2

    .line 615
    const/4 v15, 0x1

    .line 616
    goto :goto_25f

    .line 617
    :cond_268
    :goto_268
    if-eqz v17, :cond_2d3

    .line 618
    .line 619
    iget-boolean v1, v9, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->awaitTimelineUpload:Z

    .line 620
    .line 621
    const/4 v6, 0x0

    .line 622
    iput-object v6, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$0:Ljava/io/File;

    .line 623
    .line 624
    iput-object v6, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$1:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 625
    .line 626
    iput-object v6, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$2:Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 627
    .line 628
    iput-object v6, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$3:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 629
    .line 630
    iput-object v6, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$4:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 631
    .line 632
    iput-object v6, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$5:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 633
    .line 634
    iput-object v10, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->L$7:Ljava/util/List;

    .line 635
    .line 636
    iput-boolean v3, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->Z$0:Z

    .line 637
    .line 638
    iput v2, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->I$0:I

    .line 639
    .line 640
    iput-boolean v5, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->Z$1:Z

    .line 641
    .line 642
    iput v4, v14, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->label:I

    .line 643
    .line 644
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 645
    .line 646
    if-eqz v1, :cond_2ac

    .line 647
    .line 648
    sget-object v1, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 649
    .line 650
    sget-object v1, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 651
    .line 652
    new-instance v3, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$2$uploadTimeline$2;

    .line 653
    .line 654
    const/4 v4, 0x0

    .line 655
    move-object/from16 p3, v0

    .line 656
    .line 657
    move-object/from16 p0, v3

    .line 658
    .line 659
    move/from16 p5, v4

    .line 660
    .line 661
    move-object/from16 p4, v6

    .line 662
    .line 663
    move-object/from16 p1, v13

    .line 664
    .line 665
    invoke-direct/range {p0 .. p5}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$2$uploadTimeline$2;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;Lkotlin/coroutines/Continuation;B)V

    .line 666
    .line 667
    .line 668
    move-object/from16 v0, p0

    .line 669
    .line 670
    invoke-static {v1, v0, v14}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 675
    .line 676
    if-ne v0, v1, :cond_2a9

    .line 677
    .line 678
    move-object/from16 v4, p7

    .line 679
    .line 680
    move-object v2, v0

    .line 681
    goto :goto_2ce

    .line 682
    :cond_2a9
    :goto_2a9
    move-object/from16 v4, p7

    .line 683
    .line 684
    goto :goto_2ce

    .line 685
    :cond_2ac
    move-object/from16 v1, p2

    .line 686
    .line 687
    move-object/from16 v19, v6

    .line 688
    .line 689
    invoke-static {v13}, Landroidx/lifecycle/ViewModelKt;->getViewModelScope(Landroidx/lifecycle/ViewModel;)Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;

    .line 690
    .line 691
    .line 692
    move-result-object v3

    .line 693
    sget-object v5, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 694
    .line 695
    sget-object v5, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 696
    .line 697
    new-instance v6, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$2$uploadTimeline$2;

    .line 698
    .line 699
    const/4 v7, 0x1

    .line 700
    move-object/from16 p3, v0

    .line 701
    .line 702
    move-object/from16 p0, v6

    .line 703
    .line 704
    move/from16 p5, v7

    .line 705
    .line 706
    move-object/from16 p1, v13

    .line 707
    .line 708
    move-object/from16 p4, v19

    .line 709
    .line 710
    invoke-direct/range {p0 .. p5}, Lcom/xuannguyen/cmtoppo/MainViewModel$jobReconciler$2$uploadTimeline$2;-><init>(Lcom/xuannguyen/cmtoppo/MainViewModel;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/CmtopusTimeline$Trigger;Lkotlin/coroutines/Continuation;B)V

    .line 711
    .line 712
    .line 713
    move-object/from16 v0, p0

    .line 714
    .line 715
    invoke-static {v3, v5, v0, v4}, Lkotlinx/coroutines/DelayKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;I)Lkotlinx/coroutines/StandaloneCoroutine;

    .line 716
    .line 717
    .line 718
    goto :goto_2a9

    .line 719
    :goto_2ce
    if-ne v2, v4, :cond_2d1

    .line 720
    .line 721
    :goto_2d0
    return-object v4

    .line 722
    :cond_2d1
    move-object v1, v10

    .line 723
    :goto_2d2
    move-object v10, v1

    .line 724
    :cond_2d3
    return-object v10
.end method

.method public final syncTimelineNow(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p2

    .line 4
    .line 5
    move-object/from16 v1, p3

    .line 6
    .line 7
    instance-of v2, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;

    .line 8
    .line 9
    if-eqz v2, :cond_1a

    .line 10
    .line 11
    move-object v2, v1

    .line 12
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;

    .line 13
    .line 14
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->label:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v3, v5

    .line 19
    .line 20
    if-eqz v6, :cond_1a

    .line 21
    .line 22
    sub-int/2addr v3, v5

    .line 23
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->label:I

    .line 24
    .line 25
    :goto_18
    move-object v7, v2

    .line 26
    goto :goto_20

    .line 27
    :cond_1a
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;

    .line 28
    .line 29
    invoke-direct {v2, v0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 30
    .line 31
    .line 32
    goto :goto_18

    .line 33
    :goto_20
    iget-object v1, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v8, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 36
    .line 37
    iget v2, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->label:I

    .line 38
    .line 39
    const/4 v9, 0x2

    .line 40
    const/4 v10, 0x1

    .line 41
    const/4 v11, 0x0

    .line 42
    if-eqz v2, :cond_52

    .line 43
    .line 44
    if-eq v2, v10, :cond_39

    .line 45
    .line 46
    if-ne v2, v9, :cond_33

    .line 47
    .line 48
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-object v1

    .line 52
    :cond_33
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v11

    .line 58
    :cond_39
    iget-wide v2, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->J$1:J

    .line 59
    .line 60
    iget-wide v4, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->J$0:J

    .line 61
    .line 62
    iget-object v6, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$3:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 63
    .line 64
    iget-object v10, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$2:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 65
    .line 66
    iget-object v12, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$1:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 67
    .line 68
    iget-object v13, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$0:Ljava/io/File;

    .line 69
    .line 70
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move-wide/from16 v22, v2

    .line 74
    .line 75
    move-object v2, v6

    .line 76
    move-object v6, v10

    .line 77
    move-wide v9, v4

    .line 78
    move-wide/from16 v3, v22

    .line 79
    .line 80
    move-object v5, v1

    .line 81
    move-object v1, v12

    .line 82
    goto :goto_92

    .line 83
    :cond_52
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->profileEpoch:Ljava/util/concurrent/atomic/AtomicLong;

    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 89
    .line 90
    .line 91
    move-result-wide v12

    .line 92
    iget-object v2, v4, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 93
    .line 94
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->device:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 95
    .line 96
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 97
    .line 98
    .line 99
    move-result-wide v14

    .line 100
    sget-object v1, Lkotlinx/coroutines/Dispatchers;->Default:Lkotlinx/coroutines/scheduling/DefaultScheduler;

    .line 101
    .line 102
    sget-object v1, Lkotlinx/coroutines/scheduling/DefaultIoScheduler;->INSTANCE:Lkotlinx/coroutines/scheduling/DefaultIoScheduler;

    .line 103
    .line 104
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1;

    .line 105
    .line 106
    const/4 v5, 0x0

    .line 107
    const/16 v6, 0xc

    .line 108
    .line 109
    move-object v9, v1

    .line 110
    move-object/from16 v1, p0

    .line 111
    .line 112
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$2$1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;B)V

    .line 113
    .line 114
    .line 115
    move-object v5, v0

    .line 116
    move-object v0, v1

    .line 117
    move-object/from16 v1, p1

    .line 118
    .line 119
    iput-object v1, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$0:Ljava/io/File;

    .line 120
    .line 121
    iput-object v4, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$1:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 122
    .line 123
    iput-object v2, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$2:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 124
    .line 125
    iput-object v3, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$3:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 126
    .line 127
    iput-wide v12, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->J$0:J

    .line 128
    .line 129
    iput-wide v14, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->J$1:J

    .line 130
    .line 131
    iput v10, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->label:I

    .line 132
    .line 133
    invoke-static {v9, v5, v7}, Lkotlinx/coroutines/DelayKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    if-ne v5, v8, :cond_8c

    .line 138
    .line 139
    goto/16 :goto_112

    .line 140
    .line 141
    :cond_8c
    move-object v6, v2

    .line 142
    move-object v2, v3

    .line 143
    move-wide v9, v12

    .line 144
    move-object v13, v1

    .line 145
    move-object v1, v4

    .line 146
    move-wide v3, v14

    .line 147
    :goto_92
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 148
    .line 149
    iget-object v12, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {v0, v9, v10, v12}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->isSupersededProfile(JLjava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v12

    .line 155
    if-nez v12, :cond_9f

    .line 156
    .line 157
    invoke-virtual {v0, v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->publishDisk(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)V

    .line 158
    .line 159
    .line 160
    :cond_9f
    iget-boolean v12, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->cmtopus:Z

    .line 161
    .line 162
    if-nez v12, :cond_a6

    .line 163
    .line 164
    sget-object v0, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 165
    .line 166
    return-object v0

    .line 167
    :cond_a6
    invoke-virtual/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->toLiveState(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)Lcom/xuannguyen/cmtoppo/core/SessionLiveState;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 172
    .line 173
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    invoke-static {v5, v12}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->project(Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionLiveState;)Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 177
    .line 178
    .line 179
    move-result-object v12

    .line 180
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getModern()Z

    .line 181
    .line 182
    .line 183
    move-result v14

    .line 184
    if-eqz v14, :cond_d9

    .line 185
    .line 186
    iget-object v15, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v17

    .line 192
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v18

    .line 199
    iget-boolean v14, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 200
    .line 201
    iget-boolean v11, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 202
    .line 203
    iget-object v0, v5, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->jobPolicyText:Ljava/lang/String;

    .line 204
    .line 205
    move-object/from16 v16, v15

    .line 206
    .line 207
    move-object/from16 v21, v0

    .line 208
    .line 209
    move/from16 v20, v11

    .line 210
    .line 211
    move/from16 v19, v14

    .line 212
    .line 213
    invoke-static/range {v15 .. v21}, Landroidx/tracing/Trace;->resolveRefreshedWipePolicy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)Ljava/lang/Boolean;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    goto :goto_da

    .line 218
    :cond_d9
    const/4 v0, 0x0

    .line 219
    :goto_da
    iget-object v11, v5, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->receipt:Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 220
    .line 221
    if-eqz v11, :cond_e3

    .line 222
    .line 223
    iget-boolean v0, v11, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->wipeData:Z

    .line 224
    .line 225
    :goto_e0
    move v6, v0

    .line 226
    const/4 v0, 0x0

    .line 227
    goto :goto_f5

    .line 228
    :cond_e3
    iget-boolean v11, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 229
    .line 230
    iget-boolean v6, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->optionalWipe:Z

    .line 231
    .line 232
    if-eqz v0, :cond_ee

    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    goto :goto_f0

    .line 239
    :cond_ee
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->selectedWipe:Z

    .line 240
    .line 241
    :goto_f0
    if-eqz v6, :cond_f3

    .line 242
    .line 243
    goto :goto_e0

    .line 244
    :cond_f3
    move v0, v11

    .line 245
    goto :goto_e0

    .line 246
    :goto_f5
    iput-object v0, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$0:Ljava/io/File;

    .line 247
    .line 248
    iput-object v0, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$1:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 249
    .line 250
    iput-object v0, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$2:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 251
    .line 252
    iput-object v0, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->L$3:Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 253
    .line 254
    iput-wide v9, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->J$0:J

    .line 255
    .line 256
    iput-wide v3, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->J$1:J

    .line 257
    .line 258
    const/4 v0, 0x2

    .line 259
    iput v0, v7, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->label:I

    .line 260
    .line 261
    move-object v0, v5

    .line 262
    move-object v5, v2

    .line 263
    move-object v2, v0

    .line 264
    move-object/from16 v0, p0

    .line 265
    .line 266
    move-object v4, v1

    .line 267
    move-object v3, v12

    .line 268
    move-object v1, v13

    .line 269
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->syncTimelineInternal(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    if-ne v0, v8, :cond_113

    .line 274
    .line 275
    :goto_112
    return-object v8

    .line 276
    :cond_113
    return-object v0
.end method

.method public final toLiveState(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;JLcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;)Lcom/xuannguyen/cmtoppo/core/SessionLiveState;
    .registers 44

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/SessionLiveState;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->profiles:Ljava/util/List;

    .line 10
    .line 11
    iget v4, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 12
    .line 13
    iget-boolean v7, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueChannel:Z

    .line 14
    .line 15
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueKernelRoots:Ljava/util/List;

    .line 16
    .line 17
    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->vivoLiveFullRoot:Z

    .line 18
    .line 19
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->selectedVivoTargetOem:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->simPostboot:Lorg/json/JSONObject;

    .line 22
    .line 23
    iget-boolean v12, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->runtimeRecoverySuccess:Z

    .line 24
    .line 25
    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->sessionSourceChanged:Z

    .line 26
    .line 27
    iget-boolean v14, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->simLockRomAllowed:Z

    .line 28
    .line 29
    iget-boolean v15, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->rescueEnabled:Z

    .line 30
    .line 31
    iget v5, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->sessionSchema:I

    .line 32
    .line 33
    iget-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->checksBusy:Z

    .line 34
    .line 35
    move-object/from16 v16, v1

    .line 36
    .line 37
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->allChecksOk:Z

    .line 38
    .line 39
    move/from16 v18, v1

    .line 40
    .line 41
    move-object/from16 v1, p5

    .line 42
    .line 43
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->serviceReceipt:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 44
    .line 45
    if-eqz v1, :cond_33

    .line 46
    .line 47
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->state:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 48
    .line 49
    :goto_30
    move-object/from16 v19, v1

    .line 50
    .line 51
    goto :goto_36

    .line 52
    :cond_33
    sget-object v1, Lcom/xuannguyen/cmtoppo/service/Access;->None:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 53
    .line 54
    goto :goto_30

    .line 55
    :goto_36
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->busy:Z

    .line 56
    .line 57
    move/from16 v20, v1

    .line 58
    .line 59
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->operationBusy:Z

    .line 60
    .line 61
    move/from16 v21, v1

    .line 62
    .line 63
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->connectionBusy:Z

    .line 64
    .line 65
    move/from16 v22, v1

    .line 66
    .line 67
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->rootBusy:Z

    .line 68
    .line 69
    move/from16 v23, v1

    .line 70
    .line 71
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->rootProbed:Z

    .line 72
    .line 73
    move/from16 v24, v1

    .line 74
    .line 75
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->activationBusy:Z

    .line 76
    .line 77
    move/from16 v25, v1

    .line 78
    .line 79
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->activationPolling:Z

    .line 80
    .line 81
    move/from16 v26, v1

    .line 82
    .line 83
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->downloadPending:Z

    .line 84
    .line 85
    move/from16 v27, v1

    .line 86
    .line 87
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->downloadServiceRunning:Z

    .line 88
    .line 89
    move/from16 v28, v1

    .line 90
    .line 91
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->updateDownloading:Z

    .line 92
    .line 93
    move/from16 v29, v1

    .line 94
    .line 95
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->appUpdateRunning:Z

    .line 96
    .line 97
    move/from16 v30, v1

    .line 98
    .line 99
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->apkInstallerRunning:Z

    .line 100
    .line 101
    invoke-virtual/range {p0 .. p0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 102
    .line 103
    .line 104
    move-result-object v32

    .line 105
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->preservationPrepared:Lkotlin/Pair;

    .line 106
    .line 107
    const/16 v37, 0x0

    .line 108
    .line 109
    const/16 v34, 0x0

    .line 110
    .line 111
    const/16 v35, 0x0

    .line 112
    .line 113
    const/16 v36, 0x0

    .line 114
    .line 115
    move-object/from16 v33, v0

    .line 116
    .line 117
    move/from16 v31, v1

    .line 118
    .line 119
    move-object v0, v3

    .line 120
    move/from16 v17, v6

    .line 121
    .line 122
    move-object/from16 v1, v16

    .line 123
    .line 124
    move-object/from16 v3, p2

    .line 125
    .line 126
    move/from16 v16, v5

    .line 127
    .line 128
    move-wide/from16 v5, p3

    .line 129
    .line 130
    invoke-direct/range {v0 .. v37}, Lcom/xuannguyen/cmtoppo/core/SessionLiveState;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/util/List;Lcom/xuannguyen/cmtoppo/DeviceInfo;IJZLjava/util/List;ZLjava/lang/String;Lorg/json/JSONObject;ZZZZIZZLcom/xuannguyen/cmtoppo/service/Access;ZZZZZZZZZZZZLcom/xuannguyen/cmtoppo/core/WorkerObservation;Lkotlin/Pair;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/xuannguyen/cmtoppo/core/SessionReceipt;Z)V

    .line 131
    .line 132
    .line 133
    return-object v0
.end method

.method public final updateWorkerObservation(Lcom/xuannguyen/cmtoppo/core/WorkerObservation;)V
    .registers 5

    .line 1
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eq v0, p1, :cond_42

    .line 6
    .line 7
    invoke-static {}, Landroidx/compose/runtime/snapshots/SnapshotKt;->currentSnapshot()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_12

    .line 15
    .line 16
    check-cast v0, Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 17
    .line 18
    goto :goto_13

    .line 19
    :cond_12
    move-object v0, v2

    .line 20
    :goto_13
    if-eqz v0, :cond_3d

    .line 21
    .line 22
    invoke-virtual {v0, v2, v2}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->takeNestedMutableSnapshot(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_3d

    .line 27
    .line 28
    :try_start_1b
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/Snapshot;->makeCurrent()Landroidx/compose/runtime/snapshots/Snapshot;

    .line 29
    .line 30
    .line 31
    move-result-object v1
    :try_end_1f
    .catchall {:try_start_1b .. :try_end_1f} :catchall_30

    .line 32
    :try_start_1f
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->setWorkerObservation(Lcom/xuannguyen/cmtoppo/core/WorkerObservation;)V
    :try_end_22
    .catchall {:try_start_1f .. :try_end_22} :catchall_32

    .line 33
    .line 34
    .line 35
    :try_start_22
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V
    :try_end_25
    .catchall {:try_start_22 .. :try_end_25} :catchall_30

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->apply()Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/SnapshotId_jvmKt;->check()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_30
    move-exception p0

    .line 50
    goto :goto_37

    .line 51
    :catchall_32
    move-exception p0

    .line 52
    :try_start_33
    invoke-static {v1}, Landroidx/compose/runtime/snapshots/Snapshot;->restoreCurrent(Landroidx/compose/runtime/snapshots/Snapshot;)V

    .line 53
    .line 54
    .line 55
    throw p0
    :try_end_37
    .catchall {:try_start_33 .. :try_end_37} :catchall_30

    .line 56
    :goto_37
    :try_start_37
    throw p0
    :try_end_38
    .catchall {:try_start_37 .. :try_end_38} :catchall_38

    .line 57
    :catchall_38
    move-exception p0

    .line 58
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/MutableSnapshot;->dispose()V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_3d
    const-string p0, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 63
    .line 64
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_42
    return-void
.end method

###### Class com.xuannguyen.cmtoppo.core.JobReconciler.AnonymousClass1 (com.xuannguyen.cmtoppo.core.JobReconciler$computeFlashTelemetry$1)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$1:I

.field public J$1:J

.field public J$2:J

.field public L$1:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

.field public L$2:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

.field public L$4:Lorg/json/JSONObject;

.field public L$6:Ljava/lang/String;

.field public L$8:Lcom/xuannguyen/cmtoppo/UiText;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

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
    .registers 9

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->label:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$computeFlashTelemetry$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    move-object v6, p0

    .line 18
    invoke-virtual/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->computeFlashTelemetry(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;JLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.JobReconciler.C00911 (com.xuannguyen.cmtoppo.core.JobReconciler$probeWorkerNow$1)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public J$0:J

.field public L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public L$2:Lcom/xuannguyen/cmtoppo/DeviceInfo;

.field public L$4:Ljava/util/List;

.field public L$7:Ljava/lang/String;

.field public Z$0:Z

.field public Z$1:Z

.field public Z$2:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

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
    .registers 15

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->label:I

    .line 9
    .line 10
    const/4 v10, 0x0

    .line 11
    const/4 v11, 0x0

    .line 12
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$probeWorkerNow$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const-wide/16 v7, 0x0

    .line 21
    .line 22
    const/4 v9, 0x0

    .line 23
    move-object v12, p0

    .line 24
    invoke-virtual/range {v0 .. v12}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->probeWorkerNow(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ILcom/xuannguyen/cmtoppo/service/Access;ZJZLjava/util/List;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.JobReconciler.C00921 (com.xuannguyen.cmtoppo.core.JobReconciler$reconcile$1)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public I$1:I

.field public I$2:I

.field public I$3:I

.field public I$5:I

.field public I$6:I

.field public J$0:J

.field public J$1:J

.field public L$0:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

.field public L$1:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public L$10:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$11:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$12:Ljava/io/Serializable;

.field public L$13:Ljava/lang/Object;

.field public L$14:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

.field public L$15:Lcom/xuannguyen/cmtoppo/UiText;

.field public L$16:Lcom/xuannguyen/cmtoppo/UiText;

.field public L$2:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$3:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$4:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public L$5:Ljava/io/File;

.field public L$6:Ljava/lang/String;

.field public L$8:Ljava/lang/String;

.field public L$9:Ljava/lang/Object;

.field public Z$0:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->reconcile(Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.JobReconciler.AnonymousClass4 (com.xuannguyen.cmtoppo.core.JobReconciler$reconcile$4)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $input:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

.field public final synthetic $liveDevice:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic $profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public final synthetic $r8$classId:B

.field public label:Z

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V
    .registers 7

    .line 1
    iput-byte p6, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$r8$classId:B

    .line 2
    .line 3
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$liveDevice:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 8
    .line 9
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$input:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 11

    .line 1
    iget-byte p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$r8$classId:B

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_56

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 7
    .line 8
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$input:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 9
    .line 10
    const/4 v6, 0x4

    .line 11
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$liveDevice:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 16
    .line 17
    move-object v5, p2

    .line 18
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :pswitch_15
    move-object v6, p2

    .line 23
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 24
    .line 25
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$input:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 26
    .line 27
    const/4 v7, 0x3

    .line 28
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 31
    .line 32
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$liveDevice:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 33
    .line 34
    invoke-direct/range {v1 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 35
    .line 36
    .line 37
    return-object v1

    .line 38
    :pswitch_25
    move-object v6, p2

    .line 39
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 40
    .line 41
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$input:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 42
    .line 43
    const/4 v7, 0x2

    .line 44
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 45
    .line 46
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 47
    .line 48
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$liveDevice:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 49
    .line 50
    invoke-direct/range {v1 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 51
    .line 52
    .line 53
    return-object v1

    .line 54
    :pswitch_35
    move-object v6, p2

    .line 55
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 56
    .line 57
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$input:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 58
    .line 59
    const/4 v7, 0x1

    .line 60
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 61
    .line 62
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 63
    .line 64
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$liveDevice:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 65
    .line 66
    invoke-direct/range {v1 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 67
    .line 68
    .line 69
    return-object v1

    .line 70
    :pswitch_45
    move-object v6, p2

    .line 71
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 72
    .line 73
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$input:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 77
    .line 78
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 79
    .line 80
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$liveDevice:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 81
    .line 82
    invoke-direct/range {v1 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;-><init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/Continuation;B)V

    .line 83
    .line 84
    .line 85
    return-object v1

    .line 86
    nop

    .line 87
    :pswitch_data_56
    .packed-switch 0x0
        :pswitch_45
        :pswitch_35
        :pswitch_25
        :pswitch_15
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$r8$classId:B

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_16
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_21
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_2c
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :pswitch_37
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    .registers 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-byte v1, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$r8$classId:B

    .line 4
    .line 5
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$liveDevice:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const-string v4, "call to \'resume\' before \'invoke\' with coroutine"

    .line 9
    .line 10
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 11
    .line 12
    const/4 v6, 0x1

    .line 13
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$input:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 14
    .line 15
    packed-switch v1, :pswitch_data_15e

    .line 16
    .line 17
    .line 18
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 19
    .line 20
    iget-boolean v8, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 21
    .line 22
    if-eqz v8, :cond_24

    .line 23
    .line 24
    if-ne v8, v6, :cond_1f

    .line 25
    .line 26
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    move-object/from16 v0, p1

    .line 30
    .line 31
    goto :goto_56

    .line 32
    :cond_1f
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object v0, v3

    .line 36
    goto :goto_56

    .line 37
    :cond_24
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v3, v5, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 41
    .line 42
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;

    .line 43
    .line 44
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 45
    .line 46
    move-object v10, v2

    .line 47
    check-cast v10, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 48
    .line 49
    iget v11, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 50
    .line 51
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v13

    .line 59
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 60
    .line 61
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->currentBootStamp()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    iget-boolean v15, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueChannel:Z

    .line 66
    .line 67
    iget-object v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueKernelRoots:Ljava/util/List;

    .line 68
    .line 69
    const/16 v17, 0x1

    .line 70
    .line 71
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 72
    .line 73
    move-object/from16 v16, v2

    .line 74
    .line 75
    invoke-direct/range {v8 .. v17}, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ILcom/xuannguyen/cmtoppo/core/WorkerObservation;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V

    .line 76
    .line 77
    .line 78
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 79
    .line 80
    invoke-virtual {v3, v8, v0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->readDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-ne v0, v1, :cond_56

    .line 85
    .line 86
    move-object v0, v1

    .line 87
    :cond_56
    :goto_56
    return-object v0

    .line 88
    :pswitch_57
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 89
    .line 90
    iget-boolean v8, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 91
    .line 92
    if-eqz v8, :cond_6a

    .line 93
    .line 94
    if-ne v8, v6, :cond_65

    .line 95
    .line 96
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    move-object/from16 v0, p1

    .line 100
    .line 101
    goto :goto_97

    .line 102
    :cond_65
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    move-object v0, v3

    .line 106
    goto :goto_97

    .line 107
    :cond_6a
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-object v3, v5, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 111
    .line 112
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;

    .line 113
    .line 114
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 115
    .line 116
    move-object v10, v2

    .line 117
    check-cast v10, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 118
    .line 119
    iget v11, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 120
    .line 121
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v13

    .line 129
    iget-boolean v15, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueChannel:Z

    .line 130
    .line 131
    iget-object v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueKernelRoots:Ljava/util/List;

    .line 132
    .line 133
    const/16 v17, 0x1

    .line 134
    .line 135
    const/4 v14, 0x0

    .line 136
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 137
    .line 138
    move-object/from16 v16, v2

    .line 139
    .line 140
    invoke-direct/range {v8 .. v17}, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ILcom/xuannguyen/cmtoppo/core/WorkerObservation;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V

    .line 141
    .line 142
    .line 143
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 144
    .line 145
    invoke-virtual {v3, v8, v0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->readDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-ne v0, v1, :cond_97

    .line 150
    .line 151
    move-object v0, v1

    .line 152
    :cond_97
    :goto_97
    return-object v0

    .line 153
    :pswitch_98
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 154
    .line 155
    iget-boolean v8, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 156
    .line 157
    if-eqz v8, :cond_ab

    .line 158
    .line 159
    if-ne v8, v6, :cond_a6

    .line 160
    .line 161
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    move-object/from16 v0, p1

    .line 165
    .line 166
    goto :goto_db

    .line 167
    :cond_a6
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    move-object v0, v3

    .line 171
    goto :goto_db

    .line 172
    :cond_ab
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iget-object v3, v5, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 176
    .line 177
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;

    .line 178
    .line 179
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 180
    .line 181
    move-object v10, v2

    .line 182
    check-cast v10, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 183
    .line 184
    iget v11, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 185
    .line 186
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 187
    .line 188
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v13

    .line 192
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 193
    .line 194
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->currentBootStamp()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v14

    .line 198
    iget-boolean v15, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueChannel:Z

    .line 199
    .line 200
    iget-object v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueKernelRoots:Ljava/util/List;

    .line 201
    .line 202
    const/16 v17, 0x1

    .line 203
    .line 204
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 205
    .line 206
    move-object/from16 v16, v2

    .line 207
    .line 208
    invoke-direct/range {v8 .. v17}, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ILcom/xuannguyen/cmtoppo/core/WorkerObservation;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V

    .line 209
    .line 210
    .line 211
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 212
    .line 213
    invoke-virtual {v3, v8, v0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->readDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    if-ne v0, v1, :cond_db

    .line 218
    .line 219
    move-object v0, v1

    .line 220
    :cond_db
    :goto_db
    return-object v0

    .line 221
    :pswitch_dc
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 222
    .line 223
    iget-boolean v8, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 224
    .line 225
    if-eqz v8, :cond_ef

    .line 226
    .line 227
    if-ne v8, v6, :cond_ea

    .line 228
    .line 229
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    move-object/from16 v0, p1

    .line 233
    .line 234
    goto :goto_11c

    .line 235
    :cond_ea
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    move-object v0, v3

    .line 239
    goto :goto_11c

    .line 240
    :cond_ef
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    iget-object v3, v5, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 244
    .line 245
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;

    .line 246
    .line 247
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 248
    .line 249
    move-object v10, v2

    .line 250
    check-cast v10, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 251
    .line 252
    iget v11, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 253
    .line 254
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 255
    .line 256
    .line 257
    move-result-object v12

    .line 258
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v13

    .line 262
    iget-boolean v15, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueChannel:Z

    .line 263
    .line 264
    iget-object v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueKernelRoots:Ljava/util/List;

    .line 265
    .line 266
    const/16 v17, 0x0

    .line 267
    .line 268
    const/4 v14, 0x0

    .line 269
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 270
    .line 271
    move-object/from16 v16, v2

    .line 272
    .line 273
    invoke-direct/range {v8 .. v17}, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ILcom/xuannguyen/cmtoppo/core/WorkerObservation;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V

    .line 274
    .line 275
    .line 276
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 277
    .line 278
    invoke-virtual {v3, v8, v0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->readDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    if-ne v0, v1, :cond_11c

    .line 283
    .line 284
    move-object v0, v1

    .line 285
    :cond_11c
    :goto_11c
    return-object v0

    .line 286
    :pswitch_11d
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 287
    .line 288
    iget-boolean v8, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 289
    .line 290
    if-eqz v8, :cond_130

    .line 291
    .line 292
    if-ne v8, v6, :cond_12b

    .line 293
    .line 294
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    move-object/from16 v0, p1

    .line 298
    .line 299
    goto :goto_15d

    .line 300
    :cond_12b
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    move-object v0, v3

    .line 304
    goto :goto_15d

    .line 305
    :cond_130
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    iget-object v3, v5, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->sessionStateStore:Lcom/xuannguyen/cmtoppo/core/SessionStateStore;

    .line 309
    .line 310
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;

    .line 311
    .line 312
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 313
    .line 314
    move-object v10, v2

    .line 315
    check-cast v10, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 316
    .line 317
    iget v11, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->bootCount:I

    .line 318
    .line 319
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getWorkerObservation()Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 320
    .line 321
    .line 322
    move-result-object v12

    .line 323
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->getEngineBootStamp()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v13

    .line 327
    iget-boolean v15, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueChannel:Z

    .line 328
    .line 329
    iget-object v2, v7, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueKernelRoots:Ljava/util/List;

    .line 330
    .line 331
    const/16 v17, 0x1

    .line 332
    .line 333
    const/4 v14, 0x0

    .line 334
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->$profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 335
    .line 336
    move-object/from16 v16, v2

    .line 337
    .line 338
    invoke-direct/range {v8 .. v17}, Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;ILcom/xuannguyen/cmtoppo/core/WorkerObservation;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V

    .line 339
    .line 340
    .line 341
    iput-boolean v6, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$4;->label:Z

    .line 342
    .line 343
    invoke-virtual {v3, v8, v0}, Lcom/xuannguyen/cmtoppo/core/SessionStateStore;->readDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/SessionDiskRequest;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    if-ne v0, v1, :cond_15d

    .line 348
    .line 349
    move-object v0, v1

    .line 350
    :cond_15d
    :goto_15d
    return-object v0

    .line 351
    :pswitch_data_15e
    .packed-switch 0x0
        :pswitch_11d
        :pswitch_dc
        :pswitch_98
        :pswitch_57
    .end packed-switch
.end method

###### Class com.xuannguyen.cmtoppo.core.JobReconciler.AnonymousClass9 (com.xuannguyen.cmtoppo.core.JobReconciler$reconcile$9)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic $disk:Ljava/lang/Object;

.field public final synthetic $input:Ljava/lang/Object;

.field public final synthetic $j:Ljava/lang/Object;

.field public final synthetic $profile:Ljava/lang/Object;

.field public final synthetic $projection:Ljava/lang/Object;

.field public final synthetic $r8$classId:B

.field public final synthetic $rereadAfterHygiene:Ljava/lang/Object;

.field public synthetic L$0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/coroutines/Continuation;)V
    .registers 9

    const/4 v0, 0x0

    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$r8$classId:B

    .line 23
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$profile:Ljava/lang/Object;

    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$j:Ljava/lang/Object;

    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$input:Ljava/lang/Object;

    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$projection:Ljava/lang/Object;

    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$disk:Ljava/lang/Object;

    iput-object p6, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$rereadAfterHygiene:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    .registers 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$r8$classId:B

    .line 3
    .line 4
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->L$0:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$profile:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$j:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$input:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$projection:Ljava/lang/Object;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$disk:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$rereadAfterHygiene:Ljava/lang/Object;

    .line 17
    .line 18
    const/4 p1, 0x2

    .line 19
    invoke-direct {p0, p1, p8}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .registers 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-byte v1, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$r8$classId:B

    .line 4
    .line 5
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$rereadAfterHygiene:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$disk:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$projection:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$input:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$j:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$profile:Ljava/lang/Object;

    .line 16
    .line 17
    packed-switch v1, :pswitch_data_52

    .line 18
    .line 19
    .line 20
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->L$0:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v9, v0

    .line 25
    check-cast v9, Ljava/lang/String;

    .line 26
    .line 27
    move-object v10, v7

    .line 28
    check-cast v10, Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;

    .line 29
    .line 30
    move-object v11, v6

    .line 31
    check-cast v11, Lkotlin/jvm/functions/Function0;

    .line 32
    .line 33
    move-object v12, v5

    .line 34
    check-cast v12, Landroidx/compose/runtime/MutableState;

    .line 35
    .line 36
    move-object v13, v4

    .line 37
    check-cast v13, Landroidx/compose/runtime/MutableState;

    .line 38
    .line 39
    move-object v14, v3

    .line 40
    check-cast v14, Landroidx/compose/runtime/MutableState;

    .line 41
    .line 42
    move-object v15, v2

    .line 43
    check-cast v15, Landroidx/compose/runtime/MutableState;

    .line 44
    .line 45
    move-object/from16 v16, p2

    .line 46
    .line 47
    invoke-direct/range {v8 .. v16}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;-><init>(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    return-object v8

    .line 51
    :pswitch_32
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;

    .line 52
    .line 53
    move-object v1, v7

    .line 54
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 55
    .line 56
    check-cast v6, Ljava/io/File;

    .line 57
    .line 58
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 59
    .line 60
    check-cast v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 61
    .line 62
    check-cast v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 63
    .line 64
    check-cast v2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 65
    .line 66
    move-object v7, v6

    .line 67
    move-object v6, v2

    .line 68
    move-object v2, v7

    .line 69
    move-object v7, v5

    .line 70
    move-object v5, v3

    .line 71
    move-object v3, v7

    .line 72
    move-object/from16 v7, p2

    .line 73
    .line 74
    invoke-direct/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    move-object v1, v0

    .line 78
    move-object/from16 v0, p1

    .line 79
    .line 80
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    return-object v1

    .line 83
    :pswitch_data_52
    .packed-switch 0x0
        :pswitch_32
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$r8$classId:B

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
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-object v1

    .line 22
    :pswitch_15
    invoke-virtual {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    .registers 10

    .line 1
    iget-byte v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$r8$classId:B

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$rereadAfterHygiene:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$disk:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$projection:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$input:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$profile:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->$j:Ljava/lang/Object;

    .line 16
    .line 17
    packed-switch v0, :pswitch_data_e0

    .line 18
    .line 19
    .line 20
    check-cast v7, Lkotlin/jvm/functions/Function0;

    .line 21
    .line 22
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 23
    .line 24
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->L$0:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Ljava/lang/String;

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    if-eqz p0, :cond_28

    .line 33
    .line 34
    sget-object v0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabProtocol;->DEEP_LINK_CODE_REGEX:Lkotlin/text/Regex;

    .line 35
    .line 36
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabProtocol;->normalizeCode(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_29

    .line 41
    :cond_28
    move-object v0, p1

    .line 42
    :goto_29
    if-eqz v0, :cond_52

    .line 43
    .line 44
    check-cast v6, Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;

    .line 45
    .line 46
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabState;->getActive()Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-nez v6, :cond_52

    .line 51
    .line 52
    sget-object p0, Lcom/xuannguyen/cmtoppo/lab/RemoteLabService;->JSON_MEDIA:Lokhttp3/MediaType;

    .line 53
    .line 54
    invoke-static {}, Lcom/xuannguyen/cmtoppo/lab/RemoteLabUiKt;->clearError$app()V

    .line 55
    .line 56
    .line 57
    check-cast v5, Landroidx/compose/runtime/MutableState;

    .line 58
    .line 59
    invoke-interface {v5, v0}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    check-cast v4, Landroidx/compose/runtime/MutableState;

    .line 63
    .line 64
    invoke-interface {v4, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    check-cast v3, Landroidx/compose/runtime/MutableState;

    .line 68
    .line 69
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-interface {v3, p0}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    check-cast v2, Landroidx/compose/runtime/MutableState;

    .line 75
    .line 76
    invoke-interface {v2, p0}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v7}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    goto :goto_57

    .line 83
    :cond_52
    if-eqz p0, :cond_57

    .line 84
    .line 85
    invoke-interface {v7}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    :cond_57
    :goto_57
    return-object v1

    .line 89
    :pswitch_58
    check-cast v7, Ljava/io/File;

    .line 90
    .line 91
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$reconcile$9;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p0, Lkotlinx/coroutines/CoroutineScope;

    .line 94
    .line 95
    sget-object p0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 96
    .line 97
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 101
    .line 102
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-nez p0, :cond_75

    .line 107
    .line 108
    new-instance p0, Ljava/io/File;

    .line 109
    .line 110
    const-string p1, "images"

    .line 111
    .line 112
    invoke-direct {p0, v7, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-static {p0}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    .line 116
    .line 117
    .line 118
    :cond_75
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    if-eqz p0, :cond_80

    .line 123
    .line 124
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 125
    .line 126
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->purgeRestoredStaging(Ljava/io/File;)V

    .line 127
    .line 128
    .line 129
    :cond_80
    check-cast v5, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

    .line 130
    .line 131
    iget-boolean p0, v5, Lcom/xuannguyen/cmtoppo/core/ReconcileInput;->ueChannel:Z

    .line 132
    .line 133
    if-eqz p0, :cond_df

    .line 134
    .line 135
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getUsesUeFlowUi()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    if-eqz p0, :cond_df

    .line 140
    .line 141
    check-cast v4, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 142
    .line 143
    iget-object p0, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/SessionProjection;

    .line 146
    .line 147
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/SessionProjection;->completionBoot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 148
    .line 149
    sget-object p1, Lcom/xuannguyen/cmtoppo/CompletionBoot;->BootedTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 150
    .line 151
    if-ne p0, p1, :cond_df

    .line 152
    .line 153
    check-cast v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 154
    .line 155
    iget-object p0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

    .line 158
    .line 159
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;->fingerprintSeen:Z

    .line 160
    .line 161
    if-nez p0, :cond_df

    .line 162
    .line 163
    const/4 p0, 0x1

    .line 164
    :try_start_a3
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    new-instance p1, Ljava/io/File;

    .line 168
    .line 169
    const-string v0, "target-fingerprint.seen"

    .line 170
    .line 171
    invoke-direct {p1, v7, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 179
    .line 180
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-static {v0, v3}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-nez v0, :cond_bf

    .line 189
    .line 190
    const/4 p1, 0x0

    .line 191
    goto :goto_cd

    .line 192
    :cond_bf
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 193
    .line 194
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 195
    .line 196
    .line 197
    move-result-wide v3

    .line 198
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-static {p1, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    move p1, p0

    .line 206
    :goto_cd
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 207
    .line 208
    .line 209
    move-result-object p1
    :try_end_d1
    .catchall {:try_start_a3 .. :try_end_d1} :catchall_d2

    .line 210
    goto :goto_d7

    .line 211
    :catchall_d2
    move-exception p1

    .line 212
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    :goto_d7
    instance-of p1, p1, Lkotlin/Result$Failure;

    .line 217
    .line 218
    if-nez p1, :cond_df

    .line 219
    .line 220
    check-cast v2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 221
    .line 222
    iput-boolean p0, v2, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 223
    .line 224
    :cond_df
    return-object v1

    .line 225
    :pswitch_data_e0
    .packed-switch 0x0
        :pswitch_58
    .end packed-switch
.end method

###### Class com.xuannguyen.cmtoppo.core.JobReconciler.C00931 (com.xuannguyen.cmtoppo.core.JobReconciler$syncDiskSnapshot$1)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public J$0:J

.field public L$0:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/Continuation;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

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
    .registers 10

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->label:I

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncDiskSnapshot$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v7, p0

    .line 19
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->syncDiskSnapshot(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;IZLjava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.JobReconciler.C00941 (com.xuannguyen.cmtoppo.core.JobReconciler$syncTimelineInternal$1)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public L$0:Ljava/io/File;

.field public L$1:Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;

.field public L$2:Lcom/xuannguyen/cmtoppo/core/SessionProjection;

.field public L$3:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

.field public L$4:Lcom/xuannguyen/cmtoppo/DeviceInfo;

.field public L$5:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public L$7:Ljava/util/List;

.field public Z$0:Z

.field public Z$1:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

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
    .registers 10

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->label:I

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineInternal$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v7, p0

    .line 19
    invoke-virtual/range {v0 .. v7}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->syncTimelineInternal(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/SessionDiskSnapshot;Lcom/xuannguyen/cmtoppo/core/SessionProjection;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lcom/xuannguyen/cmtoppo/DeviceInfo;ZLkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.JobReconciler.C00951 (com.xuannguyen.cmtoppo.core.JobReconciler$syncTimelineNow$1)
.class public final Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public J$0:J

.field public J$1:J

.field public L$0:Ljava/io/File;

.field public L$1:Lcom/xuannguyen/cmtoppo/core/ReconcileInput;

.field public L$2:Lcom/xuannguyen/cmtoppo/core/RomProfile;

.field public L$3:Lcom/xuannguyen/cmtoppo/DeviceInfo;

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/JobReconciler;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/JobReconciler$syncTimelineNow$1;->this$0:Lcom/xuannguyen/cmtoppo/core/JobReconciler;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lcom/xuannguyen/cmtoppo/core/JobReconciler;->syncTimelineNow(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReconcileInput;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
