###### Class com.xuannguyen.cmtoppo.DeviceKt (com.xuannguyen.cmtoppo.DeviceKt)
.class public abstract Lcom/xuannguyen/cmtoppo/DeviceKt;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final PARTITION_DATE_REGEX:Lkotlin/text/Regex;

.field public static final VIVO_W20_VERSION_REGEX:Lkotlin/text/Regex;

.field public static volatile cachedSuperBytes:Ljava/lang/Long;


# direct methods
.method static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Lkotlin/text/Regex;

    .line 2
    .line 3
    const-string v1, "ro\\.([a-z0-9_]+)\\.build\\.date\\.utc"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/xuannguyen/cmtoppo/DeviceKt;->PARTITION_DATE_REGEX:Lkotlin/text/Regex;

    .line 9
    .line 10
    new-instance v0, Lkotlin/text/Regex;

    .line 11
    .line 12
    const-string v1, "^PD[A-Z0-9]+_EX_[A-Z]_\\d+\\.\\d+\\.\\d+\\.\\d+\\.W20(?:\\.[A-Za-z0-9_]+)*$"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/xuannguyen/cmtoppo/DeviceKt;->VIVO_W20_VERSION_REGEX:Lkotlin/text/Regex;

    .line 18
    .line 19
    return-void
.end method

