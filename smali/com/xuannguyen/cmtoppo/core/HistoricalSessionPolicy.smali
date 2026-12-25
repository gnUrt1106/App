###### Class com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy (com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy)
.class public final Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

.field public static final diagnosticReportFiles:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .registers 8

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 7
    .line 8
    const-string v6, "boot-diagnostic.json"

    .line 9
    .line 10
    const-string v7, "preservation.refresh.prepared.json"

    .line 11
    .line 12
    const-string v1, "preservation.backup.summary.json"

    .line 13
    .line 14
    const-string v2, "preservation.prepared.json"

    .line 15
    .line 16
    const-string v3, "preservation.observed.json"

    .line 17
    .line 18
    const-string v4, "preservation.de-diagnostic.json"

    .line 19
    .line 20
    const-string v5, "diagnostic-helper.json"

    .line 21
    .line 22
    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->diagnosticReportFiles:Ljava/util/List;

    .line 31
    .line 32
    return-void
.end method

.method public static allowsLegacyUnsharedPreloaderRepair(Ljava/lang/String;)Z
    .registers 2

    .line 1
    const-string v0, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static archivedExpectedProof(Ljava/io/File;ILorg/json/JSONObject;)Lorg/json/JSONObject;
    .registers 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->original:Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-static {p2}, Landroidx/compose/ui/unit/DpKt;->applies(Lorg/json/JSONObject;)Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    const-string v0, ".proof.json"

    .line 11
    .line 12
    if-eqz p2, :cond_25

    .line 13
    .line 14
    new-instance p2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v1, "preservation-private/refresh/users."

    .line 17
    .line 18
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/16 p2, 0x4000

    .line 32
    .line 33
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/unit/DpKt;->record(Ljava/io/File;Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_25
    const-string p2, "preservation.users."

    .line 39
    .line 40
    invoke-static {p2, p1, v0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-wide/16 v0, 0x4000

    .line 45
    .line 46
    invoke-static {p0, p1, v0, v1}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->record(Ljava/io/File;Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public static archivedProbeRequest(Ljava/io/File;ILjava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .registers 11

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->original:Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-static {p3}, Landroidx/compose/ui/unit/DpKt;->applies(Lorg/json/JSONObject;)Z

    .line 7
    .line 8
    .line 9
    move-result p3

    .line 10
    const/4 v0, 0x0

    .line 11
    const-string v1, "observerApkSha256"

    .line 12
    .line 13
    const-string v2, "userId"

    .line 14
    .line 15
    const-string v3, ".intent.json"

    .line 16
    .line 17
    const-string v4, "[a-f0-9]{64}"

    .line 18
    .line 19
    if-eqz p3, :cond_75

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    const-string v5, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 26
    .line 27
    invoke-static {p3, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    const-string v5, "Check failed."

    .line 32
    .line 33
    if-eqz p3, :cond_71

    .line 34
    .line 35
    const/4 p3, 0x0

    .line 36
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    const/16 v6, 0x3e7

    .line 41
    .line 42
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    filled-new-array {p3, v6}, [Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    invoke-static {p3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-interface {p3, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    if-eqz p3, :cond_71

    .line 63
    .line 64
    invoke-static {v4, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    if-eqz p3, :cond_71

    .line 69
    .line 70
    new-instance p3, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v4, "preservation-private/refresh/users."

    .line 73
    .line 74
    invoke-direct {p3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    const/16 v3, 0x4000

    .line 88
    .line 89
    invoke-static {p0, p3, v3}, Landroidx/compose/ui/unit/DpKt;->record(Ljava/io/File;Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-static {p0}, Landroidx/compose/ui/unit/DpKt;->requireProbe(Lorg/json/JSONObject;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result p3

    .line 100
    if-ne p3, p1, :cond_6d

    .line 101
    .line 102
    invoke-virtual {p0, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    return-object p0

    .line 110
    :cond_6d
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_71
    invoke-static {v5}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    return-object v0

    .line 118
    :cond_75
    const-string p3, "preservation.users."

    .line 119
    .line 120
    invoke-static {p3, p1, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p3

    .line 124
    const-wide/16 v5, 0x4000

    .line 125
    .line 126
    invoke-static {p0, p3, v5, v6}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->record(Ljava/io/File;Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 127
    .line 128
    .line 129
    move-result-object p3

    .line 130
    invoke-static {p3}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->requireOriginal(Lorg/json/JSONObject;)V

    .line 131
    .line 132
    .line 133
    const-string v3, "session"

    .line 134
    .line 135
    invoke-virtual {p3, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-static {v3, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    const-string v3, "Failed requirement."

    .line 148
    .line 149
    if-eqz p0, :cond_ae

    .line 150
    .line 151
    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    if-ne p0, p1, :cond_ae

    .line 156
    .line 157
    invoke-static {v4, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    if-eqz p0, :cond_aa

    .line 162
    .line 163
    invoke-virtual {p3, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    return-object p0

    .line 171
    :cond_aa
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    return-object v0

    .line 175
    :cond_ae
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    return-object v0
.end method

.method public static classifyBridgeDeployPhase(Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;
    .registers 7

    .line 1
    const-string v0, "check-root"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "worker-access"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const-string v2, "boot-check"

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_19

    .line 20
    .line 21
    if-eqz v1, :cond_17

    .line 22
    .line 23
    goto :goto_19

    .line 24
    :cond_17
    const/4 v3, 0x0

    .line 25
    goto :goto_1a

    .line 26
    :cond_19
    :goto_19
    const/4 v3, 0x1

    .line 27
    :goto_1a
    if-nez v0, :cond_1e

    .line 28
    .line 29
    if-eqz v3, :cond_20

    .line 30
    .line 31
    :cond_1e
    const-string p0, "root"

    .line 32
    .line 33
    :cond_20
    if-eqz v3, :cond_23

    .line 34
    .line 35
    goto :goto_24

    .line 36
    :cond_23
    move-object v2, p0

    .line 37
    :goto_24
    if-eqz v1, :cond_29

    .line 38
    .line 39
    const-string p1, "2dccdbf9b82bbeccd58339f7df7c95fad80735049b8bc585a94356f3ea474512"

    .line 40
    .line 41
    goto :goto_2e

    .line 42
    :cond_29
    if-eqz v3, :cond_2c

    .line 43
    .line 44
    goto :goto_2e

    .line 45
    :cond_2c
    const-string p1, ""

    .line 46
    .line 47
    :goto_2e
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;

    .line 48
    .line 49
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-boolean v0, v4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isInspectingInterruptedWrite:Z

    .line 53
    .line 54
    iput-boolean v1, v4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isRestoringLegacyWorker:Z

    .line 55
    .line 56
    iput-boolean v3, v4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isBootCheck:Z

    .line 57
    .line 58
    iput-object p0, v4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->wirePhase:Ljava/lang/String;

    .line 59
    .line 60
    iput-object v2, v4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->effectiveBridgePhase:Ljava/lang/String;

    .line 61
    .line 62
    iput-object p1, v4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->bootDiagnosticPlan:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 65
    .line 66
    .line 67
    return-object v4
.end method

.method public static createInterruptedWriteObserver(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;
    .registers 14

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "v2_x9pro_glo17_102_full_keep"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    const-string v2, "Failed requirement."

    .line 18
    .line 19
    if-eqz v0, :cond_cf

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_cf

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 36
    .line 37
    if-nez v0, :cond_cf

    .line 38
    .line 39
    const-string v0, "b"

    .line 40
    .line 41
    const-string v3, "a"

    .line 42
    .line 43
    filled-new-array {v3, v0}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-interface {v0, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_cb

    .line 56
    .line 57
    const-string v0, "[a-f0-9]{64}"

    .line 58
    .line 59
    invoke-static {v0, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_cb

    .line 64
    .line 65
    new-instance v0, Ljava/io/File;

    .line 66
    .line 67
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v4, "02a4ce72-44a3-4dd9-a7cf-e7c441c422bd"

    .line 75
    .line 76
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-eqz v4, :cond_72

    .line 81
    .line 82
    const-string v5, "1bb0b09f41e4a62d6eac94be1dcc98a8b3ed91d303bf09557cf691d54c42c3e0"

    .line 83
    .line 84
    invoke-virtual {p2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_6e

    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 95
    .line 96
    const-string v6, "74358356fc8e04b6c9640f6e378ff43961a9c66cfd46cf722db7cfdac55c1bc8"

    .line 97
    .line 98
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    if-eqz v5, :cond_6e

    .line 103
    .line 104
    invoke-virtual {p3, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_6e

    .line 109
    .line 110
    goto :goto_72

    .line 111
    :cond_6e
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    return-object v1

    .line 115
    :cond_72
    :goto_72
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    iget-object v5, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    if-eqz v4, :cond_89

    .line 134
    .line 135
    const-string v4, "finalize"

    .line 136
    .line 137
    goto :goto_8b

    .line 138
    :cond_89
    const-string v4, "write"

    .line 139
    .line 140
    :goto_8b
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    filled-new-array {v0, v3, v5, p2, v4}, [Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    const/4 v7, 0x0

    .line 152
    const/16 v8, 0x3e

    .line 153
    .line 154
    const-string v4, "|"

    .line 155
    .line 156
    const/4 v5, 0x0

    .line 157
    const/4 v6, 0x0

    .line 158
    invoke-static/range {v3 .. v8}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 163
    .line 164
    invoke-virtual {v0, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {p4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result p4

    .line 179
    if-eqz p4, :cond_c7

    .line 180
    .line 181
    new-instance p4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;

    .line 182
    .line 183
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 184
    .line 185
    .line 186
    iput-object p0, p4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->path:Ljava/lang/String;

    .line 187
    .line 188
    iput-object p1, p4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 189
    .line 190
    iput-object p2, p4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->plan:Ljava/lang/String;

    .line 191
    .line 192
    iput-object p3, p4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->slot:Ljava/lang/String;

    .line 193
    .line 194
    iput-object v0, p4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->operation:Ljava/lang/String;

    .line 195
    .line 196
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 197
    .line 198
    .line 199
    return-object p4

    .line 200
    :cond_c7
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    return-object v1

    .line 204
    :cond_cb
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    return-object v1

    .line 208
    :cond_cf
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    return-object v1
.end method

.method public static final inspectInterruptedWriteOnBridge$query(Landroidx/compose/runtime/ComposerKt$$ExternalSyntheticLambda1;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/service/ServiceClient$post$1;Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    .line 1
    iget-object p3, p3, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->path:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p2, p3}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$post$1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance p3, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p1, " "

    .line 16
    .line 17
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/16 p2, 0xf

    .line 34
    .line 35
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/ComposerKt$$ExternalSyntheticLambda1;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Ljava/lang/String;

    .line 44
    .line 45
    return-object p0
.end method

.method public static final inspectInterruptedWriteOnBridge$readHal(Ljava/util/Map;Lorg/json/JSONObject;Ljava/lang/String;Landroidx/compose/runtime/ComposerKt$$ExternalSyntheticLambda1;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;
    .registers 8

    .line 1
    invoke-static {p0, p4}, Lkotlin/collections/MapsKt__MapsKt;->getValue(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-virtual {p1, p4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 p4, 0x0

    .line 16
    if-ne p1, p0, :cond_ae

    .line 17
    .line 18
    if-nez p5, :cond_16

    .line 19
    .line 20
    const-string p1, ""

    .line 21
    .line 22
    goto :goto_24

    .line 23
    :cond_16
    new-instance p1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v0, " i32 "

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_24
    new-instance p5, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v0, "/system/bin/service call "

    .line 40
    .line 41
    invoke-direct {p5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p2, " "

    .line 48
    .line 49
    invoke-virtual {p5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p5, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const/4 p1, 0x5

    .line 63
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p3, p0, p1}, Landroidx/compose/runtime/ComposerKt$$ExternalSyntheticLambda1;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    const-string p1, "Result:\\s*Parcel\\(\\s*00000000\\s+([0-9a-fA-F]{8})\\s+\'[^\']*\'\\s*\\)"

    .line 77
    .line 78
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-nez p2, :cond_6e

    .line 108
    .line 109
    move-object p2, p4

    .line 110
    goto :goto_73

    .line 111
    :cond_6e
    new-instance p2, Lkotlin/text/MatcherMatchResult;

    .line 112
    .line 113
    invoke-direct {p2, p1, p0}, Lkotlin/text/MatcherMatchResult;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    :goto_73
    if-eqz p2, :cond_ad

    .line 117
    .line 118
    invoke-virtual {p2}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    const/4 p1, 0x1

    .line 123
    check-cast p0, Lkotlin/collections/ReversedListReadOnly;

    .line 124
    .line 125
    invoke-virtual {p0, p1}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Ljava/lang/String;

    .line 130
    .line 131
    if-eqz p0, :cond_ad

    .line 132
    .line 133
    const/16 p1, 0x10

    .line 134
    .line 135
    invoke-static {p1, p0}, Lkotlin/text/StringsKt__StringsJVMKt;->toLongOrNull(ILjava/lang/String;)Ljava/lang/Long;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    if-eqz p0, :cond_ad

    .line 140
    .line 141
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 142
    .line 143
    .line 144
    move-result-wide p1

    .line 145
    const-wide/16 v0, 0x0

    .line 146
    .line 147
    cmp-long p3, v0, p1

    .line 148
    .line 149
    if-gtz p3, :cond_a0

    .line 150
    .line 151
    const-wide v0, 0x80000000L

    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    cmp-long p1, p1, v0

    .line 157
    .line 158
    if-gez p1, :cond_a0

    .line 159
    .line 160
    goto :goto_a1

    .line 161
    :cond_a0
    move-object p0, p4

    .line 162
    :goto_a1
    if-eqz p0, :cond_ad

    .line 163
    .line 164
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 165
    .line 166
    .line 167
    move-result-wide p0

    .line 168
    long-to-int p0, p0

    .line 169
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    return-object p0

    .line 174
    :cond_ad
    return-object p4

    .line 175
    :cond_ae
    const-string p0, "Failed requirement."

    .line 176
    .line 177
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    return-object p4
.end method

.method public static isArchivedSpaceTrial(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z
    .registers 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->original:Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->applies(Lorg/json/JSONObject;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_18

    .line 13
    .line 14
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {p1, p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->glo(Ljava/lang/String;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_16

    .line 21
    .line 22
    goto :goto_18

    .line 23
    :cond_16
    const/4 p0, 0x0

    .line 24
    return p0

    .line 25
    :cond_18
    :goto_18
    const/4 p0, 0x1

    .line 26
    return p0
.end method

.method public static isBinderTransactionAllowedForPhase(ILjava/lang/String;)Z
    .registers 20

    .line 1
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "boot-check"

    .line 5
    .line 6
    move-object/from16 v1, p1

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_80

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/4 v4, 0x5

    .line 25
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const/4 v5, 0x7

    .line 30
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    const/16 v6, 0x9

    .line 35
    .line 36
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    const/16 v7, 0xa

    .line 41
    .line 42
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    const/16 v8, 0xb

    .line 47
    .line 48
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    const/16 v9, 0xd

    .line 53
    .line 54
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    const/16 v10, 0x14

    .line 59
    .line 60
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    const/16 v11, 0x15

    .line 65
    .line 66
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    const/16 v12, 0x16

    .line 71
    .line 72
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v12

    .line 76
    const/16 v13, 0x17

    .line 77
    .line 78
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v13

    .line 82
    const/16 v14, 0x18

    .line 83
    .line 84
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v14

    .line 88
    const/16 v15, 0x1c

    .line 89
    .line 90
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v15

    .line 94
    const/16 v16, 0x26

    .line 95
    .line 96
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v16

    .line 100
    const v17, 0xffff9a

    .line 101
    .line 102
    .line 103
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v17

    .line 107
    filled-new-array/range {v2 .. v17}, [Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    add-int/lit8 v3, p0, -0x1

    .line 116
    .line 117
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_7f

    .line 126
    .line 127
    goto :goto_80

    .line 128
    :cond_7f
    return v0

    .line 129
    :cond_80
    :goto_80
    return v1
.end method

.method public static parsePreservationPlanNotice(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;
    .registers 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const-string v1, "CMT_SPACE_PRESERVATION_PREPARED\n"

    .line 6
    .line 7
    invoke-static {p2, v1, v0}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    return-object v2

    .line 15
    :cond_e
    invoke-static {p1, p0}, Landroidx/core/os/BundleKt;->hasReviewReceipt(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_3f

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const-string v0, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_34

    .line 40
    .line 41
    const-string p0, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b"

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_34

    .line 48
    .line 49
    invoke-static {v1, p2}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :cond_34
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;

    .line 54
    .line 55
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;->logTrimmedBody:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_3f
    const-string p0, "CMT_SPACE_PRESERVATION_UNCONFIRMED"

    .line 65
    .line 66
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-object v2
.end method

.method public static final probeInterruptedWriteIfEligible$finishInspection(Ljava/io/File;Lkotlin/jvm/functions/Function3;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 9

    .line 1
    instance-of v0, p4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;->label:I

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
    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p4, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v2, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_30

    .line 33
    .line 34
    if-ne v2, v3, :cond_29

    .line 35
    .line 36
    iget-object p2, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;->L$2:Ljava/io/File;

    .line 37
    .line 38
    invoke-static {p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_4e

    .line 42
    :cond_29
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 p0, 0x0

    .line 48
    return-object p0

    .line 49
    :cond_30
    invoke-static {p4}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const-string p4, "interrupted-access.token"

    .line 53
    .line 54
    const/16 v2, 0x400

    .line 55
    .line 56
    invoke-static {p0, p4, v2}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_5a

    .line 61
    .line 62
    invoke-interface {p3}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootAvailable()Z

    .line 63
    .line 64
    .line 65
    move-result p4

    .line 66
    if-eqz p4, :cond_5a

    .line 67
    .line 68
    iput-object p2, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;->L$2:Ljava/io/File;

    .line 69
    .line 70
    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$finishInspection$1;->label:I

    .line 71
    .line 72
    invoke-interface {p1, p3, p0, v0}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-ne p0, v1, :cond_4e

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_4e
    :goto_4e
    :try_start_4e
    invoke-virtual {p2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z
    :try_end_55
    .catchall {:try_start_4e .. :try_end_55} :catchall_56

    .line 84
    .line 85
    .line 86
    goto :goto_5a

    .line 87
    :catchall_56
    move-exception p0

    .line 88
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 89
    .line 90
    .line 91
    :cond_5a
    :goto_5a
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0
.end method

.method public static requireFreshSourceRefreshReady(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;I)V
    .registers 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->applies(Ljava/lang/String;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_af

    .line 21
    .line 22
    const/16 v0, 0x45

    .line 23
    .line 24
    if-ne p2, v0, :cond_af

    .line 25
    .line 26
    iget-boolean p2, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 27
    .line 28
    if-nez p2, :cond_af

    .line 29
    .line 30
    const-string p2, "data.policy"

    .line 31
    .line 32
    const/16 v0, 0x80

    .line 33
    .line 34
    invoke-static {p0, p2, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const-string v1, "keep"

    .line 47
    .line 48
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-eqz p2, :cond_af

    .line 53
    .line 54
    const-string p2, "source.slot"

    .line 55
    .line 56
    invoke-static {p0, p2, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    const-string v1, "a"

    .line 69
    .line 70
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    if-eqz p2, :cond_af

    .line 75
    .line 76
    const-string p2, "session.sha"

    .line 77
    .line 78
    invoke-static {p0, p2, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    const-string v1, "99f87205e467613cbeb829f214066e3d8e9b78d2a27fdffacda14da043828741"

    .line 91
    .line 92
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    if-eqz p2, :cond_af

    .line 97
    .line 98
    const-string p2, "profile.sha"

    .line 99
    .line 100
    invoke-static {p0, p2, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    const-string v1, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b"

    .line 113
    .line 114
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    if-eqz p2, :cond_af

    .line 119
    .line 120
    const-string p2, "effective-contract.sha"

    .line 121
    .line 122
    invoke-static {p0, p2, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 135
    .line 136
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result p2

    .line 140
    if-eqz p2, :cond_af

    .line 141
    .line 142
    sget-object p2, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 143
    .line 144
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 145
    .line 146
    const/16 v0, 0xc

    .line 147
    .line 148
    invoke-static {p2, p0, p1, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireObserverRefreshReady$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/io/File;Lorg/json/JSONObject;I)V

    .line 149
    .line 150
    .line 151
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->requireArchive(Ljava/io/File;)Lorg/json/JSONObject;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    const-string p1, "archiveSha256"

    .line 156
    .line 157
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    const-string p1, "799707e92be7e14edd1fbab935a85d0868efb0fbb12d81d4074f0f8fc3304fe6"

    .line 162
    .line 163
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    if-eqz p0, :cond_a9

    .line 168
    .line 169
    return-void

    .line 170
    :cond_a9
    const-string p0, "Check failed."

    .line 171
    .line 172
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_af
    const-string p0, "CMT_SPACE_REFRESH_SCOPE"

    .line 177
    .line 178
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    return-void
.end method

.method public static requireNotFreshSourceReviewOnly(Ljava/lang/String;Ljava/lang/String;)V
    .registers 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/io/File;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string v0, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_28

    .line 26
    .line 27
    const-string p0, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b"

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-nez p0, :cond_23

    .line 34
    .line 35
    goto :goto_28

    .line 36
    :cond_23
    const-string p0, "CMT_SPACE_REFRESH_REVIEW_REQUIRED"

    .line 37
    .line 38
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_28
    :goto_28
    return-void
.end method

.method public static requiredMinClientForTrial(Lorg/json/JSONObject;)I
    .registers 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "schema"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_2b

    .line 12
    .line 13
    const-string v0, "session"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2b

    .line 26
    .line 27
    const-string v0, "archiveSha256"

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2b

    .line 40
    .line 41
    const/16 p0, 0x1b4

    .line 42
    .line 43
    return p0

    .line 44
    :cond_2b
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8ProReviewed(Lorg/json/JSONObject;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_34

    .line 49
    .line 50
    const/16 p0, 0x1a7

    .line 51
    .line 52
    return p0

    .line 53
    :cond_34
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8Cn16(Lorg/json/JSONObject;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3d

    .line 58
    .line 59
    const/16 p0, 0x18f

    .line 60
    .line 61
    return p0

    .line 62
    :cond_3d
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8(Lorg/json/JSONObject;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_46

    .line 67
    .line 68
    const/16 p0, 0x18c

    .line 69
    .line 70
    return p0

    .line 71
    :cond_46
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->applies(Lorg/json/JSONObject;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_4f

    .line 76
    .line 77
    const/16 p0, 0x172

    .line 78
    .line 79
    return p0

    .line 80
    :cond_4f
    const/16 p0, 0x146

    .line 81
    .line 82
    return p0
.end method

.method public static requiresExistingRootForSession(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z
    .registers 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const-string v1, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_19

    .line 16
    .line 17
    const-string v2, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b"

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_19

    .line 24
    .line 25
    goto :goto_46

    .line 26
    :cond_19
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_48

    .line 31
    .line 32
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 33
    .line 34
    if-eqz p0, :cond_48

    .line 35
    .line 36
    const-string p1, "schema"

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    const/4 v0, 0x2

    .line 43
    if-ne p1, v0, :cond_48

    .line 44
    .line 45
    const-string p1, "session"

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_48

    .line 56
    .line 57
    const-string p1, "archiveSha256"

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string p1, "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25"

    .line 64
    .line 65
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_48

    .line 70
    .line 71
    :goto_46
    const/4 p0, 0x1

    .line 72
    return p0

    .line 73
    :cond_48
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public static validateParentProfileForTrialUpgrade(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)V
    .registers 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->original:Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->applies(Lorg/json/JSONObject;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_5a

    .line 13
    .line 14
    if-eqz p0, :cond_55

    .line 15
    .line 16
    const-string v0, "schema"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x2

    .line 23
    const-string v2, "session"

    .line 24
    .line 25
    if-ne v0, v1, :cond_37

    .line 26
    .line 27
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_37

    .line 38
    .line 39
    const-string v0, "archiveSha256"

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25"

    .line 46
    .line 47
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_37

    .line 52
    .line 53
    const-string p0, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b"

    .line 54
    .line 55
    goto :goto_48

    .line 56
    :cond_37
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->binding(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const-string v0, "profileSha256"

    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    :goto_48
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-eqz p0, :cond_4f

    .line 78
    .line 79
    goto :goto_5a

    .line 80
    :cond_4f
    const-string p0, "CMT_SPACE_ADMISSION_PARENT"

    .line 81
    .line 82
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_55
    const-string p0, "Required value was null."

    .line 87
    .line 88
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_5a
    :goto_5a
    return-void
.end method

.method public static validateProfileTrialRecipe(Lorg/json/JSONObject;Lorg/json/JSONObject;)V
    .registers 13

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->applies(Lorg/json/JSONObject;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, "Failed requirement."

    .line 12
    .line 13
    const-string v2, "id"

    .line 14
    .line 15
    if-eqz v0, :cond_c7

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v2, "runtimeRevision"

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const-string v3, "sourceVersion"

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-string v4, "targetVersion"

    .line 34
    .line 35
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string v4, "v2_x9pro_cn17_105_glo17_102_keep"

    .line 40
    .line 41
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x1

    .line 47
    if-eqz v4, :cond_46

    .line 48
    .line 49
    const/16 v4, 0xe

    .line 50
    .line 51
    if-ne v2, v4, :cond_46

    .line 52
    .line 53
    const-string v4, "PLG110_17.0.0.105(CN01)"

    .line 54
    .line 55
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_46

    .line 60
    .line 61
    const-string v4, "CPH2791_17.0.0.102(EX01)"

    .line 62
    .line 63
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_46

    .line 68
    .line 69
    move v4, v6

    .line 70
    goto :goto_47

    .line 71
    :cond_46
    move v4, v5

    .line 72
    :goto_47
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8(Lorg/json/JSONObject;)Z

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    const/4 v8, 0x4

    .line 77
    const/4 v9, 0x5

    .line 78
    if-eqz v7, :cond_74

    .line 79
    .line 80
    const-string v7, "v2_x8pro_cn17_103_glo17_keep"

    .line 81
    .line 82
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_74

    .line 87
    .line 88
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8ProReviewed(Lorg/json/JSONObject;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-eqz v7, :cond_5f

    .line 93
    .line 94
    move v7, v9

    .line 95
    goto :goto_60

    .line 96
    :cond_5f
    move v7, v8

    .line 97
    :goto_60
    if-ne v2, v7, :cond_74

    .line 98
    .line 99
    const-string v7, "PKC110_17.0.0.103(CN01)"

    .line 100
    .line 101
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_74

    .line 106
    .line 107
    const-string v7, "CPH2659_17.0.0.101(EX01)"

    .line 108
    .line 109
    invoke-static {p0, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-eqz v7, :cond_74

    .line 114
    .line 115
    move v7, v6

    .line 116
    goto :goto_75

    .line 117
    :cond_74
    move v7, v5

    .line 118
    :goto_75
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8Cn16(Lorg/json/JSONObject;)Z

    .line 119
    .line 120
    .line 121
    move-result v10

    .line 122
    if-eqz v10, :cond_bc

    .line 123
    .line 124
    const-string v10, "v2_x8_cn16_500_glo17_keep"

    .line 125
    .line 126
    invoke-static {v0, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_bc

    .line 131
    .line 132
    const-string v0, "schema"

    .line 133
    .line 134
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    const/4 v10, 0x2

    .line 139
    if-ne v0, v10, :cond_a9

    .line 140
    .line 141
    const-string v0, "session"

    .line 142
    .line 143
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    const-string v10, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 148
    .line 149
    invoke-static {v0, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_a9

    .line 154
    .line 155
    const-string v0, "archiveSha256"

    .line 156
    .line 157
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const-string v0, "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25"

    .line 162
    .line 163
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_a9

    .line 168
    .line 169
    move v8, v9

    .line 170
    :cond_a9
    if-ne v2, v8, :cond_bc

    .line 171
    .line 172
    const-string p1, "PKB110_16.0.10.500(CN01)"

    .line 173
    .line 174
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    if-eqz p1, :cond_bc

    .line 179
    .line 180
    const-string p1, "CPH2651_17.0.0.121(EX01)"

    .line 181
    .line 182
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    if-eqz p0, :cond_bc

    .line 187
    .line 188
    move v5, v6

    .line 189
    :cond_bc
    if-nez v4, :cond_e5

    .line 190
    .line 191
    if-nez v7, :cond_e5

    .line 192
    .line 193
    if-eqz v5, :cond_c3

    .line 194
    .line 195
    goto :goto_e5

    .line 196
    :cond_c3
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_c7
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    const-string v0, "v2_x9pro_glo17_102_full_keep"

    .line 205
    .line 206
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    if-eqz p1, :cond_e6

    .line 211
    .line 212
    const-string p1, "sourceFingerprint"

    .line 213
    .line 214
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    const-string v0, "targetFingerprint"

    .line 219
    .line 220
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result p0

    .line 228
    if-eqz p0, :cond_e6

    .line 229
    .line 230
    :cond_e5
    :goto_e5
    return-void

    .line 231
    :cond_e6
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    return-void
.end method

.method public static verifyBootDiagnosticSourceAndBuildScript(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;)Lkotlin/Pair;
    .registers 15

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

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
    new-instance v0, Ljava/io/File;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string v0, "d08bd9a1-528d-4f8e-97b4-2a872bb491f4"

    .line 20
    .line 21
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    const-string v2, "Check failed."

    .line 27
    .line 28
    if-eqz v0, :cond_4a

    .line 29
    .line 30
    iget-object v0, p3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 31
    .line 32
    const-string v3, "8ab0437c3381661b27b5eab289dfc7f9832fbc0dc387c91b2ca869cdd59cc8b2"

    .line 33
    .line 34
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_4a

    .line 39
    .line 40
    const-string v0, "2dccdbf9b82bbeccd58339f7df7c95fad80735049b8bc585a94356f3ea474512"

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_46

    .line 47
    .line 48
    const-string p1, "9d9719fc1aa1e617e8e7543d89298f929a2524e13138f696e050351459791ff3"

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_46

    .line 55
    .line 56
    invoke-virtual {p5}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;->invoke()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Ljava/lang/Number;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-static {p0, p3, p4, p1}, Landroidx/tracing/Trace;->matches(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;I)Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    goto :goto_4e

    .line 71
    :cond_46
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_4a
    invoke-static {p4, p3}, Landroidx/compose/ui/unit/DpKt;->sourceMatches(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    :goto_4e
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    new-instance p1, Lorg/json/JSONObject;

    .line 84
    .line 85
    new-instance p2, Ljava/lang/String;

    .line 86
    .line 87
    iget-object p3, p3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->raw:[B

    .line 88
    .line 89
    sget-object p4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 90
    .line 91
    invoke-direct {p2, p3, p4}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {p1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const-string p2, "device"

    .line 98
    .line 99
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const-string p2, "bootHal"

    .line 104
    .line 105
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const-string p2, "service"

    .line 110
    .line 111
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    const-string p3, "android.hardware.boot.IBootControl/default"

    .line 116
    .line 117
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    if-eqz p2, :cond_119

    .line 122
    .line 123
    const-string p2, "version"

    .line 124
    .line 125
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    const/4 p3, 0x1

    .line 130
    if-ne p2, p3, :cond_119

    .line 131
    .line 132
    const p2, 0xffffff

    .line 133
    .line 134
    .line 135
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    new-instance v2, Lkotlin/Pair;

    .line 140
    .line 141
    const-string p4, "versionCode"

    .line 142
    .line 143
    invoke-direct {v2, p4, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    new-instance v3, Lkotlin/Pair;

    .line 151
    .line 152
    const-string p3, "active"

    .line 153
    .line 154
    invoke-direct {v3, p3, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    const/4 p2, 0x2

    .line 158
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    new-instance v4, Lkotlin/Pair;

    .line 163
    .line 164
    const-string p3, "current"

    .line 165
    .line 166
    invoke-direct {v4, p3, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    const/4 p2, 0x3

    .line 170
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    new-instance v5, Lkotlin/Pair;

    .line 175
    .line 176
    const-string p3, "slots"

    .line 177
    .line 178
    invoke-direct {v5, p3, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    const/4 p2, 0x4

    .line 182
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    new-instance v6, Lkotlin/Pair;

    .line 187
    .line 188
    const-string p3, "merge"

    .line 189
    .line 190
    invoke-direct {v6, p3, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    const/4 p2, 0x6

    .line 194
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    new-instance v7, Lkotlin/Pair;

    .line 199
    .line 200
    const-string p3, "bootable"

    .line 201
    .line 202
    invoke-direct {v7, p3, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    const/4 p2, 0x7

    .line 206
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    new-instance v8, Lkotlin/Pair;

    .line 211
    .line 212
    const-string p3, "successful"

    .line 213
    .line 214
    invoke-direct {v8, p3, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    filled-new-array/range {v2 .. v8}, [Lkotlin/Pair;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    invoke-static {p2}, Lkotlin/collections/MapsKt__MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    :goto_e8
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result p3

    .line 237
    if-eqz p3, :cond_111

    .line 238
    .line 239
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p3

    .line 243
    check-cast p3, Ljava/util/Map$Entry;

    .line 244
    .line 245
    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p4

    .line 249
    check-cast p4, Ljava/lang/String;

    .line 250
    .line 251
    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object p3

    .line 255
    check-cast p3, Ljava/lang/Number;

    .line 256
    .line 257
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 258
    .line 259
    .line 260
    move-result p3

    .line 261
    invoke-virtual {p1, p4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 262
    .line 263
    .line 264
    move-result p4

    .line 265
    if-ne p4, p3, :cond_10b

    .line 266
    .line 267
    goto :goto_e8

    .line 268
    :cond_10b
    const-string p0, "CMT_BOOT_CHECK_HAL_CHANGED"

    .line 269
    .line 270
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    return-object v1

    .line 274
    :cond_111
    new-instance p1, Lkotlin/Pair;

    .line 275
    .line 276
    const-string p2, "set -eu\ntest -f /data/local/tmp/.cmtoppo.lock && test ! -L /data/local/tmp/.cmtoppo.lock\nexec 8< /data/local/tmp/.cmtoppo.lock\n/system/bin/flock -n 0 <&8\necho CMT_BOOT_CHECK_HAL\nversion=$(/system/bin/service call android.hardware.boot.IBootControl/default 16777215)\nprintf \'%s\\n\' \"$version\"\nprintf \'%s\\n\' \"$version\" | /system/bin/grep -Eq \"Result: Parcel\\([[:space:]]*00000000[[:space:]]+00000001([[:space:]]|$)\"\nfor args in \"1\" \"2\" \"3\" \"4\" \"6 i32 0\" \"6 i32 1\" \"7 i32 0\" \"7 i32 1\"; do\n    echo \"call=$args\"\n    /system/bin/service call android.hardware.boot.IBootControl/default $args\ndone\necho CMT_BOOT_CHECK_SNAPSHOT\nif test -f /metadata/ota/state && test ! -L /metadata/ota/state; then\n    /system/bin/stat -c \'state_bytes=%s\' /metadata/ota/state\n    /system/bin/sha256sum /metadata/ota/state\n    /system/bin/head -c 1024 /metadata/ota/state | /system/bin/base64\nelse echo state_absent; fi\n/system/bin/ls -1A /metadata/ota/snapshots 2>&1 | /system/bin/head -64 || true\necho CMT_BOOT_CHECK_MISC\n/system/bin/dd if=/dev/block/by-name/misc bs=1 skip=2048 count=64 2>/dev/null | /system/bin/base64\necho CMT_BOOT_CHECK_PRELOADER\nfor part in preloader_raw_a preloader_raw_b; do\n    path=/dev/block/by-name/$part\n    if test -b \"$path\"; then\n        bytes=$(/system/bin/blockdev --getsize64 \"$path\")\n        echo \"$part bytes=$bytes\"\n        case \"$bytes\" in \'\'|*[!0-9]*) exit 1;; esac\n        if test \"$bytes\" -gt 0 && test \"$bytes\" -le 8388608; then /system/bin/sha256sum \"$path\"; else echo size_not_qualified; fi\n    else echo \"$part unavailable\"; fi\ndone\necho CMT_BOOT_CHECK_PSTORE\ncount=0\nfor file in /sys/fs/pstore/console-ramoops* /sys/fs/pstore/dmesg-ramoops*; do\n    if test -f \"$file\" && test ! -L \"$file\"; then\n        echo \"$file\"\n        /system/bin/tail -c 1200 \"$file\" 2>&1 || true\n        count=$((count+1)); test \"$count\" -lt 2 || break\n    fi\ndone\ntest \"$count\" -gt 0 || echo pstore_no_records\necho CMT_BOOT_CHECK_END"

    .line 277
    .line 278
    invoke-direct {p1, p0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    return-object p1

    .line 282
    :cond_119
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    return-object v1
.end method

.method public static verifyBridgeObserverDeploy(Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;)Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;
    .registers 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->classification:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->privateJob:Ljava/io/File;

    .line 6
    .line 7
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 8
    .line 9
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->sessionHash:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->helperBytes:[B

    .line 12
    .line 13
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->payloadHash:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->deployedJob:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v7, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->rootAttemptPending:Z

    .line 18
    .line 19
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->existingRootReady:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

    .line 20
    .line 21
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->deviceBinding:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

    .line 22
    .line 23
    iget-object v9, v9, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;->f$0:Lcom/xuannguyen/cmtoppo/core/ShellBridge;

    .line 24
    .line 25
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->readBootCount:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

    .line 26
    .line 27
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->readBootSlotSuffix:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

    .line 28
    .line 29
    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->readWorkerStatusJson:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda8;

    .line 30
    .line 31
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->retainedLeasePrefix:Lcom/xuannguyen/cmtoppo/core/ShellBridge$deploy$promotedObserver$7;

    .line 32
    .line 33
    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->inspectableAccess:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;

    .line 34
    .line 35
    move-object/from16 v23, v2

    .line 36
    .line 37
    move-object/from16 v16, v3

    .line 38
    .line 39
    iget-wide v2, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->nowEpochSeconds:J

    .line 40
    .line 41
    invoke-static/range {v16 .. v16}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    move-wide/from16 v19, v2

    .line 46
    .line 47
    iget-boolean v2, v1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isRestoringLegacyWorker:Z

    .line 48
    .line 49
    const-string v3, "/data/local/tmp/.cmtoppo-root.lock"

    .line 50
    .line 51
    const-string v24, "Required value was null."

    .line 52
    .line 53
    const-string v25, "Check failed."

    .line 54
    .line 55
    move/from16 p0, v2

    .line 56
    .line 57
    const-string v2, "/data/local/tmp/cmtoppo-core"

    .line 58
    .line 59
    move-object/from16 v26, v4

    .line 60
    .line 61
    const-string v4, "/data/local/tmp/cmtoppo-core/cmt-core"

    .line 62
    .line 63
    const/16 v27, 0x0

    .line 64
    .line 65
    if-eqz p0, :cond_19b

    .line 66
    .line 67
    if-eqz v26, :cond_197

    .line 68
    .line 69
    move-object/from16 v17, v5

    .line 70
    .line 71
    invoke-virtual/range {v26 .. v26}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;->invoke()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v11

    .line 79
    check-cast v11, Ljava/lang/Number;

    .line 80
    .line 81
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    move/from16 v28, v7

    .line 86
    .line 87
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    move-object/from16 v16, v8

    .line 95
    .line 96
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/ShellBridge;->$r8$lambda$JCv5bWU37SIyZTYIQ4qaCL4zlyU()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    invoke-static {v7, v5, v8, v11}, Landroidx/tracing/Trace;->matches(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/DeviceInfo;I)Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-eqz v5, :cond_193

    .line 105
    .line 106
    const-string v5, "6791dc93f3b637c2285a494796376819bfa8aaaac1075392bda254d7bea9cd01"

    .line 107
    .line 108
    invoke-virtual {v10, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-eqz v5, :cond_193

    .line 113
    .line 114
    const-string v5, "9d9719fc1aa1e617e8e7543d89298f929a2524e13138f696e050351459791ff3"

    .line 115
    .line 116
    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-eqz v7, :cond_193

    .line 121
    .line 122
    if-nez v28, :cond_193

    .line 123
    .line 124
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    if-nez v7, :cond_82

    .line 129
    .line 130
    goto :goto_8c

    .line 131
    :cond_82
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-eqz v6, :cond_18d

    .line 140
    .line 141
    :goto_8c
    new-instance v6, Ljava/io/File;

    .line 142
    .line 143
    invoke-direct {v6, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v6}, Landroidx/core/os/BundleKt;->lockHeld(Ljava/io/File;)Z

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    if-eqz v6, :cond_aa

    .line 151
    .line 152
    invoke-virtual/range {v16 .. v16}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;->invoke()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    check-cast v6, Ljava/lang/Boolean;

    .line 157
    .line 158
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-eqz v6, :cond_a4

    .line 163
    .line 164
    goto :goto_aa

    .line 165
    :cond_a4
    const-string v0, "CMT_WORKER_ACCESS_ATTEMPT_PENDING"

    .line 166
    .line 167
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    return-object v27

    .line 171
    :cond_aa
    :goto_aa
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v14, v6}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$deploy$promotedObserver$7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    check-cast v6, Ljava/lang/String;

    .line 183
    .line 184
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/RetainedWorker;->HEX_64:Lkotlin/text/Regex;

    .line 185
    .line 186
    new-instance v7, Ljava/io/File;

    .line 187
    .line 188
    const-string v8, ".wire"

    .line 189
    .line 190
    invoke-static {v6, v8}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    invoke-direct {v7, v2, v8}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    const/16 v8, 0x800

    .line 198
    .line 199
    invoke-static {v7, v8}, Lcom/xuannguyen/cmtoppo/core/RetainedWorker;->read(Ljava/io/File;I)[B

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    new-instance v11, Ljava/io/File;

    .line 204
    .line 205
    const-string v14, ".sig"

    .line 206
    .line 207
    invoke-static {v6, v14}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    invoke-direct {v11, v2, v6}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    const/16 v6, 0x200

    .line 215
    .line 216
    invoke-static {v11, v6}, Lcom/xuannguyen/cmtoppo/core/RetainedWorker;->read(Ljava/io/File;I)[B

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    new-instance v11, Lcom/xuannguyen/cmtoppo/service/License;

    .line 221
    .line 222
    invoke-direct {v11, v7, v6}, Lcom/xuannguyen/cmtoppo/service/License;-><init>([B[B)V

    .line 223
    .line 224
    .line 225
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    .line 226
    .line 227
    .line 228
    move-result-object v14

    .line 229
    const-string v8, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnoEVL9TZtiYFXXMK9yBvGhe5T5xJ3C3K2/gSd6456jf3qmiTCuby1gJIyCEgdr3qqNjbMtdSoTtk1nAOTWIo6F75J3p6BYYcrwIAB7RG9Nor12Xi7T4WeZVMo0PbzBuFj/nNyR1Sd7gBAhLUGnvkVtiihdZ5Dy7KJbV6XtdYAICtxfP+jU52xQhgxTz/sy+SvSK8BVu8Wq+zPV6rd4Z5ST9omJ4OIbMz197WxnsdTCqOqDNFG7rxRB7S6tGoXB4NISbEN3wkzkcDEz6n/R05/SPbnujRjXWXYB8ePs9iOKTF4v0T7gErxrvIGr9YxsvdPxrttpIOduBtXzPpeljrTwIDAQAB"

    .line 230
    .line 231
    invoke-virtual {v14, v8}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    invoke-static {v9}, Lcom/xuannguyen/cmtoppo/core/ShellBridge;->$r8$lambda$IpZ2bI8G8AFvgMXCo_ZqAoMLp5Y(Lcom/xuannguyen/cmtoppo/core/ShellBridge;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v14

    .line 242
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    const-string v16, "2dccdbf9b82bbeccd58339f7df7c95fad80735049b8bc585a94356f3ea474512"

    .line 246
    .line 247
    const-string v18, "9d9719fc1aa1e617e8e7543d89298f929a2524e13138f696e050351459791ff3"

    .line 248
    .line 249
    move-object/from16 v21, v13

    .line 250
    .line 251
    const-string v13, "8ab0437c3381661b27b5eab289dfc7f9832fbc0dc387c91b2ca869cdd59cc8b2"

    .line 252
    .line 253
    move-object/from16 v22, v15

    .line 254
    .line 255
    const-string v15, "d08bd9a1-528d-4f8e-97b4-2a872bb491f4"

    .line 256
    .line 257
    move-object/from16 v29, v21

    .line 258
    .line 259
    const/16 v21, 0x0

    .line 260
    .line 261
    move-object/from16 v30, v22

    .line 262
    .line 263
    const/16 v22, 0x0

    .line 264
    .line 265
    move-object/from16 v31, v12

    .line 266
    .line 267
    move-object v12, v8

    .line 268
    move-object/from16 v8, v30

    .line 269
    .line 270
    move-object/from16 v30, v29

    .line 271
    .line 272
    move-object/from16 v29, v9

    .line 273
    .line 274
    move-object/from16 v9, v31

    .line 275
    .line 276
    invoke-static/range {v11 .. v22}, Lcom/xuannguyen/cmtoppo/core/RetainedWorker;->verify(Lcom/xuannguyen/cmtoppo/service/License;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    new-instance v11, Ljava/io/File;

    .line 280
    .line 281
    invoke-direct {v11, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    const/high16 v12, 0x400000

    .line 285
    .line 286
    invoke-static {v11, v12}, Lcom/xuannguyen/cmtoppo/core/RetainedWorker;->read(Ljava/io/File;I)[B

    .line 287
    .line 288
    .line 289
    move-result-object v11

    .line 290
    invoke-static {v11}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v11

    .line 294
    invoke-virtual {v11, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v5

    .line 298
    if-eqz v5, :cond_189

    .line 299
    .line 300
    new-instance v5, Lkotlin/Pair;

    .line 301
    .line 302
    const-string v11, "wire"

    .line 303
    .line 304
    invoke-direct {v5, v11, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    new-instance v7, Lkotlin/Pair;

    .line 308
    .line 309
    const-string v11, "sig"

    .line 310
    .line 311
    invoke-direct {v7, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    filled-new-array {v5, v7}, [Lkotlin/Pair;

    .line 315
    .line 316
    .line 317
    move-result-object v5

    .line 318
    invoke-static {v5}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    :goto_145
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 327
    .line 328
    .line 329
    move-result v6

    .line 330
    if-eqz v6, :cond_1a3

    .line 331
    .line 332
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v6

    .line 336
    check-cast v6, Lkotlin/Pair;

    .line 337
    .line 338
    iget-object v7, v6, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 339
    .line 340
    check-cast v7, Ljava/lang/String;

    .line 341
    .line 342
    iget-object v6, v6, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 343
    .line 344
    check-cast v6, [B

    .line 345
    .line 346
    new-instance v11, Ljava/io/File;

    .line 347
    .line 348
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v12

    .line 352
    const-string v13, "retained-run-"

    .line 353
    .line 354
    const-string v14, "."

    .line 355
    .line 356
    invoke-static {v13, v12, v14, v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v7

    .line 360
    invoke-direct {v11, v2, v7}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    .line 364
    .line 365
    .line 366
    move-result v7

    .line 367
    if-eqz v7, :cond_181

    .line 368
    .line 369
    const/16 v7, 0x800

    .line 370
    .line 371
    invoke-static {v11, v7}, Lcom/xuannguyen/cmtoppo/core/RetainedWorker;->read(Ljava/io/File;I)[B

    .line 372
    .line 373
    .line 374
    move-result-object v11

    .line 375
    invoke-static {v11, v6}, Ljava/util/Arrays;->equals([B[B)Z

    .line 376
    .line 377
    .line 378
    move-result v6

    .line 379
    if-eqz v6, :cond_17d

    .line 380
    .line 381
    goto :goto_145

    .line 382
    :cond_17d
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    return-object v27

    .line 386
    :cond_181
    const/16 v7, 0x800

    .line 387
    .line 388
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 389
    .line 390
    invoke-static {v11, v6}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;[B)V

    .line 391
    .line 392
    .line 393
    goto :goto_145

    .line 394
    :cond_189
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    return-object v27

    .line 398
    :cond_18d
    const-string v0, "CMT_WORKER_OTHER_DEPLOYMENT"

    .line 399
    .line 400
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    return-object v27

    .line 404
    :cond_193
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    return-object v27

    .line 408
    :cond_197
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    return-object v27

    .line 412
    :cond_19b
    move/from16 v28, v7

    .line 413
    .line 414
    move-object/from16 v29, v9

    .line 415
    .line 416
    move-object v9, v12

    .line 417
    move-object/from16 v30, v13

    .line 418
    .line 419
    move-object v8, v15

    .line 420
    :cond_1a3
    iget-boolean v5, v1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isInspectingInterruptedWrite:Z

    .line 421
    .line 422
    if-eqz v5, :cond_2e7

    .line 423
    .line 424
    if-eqz v26, :cond_2e3

    .line 425
    .line 426
    if-eqz v8, :cond_2df

    .line 427
    .line 428
    iget-object v5, v8, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->plan:Ljava/lang/String;

    .line 429
    .line 430
    iget-object v6, v8, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->slot:Ljava/lang/String;

    .line 431
    .line 432
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 437
    .line 438
    .line 439
    const-string v11, "408bae7b-792c-4241-b5d2-1165e7e252c3"

    .line 440
    .line 441
    invoke-virtual {v7, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result v11

    .line 445
    const-string v12, "02a4ce72-44a3-4dd9-a7cf-e7c441c422bd"

    .line 446
    .line 447
    if-nez v11, :cond_1c6

    .line 448
    .line 449
    invoke-virtual {v7, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v7

    .line 453
    if-eqz v7, :cond_2db

    .line 454
    .line 455
    :cond_1c6
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    iget-object v11, v8, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->path:Ljava/lang/String;

    .line 460
    .line 461
    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v7

    .line 465
    if-eqz v7, :cond_2db

    .line 466
    .line 467
    invoke-virtual/range {v26 .. v26}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 468
    .line 469
    .line 470
    move-result-object v7

    .line 471
    iget-object v7, v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 472
    .line 473
    iget-object v11, v8, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 474
    .line 475
    invoke-virtual {v11}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 476
    .line 477
    .line 478
    move-result-object v11

    .line 479
    iget-object v11, v11, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 480
    .line 481
    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v7

    .line 485
    if-eqz v7, :cond_2db

    .line 486
    .line 487
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v7

    .line 491
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 492
    .line 493
    .line 494
    invoke-virtual {v7, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    move-result v7

    .line 498
    if-eqz v7, :cond_1f6

    .line 499
    .line 500
    const-string v7, "1bb0b09f41e4a62d6eac94be1dcc98a8b3ed91d303bf09557cf691d54c42c3e0"

    .line 501
    .line 502
    goto :goto_1f8

    .line 503
    :cond_1f6
    const-string v7, "cd601b2bca6c419916c6e2aaec0e26e9800d51be0ae334e8191070969c47276b"

    .line 504
    .line 505
    :goto_1f8
    invoke-virtual {v5, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 506
    .line 507
    .line 508
    move-result v7

    .line 509
    if-eqz v7, :cond_2db

    .line 510
    .line 511
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v7

    .line 515
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 516
    .line 517
    .line 518
    invoke-virtual {v7, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    move-result v7

    .line 522
    if-eqz v7, :cond_20e

    .line 523
    .line 524
    const-string v7, "a"

    .line 525
    .line 526
    goto :goto_210

    .line 527
    :cond_20e
    const-string v7, "b"

    .line 528
    .line 529
    :goto_210
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v7

    .line 533
    if-eqz v7, :cond_2db

    .line 534
    .line 535
    iget-object v7, v9, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;->f$0:Lcom/xuannguyen/cmtoppo/core/ShellBridge;

    .line 536
    .line 537
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/ShellBridge;->$r8$lambda$0sqiuMzBUSGR1j9WKtu3Bp3fBc8(Lcom/xuannguyen/cmtoppo/core/ShellBridge;)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v7

    .line 541
    const-string v9, "_"

    .line 542
    .line 543
    invoke-virtual {v9, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v6

    .line 547
    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v6

    .line 551
    if-eqz v6, :cond_2db

    .line 552
    .line 553
    if-nez v28, :cond_2d7

    .line 554
    .line 555
    new-instance v6, Ljava/io/File;

    .line 556
    .line 557
    invoke-direct {v6, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    invoke-static {v6}, Landroidx/core/os/BundleKt;->lockHeld(Ljava/io/File;)Z

    .line 561
    .line 562
    .line 563
    move-result v3

    .line 564
    if-nez v3, :cond_2d7

    .line 565
    .line 566
    new-instance v3, Ljava/io/File;

    .line 567
    .line 568
    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    sget-object v6, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 576
    .line 577
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 578
    .line 579
    .line 580
    move-result-object v6

    .line 581
    invoke-static {v4, v6}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 582
    .line 583
    .line 584
    move-result v4

    .line 585
    if-eqz v4, :cond_2d3

    .line 586
    .line 587
    new-instance v4, Ljava/io/FileInputStream;

    .line 588
    .line 589
    invoke-direct {v4, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 590
    .line 591
    .line 592
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256(Ljava/io/InputStream;)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 597
    .line 598
    .line 599
    move-result v0

    .line 600
    if-eqz v0, :cond_2d3

    .line 601
    .line 602
    new-instance v0, Ljava/io/File;

    .line 603
    .line 604
    const-string v3, "license.wire"

    .line 605
    .line 606
    invoke-direct {v0, v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 607
    .line 608
    .line 609
    new-instance v3, Ljava/io/File;

    .line 610
    .line 611
    const-string v4, "license.sig"

    .line 612
    .line 613
    invoke-direct {v3, v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    filled-new-array {v0, v3}, [Ljava/io/File;

    .line 617
    .line 618
    .line 619
    move-result-object v2

    .line 620
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 625
    .line 626
    .line 627
    move-result v4

    .line 628
    if-eqz v4, :cond_277

    .line 629
    .line 630
    :cond_275
    move-object v2, v3

    .line 631
    goto :goto_2ac

    .line 632
    :cond_277
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    :goto_27b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 637
    .line 638
    .line 639
    move-result v4

    .line 640
    if-eqz v4, :cond_275

    .line 641
    .line 642
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v4

    .line 646
    check-cast v4, Ljava/io/File;

    .line 647
    .line 648
    invoke-virtual {v4}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 649
    .line 650
    .line 651
    move-result-object v6

    .line 652
    sget-object v7, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 653
    .line 654
    filled-new-array {v7}, [Ljava/nio/file/LinkOption;

    .line 655
    .line 656
    .line 657
    move-result-object v7

    .line 658
    invoke-static {v6, v7}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 659
    .line 660
    .line 661
    move-result v6

    .line 662
    if-eqz v6, :cond_2a8

    .line 663
    .line 664
    invoke-virtual {v4}, Ljava/io/File;->length()J

    .line 665
    .line 666
    .line 667
    move-result-wide v6

    .line 668
    const-wide/16 v11, 0x1

    .line 669
    .line 670
    cmp-long v4, v11, v6

    .line 671
    .line 672
    if-gtz v4, :cond_2a8

    .line 673
    .line 674
    const-wide/16 v11, 0x801

    .line 675
    .line 676
    cmp-long v4, v6, v11

    .line 677
    .line 678
    if-gez v4, :cond_2a8

    .line 679
    .line 680
    goto :goto_27b

    .line 681
    :cond_2a8
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    return-object v27

    .line 685
    :goto_2ac
    new-instance v3, Lcom/xuannguyen/cmtoppo/service/License;

    .line 686
    .line 687
    invoke-static {v0}, Lkotlin/io/FilesKt;->readBytes(Ljava/io/File;)[B

    .line 688
    .line 689
    .line 690
    move-result-object v0

    .line 691
    invoke-static {v2}, Lkotlin/io/FilesKt;->readBytes(Ljava/io/File;)[B

    .line 692
    .line 693
    .line 694
    move-result-object v2

    .line 695
    invoke-direct {v3, v0, v2}, Lcom/xuannguyen/cmtoppo/service/License;-><init>([B[B)V

    .line 696
    .line 697
    .line 698
    invoke-static/range {v29 .. v29}, Lcom/xuannguyen/cmtoppo/core/ShellBridge;->$r8$lambda$IpZ2bI8G8AFvgMXCo_ZqAoMLp5Y(Lcom/xuannguyen/cmtoppo/core/ShellBridge;)Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v0

    .line 702
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v2

    .line 706
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 707
    .line 708
    .line 709
    move-object v9, v5

    .line 710
    move-object/from16 v22, v8

    .line 711
    .line 712
    move-wide/from16 v6, v19

    .line 713
    .line 714
    move-object/from16 v4, v26

    .line 715
    .line 716
    move-object v5, v0

    .line 717
    move-object v8, v2

    .line 718
    invoke-static/range {v3 .. v9}, Landroidx/tracing/Trace;->consumedRun(Lcom/xuannguyen/cmtoppo/service/License;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-object/from16 v15, v22

    .line 722
    .line 723
    goto :goto_2eb

    .line 724
    :cond_2d3
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    return-object v27

    .line 728
    :cond_2d7
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 729
    .line 730
    .line 731
    return-object v27

    .line 732
    :cond_2db
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 733
    .line 734
    .line 735
    return-object v27

    .line 736
    :cond_2df
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 737
    .line 738
    .line 739
    return-object v27

    .line 740
    :cond_2e3
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 741
    .line 742
    .line 743
    return-object v27

    .line 744
    :cond_2e7
    move-object/from16 v4, v26

    .line 745
    .line 746
    move-object/from16 v15, v27

    .line 747
    .line 748
    :goto_2eb
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isBootCheck:Z

    .line 749
    .line 750
    if-eqz v0, :cond_33e

    .line 751
    .line 752
    if-eqz v4, :cond_33a

    .line 753
    .line 754
    if-nez p0, :cond_308

    .line 755
    .line 756
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 757
    .line 758
    .line 759
    move-result-object v0

    .line 760
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/ShellBridge;->$r8$lambda$JCv5bWU37SIyZTYIQ4qaCL4zlyU()Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 761
    .line 762
    .line 763
    move-result-object v1

    .line 764
    invoke-static {v1, v0}, Landroidx/compose/ui/unit/DpKt;->sourceMatches(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 765
    .line 766
    .line 767
    move-result v0

    .line 768
    if-eqz v0, :cond_302

    .line 769
    .line 770
    goto :goto_308

    .line 771
    :cond_302
    const-string v0, "CMT_BOOT_CHECK_SOURCE_CHANGED"

    .line 772
    .line 773
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    return-object v27

    .line 777
    :cond_308
    :goto_308
    const-string v0, "[a-f0-9]{64}"

    .line 778
    .line 779
    invoke-static {v0, v10}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 780
    .line 781
    .line 782
    move-result v0

    .line 783
    if-eqz v0, :cond_334

    .line 784
    .line 785
    if-nez v28, :cond_334

    .line 786
    .line 787
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 788
    .line 789
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_OTHER_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 790
    .line 791
    filled-new-array {v0, v1}, [Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 792
    .line 793
    .line 794
    move-result-object v0

    .line 795
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 800
    .line 801
    invoke-virtual/range {v30 .. v30}, Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda8;->invoke()Ljava/lang/Object;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    check-cast v2, Ljava/lang/String;

    .line 806
    .line 807
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 808
    .line 809
    .line 810
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->parse(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 811
    .line 812
    .line 813
    move-result-object v1

    .line 814
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 815
    .line 816
    .line 817
    move-result v0

    .line 818
    if-nez v0, :cond_334

    .line 819
    .line 820
    goto :goto_33e

    .line 821
    :cond_334
    const-string v0, "CMT_BOOT_CHECK_WORKER_BUSY"

    .line 822
    .line 823
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    return-object v27

    .line 827
    :cond_33a
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 828
    .line 829
    .line 830
    return-object v27

    .line 831
    :cond_33e
    :goto_33e
    return-object v15
.end method


# virtual methods
.method public final probeInterruptedWriteIfEligible(Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 33

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;

    .line 6
    .line 7
    if-eqz v2, :cond_17

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->label:I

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
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->label:I

    .line 22
    .line 23
    goto :goto_1e

    .line 24
    :cond_17
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;

    .line 25
    .line 26
    move-object/from16 v3, p0

    .line 27
    .line 28
    invoke-direct {v2, v3, v1}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;-><init>(Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 29
    .line 30
    .line 31
    :goto_1e
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 34
    .line 35
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->label:I

    .line 36
    .line 37
    const-string v5, "Check failed."

    .line 38
    .line 39
    const/4 v6, 0x3

    .line 40
    const/4 v7, 0x2

    .line 41
    const-string v8, "cause"

    .line 42
    .line 43
    const/4 v9, 0x1

    .line 44
    const/4 v10, 0x0

    .line 45
    if-eqz v4, :cond_99

    .line 46
    .line 47
    if-eq v4, v9, :cond_93

    .line 48
    .line 49
    if-eq v4, v7, :cond_47

    .line 50
    .line 51
    if-ne v4, v6, :cond_41

    .line 52
    .line 53
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$18:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$15:Ljava/lang/String;

    .line 56
    .line 57
    :try_start_38
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_3b
    .catch Ljava/lang/Exception; {:try_start_38 .. :try_end_3b} :catch_3c

    .line 58
    .line 59
    .line 60
    return-object v0

    .line 61
    :catch_3c
    move-exception v0

    .line 62
    move-object/from16 v23, v8

    .line 63
    .line 64
    goto/16 :goto_2dd

    .line 65
    .line 66
    :cond_41
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-object v10

    .line 72
    :cond_47
    iget-wide v11, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->J$0:J

    .line 73
    .line 74
    iget-boolean v0, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$2:Z

    .line 75
    .line 76
    iget-boolean v4, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$1:Z

    .line 77
    .line 78
    iget v7, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->I$0:I

    .line 79
    .line 80
    iget-boolean v13, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$0:Z

    .line 81
    .line 82
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$16:Ljava/io/File;

    .line 83
    .line 84
    iget-object v15, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$15:Ljava/lang/String;

    .line 85
    .line 86
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$14:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$13:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$12:Ljava/lang/String;

    .line 91
    .line 92
    move/from16 p1, v0

    .line 93
    .line 94
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$11:Ljava/lang/String;

    .line 95
    .line 96
    move-object/from16 v17, v0

    .line 97
    .line 98
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$10:Lcom/xuannguyen/cmtoppo/MainViewModel$observeWorker$interruptedStatus$2;

    .line 99
    .line 100
    move-object/from16 v18, v0

    .line 101
    .line 102
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$1:Ljava/io/File;

    .line 103
    .line 104
    :try_start_67
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_6a
    .catch Ljava/lang/Exception; {:try_start_67 .. :try_end_6a} :catch_8d

    .line 105
    .line 106
    .line 107
    move-object/from16 v24, v5

    .line 108
    .line 109
    move-object/from16 v23, v8

    .line 110
    .line 111
    move-object/from16 v5, v18

    .line 112
    .line 113
    move-object/from16 v27, v15

    .line 114
    .line 115
    move/from16 v15, p1

    .line 116
    .line 117
    move-object/from16 p1, v1

    .line 118
    .line 119
    move v1, v13

    .line 120
    move v13, v7

    .line 121
    move-object/from16 v28, v14

    .line 122
    .line 123
    move v14, v4

    .line 124
    move-object/from16 v4, v27

    .line 125
    .line 126
    move-object/from16 v27, v9

    .line 127
    .line 128
    move-object v9, v6

    .line 129
    move-object/from16 v6, v28

    .line 130
    .line 131
    move-wide/from16 v28, v11

    .line 132
    .line 133
    move-object/from16 v12, v27

    .line 134
    .line 135
    move-object v11, v10

    .line 136
    move-object/from16 v10, v17

    .line 137
    .line 138
    move-wide/from16 v17, v28

    .line 139
    .line 140
    goto/16 :goto_25c

    .line 141
    .line 142
    :catch_8d
    move-exception v0

    .line 143
    move-object/from16 v23, v8

    .line 144
    .line 145
    move-object v2, v15

    .line 146
    goto/16 :goto_2dd

    .line 147
    .line 148
    :cond_93
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$15:Ljava/lang/String;

    .line 149
    .line 150
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    return-object v0

    .line 154
    :cond_99
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-boolean v13, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->inspectRestart:Z

    .line 158
    .line 159
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->job:Ljava/io/File;

    .line 160
    .line 161
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 162
    .line 163
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->ordinaryStatusJson:Ljava/lang/String;

    .line 164
    .line 165
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->retainedPlanHash:Ljava/lang/String;

    .line 166
    .line 167
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->currentSlot:Ljava/lang/String;

    .line 168
    .line 169
    iget v11, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->bootCount:I

    .line 170
    .line 171
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->access:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 172
    .line 173
    iget-boolean v14, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->bootCompleted:Z

    .line 174
    .line 175
    iget-boolean v15, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->bootStateAllowed:Z

    .line 176
    .line 177
    move-object/from16 v23, v8

    .line 178
    .line 179
    iget-wide v7, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->bootWaitSeconds:J

    .line 180
    .line 181
    move-object/from16 v17, v6

    .line 182
    .line 183
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->bootstrapHash:Ljava/lang/String;

    .line 184
    .line 185
    move-object/from16 v24, v5

    .line 186
    .line 187
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->service:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 188
    .line 189
    move-object/from16 v18, v5

    .line 190
    .line 191
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->deployCheckRoot:Lcom/xuannguyen/cmtoppo/MainActivityKt$App$7$1;

    .line 192
    .line 193
    move-object/from16 v25, v5

    .line 194
    .line 195
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;->acknowledgeCheckRootToken:Lcom/xuannguyen/cmtoppo/MainViewModel$observeWorker$interruptedStatus$2;

    .line 196
    .line 197
    if-eqz v13, :cond_f3

    .line 198
    .line 199
    if-eqz v4, :cond_f3

    .line 200
    .line 201
    invoke-virtual {v4}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getProfile()Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 206
    .line 207
    move-object/from16 v26, v6

    .line 208
    .line 209
    const-string v6, "v2_x9pro_glo17_102_full_keep"

    .line 210
    .line 211
    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_f3

    .line 216
    .line 217
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 218
    .line 219
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 220
    .line 221
    filled-new-array {v0, v6}, [Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 230
    .line 231
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    invoke-static/range {v17 .. v17}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->parse(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-nez v0, :cond_f7

    .line 243
    .line 244
    :cond_f3
    :goto_f3
    const/16 v16, 0x0

    .line 245
    .line 246
    goto/16 :goto_312

    .line 247
    .line 248
    :cond_f7
    if-nez v9, :cond_fa

    .line 249
    .line 250
    goto :goto_f3

    .line 251
    :cond_fa
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 252
    .line 253
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v10, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    const-string v10, "02a4ce72-44a3-4dd9-a7cf-e7c441c422bd"

    .line 268
    .line 269
    invoke-static {v0, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    if-eqz v0, :cond_119

    .line 274
    .line 275
    invoke-static {v1, v4, v9, v6, v11}, Landroidx/tracing/Trace;->postFinalizeOperation(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    :goto_116
    move-object/from16 v22, v0

    .line 280
    .line 281
    goto :goto_11e

    .line 282
    :cond_119
    invoke-static {v1, v4, v9, v6, v11}, Landroidx/tracing/Trace;->operation(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    goto :goto_116

    .line 287
    :goto_11e
    if-nez v22, :cond_121

    .line 288
    .line 289
    goto :goto_f3

    .line 290
    :cond_121
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->RELEASE_LABEL:Lkotlin/text/Regex;

    .line 291
    .line 292
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->envelope:Ljava/lang/String;

    .line 293
    .line 294
    invoke-static {v0}, Landroidx/tracing/Trace;->ipc(Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v19

    .line 298
    move-object/from16 v17, v18

    .line 299
    .line 300
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v18

    .line 304
    move-object/from16 v21, v6

    .line 305
    .line 306
    move-object/from16 v20, v9

    .line 307
    .line 308
    invoke-interface/range {v17 .. v22}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->readInterruptedWrite(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v4

    .line 312
    move-object/from16 v0, v17

    .line 313
    .line 314
    move-object/from16 v6, v20

    .line 315
    .line 316
    move-object/from16 v9, v21

    .line 317
    .line 318
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v17

    .line 322
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 323
    .line 324
    .line 325
    invoke-static/range {v17 .. v17}, Landroidx/tracing/Trace;->inspects(Ljava/lang/String;)Z

    .line 326
    .line 327
    .line 328
    move-result v17

    .line 329
    if-eqz v17, :cond_171

    .line 330
    .line 331
    move-object/from16 v21, v9

    .line 332
    .line 333
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v9

    .line 337
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    invoke-static {v11, v9}, Landroidx/tracing/Trace;->accessBootAllowed(ILjava/lang/String;)Z

    .line 341
    .line 342
    .line 343
    move-result v9

    .line 344
    if-eqz v9, :cond_171

    .line 345
    .line 346
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v9

    .line 350
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v9, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v9

    .line 357
    if-eqz v9, :cond_169

    .line 358
    .line 359
    const-string v9, "1bb0b09f41e4a62d6eac94be1dcc98a8b3ed91d303bf09557cf691d54c42c3e0"

    .line 360
    .line 361
    goto :goto_16b

    .line 362
    :cond_169
    const-string v9, "cd601b2bca6c419916c6e2aaec0e26e9800d51be0ae334e8191070969c47276b"

    .line 363
    .line 364
    :goto_16b
    invoke-virtual {v6, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v9

    .line 368
    if-nez v9, :cond_175

    .line 369
    .line 370
    :cond_171
    move-object/from16 p1, v4

    .line 371
    .line 372
    goto/16 :goto_311

    .line 373
    .line 374
    :cond_175
    new-instance v9, Ljava/io/File;

    .line 375
    .line 376
    const-string v10, "interrupted-access.token"

    .line 377
    .line 378
    invoke-direct {v9, v1, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    new-instance v10, Lorg/json/JSONObject;

    .line 382
    .line 383
    invoke-direct {v10, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    move-object/from16 v20, v6

    .line 387
    .line 388
    move-object/from16 v6, v23

    .line 389
    .line 390
    invoke-virtual {v10, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v10

    .line 394
    const-string v6, "EXISTING_ACCESS_UNAVAILABLE"

    .line 395
    .line 396
    invoke-static {v10, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    move-result v6

    .line 400
    if-nez v6, :cond_1b7

    .line 401
    .line 402
    const/4 v6, 0x0

    .line 403
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$1:Ljava/io/File;

    .line 404
    .line 405
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$10:Lcom/xuannguyen/cmtoppo/MainViewModel$observeWorker$interruptedStatus$2;

    .line 406
    .line 407
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$11:Ljava/lang/String;

    .line 408
    .line 409
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$12:Ljava/lang/String;

    .line 410
    .line 411
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$13:Ljava/lang/String;

    .line 412
    .line 413
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$14:Ljava/lang/String;

    .line 414
    .line 415
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$15:Ljava/lang/String;

    .line 416
    .line 417
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$16:Ljava/io/File;

    .line 418
    .line 419
    iput-boolean v13, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$0:Z

    .line 420
    .line 421
    iput v11, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->I$0:I

    .line 422
    .line 423
    iput-boolean v14, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$1:Z

    .line 424
    .line 425
    iput-boolean v15, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$2:Z

    .line 426
    .line 427
    iput-wide v7, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->J$0:J

    .line 428
    .line 429
    const/4 v6, 0x1

    .line 430
    iput v6, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->label:I

    .line 431
    .line 432
    invoke-static {v1, v5, v9, v0, v2}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->probeInterruptedWriteIfEligible$finishInspection(Ljava/io/File;Lkotlin/jvm/functions/Function3;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    if-ne v0, v3, :cond_171

    .line 437
    .line 438
    goto/16 :goto_2c3

    .line 439
    .line 440
    :cond_1b7
    sget-object v0, Lcom/xuannguyen/cmtoppo/service/Access;->Active:Lcom/xuannguyen/cmtoppo/service/Access;

    .line 441
    .line 442
    if-ne v12, v0, :cond_309

    .line 443
    .line 444
    if-eqz v14, :cond_309

    .line 445
    .line 446
    if-eqz v15, :cond_309

    .line 447
    .line 448
    const-wide/16 v17, 0x0

    .line 449
    .line 450
    cmp-long v0, v7, v17

    .line 451
    .line 452
    if-nez v0, :cond_309

    .line 453
    .line 454
    const-string v0, "interrupted-access-"

    .line 455
    .line 456
    const-string v6, ".requested"

    .line 457
    .line 458
    invoke-static {v0, v11, v6}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    :try_start_1cd
    new-instance v6, Ljava/io/File;

    .line 463
    .line 464
    invoke-direct {v6, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v6}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    sget-object v6, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 472
    .line 473
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 474
    .line 475
    .line 476
    move-result-object v6

    .line 477
    invoke-static {v0, v6}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    const/4 v6, 0x1

    .line 482
    xor-int/2addr v0, v6

    .line 483
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 484
    .line 485
    .line 486
    move-result-object v0
    :try_end_1e6
    .catchall {:try_start_1cd .. :try_end_1e6} :catchall_1e7

    .line 487
    goto :goto_1ec

    .line 488
    :catchall_1e7
    move-exception v0

    .line 489
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    :goto_1ec
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 494
    .line 495
    instance-of v10, v0, Lkotlin/Result$Failure;

    .line 496
    .line 497
    if-eqz v10, :cond_1f3

    .line 498
    .line 499
    move-object v0, v6

    .line 500
    :cond_1f3
    check-cast v0, Ljava/lang/Boolean;

    .line 501
    .line 502
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 503
    .line 504
    .line 505
    move-result v0

    .line 506
    if-eqz v0, :cond_20d

    .line 507
    .line 508
    new-instance v0, Lorg/json/JSONObject;

    .line 509
    .line 510
    invoke-direct {v0, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    const-string v1, "ACCESS_ALREADY_REQUESTED"

    .line 514
    .line 515
    move-object/from16 v6, v23

    .line 516
    .line 517
    invoke-virtual {v0, v6, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    return-object v0

    .line 526
    :cond_20d
    move-object/from16 v6, v23

    .line 527
    .line 528
    if-eqz v26, :cond_2cf

    .line 529
    .line 530
    :try_start_211
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$1:Ljava/io/File;

    .line 531
    .line 532
    iput-object v5, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$10:Lcom/xuannguyen/cmtoppo/MainViewModel$observeWorker$interruptedStatus$2;

    .line 533
    .line 534
    move-object/from16 v10, v20

    .line 535
    .line 536
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$11:Ljava/lang/String;

    .line 537
    .line 538
    move-object/from16 v12, v21

    .line 539
    .line 540
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$12:Ljava/lang/String;

    .line 541
    .line 542
    move-object/from16 v17, v1

    .line 543
    .line 544
    move-object/from16 v1, v22

    .line 545
    .line 546
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$13:Ljava/lang/String;

    .line 547
    .line 548
    move-object/from16 v22, v1

    .line 549
    .line 550
    move-object/from16 v1, v19

    .line 551
    .line 552
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$14:Ljava/lang/String;

    .line 553
    .line 554
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$15:Ljava/lang/String;

    .line 555
    .line 556
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$16:Ljava/io/File;

    .line 557
    .line 558
    iput-boolean v13, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$0:Z

    .line 559
    .line 560
    iput v11, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->I$0:I

    .line 561
    .line 562
    iput-boolean v14, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$1:Z

    .line 563
    .line 564
    iput-boolean v15, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$2:Z

    .line 565
    .line 566
    iput-wide v7, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->J$0:J

    .line 567
    .line 568
    move-object/from16 v19, v1

    .line 569
    .line 570
    const/4 v1, 0x2

    .line 571
    iput v1, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->label:I
    :try_end_23c
    .catch Ljava/lang/Exception; {:try_start_211 .. :try_end_23c} :catch_2cb

    .line 572
    .line 573
    move-object/from16 p1, v4

    .line 574
    .line 575
    move-object/from16 v4, v25

    .line 576
    .line 577
    move-object/from16 v1, v26

    .line 578
    .line 579
    :try_start_242
    invoke-virtual {v4, v1, v2}, Lcom/xuannguyen/cmtoppo/MainActivityKt$App$7$1;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v1
    :try_end_246
    .catch Ljava/lang/Exception; {:try_start_242 .. :try_end_246} :catch_2c5

    .line 583
    if-ne v1, v3, :cond_24a

    .line 584
    .line 585
    goto/16 :goto_2c3

    .line 586
    .line 587
    :cond_24a
    move-object/from16 v4, p1

    .line 588
    .line 589
    move-object/from16 p1, v1

    .line 590
    .line 591
    move-object/from16 v23, v6

    .line 592
    .line 593
    move-object v6, v9

    .line 594
    move v1, v13

    .line 595
    move-object/from16 v0, v17

    .line 596
    .line 597
    move-object/from16 v9, v19

    .line 598
    .line 599
    move-wide/from16 v17, v7

    .line 600
    .line 601
    move v13, v11

    .line 602
    move-object v11, v12

    .line 603
    move-object/from16 v12, v22

    .line 604
    .line 605
    :goto_25c
    :try_start_25c
    move-object/from16 v7, p1

    .line 606
    .line 607
    check-cast v7, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 608
    .line 609
    invoke-interface {v7}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->rootAvailable()Z

    .line 610
    .line 611
    .line 612
    move-result v8

    .line 613
    if-nez v8, :cond_287

    .line 614
    .line 615
    new-instance v8, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;

    .line 616
    .line 617
    move-object/from16 p1, v9

    .line 618
    .line 619
    const/4 v9, 0x1

    .line 620
    invoke-direct {v8, v9}, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;-><init>(B)V

    .line 621
    .line 622
    .line 623
    iput-object v7, v8, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;->f$0:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 624
    .line 625
    iput-object v0, v8, Lcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;->f$1:Ljava/io/File;

    .line 626
    .line 627
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 628
    .line 629
    .line 630
    invoke-static {v0, v13, v8}, Landroidx/tracing/Trace;->requestAccessOnce(Ljava/io/File;ILcom/xuannguyen/cmtoppo/MainViewModel$probeRoot$3$3$$ExternalSyntheticLambda3;)Z

    .line 631
    .line 632
    .line 633
    move-result v8

    .line 634
    if-eqz v8, :cond_27c

    .line 635
    .line 636
    goto :goto_289

    .line 637
    :cond_27c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 638
    .line 639
    move-object/from16 v1, v24

    .line 640
    .line 641
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 642
    .line 643
    .line 644
    throw v0

    .line 645
    :catch_284
    move-exception v0

    .line 646
    move-object v2, v4

    .line 647
    goto :goto_2dd

    .line 648
    :cond_287
    move-object/from16 p1, v9

    .line 649
    .line 650
    :goto_289
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v8

    .line 654
    move-object/from16 v9, p1

    .line 655
    .line 656
    move-object/from16 v19, v5

    .line 657
    .line 658
    move-object/from16 v20, v6

    .line 659
    .line 660
    move-wide/from16 v5, v17

    .line 661
    .line 662
    invoke-interface/range {v7 .. v12}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->readInterruptedWrite(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v8

    .line 666
    const/4 v9, 0x0

    .line 667
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$1:Ljava/io/File;

    .line 668
    .line 669
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$10:Lcom/xuannguyen/cmtoppo/MainViewModel$observeWorker$interruptedStatus$2;

    .line 670
    .line 671
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$11:Ljava/lang/String;

    .line 672
    .line 673
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$12:Ljava/lang/String;

    .line 674
    .line 675
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$13:Ljava/lang/String;

    .line 676
    .line 677
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$14:Ljava/lang/String;

    .line 678
    .line 679
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$15:Ljava/lang/String;

    .line 680
    .line 681
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$16:Ljava/io/File;

    .line 682
    .line 683
    iput-object v8, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->L$18:Ljava/lang/String;

    .line 684
    .line 685
    iput-boolean v1, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$0:Z

    .line 686
    .line 687
    iput v13, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->I$0:I

    .line 688
    .line 689
    iput-boolean v14, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$1:Z

    .line 690
    .line 691
    iput-boolean v15, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->Z$2:Z

    .line 692
    .line 693
    iput-wide v5, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->J$0:J

    .line 694
    .line 695
    const/4 v1, 0x3

    .line 696
    iput v1, v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->label:I

    .line 697
    .line 698
    move-object/from16 v5, v19

    .line 699
    .line 700
    move-object/from16 v14, v20

    .line 701
    .line 702
    invoke-static {v0, v5, v14, v7, v2}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->probeInterruptedWriteIfEligible$finishInspection(Ljava/io/File;Lkotlin/jvm/functions/Function3;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/IShellBridge;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v0
    :try_end_2c1
    .catch Ljava/lang/Exception; {:try_start_25c .. :try_end_2c1} :catch_284

    .line 706
    if-ne v0, v3, :cond_2c4

    .line 707
    .line 708
    :goto_2c3
    return-object v3

    .line 709
    :cond_2c4
    return-object v8

    .line 710
    :catch_2c5
    move-exception v0

    .line 711
    :goto_2c6
    move-object/from16 v23, v6

    .line 712
    .line 713
    :goto_2c8
    move-object/from16 v2, p1

    .line 714
    .line 715
    goto :goto_2dd

    .line 716
    :catch_2cb
    move-exception v0

    .line 717
    move-object/from16 p1, v4

    .line 718
    .line 719
    goto :goto_2c6

    .line 720
    :cond_2cf
    move-object/from16 p1, v4

    .line 721
    .line 722
    move-object/from16 v23, v6

    .line 723
    .line 724
    :try_start_2d3
    const-string v0, "Required value was null."

    .line 725
    .line 726
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 727
    .line 728
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 729
    .line 730
    .line 731
    throw v1
    :try_end_2db
    .catch Ljava/lang/Exception; {:try_start_2d3 .. :try_end_2db} :catch_2db

    .line 732
    :catch_2db
    move-exception v0

    .line 733
    goto :goto_2c8

    .line 734
    :goto_2dd
    new-instance v1, Lorg/json/JSONObject;

    .line 735
    .line 736
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 737
    .line 738
    .line 739
    const-string v2, "ACCESS_RESTORE_STOPPED"

    .line 740
    .line 741
    move-object/from16 v6, v23

    .line 742
    .line 743
    invoke-virtual {v1, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 744
    .line 745
    .line 746
    move-result-object v1

    .line 747
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 748
    .line 749
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v0

    .line 753
    if-nez v0, :cond_2f4

    .line 754
    .line 755
    const-string v0, ""

    .line 756
    .line 757
    :cond_2f4
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v0

    .line 761
    const/16 v2, 0x4b0

    .line 762
    .line 763
    invoke-static {v2, v0}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v0

    .line 767
    const-string v2, "detail"

    .line 768
    .line 769
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    return-object v0

    .line 778
    :cond_309
    move-object/from16 v1, v24

    .line 779
    .line 780
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    const/16 v16, 0x0

    .line 784
    .line 785
    return-object v16

    .line 786
    :goto_311
    return-object p1

    .line 787
    :goto_312
    return-object v16
.end method

###### Class com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.BridgeObserverPhaseClassification (com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$BridgeObserverPhaseClassification)
.class public final Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public bootDiagnosticPlan:Ljava/lang/String;

.field public effectiveBridgePhase:Ljava/lang/String;

.field public isBootCheck:Z

.field public isInspectingInterruptedWrite:Z

.field public isRestoringLegacyWorker:Z

.field public wirePhase:Ljava/lang/String;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 4

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_41

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;

    .line 5
    .line 6
    if-nez v0, :cond_8

    .line 7
    .line 8
    goto :goto_3f

    .line 9
    :cond_8
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isInspectingInterruptedWrite:Z

    .line 12
    .line 13
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isInspectingInterruptedWrite:Z

    .line 14
    .line 15
    if-eq v0, v1, :cond_11

    .line 16
    .line 17
    goto :goto_3f

    .line 18
    :cond_11
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isRestoringLegacyWorker:Z

    .line 19
    .line 20
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isRestoringLegacyWorker:Z

    .line 21
    .line 22
    if-eq v0, v1, :cond_18

    .line 23
    .line 24
    goto :goto_3f

    .line 25
    :cond_18
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isBootCheck:Z

    .line 26
    .line 27
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isBootCheck:Z

    .line 28
    .line 29
    if-eq v0, v1, :cond_1f

    .line 30
    .line 31
    goto :goto_3f

    .line 32
    :cond_1f
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->wirePhase:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->wirePhase:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2a

    .line 41
    .line 42
    goto :goto_3f

    .line 43
    :cond_2a
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->effectiveBridgePhase:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->effectiveBridgePhase:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_35

    .line 52
    .line 53
    goto :goto_3f

    .line 54
    :cond_35
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->bootDiagnosticPlan:Ljava/lang/String;

    .line 55
    .line 56
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->bootDiagnosticPlan:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-nez p0, :cond_41

    .line 63
    .line 64
    :goto_3f
    const/4 p0, 0x0

    .line 65
    return p0

    .line 66
    :cond_41
    :goto_41
    const/4 p0, 0x1

    .line 67
    return p0
.end method

.method public final hashCode()I
    .registers 4

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isInspectingInterruptedWrite:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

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
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isRestoringLegacyWorker:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isBootCheck:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IIZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->wirePhase:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->effectiveBridgePhase:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->bootDiagnosticPlan:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    add-int/2addr p0, v0

    .line 41
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 8

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isInspectingInterruptedWrite:Z

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isRestoringLegacyWorker:Z

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->isBootCheck:Z

    .line 6
    .line 7
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->wirePhase:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->effectiveBridgePhase:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;->bootDiagnosticPlan:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v5, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v6, "BridgeObserverPhaseClassification(isInspectingInterruptedWrite="

    .line 16
    .line 17
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, ", isRestoringLegacyWorker="

    .line 24
    .line 25
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, ", isBootCheck="

    .line 32
    .line 33
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, ", wirePhase="

    .line 37
    .line 38
    const-string v1, ", effectiveBridgePhase="

    .line 39
    .line 40
    invoke-static {v5, v2, v0, v3, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v0, ", bootDiagnosticPlan="

    .line 47
    .line 48
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p0, ")"

    .line 55
    .line 56
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.BridgeObserverVerifyRequest (com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$BridgeObserverVerifyRequest)
.class public final Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final classification:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;

.field public final deployedJob:Ljava/lang/String;

.field public final deviceBinding:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

.field public final existingRootReady:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

.field public final helperBytes:[B

.field public final inspectableAccess:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;

.field public final nowEpochSeconds:J

.field public final payloadHash:Ljava/lang/String;

.field public final privateJob:Ljava/io/File;

.field public final readBootCount:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

.field public final readBootSlotSuffix:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

.field public final readWorkerStatusJson:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda8;

.field public final retainedLeasePrefix:Lcom/xuannguyen/cmtoppo/core/ShellBridge$deploy$promotedObserver$7;

.field public final rootAttemptPending:Z

.field public final runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

.field public final sessionHash:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;ZLcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda3;Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda8;Lcom/xuannguyen/cmtoppo/core/ShellBridge$deploy$promotedObserver$7;Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;)V
    .registers 21

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    .line 2
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->classification:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverPhaseClassification;

    .line 5
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->privateJob:Ljava/io/File;

    .line 6
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 7
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->sessionHash:Ljava/lang/String;

    .line 8
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->helperBytes:[B

    .line 9
    iput-object p6, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->payloadHash:Ljava/lang/String;

    .line 10
    iput-object p7, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->deployedJob:Ljava/lang/String;

    .line 11
    iput-boolean p8, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->rootAttemptPending:Z

    .line 12
    iput-object p9, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->existingRootReady:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

    .line 13
    iput-object p10, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->deviceBinding:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

    move-object/from16 p1, p12

    .line 14
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->readBootCount:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

    move-object/from16 p1, p13

    .line 15
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->readBootSlotSuffix:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda3;

    move-object/from16 p1, p14

    .line 16
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->readWorkerStatusJson:Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda8;

    move-object/from16 p1, p15

    .line 17
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->retainedLeasePrefix:Lcom/xuannguyen/cmtoppo/core/ShellBridge$deploy$promotedObserver$7;

    move-object/from16 p1, p16

    .line 18
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->inspectableAccess:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;

    .line 19
    iput-wide v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$BridgeObserverVerifyRequest;->nowEpochSeconds:J

    return-void
.end method

###### Class com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.InterruptedObserverHandle (com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$InterruptedObserverHandle)
.class public final Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public operation:Ljava/lang/String;

.field public path:Ljava/lang/String;

.field public plan:Ljava/lang/String;

.field public runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

.field public slot:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->RELEASE_LABEL:Lkotlin/text/Regex;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 5

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_3e

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_9

    .line 8
    .line 9
    goto :goto_3d

    .line 10
    :cond_9
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->path:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->path:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_16

    .line 21
    .line 22
    goto :goto_3d

    .line 23
    :cond_16
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 24
    .line 25
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 26
    .line 27
    if-eq v0, v2, :cond_1d

    .line 28
    .line 29
    return v1

    .line 30
    :cond_1d
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->plan:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->plan:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_28

    .line 39
    .line 40
    goto :goto_3d

    .line 41
    :cond_28
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->slot:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->slot:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_33

    .line 50
    .line 51
    goto :goto_3d

    .line 52
    :cond_33
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->operation:Ljava/lang/String;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->operation:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-nez p0, :cond_3e

    .line 61
    .line 62
    :goto_3d
    return v1

    .line 63
    :cond_3e
    :goto_3e
    const/4 p0, 0x1

    .line 64
    return p0
.end method

.method public final hashCode()I
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->path:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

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
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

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
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->plan:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v2, v1, v0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->slot:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->operation:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    add-int/2addr p0, v0

    .line 37
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 7

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->path:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->plan:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->slot:Ljava/lang/String;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedObserverHandle;->operation:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v4, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v5, "InterruptedObserverHandle(path="

    .line 14
    .line 15
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ", runtime="

    .line 22
    .line 23
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, ", plan="

    .line 30
    .line 31
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, ", slot="

    .line 35
    .line 36
    const-string v1, ", operation="

    .line 37
    .line 38
    invoke-static {v4, v2, v0, v3, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, ")"

    .line 42
    .line 43
    invoke-static {v4, p0, v0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.InterruptedWriteProbeRequest (com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$InterruptedWriteProbeRequest)
.class public final Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public access:Lcom/xuannguyen/cmtoppo/service/Access;

.field public acknowledgeCheckRootToken:Lcom/xuannguyen/cmtoppo/MainViewModel$observeWorker$interruptedStatus$2;

.field public bootCompleted:Z

.field public bootCount:I

.field public bootStateAllowed:Z

.field public bootWaitSeconds:J

.field public bootstrapHash:Ljava/lang/String;

.field public currentSlot:Ljava/lang/String;

.field public deployCheckRoot:Lcom/xuannguyen/cmtoppo/MainActivityKt$App$7$1;

.field public inspectRestart:Z

.field public job:Ljava/io/File;

.field public ordinaryStatusJson:Ljava/lang/String;

.field public retainedPlanHash:Ljava/lang/String;

.field public runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

.field public service:Lcom/xuannguyen/cmtoppo/core/IShellBridge;

###### Class com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.PreservationPlanNotice (com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$PreservationPlanNotice)
.class public final Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public logTrimmedBody:Ljava/lang/String;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_4

    .line 3
    .line 4
    return v0

    .line 5
    :cond_4
    instance-of v1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_a

    .line 9
    .line 10
    return v2

    .line 11
    :cond_a
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;->logTrimmedBody:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;->logTrimmedBody:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_17

    .line 22
    .line 23
    return v2

    .line 24
    :cond_17
    return v0
.end method

.method public final hashCode()I
    .registers 1

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;->logTrimmedBody:Ljava/lang/String;

    .line 2
    .line 3
    if-nez p0, :cond_6

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 3

    .line 1
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$PreservationPlanNotice;->logTrimmedBody:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "PreservationPlanNotice(logTrimmedBody="

    .line 4
    .line 5
    const-string v1, ")"

    .line 6
    .line 7
    invoke-static {v0, p0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy.AnonymousClass1 (com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1)
.class public final Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public I$0:I

.field public J$0:J

.field public L$1:Ljava/io/File;

.field public L$10:Lcom/xuannguyen/cmtoppo/MainViewModel$observeWorker$interruptedStatus$2;

.field public L$11:Ljava/lang/String;

.field public L$12:Ljava/lang/String;

.field public L$13:Ljava/lang/String;

.field public L$14:Ljava/lang/String;

.field public L$15:Ljava/lang/String;

.field public L$16:Ljava/io/File;

.field public L$18:Ljava/lang/String;

.field public Z$0:Z

.field public Z$1:Z

.field public Z$2:Z

.field public label:I

.field public synthetic result:Ljava/lang/Object;

.field public final synthetic this$0:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->this$0:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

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
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$probeInterruptedWriteIfEligible$1;->this$0:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->probeInterruptedWriteIfEligible(Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy$InterruptedWriteProbeRequest;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