.method public static final allowUnlockedBoot(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z
    .registers 10

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->GETPROP_LINE_REGEX:Lkotlin/text/Regex;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iget-object v4, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->sourceVersion:Ljava/lang/String;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v4, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->identities:Ljava/util/Map;

    .line 28
    .line 29
    invoke-interface {v5, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    if-nez v0, :cond_26

    .line 37
    .line 38
    goto :goto_54

    .line 39
    :cond_26
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->unlockedSimLockTargetPrefix:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->unlockedSimLockSourcePrefix:Ljava/lang/String;

    .line 42
    .line 43
    iget-boolean v8, v0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->allowUnlockedBootAlways:Z

    .line 44
    .line 45
    if-eqz v8, :cond_2f

    .line 46
    .line 47
    goto :goto_55

    .line 48
    :cond_2f
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/GeneratedDeviceIdentity;->allowUnlockedBootOemOrSuperSync:Z

    .line 49
    .line 50
    if-nez v0, :cond_34

    .line 51
    .line 52
    goto :goto_54

    .line 53
    :cond_34
    if-nez v1, :cond_55

    .line 54
    .line 55
    if-eqz v2, :cond_39

    .line 56
    .line 57
    goto :goto_55

    .line 58
    :cond_39
    if-eqz v3, :cond_54

    .line 59
    .line 60
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-lez v0, :cond_54

    .line 65
    .line 66
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-lez v0, :cond_54

    .line 71
    .line 72
    invoke-static {v4, v7, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_54

    .line 77
    .line 78
    invoke-static {p0, v6, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-eqz p0, :cond_54

    .line 83
    .line 84
    goto :goto_55

    .line 85
    :cond_54
    :goto_54
    return v5

    .line 86
    :cond_55
    :goto_55
    const/4 p0, 0x1

    .line 87
    return p0
.end method

.method public static final batteryLevel(Landroid/content/Context;)I
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-class v0, Landroid/os/BatteryManager;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroid/os/BatteryManager;

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    invoke-virtual {p0, v0}, Landroid/os/BatteryManager;->getIntProperty(I)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static final bootStateAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z
    .registers 10

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->pageSize:J

    .line 5
    .line 6
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vbmetaDeviceState:Ljava/lang/String;

    .line 7
    .line 8
    iget-boolean v3, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->unlocked:Z

    .line 9
    .line 10
    iget-boolean v4, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->green:Z

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->locked:Z

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x1

    .line 23
    if-eqz v5, :cond_35

    .line 24
    .line 25
    if-eqz p0, :cond_34

    .line 26
    .line 27
    if-eqz v4, :cond_34

    .line 28
    .line 29
    if-nez v3, :cond_34

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_25

    .line 36
    .line 37
    goto :goto_2d

    .line 38
    :cond_25
    const-string p0, "locked"

    .line 39
    .line 40
    invoke-static {v2, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_34

    .line 45
    .line 46
    :goto_2d
    invoke-static {v0, v1, p1}, Lcom/xuannguyen/cmtoppo/DeviceKt;->kernelPageSizeAllowed(JLcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_34

    .line 51
    .line 52
    return v7

    .line 53
    :cond_34
    return v6

    .line 54
    :cond_35
    if-eqz p0, :cond_39

    .line 55
    .line 56
    if-nez v4, :cond_41

    .line 57
    .line 58
    :cond_39
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/DeviceKt;->allowUnlockedBoot(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_48

    .line 63
    .line 64
    if-eqz v3, :cond_48

    .line 65
    .line 66
    :cond_41
    invoke-static {v0, v1, p1}, Lcom/xuannguyen/cmtoppo/DeviceKt;->kernelPageSizeAllowed(JLcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_48

    .line 71
    .line 72
    return v7

    .line 73
    :cond_48
    return v6
.end method

.method public static final completionBoot(Lcom/xuannguyen/cmtoppo/DeviceInfo;ZLjava/lang/String;Ljava/lang/String;ZZZ)Lcom/xuannguyen/cmtoppo/CompletionBoot;
    .registers 10

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    if-nez p1, :cond_10

    .line 13
    .line 14
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->AwaitingReboot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_10
    const-string p1, "A"

    .line 18
    .line 19
    const-string v1, "B"

    .line 20
    .line 21
    filled-new-array {p1, v1}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_70

    .line 34
    .line 35
    filled-new-array {p1, v1}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_31

    .line 48
    .line 49
    goto :goto_70

    .line 50
    :cond_31
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_3f

    .line 55
    .line 56
    if-eqz p4, :cond_3c

    .line 57
    .line 58
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_3c
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->AwaitingReboot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_3f
    invoke-static {p3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_6d

    .line 69
    .line 70
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_6d

    .line 77
    .line 78
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->locked:Z

    .line 79
    .line 80
    if-eqz p1, :cond_55

    .line 81
    .line 82
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->green:Z

    .line 83
    .line 84
    if-nez p1, :cond_5c

    .line 85
    .line 86
    :cond_55
    if-eqz p5, :cond_6d

    .line 87
    .line 88
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->unlocked:Z

    .line 89
    .line 90
    if-nez p1, :cond_5c

    .line 91
    .line 92
    goto :goto_6d

    .line 93
    :cond_5c
    if-eqz p6, :cond_63

    .line 94
    .line 95
    if-nez p4, :cond_63

    .line 96
    .line 97
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->AwaitingReboot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 98
    .line 99
    return-object p0

    .line 100
    :cond_63
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 101
    .line 102
    if-nez p0, :cond_6a

    .line 103
    .line 104
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->StartingTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 105
    .line 106
    return-object p0

    .line 107
    :cond_6a
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->BootedTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 108
    .line 109
    return-object p0

    .line 110
    :cond_6d
    :goto_6d
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_70
    :goto_70
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 114
    .line 115
    return-object p0
.end method

.method public static final varargs deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_2
    const/4 v2, 0x0

    .line 4
    if-ge v1, v0, :cond_1b

    .line 5
    .line 6
    aget-object v3, p1, v1

    .line 7
    .line 8
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    check-cast v3, Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v3, :cond_16

    .line 15
    .line 16
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_16

    .line 21
    .line 22
    move-object v2, v3

    .line 23
    :cond_16
    if-nez v2, :cond_1b

    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_1b
    if-nez v2, :cond_20

    .line 29
    .line 30
    const-string p0, ""

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_20
    return-object v2
.end method

.method public static final fastInitialDeviceInfo()Lcom/xuannguyen/cmtoppo/DeviceInfo;
    .registers 50

    .line 1
    :try_start_0
    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_0 .. :try_end_2} :catchall_3

    .line 2
    .line 3
    goto :goto_8

    .line 4
    :catchall_3
    move-exception v0

    .line 5
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_8
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    if-eqz v1, :cond_f

    .line 14
    .line 15
    move-object v0, v2

    .line 16
    :cond_f
    move-object v10, v0

    .line 17
    check-cast v10, Ljava/lang/String;

    .line 18
    .line 19
    :try_start_12
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;
    :try_end_14
    .catchall {:try_start_12 .. :try_end_14} :catchall_15

    .line 20
    .line 21
    goto :goto_1a

    .line 22
    :catchall_15
    move-exception v0

    .line 23
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_1a
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 28
    .line 29
    if-eqz v1, :cond_1f

    .line 30
    .line 31
    move-object v0, v2

    .line 32
    :cond_1f
    move-object v4, v0

    .line 33
    check-cast v4, Ljava/lang/String;

    .line 34
    .line 35
    :try_start_22
    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;
    :try_end_24
    .catchall {:try_start_22 .. :try_end_24} :catchall_25

    .line 36
    .line 37
    goto :goto_2a

    .line 38
    :catchall_25
    move-exception v0

    .line 39
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_2a
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 44
    .line 45
    if-eqz v1, :cond_2f

    .line 46
    .line 47
    move-object v0, v2

    .line 48
    :cond_2f
    check-cast v0, Ljava/lang/String;

    .line 49
    .line 50
    const-string v1, "vivo"

    .line 51
    .line 52
    invoke-static {v0, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_48

    .line 57
    .line 58
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    const-string v0, "vivo/"

    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    invoke-static {v10, v0, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_46

    .line 69
    .line 70
    goto :goto_48

    .line 71
    :cond_46
    const-string v1, "oplus"

    .line 72
    .line 73
    :cond_48
    :goto_48
    move-object/from16 v27, v1

    .line 74
    .line 75
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->chinaProducts:Ljava/util/List;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    if-eqz v0, :cond_56

    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_56

    .line 85
    .line 86
    goto :goto_73

    .line 87
    :cond_56
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    :cond_5a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_73

    .line 96
    .line 97
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-static {v10, v3, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-eqz v3, :cond_5a

    .line 111
    .line 112
    const-string v0, "CN"

    .line 113
    .line 114
    move-object v8, v0

    .line 115
    goto :goto_74

    .line 116
    :cond_73
    :goto_73
    move-object v8, v2

    .line 117
    :goto_74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    :try_start_77
    sget-object v0, Landroid/os/Build;->DISPLAY:Ljava/lang/String;
    :try_end_79
    .catchall {:try_start_77 .. :try_end_79} :catchall_7a

    .line 121
    .line 122
    goto :goto_7f

    .line 123
    :catchall_7a
    move-exception v0

    .line 124
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    :goto_7f
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 129
    .line 130
    if-eqz v3, :cond_84

    .line 131
    .line 132
    move-object v0, v2

    .line 133
    :cond_84
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    move-object v6, v0

    .line 137
    check-cast v6, Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readKernelRelease()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    :try_start_91
    sget v0, Landroid/system/OsConstants;->_SC_PAGESIZE:I

    .line 147
    .line 148
    invoke-static {v0}, Landroid/system/Os;->sysconf(I)J

    .line 149
    .line 150
    .line 151
    move-result-wide v11

    .line 152
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 153
    .line 154
    .line 155
    move-result-object v0
    :try_end_9b
    .catchall {:try_start_91 .. :try_end_9b} :catchall_9c

    .line 156
    goto :goto_a1

    .line 157
    :catchall_9c
    move-exception v0

    .line 158
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    :goto_a1
    const-wide/16 v11, 0x0

    .line 163
    .line 164
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    instance-of v5, v0, Lkotlin/Result$Failure;

    .line 169
    .line 170
    if-eqz v5, :cond_ac

    .line 171
    .line 172
    move-object v0, v3

    .line 173
    :cond_ac
    check-cast v0, Ljava/lang/Number;

    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 176
    .line 177
    .line 178
    move-result-wide v18

    .line 179
    :try_start_b2
    sget-object v0, Landroid/os/Build$VERSION;->SECURITY_PATCH:Ljava/lang/String;
    :try_end_b4
    .catchall {:try_start_b2 .. :try_end_b4} :catchall_b5

    .line 180
    .line 181
    goto :goto_ba

    .line 182
    :catchall_b5
    move-exception v0

    .line 183
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    :goto_ba
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 188
    .line 189
    if-eqz v3, :cond_bf

    .line 190
    .line 191
    move-object v0, v2

    .line 192
    :cond_bf
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    move-object/from16 v21, v0

    .line 196
    .line 197
    check-cast v21, Ljava/lang/String;

    .line 198
    .line 199
    :try_start_c6
    sget-object v0, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;
    :try_end_c8
    .catchall {:try_start_c6 .. :try_end_c8} :catchall_c9

    .line 200
    .line 201
    goto :goto_ce

    .line 202
    :catchall_c9
    move-exception v0

    .line 203
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    :goto_ce
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 208
    .line 209
    if-eqz v3, :cond_d3

    .line 210
    .line 211
    goto :goto_d4

    .line 212
    :cond_d3
    move-object v2, v0

    .line 213
    :goto_d4
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 214
    .line 215
    .line 216
    move-object/from16 v24, v2

    .line 217
    .line 218
    check-cast v24, Ljava/lang/String;

    .line 219
    .line 220
    :try_start_db
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 221
    .line 222
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v0
    :try_end_e1
    .catchall {:try_start_db .. :try_end_e1} :catchall_e2

    .line 226
    goto :goto_e7

    .line 227
    :catchall_e2
    move-exception v0

    .line 228
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    :goto_e7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 237
    .line 238
    if-eqz v2, :cond_f0

    .line 239
    .line 240
    move-object v0, v1

    .line 241
    :cond_f0
    check-cast v0, Ljava/lang/Number;

    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 244
    .line 245
    .line 246
    move-result v34

    .line 247
    new-instance v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 248
    .line 249
    const-string v5, ""

    .line 250
    .line 251
    const-string v9, ""

    .line 252
    .line 253
    const/4 v11, 0x0

    .line 254
    const/4 v12, 0x0

    .line 255
    const/4 v13, 0x0

    .line 256
    const/4 v14, 0x0

    .line 257
    const/4 v15, 0x0

    .line 258
    const/16 v16, 0x0

    .line 259
    .line 260
    const/16 v20, 0x0

    .line 261
    .line 262
    const/16 v22, 0x0

    .line 263
    .line 264
    const/16 v23, 0x0

    .line 265
    .line 266
    const/16 v25, 0x0

    .line 267
    .line 268
    const/16 v26, 0x0

    .line 269
    .line 270
    const/16 v29, 0x0

    .line 271
    .line 272
    const/16 v30, 0x0

    .line 273
    .line 274
    const/16 v31, 0x0

    .line 275
    .line 276
    const/16 v32, 0x0

    .line 277
    .line 278
    const/16 v33, 0x0

    .line 279
    .line 280
    const/16 v35, 0x0

    .line 281
    .line 282
    const/16 v36, 0x0

    .line 283
    .line 284
    const/16 v37, 0x0

    .line 285
    .line 286
    const/16 v38, 0x0

    .line 287
    .line 288
    const/16 v39, 0x0

    .line 289
    .line 290
    const/16 v40, 0x0

    .line 291
    .line 292
    const/16 v41, 0x0

    .line 293
    .line 294
    const/16 v42, 0x0

    .line 295
    .line 296
    const/16 v43, 0x0

    .line 297
    .line 298
    const/16 v44, 0x0

    .line 299
    .line 300
    const/16 v45, 0x0

    .line 301
    .line 302
    const/16 v46, 0x0

    .line 303
    .line 304
    const/16 v47, 0x0

    .line 305
    .line 306
    const v48, -0x20c96080

    .line 307
    .line 308
    .line 309
    const/16 v49, 0xfff

    .line 310
    .line 311
    move-object/from16 v17, v4

    .line 312
    .line 313
    move-object/from16 v28, v4

    .line 314
    .line 315
    invoke-direct/range {v3 .. v49}, Lcom/xuannguyen/cmtoppo/DeviceInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZII)V

    .line 316
    .line 317
    .line 318
    return-object v3
.end method

.method public static final freeBytes(Landroid/content/Context;)J
    .registers 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/StatFs;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/os/StatFs;->getAvailableBytes()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    return-wide v0
.end method

.method public static final hasValidBasebandVersion(Ljava/lang/String;)Z
    .registers 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v1, v0, [C

    .line 6
    .line 7
    const/16 v2, 0x2c

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    aput-char v2, v1, v3

    .line 11
    .line 12
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_16

    .line 21
    .line 22
    goto :goto_3d

    .line 23
    :cond_16
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :cond_1a
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_3d

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-lez v2, :cond_1a

    .line 52
    .line 53
    const-string v2, "unknown"

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_1a

    .line 60
    .line 61
    return v0

    .line 62
    :cond_3d
    :goto_3d
    return v3
.end method

.method public static final kernelPageSizeAllowed(JLcom/xuannguyen/cmtoppo/core/RomProfile;)Z
    .registers 7

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p2, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const-string v0, "v2_x9u_glo16_full17_keep"

    .line 10
    .line 11
    const-string v1, "v2_x9u_glo600_full17_keep"

    .line 12
    .line 13
    const-string v2, "v2_x9u_sim_glo17"

    .line 14
    .line 15
    const-string v3, "v2_x9u_glo600_sim_glo17"

    .line 16
    .line 17
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_27

    .line 30
    .line 31
    const-wide/16 v0, 0x1000

    .line 32
    .line 33
    cmp-long p0, p0, v0

    .line 34
    .line 35
    if-nez p0, :cond_25

    .line 36
    .line 37
    goto :goto_27

    .line 38
    :cond_25
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_27
    :goto_27
    const/4 p0, 0x1

    .line 41
    return p0
.end method

.method public static final minimumBattery(Ljava/lang/String;)I
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->entries:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/ProfileRegistration;

    .line 11
    .line 12
    if-eqz p0, :cond_10

    .line 13
    .line 14
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/ProfileRegistration;->flow:Ljava/lang/String;

    .line 15
    .line 16
    goto :goto_11

    .line 17
    :cond_10
    const/4 p0, 0x0

    .line 18
    :goto_11
    const-string v0, "sim_sms"

    .line 19
    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1c

    .line 25
    .line 26
    const/16 p0, 0xa

    .line 27
    .line 28
    return p0

    .line 29
    :cond_1c
    const/16 p0, 0x14

    .line 30
    .line 31
    return p0
.end method

.method public static final parseGetprop(Ljava/lang/String;)Ljava/util/LinkedHashMap;
    .registers 5

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->GETPROP_LINE_REGEX:Lkotlin/text/Regex;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 8
    .line 9
    const/16 v1, 0x1a

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;-><init>(B)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/sequences/SequencesKt;->mapNotNull(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/FilteringSequence;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lkotlin/sequences/FilteringSequence;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :goto_1a
    move-object v1, p0

    .line 28
    check-cast v1, Lkotlin/sequences/FilteringSequence$iterator$1;

    .line 29
    .line 30
    invoke-virtual {v1}, Lkotlin/sequences/FilteringSequence$iterator$1;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_43

    .line 35
    .line 36
    invoke-virtual {v1}, Lkotlin/sequences/FilteringSequence$iterator$1;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lkotlin/text/MatcherMatchResult;

    .line 41
    .line 42
    invoke-virtual {v1}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const/4 v3, 0x1

    .line 47
    check-cast v2, Lkotlin/collections/ReversedListReadOnly;

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const/4 v3, 0x2

    .line 58
    check-cast v1, Lkotlin/collections/ReversedListReadOnly;

    .line 59
    .line 60
    invoke-virtual {v1, v3}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    goto :goto_1a

    .line 68
    :cond_43
    return-object v0
.end method

.method public static final parseVivoRfApSmart5gDisabledSetting(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;
    .registers 5

    .line 1
    const-string v0, "null"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p0, :cond_1c

    .line 5
    .line 6
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_1c

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-lez v2, :cond_1c

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1c

    .line 27
    .line 28
    goto :goto_1d

    .line 29
    :cond_1c
    move-object p0, v1

    .line 30
    :goto_1d
    if-eqz p1, :cond_36

    .line 31
    .line 32
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_36

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-lez v2, :cond_36

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_36

    .line 53
    .line 54
    goto :goto_37

    .line 55
    :cond_36
    move-object p1, v1

    .line 56
    :goto_37
    if-nez p0, :cond_3d

    .line 57
    .line 58
    if-nez p1, :cond_3c

    .line 59
    .line 60
    goto :goto_83

    .line 61
    :cond_3c
    move-object p0, p1

    .line 62
    :cond_3d
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    const/16 v0, 0x30

    .line 76
    .line 77
    if-eq p1, v0, :cond_7b

    .line 78
    .line 79
    const/16 v0, 0x31

    .line 80
    .line 81
    if-eq p1, v0, :cond_6f

    .line 82
    .line 83
    const v0, 0x36758e

    .line 84
    .line 85
    .line 86
    if-eq p1, v0, :cond_66

    .line 87
    .line 88
    const v0, 0x5cb1923

    .line 89
    .line 90
    .line 91
    if-eq p1, v0, :cond_5d

    .line 92
    .line 93
    goto :goto_83

    .line 94
    :cond_5d
    const-string p1, "false"

    .line 95
    .line 96
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-nez p0, :cond_84

    .line 101
    .line 102
    goto :goto_83

    .line 103
    :cond_66
    const-string p1, "true"

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    if-nez p0, :cond_78

    .line 110
    .line 111
    goto :goto_83

    .line 112
    :cond_6f
    const-string p1, "1"

    .line 113
    .line 114
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-nez p0, :cond_78

    .line 119
    .line 120
    goto :goto_83

    .line 121
    :cond_78
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 122
    .line 123
    return-object p0

    .line 124
    :cond_7b
    const-string p1, "0"

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    if-nez p0, :cond_84

    .line 131
    .line 132
    :goto_83
    return-object v1

    .line 133
    :cond_84
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 134
    .line 135
    return-object p0
.end method

.method public static final probeVivoGnssTier1LiveReady(Landroid/content/Context;)Ljava/lang/Boolean;
    .registers 10

    .line 1
    const-string v0, "com.vivo.carrierlocation"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p0, :cond_6

    .line 5
    .line 6
    goto :goto_c

    .line 7
    :cond_6
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-nez v2, :cond_d

    .line 12
    .line 13
    :goto_c
    return-object v1

    .line 14
    :cond_d
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    :try_start_f
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const-string v6, "location_mode"

    .line 21
    .line 22
    invoke-static {v5, v6}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    const/4 v6, 0x3

    .line 27
    if-ne v5, v6, :cond_1e

    .line 28
    .line 29
    move v5, v4

    .line 30
    goto :goto_1f

    .line 31
    :cond_1e
    move v5, v3

    .line 32
    :goto_1f
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 33
    .line 34
    .line 35
    move-result-object v5
    :try_end_23
    .catchall {:try_start_f .. :try_end_23} :catchall_24

    .line 36
    goto :goto_29

    .line 37
    :catchall_24
    move-exception v5

    .line 38
    invoke-static {v5}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    :goto_29
    invoke-static {v5}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    if-nez v6, :cond_30

    .line 47
    .line 48
    goto :goto_58

    .line 49
    :cond_30
    :try_start_30
    const-class v5, Landroid/location/LocationManager;

    .line 50
    .line 51
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    check-cast v5, Landroid/location/LocationManager;

    .line 56
    .line 57
    if-eqz v5, :cond_41

    .line 58
    .line 59
    invoke-virtual {v5}, Landroid/location/LocationManager;->isLocationEnabled()Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-ne v5, v4, :cond_41

    .line 64
    .line 65
    goto :goto_45

    .line 66
    :cond_41
    move v4, v3

    .line 67
    goto :goto_45

    .line 68
    :catchall_43
    move-exception v4

    .line 69
    goto :goto_4a

    .line 70
    :goto_45
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 71
    .line 72
    .line 73
    move-result-object v4
    :try_end_49
    .catchall {:try_start_30 .. :try_end_49} :catchall_43

    .line 74
    goto :goto_4e

    .line 75
    :goto_4a
    invoke-static {v4}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    :goto_4e
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 80
    .line 81
    instance-of v6, v4, Lkotlin/Result$Failure;

    .line 82
    .line 83
    if-eqz v6, :cond_55

    .line 84
    .line 85
    move-object v4, v5

    .line 86
    :cond_55
    move-object v5, v4

    .line 87
    check-cast v5, Ljava/lang/Boolean;

    .line 88
    .line 89
    :goto_58
    check-cast v5, Ljava/lang/Boolean;

    .line 90
    .line 91
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_63

    .line 96
    .line 97
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 98
    .line 99
    return-object p0

    .line 100
    :cond_63
    :try_start_63
    invoke-virtual {v2, v0, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 101
    .line 102
    .line 103
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_68
    .catchall {:try_start_63 .. :try_end_68} :catchall_69

    .line 104
    .line 105
    goto :goto_6e

    .line 106
    :catchall_69
    move-exception v4

    .line 107
    invoke-static {v4}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    :goto_6e
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 112
    .line 113
    instance-of v6, v4, Lkotlin/Result$Failure;

    .line 114
    .line 115
    if-eqz v6, :cond_75

    .line 116
    .line 117
    move-object v4, v5

    .line 118
    :cond_75
    check-cast v4, Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-eqz v4, :cond_87

    .line 125
    .line 126
    const-string v6, "android.permission.ACCESS_FINE_LOCATION"

    .line 127
    .line 128
    invoke-virtual {v2, v6, v0}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-nez v0, :cond_86

    .line 133
    .line 134
    goto :goto_87

    .line 135
    :cond_86
    return-object v5

    .line 136
    :cond_87
    :goto_87
    :try_start_87
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    const-string v5, "assisted_gps_supl_host"

    .line 141
    .line 142
    invoke-static {v0, v5}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0
    :try_end_91
    .catchall {:try_start_87 .. :try_end_91} :catchall_92

    .line 146
    goto :goto_97

    .line 147
    :catchall_92
    move-exception v0

    .line 148
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    :goto_97
    instance-of v5, v0, Lkotlin/Result$Failure;

    .line 153
    .line 154
    if-eqz v5, :cond_9c

    .line 155
    .line 156
    move-object v0, v1

    .line 157
    :cond_9c
    check-cast v0, Ljava/lang/String;

    .line 158
    .line 159
    const-string v5, "supl.google.com"

    .line 160
    .line 161
    const-string v6, "null"

    .line 162
    .line 163
    if-eqz v0, :cond_b9

    .line 164
    .line 165
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    if-nez v7, :cond_b9

    .line 170
    .line 171
    invoke-virtual {v0, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-nez v7, :cond_b9

    .line 176
    .line 177
    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    if-nez v7, :cond_b9

    .line 182
    .line 183
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 184
    .line 185
    return-object p0

    .line 186
    :cond_b9
    :try_start_b9
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    const-string v8, "agps_slp_address"

    .line 191
    .line 192
    invoke-static {v7, v8}, Landroid/provider/Settings$System;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v7
    :try_end_c3
    .catchall {:try_start_b9 .. :try_end_c3} :catchall_c4

    .line 196
    goto :goto_c9

    .line 197
    :catchall_c4
    move-exception v7

    .line 198
    invoke-static {v7}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    :goto_c9
    instance-of v8, v7, Lkotlin/Result$Failure;

    .line 203
    .line 204
    if-eqz v8, :cond_ce

    .line 205
    .line 206
    move-object v7, v1

    .line 207
    :cond_ce
    check-cast v7, Ljava/lang/String;

    .line 208
    .line 209
    if-eqz v7, :cond_e2

    .line 210
    .line 211
    invoke-static {v7}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    if-eqz v8, :cond_d9

    .line 216
    .line 217
    goto :goto_e2

    .line 218
    :cond_d9
    invoke-virtual {v7, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    if-nez v7, :cond_e2

    .line 223
    .line 224
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 225
    .line 226
    return-object p0

    .line 227
    :cond_e2
    :goto_e2
    :try_start_e2
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    const-string v8, "enable_gnss_raw_meas_full_tracking"

    .line 232
    .line 233
    invoke-static {v7, v8}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v7
    :try_end_ec
    .catchall {:try_start_e2 .. :try_end_ec} :catchall_ed

    .line 237
    goto :goto_f2

    .line 238
    :catchall_ed
    move-exception v7

    .line 239
    invoke-static {v7}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 240
    .line 241
    .line 242
    move-result-object v7

    .line 243
    :goto_f2
    instance-of v8, v7, Lkotlin/Result$Failure;

    .line 244
    .line 245
    if-eqz v8, :cond_f7

    .line 246
    .line 247
    move-object v7, v1

    .line 248
    :cond_f7
    check-cast v7, Ljava/lang/String;

    .line 249
    .line 250
    if-eqz v7, :cond_10e

    .line 251
    .line 252
    invoke-static {v7}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v7

    .line 260
    const-string v8, "1"

    .line 261
    .line 262
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v7

    .line 266
    if-eqz v7, :cond_10e

    .line 267
    .line 268
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 269
    .line 270
    return-object p0

    .line 271
    :cond_10e
    :try_start_10e
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    const-string v8, "location_background_throttle_package_whitelist"

    .line 276
    .line 277
    invoke-static {v7, v8}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v7
    :try_end_118
    .catchall {:try_start_10e .. :try_end_118} :catchall_119

    .line 281
    goto :goto_11e

    .line 282
    :catchall_119
    move-exception v7

    .line 283
    invoke-static {v7}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    :goto_11e
    instance-of v8, v7, Lkotlin/Result$Failure;

    .line 288
    .line 289
    if-eqz v8, :cond_123

    .line 290
    .line 291
    move-object v7, v1

    .line 292
    :cond_123
    check-cast v7, Ljava/lang/String;

    .line 293
    .line 294
    if-eqz v7, :cond_13e

    .line 295
    .line 296
    invoke-static {v7}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 297
    .line 298
    .line 299
    move-result v8

    .line 300
    if-nez v8, :cond_13e

    .line 301
    .line 302
    invoke-virtual {v7, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 303
    .line 304
    .line 305
    move-result v6

    .line 306
    if-nez v6, :cond_13e

    .line 307
    .line 308
    const-string v6, "com.google.android.projection.gearhead"

    .line 309
    .line 310
    invoke-static {v7, v6, v3}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    if-nez v3, :cond_13e

    .line 315
    .line 316
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 317
    .line 318
    return-object p0

    .line 319
    :cond_13e
    const-string v3, "com.google.android.apps.maps"

    .line 320
    .line 321
    const-string v6, "vn.vietmap.live"

    .line 322
    .line 323
    filled-new-array {v3, v6}, [Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    :cond_14e
    :goto_14e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 336
    .line 337
    .line 338
    move-result v6

    .line 339
    if-eqz v6, :cond_186

    .line 340
    .line 341
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v6

    .line 345
    check-cast v6, Ljava/lang/String;

    .line 346
    .line 347
    const/16 v7, 0x1000

    .line 348
    .line 349
    :try_start_15c
    invoke-virtual {v2, v6, v7}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 350
    .line 351
    .line 352
    move-result-object v7
    :try_end_160
    .catchall {:try_start_15c .. :try_end_160} :catchall_161

    .line 353
    goto :goto_166

    .line 354
    :catchall_161
    move-exception v7

    .line 355
    invoke-static {v7}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    :goto_166
    instance-of v8, v7, Lkotlin/Result$Failure;

    .line 360
    .line 361
    if-eqz v8, :cond_16b

    .line 362
    .line 363
    move-object v7, v1

    .line 364
    :cond_16b
    check-cast v7, Landroid/content/pm/PackageInfo;

    .line 365
    .line 366
    if-nez v7, :cond_170

    .line 367
    .line 368
    goto :goto_14e

    .line 369
    :cond_170
    iget-object v7, v7, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    .line 370
    .line 371
    if-eqz v7, :cond_14e

    .line 372
    .line 373
    const-string v8, "android.permission.ACCESS_BACKGROUND_LOCATION"

    .line 374
    .line 375
    invoke-static {v7, v8}, Lkotlin/collections/ArraysKt;->indexOf([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 376
    .line 377
    .line 378
    move-result v7

    .line 379
    if-ltz v7, :cond_14e

    .line 380
    .line 381
    invoke-virtual {v2, v8, v6}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    .line 382
    .line 383
    .line 384
    move-result v6

    .line 385
    if-nez v6, :cond_183

    .line 386
    .line 387
    goto :goto_14e

    .line 388
    :cond_183
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 389
    .line 390
    return-object p0

    .line 391
    :cond_186
    :try_start_186
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 392
    .line 393
    .line 394
    move-result-object p0

    .line 395
    const-string v2, "ntp_server"

    .line 396
    .line 397
    invoke-static {p0, v2}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object p0
    :try_end_190
    .catchall {:try_start_186 .. :try_end_190} :catchall_191

    .line 401
    goto :goto_196

    .line 402
    :catchall_191
    move-exception p0

    .line 403
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 404
    .line 405
    .line 406
    move-result-object p0

    .line 407
    :goto_196
    instance-of v2, p0, Lkotlin/Result$Failure;

    .line 408
    .line 409
    if-eqz v2, :cond_19b

    .line 410
    .line 411
    move-object p0, v1

    .line 412
    :cond_19b
    check-cast p0, Ljava/lang/String;

    .line 413
    .line 414
    if-nez v4, :cond_1ad

    .line 415
    .line 416
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    if-nez v0, :cond_1ad

    .line 421
    .line 422
    const-string v0, "0.pool.ntp.org"

    .line 423
    .line 424
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result p0

    .line 428
    if-eqz p0, :cond_1af

    .line 429
    .line 430
    :cond_1ad
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 431
    .line 432
    :cond_1af
    return-object v1
.end method

.method public static final readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;
    .registers 56

    .line 1
    const-string v1, ""

    .line 2
    .line 3
    :try_start_2
    new-instance v0, Ljava/lang/ProcessBuilder;

    .line 4
    .line 5
    const-string v2, "getprop"

    .line 6
    .line 7
    filled-new-array {v2}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v2}, Ljava/lang/ProcessBuilder;-><init>([Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/ProcessBuilder;->start()Ljava/lang/Process;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 26
    .line 27
    new-instance v3, Ljava/io/InputStreamReader;

    .line 28
    .line 29
    invoke-direct {v3, v0, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 30
    .line 31
    .line 32
    new-instance v2, Ljava/io/BufferedReader;

    .line 33
    .line 34
    const/16 v0, 0x2000

    .line 35
    .line 36
    invoke-direct {v2, v3, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_26
    .catchall {:try_start_2 .. :try_end_26} :catchall_32

    .line 37
    .line 38
    .line 39
    :try_start_26
    invoke-static {v2}, Lkotlin/UnsignedKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0
    :try_end_2a
    .catchall {:try_start_26 .. :try_end_2a} :catchall_34

    .line 43
    :try_start_2a
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->parseGetprop(Ljava/lang/String;)Ljava/util/LinkedHashMap;

    .line 47
    .line 48
    .line 49
    move-result-object v0
    :try_end_31
    .catchall {:try_start_2a .. :try_end_31} :catchall_32

    .line 50
    goto :goto_40

    .line 51
    :catchall_32
    move-exception v0

    .line 52
    goto :goto_3c

    .line 53
    :catchall_34
    move-exception v0

    .line 54
    move-object v3, v0

    .line 55
    :try_start_36
    throw v3
    :try_end_37
    .catchall {:try_start_36 .. :try_end_37} :catchall_37

    .line 56
    :catchall_37
    move-exception v0

    .line 57
    :try_start_38
    invoke-static {v2, v3}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    throw v0
    :try_end_3c
    .catchall {:try_start_38 .. :try_end_3c} :catchall_32

    .line 61
    :goto_3c
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    :goto_40
    sget-object v2, Lkotlin/collections/EmptyMap;->INSTANCE:Lkotlin/collections/EmptyMap;

    .line 66
    .line 67
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 68
    .line 69
    if-eqz v3, :cond_47

    .line 70
    .line 71
    move-object v0, v2

    .line 72
    :cond_47
    move-object v2, v0

    .line 73
    check-cast v2, Ljava/util/Map;

    .line 74
    .line 75
    invoke-static {}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readKernelRelease()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    :try_start_4e
    sget v0, Landroid/system/OsConstants;->_SC_PAGESIZE:I

    .line 80
    .line 81
    invoke-static {v0}, Landroid/system/Os;->sysconf(I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v3

    .line 85
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v0
    :try_end_58
    .catchall {:try_start_4e .. :try_end_58} :catchall_59

    .line 89
    goto :goto_5e

    .line 90
    :catchall_59
    move-exception v0

    .line 91
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    :goto_5e
    const-wide/16 v3, 0x0

    .line 96
    .line 97
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    instance-of v4, v0, Lkotlin/Result$Failure;

    .line 102
    .line 103
    if-eqz v4, :cond_69

    .line 104
    .line 105
    move-object v0, v3

    .line 106
    :cond_69
    check-cast v0, Ljava/lang/Number;

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 109
    .line 110
    .line 111
    move-result-wide v18

    .line 112
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->isVivoProps(Ljava/util/Map;)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    const/4 v5, 0x0

    .line 122
    const/4 v6, 0x1

    .line 123
    if-eqz p0, :cond_b6

    .line 124
    .line 125
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-nez v0, :cond_83

    .line 130
    .line 131
    goto :goto_b6

    .line 132
    :cond_83
    :try_start_83
    const-string v9, "com.android.camera"

    .line 133
    .line 134
    invoke-virtual {v0, v9, v5}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    iget v9, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 142
    .line 143
    and-int/lit16 v9, v9, 0x80

    .line 144
    .line 145
    if-nez v9, :cond_a3

    .line 146
    .line 147
    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 148
    .line 149
    if-eqz v0, :cond_a1

    .line 150
    .line 151
    const-string v9, "/data/app/"

    .line 152
    .line 153
    invoke-static {v0, v9, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-ne v0, v6, :cond_a1

    .line 158
    .line 159
    goto :goto_a3

    .line 160
    :catchall_9f
    move-exception v0

    .line 161
    goto :goto_a9

    .line 162
    :cond_a1
    move v0, v5

    .line 163
    goto :goto_a4

    .line 164
    :cond_a3
    :goto_a3
    move v0, v6

    .line 165
    :goto_a4
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 166
    .line 167
    .line 168
    move-result-object v0
    :try_end_a8
    .catchall {:try_start_83 .. :try_end_a8} :catchall_9f

    .line 169
    goto :goto_ad

    .line 170
    :goto_a9
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    :goto_ad
    instance-of v9, v0, Lkotlin/Result$Failure;

    .line 175
    .line 176
    if-eqz v9, :cond_b2

    .line 177
    .line 178
    const/4 v0, 0x0

    .line 179
    :cond_b2
    check-cast v0, Ljava/lang/Boolean;

    .line 180
    .line 181
    move-object v9, v0

    .line 182
    goto :goto_b7

    .line 183
    :cond_b6
    :goto_b6
    const/4 v9, 0x0

    .line 184
    :goto_b7
    if-eqz v3, :cond_bf

    .line 185
    .line 186
    invoke-static/range {p0 .. p0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->probeVivoGnssTier1LiveReady(Landroid/content/Context;)Ljava/lang/Boolean;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    move-object v10, v0

    .line 191
    goto :goto_c0

    .line 192
    :cond_bf
    const/4 v10, 0x0

    .line 193
    :goto_c0
    if-eqz v3, :cond_ed

    .line 194
    .line 195
    if-nez p0, :cond_c6

    .line 196
    .line 197
    const/4 v0, 0x0

    .line 198
    goto :goto_eb

    .line 199
    :cond_c6
    :try_start_c6
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    const-string v3, "data_network_access_change"

    .line 204
    .line 205
    invoke-static {v0, v3}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    const-string v11, "vivo_smart_5g"

    .line 214
    .line 215
    invoke-static {v3, v11}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-static {v0, v3}, Lcom/xuannguyen/cmtoppo/DeviceKt;->parseVivoRfApSmart5gDisabledSetting(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 220
    .line 221
    .line 222
    move-result-object v0
    :try_end_de
    .catchall {:try_start_c6 .. :try_end_de} :catchall_df

    .line 223
    goto :goto_e4

    .line 224
    :catchall_df
    move-exception v0

    .line 225
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    :goto_e4
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 230
    .line 231
    if-eqz v3, :cond_e9

    .line 232
    .line 233
    const/4 v0, 0x0

    .line 234
    :cond_e9
    check-cast v0, Ljava/lang/Boolean;

    .line 235
    .line 236
    :goto_eb
    move-object v3, v0

    .line 237
    goto :goto_ee

    .line 238
    :cond_ed
    const/4 v3, 0x0

    .line 239
    :goto_ee
    :try_start_ee
    invoke-static {}, Landroid/os/Build;->getRadioVersion()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0
    :try_end_f2
    .catchall {:try_start_ee .. :try_end_f2} :catchall_f6

    .line 243
    if-nez v0, :cond_fb

    .line 244
    .line 245
    move-object v0, v1

    .line 246
    goto :goto_fb

    .line 247
    :catchall_f6
    move-exception v0

    .line 248
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    :cond_fb
    :goto_fb
    instance-of v11, v0, Lkotlin/Result$Failure;

    .line 253
    .line 254
    if-eqz v11, :cond_100

    .line 255
    .line 256
    move-object v0, v1

    .line 257
    :cond_100
    check-cast v0, Ljava/lang/String;

    .line 258
    .line 259
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->isVivoProps(Ljava/util/Map;)Z

    .line 263
    .line 264
    .line 265
    move-result v11

    .line 266
    if-eqz v11, :cond_110

    .line 267
    .line 268
    const-string v12, "vivo"

    .line 269
    .line 270
    :goto_10d
    move-object/from16 v27, v12

    .line 271
    .line 272
    goto :goto_113

    .line 273
    :cond_110
    const-string v12, "oplus"

    .line 274
    .line 275
    goto :goto_10d

    .line 276
    :goto_113
    const-string v12, "ro.product.model"

    .line 277
    .line 278
    filled-new-array {v12}, [Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v13

    .line 282
    invoke-static {v2, v13}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v22

    .line 286
    invoke-static/range {v22 .. v22}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->normalizeModelCode(Ljava/lang/String;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    const-string v13, "ro.vivo.hardware.version"

    .line 290
    .line 291
    const-string v14, "ro.hardware.bbk"

    .line 292
    .line 293
    filled-new-array {v13, v14}, [Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v13

    .line 297
    invoke-static {v2, v13}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v20

    .line 301
    const-string v13, "ro.boot.oem_name"

    .line 302
    .line 303
    const-string v14, "ro.vivo.oem.name"

    .line 304
    .line 305
    filled-new-array {v13, v14}, [Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v15

    .line 309
    invoke-static {v2, v15}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v24

    .line 313
    const-string v15, "ro.boot.vbmeta.device_state"

    .line 314
    .line 315
    filled-new-array {v15}, [Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v15

    .line 319
    invoke-static {v2, v15}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v15

    .line 323
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 324
    .line 325
    invoke-virtual {v15, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v15

    .line 329
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    const-string v17, "ro.vivo.product.overseas"

    .line 333
    .line 334
    move/from16 v26, v5

    .line 335
    .line 336
    filled-new-array/range {v17 .. v17}, [Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    invoke-static {v2, v5}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v5

    .line 352
    invoke-virtual {v5, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v5

    .line 356
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 357
    .line 358
    .line 359
    const-string v8, "ro.boot.ota_overlay_parts"

    .line 360
    .line 361
    filled-new-array {v8}, [Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    invoke-static {v2, v8}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v8

    .line 369
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 370
    .line 371
    .line 372
    move-result-object v8

    .line 373
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v23

    .line 377
    const-string v8, "ro.build.fingerprint"

    .line 378
    .line 379
    filled-new-array {v8}, [Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v6

    .line 383
    invoke-static {v2, v6}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v6

    .line 387
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->isVivoProps(Ljava/util/Map;)Z

    .line 388
    .line 389
    .line 390
    move-result v21

    .line 391
    move-object/from16 p0, v0

    .line 392
    .line 393
    const/16 v28, 0x2

    .line 394
    .line 395
    const-string v0, "persist.sys.oplus.ota_ver_display"

    .line 396
    .line 397
    move-object/from16 v29, v1

    .line 398
    .line 399
    const-string v1, "EEA"

    .line 400
    .line 401
    move-object/from16 v30, v3

    .line 402
    .line 403
    const-string v3, "IN"

    .line 404
    .line 405
    move-object/from16 v25, v4

    .line 406
    .line 407
    const-string v4, "ro.build.display.id"

    .line 408
    .line 409
    if-eqz v21, :cond_1e3

    .line 410
    .line 411
    move-object/from16 v31, v7

    .line 412
    .line 413
    const-string v7, "ro.vivo.build.version"

    .line 414
    .line 415
    move-object/from16 v32, v9

    .line 416
    .line 417
    const-string v9, "ro.vivo.os.build.display.id"

    .line 418
    .line 419
    move-object/from16 v33, v10

    .line 420
    .line 421
    const-string v10, "ro.vivo.product.version"

    .line 422
    .line 423
    filled-new-array {v10, v7, v9, v4}, [Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v4

    .line 427
    invoke-static {v4}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 428
    .line 429
    .line 430
    move-result-object v4

    .line 431
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 432
    .line 433
    .line 434
    move-result-object v4

    .line 435
    :cond_1b2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 436
    .line 437
    .line 438
    move-result v7

    .line 439
    if-eqz v7, :cond_1dd

    .line 440
    .line 441
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v7

    .line 445
    check-cast v7, Ljava/lang/String;

    .line 446
    .line 447
    invoke-interface {v2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v7

    .line 451
    check-cast v7, Ljava/lang/String;

    .line 452
    .line 453
    if-nez v7, :cond_1c8

    .line 454
    .line 455
    move-object/from16 v7, v29

    .line 456
    .line 457
    :cond_1c8
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->DISPLAY_LABEL_TRIM:[C

    .line 458
    .line 459
    array-length v10, v9

    .line 460
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([CI)[C

    .line 461
    .line 462
    .line 463
    move-result-object v9

    .line 464
    invoke-static {v7, v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/String;[C)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v7

    .line 468
    invoke-static {v7}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 469
    .line 470
    .line 471
    move-result v9

    .line 472
    if-nez v9, :cond_1b2

    .line 473
    .line 474
    move-object/from16 v34, v8

    .line 475
    .line 476
    goto/16 :goto_31a

    .line 477
    .line 478
    :cond_1dd
    move-object/from16 v34, v8

    .line 479
    .line 480
    move-object/from16 v7, v29

    .line 481
    .line 482
    goto/16 :goto_31a

    .line 483
    .line 484
    :cond_1e3
    move-object/from16 v31, v7

    .line 485
    .line 486
    move-object/from16 v32, v9

    .line 487
    .line 488
    move-object/from16 v33, v10

    .line 489
    .line 490
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v4

    .line 494
    check-cast v4, Ljava/lang/String;

    .line 495
    .line 496
    if-nez v4, :cond_1f3

    .line 497
    .line 498
    move-object/from16 v4, v29

    .line 499
    .line 500
    :cond_1f3
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/EnginePackageKt;->DISPLAY_LABEL_TRIM:[C

    .line 501
    .line 502
    array-length v9, v7

    .line 503
    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([CI)[C

    .line 504
    .line 505
    .line 506
    move-result-object v9

    .line 507
    invoke-static {v4, v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/String;[C)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v4

    .line 511
    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v9

    .line 515
    check-cast v9, Ljava/lang/String;

    .line 516
    .line 517
    if-nez v9, :cond_208

    .line 518
    .line 519
    move-object/from16 v9, v29

    .line 520
    .line 521
    :cond_208
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object v10

    .line 525
    check-cast v10, Ljava/lang/String;

    .line 526
    .line 527
    if-nez v10, :cond_212

    .line 528
    .line 529
    move-object/from16 v10, v29

    .line 530
    .line 531
    :cond_212
    move-object/from16 v34, v8

    .line 532
    .line 533
    array-length v8, v7

    .line 534
    invoke-static {v7, v8}, Ljava/util/Arrays;->copyOf([CI)[C

    .line 535
    .line 536
    .line 537
    move-result-object v7

    .line 538
    invoke-static {v10, v7}, Lkotlin/text/StringsKt;->trim(Ljava/lang/String;[C)Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v7

    .line 542
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->DISPLAY_LABEL_REGEX:Lkotlin/text/Regex;

    .line 543
    .line 544
    invoke-virtual {v8, v4}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 545
    .line 546
    .line 547
    move-result-object v10

    .line 548
    invoke-virtual {v8, v7}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 549
    .line 550
    .line 551
    move-result-object v8

    .line 552
    move-object/from16 v21, v4

    .line 553
    .line 554
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->oplusFingerprintRegex:Lkotlin/text/Regex;

    .line 555
    .line 556
    invoke-virtual {v4, v9}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 557
    .line 558
    .line 559
    move-result-object v4

    .line 560
    if-eqz v10, :cond_30a

    .line 561
    .line 562
    if-eqz v4, :cond_30a

    .line 563
    .line 564
    const/4 v9, 0x3

    .line 565
    new-array v9, v9, [Ljava/lang/String;

    .line 566
    .line 567
    invoke-virtual {v10}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 568
    .line 569
    .line 570
    move-result-object v35

    .line 571
    move-object/from16 v36, v4

    .line 572
    .line 573
    move-object/from16 v4, v35

    .line 574
    .line 575
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 576
    .line 577
    move-object/from16 v35, v7

    .line 578
    .line 579
    const/4 v7, 0x1

    .line 580
    invoke-virtual {v4, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 581
    .line 582
    .line 583
    move-result-object v4

    .line 584
    aput-object v4, v9, v26

    .line 585
    .line 586
    invoke-virtual {v10}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 587
    .line 588
    .line 589
    move-result-object v4

    .line 590
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 591
    .line 592
    invoke-virtual {v4, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v4

    .line 596
    move/from16 v17, v7

    .line 597
    .line 598
    new-instance v7, Ljava/lang/StringBuilder;

    .line 599
    .line 600
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 604
    .line 605
    .line 606
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v4

    .line 613
    aput-object v4, v9, v17

    .line 614
    .line 615
    invoke-virtual {v10}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 616
    .line 617
    .line 618
    move-result-object v4

    .line 619
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 620
    .line 621
    move/from16 v7, v17

    .line 622
    .line 623
    invoke-virtual {v4, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v4

    .line 627
    new-instance v7, Ljava/lang/StringBuilder;

    .line 628
    .line 629
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 633
    .line 634
    .line 635
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v4

    .line 642
    aput-object v4, v9, v28

    .line 643
    .line 644
    invoke-static {v9}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 645
    .line 646
    .line 647
    move-result-object v4

    .line 648
    invoke-virtual/range {v36 .. v36}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 649
    .line 650
    .line 651
    move-result-object v7

    .line 652
    check-cast v7, Lkotlin/collections/ReversedListReadOnly;

    .line 653
    .line 654
    const/4 v9, 0x1

    .line 655
    invoke-virtual {v7, v9}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object v7

    .line 659
    invoke-interface {v4, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 660
    .line 661
    .line 662
    move-result v4

    .line 663
    if-eqz v4, :cond_30c

    .line 664
    .line 665
    invoke-virtual/range {v36 .. v36}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 666
    .line 667
    .line 668
    move-result-object v4

    .line 669
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 670
    .line 671
    move/from16 v7, v28

    .line 672
    .line 673
    invoke-virtual {v4, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v4

    .line 677
    invoke-virtual {v10}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 678
    .line 679
    .line 680
    move-result-object v9

    .line 681
    check-cast v9, Lkotlin/collections/ReversedListReadOnly;

    .line 682
    .line 683
    invoke-virtual {v9, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v9

    .line 687
    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 688
    .line 689
    .line 690
    move-result v4

    .line 691
    if-eqz v4, :cond_30c

    .line 692
    .line 693
    invoke-virtual {v10}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 694
    .line 695
    .line 696
    move-result-object v4

    .line 697
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 698
    .line 699
    const/4 v7, 0x1

    .line 700
    invoke-virtual {v4, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v4

    .line 704
    check-cast v4, Ljava/lang/String;

    .line 705
    .line 706
    const-string v7, "CPH"

    .line 707
    .line 708
    move/from16 v9, v26

    .line 709
    .line 710
    invoke-static {v4, v7, v9}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 711
    .line 712
    .line 713
    move-result v4

    .line 714
    if-eqz v4, :cond_2de

    .line 715
    .line 716
    invoke-virtual {v10}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 717
    .line 718
    .line 719
    move-result-object v4

    .line 720
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 721
    .line 722
    const/4 v7, 0x2

    .line 723
    invoke-virtual {v4, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v4

    .line 727
    const-string v7, "17"

    .line 728
    .line 729
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 730
    .line 731
    .line 732
    move-result v4

    .line 733
    if-nez v4, :cond_318

    .line 734
    .line 735
    :cond_2de
    if-eqz v8, :cond_30c

    .line 736
    .line 737
    invoke-virtual {v8}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 738
    .line 739
    .line 740
    move-result-object v4

    .line 741
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 742
    .line 743
    const/4 v7, 0x1

    .line 744
    invoke-virtual {v4, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v4

    .line 748
    invoke-virtual {v10}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 749
    .line 750
    .line 751
    move-result-object v8

    .line 752
    check-cast v8, Lkotlin/collections/ReversedListReadOnly;

    .line 753
    .line 754
    invoke-virtual {v8, v7}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v8

    .line 758
    invoke-static {v4, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 759
    .line 760
    .line 761
    move-result v4

    .line 762
    if-eqz v4, :cond_318

    .line 763
    .line 764
    invoke-static/range {v35 .. v35}, Landroidx/tracing/Trace;->parts(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 765
    .line 766
    .line 767
    move-result-object v4

    .line 768
    invoke-static/range {v21 .. v21}, Landroidx/tracing/Trace;->parts(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 769
    .line 770
    .line 771
    move-result-object v7

    .line 772
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 773
    .line 774
    .line 775
    move-result v4

    .line 776
    if-nez v4, :cond_30c

    .line 777
    .line 778
    goto :goto_318

    .line 779
    :cond_30a
    move-object/from16 v35, v7

    .line 780
    .line 781
    :cond_30c
    invoke-static/range {v35 .. v35}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 782
    .line 783
    .line 784
    move-result v4

    .line 785
    if-nez v4, :cond_315

    .line 786
    .line 787
    move-object/from16 v7, v35

    .line 788
    .line 789
    goto :goto_316

    .line 790
    :cond_315
    const/4 v7, 0x0

    .line 791
    :goto_316
    if-nez v7, :cond_31a

    .line 792
    .line 793
    :cond_318
    :goto_318
    move-object/from16 v7, v21

    .line 794
    .line 795
    :cond_31a
    :goto_31a
    if-eqz v11, :cond_331

    .line 796
    .line 797
    const-string v4, "ro.vivo.market.name"

    .line 798
    .line 799
    const-string v8, "ro.product.marketname"

    .line 800
    .line 801
    filled-new-array {v4, v8, v12}, [Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v4

    .line 805
    invoke-static {v2, v4}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 806
    .line 807
    .line 808
    move-result-object v4

    .line 809
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 810
    .line 811
    .line 812
    move-result v8

    .line 813
    if-nez v8, :cond_344

    .line 814
    .line 815
    :goto_32e
    move-object/from16 v4, v25

    .line 816
    .line 817
    goto :goto_344

    .line 818
    :cond_331
    const-string v4, "ro.vendor.oplus.market.name"

    .line 819
    .line 820
    const-string v8, "ro.oppo.market.name"

    .line 821
    .line 822
    filled-new-array {v4, v8}, [Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v4

    .line 826
    invoke-static {v2, v4}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v4

    .line 830
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 831
    .line 832
    .line 833
    move-result v8

    .line 834
    if-nez v8, :cond_344

    .line 835
    .line 836
    goto :goto_32e

    .line 837
    :cond_344
    :goto_344
    const-string v8, "ro.boot.prjname"

    .line 838
    .line 839
    filled-new-array {v8}, [Ljava/lang/String;

    .line 840
    .line 841
    .line 842
    move-result-object v8

    .line 843
    invoke-static {v2, v8}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 844
    .line 845
    .line 846
    move-result-object v8

    .line 847
    if-eqz v11, :cond_367

    .line 848
    .line 849
    const-string v9, "ro.vivo.product.model"

    .line 850
    .line 851
    const-string v10, "ro.vivo.system.product.model"

    .line 852
    .line 853
    filled-new-array {v9, v10}, [Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v9

    .line 857
    invoke-static {v2, v9}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 858
    .line 859
    .line 860
    move-result-object v9

    .line 861
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 862
    .line 863
    .line 864
    move-result-object v9

    .line 865
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 866
    .line 867
    .line 868
    move-result-object v9

    .line 869
    move-object/from16 v21, v9

    .line 870
    .line 871
    goto :goto_369

    .line 872
    :cond_367
    move-object/from16 v21, v29

    .line 873
    .line 874
    :goto_369
    if-nez v11, :cond_376

    .line 875
    .line 876
    const-string v9, "ro.separate.soft"

    .line 877
    .line 878
    filled-new-array {v9}, [Ljava/lang/String;

    .line 879
    .line 880
    .line 881
    move-result-object v9

    .line 882
    invoke-static {v2, v9}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object v9

    .line 886
    goto :goto_378

    .line 887
    :cond_376
    move-object/from16 v9, v29

    .line 888
    .line 889
    :goto_378
    if-eqz v11, :cond_389

    .line 890
    .line 891
    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 892
    .line 893
    .line 894
    move-result v9

    .line 895
    if-eqz v9, :cond_387

    .line 896
    .line 897
    const/16 v25, 0x1

    .line 898
    .line 899
    invoke-static/range {v20 .. v25}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveVivoProjectInternal(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 900
    .line 901
    .line 902
    move-result-object v9

    .line 903
    goto :goto_398

    .line 904
    :cond_387
    move-object v9, v8

    .line 905
    goto :goto_398

    .line 906
    :cond_389
    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 907
    .line 908
    .line 909
    move-result v10

    .line 910
    if-eqz v10, :cond_387

    .line 911
    .line 912
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->globalDeviceByFingerprint(Ljava/lang/String;)Ljava/lang/String;

    .line 913
    .line 914
    .line 915
    move-result-object v10

    .line 916
    if-nez v10, :cond_396

    .line 917
    .line 918
    goto :goto_398

    .line 919
    :cond_396
    move-object/from16 v9, v29

    .line 920
    .line 921
    :goto_398
    if-eqz v11, :cond_3a5

    .line 922
    .line 923
    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 924
    .line 925
    .line 926
    move-result v10

    .line 927
    if-eqz v10, :cond_3a5

    .line 928
    .line 929
    const/16 v25, 0x0

    .line 930
    .line 931
    invoke-static/range {v20 .. v25}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveVivoProjectInternal(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 932
    .line 933
    .line 934
    :cond_3a5
    move-object/from16 v10, v22

    .line 935
    .line 936
    if-eqz v11, :cond_3cc

    .line 937
    .line 938
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->labelByProjectAlias:Lkotlin/collections/builders/MapBuilder;

    .line 939
    .line 940
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 941
    .line 942
    .line 943
    move-result-object v12

    .line 944
    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-result-object v12

    .line 948
    invoke-virtual {v8, v12}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 949
    .line 950
    .line 951
    move-result-object v8

    .line 952
    check-cast v8, Ljava/lang/String;

    .line 953
    .line 954
    if-eqz v8, :cond_3e4

    .line 955
    .line 956
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 957
    .line 958
    .line 959
    move-result v12

    .line 960
    if-nez v12, :cond_3c9

    .line 961
    .line 962
    invoke-virtual {v4, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 963
    .line 964
    .line 965
    move-result v12

    .line 966
    if-eqz v12, :cond_3c8

    .line 967
    .line 968
    goto :goto_3c9

    .line 969
    :cond_3c8
    const/4 v8, 0x0

    .line 970
    :cond_3c9
    :goto_3c9
    if-eqz v8, :cond_3e4

    .line 971
    .line 972
    goto :goto_3e5

    .line 973
    :cond_3cc
    invoke-static {v6, v8}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->hasManifestMismatch(Ljava/lang/String;Ljava/lang/String;)Z

    .line 974
    .line 975
    .line 976
    move-result v12

    .line 977
    if-eqz v12, :cond_3e4

    .line 978
    .line 979
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->labelByProjectAlias:Lkotlin/collections/builders/MapBuilder;

    .line 980
    .line 981
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 982
    .line 983
    .line 984
    move-result-object v8

    .line 985
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 986
    .line 987
    .line 988
    move-result-object v8

    .line 989
    invoke-virtual {v12, v8}, Lkotlin/collections/builders/MapBuilder;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 990
    .line 991
    .line 992
    move-result-object v8

    .line 993
    check-cast v8, Ljava/lang/String;

    .line 994
    .line 995
    if-nez v8, :cond_3e5

    .line 996
    .line 997
    :cond_3e4
    move-object v8, v4

    .line 998
    :cond_3e5
    :goto_3e5
    const-string v12, "ro.vendor.oplus.regionmark"

    .line 999
    .line 1000
    move-object/from16 v21, v4

    .line 1001
    .line 1002
    const-string v4, "persist.sys.oplus.region"

    .line 1003
    .line 1004
    const-string v22, "CN"

    .line 1005
    .line 1006
    if-eqz v11, :cond_46c

    .line 1007
    .line 1008
    move-object/from16 v25, v8

    .line 1009
    .line 1010
    const-string v8, "yes"

    .line 1011
    .line 1012
    invoke-virtual {v5, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1013
    .line 1014
    .line 1015
    move-result v8

    .line 1016
    const-string v35, "GLO"

    .line 1017
    .line 1018
    if-eqz v8, :cond_401

    .line 1019
    .line 1020
    move-object/from16 v36, v5

    .line 1021
    .line 1022
    :goto_3fd
    move-object/from16 v8, v35

    .line 1023
    .line 1024
    goto/16 :goto_4ab

    .line 1025
    .line 1026
    :cond_401
    invoke-static/range {v24 .. v24}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->isVivoCnOemName(Ljava/lang/String;)Z

    .line 1027
    .line 1028
    .line 1029
    move-result v8

    .line 1030
    if-eqz v8, :cond_40d

    .line 1031
    .line 1032
    move-object/from16 v36, v5

    .line 1033
    .line 1034
    :goto_409
    move-object/from16 v8, v22

    .line 1035
    .line 1036
    goto/16 :goto_4ab

    .line 1037
    .line 1038
    :cond_40d
    invoke-static/range {v24 .. v24}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v8

    .line 1042
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v8

    .line 1046
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1047
    .line 1048
    .line 1049
    move-result v36

    .line 1050
    if-lez v36, :cond_426

    .line 1051
    .line 1052
    move-object/from16 v36, v5

    .line 1053
    .line 1054
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->vivoGloOemRegex:Lkotlin/text/Regex;

    .line 1055
    .line 1056
    invoke-virtual {v5, v8}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1057
    .line 1058
    .line 1059
    move-result v5

    .line 1060
    if-eqz v5, :cond_428

    .line 1061
    .line 1062
    :goto_425
    goto :goto_3fd

    .line 1063
    :cond_426
    move-object/from16 v36, v5

    .line 1064
    .line 1065
    :cond_428
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->VIVO_CN_VERSION_REGEX:Lkotlin/text/Regex;

    .line 1066
    .line 1067
    invoke-virtual {v5, v7}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1068
    .line 1069
    .line 1070
    move-result v5

    .line 1071
    if-eqz v5, :cond_431

    .line 1072
    .line 1073
    :goto_430
    goto :goto_409

    .line 1074
    :cond_431
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->VIVO_GLO_VERSION_REGEX:Lkotlin/text/Regex;

    .line 1075
    .line 1076
    invoke-virtual {v5, v7}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1077
    .line 1078
    .line 1079
    move-result v5

    .line 1080
    if-eqz v5, :cond_43a

    .line 1081
    .line 1082
    goto :goto_425

    .line 1083
    :cond_43a
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->chinaProducts:Ljava/util/List;

    .line 1084
    .line 1085
    if-eqz v5, :cond_445

    .line 1086
    .line 1087
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 1088
    .line 1089
    .line 1090
    move-result v8

    .line 1091
    if-eqz v8, :cond_445

    .line 1092
    .line 1093
    goto :goto_462

    .line 1094
    :cond_445
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v5

    .line 1098
    :goto_449
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1099
    .line 1100
    .line 1101
    move-result v8

    .line 1102
    if-eqz v8, :cond_462

    .line 1103
    .line 1104
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v8

    .line 1108
    check-cast v8, Ljava/lang/String;

    .line 1109
    .line 1110
    move-object/from16 v37, v5

    .line 1111
    .line 1112
    const/4 v5, 0x0

    .line 1113
    invoke-static {v6, v8, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1114
    .line 1115
    .line 1116
    move-result v8

    .line 1117
    if-eqz v8, :cond_45f

    .line 1118
    .line 1119
    goto :goto_430

    .line 1120
    :cond_45f
    move-object/from16 v5, v37

    .line 1121
    .line 1122
    goto :goto_449

    .line 1123
    :cond_462
    :goto_462
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->globalDeviceByFingerprint(Ljava/lang/String;)Ljava/lang/String;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v5

    .line 1127
    if-eqz v5, :cond_469

    .line 1128
    .line 1129
    goto :goto_425

    .line 1130
    :cond_469
    move-object/from16 v8, v29

    .line 1131
    .line 1132
    goto :goto_4ab

    .line 1133
    :cond_46c
    move-object/from16 v36, v5

    .line 1134
    .line 1135
    move-object/from16 v25, v8

    .line 1136
    .line 1137
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->chinaProducts:Ljava/util/List;

    .line 1138
    .line 1139
    if-eqz v5, :cond_47b

    .line 1140
    .line 1141
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 1142
    .line 1143
    .line 1144
    move-result v8

    .line 1145
    if-eqz v8, :cond_47b

    .line 1146
    .line 1147
    goto :goto_498

    .line 1148
    :cond_47b
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v5

    .line 1152
    :goto_47f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1153
    .line 1154
    .line 1155
    move-result v8

    .line 1156
    if-eqz v8, :cond_498

    .line 1157
    .line 1158
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v8

    .line 1162
    check-cast v8, Ljava/lang/String;

    .line 1163
    .line 1164
    move-object/from16 v35, v5

    .line 1165
    .line 1166
    const/4 v5, 0x0

    .line 1167
    invoke-static {v6, v8, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1168
    .line 1169
    .line 1170
    move-result v8

    .line 1171
    if-eqz v8, :cond_495

    .line 1172
    .line 1173
    goto :goto_430

    .line 1174
    :cond_495
    move-object/from16 v5, v35

    .line 1175
    .line 1176
    goto :goto_47f

    .line 1177
    :cond_498
    :goto_498
    filled-new-array {v4, v12}, [Ljava/lang/String;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v5

    .line 1181
    invoke-static {v2, v5}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v5

    .line 1185
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 1186
    .line 1187
    invoke-virtual {v5, v8}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v35

    .line 1191
    invoke-virtual/range {v35 .. v35}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1192
    .line 1193
    .line 1194
    goto/16 :goto_3fd

    .line 1195
    .line 1196
    :goto_4ab
    const-string v5, "1"

    .line 1197
    .line 1198
    move-object/from16 v35, v6

    .line 1199
    .line 1200
    const-string v6, "unlocked"

    .line 1201
    .line 1202
    move-object/from16 v37, v7

    .line 1203
    .line 1204
    const-string v7, "0"

    .line 1205
    .line 1206
    move-object/from16 v38, v8

    .line 1207
    .line 1208
    const-string v8, "ro.boot.flash.locked"

    .line 1209
    .line 1210
    if-eqz v11, :cond_4e9

    .line 1211
    .line 1212
    move-object/from16 v39, v10

    .line 1213
    .line 1214
    const-string v10, "locked"

    .line 1215
    .line 1216
    invoke-virtual {v15, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1217
    .line 1218
    .line 1219
    move-result v10

    .line 1220
    invoke-virtual {v15, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1221
    .line 1222
    .line 1223
    move-result v40

    .line 1224
    move/from16 v41, v10

    .line 1225
    .line 1226
    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v10

    .line 1230
    invoke-static {v10, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1231
    .line 1232
    .line 1233
    move-result v10

    .line 1234
    move/from16 v42, v10

    .line 1235
    .line 1236
    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v10

    .line 1240
    invoke-static {v10, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1241
    .line 1242
    .line 1243
    move-result v10

    .line 1244
    if-nez v40, :cond_4e6

    .line 1245
    .line 1246
    if-nez v10, :cond_4e6

    .line 1247
    .line 1248
    if-nez v41, :cond_4e3

    .line 1249
    .line 1250
    if-eqz v42, :cond_4e6

    .line 1251
    .line 1252
    :cond_4e3
    const/16 v40, 0x1

    .line 1253
    .line 1254
    goto :goto_4f5

    .line 1255
    :cond_4e6
    const/16 v40, 0x0

    .line 1256
    .line 1257
    goto :goto_4f5

    .line 1258
    :cond_4e9
    move-object/from16 v39, v10

    .line 1259
    .line 1260
    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v10

    .line 1264
    invoke-static {v10, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1265
    .line 1266
    .line 1267
    move-result v10

    .line 1268
    move/from16 v40, v10

    .line 1269
    .line 1270
    :goto_4f5
    const-string v10, "ro.boot.verifiedbootstate"

    .line 1271
    .line 1272
    move/from16 v41, v11

    .line 1273
    .line 1274
    invoke-interface {v2, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v11

    .line 1278
    move-object/from16 v42, v0

    .line 1279
    .line 1280
    const-string v0, "green"

    .line 1281
    .line 1282
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1283
    .line 1284
    .line 1285
    move-result v0

    .line 1286
    const-string v11, "orange"

    .line 1287
    .line 1288
    if-eqz v41, :cond_528

    .line 1289
    .line 1290
    invoke-virtual {v15, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v6

    .line 1294
    if-nez v6, :cond_526

    .line 1295
    .line 1296
    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v6

    .line 1300
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1301
    .line 1302
    .line 1303
    move-result v6

    .line 1304
    if-nez v6, :cond_526

    .line 1305
    .line 1306
    invoke-interface {v2, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v6

    .line 1310
    invoke-static {v6, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1311
    .line 1312
    .line 1313
    move-result v6

    .line 1314
    if-eqz v6, :cond_524

    .line 1315
    .line 1316
    goto :goto_526

    .line 1317
    :cond_524
    const/4 v7, 0x0

    .line 1318
    goto :goto_53d

    .line 1319
    :cond_526
    :goto_526
    const/4 v7, 0x1

    .line 1320
    goto :goto_53d

    .line 1321
    :cond_528
    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v6

    .line 1325
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1326
    .line 1327
    .line 1328
    move-result v6

    .line 1329
    if-eqz v6, :cond_524

    .line 1330
    .line 1331
    invoke-interface {v2, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v6

    .line 1335
    invoke-static {v6, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1336
    .line 1337
    .line 1338
    move-result v6

    .line 1339
    if-eqz v6, :cond_524

    .line 1340
    .line 1341
    goto :goto_526

    .line 1342
    :goto_53d
    invoke-static {v9}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->deviceByProject(Ljava/lang/String;)Ljava/lang/String;

    .line 1343
    .line 1344
    .line 1345
    filled-new-array/range {v34 .. v34}, [Ljava/lang/String;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v6

    .line 1349
    invoke-static {v2, v6}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->detectFirmwareMarket$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1350
    .line 1351
    .line 1352
    move-result-object v6

    .line 1353
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->isVivoProps(Ljava/util/Map;)Z

    .line 1354
    .line 1355
    .line 1356
    move-result v8

    .line 1357
    if-eqz v8, :cond_5eb

    .line 1358
    .line 1359
    filled-new-array {v13, v14}, [Ljava/lang/String;

    .line 1360
    .line 1361
    .line 1362
    move-result-object v1

    .line 1363
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->detectFirmwareMarket$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v1

    .line 1367
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v1

    .line 1371
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v1

    .line 1375
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1376
    .line 1377
    .line 1378
    move-result-object v3

    .line 1379
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1380
    .line 1381
    .line 1382
    move-result-object v3

    .line 1383
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1384
    .line 1385
    .line 1386
    move-result v4

    .line 1387
    if-nez v4, :cond_56e

    .line 1388
    .line 1389
    :cond_56c
    :goto_56c
    const/4 v3, 0x0

    .line 1390
    goto :goto_5b7

    .line 1391
    :cond_56e
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_OEM_MARKET_PREFIXES:Ljava/util/List;

    .line 1392
    .line 1393
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v4

    .line 1397
    :cond_574
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1398
    .line 1399
    .line 1400
    move-result v8

    .line 1401
    if-eqz v8, :cond_589

    .line 1402
    .line 1403
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v8

    .line 1407
    move-object v10, v8

    .line 1408
    check-cast v10, Ljava/lang/String;

    .line 1409
    .line 1410
    const/4 v11, 0x0

    .line 1411
    invoke-static {v3, v10, v11}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1412
    .line 1413
    .line 1414
    move-result v10

    .line 1415
    if-eqz v10, :cond_574

    .line 1416
    .line 1417
    goto :goto_58a

    .line 1418
    :cond_589
    const/4 v8, 0x0

    .line 1419
    :goto_58a
    check-cast v8, Ljava/lang/String;

    .line 1420
    .line 1421
    if-nez v8, :cond_58f

    .line 1422
    .line 1423
    goto :goto_56c

    .line 1424
    :cond_58f
    invoke-static {v8, v3}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 1425
    .line 1426
    .line 1427
    move-result-object v3

    .line 1428
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->VIVO_OEM_MARKET_TAIL_REGEX:Lkotlin/text/Regex;

    .line 1429
    .line 1430
    invoke-virtual {v4, v3}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v3

    .line 1434
    if-eqz v3, :cond_56c

    .line 1435
    .line 1436
    invoke-virtual {v3}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v3

    .line 1440
    check-cast v3, Lkotlin/collections/ReversedListReadOnly;

    .line 1441
    .line 1442
    const/4 v4, 0x1

    .line 1443
    invoke-virtual {v3, v4}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v3

    .line 1447
    check-cast v3, Ljava/lang/String;

    .line 1448
    .line 1449
    if-nez v3, :cond_5ab

    .line 1450
    .line 1451
    goto :goto_56c

    .line 1452
    :cond_5ab
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_OEM_MARKET_ALIASES:Ljava/util/LinkedHashMap;

    .line 1453
    .line 1454
    invoke-virtual {v4, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1455
    .line 1456
    .line 1457
    move-result-object v4

    .line 1458
    check-cast v4, Ljava/lang/String;

    .line 1459
    .line 1460
    if-nez v4, :cond_5b6

    .line 1461
    .line 1462
    goto :goto_5b7

    .line 1463
    :cond_5b6
    move-object v3, v4

    .line 1464
    :goto_5b7
    if-eqz v3, :cond_5bc

    .line 1465
    .line 1466
    :goto_5b9
    const/4 v11, 0x0

    .line 1467
    goto/16 :goto_6c5

    .line 1468
    .line 1469
    :cond_5bc
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->isVivoCnOemName(Ljava/lang/String;)Z

    .line 1470
    .line 1471
    .line 1472
    move-result v1

    .line 1473
    if-eqz v1, :cond_5c5

    .line 1474
    .line 1475
    :goto_5c2
    move-object/from16 v3, v22

    .line 1476
    .line 1477
    goto :goto_5b9

    .line 1478
    :cond_5c5
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->chinaProducts:Ljava/util/List;

    .line 1479
    .line 1480
    if-eqz v1, :cond_5d0

    .line 1481
    .line 1482
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 1483
    .line 1484
    .line 1485
    move-result v3

    .line 1486
    if-eqz v3, :cond_5d0

    .line 1487
    .line 1488
    goto :goto_5e8

    .line 1489
    :cond_5d0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1490
    .line 1491
    .line 1492
    move-result-object v1

    .line 1493
    :cond_5d4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1494
    .line 1495
    .line 1496
    move-result v3

    .line 1497
    if-eqz v3, :cond_5e8

    .line 1498
    .line 1499
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v3

    .line 1503
    check-cast v3, Ljava/lang/String;

    .line 1504
    .line 1505
    const/4 v11, 0x0

    .line 1506
    invoke-static {v6, v3, v11}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1507
    .line 1508
    .line 1509
    move-result v3

    .line 1510
    if-eqz v3, :cond_5d4

    .line 1511
    .line 1512
    goto :goto_5c2

    .line 1513
    :cond_5e8
    :goto_5e8
    move-object/from16 v3, v29

    .line 1514
    .line 1515
    goto :goto_5b9

    .line 1516
    :cond_5eb
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/ProfileRegistry;->chinaProducts:Ljava/util/List;

    .line 1517
    .line 1518
    if-eqz v8, :cond_5f8

    .line 1519
    .line 1520
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 1521
    .line 1522
    .line 1523
    move-result v10

    .line 1524
    if-eqz v10, :cond_5f8

    .line 1525
    .line 1526
    const/4 v8, 0x1

    .line 1527
    const/4 v11, 0x0

    .line 1528
    goto :goto_615

    .line 1529
    :cond_5f8
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v8

    .line 1533
    :cond_5fc
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 1534
    .line 1535
    .line 1536
    move-result v10

    .line 1537
    if-eqz v10, :cond_613

    .line 1538
    .line 1539
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v10

    .line 1543
    check-cast v10, Ljava/lang/String;

    .line 1544
    .line 1545
    const/4 v11, 0x0

    .line 1546
    invoke-static {v6, v10, v11}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1547
    .line 1548
    .line 1549
    move-result v10

    .line 1550
    if-eqz v10, :cond_5fc

    .line 1551
    .line 1552
    move-object/from16 v3, v22

    .line 1553
    .line 1554
    goto/16 :goto_6c5

    .line 1555
    .line 1556
    :cond_613
    const/4 v11, 0x0

    .line 1557
    const/4 v8, 0x1

    .line 1558
    :goto_615
    new-array v10, v8, [C

    .line 1559
    .line 1560
    const/16 v13, 0x2f

    .line 1561
    .line 1562
    aput-char v13, v10, v11

    .line 1563
    .line 1564
    invoke-static {v6, v10}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v6

    .line 1568
    invoke-static {v8, v6}, Lkotlin/collections/CollectionsKt;->getOrNull(ILjava/util/List;)Ljava/lang/Object;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v6

    .line 1572
    check-cast v6, Ljava/lang/String;

    .line 1573
    .line 1574
    if-nez v6, :cond_629

    .line 1575
    .line 1576
    move-object/from16 v6, v29

    .line 1577
    .line 1578
    :cond_629
    invoke-static {v6, v1, v11}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1579
    .line 1580
    .line 1581
    move-result v1

    .line 1582
    if-eqz v1, :cond_633

    .line 1583
    .line 1584
    const-string v3, "EU"

    .line 1585
    .line 1586
    goto/16 :goto_6c5

    .line 1587
    .line 1588
    :cond_633
    invoke-static {v6, v3, v11}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1589
    .line 1590
    .line 1591
    move-result v1

    .line 1592
    if-eqz v1, :cond_63b

    .line 1593
    .line 1594
    goto/16 :goto_6c5

    .line 1595
    .line 1596
    :cond_63b
    const-string v1, "ro.vendor.oplus.nv_id"

    .line 1597
    .line 1598
    const-string v3, "persist.sys.oplus.nv_id"

    .line 1599
    .line 1600
    const-string v6, "ro.build.oplus_nv_id"

    .line 1601
    .line 1602
    const-string v8, "ro.oplus.nv_id"

    .line 1603
    .line 1604
    filled-new-array {v6, v8, v1, v3}, [Ljava/lang/String;

    .line 1605
    .line 1606
    .line 1607
    move-result-object v1

    .line 1608
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->detectFirmwareMarket$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v1

    .line 1612
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1613
    .line 1614
    .line 1615
    move-result-object v1

    .line 1616
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1617
    .line 1618
    .line 1619
    move-result-object v1

    .line 1620
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 1621
    .line 1622
    invoke-virtual {v1, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1623
    .line 1624
    .line 1625
    move-result-object v1

    .line 1626
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1627
    .line 1628
    .line 1629
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->NV_BIN_REGEX:Lkotlin/text/Regex;

    .line 1630
    .line 1631
    invoke-virtual {v6, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1632
    .line 1633
    .line 1634
    move-result v6

    .line 1635
    if-eqz v6, :cond_684

    .line 1636
    .line 1637
    const/4 v6, 0x2

    .line 1638
    invoke-static {v6}, Lkotlin/TuplesKt;->checkRadix(I)V

    .line 1639
    .line 1640
    .line 1641
    invoke-static {v1, v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 1642
    .line 1643
    .line 1644
    move-result v1

    .line 1645
    const/16 v6, 0x10

    .line 1646
    .line 1647
    invoke-static {v6}, Lkotlin/TuplesKt;->checkRadix(I)V

    .line 1648
    .line 1649
    .line 1650
    invoke-static {v1, v6}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 1651
    .line 1652
    .line 1653
    move-result-object v1

    .line 1654
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1655
    .line 1656
    .line 1657
    invoke-virtual {v1, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1658
    .line 1659
    .line 1660
    move-result-object v1

    .line 1661
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1662
    .line 1663
    .line 1664
    invoke-static {v1}, Lkotlin/text/StringsKt;->padStart(Ljava/lang/String;)Ljava/lang/String;

    .line 1665
    .line 1666
    .line 1667
    move-result-object v1

    .line 1668
    goto :goto_693

    .line 1669
    :cond_684
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->NV_HEX_REGEX:Lkotlin/text/Regex;

    .line 1670
    .line 1671
    invoke-virtual {v6, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1672
    .line 1673
    .line 1674
    move-result v6

    .line 1675
    if-eqz v6, :cond_691

    .line 1676
    .line 1677
    invoke-static {v1}, Lkotlin/text/StringsKt;->padStart(Ljava/lang/String;)Ljava/lang/String;

    .line 1678
    .line 1679
    .line 1680
    move-result-object v1

    .line 1681
    goto :goto_693

    .line 1682
    :cond_691
    move-object/from16 v1, v29

    .line 1683
    .line 1684
    :goto_693
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->OPLUS_NV_ID_MARKETS:Ljava/util/LinkedHashMap;

    .line 1685
    .line 1686
    invoke-virtual {v6, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1687
    .line 1688
    .line 1689
    move-result-object v1

    .line 1690
    check-cast v1, Ljava/lang/String;

    .line 1691
    .line 1692
    if-eqz v1, :cond_69f

    .line 1693
    .line 1694
    move-object v3, v1

    .line 1695
    goto :goto_6c5

    .line 1696
    :cond_69f
    const-string v1, "ro.oplus.pipeline.region"

    .line 1697
    .line 1698
    filled-new-array {v12, v1, v4}, [Ljava/lang/String;

    .line 1699
    .line 1700
    .line 1701
    move-result-object v1

    .line 1702
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->detectFirmwareMarket$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v1

    .line 1706
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v1

    .line 1710
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1711
    .line 1712
    .line 1713
    move-result-object v1

    .line 1714
    invoke-virtual {v1, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1715
    .line 1716
    .line 1717
    move-result-object v1

    .line 1718
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1719
    .line 1720
    .line 1721
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->OPLUS_REGIONMARK_MARKETS:Ljava/util/LinkedHashMap;

    .line 1722
    .line 1723
    invoke-virtual {v3, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1724
    .line 1725
    .line 1726
    move-result-object v1

    .line 1727
    move-object v3, v1

    .line 1728
    check-cast v3, Ljava/lang/String;

    .line 1729
    .line 1730
    if-nez v3, :cond_6c5

    .line 1731
    .line 1732
    move-object/from16 v3, v29

    .line 1733
    .line 1734
    :cond_6c5
    :goto_6c5
    const-string v1, "ro.boot.slot_suffix"

    .line 1735
    .line 1736
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1737
    .line 1738
    .line 1739
    move-result-object v1

    .line 1740
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/core/DeviceIdentityResolver;->resolveFromProps$first$55(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1741
    .line 1742
    .line 1743
    move-result-object v1

    .line 1744
    const-string v4, "_"

    .line 1745
    .line 1746
    invoke-static {v4, v1}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 1747
    .line 1748
    .line 1749
    move-result-object v1

    .line 1750
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 1751
    .line 1752
    invoke-virtual {v1, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1753
    .line 1754
    .line 1755
    move-result-object v1

    .line 1756
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1757
    .line 1758
    .line 1759
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1760
    .line 1761
    .line 1762
    const-string v6, "ro.boot.vivo.satellite.support"

    .line 1763
    .line 1764
    filled-new-array {v6}, [Ljava/lang/String;

    .line 1765
    .line 1766
    .line 1767
    move-result-object v6

    .line 1768
    invoke-static {v2, v6}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v6

    .line 1772
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1773
    .line 1774
    .line 1775
    move-result-object v6

    .line 1776
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1777
    .line 1778
    .line 1779
    move-result-object v6

    .line 1780
    const-string v8, "debug.camera.country.code"

    .line 1781
    .line 1782
    filled-new-array {v8}, [Ljava/lang/String;

    .line 1783
    .line 1784
    .line 1785
    move-result-object v8

    .line 1786
    invoke-static {v2, v8}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1787
    .line 1788
    .line 1789
    move-result-object v8

    .line 1790
    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1791
    .line 1792
    .line 1793
    move-result-object v8

    .line 1794
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1795
    .line 1796
    .line 1797
    move-result-object v8

    .line 1798
    const-string v10, "ro.build.version.sdk"

    .line 1799
    .line 1800
    filled-new-array {v10}, [Ljava/lang/String;

    .line 1801
    .line 1802
    .line 1803
    move-result-object v10

    .line 1804
    invoke-static {v2, v10}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1805
    .line 1806
    .line 1807
    move-result-object v10

    .line 1808
    invoke-static {v10}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1809
    .line 1810
    .line 1811
    move-result-object v10

    .line 1812
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1813
    .line 1814
    .line 1815
    move-result-object v10

    .line 1816
    invoke-static {v10}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 1817
    .line 1818
    .line 1819
    move-result-object v10

    .line 1820
    if-eqz v10, :cond_724

    .line 1821
    .line 1822
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 1823
    .line 1824
    .line 1825
    move-result v10

    .line 1826
    move/from16 v34, v10

    .line 1827
    .line 1828
    goto :goto_726

    .line 1829
    :cond_724
    move/from16 v34, v11

    .line 1830
    .line 1831
    :goto_726
    const-string v10, "vendor.mtk.md1.status"

    .line 1832
    .line 1833
    filled-new-array {v10}, [Ljava/lang/String;

    .line 1834
    .line 1835
    .line 1836
    move-result-object v10

    .line 1837
    invoke-static {v2, v10}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1838
    .line 1839
    .line 1840
    move-result-object v10

    .line 1841
    invoke-static {v10}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1842
    .line 1843
    .line 1844
    move-result-object v10

    .line 1845
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1846
    .line 1847
    .line 1848
    move-result-object v10

    .line 1849
    invoke-virtual {v10, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1850
    .line 1851
    .line 1852
    move-result-object v4

    .line 1853
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1854
    .line 1855
    .line 1856
    const-string v10, "gsm.version.baseband"

    .line 1857
    .line 1858
    filled-new-array {v10}, [Ljava/lang/String;

    .line 1859
    .line 1860
    .line 1861
    move-result-object v10

    .line 1862
    invoke-static {v2, v10}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1863
    .line 1864
    .line 1865
    move-result-object v10

    .line 1866
    invoke-static {v10}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1867
    .line 1868
    .line 1869
    move-result-object v10

    .line 1870
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1871
    .line 1872
    .line 1873
    move-result-object v10

    .line 1874
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 1875
    .line 1876
    .line 1877
    move-result v12

    .line 1878
    if-nez v12, :cond_76b

    .line 1879
    .line 1880
    invoke-static/range {p0 .. p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1881
    .line 1882
    .line 1883
    move-result-object v10

    .line 1884
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1885
    .line 1886
    .line 1887
    move-result-object v10

    .line 1888
    invoke-static {v10}, Lcom/xuannguyen/cmtoppo/DeviceKt;->hasValidBasebandVersion(Ljava/lang/String;)Z

    .line 1889
    .line 1890
    .line 1891
    move-result v12

    .line 1892
    if-eqz v12, :cond_766

    .line 1893
    .line 1894
    goto :goto_767

    .line 1895
    :cond_766
    const/4 v10, 0x0

    .line 1896
    :goto_767
    if-nez v10, :cond_76b

    .line 1897
    .line 1898
    move-object/from16 v10, v29

    .line 1899
    .line 1900
    :cond_76b
    const-string v12, "ro.boot.hardware"

    .line 1901
    .line 1902
    filled-new-array {v12}, [Ljava/lang/String;

    .line 1903
    .line 1904
    .line 1905
    move-result-object v12

    .line 1906
    invoke-static {v2, v12}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1907
    .line 1908
    .line 1909
    move-result-object v12

    .line 1910
    invoke-static {v12}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1911
    .line 1912
    .line 1913
    move-result-object v12

    .line 1914
    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1915
    .line 1916
    .line 1917
    move-result-object v12

    .line 1918
    const-string v13, "gsm.sim.operator.numeric"

    .line 1919
    .line 1920
    filled-new-array {v13}, [Ljava/lang/String;

    .line 1921
    .line 1922
    .line 1923
    move-result-object v13

    .line 1924
    invoke-static {v2, v13}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1925
    .line 1926
    .line 1927
    move-result-object v13

    .line 1928
    invoke-static {v13}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1929
    .line 1930
    .line 1931
    move-result-object v13

    .line 1932
    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1933
    .line 1934
    .line 1935
    move-result-object v13

    .line 1936
    const-string v14, "persist.sys.u.version"

    .line 1937
    .line 1938
    filled-new-array {v14}, [Ljava/lang/String;

    .line 1939
    .line 1940
    .line 1941
    move-result-object v14

    .line 1942
    invoke-static {v2, v14}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1943
    .line 1944
    .line 1945
    move-result-object v14

    .line 1946
    invoke-static {v14}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1947
    .line 1948
    .line 1949
    move-result-object v14

    .line 1950
    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1951
    .line 1952
    .line 1953
    move-result-object v14

    .line 1954
    if-eqz v41, :cond_7bd

    .line 1955
    .line 1956
    const-string v22, "persist.sys.u.convert_hold"

    .line 1957
    .line 1958
    filled-new-array/range {v22 .. v22}, [Ljava/lang/String;

    .line 1959
    .line 1960
    .line 1961
    move-result-object v11

    .line 1962
    invoke-static {v2, v11}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1963
    .line 1964
    .line 1965
    move-result-object v11

    .line 1966
    invoke-static {v11}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1967
    .line 1968
    .line 1969
    move-result-object v11

    .line 1970
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1971
    .line 1972
    .line 1973
    move-result-object v11

    .line 1974
    invoke-static {v11, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1975
    .line 1976
    .line 1977
    move-result v11

    .line 1978
    if-eqz v11, :cond_7bd

    .line 1979
    .line 1980
    const/4 v11, 0x1

    .line 1981
    goto :goto_7be

    .line 1982
    :cond_7bd
    const/4 v11, 0x0

    .line 1983
    :goto_7be
    if-eqz v41, :cond_80e

    .line 1984
    .line 1985
    const-string v22, "persist.sys.u.rf_hold"

    .line 1986
    .line 1987
    move/from16 p0, v0

    .line 1988
    .line 1989
    filled-new-array/range {v22 .. v22}, [Ljava/lang/String;

    .line 1990
    .line 1991
    .line 1992
    move-result-object v0

    .line 1993
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 1994
    .line 1995
    .line 1996
    move-result-object v0

    .line 1997
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1998
    .line 1999
    .line 2000
    move-result-object v0

    .line 2001
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2002
    .line 2003
    .line 2004
    move-result-object v0

    .line 2005
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2006
    .line 2007
    .line 2008
    move-result v0

    .line 2009
    if-nez v0, :cond_80b

    .line 2010
    .line 2011
    const-string v0, "persist.vendor.radio.nr_display_rule"

    .line 2012
    .line 2013
    filled-new-array {v0}, [Ljava/lang/String;

    .line 2014
    .line 2015
    .line 2016
    move-result-object v0

    .line 2017
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2018
    .line 2019
    .line 2020
    move-result-object v0

    .line 2021
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2022
    .line 2023
    .line 2024
    move-result-object v0

    .line 2025
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2026
    .line 2027
    .line 2028
    move-result-object v0

    .line 2029
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 2030
    .line 2031
    .line 2032
    move-result v0

    .line 2033
    if-lez v0, :cond_7f3

    .line 2034
    .line 2035
    goto :goto_80b

    .line 2036
    :cond_7f3
    const-string v0, "persist.vendor.radio.nr_display_rule.2"

    .line 2037
    .line 2038
    filled-new-array {v0}, [Ljava/lang/String;

    .line 2039
    .line 2040
    .line 2041
    move-result-object v0

    .line 2042
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2043
    .line 2044
    .line 2045
    move-result-object v0

    .line 2046
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2047
    .line 2048
    .line 2049
    move-result-object v0

    .line 2050
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2051
    .line 2052
    .line 2053
    move-result-object v0

    .line 2054
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 2055
    .line 2056
    .line 2057
    move-result v0

    .line 2058
    if-lez v0, :cond_810

    .line 2059
    .line 2060
    :cond_80b
    :goto_80b
    const/16 v22, 0x1

    .line 2061
    .line 2062
    goto :goto_812

    .line 2063
    :cond_80e
    move/from16 p0, v0

    .line 2064
    .line 2065
    :cond_810
    const/16 v22, 0x0

    .line 2066
    .line 2067
    :goto_812
    const-string v0, "true"

    .line 2068
    .line 2069
    if-eqz v41, :cond_832

    .line 2070
    .line 2071
    const-string v28, "persist.vivo.support.aol_mipc"

    .line 2072
    .line 2073
    move-object/from16 v43, v1

    .line 2074
    .line 2075
    filled-new-array/range {v28 .. v28}, [Ljava/lang/String;

    .line 2076
    .line 2077
    .line 2078
    move-result-object v1

    .line 2079
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2080
    .line 2081
    .line 2082
    move-result-object v1

    .line 2083
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2084
    .line 2085
    .line 2086
    move-result-object v1

    .line 2087
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2088
    .line 2089
    .line 2090
    move-result-object v1

    .line 2091
    invoke-static {v1, v0}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2092
    .line 2093
    .line 2094
    move-result v1

    .line 2095
    if-eqz v1, :cond_834

    .line 2096
    .line 2097
    const/4 v1, 0x1

    .line 2098
    goto :goto_835

    .line 2099
    :cond_832
    move-object/from16 v43, v1

    .line 2100
    .line 2101
    :cond_834
    const/4 v1, 0x0

    .line 2102
    :goto_835
    if-eqz v41, :cond_842

    .line 2103
    .line 2104
    if-nez v22, :cond_83d

    .line 2105
    .line 2106
    if-eqz v1, :cond_842

    .line 2107
    .line 2108
    if-nez v11, :cond_842

    .line 2109
    .line 2110
    :cond_83d
    move-object/from16 v1, v43

    .line 2111
    .line 2112
    const/16 v43, 0x1

    .line 2113
    .line 2114
    goto :goto_846

    .line 2115
    :cond_842
    move-object/from16 v1, v43

    .line 2116
    .line 2117
    const/16 v43, 0x0

    .line 2118
    .line 2119
    :goto_846
    if-eqz v41, :cond_863

    .line 2120
    .line 2121
    const-string v11, "bluetooth.sco.managed_by_audio"

    .line 2122
    .line 2123
    filled-new-array {v11}, [Ljava/lang/String;

    .line 2124
    .line 2125
    .line 2126
    move-result-object v11

    .line 2127
    invoke-static {v2, v11}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2128
    .line 2129
    .line 2130
    move-result-object v11

    .line 2131
    invoke-static {v11}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2132
    .line 2133
    .line 2134
    move-result-object v11

    .line 2135
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2136
    .line 2137
    .line 2138
    move-result-object v11

    .line 2139
    invoke-static {v11, v0}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2140
    .line 2141
    .line 2142
    move-result v0

    .line 2143
    if-eqz v0, :cond_863

    .line 2144
    .line 2145
    const/16 v47, 0x1

    .line 2146
    .line 2147
    goto :goto_865

    .line 2148
    :cond_863
    const/16 v47, 0x0

    .line 2149
    .line 2150
    :goto_865
    if-eqz v41, :cond_886

    .line 2151
    .line 2152
    const-string v0, "ro.vivo.sensor.gyro_bias_model_algo_init_tmp"

    .line 2153
    .line 2154
    filled-new-array {v0}, [Ljava/lang/String;

    .line 2155
    .line 2156
    .line 2157
    move-result-object v0

    .line 2158
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2159
    .line 2160
    .line 2161
    move-result-object v0

    .line 2162
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2163
    .line 2164
    .line 2165
    move-result-object v0

    .line 2166
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2167
    .line 2168
    .line 2169
    move-result-object v0

    .line 2170
    const-string v11, "30"

    .line 2171
    .line 2172
    invoke-static {v0, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2173
    .line 2174
    .line 2175
    move-result v0

    .line 2176
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2177
    .line 2178
    .line 2179
    move-result-object v0

    .line 2180
    move-object/from16 v46, v0

    .line 2181
    .line 2182
    goto :goto_888

    .line 2183
    :cond_886
    const/16 v46, 0x0

    .line 2184
    .line 2185
    :goto_888
    if-eqz v41, :cond_8ac

    .line 2186
    .line 2187
    if-eqz v32, :cond_891

    .line 2188
    .line 2189
    invoke-virtual/range {v32 .. v32}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2190
    .line 2191
    .line 2192
    move-result v0

    .line 2193
    goto :goto_8a7

    .line 2194
    :cond_891
    const-string v0, "debug.camera.thread_monitor"

    .line 2195
    .line 2196
    filled-new-array {v0}, [Ljava/lang/String;

    .line 2197
    .line 2198
    .line 2199
    move-result-object v0

    .line 2200
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2201
    .line 2202
    .line 2203
    move-result-object v0

    .line 2204
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2205
    .line 2206
    .line 2207
    move-result-object v0

    .line 2208
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2209
    .line 2210
    .line 2211
    move-result-object v0

    .line 2212
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2213
    .line 2214
    .line 2215
    move-result v0

    .line 2216
    :goto_8a7
    if-eqz v0, :cond_8ac

    .line 2217
    .line 2218
    const/16 v26, 0x1

    .line 2219
    .line 2220
    goto :goto_8ae

    .line 2221
    :cond_8ac
    const/16 v26, 0x0

    .line 2222
    .line 2223
    :goto_8ae
    sget-object v0, Lcom/xuannguyen/cmtoppo/X9uSuperSync;->PROJECTS:Ljava/util/Set;

    .line 2224
    .line 2225
    invoke-interface {v0, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2226
    .line 2227
    .line 2228
    move-result v0

    .line 2229
    if-eqz v0, :cond_907

    .line 2230
    .line 2231
    sget-object v0, Lcom/xuannguyen/cmtoppo/DeviceKt;->cachedSuperBytes:Ljava/lang/Long;

    .line 2232
    .line 2233
    if-nez v0, :cond_903

    .line 2234
    .line 2235
    sget-object v0, Lcom/xuannguyen/cmtoppo/X9uSuperSync;->spec:Lcom/xuannguyen/cmtoppo/core/GeneratedX9uSuperSyncSpec;

    .line 2236
    .line 2237
    new-instance v0, Ljava/io/File;

    .line 2238
    .line 2239
    const-string v11, "/sys/class/block"

    .line 2240
    .line 2241
    invoke-direct {v0, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2242
    .line 2243
    .line 2244
    new-instance v11, Ljava/io/File;

    .line 2245
    .line 2246
    move-object/from16 v49, v0

    .line 2247
    .line 2248
    const-string v0, "/sys/block"

    .line 2249
    .line 2250
    invoke-direct {v11, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2251
    .line 2252
    .line 2253
    new-instance v0, Ljava/io/File;

    .line 2254
    .line 2255
    move-object/from16 v22, v1

    .line 2256
    .line 2257
    const-string v1, "/proc/partitions"

    .line 2258
    .line 2259
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2260
    .line 2261
    .line 2262
    new-instance v1, Ljava/io/File;

    .line 2263
    .line 2264
    move-object/from16 v51, v0

    .line 2265
    .line 2266
    const-string v0, "/dev/block/by-name/super"

    .line 2267
    .line 2268
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2269
    .line 2270
    .line 2271
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SuperLayoutProbe;->WHITESPACE_REGEX:Lkotlin/text/Regex;

    .line 2272
    .line 2273
    new-instance v48, Lcom/xuannguyen/cmtoppo/core/FileBlockFsAdapter;

    .line 2274
    .line 2275
    const/16 v53, 0x0

    .line 2276
    .line 2277
    const/16 v54, 0x10

    .line 2278
    .line 2279
    move-object/from16 v52, v1

    .line 2280
    .line 2281
    move-object/from16 v50, v11

    .line 2282
    .line 2283
    invoke-direct/range {v48 .. v54}, Lcom/xuannguyen/cmtoppo/core/FileBlockFsAdapter;-><init>(Ljava/io/File;Ljava/io/File;Ljava/io/File;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ShellBridge$$ExternalSyntheticLambda1;I)V

    .line 2284
    .line 2285
    .line 2286
    move-object/from16 v0, v48

    .line 2287
    .line 2288
    const/4 v1, 0x0

    .line 2289
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/core/SuperLayoutProbe;->probe(Lcom/xuannguyen/cmtoppo/core/FileBlockFsAdapter;Lcom/xuannguyen/cmtoppo/core/OemModel;)Lcom/xuannguyen/cmtoppo/core/SuperLayoutProbe$Result;

    .line 2290
    .line 2291
    .line 2292
    move-result-object v0

    .line 2293
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/SuperLayoutProbe$Result;->superBytes:Ljava/lang/Long;

    .line 2294
    .line 2295
    if-eqz v0, :cond_90a

    .line 2296
    .line 2297
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 2298
    .line 2299
    .line 2300
    move-result-wide v44

    .line 2301
    invoke-static/range {v44 .. v45}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2302
    .line 2303
    .line 2304
    move-result-object v11

    .line 2305
    sput-object v11, Lcom/xuannguyen/cmtoppo/DeviceKt;->cachedSuperBytes:Ljava/lang/Long;

    .line 2306
    .line 2307
    goto :goto_90b

    .line 2308
    :cond_903
    move-object/from16 v22, v1

    .line 2309
    .line 2310
    const/4 v1, 0x0

    .line 2311
    goto :goto_90b

    .line 2312
    :cond_907
    move-object/from16 v22, v1

    .line 2313
    .line 2314
    const/4 v1, 0x0

    .line 2315
    :cond_90a
    move-object v0, v1

    .line 2316
    :goto_90b
    const-string v11, "sys.boot_completed"

    .line 2317
    .line 2318
    invoke-interface {v2, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2319
    .line 2320
    .line 2321
    move-result-object v11

    .line 2322
    invoke-static {v11, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2323
    .line 2324
    .line 2325
    move-result v5

    .line 2326
    const-string v11, "sys.boot.reason"

    .line 2327
    .line 2328
    const-string v1, "ro.boot.bootreason"

    .line 2329
    .line 2330
    filled-new-array {v11, v1}, [Ljava/lang/String;

    .line 2331
    .line 2332
    .line 2333
    move-result-object v1

    .line 2334
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2335
    .line 2336
    .line 2337
    move-result-object v1

    .line 2338
    const-string v11, "ro.boot.snapshot_merge.status"

    .line 2339
    .line 2340
    filled-new-array {v11}, [Ljava/lang/String;

    .line 2341
    .line 2342
    .line 2343
    move-result-object v11

    .line 2344
    invoke-static {v2, v11}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2345
    .line 2346
    .line 2347
    move-result-object v11

    .line 2348
    move-object/from16 v28, v0

    .line 2349
    .line 2350
    move-object/from16 v0, v42

    .line 2351
    .line 2352
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2353
    .line 2354
    .line 2355
    move-result-object v0

    .line 2356
    check-cast v0, Ljava/lang/String;

    .line 2357
    .line 2358
    if-nez v0, :cond_939

    .line 2359
    .line 2360
    move-object/from16 v0, v29

    .line 2361
    .line 2362
    :cond_939
    const-string v29, "ro.build.version.security_patch"

    .line 2363
    .line 2364
    move-object/from16 v32, v0

    .line 2365
    .line 2366
    filled-new-array/range {v29 .. v29}, [Ljava/lang/String;

    .line 2367
    .line 2368
    .line 2369
    move-result-object v0

    .line 2370
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2371
    .line 2372
    .line 2373
    move-result-object v0

    .line 2374
    const-string v29, "ro.build.date.utc"

    .line 2375
    .line 2376
    move-object/from16 v42, v0

    .line 2377
    .line 2378
    filled-new-array/range {v29 .. v29}, [Ljava/lang/String;

    .line 2379
    .line 2380
    .line 2381
    move-result-object v0

    .line 2382
    invoke-static {v2, v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2383
    .line 2384
    .line 2385
    move-result-object v0

    .line 2386
    move-object/from16 v29, v0

    .line 2387
    .line 2388
    new-instance v0, Ljava/util/ArrayList;

    .line 2389
    .line 2390
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2391
    .line 2392
    .line 2393
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 2394
    .line 2395
    .line 2396
    move-result-object v44

    .line 2397
    invoke-interface/range {v44 .. v44}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2398
    .line 2399
    .line 2400
    move-result-object v44

    .line 2401
    :goto_960
    invoke-interface/range {v44 .. v44}, Ljava/util/Iterator;->hasNext()Z

    .line 2402
    .line 2403
    .line 2404
    move-result v45

    .line 2405
    if-eqz v45, :cond_9a8

    .line 2406
    .line 2407
    invoke-interface/range {v44 .. v44}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2408
    .line 2409
    .line 2410
    move-result-object v45

    .line 2411
    check-cast v45, Ljava/util/Map$Entry;

    .line 2412
    .line 2413
    invoke-interface/range {v45 .. v45}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2414
    .line 2415
    .line 2416
    move-result-object v48

    .line 2417
    move-object/from16 v49, v1

    .line 2418
    .line 2419
    move-object/from16 v1, v48

    .line 2420
    .line 2421
    check-cast v1, Ljava/lang/String;

    .line 2422
    .line 2423
    invoke-interface/range {v45 .. v45}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 2424
    .line 2425
    .line 2426
    move-result-object v45

    .line 2427
    move-object/from16 v48, v3

    .line 2428
    .line 2429
    move-object/from16 v3, v45

    .line 2430
    .line 2431
    check-cast v3, Ljava/lang/String;

    .line 2432
    .line 2433
    move-object/from16 v45, v4

    .line 2434
    .line 2435
    sget-object v4, Lcom/xuannguyen/cmtoppo/DeviceKt;->PARTITION_DATE_REGEX:Lkotlin/text/Regex;

    .line 2436
    .line 2437
    invoke-virtual {v4, v1}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 2438
    .line 2439
    .line 2440
    move-result-object v1

    .line 2441
    if-eqz v1, :cond_99b

    .line 2442
    .line 2443
    invoke-virtual {v1}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 2444
    .line 2445
    .line 2446
    move-result-object v1

    .line 2447
    check-cast v1, Lkotlin/collections/ReversedListReadOnly;

    .line 2448
    .line 2449
    const/4 v4, 0x1

    .line 2450
    invoke-virtual {v1, v4}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 2451
    .line 2452
    .line 2453
    move-result-object v1

    .line 2454
    new-instance v4, Lkotlin/Pair;

    .line 2455
    .line 2456
    invoke-direct {v4, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2457
    .line 2458
    .line 2459
    goto :goto_99c

    .line 2460
    :cond_99b
    const/4 v4, 0x0

    .line 2461
    :goto_99c
    if-eqz v4, :cond_9a1

    .line 2462
    .line 2463
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2464
    .line 2465
    .line 2466
    :cond_9a1
    move-object/from16 v4, v45

    .line 2467
    .line 2468
    move-object/from16 v3, v48

    .line 2469
    .line 2470
    move-object/from16 v1, v49

    .line 2471
    .line 2472
    goto :goto_960

    .line 2473
    :cond_9a8
    move-object/from16 v49, v1

    .line 2474
    .line 2475
    move-object/from16 v48, v3

    .line 2476
    .line 2477
    move-object/from16 v45, v4

    .line 2478
    .line 2479
    invoke-static {v0}, Lkotlin/collections/MapsKt__MapsKt;->toMap(Ljava/util/ArrayList;)Ljava/util/Map;

    .line 2480
    .line 2481
    .line 2482
    move-result-object v0

    .line 2483
    const-string v1, "ro.build.version.release"

    .line 2484
    .line 2485
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2486
    .line 2487
    .line 2488
    move-result-object v1

    .line 2489
    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/DeviceKt;->deviceInfoFromProps$first(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 2490
    .line 2491
    .line 2492
    move-result-object v1

    .line 2493
    if-eqz v41, :cond_9c1

    .line 2494
    .line 2495
    move-object/from16 v44, v30

    .line 2496
    .line 2497
    goto :goto_9c3

    .line 2498
    :cond_9c1
    const/16 v44, 0x0

    .line 2499
    .line 2500
    :goto_9c3
    if-eqz v41, :cond_9c8

    .line 2501
    .line 2502
    move-object/from16 v16, v33

    .line 2503
    .line 2504
    goto :goto_9ca

    .line 2505
    :cond_9c8
    const/16 v16, 0x0

    .line 2506
    .line 2507
    :goto_9ca
    new-instance v3, Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 2508
    .line 2509
    move-object/from16 v4, v25

    .line 2510
    .line 2511
    move-object/from16 v25, v48

    .line 2512
    .line 2513
    const/16 v48, 0x0

    .line 2514
    .line 2515
    move-object/from16 v41, v14

    .line 2516
    .line 2517
    move-object/from16 v14, v49

    .line 2518
    .line 2519
    const/16 v49, 0x400

    .line 2520
    .line 2521
    move-object/from16 v33, v8

    .line 2522
    .line 2523
    move-object/from16 v17, v21

    .line 2524
    .line 2525
    move-object/from16 v30, v24

    .line 2526
    .line 2527
    move-object/from16 v8, v38

    .line 2528
    .line 2529
    move-object/from16 v21, v42

    .line 2530
    .line 2531
    move-object/from16 v24, v1

    .line 2532
    .line 2533
    move-object/from16 v38, v12

    .line 2534
    .line 2535
    move/from16 v42, v26

    .line 2536
    .line 2537
    move-object/from16 v26, v28

    .line 2538
    .line 2539
    move-object/from16 v28, v39

    .line 2540
    .line 2541
    move/from16 v12, p0

    .line 2542
    .line 2543
    move-object/from16 v39, v13

    .line 2544
    .line 2545
    move v13, v5

    .line 2546
    move-object v5, v9

    .line 2547
    move-object/from16 v9, v22

    .line 2548
    .line 2549
    move-object/from16 v22, v29

    .line 2550
    .line 2551
    move-object/from16 v29, v20

    .line 2552
    .line 2553
    move-object/from16 v20, v32

    .line 2554
    .line 2555
    move-object/from16 v32, v6

    .line 2556
    .line 2557
    move-object/from16 v6, v37

    .line 2558
    .line 2559
    move-object/from16 v37, v10

    .line 2560
    .line 2561
    move-object/from16 v10, v35

    .line 2562
    .line 2563
    move-object/from16 v35, v36

    .line 2564
    .line 2565
    move-object/from16 v36, v45

    .line 2566
    .line 2567
    move-object/from16 v45, v16

    .line 2568
    .line 2569
    move/from16 v16, v7

    .line 2570
    .line 2571
    move-object/from16 v7, v31

    .line 2572
    .line 2573
    move-object/from16 v31, v15

    .line 2574
    .line 2575
    move-object v15, v11

    .line 2576
    move/from16 v11, v40

    .line 2577
    .line 2578
    move-object/from16 v40, v23

    .line 2579
    .line 2580
    move-object/from16 v23, v0

    .line 2581
    .line 2582
    invoke-direct/range {v3 .. v49}, Lcom/xuannguyen/cmtoppo/DeviceInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZII)V

    .line 2583
    .line 2584
    .line 2585
    return-object v3
.end method

.method public static synthetic readDeviceInfo$default()Lcom/xuannguyen/cmtoppo/DeviceInfo;
    .registers 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public static final readKernelRelease()Ljava/lang/String;
    .registers 4

    .line 1
    :try_start_0
    invoke-static {}, Landroid/system/Os;->uname()Landroid/system/StructUtsname;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Landroid/system/StructUtsname;->release:Ljava/lang/String;
    :try_end_6
    .catchall {:try_start_0 .. :try_end_6} :catchall_7

    .line 6
    .line 7
    goto :goto_c

    .line 8
    :catchall_7
    move-exception v0

    .line 9
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_c
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    if-eqz v1, :cond_13

    .line 18
    .line 19
    move-object v0, v2

    .line 20
    :cond_13
    check-cast v0, Ljava/lang/CharSequence;

    .line 21
    .line 22
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_67

    .line 27
    .line 28
    :try_start_1b
    new-instance v0, Ljava/lang/ProcessBuilder;

    .line 29
    .line 30
    const-string v1, "uname"

    .line 31
    .line 32
    const-string v3, "-r"

    .line 33
    .line 34
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Ljava/lang/ProcessBuilder;-><init>([Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/ProcessBuilder;->start()Ljava/lang/Process;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 53
    .line 54
    new-instance v3, Ljava/io/InputStreamReader;

    .line 55
    .line 56
    invoke-direct {v3, v0, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Ljava/io/BufferedReader;

    .line 60
    .line 61
    const/16 v1, 0x2000

    .line 62
    .line 63
    invoke-direct {v0, v3, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_41
    .catchall {:try_start_1b .. :try_end_41} :catchall_51

    .line 64
    .line 65
    .line 66
    :try_start_41
    invoke-static {v0}, Lkotlin/UnsignedKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1
    :try_end_4d
    .catchall {:try_start_41 .. :try_end_4d} :catchall_53

    .line 78
    :try_start_4d
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_50
    .catchall {:try_start_4d .. :try_end_50} :catchall_51

    .line 79
    .line 80
    .line 81
    goto :goto_5e

    .line 82
    :catchall_51
    move-exception v0

    .line 83
    goto :goto_5a

    .line 84
    :catchall_53
    move-exception v1

    .line 85
    :try_start_54
    throw v1
    :try_end_55
    .catchall {:try_start_54 .. :try_end_55} :catchall_55

    .line 86
    :catchall_55
    move-exception v3

    .line 87
    :try_start_56
    invoke-static {v0, v1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    throw v3
    :try_end_5a
    .catchall {:try_start_56 .. :try_end_5a} :catchall_51

    .line 91
    :goto_5a
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    :goto_5e
    instance-of v0, v1, Lkotlin/Result$Failure;

    .line 96
    .line 97
    if-eqz v0, :cond_63

    .line 98
    .line 99
    goto :goto_64

    .line 100
    :cond_63
    move-object v2, v1

    .line 101
    :goto_64
    move-object v0, v2

    .line 102
    check-cast v0, Ljava/lang/String;

    .line 103
    .line 104
    :cond_67
    check-cast v0, Ljava/lang/String;

    .line 105
    .line 106
    return-object v0
.end method

.method public static final remainingBootWait(JLcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/Long;)J
    .registers 8

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/N6RootLifecycle;->NC_SOCKET_SU_REGEX:Lkotlin/text/Regex;

    .line 2
    .line 3
    if-eqz p3, :cond_9

    .line 4
    .line 5
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    .line 8
    move-result-wide p2

    .line 9
    goto :goto_61

    .line 10
    :cond_9
    if-eqz p2, :cond_16

    .line 11
    .line 12
    iget-object p3, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 13
    .line 14
    if-eqz p3, :cond_16

    .line 15
    .line 16
    iget-object p3, p3, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 17
    .line 18
    if-eqz p3, :cond_16

    .line 19
    .line 20
    iget-wide p2, p3, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->rootMinUptimeSeconds:J

    .line 21
    .line 22
    goto :goto_61

    .line 23
    :cond_16
    if-eqz p2, :cond_23

    .line 24
    .line 25
    iget-object p3, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    .line 26
    .line 27
    if-eqz p3, :cond_23

    .line 28
    .line 29
    iget-object p3, p3, Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;->policy:Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;

    .line 30
    .line 31
    if-eqz p3, :cond_23

    .line 32
    .line 33
    iget-wide p2, p3, Lcom/xuannguyen/cmtoppo/core/RuntimePolicy;->rootMinUptimeSeconds:J

    .line 34
    .line 35
    goto :goto_61

    .line 36
    :cond_23
    const/4 p3, 0x0

    .line 37
    const-string v0, "n6root"

    .line 38
    .line 39
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_5f

    .line 44
    .line 45
    if-eqz p2, :cond_35

    .line 46
    .line 47
    iget-object v1, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 48
    .line 49
    if-eqz v1, :cond_35

    .line 50
    .line 51
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->rootKind:Ljava/lang/String;

    .line 52
    .line 53
    goto :goto_36

    .line 54
    :cond_35
    move-object v1, p3

    .line 55
    :goto_36
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_5f

    .line 60
    .line 61
    if-eqz p2, :cond_45

    .line 62
    .line 63
    iget-object v1, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->ueLite:Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;

    .line 64
    .line 65
    if-eqz v1, :cond_45

    .line 66
    .line 67
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;->rootKind:Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_46

    .line 70
    :cond_45
    move-object v1, p3

    .line 71
    :goto_46
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_4d

    .line 76
    .line 77
    goto :goto_5f

    .line 78
    :cond_4d
    if-eqz p2, :cond_51

    .line 79
    .line 80
    iget-object p3, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 81
    .line 82
    :cond_51
    const-string p2, "find_x10_pro_max"

    .line 83
    .line 84
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-eqz p2, :cond_5c

    .line 89
    .line 90
    const-wide/16 p2, 0x12c

    .line 91
    .line 92
    goto :goto_61

    .line 93
    :cond_5c
    const-wide/16 p2, 0x28

    .line 94
    .line 95
    goto :goto_61

    .line 96
    :cond_5f
    :goto_5f
    const-wide/16 p2, 0x78

    .line 97
    .line 98
    :goto_61
    const-wide/16 v0, 0x0

    .line 99
    .line 100
    cmp-long v2, p0, v0

    .line 101
    .line 102
    if-gez v2, :cond_68

    .line 103
    .line 104
    move-wide p0, v0

    .line 105
    :cond_68
    const-wide/16 v2, 0x3e8

    .line 106
    .line 107
    div-long/2addr p0, v2

    .line 108
    sub-long/2addr p2, p0

    .line 109
    cmp-long p0, p2, v0

    .line 110
    .line 111
    if-gez p0, :cond_71

    .line 112
    .line 113
    return-wide v0

    .line 114
    :cond_71
    return-wide p2
.end method

.method public static requiredStorageBytes$default(Lcom/xuannguyen/cmtoppo/core/RomProfile;ZJLcom/xuannguyen/cmtoppo/core/EnginePackage;ZI)J
    .registers 8

    .line 1
    and-int/lit8 v0, p6, 0x8

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_5
    and-int/lit8 p6, p6, 0x10

    .line 7
    .line 8
    if-eqz p6, :cond_d

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getLocalPreparation()Z

    .line 11
    .line 12
    .line 13
    move-result p5

    .line 14
    :cond_d
    if-nez p1, :cond_1b

    .line 15
    .line 16
    if-eqz p5, :cond_12

    .line 17
    .line 18
    goto :goto_1b

    .line 19
    :cond_12
    if-eqz p4, :cond_17

    .line 20
    .line 21
    iget-wide p4, p4, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->unpackedBytes:J

    .line 22
    .line 23
    goto :goto_19

    .line 24
    :cond_17
    iget-wide p4, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->totalBytes:J

    .line 25
    .line 26
    :goto_19
    add-long/2addr p2, p4

    .line 27
    goto :goto_1d

    .line 28
    :cond_1b
    :goto_1b
    const-wide/16 p2, 0x0

    .line 29
    .line 30
    :goto_1d
    iget-wide p4, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cowBudget:J

    .line 31
    .line 32
    add-long/2addr p2, p4

    .line 33
    iget-wide p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->reserve:J

    .line 34
    .line 35
    add-long/2addr p2, p0

    .line 36
    return-wide p2
.end method

.method public static final requiresVivoMtkSatelliteGpsConfirmation(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z
    .registers 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_20

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDirection()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "cn_to_global"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_20

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/DeviceInfo;->getHasMtkSatelliteGpsRisk()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_20

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_20
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public static final vivoCnCameraCompletionBoot(Lcom/xuannguyen/cmtoppo/DeviceInfo;ZZ)Lcom/xuannguyen/cmtoppo/CompletionBoot;
    .registers 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_8

    .line 5
    .line 6
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->AwaitingReboot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_8
    const-string p1, "A"

    .line 10
    .line 11
    const-string v0, "B"

    .line 12
    .line 13
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 22
    .line 23
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1f

    .line 28
    .line 29
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1f
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->locked:Z

    .line 33
    .line 34
    if-eqz p1, :cond_4e

    .line 35
    .line 36
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->green:Z

    .line 37
    .line 38
    if-nez p1, :cond_28

    .line 39
    .line 40
    goto :goto_4e

    .line 41
    :cond_28
    if-nez p2, :cond_2d

    .line 42
    .line 43
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->AwaitingReboot:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2d
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 47
    .line 48
    if-nez p1, :cond_34

    .line 49
    .line 50
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->StartingTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_34
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->vivoOverseas:Ljava/lang/String;

    .line 54
    .line 55
    const-string p2, "yes"

    .line 56
    .line 57
    invoke-static {p1, p2}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_4b

    .line 62
    .line 63
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->region:Ljava/lang/String;

    .line 64
    .line 65
    const-string p1, "GLO"

    .line 66
    .line 67
    invoke-static {p0, p1}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-nez p0, :cond_4b

    .line 72
    .line 73
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_4b
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->BootedTarget:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_4e
    :goto_4e
    sget-object p0, Lcom/xuannguyen/cmtoppo/CompletionBoot;->NeedsSupport:Lcom/xuannguyen/cmtoppo/CompletionBoot;

    .line 80
    .line 81
    return-object p0
.end method

.method public static final vivoMtkMd1WarmingUp(Lcom/xuannguyen/cmtoppo/DeviceInfo;J)Z
    .registers 12

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, p1

    .line 7
    .line 8
    if-gtz v0, :cond_42

    .line 9
    .line 10
    const-wide/32 v0, 0x15f90

    .line 11
    .line 12
    .line 13
    cmp-long p1, p1, v0

    .line 14
    .line 15
    if-gez p1, :cond_42

    .line 16
    .line 17
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->mtkMd1Status:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    const-string v7, "sub_reset"

    .line 37
    .line 38
    const-string v8, "ready"

    .line 39
    .line 40
    const-string v0, ""

    .line 41
    .line 42
    const-string v1, "init"

    .line 43
    .line 44
    const-string v2, "bootup"

    .line 45
    .line 46
    const-string v3, "booting"

    .line 47
    .line 48
    const-string v4, "starting"

    .line 49
    .line 50
    const-string v5, "handshake"

    .line 51
    .line 52
    const-string v6, "reset"

    .line 53
    .line 54
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0

    .line 67
    :cond_42
    const/4 p0, 0x0

    .line 68
    return p0
.end method

.method public static final vivoPostOtaSlotSwitchAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Ljava/lang/String;)Z
    .registers 9

    .line 1
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_9

    .line 7
    .line 8
    goto/16 :goto_84

    .line 9
    .line 10
    :cond_9
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->region:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 13
    .line 14
    const-string v2, "GLO"

    .line 15
    .line 16
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_17

    .line 21
    .line 22
    goto/16 :goto_84

    .line 23
    .line 24
    :cond_17
    const-string v0, ".W20"

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-static {p0, v0, v2}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_22

    .line 32
    .line 33
    goto/16 :goto_84

    .line 34
    .line 35
    :cond_22
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {p0}, Landroidx/tracing/Trace;->parts(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const/4 v3, 0x0

    .line 44
    if-nez p0, :cond_2f

    .line 45
    .line 46
    :goto_2d
    move-object v0, v3

    .line 47
    goto :goto_7b

    .line 48
    :cond_2f
    invoke-static {p1}, Landroidx/tracing/Trace;->parts(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-nez p1, :cond_36

    .line 53
    .line 54
    goto :goto_2d

    .line 55
    :cond_36
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    move v4, v1

    .line 68
    :goto_43
    if-ge v4, v3, :cond_7b

    .line 69
    .line 70
    if-ltz v4, :cond_52

    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-ge v4, v5, :cond_52

    .line 77
    .line 78
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    goto :goto_53

    .line 83
    :cond_52
    move-object v5, v0

    .line 84
    :goto_53
    check-cast v5, Ljava/lang/Number;

    .line 85
    .line 86
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-ltz v4, :cond_66

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    if-ge v4, v6, :cond_66

    .line 97
    .line 98
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    goto :goto_67

    .line 103
    :cond_66
    move-object v6, v0

    .line 104
    :goto_67
    check-cast v6, Ljava/lang/Number;

    .line 105
    .line 106
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-eqz v5, :cond_78

    .line 115
    .line 116
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    goto :goto_7b

    .line 121
    :cond_78
    add-int/lit8 v4, v4, 0x1

    .line 122
    .line 123
    goto :goto_43

    .line 124
    :cond_7b
    :goto_7b
    if-eqz v0, :cond_84

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    if-lez p0, :cond_84

    .line 131
    .line 132
    return v2

    .line 133
    :cond_84
    :goto_84
    return v1
.end method
