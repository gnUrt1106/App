###### Class com.xuannguyen.cmtoppo.core.SimUpgrade (com.xuannguyen.cmtoppo.core.SimUpgrade)
.class public final Lcom/xuannguyen/cmtoppo/core/SimUpgrade;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final INSTANCE:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

.field public static final INSTANCE$1:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

.field public static final INSTANCE$2:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

.field public static final INSTANCE$3:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

.field public static final INSTANCE$4:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;


# direct methods
.method static synthetic constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->INSTANCE$1:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 7
    .line 8
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->INSTANCE$2:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 14
    .line 15
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->INSTANCE$3:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 21
    .line 22
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->INSTANCE$4:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 28
    .line 29
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 35
    .line 36
    return-void
.end method

.method public static applies(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_15

    .line 11
    .line 12
    const-string p0, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b"

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_15

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_15
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public static atomic(Ljava/io/File;Ljava/lang/String;)V
    .registers 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 214
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;[B)V

    return-void
.end method

.method public static atomic(Ljava/io/File;[B)V
    .registers 9

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const-string v2, "file"

    .line 17
    .line 18
    invoke-static {p0, v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->monitorFor(Ljava/io/File;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    monitor-enter v2

    .line 23
    :try_start_16
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 24
    .line 25
    .line 26
    new-instance v3, Ljava/io/File;

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    new-instance v6, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, "."

    .line 45
    .line 46
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v0, ".tmp"

    .line 53
    .line 54
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-direct {v3, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_3f
    .catchall {:try_start_16 .. :try_end_3f} :catchall_c4

    .line 62
    .line 63
    .line 64
    :try_start_3f
    new-instance v0, Ljava/io/FileOutputStream;

    .line 65
    .line 66
    invoke-direct {v0, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_44
    .catchall {:try_start_3f .. :try_end_44} :catchall_65

    .line 67
    .line 68
    .line 69
    :try_start_44
    invoke-virtual {v0, p1}, Ljava/io/FileOutputStream;->write([B)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Ljava/io/FileDescriptor;->sync()V
    :try_end_4e
    .catchall {:try_start_44 .. :try_end_4e} :catchall_c8

    .line 77
    .line 78
    .line 79
    :try_start_4e
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_51
    .catchall {:try_start_4e .. :try_end_51} :catchall_65

    .line 80
    .line 81
    .line 82
    :try_start_51
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    sget-object v4, Ljava/nio/file/StandardCopyOption;->REPLACE_EXISTING:Ljava/nio/file/StandardCopyOption;

    .line 91
    .line 92
    sget-object v5, Ljava/nio/file/StandardCopyOption;->ATOMIC_MOVE:Ljava/nio/file/StandardCopyOption;

    .line 93
    .line 94
    filled-new-array {v4, v5}, [Ljava/nio/file/CopyOption;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-static {p1, v0, v4}, Ljava/nio/file/Files;->move(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
    :try_end_64
    .catch Ljava/nio/file/AtomicMoveNotSupportedException; {:try_start_51 .. :try_end_64} :catch_6d
    .catch Ljava/nio/file/AccessDeniedException; {:try_start_51 .. :try_end_64} :catch_67
    .catchall {:try_start_51 .. :try_end_64} :catchall_65

    .line 99
    .line 100
    .line 101
    goto :goto_72

    .line 102
    :catchall_65
    move-exception p0

    .line 103
    goto :goto_cf

    .line 104
    :catch_67
    :try_start_67
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 105
    .line 106
    invoke-static {v3, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fallbackNonAtomicMoveOrCopy(Ljava/io/File;Ljava/io/File;)V

    .line 107
    .line 108
    .line 109
    goto :goto_72

    .line 110
    :catch_6d
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 111
    .line 112
    invoke-static {v3, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fallbackNonAtomicMoveOrCopy(Ljava/io/File;Ljava/io/File;)V
    :try_end_72
    .catchall {:try_start_67 .. :try_end_72} :catchall_65

    .line 113
    .line 114
    .line 115
    :goto_72
    const/4 p1, 0x1

    .line 116
    :try_start_73
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sget-object v4, Ljava/nio/file/StandardOpenOption;->READ:Ljava/nio/file/StandardOpenOption;

    .line 121
    .line 122
    filled-new-array {v4}, [Ljava/nio/file/OpenOption;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-static {v0, v4}, Ljava/nio/channels/FileChannel;->open(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/nio/channels/FileChannel;

    .line 127
    .line 128
    .line 129
    move-result-object v0
    :try_end_81
    .catch Ljava/nio/file/AccessDeniedException; {:try_start_73 .. :try_end_81} :catch_8f
    .catchall {:try_start_73 .. :try_end_81} :catchall_65

    .line 130
    :try_start_81
    invoke-virtual {v0, p1}, Ljava/nio/channels/FileChannel;->force(Z)V
    :try_end_84
    .catchall {:try_start_81 .. :try_end_84} :catchall_88

    .line 131
    .line 132
    .line 133
    :try_start_84
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_87
    .catch Ljava/nio/file/AccessDeniedException; {:try_start_84 .. :try_end_87} :catch_8f
    .catchall {:try_start_84 .. :try_end_87} :catchall_65

    .line 134
    .line 135
    .line 136
    goto :goto_8f

    .line 137
    :catchall_88
    move-exception v4

    .line 138
    :try_start_89
    throw v4
    :try_end_8a
    .catchall {:try_start_89 .. :try_end_8a} :catchall_8a

    .line 139
    :catchall_8a
    move-exception v5

    .line 140
    :try_start_8b
    invoke-static {v0, v4}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    throw v5
    :try_end_8f
    .catch Ljava/nio/file/AccessDeniedException; {:try_start_8b .. :try_end_8f} :catch_8f
    .catchall {:try_start_8b .. :try_end_8f} :catchall_65

    .line 144
    :catch_8f
    :goto_8f
    :try_start_8f
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    const-string v0, "engine-package.json"

    .line 152
    .line 153
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-eqz p0, :cond_c6

    .line 158
    .line 159
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 160
    .line 161
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->canonicalKey(Ljava/io/File;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->enginePackageCache:Ljava/util/concurrent/ConcurrentHashMap;

    .line 166
    .line 167
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    new-instance v1, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;

    .line 172
    .line 173
    const/16 v3, 0xb

    .line 174
    .line 175
    invoke-direct {v1, v3}, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;-><init>(B)V

    .line 176
    .line 177
    .line 178
    iput-object p0, v1, Landroidx/compose/material3/IconKt$$ExternalSyntheticLambda1;->f$0:Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 181
    .line 182
    .line 183
    new-instance p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;

    .line 184
    .line 185
    invoke-direct {p0, p1}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;-><init>(B)V

    .line 186
    .line 187
    .line 188
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda3;->f$0:Lkotlin/jvm/functions/Function1;

    .line 189
    .line 190
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 191
    .line 192
    .line 193
    invoke-interface {v0, p0}, Ljava/util/Collection;->removeIf(Ljava/util/function/Predicate;)Z
    :try_end_c3
    .catchall {:try_start_8f .. :try_end_c3} :catchall_c4

    .line 194
    .line 195
    .line 196
    goto :goto_c6

    .line 197
    :catchall_c4
    move-exception p0

    .line 198
    goto :goto_d3

    .line 199
    :cond_c6
    :goto_c6
    monitor-exit v2

    .line 200
    return-void

    .line 201
    :catchall_c8
    move-exception p0

    .line 202
    :try_start_c9
    throw p0
    :try_end_ca
    .catchall {:try_start_c9 .. :try_end_ca} :catchall_ca

    .line 203
    :catchall_ca
    move-exception p1

    .line 204
    :try_start_cb
    invoke-static {v0, p0}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 205
    .line 206
    .line 207
    throw p1
    :try_end_cf
    .catchall {:try_start_cb .. :try_end_cf} :catchall_65

    .line 208
    :goto_cf
    :try_start_cf
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 209
    .line 210
    .line 211
    throw p0
    :try_end_d3
    .catchall {:try_start_cf .. :try_end_d3} :catchall_c4

    .line 212
    :goto_d3
    monitor-exit v2

    .line 213
    throw p0
.end method

.method public static attributes(Ljava/io/File;)Lkotlin/Pair;
    .registers 15

    .line 1
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->stat(Ljava/io/File;)Landroid/system/StructStat;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_110

    .line 7
    .line 8
    iget v2, v0, Landroid/system/StructStat;->st_mode:I

    .line 9
    .line 10
    invoke-static {v2}, Landroid/system/OsConstants;->S_ISREG(I)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_10a

    .line 15
    .line 16
    iget-wide v2, v0, Landroid/system/StructStat;->st_nlink:J

    .line 17
    .line 18
    const-wide/16 v4, 0x1

    .line 19
    .line 20
    cmp-long v2, v2, v4

    .line 21
    .line 22
    if-nez v2, :cond_10a

    .line 23
    .line 24
    iget-wide v2, v0, Landroid/system/StructStat;->st_size:J

    .line 25
    .line 26
    cmp-long v0, v4, v2

    .line 27
    .line 28
    if-gtz v0, :cond_10a

    .line 29
    .line 30
    const-wide/32 v4, 0x100001

    .line 31
    .line 32
    .line 33
    cmp-long v0, v2, v4

    .line 34
    .line 35
    if-gez v0, :cond_10a

    .line 36
    .line 37
    new-instance v2, Ljava/io/FileInputStream;

    .line 38
    .line 39
    invoke-direct {v2, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 40
    .line 41
    .line 42
    :try_start_29
    const-string p0, "android.util.Xml"

    .line 43
    .line 44
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const-string v0, "resolvePullParser"

    .line 49
    .line 50
    const-class v3, Ljava/io/InputStream;

    .line 51
    .line 52
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {p0, v0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, v1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    check-cast p0, Lorg/xmlpull/v1/XmlPullParser;

    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    new-array v3, v0, [Lkotlin/Pair;

    .line 75
    .line 76
    new-instance v4, Ljava/util/TreeMap;

    .line 77
    .line 78
    invoke-direct {v4}, Ljava/util/TreeMap;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-static {v4, v3}, Lkotlin/collections/MapsKt__MapsKt;->putAll(Ljava/util/AbstractMap;[Lkotlin/Pair;)V

    .line 82
    .line 83
    .line 84
    new-array v3, v0, [Ljava/lang/Integer;

    .line 85
    .line 86
    new-instance v5, Ljava/util/TreeSet;

    .line 87
    .line 88
    invoke-direct {v5}, Ljava/util/TreeSet;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-static {v3, v5}, Lkotlin/collections/ArraysKt;->toCollection([Ljava/lang/Object;Ljava/util/AbstractSet;)V

    .line 92
    .line 93
    .line 94
    :cond_5d
    :goto_5d
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 95
    .line 96
    .line 97
    move-result v3
    :try_end_61
    .catchall {:try_start_29 .. :try_end_61} :catchall_b7

    .line 98
    const-string v6, "Check failed."

    .line 99
    .line 100
    const/4 v7, 0x1

    .line 101
    if-eq v3, v7, :cond_f3

    .line 102
    .line 103
    :try_start_66
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    const/4 v8, 0x2

    .line 108
    if-ne v3, v8, :cond_5d

    .line 109
    .line 110
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 111
    .line 112
    .line 113
    move-result v3
    :try_end_71
    .catchall {:try_start_66 .. :try_end_71} :catchall_b7

    .line 114
    const-string v9, "user"

    .line 115
    .line 116
    if-ne v3, v7, :cond_c2

    .line 117
    .line 118
    :try_start_75
    const-string v0, "users"

    .line 119
    .line 120
    filled-new-array {v0, v9}, [Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_bc

    .line 137
    .line 138
    const-string v8, "id"

    .line 139
    .line 140
    const-string v9, "serialNumber"

    .line 141
    .line 142
    const-string v10, "type"

    .line 143
    .line 144
    const-string v11, "profileGroupId"

    .line 145
    .line 146
    const-string v12, "partial"

    .line 147
    .line 148
    const-string v13, "preCreated"

    .line 149
    .line 150
    filled-new-array/range {v8 .. v13}, [Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    :cond_a1
    :goto_a1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    if-eqz v3, :cond_ba

    .line 167
    .line 168
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    check-cast v3, Ljava/lang/String;

    .line 173
    .line 174
    invoke-interface {p0, v1, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    if-eqz v6, :cond_a1

    .line 179
    .line 180
    invoke-virtual {v4, v3, v6}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    goto :goto_a1

    .line 184
    :catchall_b7
    move-exception v0

    .line 185
    move-object p0, v0

    .line 186
    goto :goto_104

    .line 187
    :cond_ba
    move v0, v7

    .line 188
    goto :goto_5d

    .line 189
    :cond_bc
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 190
    .line 191
    invoke-direct {p0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw p0

    .line 195
    :cond_c2
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-ne v3, v8, :cond_5d

    .line 200
    .line 201
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    if-eqz v3, :cond_5d

    .line 210
    .line 211
    const-string v3, "id"

    .line 212
    .line 213
    invoke-interface {p0, v1, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-virtual {v5, v3}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    if-eqz v3, :cond_eb

    .line 233
    .line 234
    goto/16 :goto_5d

    .line 235
    .line 236
    :cond_eb
    const-string p0, "CMT_USERS_DUPLICATE_METADATA"

    .line 237
    .line 238
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 239
    .line 240
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    throw v0

    .line 244
    :cond_f3
    if-eqz v0, :cond_fe

    .line 245
    .line 246
    new-instance p0, Lkotlin/Pair;

    .line 247
    .line 248
    invoke-direct {p0, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_fa
    .catchall {:try_start_75 .. :try_end_fa} :catchall_b7

    .line 249
    .line 250
    .line 251
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V

    .line 252
    .line 253
    .line 254
    return-object p0

    .line 255
    :cond_fe
    :try_start_fe
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 256
    .line 257
    invoke-direct {p0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    throw p0
    :try_end_104
    .catchall {:try_start_fe .. :try_end_104} :catchall_b7

    .line 261
    :goto_104
    :try_start_104
    throw p0
    :try_end_105
    .catchall {:try_start_104 .. :try_end_105} :catchall_105

    .line 262
    :catchall_105
    move-exception v0

    .line 263
    invoke-static {v2, p0}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 264
    .line 265
    .line 266
    throw v0

    .line 267
    :cond_10a
    const-string p0, "CMT_USERS_METADATA_TYPE"

    .line 268
    .line 269
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    return-object v1

    .line 273
    :cond_110
    const-string p0, "CMT_USERS_METADATA_MISSING"

    .line 274
    .line 275
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    return-object v1
.end method

.method public static awaitingCommitAutoRetire$default(Ljava/io/File;)Z
    .registers 7

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->cleanup(Ljava/io/File;)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_e

    .line 13
    .line 14
    goto :goto_54

    .line 15
    :cond_e
    new-instance v2, Ljava/io/File;

    .line 16
    .line 17
    const-string v3, "auto-retire-root.v1"

    .line 18
    .line 19
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Ljava/io/File;

    .line 23
    .line 24
    const-string v4, "done"

    .line 25
    .line 26
    invoke-direct {v3, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 34
    .line 35
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-static {p0, v4}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_2d

    .line 44
    .line 45
    goto :goto_54

    .line 46
    :cond_2d
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {p0, v2}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-nez p0, :cond_3c

    .line 59
    .line 60
    goto :goto_54

    .line 61
    :cond_3c
    invoke-virtual {v3}, Ljava/io/File;->lastModified()J

    .line 62
    .line 63
    .line 64
    move-result-wide v2

    .line 65
    const-wide/16 v4, 0x0

    .line 66
    .line 67
    cmp-long p0, v2, v4

    .line 68
    .line 69
    if-gtz p0, :cond_47

    .line 70
    .line 71
    goto :goto_54

    .line 72
    :cond_47
    sub-long/2addr v0, v2

    .line 73
    cmp-long p0, v4, v0

    .line 74
    .line 75
    if-gtz p0, :cond_54

    .line 76
    .line 77
    const-wide/16 v2, 0x1f40

    .line 78
    .line 79
    cmp-long p0, v0, v2

    .line 80
    .line 81
    if-gez p0, :cond_54

    .line 82
    .line 83
    const/4 p0, 0x1

    .line 84
    return p0

    .line 85
    :cond_54
    :goto_54
    const/4 p0, 0x0

    .line 86
    return p0
.end method

.method public static canMutateWire(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;)Z
    .registers 15

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 6
    .line 7
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 12
    .line 13
    .line 14
    move-result v0
    :try_end_e
    .catchall {:try_start_0 .. :try_end_e} :catchall_78

    .line 15
    const-string v1, "Failed requirement."

    .line 16
    .line 17
    if-eqz v0, :cond_72

    .line 18
    .line 19
    :try_start_12
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 20
    .line 21
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 22
    .line 23
    const-string v7, ""

    .line 24
    .line 25
    const/4 v11, 0x0

    .line 26
    const/16 v12, 0xfef

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v10, 0x0

    .line 35
    invoke-direct/range {v2 .. v12}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 36
    .line 37
    .line 38
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->hasEngineJournal:Z

    .line 47
    .line 48
    if-nez v0, :cond_6c

    .line 49
    .line 50
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->BASE_FORBIDDEN_MARKERS:Ljava/util/List;

    .line 51
    .line 52
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;->extraForbiddenMarkers:Ljava/util/List;

    .line 53
    .line 54
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    const/4 v1, 0x1

    .line 63
    if-eqz v0, :cond_41

    .line 64
    .line 65
    goto :goto_67

    .line 66
    :cond_41
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const/4 v2, 0x0

    .line 71
    move v3, v2

    .line 72
    :cond_47
    if-ge v3, v0, :cond_67

    .line 73
    .line 74
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    add-int/lit8 v3, v3, 0x1

    .line 79
    .line 80
    check-cast v4, Ljava/lang/String;

    .line 81
    .line 82
    new-instance v5, Ljava/io/File;

    .line 83
    .line 84
    invoke-direct {v5, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    sget-object v5, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 92
    .line 93
    filled-new-array {v5}, [Ljava/nio/file/LinkOption;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-static {v4, v5}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_47

    .line 102
    .line 103
    move v1, v2

    .line 104
    :cond_67
    :goto_67
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    goto :goto_7e

    .line 109
    :cond_6c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 110
    .line 111
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p0

    .line 115
    :cond_72
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 116
    .line 117
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p0
    :try_end_78
    .catchall {:try_start_12 .. :try_end_78} :catchall_78

    .line 121
    :catchall_78
    move-exception v0

    .line 122
    move-object p0, v0

    .line 123
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    :goto_7e
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 128
    .line 129
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 130
    .line 131
    if-eqz v0, :cond_85

    .line 132
    .line 133
    move-object p0, p1

    .line 134
    :cond_85
    check-cast p0, Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    .line 138
    .line 139
    move-result p0

    .line 140
    return p0
.end method

.method public static canPrepareRootWithoutWorker(Ljava/io/File;I)Z
    .registers 14

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 2
    .line 3
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 4
    .line 5
    const/4 v10, 0x0

    .line 6
    const/16 v11, 0xffb

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x0

    .line 15
    move v4, p1

    .line 16
    invoke-direct/range {v1 .. v11}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0, v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->UNSTARTED:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 28
    .line 29
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->PRE_WRITE_RETRYABLE:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 30
    .line 31
    filled-new-array {p1, v0}, [Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->stage:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 40
    .line 41
    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_4d

    .line 46
    .line 47
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->cleanRecovery:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isRetryableAbortOrReboot()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_4d

    .line 54
    .line 55
    iget-boolean p1, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->engineOwned:Z

    .line 56
    .line 57
    if-nez p1, :cond_4b

    .line 58
    .line 59
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->rebootedByBootCount:Ljava/lang/Boolean;

    .line 60
    .line 61
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 62
    .line 63
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4b

    .line 68
    .line 69
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->worker:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 70
    .line 71
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 72
    .line 73
    if-eq p0, p1, :cond_4b

    .line 74
    .line 75
    goto :goto_4d

    .line 76
    :cond_4b
    const/4 p0, 0x0

    .line 77
    return p0

    .line 78
    :cond_4d
    :goto_4d
    const/4 p0, 0x1

    .line 79
    return p0
.end method

.method public static canRestagePaidPreWritePackage(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 15

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    :try_start_6
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_73

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->copiesDevice:Z

    .line 15
    .line 16
    if-eqz v0, :cond_12

    .line 17
    .line 18
    goto :goto_73

    .line 19
    :cond_12
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 20
    .line 21
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 22
    .line 23
    const-string v7, ""

    .line 24
    .line 25
    const/4 v11, 0x0

    .line 26
    const/16 v12, 0xfee

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v10, 0x0

    .line 34
    move-object v3, p0

    .line 35
    invoke-direct/range {v2 .. v12}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {p0}, Lkotlin/UnsignedKt;->getFacts(Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-boolean v2, v2, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isDirectory:Z

    .line 56
    .line 57
    if-eqz v2, :cond_73

    .line 58
    .line 59
    invoke-static {p0}, Lkotlin/UnsignedKt;->getFacts(Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const-string v4, "service.json"

    .line 64
    .line 65
    invoke-virtual {v2, v4}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_73

    .line 70
    .line 71
    invoke-static {p0}, Lkotlin/UnsignedKt;->getFacts(Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->profileSha:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_73

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-nez v0, :cond_59

    .line 88
    .line 89
    goto :goto_73

    .line 90
    :cond_59
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 91
    .line 92
    invoke-direct {v2, v3, v0}, Lcom/xuannguyen/cmtoppo/core/JobStore;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/core/JobStore;->current()Ljava/io/File;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_73

    .line 104
    .line 105
    invoke-virtual {v2, p1, v1}, Lcom/xuannguyen/cmtoppo/core/JobStore;->packageReady(Ljava/io/File;Z)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_6f

    .line 110
    .line 111
    goto :goto_73

    .line 112
    :cond_6f
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->getCanRestagePaidPackage()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    :cond_73
    :goto_73
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 117
    .line 118
    .line 119
    move-result-object p0
    :try_end_77
    .catchall {:try_start_6 .. :try_end_77} :catchall_78

    .line 120
    goto :goto_7e

    .line 121
    :catchall_78
    move-exception v0

    .line 122
    move-object p0, v0

    .line 123
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    :goto_7e
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 128
    .line 129
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 130
    .line 131
    if-eqz v0, :cond_85

    .line 132
    .line 133
    move-object p0, p1

    .line 134
    :cond_85
    check-cast p0, Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    .line 138
    .line 139
    move-result p0

    .line 140
    return p0
.end method

.method public static cancelled(Ljava/io/File;)Z
    .registers 13

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 5
    .line 6
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 7
    .line 8
    const/4 v10, 0x0

    .line 9
    const/16 v11, 0xfef

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const-string v6, ""

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v9, 0x0

    .line 20
    invoke-direct/range {v1 .. v11}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0, v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->engineCancelled:Z

    .line 32
    .line 33
    return p0
.end method

.method public static canonicalKey(Ljava/io/File;)Ljava/lang/String;
    .registers 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_4
    .catchall {:try_start_0 .. :try_end_4} :catchall_5

    .line 5
    goto :goto_a

    .line 6
    :catchall_5
    move-exception v0

    .line 7
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_a
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-nez v1, :cond_11

    .line 16
    .line 17
    goto :goto_15

    .line 18
    :cond_11
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    return-object v0
.end method

.method public static cleanup(Ljava/io/File;)Lorg/json/JSONObject;
    .registers 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_3
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    const-string v1, "root-cleanup.json"

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 16
    .line 17
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {p0, v1}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_36

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    const-wide/16 v3, 0x1

    .line 32
    .line 33
    cmp-long p0, v3, v1

    .line 34
    .line 35
    if-gtz p0, :cond_36

    .line 36
    .line 37
    const-wide/16 v3, 0x1001

    .line 38
    .line 39
    cmp-long p0, v1, v3

    .line 40
    .line 41
    if-gez p0, :cond_36

    .line 42
    .line 43
    new-instance p0, Lorg/json/JSONObject;

    .line 44
    .line 45
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 46
    .line 47
    invoke-static {v0, v1}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {p0, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_43

    .line 55
    :cond_36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v0, "Check failed."

    .line 58
    .line 59
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0
    :try_end_3e
    .catchall {:try_start_3 .. :try_end_3e} :catchall_3e

    .line 63
    :catchall_3e
    move-exception p0

    .line 64
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    :goto_43
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 69
    .line 70
    if-eqz v0, :cond_48

    .line 71
    .line 72
    const/4 p0, 0x0

    .line 73
    :cond_48
    check-cast p0, Lorg/json/JSONObject;

    .line 74
    .line 75
    return-object p0
.end method

.method public static cleanupOf(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;
    .registers 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, ""

    .line 3
    .line 4
    if-nez p1, :cond_16

    .line 5
    .line 6
    if-nez p0, :cond_8

    .line 7
    .line 8
    move-object p0, v1

    .line 9
    :cond_8
    const-string p1, "K\u00eanh root \u0111\u00f3ng"

    .line 10
    .line 11
    invoke-static {p0, p1, v0}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_13

    .line 16
    .line 17
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;->Unconfirmed:Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_13
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;->Done:Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_16
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;

    .line 24
    .line 25
    const/16 v2, 0x9

    .line 26
    .line 27
    invoke-direct {p0, v2}, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;-><init>(B)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, p0}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p0}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2c

    .line 43
    .line 44
    goto :goto_4e

    .line 45
    :cond_2c
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :cond_30
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_4e

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Ljava/lang/Throwable;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-nez v2, :cond_43

    .line 66
    .line 67
    move-object v2, v1

    .line 68
    :cond_43
    const-string v3, "CMT_TEMP_ROOT"

    .line 69
    .line 70
    invoke-static {v2, v3, v0}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_30

    .line 75
    .line 76
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;->Failed:Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;

    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_4e
    :goto_4e
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_55

    .line 84
    .line 85
    goto :goto_70

    .line 86
    :cond_55
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    :cond_59
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_70

    .line 95
    .line 96
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Ljava/lang/Throwable;

    .line 101
    .line 102
    instance-of v0, p1, Landroid/os/RemoteException;

    .line 103
    .line 104
    if-nez v0, :cond_6d

    .line 105
    .line 106
    instance-of p1, p1, Ljava/io/IOException;

    .line 107
    .line 108
    if-eqz p1, :cond_59

    .line 109
    .line 110
    :cond_6d
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;->Unconfirmed:Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_70
    :goto_70
    const/4 p0, 0x0

    .line 114
    return-object p0
.end method

.method public static cleanupSettled(Ljava/io/File;)Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->cleanup(Ljava/io/File;)Lorg/json/JSONObject;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_10

    .line 9
    .line 10
    const-string v0, "outcome"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    goto :goto_11

    .line 17
    :cond_10
    const/4 p0, 0x0

    .line 18
    :goto_11
    const-string v0, "DONE"

    .line 19
    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public static clearPersistedRfAiSummary(Ljava/io/File;)V
    .registers 3

    .line 1
    if-nez p0, :cond_3

    .line 2
    .line 3
    return-void

    .line 4
    :cond_3
    :try_start_3
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    const-string v1, "vivo-rf-ai-summary.json"

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z
    :try_end_11
    .catchall {:try_start_3 .. :try_end_11} :catchall_12

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_12
    move-exception p0

    .line 20
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static collect(I)Lorg/json/JSONObject;
    .registers 11

    const/16 v0, 0xa

    .line 3373
    const-string v1, "CMT_USERS_SYSTEM_SPACE_IDENTITY"

    const/4 v2, 0x0

    if-gt v0, p0, :cond_f6

    const/16 v0, 0x3e3

    if-ge p0, v0, :cond_f6

    .line 3374
    const-string v0, "com.oplus.multiuser.OplusMultiUserManager"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 3375
    const-string v3, "getInstance"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 3376
    const-string v4, "getMultiSystemUserId"

    invoke-virtual {v0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 3377
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    filled-new-array {v5}, [Ljava/lang/Class;

    move-result-object v5

    const-string v6, "isMultiSystemUserId"

    invoke-virtual {v0, v6, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-ne v4, p0, :cond_f2

    if-eqz v0, :cond_f2

    .line 3378
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 3379
    const-string v3, "/data/user_de/"

    .line 3380
    invoke-static {p0, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 3381
    const-string v5, "/data/system_de/"

    .line 3382
    invoke-static {p0, v5}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 3383
    filled-new-array {v3, p0}, [Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_70
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 3384
    :try_start_7c
    invoke-static {v3}, Landroid/system/Os;->lstat(Ljava/lang/String;)Landroid/system/StructStat;

    move-result-object v5
    :try_end_80
    .catch Landroid/system/ErrnoException; {:try_start_7c .. :try_end_80} :catch_81

    goto :goto_89

    :catch_81
    move-exception v5

    .line 3385
    iget v6, v5, Landroid/system/ErrnoException;->errno:I

    sget v7, Landroid/system/OsConstants;->ENOENT:I

    if-ne v6, v7, :cond_c2

    move-object v5, v2

    :goto_89
    if-eqz v5, :cond_bc

    .line 3386
    iget v6, v5, Landroid/system/StructStat;->st_mode:I

    invoke-static {v6}, Landroid/system/OsConstants;->S_ISDIR(I)Z

    move-result v6

    if-eqz v6, :cond_bc

    .line 3387
    new-instance v6, Lorg/json/JSONArray;

    iget-wide v7, v5, Landroid/system/StructStat;->st_ino:J

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    iget v8, v5, Landroid/system/StructStat;->st_mode:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget v9, v5, Landroid/system/StructStat;->st_uid:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    iget v5, v5, Landroid/system/StructStat;->st_gid:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v3, v7, v8, v9, v5}, [Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-direct {v6, v3}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1, v6}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_70

    .line 3388
    :cond_bc
    const-string p0, "CMT_USERS_SYSTEM_SPACE_STORAGE"

    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    return-object v2

    .line 3389
    :cond_c2
    throw v5

    .line 3390
    :cond_c3
    new-instance p0, Lorg/json/JSONObject;

    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "designated"

    invoke-virtual {p0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object p0

    const-string v2, "confirmed"

    invoke-virtual {p0, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object p0

    .line 3391
    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    move-result-object v0

    const-string v1, "storageSha256"

    invoke-virtual {p0, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0

    .line 3392
    :cond_f2
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    return-object v2

    .line 3393
    :cond_f6
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    return-object v2
.end method

.method public static collect(Ljava/lang/String;Z)Lorg/json/JSONObject;
    .registers 55

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "all_private_v1"

    .line 5
    .line 6
    const-string v1, "data_apps_v1"

    .line 7
    .line 8
    const-string v2, "data_apps_user_v2"

    .line 9
    .line 10
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    move-object/from16 v3, p0

    .line 19
    .line 20
    invoke-interface {v1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v4, 0x0

    .line 25
    if-eqz v1, :cond_d24

    .line 26
    .line 27
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_d1c

    .line 32
    .line 33
    const-string v1, "android.os.ServiceManager"

    .line 34
    .line 35
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-class v5, Ljava/lang/String;

    .line 40
    .line 41
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    const-string v6, "getService"

    .line 46
    .line 47
    invoke-virtual {v1, v6, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-string v5, "user"

    .line 52
    .line 53
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-virtual {v1, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-string v6, "android.os.IUserManager$Stub"

    .line 62
    .line 63
    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    const-class v7, Landroid/os/IBinder;

    .line 68
    .line 69
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    const-string v8, "asInterface"

    .line 74
    .line 75
    invoke-virtual {v6, v8, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v6, v4, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    const-string v6, "Required value was null."

    .line 88
    .line 89
    if-eqz v1, :cond_d15

    .line 90
    .line 91
    const-string v7, "android.os.IUserManager"

    .line 92
    .line 93
    invoke-static {v7}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    const-string v8, "getUsers"

    .line 98
    .line 99
    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 100
    .line 101
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    :try_start_67
    filled-new-array {v9}, [Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    invoke-virtual {v7, v8, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 109
    .line 110
    .line 111
    move-result-object v8
    :try_end_6f
    .catch Ljava/lang/NoSuchMethodException; {:try_start_67 .. :try_end_6f} :catch_70

    .line 112
    goto :goto_78

    .line 113
    :catch_70
    filled-new-array {v9, v9, v9}, [Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    invoke-virtual {v7, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    :goto_78
    const/4 v9, 0x0

    .line 122
    invoke-static {v8, v1, v9}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->userIds$read(Ljava/lang/reflect/Method;Ljava/lang/Object;Z)Ljava/util/Set;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    const/4 v11, 0x1

    .line 127
    invoke-static {v8, v1, v11}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->userIds$read(Ljava/lang/reflect/Method;Ljava/lang/Object;Z)Ljava/util/Set;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    move-object v12, v8

    .line 132
    check-cast v12, Ljava/util/Collection;

    .line 133
    .line 134
    invoke-interface {v10, v12}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 135
    .line 136
    .line 137
    move-result v12

    .line 138
    if-eqz v12, :cond_d0d

    .line 139
    .line 140
    check-cast v10, Ljava/util/Set;

    .line 141
    .line 142
    check-cast v8, Ljava/util/Set;

    .line 143
    .line 144
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 145
    .line 146
    const-string v13, "--all"

    .line 147
    .line 148
    const-string v14, "-v"

    .line 149
    .line 150
    const-string v15, "/system/bin/cmd"

    .line 151
    .line 152
    const-string v9, "list"

    .line 153
    .line 154
    filled-new-array {v15, v5, v9, v13, v14}, [Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v12, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$app([Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    new-instance v9, Lkotlin/text/Regex;

    .line 163
    .line 164
    const-string v12, "(?m)^([0-9]+) users:$"

    .line 165
    .line 166
    invoke-direct {v9, v12}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v9, v5}, Lkotlin/text/Regex;->findAll$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/sequences/GeneratorSequence;

    .line 170
    .line 171
    .line 172
    move-result-object v9

    .line 173
    invoke-static {v9}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    const-string v13, "Check failed."

    .line 182
    .line 183
    if-ne v12, v11, :cond_d07

    .line 184
    .line 185
    new-instance v12, Lkotlin/text/Regex;

    .line 186
    .line 187
    const-string v14, "(?m)^([0-9]+): id=([0-9]+), name=.*$"

    .line 188
    .line 189
    invoke-direct {v12, v14}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-static {v12, v5}, Lkotlin/text/Regex;->findAll$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/sequences/GeneratorSequence;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    new-instance v12, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;

    .line 197
    .line 198
    const/16 v14, 0xc

    .line 199
    .line 200
    invoke-direct {v12, v14}, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;-><init>(B)V

    .line 201
    .line 202
    .line 203
    invoke-static {v5, v12}, Lkotlin/sequences/SequencesKt;->map(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/GeneratorSequence;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    invoke-static {v5}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->single(Ljava/util/List;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v9

    .line 219
    check-cast v9, Lkotlin/text/MatcherMatchResult;

    .line 220
    .line 221
    invoke-virtual {v9}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object v9

    .line 225
    check-cast v9, Lkotlin/collections/ReversedListReadOnly;

    .line 226
    .line 227
    invoke-virtual {v9, v11}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    check-cast v9, Ljava/lang/String;

    .line 232
    .line 233
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    if-ne v12, v9, :cond_d01

    .line 238
    .line 239
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    .line 240
    .line 241
    .line 242
    move-result-object v9

    .line 243
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 244
    .line 245
    .line 246
    move-result v9

    .line 247
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 248
    .line 249
    .line 250
    move-result v12

    .line 251
    if-ne v9, v12, :cond_d01

    .line 252
    .line 253
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    new-instance v9, Ljava/util/ArrayList;

    .line 258
    .line 259
    invoke-static {v5}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 260
    .line 261
    .line 262
    move-result v12

    .line 263
    invoke-direct {v9, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 264
    .line 265
    .line 266
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    :goto_10d
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 271
    .line 272
    .line 273
    move-result v12

    .line 274
    sget-object v14, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 275
    .line 276
    if-eqz v12, :cond_141

    .line 277
    .line 278
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v12

    .line 282
    check-cast v12, Ljava/lang/Number;

    .line 283
    .line 284
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 285
    .line 286
    .line 287
    move-result v12

    .line 288
    const-string v15, "getUserInfo"

    .line 289
    .line 290
    filled-new-array {v14}, [Ljava/lang/Class;

    .line 291
    .line 292
    .line 293
    move-result-object v14

    .line 294
    invoke-virtual {v7, v15, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 295
    .line 296
    .line 297
    move-result-object v14

    .line 298
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v12

    .line 302
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v12

    .line 306
    invoke-virtual {v14, v1, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v12

    .line 310
    if-eqz v12, :cond_13b

    .line 311
    .line 312
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    goto :goto_10d

    .line 316
    :cond_13b
    const-string v0, "CMT_USERS_USERINFO_MISSING"

    .line 317
    .line 318
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    return-object v4

    .line 322
    :cond_141
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 323
    .line 324
    .line 325
    move-result v5

    .line 326
    if-gt v11, v5, :cond_cfb

    .line 327
    .line 328
    const/16 v12, 0x11

    .line 329
    .line 330
    if-ge v5, v12, :cond_cfb

    .line 331
    .line 332
    new-instance v5, Ljava/util/ArrayList;

    .line 333
    .line 334
    invoke-static {v9}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 335
    .line 336
    .line 337
    move-result v12

    .line 338
    invoke-direct {v5, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 342
    .line 343
    .line 344
    move-result v12

    .line 345
    const/4 v13, 0x0

    .line 346
    :goto_159
    const-string v15, "id"

    .line 347
    .line 348
    if-ge v13, v12, :cond_17a

    .line 349
    .line 350
    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v11

    .line 354
    add-int/lit8 v13, v13, 0x1

    .line 355
    .line 356
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    invoke-virtual {v4, v15}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    invoke-virtual {v4, v11}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v4

    .line 368
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    .line 370
    .line 371
    check-cast v4, Ljava/lang/Integer;

    .line 372
    .line 373
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    const/4 v4, 0x0

    .line 377
    const/4 v11, 0x1

    .line 378
    goto :goto_159

    .line 379
    :cond_17a
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 380
    .line 381
    .line 382
    move-result-object v4

    .line 383
    move-object v5, v10

    .line 384
    check-cast v5, Ljava/util/Collection;

    .line 385
    .line 386
    invoke-interface {v4, v5}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 387
    .line 388
    .line 389
    move-result v5

    .line 390
    if-eqz v5, :cond_cf3

    .line 391
    .line 392
    new-instance v5, Ljava/io/File;

    .line 393
    .line 394
    const-string v11, "/data/system/users/userlist.xml"

    .line 395
    .line 396
    invoke-direct {v5, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->attributes(Ljava/io/File;)Lkotlin/Pair;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    iget-object v5, v5, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 404
    .line 405
    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    if-eqz v5, :cond_cf3

    .line 410
    .line 411
    const-string v5, "android.app.AppGlobals"

    .line 412
    .line 413
    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 414
    .line 415
    .line 416
    move-result-object v5

    .line 417
    const-string v11, "getPackageManager"

    .line 418
    .line 419
    const/4 v12, 0x0

    .line 420
    invoke-virtual {v5, v11, v12}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 421
    .line 422
    .line 423
    move-result-object v5

    .line 424
    invoke-virtual {v5, v12, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v5

    .line 428
    if-eqz v5, :cond_ceb

    .line 429
    .line 430
    new-instance v11, Lorg/json/JSONArray;

    .line 431
    .line 432
    invoke-direct {v11}, Lorg/json/JSONArray;-><init>()V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 436
    .line 437
    .line 438
    move-result v12

    .line 439
    const/4 v13, 0x0

    .line 440
    :goto_1b7
    const/16 v18, 0x40

    .line 441
    .line 442
    const-string v3, "/data/system/users/"

    .line 443
    .line 444
    move-object/from16 v19, v14

    .line 445
    .line 446
    const-string v14, ".xml"

    .line 447
    .line 448
    if-ge v13, v12, :cond_81b

    .line 449
    .line 450
    move/from16 v21, v12

    .line 451
    .line 452
    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v12

    .line 456
    add-int/lit8 v13, v13, 0x1

    .line 457
    .line 458
    move-object/from16 v22, v9

    .line 459
    .line 460
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 461
    .line 462
    .line 463
    move-result-object v9

    .line 464
    invoke-virtual {v9, v15}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 465
    .line 466
    .line 467
    move-result-object v9

    .line 468
    invoke-virtual {v9, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v9

    .line 472
    move/from16 v23, v13

    .line 473
    .line 474
    instance-of v13, v9, Ljava/lang/Integer;

    .line 475
    .line 476
    if-eqz v13, :cond_1e0

    .line 477
    .line 478
    check-cast v9, Ljava/lang/Integer;

    .line 479
    .line 480
    goto :goto_1e1

    .line 481
    :cond_1e0
    const/4 v9, 0x0

    .line 482
    :goto_1e1
    const-string v13, "CMT_USERS_FIELD_INVALID"

    .line 483
    .line 484
    if-eqz v9, :cond_813

    .line 485
    .line 486
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 487
    .line 488
    .line 489
    move-result v9

    .line 490
    move-object/from16 v24, v13

    .line 491
    .line 492
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 493
    .line 494
    .line 495
    move-result-object v13

    .line 496
    move-object/from16 v25, v6

    .line 497
    .line 498
    const-string v6, "serialNumber"

    .line 499
    .line 500
    invoke-virtual {v13, v6}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 501
    .line 502
    .line 503
    move-result-object v13

    .line 504
    invoke-virtual {v13, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v13

    .line 508
    move-object/from16 v26, v4

    .line 509
    .line 510
    instance-of v4, v13, Ljava/lang/Number;

    .line 511
    .line 512
    if-eqz v4, :cond_205

    .line 513
    .line 514
    move-object v4, v13

    .line 515
    check-cast v4, Ljava/lang/Number;

    .line 516
    .line 517
    goto :goto_206

    .line 518
    :cond_205
    const/4 v4, 0x0

    .line 519
    :goto_206
    if-eqz v4, :cond_80d

    .line 520
    .line 521
    move-object/from16 v27, v10

    .line 522
    .line 523
    move-object v13, v11

    .line 524
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 525
    .line 526
    .line 527
    move-result-wide v10

    .line 528
    const-string v4, "userType"

    .line 529
    .line 530
    move-object/from16 v28, v13

    .line 531
    .line 532
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 533
    .line 534
    .line 535
    move-result-object v13

    .line 536
    invoke-virtual {v13, v4}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 537
    .line 538
    .line 539
    move-result-object v4

    .line 540
    invoke-virtual {v4, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v4

    .line 544
    instance-of v13, v4, Ljava/lang/String;

    .line 545
    .line 546
    if-eqz v13, :cond_226

    .line 547
    .line 548
    check-cast v4, Ljava/lang/String;

    .line 549
    .line 550
    goto :goto_227

    .line 551
    :cond_226
    const/4 v4, 0x0

    .line 552
    :goto_227
    if-eqz v4, :cond_807

    .line 553
    .line 554
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 555
    .line 556
    .line 557
    move-result-object v13

    .line 558
    move-object/from16 v29, v6

    .line 559
    .line 560
    const-string v6, "profileGroupId"

    .line 561
    .line 562
    invoke-virtual {v13, v6}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 563
    .line 564
    .line 565
    move-result-object v13

    .line 566
    invoke-virtual {v13, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v13

    .line 570
    move-object/from16 v30, v6

    .line 571
    .line 572
    instance-of v6, v13, Ljava/lang/Integer;

    .line 573
    .line 574
    if-eqz v6, :cond_243

    .line 575
    .line 576
    move-object v6, v13

    .line 577
    check-cast v6, Ljava/lang/Integer;

    .line 578
    .line 579
    goto :goto_244

    .line 580
    :cond_243
    const/4 v6, 0x0

    .line 581
    :goto_244
    if-eqz v6, :cond_801

    .line 582
    .line 583
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 584
    .line 585
    .line 586
    move-result v6

    .line 587
    new-instance v13, Ljava/io/File;

    .line 588
    .line 589
    invoke-static {v3, v9, v14}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v3

    .line 593
    invoke-direct {v13, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    invoke-static {v13}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->attributes(Ljava/io/File;)Lkotlin/Pair;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    iget-object v3, v3, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 601
    .line 602
    check-cast v3, Ljava/util/Map;

    .line 603
    .line 604
    const/4 v13, 0x1

    .line 605
    invoke-static {v9, v5, v13}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packages(ILjava/lang/Object;Z)Ljava/util/List;

    .line 606
    .line 607
    .line 608
    move-result-object v14

    .line 609
    new-instance v13, Ljava/util/ArrayList;

    .line 610
    .line 611
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 612
    .line 613
    .line 614
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 615
    .line 616
    .line 617
    move-result-object v31

    .line 618
    :goto_269
    invoke-interface/range {v31 .. v31}, Ljava/util/Iterator;->hasNext()Z

    .line 619
    .line 620
    .line 621
    move-result v32

    .line 622
    move-object/from16 v33, v14

    .line 623
    .line 624
    const-string v14, "com.devsync.app"

    .line 625
    .line 626
    if-eqz v32, :cond_290

    .line 627
    .line 628
    move-object/from16 v32, v3

    .line 629
    .line 630
    invoke-interface/range {v31 .. v31}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v3

    .line 634
    move-object/from16 v34, v8

    .line 635
    .line 636
    move-object v8, v3

    .line 637
    check-cast v8, Landroid/content/pm/PackageInfo;

    .line 638
    .line 639
    iget-object v8, v8, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 640
    .line 641
    invoke-static {v8, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 642
    .line 643
    .line 644
    move-result v8

    .line 645
    if-nez v8, :cond_289

    .line 646
    .line 647
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    :cond_289
    move-object/from16 v3, v32

    .line 651
    .line 652
    move-object/from16 v14, v33

    .line 653
    .line 654
    move-object/from16 v8, v34

    .line 655
    .line 656
    goto :goto_269

    .line 657
    :cond_290
    move-object/from16 v32, v3

    .line 658
    .line 659
    move-object/from16 v34, v8

    .line 660
    .line 661
    const-string v3, "isUserUnlocked"

    .line 662
    .line 663
    filled-new-array/range {v19 .. v19}, [Ljava/lang/Class;

    .line 664
    .line 665
    .line 666
    move-result-object v8

    .line 667
    invoke-virtual {v7, v3, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 668
    .line 669
    .line 670
    move-result-object v3

    .line 671
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 672
    .line 673
    .line 674
    move-result-object v8

    .line 675
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v8

    .line 679
    invoke-virtual {v3, v1, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v3

    .line 683
    instance-of v8, v3, Ljava/lang/Boolean;

    .line 684
    .line 685
    if-eqz v8, :cond_2b1

    .line 686
    .line 687
    check-cast v3, Ljava/lang/Boolean;

    .line 688
    .line 689
    goto :goto_2b2

    .line 690
    :cond_2b1
    const/4 v3, 0x0

    .line 691
    :goto_2b2
    if-eqz v3, :cond_7fb

    .line 692
    .line 693
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 694
    .line 695
    .line 696
    move-result v3

    .line 697
    const/16 v8, 0xa

    .line 698
    .line 699
    if-ne v9, v8, :cond_2c0

    .line 700
    .line 701
    if-eqz p1, :cond_2c0

    .line 702
    .line 703
    move-object v8, v2

    .line 704
    goto :goto_2c2

    .line 705
    :cond_2c0
    move-object/from16 v8, p0

    .line 706
    .line 707
    :goto_2c2
    invoke-virtual {v8, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 708
    .line 709
    .line 710
    move-result v31

    .line 711
    if-eqz v31, :cond_2dd

    .line 712
    .line 713
    move-object/from16 v31, v2

    .line 714
    .line 715
    if-eqz v3, :cond_2d7

    .line 716
    .line 717
    const/16 v2, 0xa

    .line 718
    .line 719
    if-gt v2, v9, :cond_2d5

    .line 720
    .line 721
    const/16 v2, 0x3e3

    .line 722
    .line 723
    if-ge v9, v2, :cond_2d5

    .line 724
    .line 725
    goto :goto_2d7

    .line 726
    :cond_2d5
    const/4 v2, 0x1

    .line 727
    goto :goto_2d8

    .line 728
    :cond_2d7
    :goto_2d7
    const/4 v2, 0x0

    .line 729
    :goto_2d8
    invoke-static {v5, v9, v13, v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->membership(Ljava/lang/Object;ILjava/util/ArrayList;Z)Ljava/util/LinkedHashMap;

    .line 730
    .line 731
    .line 732
    move-result-object v2

    .line 733
    goto :goto_2e0

    .line 734
    :cond_2dd
    move-object/from16 v31, v2

    .line 735
    .line 736
    const/4 v2, 0x0

    .line 737
    :goto_2e0
    if-nez v2, :cond_2ea

    .line 738
    .line 739
    move-object/from16 v36, v1

    .line 740
    .line 741
    move/from16 v20, v3

    .line 742
    .line 743
    move-object/from16 v35, v5

    .line 744
    .line 745
    move-object v5, v13

    .line 746
    goto :goto_319

    .line 747
    :cond_2ea
    move-object/from16 v35, v5

    .line 748
    .line 749
    new-instance v5, Ljava/util/ArrayList;

    .line 750
    .line 751
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 752
    .line 753
    .line 754
    move/from16 v20, v3

    .line 755
    .line 756
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 757
    .line 758
    .line 759
    move-result v3

    .line 760
    move-object/from16 v36, v1

    .line 761
    .line 762
    const/4 v1, 0x0

    .line 763
    :goto_2fa
    if-ge v1, v3, :cond_319

    .line 764
    .line 765
    move/from16 v37, v3

    .line 766
    .line 767
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 768
    .line 769
    .line 770
    move-result-object v3

    .line 771
    add-int/lit8 v1, v1, 0x1

    .line 772
    .line 773
    move/from16 v38, v1

    .line 774
    .line 775
    move-object v1, v3

    .line 776
    check-cast v1, Landroid/content/pm/PackageInfo;

    .line 777
    .line 778
    iget-object v1, v1, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 779
    .line 780
    invoke-interface {v2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 781
    .line 782
    .line 783
    move-result v1

    .line 784
    if-eqz v1, :cond_314

    .line 785
    .line 786
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 787
    .line 788
    .line 789
    :cond_314
    move/from16 v3, v37

    .line 790
    .line 791
    move/from16 v1, v38

    .line 792
    .line 793
    goto :goto_2fa

    .line 794
    :cond_319
    :goto_319
    new-instance v1, Ljava/util/ArrayList;

    .line 795
    .line 796
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 797
    .line 798
    .line 799
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 800
    .line 801
    .line 802
    move-result v3

    .line 803
    move-object/from16 v37, v13

    .line 804
    .line 805
    const/4 v13, 0x0

    .line 806
    :goto_325
    if-ge v13, v3, :cond_34c

    .line 807
    .line 808
    move/from16 v38, v3

    .line 809
    .line 810
    invoke-virtual {v5, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 811
    .line 812
    .line 813
    move-result-object v3

    .line 814
    add-int/lit8 v13, v13, 0x1

    .line 815
    .line 816
    move/from16 v39, v13

    .line 817
    .line 818
    move-object v13, v3

    .line 819
    check-cast v13, Landroid/content/pm/PackageInfo;

    .line 820
    .line 821
    iget-object v13, v13, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 822
    .line 823
    if-eqz v13, :cond_346

    .line 824
    .line 825
    iget v13, v13, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 826
    .line 827
    and-int/lit16 v13, v13, 0x81

    .line 828
    .line 829
    if-nez v13, :cond_341

    .line 830
    .line 831
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 832
    .line 833
    .line 834
    :cond_341
    move/from16 v3, v38

    .line 835
    .line 836
    move/from16 v13, v39

    .line 837
    .line 838
    goto :goto_325

    .line 839
    :cond_346
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 840
    .line 841
    .line 842
    const/16 v17, 0x0

    .line 843
    .line 844
    return-object v17

    .line 845
    :cond_34c
    const-string v51, "/my_bigball/"

    .line 846
    .line 847
    const-string v52, "/my_engineering/"

    .line 848
    .line 849
    const-string v38, "/system/"

    .line 850
    .line 851
    const-string v39, "/system_ext/"

    .line 852
    .line 853
    const-string v40, "/product/"

    .line 854
    .line 855
    const-string v41, "/vendor/"

    .line 856
    .line 857
    const-string v42, "/odm/"

    .line 858
    .line 859
    const-string v43, "/apex/"

    .line 860
    .line 861
    const-string v44, "/my_stock/"

    .line 862
    .line 863
    const-string v45, "/my_product/"

    .line 864
    .line 865
    const-string v46, "/my_preload/"

    .line 866
    .line 867
    const-string v47, "/my_heytap/"

    .line 868
    .line 869
    const-string v48, "/my_company/"

    .line 870
    .line 871
    const-string v49, "/my_carrier/"

    .line 872
    .line 873
    const-string v50, "/my_region/"

    .line 874
    .line 875
    filled-new-array/range {v38 .. v52}, [Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v3

    .line 879
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 880
    .line 881
    .line 882
    move-result-object v3

    .line 883
    invoke-virtual {v8, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 884
    .line 885
    .line 886
    move-result v13

    .line 887
    if-eqz v13, :cond_37f

    .line 888
    .line 889
    move-object/from16 v38, v0

    .line 890
    .line 891
    move-object v13, v1

    .line 892
    :cond_37b
    move-object/from16 v43, v8

    .line 893
    .line 894
    goto/16 :goto_3f2

    .line 895
    .line 896
    :cond_37f
    new-instance v13, Ljava/util/ArrayList;

    .line 897
    .line 898
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 899
    .line 900
    .line 901
    move-object/from16 v38, v0

    .line 902
    .line 903
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 904
    .line 905
    .line 906
    move-result v0

    .line 907
    move-object/from16 v39, v3

    .line 908
    .line 909
    const/4 v3, 0x0

    .line 910
    :goto_38d
    if-ge v3, v0, :cond_37b

    .line 911
    .line 912
    move/from16 v40, v0

    .line 913
    .line 914
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 915
    .line 916
    .line 917
    move-result-object v0

    .line 918
    add-int/lit8 v3, v3, 0x1

    .line 919
    .line 920
    move/from16 v41, v3

    .line 921
    .line 922
    move-object v3, v0

    .line 923
    check-cast v3, Landroid/content/pm/PackageInfo;

    .line 924
    .line 925
    iget-object v3, v3, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 926
    .line 927
    if-eqz v3, :cond_3ec

    .line 928
    .line 929
    move-object/from16 v42, v5

    .line 930
    .line 931
    iget-object v5, v3, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 932
    .line 933
    move-object/from16 v43, v8

    .line 934
    .line 935
    if-eqz v5, :cond_3b2

    .line 936
    .line 937
    new-instance v8, Ljava/io/File;

    .line 938
    .line 939
    invoke-direct {v8, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    invoke-virtual {v8}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 943
    .line 944
    .line 945
    move-result-object v5

    .line 946
    goto :goto_3b3

    .line 947
    :cond_3b2
    const/4 v5, 0x0

    .line 948
    :goto_3b3
    if-nez v5, :cond_3bc

    .line 949
    .line 950
    iget v3, v3, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 951
    .line 952
    and-int/lit16 v3, v3, 0x81

    .line 953
    .line 954
    if-nez v3, :cond_3dc

    .line 955
    .line 956
    goto :goto_3e8

    .line 957
    :cond_3bc
    invoke-interface/range {v39 .. v39}, Ljava/util/Collection;->isEmpty()Z

    .line 958
    .line 959
    .line 960
    move-result v3

    .line 961
    if-eqz v3, :cond_3c3

    .line 962
    .line 963
    goto :goto_3e8

    .line 964
    :cond_3c3
    invoke-interface/range {v39 .. v39}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 965
    .line 966
    .line 967
    move-result-object v3

    .line 968
    :goto_3c7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 969
    .line 970
    .line 971
    move-result v8

    .line 972
    if-eqz v8, :cond_3e8

    .line 973
    .line 974
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 975
    .line 976
    .line 977
    move-result-object v8

    .line 978
    check-cast v8, Ljava/lang/String;

    .line 979
    .line 980
    move-object/from16 v44, v3

    .line 981
    .line 982
    const/4 v3, 0x0

    .line 983
    invoke-static {v5, v8, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 984
    .line 985
    .line 986
    move-result v8

    .line 987
    if-eqz v8, :cond_3e5

    .line 988
    .line 989
    :cond_3dc
    :goto_3dc
    move/from16 v0, v40

    .line 990
    .line 991
    move/from16 v3, v41

    .line 992
    .line 993
    move-object/from16 v5, v42

    .line 994
    .line 995
    move-object/from16 v8, v43

    .line 996
    .line 997
    goto :goto_38d

    .line 998
    :cond_3e5
    move-object/from16 v3, v44

    .line 999
    .line 1000
    goto :goto_3c7

    .line 1001
    :cond_3e8
    :goto_3e8
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1002
    .line 1003
    .line 1004
    goto :goto_3dc

    .line 1005
    :cond_3ec
    invoke-static/range {v25 .. v25}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1006
    .line 1007
    .line 1008
    const/16 v17, 0x0

    .line 1009
    .line 1010
    return-object v17

    .line 1011
    :goto_3f2
    new-instance v0, Ljava/util/ArrayList;

    .line 1012
    .line 1013
    invoke-static/range {v33 .. v33}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 1014
    .line 1015
    .line 1016
    move-result v3

    .line 1017
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1018
    .line 1019
    .line 1020
    invoke-interface/range {v33 .. v33}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v3

    .line 1024
    :goto_3ff
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1025
    .line 1026
    .line 1027
    move-result v5

    .line 1028
    if-eqz v5, :cond_411

    .line 1029
    .line 1030
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v5

    .line 1034
    check-cast v5, Landroid/content/pm/PackageInfo;

    .line 1035
    .line 1036
    iget-object v5, v5, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 1037
    .line 1038
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1039
    .line 1040
    .line 1041
    goto :goto_3ff

    .line 1042
    :cond_411
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v0

    .line 1046
    const/4 v3, 0x0

    .line 1047
    new-array v5, v3, [Ljava/lang/String;

    .line 1048
    .line 1049
    new-instance v3, Ljava/util/TreeSet;

    .line 1050
    .line 1051
    invoke-direct {v3}, Ljava/util/TreeSet;-><init>()V

    .line 1052
    .line 1053
    .line 1054
    invoke-static {v5, v3}, Lkotlin/collections/ArraysKt;->toCollection([Ljava/lang/Object;Ljava/util/AbstractSet;)V

    .line 1055
    .line 1056
    .line 1057
    new-instance v5, Ljava/io/File;

    .line 1058
    .line 1059
    const-string v8, "/data/user_de/"

    .line 1060
    .line 1061
    invoke-static {v9, v8}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v8

    .line 1065
    invoke-direct {v5, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1066
    .line 1067
    .line 1068
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->stat(Ljava/io/File;)Landroid/system/StructStat;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v8

    .line 1072
    if-eqz v8, :cond_49e

    .line 1073
    .line 1074
    iget v8, v8, Landroid/system/StructStat;->st_mode:I

    .line 1075
    .line 1076
    invoke-static {v8}, Landroid/system/OsConstants;->S_ISDIR(I)Z

    .line 1077
    .line 1078
    .line 1079
    move-result v8

    .line 1080
    if-eqz v8, :cond_496

    .line 1081
    .line 1082
    invoke-virtual {v5}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v5

    .line 1086
    if-eqz v5, :cond_48e

    .line 1087
    .line 1088
    array-length v8, v5

    .line 1089
    move-object/from16 v39, v5

    .line 1090
    .line 1091
    const/4 v5, 0x0

    .line 1092
    const/16 v40, 0x0

    .line 1093
    .line 1094
    :goto_445
    if-ge v5, v8, :cond_489

    .line 1095
    .line 1096
    aget-object v41, v39, v5

    .line 1097
    .line 1098
    move/from16 v42, v5

    .line 1099
    .line 1100
    invoke-virtual/range {v41 .. v41}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v5

    .line 1104
    invoke-static {v5, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1105
    .line 1106
    .line 1107
    move-result v5

    .line 1108
    if-nez v5, :cond_481

    .line 1109
    .line 1110
    invoke-virtual/range {v41 .. v41}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v5

    .line 1114
    move/from16 v44, v8

    .line 1115
    .line 1116
    const-string v8, "[A-Za-z0-9_.]+"

    .line 1117
    .line 1118
    invoke-static {v5, v8, v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 1119
    .line 1120
    .line 1121
    move-result v5

    .line 1122
    if-eqz v5, :cond_479

    .line 1123
    .line 1124
    invoke-virtual/range {v41 .. v41}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1125
    .line 1126
    .line 1127
    move-result-object v5

    .line 1128
    invoke-virtual {v3, v5}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual/range {v41 .. v41}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v5

    .line 1135
    invoke-interface {v0, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1136
    .line 1137
    .line 1138
    move-result v5

    .line 1139
    if-nez v5, :cond_476

    .line 1140
    .line 1141
    add-int/lit8 v40, v40, 0x1

    .line 1142
    .line 1143
    :cond_476
    :goto_476
    const/16 v17, 0x0

    .line 1144
    .line 1145
    goto :goto_484

    .line 1146
    :cond_479
    const-string v0, "CMT_USERS_DATA_NAME"

    .line 1147
    .line 1148
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1149
    .line 1150
    .line 1151
    const/16 v17, 0x0

    .line 1152
    .line 1153
    return-object v17

    .line 1154
    :cond_481
    move/from16 v44, v8

    .line 1155
    .line 1156
    goto :goto_476

    .line 1157
    :goto_484
    add-int/lit8 v5, v42, 0x1

    .line 1158
    .line 1159
    move/from16 v8, v44

    .line 1160
    .line 1161
    goto :goto_445

    .line 1162
    :cond_489
    const/16 v17, 0x0

    .line 1163
    .line 1164
    move/from16 v0, v40

    .line 1165
    .line 1166
    goto :goto_49f

    .line 1167
    :cond_48e
    const/16 v17, 0x0

    .line 1168
    .line 1169
    const-string v0, "CMT_USERS_DATA_UNREADABLE"

    .line 1170
    .line 1171
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1172
    .line 1173
    .line 1174
    return-object v17

    .line 1175
    :cond_496
    const/16 v17, 0x0

    .line 1176
    .line 1177
    const-string v0, "CMT_USERS_DATA_TYPE"

    .line 1178
    .line 1179
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1180
    .line 1181
    .line 1182
    return-object v17

    .line 1183
    :cond_49e
    const/4 v0, 0x0

    .line 1184
    :goto_49f
    const/16 v48, 0x0

    .line 1185
    .line 1186
    const/16 v49, 0x3e

    .line 1187
    .line 1188
    const-string v45, "\n"

    .line 1189
    .line 1190
    const/16 v46, 0x0

    .line 1191
    .line 1192
    const/16 v47, 0x0

    .line 1193
    .line 1194
    move-object/from16 v44, v3

    .line 1195
    .line 1196
    invoke-static/range {v44 .. v49}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v3

    .line 1200
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1201
    .line 1202
    invoke-virtual {v3, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1203
    .line 1204
    .line 1205
    move-result-object v3

    .line 1206
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1207
    .line 1208
    .line 1209
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v3

    .line 1213
    new-instance v5, Lorg/json/JSONObject;

    .line 1214
    .line 1215
    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 1216
    .line 1217
    .line 1218
    invoke-virtual {v5, v15, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v5

    .line 1222
    const-string v8, "serial"

    .line 1223
    .line 1224
    invoke-virtual {v5, v8, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v5

    .line 1228
    const-string v8, "type"

    .line 1229
    .line 1230
    invoke-virtual {v5, v8, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1231
    .line 1232
    .line 1233
    move-result-object v5

    .line 1234
    move-wide/from16 v39, v10

    .line 1235
    .line 1236
    const-string v10, "parent"

    .line 1237
    .line 1238
    invoke-virtual {v5, v10, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v5

    .line 1242
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v10

    .line 1246
    const-string v11, "partial"

    .line 1247
    .line 1248
    invoke-virtual {v10, v11}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v10

    .line 1252
    invoke-virtual {v10, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v10

    .line 1256
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1257
    .line 1258
    .line 1259
    check-cast v10, Ljava/lang/Boolean;

    .line 1260
    .line 1261
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1262
    .line 1263
    .line 1264
    move-result v10

    .line 1265
    invoke-virtual {v5, v11, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v5

    .line 1269
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v10

    .line 1273
    move/from16 v41, v6

    .line 1274
    .line 1275
    const-string v6, "preCreated"

    .line 1276
    .line 1277
    invoke-virtual {v10, v6}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v10

    .line 1281
    invoke-virtual {v10, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v10

    .line 1285
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1286
    .line 1287
    .line 1288
    check-cast v10, Ljava/lang/Boolean;

    .line 1289
    .line 1290
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1291
    .line 1292
    .line 1293
    move-result v10

    .line 1294
    invoke-virtual {v5, v6, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v5

    .line 1298
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v10

    .line 1302
    move/from16 v42, v9

    .line 1303
    .line 1304
    move-object/from16 v9, v27

    .line 1305
    .line 1306
    invoke-interface {v9, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1307
    .line 1308
    .line 1309
    move-result v10

    .line 1310
    const-string v9, "flags"

    .line 1311
    .line 1312
    if-eqz v10, :cond_530

    .line 1313
    .line 1314
    invoke-static/range {v42 .. v42}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v10

    .line 1318
    move-object/from16 v44, v14

    .line 1319
    .line 1320
    move-object/from16 v14, v34

    .line 1321
    .line 1322
    invoke-interface {v14, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1323
    .line 1324
    .line 1325
    move-result v10

    .line 1326
    if-eqz v10, :cond_54d

    .line 1327
    .line 1328
    goto :goto_534

    .line 1329
    :cond_530
    move-object/from16 v44, v14

    .line 1330
    .line 1331
    move-object/from16 v14, v34

    .line 1332
    .line 1333
    :goto_534
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v10

    .line 1337
    invoke-virtual {v10, v9}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v10

    .line 1341
    invoke-virtual {v10, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v10

    .line 1345
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1346
    .line 1347
    .line 1348
    check-cast v10, Ljava/lang/Integer;

    .line 1349
    .line 1350
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 1351
    .line 1352
    .line 1353
    move-result v10

    .line 1354
    and-int/lit8 v10, v10, 0x40

    .line 1355
    .line 1356
    if-eqz v10, :cond_551

    .line 1357
    .line 1358
    :cond_54d
    const/4 v10, 0x1

    .line 1359
    :goto_54e
    move-object/from16 v34, v14

    .line 1360
    .line 1361
    goto :goto_553

    .line 1362
    :cond_551
    const/4 v10, 0x0

    .line 1363
    goto :goto_54e

    .line 1364
    :goto_553
    const-string v14, "removing"

    .line 1365
    .line 1366
    invoke-virtual {v5, v14, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v5

    .line 1370
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1371
    .line 1372
    .line 1373
    move-result-object v10

    .line 1374
    invoke-virtual {v10, v11}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v10

    .line 1378
    invoke-virtual {v10, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v10

    .line 1382
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1383
    .line 1384
    .line 1385
    check-cast v10, Ljava/lang/Boolean;

    .line 1386
    .line 1387
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1388
    .line 1389
    .line 1390
    move-result v10

    .line 1391
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v14

    .line 1395
    invoke-virtual {v14, v6}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v14

    .line 1399
    invoke-virtual {v14, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v14

    .line 1403
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1404
    .line 1405
    .line 1406
    check-cast v14, Ljava/lang/Boolean;

    .line 1407
    .line 1408
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1409
    .line 1410
    .line 1411
    move-result v14

    .line 1412
    invoke-virtual/range {v32 .. v32}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1413
    .line 1414
    .line 1415
    move/from16 v18, v10

    .line 1416
    .line 1417
    move-object/from16 v10, v32

    .line 1418
    .line 1419
    move/from16 v32, v14

    .line 1420
    .line 1421
    invoke-interface {v10, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1422
    .line 1423
    .line 1424
    move-result-object v14

    .line 1425
    move-object/from16 v45, v15

    .line 1426
    .line 1427
    invoke-static/range {v42 .. v42}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1428
    .line 1429
    .line 1430
    move-result-object v15

    .line 1431
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1432
    .line 1433
    .line 1434
    move-result v14

    .line 1435
    if-eqz v14, :cond_5f9

    .line 1436
    .line 1437
    move-object/from16 v14, v29

    .line 1438
    .line 1439
    invoke-interface {v10, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v14

    .line 1443
    invoke-static/range {v39 .. v40}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v15

    .line 1447
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1448
    .line 1449
    .line 1450
    move-result v14

    .line 1451
    if-eqz v14, :cond_5f9

    .line 1452
    .line 1453
    invoke-interface {v10, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1454
    .line 1455
    .line 1456
    move-result-object v8

    .line 1457
    invoke-static {v8, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1458
    .line 1459
    .line 1460
    move-result v8

    .line 1461
    if-eqz v8, :cond_5f9

    .line 1462
    .line 1463
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v8

    .line 1467
    check-cast v8, Ljava/lang/String;

    .line 1468
    .line 1469
    const-string v11, "false"

    .line 1470
    .line 1471
    if-nez v8, :cond_5c1

    .line 1472
    .line 1473
    move-object v8, v11

    .line 1474
    :cond_5c1
    invoke-static/range {v18 .. v18}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v14

    .line 1478
    invoke-virtual {v8, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1479
    .line 1480
    .line 1481
    move-result v8

    .line 1482
    if-eqz v8, :cond_5f9

    .line 1483
    .line 1484
    invoke-interface {v10, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v8

    .line 1488
    check-cast v8, Ljava/lang/String;

    .line 1489
    .line 1490
    if-nez v8, :cond_5d4

    .line 1491
    .line 1492
    goto :goto_5d5

    .line 1493
    :cond_5d4
    move-object v11, v8

    .line 1494
    :goto_5d5
    invoke-static/range {v32 .. v32}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 1495
    .line 1496
    .line 1497
    move-result-object v8

    .line 1498
    invoke-virtual {v11, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1499
    .line 1500
    .line 1501
    move-result v8

    .line 1502
    if-eqz v8, :cond_5f9

    .line 1503
    .line 1504
    if-eqz v42, :cond_5f7

    .line 1505
    .line 1506
    move-object/from16 v8, v30

    .line 1507
    .line 1508
    invoke-interface {v10, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v8

    .line 1512
    check-cast v8, Ljava/lang/String;

    .line 1513
    .line 1514
    if-nez v8, :cond_5ed

    .line 1515
    .line 1516
    const-string v8, "-10000"

    .line 1517
    .line 1518
    :cond_5ed
    invoke-static/range {v41 .. v41}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v10

    .line 1522
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1523
    .line 1524
    .line 1525
    move-result v8

    .line 1526
    if-eqz v8, :cond_5f9

    .line 1527
    .line 1528
    :cond_5f7
    const/4 v8, 0x1

    .line 1529
    goto :goto_5fa

    .line 1530
    :cond_5f9
    const/4 v8, 0x0

    .line 1531
    :goto_5fa
    const-string v10, "metadataMatches"

    .line 1532
    .line 1533
    invoke-virtual {v5, v10, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1534
    .line 1535
    .line 1536
    move-result-object v5

    .line 1537
    const-string v8, "isUserRunning"

    .line 1538
    .line 1539
    filled-new-array/range {v19 .. v19}, [Ljava/lang/Class;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v10

    .line 1543
    invoke-virtual {v7, v8, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v8

    .line 1547
    invoke-static/range {v42 .. v42}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1548
    .line 1549
    .line 1550
    move-result-object v10

    .line 1551
    filled-new-array {v10}, [Ljava/lang/Object;

    .line 1552
    .line 1553
    .line 1554
    move-result-object v10

    .line 1555
    move-object/from16 v11, v36

    .line 1556
    .line 1557
    invoke-virtual {v8, v11, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1558
    .line 1559
    .line 1560
    move-result-object v8

    .line 1561
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1562
    .line 1563
    .line 1564
    check-cast v8, Ljava/lang/Boolean;

    .line 1565
    .line 1566
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1567
    .line 1568
    .line 1569
    move-result v8

    .line 1570
    const-string v10, "running"

    .line 1571
    .line 1572
    invoke-virtual {v5, v10, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1573
    .line 1574
    .line 1575
    move-result-object v5

    .line 1576
    const-string v8, "unlocked"

    .line 1577
    .line 1578
    move/from16 v10, v20

    .line 1579
    .line 1580
    invoke-virtual {v5, v8, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v5

    .line 1584
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1585
    .line 1586
    .line 1587
    move-result v8

    .line 1588
    if-eqz v8, :cond_637

    .line 1589
    .line 1590
    const/4 v10, 0x0

    .line 1591
    goto :goto_658

    .line 1592
    :cond_637
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1593
    .line 1594
    .line 1595
    move-result v8

    .line 1596
    const/4 v10, 0x0

    .line 1597
    const/4 v14, 0x0

    .line 1598
    :cond_63d
    :goto_63d
    if-ge v14, v8, :cond_658

    .line 1599
    .line 1600
    invoke-virtual {v1, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1601
    .line 1602
    .line 1603
    move-result-object v15

    .line 1604
    add-int/lit8 v14, v14, 0x1

    .line 1605
    .line 1606
    check-cast v15, Landroid/content/pm/PackageInfo;

    .line 1607
    .line 1608
    invoke-static {v2, v15}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$installed(Ljava/util/Map;Landroid/content/pm/PackageInfo;)Z

    .line 1609
    .line 1610
    .line 1611
    move-result v15

    .line 1612
    if-eqz v15, :cond_63d

    .line 1613
    .line 1614
    add-int/lit8 v10, v10, 0x1

    .line 1615
    .line 1616
    if-ltz v10, :cond_652

    .line 1617
    .line 1618
    goto :goto_63d

    .line 1619
    :cond_652
    invoke-static {}, Lkotlin/UnsignedKt;->throwCountOverflow()V

    .line 1620
    .line 1621
    .line 1622
    const/16 v17, 0x0

    .line 1623
    .line 1624
    throw v17

    .line 1625
    :cond_658
    :goto_658
    const-string v8, "privatePackages"

    .line 1626
    .line 1627
    invoke-virtual {v5, v8, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v5

    .line 1631
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1632
    .line 1633
    .line 1634
    move-result v8

    .line 1635
    if-eqz v8, :cond_666

    .line 1636
    .line 1637
    const/4 v10, 0x0

    .line 1638
    goto :goto_687

    .line 1639
    :cond_666
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1640
    .line 1641
    .line 1642
    move-result v8

    .line 1643
    const/4 v10, 0x0

    .line 1644
    const/4 v14, 0x0

    .line 1645
    :cond_66c
    :goto_66c
    if-ge v14, v8, :cond_687

    .line 1646
    .line 1647
    invoke-virtual {v1, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1648
    .line 1649
    .line 1650
    move-result-object v15

    .line 1651
    add-int/lit8 v14, v14, 0x1

    .line 1652
    .line 1653
    check-cast v15, Landroid/content/pm/PackageInfo;

    .line 1654
    .line 1655
    invoke-static {v2, v15}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$installed(Ljava/util/Map;Landroid/content/pm/PackageInfo;)Z

    .line 1656
    .line 1657
    .line 1658
    move-result v15

    .line 1659
    if-nez v15, :cond_66c

    .line 1660
    .line 1661
    add-int/lit8 v10, v10, 0x1

    .line 1662
    .line 1663
    if-ltz v10, :cond_681

    .line 1664
    .line 1665
    goto :goto_66c

    .line 1666
    :cond_681
    invoke-static {}, Lkotlin/UnsignedKt;->throwCountOverflow()V

    .line 1667
    .line 1668
    .line 1669
    const/16 v17, 0x0

    .line 1670
    .line 1671
    throw v17

    .line 1672
    :cond_687
    :goto_687
    const-string v8, "retainedPackages"

    .line 1673
    .line 1674
    invoke-virtual {v5, v8, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1675
    .line 1676
    .line 1677
    move-result-object v5

    .line 1678
    const-string v8, "unknownDataDirectories"

    .line 1679
    .line 1680
    invoke-virtual {v5, v8, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v0

    .line 1684
    const-string v5, "dataDirectoriesSha256"

    .line 1685
    .line 1686
    invoke-virtual {v0, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1687
    .line 1688
    .line 1689
    move-result-object v0

    .line 1690
    const-string v5, "sourcePackagesSha256"

    .line 1691
    .line 1692
    move-object/from16 v8, v37

    .line 1693
    .line 1694
    const/4 v10, 0x1

    .line 1695
    invoke-static {v2, v8, v10}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$digest(Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Z)Ljava/lang/String;

    .line 1696
    .line 1697
    .line 1698
    move-result-object v14

    .line 1699
    invoke-virtual {v0, v5, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v0

    .line 1703
    const-string v5, "privatePackagesSha256"

    .line 1704
    .line 1705
    const/4 v10, 0x0

    .line 1706
    invoke-static {v2, v1, v10}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$digest(Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Z)Ljava/lang/String;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v1

    .line 1710
    invoke-virtual {v0, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1711
    .line 1712
    .line 1713
    move-result-object v0

    .line 1714
    new-instance v1, Ljava/util/ArrayList;

    .line 1715
    .line 1716
    invoke-static {v13}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 1717
    .line 1718
    .line 1719
    move-result v5

    .line 1720
    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 1721
    .line 1722
    .line 1723
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 1724
    .line 1725
    .line 1726
    move-result v5

    .line 1727
    const/4 v10, 0x0

    .line 1728
    :goto_6bf
    if-ge v10, v5, :cond_6d5

    .line 1729
    .line 1730
    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1731
    .line 1732
    .line 1733
    move-result-object v14

    .line 1734
    add-int/lit8 v10, v10, 0x1

    .line 1735
    .line 1736
    check-cast v14, Landroid/content/pm/PackageInfo;

    .line 1737
    .line 1738
    invoke-static {v2, v14}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$installed(Ljava/util/Map;Landroid/content/pm/PackageInfo;)Z

    .line 1739
    .line 1740
    .line 1741
    move-result v15

    .line 1742
    invoke-static {v14, v15}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packageIdentity(Landroid/content/pm/PackageInfo;Z)Ljava/lang/String;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v14

    .line 1746
    invoke-virtual {v1, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1747
    .line 1748
    .line 1749
    goto :goto_6bf

    .line 1750
    :cond_6d5
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 1751
    .line 1752
    .line 1753
    move-result-object v1

    .line 1754
    new-instance v5, Lorg/json/JSONArray;

    .line 1755
    .line 1756
    invoke-direct {v5, v1}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 1757
    .line 1758
    .line 1759
    const-string v1, "protectedPackageIdentities"

    .line 1760
    .line 1761
    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1762
    .line 1763
    .line 1764
    move-result-object v0

    .line 1765
    const-string v1, "protectedPackageCount"

    .line 1766
    .line 1767
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 1768
    .line 1769
    .line 1770
    move-result v5

    .line 1771
    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1772
    .line 1773
    .line 1774
    move-result-object v0

    .line 1775
    const-string v1, "packageRetentionPolicy"

    .line 1776
    .line 1777
    move-object/from16 v5, v43

    .line 1778
    .line 1779
    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1780
    .line 1781
    .line 1782
    move-result-object v0

    .line 1783
    invoke-interface/range {v33 .. v33}, Ljava/util/Collection;->isEmpty()Z

    .line 1784
    .line 1785
    .line 1786
    move-result v1

    .line 1787
    if-eqz v1, :cond_700

    .line 1788
    .line 1789
    :cond_6fc
    move-object/from16 v13, v44

    .line 1790
    .line 1791
    const/4 v1, 0x0

    .line 1792
    goto :goto_725

    .line 1793
    :cond_700
    invoke-interface/range {v33 .. v33}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1794
    .line 1795
    .line 1796
    move-result-object v1

    .line 1797
    :goto_704
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1798
    .line 1799
    .line 1800
    move-result v5

    .line 1801
    if-eqz v5, :cond_6fc

    .line 1802
    .line 1803
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1804
    .line 1805
    .line 1806
    move-result-object v5

    .line 1807
    check-cast v5, Landroid/content/pm/PackageInfo;

    .line 1808
    .line 1809
    iget-object v10, v5, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 1810
    .line 1811
    move-object/from16 v13, v44

    .line 1812
    .line 1813
    invoke-static {v10, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1814
    .line 1815
    .line 1816
    move-result v10

    .line 1817
    if-eqz v10, :cond_722

    .line 1818
    .line 1819
    invoke-static {v2, v5}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$installed(Ljava/util/Map;Landroid/content/pm/PackageInfo;)Z

    .line 1820
    .line 1821
    .line 1822
    move-result v5

    .line 1823
    if-eqz v5, :cond_722

    .line 1824
    .line 1825
    const/4 v1, 0x1

    .line 1826
    goto :goto_725

    .line 1827
    :cond_722
    move-object/from16 v44, v13

    .line 1828
    .line 1829
    goto :goto_704

    .line 1830
    :goto_725
    const-string v5, "cmtInstalled"

    .line 1831
    .line 1832
    invoke-virtual {v0, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1833
    .line 1834
    .line 1835
    move-result-object v0

    .line 1836
    if-eqz p1, :cond_7a2

    .line 1837
    .line 1838
    move/from16 v1, v42

    .line 1839
    .line 1840
    const/16 v10, 0xa

    .line 1841
    .line 1842
    if-ne v1, v10, :cond_7a2

    .line 1843
    .line 1844
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1845
    .line 1846
    .line 1847
    move-result-object v10

    .line 1848
    invoke-virtual {v10, v9}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v10

    .line 1852
    invoke-virtual {v10, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1853
    .line 1854
    .line 1855
    move-result-object v10

    .line 1856
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1857
    .line 1858
    .line 1859
    check-cast v10, Ljava/lang/Integer;

    .line 1860
    .line 1861
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 1862
    .line 1863
    .line 1864
    move-result v10

    .line 1865
    invoke-virtual {v0, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1866
    .line 1867
    .line 1868
    move-result-object v9

    .line 1869
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1870
    .line 1871
    .line 1872
    move-result-object v10

    .line 1873
    const-string v14, "isInitialized"

    .line 1874
    .line 1875
    const/4 v15, 0x0

    .line 1876
    invoke-virtual {v10, v14, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 1877
    .line 1878
    .line 1879
    move-result-object v10

    .line 1880
    invoke-virtual {v10, v12, v15}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1881
    .line 1882
    .line 1883
    move-result-object v10

    .line 1884
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1885
    .line 1886
    .line 1887
    check-cast v10, Ljava/lang/Boolean;

    .line 1888
    .line 1889
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1890
    .line 1891
    .line 1892
    move-result v10

    .line 1893
    const-string v12, "initialized"

    .line 1894
    .line 1895
    invoke-virtual {v9, v12, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1896
    .line 1897
    .line 1898
    move-result-object v9

    .line 1899
    const-string v10, "systemSpace"

    .line 1900
    .line 1901
    const/16 v24, 0xa

    .line 1902
    .line 1903
    invoke-static/range {v24 .. v24}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect(I)Lorg/json/JSONObject;

    .line 1904
    .line 1905
    .line 1906
    move-result-object v12

    .line 1907
    invoke-virtual {v9, v10, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1908
    .line 1909
    .line 1910
    move-result-object v9

    .line 1911
    move-object/from16 v10, v35

    .line 1912
    .line 1913
    const/4 v12, 0x0

    .line 1914
    invoke-static {v1, v10, v12}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packages(ILjava/lang/Object;Z)Ljava/util/List;

    .line 1915
    .line 1916
    .line 1917
    move-result-object v1

    .line 1918
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 1919
    .line 1920
    .line 1921
    move-result v12

    .line 1922
    if-eqz v12, :cond_785

    .line 1923
    .line 1924
    :cond_783
    const/4 v1, 0x0

    .line 1925
    goto :goto_79e

    .line 1926
    :cond_785
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1927
    .line 1928
    .line 1929
    move-result-object v1

    .line 1930
    :cond_789
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1931
    .line 1932
    .line 1933
    move-result v12

    .line 1934
    if-eqz v12, :cond_783

    .line 1935
    .line 1936
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1937
    .line 1938
    .line 1939
    move-result-object v12

    .line 1940
    check-cast v12, Landroid/content/pm/PackageInfo;

    .line 1941
    .line 1942
    iget-object v12, v12, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 1943
    .line 1944
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1945
    .line 1946
    .line 1947
    move-result v12

    .line 1948
    if-eqz v12, :cond_789

    .line 1949
    .line 1950
    const/4 v1, 0x1

    .line 1951
    :goto_79e
    invoke-virtual {v9, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1952
    .line 1953
    .line 1954
    goto :goto_7a4

    .line 1955
    :cond_7a2
    move-object/from16 v10, v35

    .line 1956
    .line 1957
    :goto_7a4
    new-instance v1, Lorg/json/JSONArray;

    .line 1958
    .line 1959
    invoke-static/range {v41 .. v41}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1960
    .line 1961
    .line 1962
    move-result-object v5

    .line 1963
    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 1964
    .line 1965
    .line 1966
    move-result v6

    .line 1967
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1968
    .line 1969
    .line 1970
    move-result-object v6

    .line 1971
    const/4 v13, 0x1

    .line 1972
    invoke-static {v2, v8, v13}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$digest(Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Z)Ljava/lang/String;

    .line 1973
    .line 1974
    .line 1975
    move-result-object v2

    .line 1976
    filled-new-array {v4, v5, v6, v2, v3}, [Ljava/lang/Object;

    .line 1977
    .line 1978
    .line 1979
    move-result-object v2

    .line 1980
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1981
    .line 1982
    .line 1983
    move-result-object v2

    .line 1984
    invoke-direct {v1, v2}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 1985
    .line 1986
    .line 1987
    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 1988
    .line 1989
    .line 1990
    move-result-object v1

    .line 1991
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1992
    .line 1993
    .line 1994
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1995
    .line 1996
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1997
    .line 1998
    .line 1999
    move-result-object v1

    .line 2000
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2001
    .line 2002
    .line 2003
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 2004
    .line 2005
    .line 2006
    move-result-object v1

    .line 2007
    const-string v2, "templateSha256"

    .line 2008
    .line 2009
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2010
    .line 2011
    .line 2012
    move-object/from16 v13, v28

    .line 2013
    .line 2014
    invoke-virtual {v13, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 2015
    .line 2016
    .line 2017
    move-object v5, v10

    .line 2018
    move-object v1, v11

    .line 2019
    move-object v11, v13

    .line 2020
    move-object/from16 v14, v19

    .line 2021
    .line 2022
    move/from16 v12, v21

    .line 2023
    .line 2024
    move-object/from16 v9, v22

    .line 2025
    .line 2026
    move/from16 v13, v23

    .line 2027
    .line 2028
    move-object/from16 v6, v25

    .line 2029
    .line 2030
    move-object/from16 v4, v26

    .line 2031
    .line 2032
    move-object/from16 v10, v27

    .line 2033
    .line 2034
    move-object/from16 v2, v31

    .line 2035
    .line 2036
    move-object/from16 v8, v34

    .line 2037
    .line 2038
    move-object/from16 v0, v38

    .line 2039
    .line 2040
    move-object/from16 v15, v45

    .line 2041
    .line 2042
    goto/16 :goto_1b7

    .line 2043
    .line 2044
    :cond_7fb
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2045
    .line 2046
    .line 2047
    const/16 v17, 0x0

    .line 2048
    .line 2049
    return-object v17

    .line 2050
    :cond_801
    const/16 v17, 0x0

    .line 2051
    .line 2052
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2053
    .line 2054
    .line 2055
    return-object v17

    .line 2056
    :cond_807
    const/16 v17, 0x0

    .line 2057
    .line 2058
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2059
    .line 2060
    .line 2061
    return-object v17

    .line 2062
    :cond_80d
    const/16 v17, 0x0

    .line 2063
    .line 2064
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2065
    .line 2066
    .line 2067
    return-object v17

    .line 2068
    :cond_813
    move-object/from16 v24, v13

    .line 2069
    .line 2070
    const/16 v17, 0x0

    .line 2071
    .line 2072
    invoke-static/range {v24 .. v24}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2073
    .line 2074
    .line 2075
    return-object v17

    .line 2076
    :cond_81b
    move-object/from16 v26, v4

    .line 2077
    .line 2078
    move-object v10, v5

    .line 2079
    move-object/from16 v25, v6

    .line 2080
    .line 2081
    move-object v13, v11

    .line 2082
    move-object/from16 v45, v15

    .line 2083
    .line 2084
    new-instance v0, Lorg/json/JSONArray;

    .line 2085
    .line 2086
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 2087
    .line 2088
    .line 2089
    const/16 v2, 0x3e3

    .line 2090
    .line 2091
    :goto_82a
    const/16 v1, 0x3e8

    .line 2092
    .line 2093
    if-ge v2, v1, :cond_c62

    .line 2094
    .line 2095
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2096
    .line 2097
    .line 2098
    move-result-object v4

    .line 2099
    move-object/from16 v5, v26

    .line 2100
    .line 2101
    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2102
    .line 2103
    .line 2104
    move-result v4

    .line 2105
    if-nez v4, :cond_c42

    .line 2106
    .line 2107
    new-instance v4, Ljava/io/File;

    .line 2108
    .line 2109
    invoke-static {v3, v2, v14}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 2110
    .line 2111
    .line 2112
    move-result-object v6

    .line 2113
    invoke-direct {v4, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2114
    .line 2115
    .line 2116
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->stat(Ljava/io/File;)Landroid/system/StructStat;

    .line 2117
    .line 2118
    .line 2119
    move-result-object v6

    .line 2120
    const-string v30, "misc_ce"

    .line 2121
    .line 2122
    const-string v31, "misc_de"

    .line 2123
    .line 2124
    const-string v26, "user"

    .line 2125
    .line 2126
    const-string v27, "user_de"

    .line 2127
    .line 2128
    const-string v28, "system_ce"

    .line 2129
    .line 2130
    const-string v29, "system_de"

    .line 2131
    .line 2132
    filled-new-array/range {v26 .. v31}, [Ljava/lang/String;

    .line 2133
    .line 2134
    .line 2135
    move-result-object v7

    .line 2136
    invoke-static {v7}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2137
    .line 2138
    .line 2139
    move-result-object v7

    .line 2140
    new-instance v8, Ljava/util/ArrayList;

    .line 2141
    .line 2142
    invoke-static {v7}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 2143
    .line 2144
    .line 2145
    move-result v9

    .line 2146
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 2147
    .line 2148
    .line 2149
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2150
    .line 2151
    .line 2152
    move-result-object v7

    .line 2153
    :goto_868
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 2154
    .line 2155
    .line 2156
    move-result v9

    .line 2157
    if-eqz v9, :cond_893

    .line 2158
    .line 2159
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2160
    .line 2161
    .line 2162
    move-result-object v9

    .line 2163
    check-cast v9, Ljava/lang/String;

    .line 2164
    .line 2165
    new-instance v11, Ljava/io/File;

    .line 2166
    .line 2167
    new-instance v12, Ljava/lang/StringBuilder;

    .line 2168
    .line 2169
    const-string v15, "/data/"

    .line 2170
    .line 2171
    invoke-direct {v12, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2172
    .line 2173
    .line 2174
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2175
    .line 2176
    .line 2177
    const-string v9, "/"

    .line 2178
    .line 2179
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2180
    .line 2181
    .line 2182
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2183
    .line 2184
    .line 2185
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2186
    .line 2187
    .line 2188
    move-result-object v9

    .line 2189
    invoke-direct {v11, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2190
    .line 2191
    .line 2192
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2193
    .line 2194
    .line 2195
    goto :goto_868

    .line 2196
    :cond_893
    new-instance v7, Ljava/io/File;

    .line 2197
    .line 2198
    const-string v9, "/data/misc/vold/user_keys/ce/"

    .line 2199
    .line 2200
    invoke-static {v2, v9}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 2201
    .line 2202
    .line 2203
    move-result-object v9

    .line 2204
    invoke-direct {v7, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2205
    .line 2206
    .line 2207
    new-instance v9, Ljava/io/File;

    .line 2208
    .line 2209
    const-string v11, "/data/misc/vold/user_keys/de/"

    .line 2210
    .line 2211
    invoke-static {v2, v11}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 2212
    .line 2213
    .line 2214
    move-result-object v11

    .line 2215
    invoke-direct {v9, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2216
    .line 2217
    .line 2218
    filled-new-array {v7, v9}, [Ljava/io/File;

    .line 2219
    .line 2220
    .line 2221
    move-result-object v7

    .line 2222
    invoke-static {v7}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2223
    .line 2224
    .line 2225
    move-result-object v7

    .line 2226
    invoke-static {v8, v7}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 2227
    .line 2228
    .line 2229
    move-result-object v7

    .line 2230
    new-instance v8, Ljava/io/File;

    .line 2231
    .line 2232
    invoke-static {v2, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 2233
    .line 2234
    .line 2235
    move-result-object v9

    .line 2236
    invoke-direct {v8, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2237
    .line 2238
    .line 2239
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->stat(Ljava/io/File;)Landroid/system/StructStat;

    .line 2240
    .line 2241
    .line 2242
    move-result-object v9

    .line 2243
    const-string v15, "ABSENT"

    .line 2244
    .line 2245
    if-nez v9, :cond_8df

    .line 2246
    .line 2247
    move-object/from16 v39, v0

    .line 2248
    .line 2249
    move-object/from16 v29, v3

    .line 2250
    .line 2251
    move-object/from16 v32, v4

    .line 2252
    .line 2253
    move-object/from16 v34, v5

    .line 2254
    .line 2255
    move-object/from16 v35, v6

    .line 2256
    .line 2257
    move-object/from16 v33, v13

    .line 2258
    .line 2259
    move-object/from16 v31, v14

    .line 2260
    .line 2261
    move-object v0, v15

    .line 2262
    move-object/from16 v40, v0

    .line 2263
    .line 2264
    move-object/from16 v3, v25

    .line 2265
    .line 2266
    const-wide/16 p0, 0x1

    .line 2267
    .line 2268
    :goto_8db
    move-object/from16 v4, v45

    .line 2269
    .line 2270
    goto/16 :goto_b4c

    .line 2271
    .line 2272
    :cond_8df
    const-wide/16 p0, 0x1

    .line 2273
    .line 2274
    iget v11, v9, Landroid/system/StructStat;->st_mode:I

    .line 2275
    .line 2276
    invoke-static {v11}, Landroid/system/OsConstants;->S_ISDIR(I)Z

    .line 2277
    .line 2278
    .line 2279
    move-result v11

    .line 2280
    if-eqz v11, :cond_c3a

    .line 2281
    .line 2282
    iget v11, v9, Landroid/system/StructStat;->st_uid:I

    .line 2283
    .line 2284
    if-ne v11, v1, :cond_c3a

    .line 2285
    .line 2286
    iget v11, v9, Landroid/system/StructStat;->st_gid:I

    .line 2287
    .line 2288
    if-ne v11, v1, :cond_c3a

    .line 2289
    .line 2290
    iget v11, v9, Landroid/system/StructStat;->st_mode:I

    .line 2291
    .line 2292
    and-int/lit8 v11, v11, 0x2

    .line 2293
    .line 2294
    if-nez v11, :cond_c3a

    .line 2295
    .line 2296
    invoke-virtual {v8}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 2297
    .line 2298
    .line 2299
    move-result-object v11

    .line 2300
    if-eqz v11, :cond_c32

    .line 2301
    .line 2302
    new-instance v12, Lcom/xuannguyen/cmtoppo/core/RuntimeStore$profiles$$inlined$sortedBy$1;

    .line 2303
    .line 2304
    const/4 v1, 0x3

    .line 2305
    invoke-direct {v12, v1}, Lcom/xuannguyen/cmtoppo/core/RuntimeStore$profiles$$inlined$sortedBy$1;-><init>(B)V

    .line 2306
    .line 2307
    .line 2308
    invoke-static {v11, v12}, Lkotlin/collections/ArraysKt;->sortedWith([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;

    .line 2309
    .line 2310
    .line 2311
    move-result-object v1

    .line 2312
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 2313
    .line 2314
    .line 2315
    move-result v11

    .line 2316
    const-string v12, "CMT_USERS_ORPHAN_METADATA_LIMIT"

    .line 2317
    .line 2318
    move-object/from16 v21, v1

    .line 2319
    .line 2320
    move/from16 v1, v18

    .line 2321
    .line 2322
    if-gt v11, v1, :cond_c2c

    .line 2323
    .line 2324
    new-instance v11, Ljava/util/ArrayList;

    .line 2325
    .line 2326
    invoke-static/range {v21 .. v21}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 2327
    .line 2328
    .line 2329
    move-result v1

    .line 2330
    invoke-direct {v11, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 2331
    .line 2332
    .line 2333
    invoke-interface/range {v21 .. v21}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2334
    .line 2335
    .line 2336
    move-result-object v1

    .line 2337
    const-wide/16 v22, 0x0

    .line 2338
    .line 2339
    move-wide/from16 v26, v22

    .line 2340
    .line 2341
    :goto_924
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 2342
    .line 2343
    .line 2344
    move-result v24

    .line 2345
    move-object/from16 v28, v1

    .line 2346
    .line 2347
    const-string v1, "CMT_USERS_ORPHAN_METADATA_CHANGED"

    .line 2348
    .line 2349
    if-eqz v24, :cond_a8f

    .line 2350
    .line 2351
    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2352
    .line 2353
    .line 2354
    move-result-object v24

    .line 2355
    check-cast v24, Ljava/io/File;

    .line 2356
    .line 2357
    move-object/from16 v29, v3

    .line 2358
    .line 2359
    invoke-virtual/range {v24 .. v24}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 2360
    .line 2361
    .line 2362
    move-result-object v3

    .line 2363
    sget v30, Landroid/system/OsConstants;->O_RDONLY:I

    .line 2364
    .line 2365
    sget v31, Landroid/system/OsConstants;->O_NOFOLLOW:I

    .line 2366
    .line 2367
    or-int v30, v30, v31

    .line 2368
    .line 2369
    sget v31, Landroid/system/OsConstants;->O_NONBLOCK:I

    .line 2370
    .line 2371
    or-int v30, v30, v31

    .line 2372
    .line 2373
    sget v31, Landroid/system/OsConstants;->O_CLOEXEC:I

    .line 2374
    .line 2375
    move-object/from16 v32, v4

    .line 2376
    .line 2377
    or-int v4, v30, v31

    .line 2378
    .line 2379
    move-object/from16 v30, v8

    .line 2380
    .line 2381
    const/4 v8, 0x0

    .line 2382
    invoke-static {v3, v4, v8}, Landroid/system/Os;->open(Ljava/lang/String;II)Ljava/io/FileDescriptor;

    .line 2383
    .line 2384
    .line 2385
    move-result-object v3

    .line 2386
    new-instance v4, Ljava/io/FileInputStream;

    .line 2387
    .line 2388
    invoke-direct {v4, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 2389
    .line 2390
    .line 2391
    :try_start_956
    invoke-static {v3}, Landroid/system/Os;->fstat(Ljava/io/FileDescriptor;)Landroid/system/StructStat;

    .line 2392
    .line 2393
    .line 2394
    move-result-object v8

    .line 2395
    move-object/from16 v31, v3

    .line 2396
    .line 2397
    iget v3, v8, Landroid/system/StructStat;->st_mode:I

    .line 2398
    .line 2399
    invoke-static {v3}, Landroid/system/OsConstants;->S_ISREG(I)Z

    .line 2400
    .line 2401
    .line 2402
    move-result v3

    .line 2403
    if-eqz v3, :cond_a81

    .line 2404
    .line 2405
    move-object/from16 v33, v13

    .line 2406
    .line 2407
    move-object v3, v14

    .line 2408
    iget-wide v13, v8, Landroid/system/StructStat;->st_nlink:J

    .line 2409
    .line 2410
    cmp-long v13, v13, p0

    .line 2411
    .line 2412
    if-nez v13, :cond_a81

    .line 2413
    .line 2414
    iget v13, v8, Landroid/system/StructStat;->st_uid:I

    .line 2415
    .line 2416
    const/16 v14, 0x3e8

    .line 2417
    .line 2418
    if-ne v13, v14, :cond_a81

    .line 2419
    .line 2420
    iget v13, v8, Landroid/system/StructStat;->st_gid:I

    .line 2421
    .line 2422
    if-ne v13, v14, :cond_a81

    .line 2423
    .line 2424
    iget v13, v8, Landroid/system/StructStat;->st_mode:I

    .line 2425
    .line 2426
    and-int/lit8 v13, v13, 0x2

    .line 2427
    .line 2428
    if-nez v13, :cond_a81

    .line 2429
    .line 2430
    iget-wide v13, v8, Landroid/system/StructStat;->st_size:J

    .line 2431
    .line 2432
    cmp-long v34, v22, v13

    .line 2433
    .line 2434
    if-gtz v34, :cond_a81

    .line 2435
    .line 2436
    const-wide/32 v34, 0x400001

    .line 2437
    .line 2438
    .line 2439
    cmp-long v34, v13, v34

    .line 2440
    .line 2441
    if-gez v34, :cond_a81

    .line 2442
    .line 2443
    add-long v26, v26, v13

    .line 2444
    .line 2445
    const-wide/32 v34, 0x1000000

    .line 2446
    .line 2447
    .line 2448
    cmp-long v34, v26, v34

    .line 2449
    .line 2450
    if-gtz v34, :cond_a7b

    .line 2451
    .line 2452
    long-to-int v13, v13

    .line 2453
    const/16 v16, 0x1

    .line 2454
    .line 2455
    add-int/lit8 v13, v13, 0x1

    .line 2456
    .line 2457
    invoke-virtual {v4, v13}, Ljava/io/InputStream;->readNBytes(I)[B

    .line 2458
    .line 2459
    .line 2460
    move-result-object v13

    .line 2461
    invoke-static/range {v31 .. v31}, Landroid/system/Os;->fstat(Ljava/io/FileDescriptor;)Landroid/system/StructStat;

    .line 2462
    .line 2463
    .line 2464
    move-result-object v14

    .line 2465
    move-object/from16 v31, v3

    .line 2466
    .line 2467
    invoke-static/range {v24 .. v24}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->stat(Ljava/io/File;)Landroid/system/StructStat;

    .line 2468
    .line 2469
    .line 2470
    move-result-object v3

    .line 2471
    if-eqz v3, :cond_a73

    .line 2472
    .line 2473
    move-object/from16 v34, v5

    .line 2474
    .line 2475
    array-length v5, v13

    .line 2476
    move-object/from16 v35, v6

    .line 2477
    .line 2478
    int-to-long v5, v5

    .line 2479
    move-wide/from16 v36, v5

    .line 2480
    .line 2481
    iget-wide v5, v8, Landroid/system/StructStat;->st_size:J

    .line 2482
    .line 2483
    cmp-long v36, v36, v5

    .line 2484
    .line 2485
    if-nez v36, :cond_a6d

    .line 2486
    .line 2487
    move-wide/from16 v36, v5

    .line 2488
    .line 2489
    iget-wide v5, v3, Landroid/system/StructStat;->st_dev:J

    .line 2490
    .line 2491
    move-wide/from16 v38, v5

    .line 2492
    .line 2493
    iget-wide v5, v8, Landroid/system/StructStat;->st_dev:J

    .line 2494
    .line 2495
    cmp-long v5, v38, v5

    .line 2496
    .line 2497
    if-nez v5, :cond_a6d

    .line 2498
    .line 2499
    iget-wide v5, v3, Landroid/system/StructStat;->st_ino:J

    .line 2500
    .line 2501
    move-wide/from16 v38, v5

    .line 2502
    .line 2503
    iget-wide v5, v8, Landroid/system/StructStat;->st_ino:J

    .line 2504
    .line 2505
    cmp-long v5, v38, v5

    .line 2506
    .line 2507
    if-nez v5, :cond_a6d

    .line 2508
    .line 2509
    iget-wide v5, v14, Landroid/system/StructStat;->st_size:J

    .line 2510
    .line 2511
    cmp-long v5, v5, v36

    .line 2512
    .line 2513
    if-nez v5, :cond_a6d

    .line 2514
    .line 2515
    iget-wide v5, v14, Landroid/system/StructStat;->st_mtime:J

    .line 2516
    .line 2517
    move-wide/from16 v38, v5

    .line 2518
    .line 2519
    iget-wide v5, v8, Landroid/system/StructStat;->st_mtime:J

    .line 2520
    .line 2521
    cmp-long v5, v38, v5

    .line 2522
    .line 2523
    if-nez v5, :cond_a6d

    .line 2524
    .line 2525
    iget-wide v5, v14, Landroid/system/StructStat;->st_ctime:J

    .line 2526
    .line 2527
    move-wide/from16 v38, v5

    .line 2528
    .line 2529
    iget-wide v5, v8, Landroid/system/StructStat;->st_ctime:J

    .line 2530
    .line 2531
    cmp-long v5, v38, v5

    .line 2532
    .line 2533
    if-nez v5, :cond_a6d

    .line 2534
    .line 2535
    iget v5, v14, Landroid/system/StructStat;->st_mode:I

    .line 2536
    .line 2537
    iget v6, v8, Landroid/system/StructStat;->st_mode:I

    .line 2538
    .line 2539
    if-ne v5, v6, :cond_a6d

    .line 2540
    .line 2541
    iget v5, v14, Landroid/system/StructStat;->st_uid:I

    .line 2542
    .line 2543
    move-object/from16 v38, v13

    .line 2544
    .line 2545
    iget v13, v8, Landroid/system/StructStat;->st_uid:I

    .line 2546
    .line 2547
    if-ne v5, v13, :cond_a6d

    .line 2548
    .line 2549
    iget v5, v14, Landroid/system/StructStat;->st_gid:I

    .line 2550
    .line 2551
    move-object/from16 v39, v0

    .line 2552
    .line 2553
    iget v0, v8, Landroid/system/StructStat;->st_gid:I

    .line 2554
    .line 2555
    if-ne v5, v0, :cond_a6d

    .line 2556
    .line 2557
    move-object v5, v15

    .line 2558
    iget-wide v14, v14, Landroid/system/StructStat;->st_nlink:J

    .line 2559
    .line 2560
    move-wide/from16 v40, v14

    .line 2561
    .line 2562
    iget-wide v14, v8, Landroid/system/StructStat;->st_nlink:J

    .line 2563
    .line 2564
    cmp-long v40, v40, v14

    .line 2565
    .line 2566
    if-nez v40, :cond_a6d

    .line 2567
    .line 2568
    move-object/from16 v40, v5

    .line 2569
    .line 2570
    iget v5, v3, Landroid/system/StructStat;->st_mode:I

    .line 2571
    .line 2572
    if-ne v5, v6, :cond_a6d

    .line 2573
    .line 2574
    iget v5, v3, Landroid/system/StructStat;->st_uid:I

    .line 2575
    .line 2576
    if-ne v5, v13, :cond_a6d

    .line 2577
    .line 2578
    iget v5, v3, Landroid/system/StructStat;->st_gid:I

    .line 2579
    .line 2580
    if-ne v5, v0, :cond_a6d

    .line 2581
    .line 2582
    iget-wide v5, v3, Landroid/system/StructStat;->st_nlink:J

    .line 2583
    .line 2584
    cmp-long v0, v5, v14

    .line 2585
    .line 2586
    if-nez v0, :cond_a6d

    .line 2587
    .line 2588
    iget-wide v5, v3, Landroid/system/StructStat;->st_size:J

    .line 2589
    .line 2590
    cmp-long v0, v5, v36

    .line 2591
    .line 2592
    if-nez v0, :cond_a6d

    .line 2593
    .line 2594
    new-instance v0, Lorg/json/JSONArray;

    .line 2595
    .line 2596
    invoke-virtual/range {v24 .. v24}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2597
    .line 2598
    .line 2599
    move-result-object v46

    .line 2600
    iget v1, v8, Landroid/system/StructStat;->st_mode:I

    .line 2601
    .line 2602
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2603
    .line 2604
    .line 2605
    move-result-object v47

    .line 2606
    iget v1, v8, Landroid/system/StructStat;->st_uid:I

    .line 2607
    .line 2608
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2609
    .line 2610
    .line 2611
    move-result-object v48

    .line 2612
    iget v1, v8, Landroid/system/StructStat;->st_gid:I

    .line 2613
    .line 2614
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2615
    .line 2616
    .line 2617
    move-result-object v49

    .line 2618
    iget-wide v5, v8, Landroid/system/StructStat;->st_size:J

    .line 2619
    .line 2620
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2621
    .line 2622
    .line 2623
    move-result-object v50

    .line 2624
    invoke-static/range {v38 .. v38}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 2625
    .line 2626
    .line 2627
    move-result-object v51

    .line 2628
    filled-new-array/range {v46 .. v51}, [Ljava/lang/Object;

    .line 2629
    .line 2630
    .line 2631
    move-result-object v1

    .line 2632
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2633
    .line 2634
    .line 2635
    move-result-object v1

    .line 2636
    invoke-direct {v0, v1}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V
    :try_end_a4e
    .catchall {:try_start_956 .. :try_end_a4e} :catchall_a6a

    .line 2637
    .line 2638
    .line 2639
    invoke-virtual {v4}, Ljava/io/FileInputStream;->close()V

    .line 2640
    .line 2641
    .line 2642
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2643
    .line 2644
    .line 2645
    move-object/from16 v1, v28

    .line 2646
    .line 2647
    move-object/from16 v3, v29

    .line 2648
    .line 2649
    move-object/from16 v8, v30

    .line 2650
    .line 2651
    move-object/from16 v14, v31

    .line 2652
    .line 2653
    move-object/from16 v4, v32

    .line 2654
    .line 2655
    move-object/from16 v13, v33

    .line 2656
    .line 2657
    move-object/from16 v5, v34

    .line 2658
    .line 2659
    move-object/from16 v6, v35

    .line 2660
    .line 2661
    move-object/from16 v0, v39

    .line 2662
    .line 2663
    move-object/from16 v15, v40

    .line 2664
    .line 2665
    goto/16 :goto_924

    .line 2666
    .line 2667
    :catchall_a6a
    move-exception v0

    .line 2668
    move-object v1, v0

    .line 2669
    goto :goto_a89

    .line 2670
    :cond_a6d
    :try_start_a6d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2671
    .line 2672
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2673
    .line 2674
    .line 2675
    throw v0

    .line 2676
    :cond_a73
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2677
    .line 2678
    move-object/from16 v3, v25

    .line 2679
    .line 2680
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2681
    .line 2682
    .line 2683
    throw v0

    .line 2684
    :cond_a7b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2685
    .line 2686
    invoke-direct {v0, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2687
    .line 2688
    .line 2689
    throw v0

    .line 2690
    :cond_a81
    const-string v0, "CMT_USERS_ORPHAN_METADATA_FILE"

    .line 2691
    .line 2692
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 2693
    .line 2694
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2695
    .line 2696
    .line 2697
    throw v1
    :try_end_a89
    .catchall {:try_start_a6d .. :try_end_a89} :catchall_a6a

    .line 2698
    :goto_a89
    :try_start_a89
    throw v1
    :try_end_a8a
    .catchall {:try_start_a89 .. :try_end_a8a} :catchall_a8a

    .line 2699
    :catchall_a8a
    move-exception v0

    .line 2700
    invoke-static {v4, v1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 2701
    .line 2702
    .line 2703
    throw v0

    .line 2704
    :cond_a8f
    move-object/from16 v39, v0

    .line 2705
    .line 2706
    move-object/from16 v29, v3

    .line 2707
    .line 2708
    move-object/from16 v32, v4

    .line 2709
    .line 2710
    move-object/from16 v34, v5

    .line 2711
    .line 2712
    move-object/from16 v35, v6

    .line 2713
    .line 2714
    move-object/from16 v30, v8

    .line 2715
    .line 2716
    move-object/from16 v33, v13

    .line 2717
    .line 2718
    move-object/from16 v31, v14

    .line 2719
    .line 2720
    move-object/from16 v40, v15

    .line 2721
    .line 2722
    move-object/from16 v3, v25

    .line 2723
    .line 2724
    invoke-static/range {v30 .. v30}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->stat(Ljava/io/File;)Landroid/system/StructStat;

    .line 2725
    .line 2726
    .line 2727
    move-result-object v0

    .line 2728
    if-eqz v0, :cond_c26

    .line 2729
    .line 2730
    iget-wide v4, v0, Landroid/system/StructStat;->st_dev:J

    .line 2731
    .line 2732
    iget-wide v12, v9, Landroid/system/StructStat;->st_dev:J

    .line 2733
    .line 2734
    cmp-long v4, v4, v12

    .line 2735
    .line 2736
    if-nez v4, :cond_c19

    .line 2737
    .line 2738
    iget-wide v4, v0, Landroid/system/StructStat;->st_ino:J

    .line 2739
    .line 2740
    iget-wide v12, v9, Landroid/system/StructStat;->st_ino:J

    .line 2741
    .line 2742
    cmp-long v4, v4, v12

    .line 2743
    .line 2744
    if-nez v4, :cond_c19

    .line 2745
    .line 2746
    iget v4, v0, Landroid/system/StructStat;->st_mode:I

    .line 2747
    .line 2748
    iget v5, v9, Landroid/system/StructStat;->st_mode:I

    .line 2749
    .line 2750
    if-ne v4, v5, :cond_c19

    .line 2751
    .line 2752
    iget v4, v0, Landroid/system/StructStat;->st_uid:I

    .line 2753
    .line 2754
    iget v5, v9, Landroid/system/StructStat;->st_uid:I

    .line 2755
    .line 2756
    if-ne v4, v5, :cond_c19

    .line 2757
    .line 2758
    iget v0, v0, Landroid/system/StructStat;->st_gid:I

    .line 2759
    .line 2760
    iget v4, v9, Landroid/system/StructStat;->st_gid:I

    .line 2761
    .line 2762
    if-ne v0, v4, :cond_c19

    .line 2763
    .line 2764
    invoke-virtual/range {v30 .. v30}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 2765
    .line 2766
    .line 2767
    move-result-object v0

    .line 2768
    if-eqz v0, :cond_c1c

    .line 2769
    .line 2770
    new-instance v4, Ljava/util/ArrayList;

    .line 2771
    .line 2772
    array-length v5, v0

    .line 2773
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 2774
    .line 2775
    .line 2776
    array-length v5, v0

    .line 2777
    const/4 v6, 0x0

    .line 2778
    :goto_ad9
    if-ge v6, v5, :cond_ae7

    .line 2779
    .line 2780
    aget-object v8, v0, v6

    .line 2781
    .line 2782
    invoke-virtual {v8}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2783
    .line 2784
    .line 2785
    move-result-object v8

    .line 2786
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2787
    .line 2788
    .line 2789
    add-int/lit8 v6, v6, 0x1

    .line 2790
    .line 2791
    goto :goto_ad9

    .line 2792
    :cond_ae7
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->sorted(Ljava/lang/Iterable;)Ljava/util/List;

    .line 2793
    .line 2794
    .line 2795
    move-result-object v0

    .line 2796
    new-instance v4, Ljava/util/ArrayList;

    .line 2797
    .line 2798
    invoke-static/range {v21 .. v21}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 2799
    .line 2800
    .line 2801
    move-result v5

    .line 2802
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 2803
    .line 2804
    .line 2805
    invoke-interface/range {v21 .. v21}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2806
    .line 2807
    .line 2808
    move-result-object v5

    .line 2809
    :goto_af8
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 2810
    .line 2811
    .line 2812
    move-result v6

    .line 2813
    if-eqz v6, :cond_b0c

    .line 2814
    .line 2815
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2816
    .line 2817
    .line 2818
    move-result-object v6

    .line 2819
    check-cast v6, Ljava/io/File;

    .line 2820
    .line 2821
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2822
    .line 2823
    .line 2824
    move-result-object v6

    .line 2825
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2826
    .line 2827
    .line 2828
    goto :goto_af8

    .line 2829
    :cond_b0c
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2830
    .line 2831
    .line 2832
    move-result v0

    .line 2833
    if-eqz v0, :cond_c19

    .line 2834
    .line 2835
    new-instance v0, Lorg/json/JSONArray;

    .line 2836
    .line 2837
    iget v1, v9, Landroid/system/StructStat;->st_mode:I

    .line 2838
    .line 2839
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2840
    .line 2841
    .line 2842
    move-result-object v1

    .line 2843
    iget v4, v9, Landroid/system/StructStat;->st_uid:I

    .line 2844
    .line 2845
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2846
    .line 2847
    .line 2848
    move-result-object v4

    .line 2849
    iget v5, v9, Landroid/system/StructStat;->st_gid:I

    .line 2850
    .line 2851
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2852
    .line 2853
    .line 2854
    move-result-object v5

    .line 2855
    new-instance v6, Lorg/json/JSONArray;

    .line 2856
    .line 2857
    invoke-direct {v6, v11}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 2858
    .line 2859
    .line 2860
    filled-new-array {v1, v4, v5, v6}, [Ljava/lang/Object;

    .line 2861
    .line 2862
    .line 2863
    move-result-object v1

    .line 2864
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2865
    .line 2866
    .line 2867
    move-result-object v1

    .line 2868
    invoke-direct {v0, v1}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 2869
    .line 2870
    .line 2871
    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 2872
    .line 2873
    .line 2874
    move-result-object v0

    .line 2875
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2876
    .line 2877
    .line 2878
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2879
    .line 2880
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 2881
    .line 2882
    .line 2883
    move-result-object v0

    .line 2884
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2885
    .line 2886
    .line 2887
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 2888
    .line 2889
    .line 2890
    move-result-object v0

    .line 2891
    goto/16 :goto_8db

    .line 2892
    .line 2893
    :goto_b4c
    invoke-static {v2, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(ILjava/lang/String;)Lorg/json/JSONObject;

    .line 2894
    .line 2895
    .line 2896
    move-result-object v1

    .line 2897
    if-nez v35, :cond_b5d

    .line 2898
    .line 2899
    move-object/from16 v5, v40

    .line 2900
    .line 2901
    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2902
    .line 2903
    .line 2904
    move-result v5

    .line 2905
    if-nez v5, :cond_b5b

    .line 2906
    .line 2907
    goto :goto_b5d

    .line 2908
    :cond_b5b
    const/4 v5, 0x0

    .line 2909
    goto :goto_b5e

    .line 2910
    :cond_b5d
    :goto_b5d
    const/4 v5, 0x1

    .line 2911
    :goto_b5e
    const-string v6, "metadataExists"

    .line 2912
    .line 2913
    invoke-virtual {v1, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 2914
    .line 2915
    .line 2916
    move-result-object v1

    .line 2917
    const-string v5, "metadataDirectorySha256"

    .line 2918
    .line 2919
    invoke-virtual {v1, v5, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2920
    .line 2921
    .line 2922
    move-result-object v0

    .line 2923
    if-eqz v35, :cond_b95

    .line 2924
    .line 2925
    move-object/from16 v1, v35

    .line 2926
    .line 2927
    iget v5, v1, Landroid/system/StructStat;->st_mode:I

    .line 2928
    .line 2929
    invoke-static {v5}, Landroid/system/OsConstants;->S_ISREG(I)Z

    .line 2930
    .line 2931
    .line 2932
    move-result v5

    .line 2933
    if-eqz v5, :cond_b93

    .line 2934
    .line 2935
    iget-wide v5, v1, Landroid/system/StructStat;->st_nlink:J

    .line 2936
    .line 2937
    cmp-long v1, v5, p0

    .line 2938
    .line 2939
    if-nez v1, :cond_b93

    .line 2940
    .line 2941
    invoke-static/range {v32 .. v32}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->attributes(Ljava/io/File;)Lkotlin/Pair;

    .line 2942
    .line 2943
    .line 2944
    move-result-object v1

    .line 2945
    iget-object v1, v1, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 2946
    .line 2947
    check-cast v1, Ljava/util/Map;

    .line 2948
    .line 2949
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2950
    .line 2951
    .line 2952
    move-result-object v1

    .line 2953
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 2954
    .line 2955
    .line 2956
    move-result-object v5

    .line 2957
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2958
    .line 2959
    .line 2960
    move-result v1

    .line 2961
    if-eqz v1, :cond_b93

    .line 2962
    .line 2963
    goto :goto_b95

    .line 2964
    :cond_b93
    const/4 v1, 0x0

    .line 2965
    goto :goto_b96

    .line 2966
    :cond_b95
    :goto_b95
    const/4 v1, 0x1

    .line 2967
    :goto_b96
    const-string v5, "metadataSafe"

    .line 2968
    .line 2969
    invoke-virtual {v0, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 2970
    .line 2971
    .line 2972
    move-result-object v0

    .line 2973
    const/4 v13, 0x1

    .line 2974
    invoke-static {v2, v10, v13}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packages(ILjava/lang/Object;Z)Ljava/util/List;

    .line 2975
    .line 2976
    .line 2977
    move-result-object v1

    .line 2978
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 2979
    .line 2980
    .line 2981
    move-result v5

    .line 2982
    if-eqz v5, :cond_ba9

    .line 2983
    .line 2984
    const/4 v5, 0x0

    .line 2985
    goto :goto_bd9

    .line 2986
    :cond_ba9
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2987
    .line 2988
    .line 2989
    move-result-object v1

    .line 2990
    const/4 v5, 0x0

    .line 2991
    :goto_bae
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 2992
    .line 2993
    .line 2994
    move-result v6

    .line 2995
    if-eqz v6, :cond_bd9

    .line 2996
    .line 2997
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2998
    .line 2999
    .line 3000
    move-result-object v6

    .line 3001
    check-cast v6, Landroid/content/pm/PackageInfo;

    .line 3002
    .line 3003
    iget-object v6, v6, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 3004
    .line 3005
    if-eqz v6, :cond_bd3

    .line 3006
    .line 3007
    iget v6, v6, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 3008
    .line 3009
    const/high16 v8, 0x800000

    .line 3010
    .line 3011
    and-int/2addr v6, v8

    .line 3012
    if-eqz v6, :cond_bd0

    .line 3013
    .line 3014
    add-int/lit8 v5, v5, 0x1

    .line 3015
    .line 3016
    if-ltz v5, :cond_bca

    .line 3017
    .line 3018
    goto :goto_bae

    .line 3019
    :cond_bca
    invoke-static {}, Lkotlin/UnsignedKt;->throwCountOverflow()V

    .line 3020
    .line 3021
    .line 3022
    const/16 v17, 0x0

    .line 3023
    .line 3024
    throw v17

    .line 3025
    :cond_bd0
    const/16 v17, 0x0

    .line 3026
    .line 3027
    goto :goto_bae

    .line 3028
    :cond_bd3
    const/16 v17, 0x0

    .line 3029
    .line 3030
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3031
    .line 3032
    .line 3033
    return-object v17

    .line 3034
    :cond_bd9
    :goto_bd9
    const-string v1, "packages"

    .line 3035
    .line 3036
    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 3037
    .line 3038
    .line 3039
    move-result-object v0

    .line 3040
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 3041
    .line 3042
    .line 3043
    move-result v1

    .line 3044
    if-eqz v1, :cond_be9

    .line 3045
    .line 3046
    const/4 v5, 0x0

    .line 3047
    :cond_be6
    const/16 v17, 0x0

    .line 3048
    .line 3049
    goto :goto_c0d

    .line 3050
    :cond_be9
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 3051
    .line 3052
    .line 3053
    move-result v1

    .line 3054
    const/4 v5, 0x0

    .line 3055
    const/4 v6, 0x0

    .line 3056
    :goto_bef
    if-ge v6, v1, :cond_be6

    .line 3057
    .line 3058
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 3059
    .line 3060
    .line 3061
    move-result-object v8

    .line 3062
    add-int/lit8 v6, v6, 0x1

    .line 3063
    .line 3064
    check-cast v8, Ljava/io/File;

    .line 3065
    .line 3066
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->stat(Ljava/io/File;)Landroid/system/StructStat;

    .line 3067
    .line 3068
    .line 3069
    move-result-object v8

    .line 3070
    if-eqz v8, :cond_c0a

    .line 3071
    .line 3072
    add-int/lit8 v5, v5, 0x1

    .line 3073
    .line 3074
    if-ltz v5, :cond_c04

    .line 3075
    .line 3076
    goto :goto_bef

    .line 3077
    :cond_c04
    invoke-static {}, Lkotlin/UnsignedKt;->throwCountOverflow()V

    .line 3078
    .line 3079
    .line 3080
    const/16 v17, 0x0

    .line 3081
    .line 3082
    throw v17

    .line 3083
    :cond_c0a
    const/16 v17, 0x0

    .line 3084
    .line 3085
    goto :goto_bef

    .line 3086
    :goto_c0d
    const-string v1, "dataPaths"

    .line 3087
    .line 3088
    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 3089
    .line 3090
    .line 3091
    move-result-object v0

    .line 3092
    move-object/from16 v5, v39

    .line 3093
    .line 3094
    invoke-virtual {v5, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 3095
    .line 3096
    .line 3097
    goto :goto_c4f

    .line 3098
    :cond_c19
    const/16 v17, 0x0

    .line 3099
    .line 3100
    goto :goto_c22

    .line 3101
    :cond_c1c
    const/16 v17, 0x0

    .line 3102
    .line 3103
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3104
    .line 3105
    .line 3106
    return-object v17

    .line 3107
    :goto_c22
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3108
    .line 3109
    .line 3110
    return-object v17

    .line 3111
    :cond_c26
    const/16 v17, 0x0

    .line 3112
    .line 3113
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3114
    .line 3115
    .line 3116
    return-object v17

    .line 3117
    :cond_c2c
    const/16 v17, 0x0

    .line 3118
    .line 3119
    invoke-static {v12}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3120
    .line 3121
    .line 3122
    return-object v17

    .line 3123
    :cond_c32
    move-object/from16 v3, v25

    .line 3124
    .line 3125
    const/16 v17, 0x0

    .line 3126
    .line 3127
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3128
    .line 3129
    .line 3130
    return-object v17

    .line 3131
    :cond_c3a
    const/16 v17, 0x0

    .line 3132
    .line 3133
    const-string v0, "CMT_USERS_ORPHAN_METADATA_TYPE"

    .line 3134
    .line 3135
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3136
    .line 3137
    .line 3138
    return-object v17

    .line 3139
    :cond_c42
    move-object/from16 v29, v3

    .line 3140
    .line 3141
    move-object/from16 v34, v5

    .line 3142
    .line 3143
    move-object/from16 v33, v13

    .line 3144
    .line 3145
    move-object/from16 v31, v14

    .line 3146
    .line 3147
    move-object/from16 v3, v25

    .line 3148
    .line 3149
    move-object/from16 v4, v45

    .line 3150
    .line 3151
    move-object v5, v0

    .line 3152
    :goto_c4f
    add-int/lit8 v2, v2, 0x1

    .line 3153
    .line 3154
    move-object/from16 v25, v3

    .line 3155
    .line 3156
    move-object/from16 v45, v4

    .line 3157
    .line 3158
    move-object v0, v5

    .line 3159
    move-object/from16 v3, v29

    .line 3160
    .line 3161
    move-object/from16 v14, v31

    .line 3162
    .line 3163
    move-object/from16 v13, v33

    .line 3164
    .line 3165
    move-object/from16 v26, v34

    .line 3166
    .line 3167
    const/16 v18, 0x40

    .line 3168
    .line 3169
    goto/16 :goto_82a

    .line 3170
    .line 3171
    :cond_c62
    move-object v5, v0

    .line 3172
    move-object/from16 v33, v13

    .line 3173
    .line 3174
    move-object/from16 v31, v14

    .line 3175
    .line 3176
    move-object/from16 v3, v25

    .line 3177
    .line 3178
    move-object/from16 v34, v26

    .line 3179
    .line 3180
    new-instance v0, Ljava/io/File;

    .line 3181
    .line 3182
    const-string v1, "/data/system/users"

    .line 3183
    .line 3184
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 3185
    .line 3186
    .line 3187
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 3188
    .line 3189
    .line 3190
    move-result-object v0

    .line 3191
    if-eqz v0, :cond_ce5

    .line 3192
    .line 3193
    array-length v1, v0

    .line 3194
    const/4 v9, 0x0

    .line 3195
    :goto_c7a
    if-ge v9, v1, :cond_cc7

    .line 3196
    .line 3197
    aget-object v2, v0, v9

    .line 3198
    .line 3199
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 3200
    .line 3201
    .line 3202
    move-result-object v3

    .line 3203
    const-string v4, "[0-9]+\\.xml"

    .line 3204
    .line 3205
    invoke-static {v3, v4, v3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 3206
    .line 3207
    .line 3208
    move-result v3

    .line 3209
    if-eqz v3, :cond_cb8

    .line 3210
    .line 3211
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 3212
    .line 3213
    .line 3214
    move-result-object v2

    .line 3215
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3216
    .line 3217
    .line 3218
    move-object/from16 v3, v31

    .line 3219
    .line 3220
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->removeSuffix(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 3221
    .line 3222
    .line 3223
    move-result-object v2

    .line 3224
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 3225
    .line 3226
    .line 3227
    move-result v2

    .line 3228
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3229
    .line 3230
    .line 3231
    move-result-object v4

    .line 3232
    move-object/from16 v6, v34

    .line 3233
    .line 3234
    invoke-interface {v6, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 3235
    .line 3236
    .line 3237
    move-result v4

    .line 3238
    if-nez v4, :cond_cbc

    .line 3239
    .line 3240
    const/16 v4, 0x3e3

    .line 3241
    .line 3242
    if-gt v4, v2, :cond_cb0

    .line 3243
    .line 3244
    const/16 v14, 0x3e8

    .line 3245
    .line 3246
    if-ge v2, v14, :cond_cb0

    .line 3247
    .line 3248
    goto :goto_cc0

    .line 3249
    :cond_cb0
    const-string v0, "CMT_USERS_UNSUPPORTED_METADATA"

    .line 3250
    .line 3251
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3252
    .line 3253
    .line 3254
    const/16 v17, 0x0

    .line 3255
    .line 3256
    return-object v17

    .line 3257
    :cond_cb8
    move-object/from16 v3, v31

    .line 3258
    .line 3259
    move-object/from16 v6, v34

    .line 3260
    .line 3261
    :cond_cbc
    const/16 v4, 0x3e3

    .line 3262
    .line 3263
    const/16 v14, 0x3e8

    .line 3264
    .line 3265
    :goto_cc0
    add-int/lit8 v9, v9, 0x1

    .line 3266
    .line 3267
    move-object/from16 v31, v3

    .line 3268
    .line 3269
    move-object/from16 v34, v6

    .line 3270
    .line 3271
    goto :goto_c7a

    .line 3272
    :cond_cc7
    new-instance v0, Lorg/json/JSONObject;

    .line 3273
    .line 3274
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 3275
    .line 3276
    .line 3277
    const-string v1, "schema"

    .line 3278
    .line 3279
    const/4 v13, 0x1

    .line 3280
    invoke-virtual {v0, v1, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 3281
    .line 3282
    .line 3283
    move-result-object v0

    .line 3284
    const-string v1, "users"

    .line 3285
    .line 3286
    move-object/from16 v13, v33

    .line 3287
    .line 3288
    invoke-virtual {v0, v1, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 3289
    .line 3290
    .line 3291
    move-result-object v0

    .line 3292
    const-string v1, "extraClones"

    .line 3293
    .line 3294
    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 3295
    .line 3296
    .line 3297
    move-result-object v0

    .line 3298
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3299
    .line 3300
    .line 3301
    return-object v0

    .line 3302
    :cond_ce5
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3303
    .line 3304
    .line 3305
    const/16 v17, 0x0

    .line 3306
    .line 3307
    return-object v17

    .line 3308
    :cond_ceb
    const/16 v17, 0x0

    .line 3309
    .line 3310
    const-string v0, "CMT_USERS_PM_UNAVAILABLE"

    .line 3311
    .line 3312
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3313
    .line 3314
    .line 3315
    return-object v17

    .line 3316
    :cond_cf3
    const/16 v17, 0x0

    .line 3317
    .line 3318
    const-string v0, "CMT_USERS_REGISTRY_MISMATCH"

    .line 3319
    .line 3320
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3321
    .line 3322
    .line 3323
    return-object v17

    .line 3324
    :cond_cfb
    move-object/from16 v17, v4

    .line 3325
    .line 3326
    invoke-static {v13}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3327
    .line 3328
    .line 3329
    return-object v17

    .line 3330
    :cond_d01
    move-object/from16 v17, v4

    .line 3331
    .line 3332
    invoke-static {v13}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3333
    .line 3334
    .line 3335
    return-object v17

    .line 3336
    :cond_d07
    move-object/from16 v17, v4

    .line 3337
    .line 3338
    invoke-static {v13}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3339
    .line 3340
    .line 3341
    return-object v17

    .line 3342
    :cond_d0d
    move-object/from16 v17, v4

    .line 3343
    .line 3344
    const-string v0, "CMT_USERS_LIST_INCONSISTENT"

    .line 3345
    .line 3346
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3347
    .line 3348
    .line 3349
    return-object v17

    .line 3350
    :cond_d15
    move-object/from16 v17, v4

    .line 3351
    .line 3352
    move-object v3, v6

    .line 3353
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3354
    .line 3355
    .line 3356
    return-object v17

    .line 3357
    :cond_d1c
    move-object/from16 v17, v4

    .line 3358
    .line 3359
    const-string v0, "CMT_USERS_ROOT_REQUIRED"

    .line 3360
    .line 3361
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 3362
    .line 3363
    .line 3364
    return-object v17

    .line 3365
    :cond_d24
    move-object/from16 v17, v4

    .line 3366
    .line 3367
    const-string v0, "Failed requirement."

    .line 3368
    .line 3369
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 3370
    .line 3371
    .line 3372
    return-object v17
.end method

.method public static synthetic collect$default(ILjava/lang/String;)Lorg/json/JSONObject;
    .registers 2

    .line 1
    and-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    if-eqz p0, :cond_6

    .line 4
    .line 5
    const-string p1, "all_private_v1"

    .line 6
    .line 7
    :cond_6
    const/4 p0, 0x0

    .line 8
    invoke-static {p1, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final collect$digest(Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Z)Ljava/lang/String;
    .registers 11

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {p1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_e
    if-ge v2, v1, :cond_60

    .line 16
    .line 17
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    check-cast v3, Landroid/content/pm/PackageInfo;

    .line 24
    .line 25
    new-instance v4, Lorg/json/JSONArray;

    .line 26
    .line 27
    iget-object v5, v3, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    iget-object v6, v3, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 33
    .line 34
    if-eqz v6, :cond_59

    .line 35
    .line 36
    iget v6, v6, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 37
    .line 38
    const v7, 0x186a0

    .line 39
    .line 40
    .line 41
    rem-int/2addr v6, v7

    .line 42
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-static {p0, v3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$installed(Ljava/util/Map;Landroid/content/pm/PackageInfo;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    filled-new-array {v5, v6, v7}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-static {v5}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    if-eqz p2, :cond_4c

    .line 63
    .line 64
    invoke-virtual {v3}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 65
    .line 66
    .line 67
    move-result-wide v6

    .line 68
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    goto :goto_4e

    .line 77
    :cond_4c
    sget-object v3, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 78
    .line 79
    :goto_4e
    invoke-static {v5, v3}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-direct {v4, v3}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_e

    .line 90
    :cond_59
    const-string p0, "Required value was null."

    .line 91
    .line 92
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const/4 p0, 0x0

    .line 96
    return-object p0

    .line 97
    :cond_60
    new-instance p0, Lorg/json/JSONArray;

    .line 98
    .line 99
    invoke-direct {p0, v0}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    sget-object p1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
.end method

.method public static final collect$installed(Ljava/util/Map;Landroid/content/pm/PackageInfo;)Z
    .registers 3

    .line 1
    if-eqz p0, :cond_11

    .line 2
    .line 3
    iget-object v0, p1, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Boolean;

    .line 10
    .line 11
    if-eqz p0, :cond_11

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_11
    iget-object p0, p1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    if-eqz p0, :cond_20

    .line 22
    .line 23
    iget p0, p0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 24
    .line 25
    const/high16 v0, 0x800000

    .line 26
    .line 27
    and-int/2addr p0, v0

    .line 28
    if-eqz p0, :cond_1f

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_1f
    return p1

    .line 33
    :cond_20
    const-string p0, "Required value was null."

    .line 34
    .line 35
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return p1
.end method

.method public static currentCn105BeforeOrder(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z
    .registers 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_e

    .line 13
    .line 14
    goto :goto_65

    .line 15
    :cond_e
    const-string v3, "v2_x9pro_cn17_105_glo17_102_keep"

    .line 16
    .line 17
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_65

    .line 22
    .line 23
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 24
    .line 25
    const-string v3, "7500cb15ccb1199bc630bd48bb63c6dddbf1d89552b325f0d9502780a88f559e"

    .line 26
    .line 27
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_65

    .line 32
    .line 33
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_65

    .line 40
    .line 41
    iget-boolean p0, v1, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->enabled:Z

    .line 42
    .line 43
    if-eqz p0, :cond_65

    .line 44
    .line 45
    iget-object p0, v1, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->channel:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_65

    .line 55
    .line 56
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 57
    .line 58
    const-string v0, "8d5e8f488adad3f9ff121645e6a8ea799848af3305487289ce70e8bcb39c0042"

    .line 59
    .line 60
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-nez p0, :cond_49

    .line 65
    .line 66
    iget-object p0, v1, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->repairs:Ljava/util/Set;

    .line 67
    .line 68
    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-eqz p0, :cond_65

    .line 73
    .line 74
    :cond_49
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 75
    .line 76
    const-string p1, "47641f7dae6208ed47f5a1d5267946f89f6c381c5ea403a15ac7d5a28771e22f"

    .line 77
    .line 78
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-eqz p0, :cond_65

    .line 83
    .line 84
    iget-object p0, v1, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 85
    .line 86
    if-eqz p0, :cond_5a

    .line 87
    .line 88
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/download/RomSource;->hash:Ljava/lang/String;

    .line 89
    .line 90
    goto :goto_5b

    .line 91
    :cond_5a
    const/4 p0, 0x0

    .line 92
    :goto_5b
    const-string p1, "fee511699b0947c0eea8e640475b706cc33cbfee6d60024c95a9c84d3408104b"

    .line 93
    .line 94
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_65

    .line 99
    .line 100
    const/4 p0, 0x1

    .line 101
    return p0

    .line 102
    :cond_65
    :goto_65
    return v2
.end method

.method public static excludedMarketFor(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Ljava/lang/String;
    .registers 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_12

    .line 9
    .line 10
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->firmwareMarket:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_12

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_12
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public static extractWireCalPlan(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_ca

    .line 3
    .line 4
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_b

    .line 9
    .line 10
    goto/16 :goto_ca

    .line 11
    .line 12
    :cond_b
    invoke-static {p0}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lkotlin/io/LinesSequence;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_13
    move-object v1, p0

    .line 21
    check-cast v1, Lkotlin/text/LinesIterator;

    .line 22
    .line 23
    invoke-virtual {v1}, Lkotlin/text/LinesIterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_ca

    .line 28
    .line 29
    invoke-virtual {v1}, Lkotlin/text/LinesIterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v2, "entry=bom="

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-static {v1, v2, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_13

    .line 51
    .line 52
    const-string v2, "entry="

    .line 53
    .line 54
    invoke-static {v2, v1}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    const/4 v2, 0x1

    .line 59
    new-array v2, v2, [C

    .line 60
    .line 61
    const/16 v4, 0x7c

    .line 62
    .line 63
    aput-char v4, v2, v3

    .line 64
    .line 65
    invoke-static {v1, v2}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    :cond_48
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    const-string v5, "bom="

    .line 78
    .line 79
    if-eqz v4, :cond_5e

    .line 80
    .line 81
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    move-object v6, v4

    .line 86
    check-cast v6, Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {v6, v5, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_48

    .line 93
    .line 94
    goto :goto_5f

    .line 95
    :cond_5e
    move-object v4, v0

    .line 96
    :goto_5f
    check-cast v4, Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v4, :cond_70

    .line 99
    .line 100
    invoke-static {v5, v4}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    goto :goto_71

    .line 113
    :cond_70
    move-object v2, v0

    .line 114
    :goto_71
    const-string v4, ""

    .line 115
    .line 116
    if-nez v2, :cond_76

    .line 117
    .line 118
    move-object v2, v4

    .line 119
    :cond_76
    if-eqz p1, :cond_86

    .line 120
    .line 121
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_13

    .line 134
    .line 135
    :cond_86
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    :cond_8a
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    const-string v1, "cal_plan="

    .line 144
    .line 145
    if-eqz p1, :cond_a0

    .line 146
    .line 147
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    move-object v2, p1

    .line 152
    check-cast v2, Ljava/lang/String;

    .line 153
    .line 154
    invoke-static {v2, v1, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_8a

    .line 159
    .line 160
    goto :goto_a1

    .line 161
    :cond_a0
    move-object p1, v0

    .line 162
    :goto_a1
    check-cast p1, Ljava/lang/String;

    .line 163
    .line 164
    if-eqz p1, :cond_bc

    .line 165
    .line 166
    invoke-static {v1, p1}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    if-eqz p0, :cond_bc

    .line 179
    .line 180
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 181
    .line 182
    invoke-virtual {p0, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    :cond_bc
    if-nez v0, :cond_bf

    .line 190
    .line 191
    goto :goto_c0

    .line 192
    :cond_bf
    move-object v4, v0

    .line 193
    :goto_c0
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result p0

    .line 197
    if-eqz p0, :cond_c9

    .line 198
    .line 199
    const-string p0, "none"

    .line 200
    .line 201
    return-object p0

    .line 202
    :cond_c9
    return-object v4

    .line 203
    :cond_ca
    :goto_ca
    return-object v0
.end method

.method public static fallbackNonAtomicMoveOrCopy(Ljava/io/File;Ljava/io/File;)V
    .registers 4

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_42

    .line 10
    .line 11
    :try_start_a
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v1, Ljava/nio/file/StandardCopyOption;->REPLACE_EXISTING:Ljava/nio/file/StandardCopyOption;

    .line 16
    .line 17
    filled-new-array {v1}, [Ljava/nio/file/CopyOption;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {p1, v0, v1}, Ljava/nio/file/Files;->move(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
    :try_end_17
    .catch Ljava/nio/file/AccessDeniedException; {:try_start_a .. :try_end_17} :catch_2d
    .catch Ljava/nio/file/AtomicMoveNotSupportedException; {:try_start_a .. :try_end_17} :catch_18

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catch_18
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object v1, Ljava/nio/file/StandardCopyOption;->REPLACE_EXISTING:Ljava/nio/file/StandardCopyOption;

    .line 30
    .line 31
    filled-new-array {v1}, [Ljava/nio/file/CopyOption;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {p1, v0, v1}, Ljava/nio/file/Files;->copy(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_41

    .line 46
    :catch_2d
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    sget-object v1, Ljava/nio/file/StandardCopyOption;->REPLACE_EXISTING:Ljava/nio/file/StandardCopyOption;

    .line 51
    .line 52
    filled-new-array {v1}, [Ljava/nio/file/CopyOption;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {p1, v0, v1}, Ljava/nio/file/Files;->copy(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z

    .line 64
    .line 65
    .line 66
    :goto_41
    return-void

    .line 67
    :cond_42
    const-string p0, "Refusing to overwrite symlink target: "

    .line 68
    .line 69
    invoke-static {p1, p0}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$4(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public static fromJson(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;
    .registers 34

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;

    .line 9
    .line 10
    const-string v2, "deviceId"

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string v3, "simOperatorNumeric"

    .line 20
    .line 21
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    const-string v4, "voiceRegState"

    .line 29
    .line 30
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    const-string v5, "dataRegState"

    .line 38
    .line 39
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    const-string v6, "activeLteBands"

    .line 47
    .line 48
    invoke-static {v6, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fromJson$intList(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    const-string v7, "activeNrBands"

    .line 53
    .line 54
    invoke-static {v7, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fromJson$intList(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    const-string v8, "disabledBandHits"

    .line 59
    .line 60
    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    const/4 v9, 0x0

    .line 65
    if-nez v8, :cond_45

    .line 66
    .line 67
    sget-object v8, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 68
    .line 69
    goto :goto_66

    .line 70
    :cond_45
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    invoke-static {v9, v10}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    new-instance v11, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-static {v10}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 81
    .line 82
    .line 83
    move-result v12

    .line 84
    invoke-direct {v11, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v10}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    :goto_5a
    move-object v12, v10

    .line 92
    check-cast v12, Lkotlin/ranges/IntProgressionIterator;

    .line 93
    .line 94
    iget-boolean v13, v12, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 95
    .line 96
    if-eqz v13, :cond_65

    .line 97
    .line 98
    invoke-static {v12, v8, v11}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 99
    .line 100
    .line 101
    goto :goto_5a

    .line 102
    :cond_65
    move-object v8, v11

    .line 103
    :goto_66
    const-string v10, "imsRegistered"

    .line 104
    .line 105
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    move-result v11

    .line 109
    const/4 v12, 0x0

    .line 110
    if-eqz v11, :cond_7e

    .line 111
    .line 112
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    if-nez v11, :cond_7e

    .line 117
    .line 118
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 119
    .line 120
    .line 121
    move-result v10

    .line 122
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    goto :goto_7f

    .line 127
    :cond_7e
    move-object v10, v12

    .line 128
    :goto_7f
    const-string v11, "vopsSupported"

    .line 129
    .line 130
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    if-eqz v13, :cond_95

    .line 135
    .line 136
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 137
    .line 138
    .line 139
    move-result v13

    .line 140
    if-nez v13, :cond_95

    .line 141
    .line 142
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v11

    .line 146
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 147
    .line 148
    .line 149
    move-result-object v12

    .line 150
    :cond_95
    const-string v11, "vietnamobileDetected"

    .line 151
    .line 152
    invoke-virtual {v0, v11, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 153
    .line 154
    .line 155
    move-result v11

    .line 156
    const-string v13, "wifiUp"

    .line 157
    .line 158
    invoke-virtual {v0, v13, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 159
    .line 160
    .line 161
    move-result v13

    .line 162
    const-string v14, "inetIface"

    .line 163
    .line 164
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v14

    .line 168
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    const-string v15, "inetValidated"

    .line 172
    .line 173
    invoke-virtual {v0, v15, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 174
    .line 175
    .line 176
    move-result v15

    .line 177
    const-string v9, "inetLossPct"

    .line 178
    .line 179
    move-object/from16 v16, v1

    .line 180
    .line 181
    const/4 v1, -0x1

    .line 182
    invoke-virtual {v0, v9, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 183
    .line 184
    .line 185
    move-result v9

    .line 186
    const-string v1, "imsIface"

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    move-object/from16 v18, v1

    .line 196
    .line 197
    const-string v1, "imsValidated"

    .line 198
    .line 199
    move-object/from16 v19, v2

    .line 200
    .line 201
    const/4 v2, 0x0

    .line 202
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    move/from16 p0, v1

    .line 207
    .line 208
    const-string v1, "dsrsStallCount"

    .line 209
    .line 210
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    const-string v2, "rsrp"

    .line 215
    .line 216
    move/from16 v20, v1

    .line 217
    .line 218
    const/16 v1, -0x3e7

    .line 219
    .line 220
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    move/from16 v21, v2

    .line 225
    .line 226
    const-string v2, "rxC0Rsrp"

    .line 227
    .line 228
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    move/from16 v22, v2

    .line 233
    .line 234
    const-string v2, "rxC1Rsrp"

    .line 235
    .line 236
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    move/from16 v23, v2

    .line 241
    .line 242
    const-string v2, "sinr10"

    .line 243
    .line 244
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    move/from16 v24, v2

    .line 249
    .line 250
    const-string v2, "targetPwr"

    .line 251
    .line 252
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    const-string v2, "maxFbrx"

    .line 257
    .line 258
    move/from16 v25, v1

    .line 259
    .line 260
    const/4 v1, -0x1

    .line 261
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    const-string v1, "n1Dis"

    .line 266
    .line 267
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    move-object/from16 v26, v1

    .line 275
    .line 276
    const-string v1, "mmfailE"

    .line 277
    .line 278
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 283
    .line 284
    .line 285
    move-object/from16 v27, v1

    .line 286
    .line 287
    const-string v1, "eratSim1"

    .line 288
    .line 289
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 294
    .line 295
    .line 296
    move-object/from16 v28, v1

    .line 297
    .line 298
    const-string v1, "eratSim2"

    .line 299
    .line 300
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    move-object/from16 v29, v1

    .line 308
    .line 309
    const-string v1, "e5goptSim1"

    .line 310
    .line 311
    move/from16 v30, v2

    .line 312
    .line 313
    const/4 v2, -0x1

    .line 314
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    move/from16 v17, v1

    .line 319
    .line 320
    const-string v1, "e5goptSim2"

    .line 321
    .line 322
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    const-string v2, "ciregSim1"

    .line 327
    .line 328
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v31

    .line 332
    invoke-virtual/range {v31 .. v31}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 333
    .line 334
    .line 335
    const-string v2, "ciregSim2"

    .line 336
    .line 337
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v32

    .line 341
    invoke-virtual/range {v32 .. v32}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 342
    .line 343
    .line 344
    move/from16 v2, v30

    .line 345
    .line 346
    move/from16 v30, v1

    .line 347
    .line 348
    move-object/from16 v1, v16

    .line 349
    .line 350
    move-object/from16 v16, v18

    .line 351
    .line 352
    move/from16 v18, v20

    .line 353
    .line 354
    move/from16 v20, v22

    .line 355
    .line 356
    move/from16 v22, v24

    .line 357
    .line 358
    move/from16 v24, v2

    .line 359
    .line 360
    move v2, v15

    .line 361
    move v15, v9

    .line 362
    move-object v9, v10

    .line 363
    move-object v10, v12

    .line 364
    move v12, v13

    .line 365
    move-object v13, v14

    .line 366
    move v14, v2

    .line 367
    move-object/from16 v2, v19

    .line 368
    .line 369
    move/from16 v19, v21

    .line 370
    .line 371
    move/from16 v21, v23

    .line 372
    .line 373
    move/from16 v23, v25

    .line 374
    .line 375
    move-object/from16 v25, v26

    .line 376
    .line 377
    move-object/from16 v26, v27

    .line 378
    .line 379
    move-object/from16 v27, v28

    .line 380
    .line 381
    move-object/from16 v28, v29

    .line 382
    .line 383
    move/from16 v29, v17

    .line 384
    .line 385
    move/from16 v17, p0

    .line 386
    .line 387
    invoke-direct/range {v1 .. v32}, Lcom/xuannguyen/cmtoppo/core/VivoRfPostbootResult;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZLjava/lang/String;ZILjava/lang/String;ZIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    move-object/from16 v16, v1

    .line 391
    .line 392
    return-object v16
.end method

.method public static final fromJson$intList(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/util/List;
    .registers 5

    .line 1
    invoke-virtual {p1, p0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_9

    .line 6
    .line 7
    sget-object p0, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_9
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p1, v0}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-static {p1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_1f
    move-object v1, p1

    .line 33
    check-cast v1, Lkotlin/ranges/IntProgressionIterator;

    .line 34
    .line 35
    iget-boolean v2, v1, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 36
    .line 37
    if-eqz v2, :cond_36

    .line 38
    .line 39
    invoke-virtual {v1}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->getInt(I)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_1f

    .line 55
    :cond_36
    return-object v0
.end method

.method public static fromWire(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/CnCameraMode;
    .registers 5

    const/4 v0, 0x0

    if-eqz p0, :cond_17

    .line 64
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_17

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_18

    :cond_17
    move-object p0, v0

    :goto_18
    if-nez p0, :cond_1c

    const-string p0, ""

    .line 65
    :cond_1c
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->$ENTRIES:Lkotlin/enums/EnumEntriesList;

    .line 66
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    new-instance v2, Lkotlin/jvm/internal/ArrayIterator;

    invoke-direct {v2, v1}, Lkotlin/jvm/internal/ArrayIterator;-><init>(Lkotlin/collections/AbstractList;)V

    .line 68
    :cond_26
    invoke-virtual {v2}, Lkotlin/jvm/internal/ArrayIterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3c

    invoke-virtual {v2}, Lkotlin/jvm/internal/ArrayIterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 69
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->wire:Ljava/lang/String;

    .line 70
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_26

    move-object v0, v1

    .line 71
    :cond_3c
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    return-object v0
.end method

.method public static fromWire(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/RfMode;
    .registers 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_17

    .line 3
    .line 4
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_17

    .line 13
    .line 14
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    goto :goto_18

    .line 24
    :cond_17
    move-object p0, v0

    .line 25
    :goto_18
    if-nez p0, :cond_1c

    .line 26
    .line 27
    const-string p0, ""

    .line 28
    .line 29
    :cond_1c
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RfMode;->$ENTRIES:Lkotlin/enums/EnumEntriesList;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    new-instance v2, Lkotlin/jvm/internal/ArrayIterator;

    .line 35
    .line 36
    invoke-direct {v2, v1}, Lkotlin/jvm/internal/ArrayIterator;-><init>(Lkotlin/collections/AbstractList;)V

    .line 37
    .line 38
    .line 39
    :cond_26
    invoke-virtual {v2}, Lkotlin/jvm/internal/ArrayIterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_3c

    .line 44
    .line 45
    invoke-virtual {v2}, Lkotlin/jvm/internal/ArrayIterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    move-object v3, v1

    .line 50
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 51
    .line 52
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/RfMode;->wire:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_26

    .line 59
    .line 60
    move-object v0, v1

    .line 61
    :cond_3c
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 62
    .line 63
    return-object v0
.end method

.method public static fromWire(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;
    .registers 5

    const/4 v0, 0x0

    if-eqz p0, :cond_17

    .line 72
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_17

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_18

    :cond_17
    move-object p0, v0

    :goto_18
    if-nez p0, :cond_1c

    const-string p0, ""

    .line 73
    :cond_1c
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;->$ENTRIES:Lkotlin/enums/EnumEntriesList;

    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    new-instance v2, Lkotlin/jvm/internal/ArrayIterator;

    invoke-direct {v2, v1}, Lkotlin/jvm/internal/ArrayIterator;-><init>(Lkotlin/collections/AbstractList;)V

    .line 76
    :cond_26
    invoke-virtual {v2}, Lkotlin/jvm/internal/ArrayIterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3c

    invoke-virtual {v2}, Lkotlin/jvm/internal/ArrayIterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;

    .line 77
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;->wire:Ljava/lang/String;

    .line 78
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_26

    move-object v0, v1

    .line 79
    :cond_3c
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;

    return-object v0
.end method

.method public static fromWireOrDefault$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/CnCameraMode;
    .registers 3

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->Install:Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fromWire(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_c

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_c
    return-object p0
.end method

.method public static hasLiveFullRootPin(Ljava/io/File;)Z
    .registers 4

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "live-full-root.pin"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 13
    .line 14
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {p0, v2}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_27

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {p0, v0}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_27

    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    return p0

    .line 40
    :cond_27
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public static hasReceipt(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 6

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_3
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->applies(Ljava/lang/String;Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_14

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_14
    const-string v0, "session.sha"

    .line 22
    .line 23
    const/16 v1, 0x80

    .line 24
    .line 25
    invoke-static {p1, v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v2, "99f87205e467613cbeb829f214066e3d8e9b78d2a27fdffacda14da043828741"

    .line 38
    .line 39
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_a5

    .line 44
    .line 45
    const-string v0, "profile.sha"

    .line 46
    .line 47
    invoke-static {p1, v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v2, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b"

    .line 60
    .line 61
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_a5

    .line 66
    .line 67
    const-string v0, "effective-contract.sha"

    .line 68
    .line 69
    invoke-static {p1, v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_a5

    .line 88
    .line 89
    const-string v0, "source.slot"

    .line 90
    .line 91
    invoke-static {p1, v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const-string v2, "a"

    .line 104
    .line 105
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_a5

    .line 110
    .line 111
    const-string v0, "data.policy"

    .line 112
    .line 113
    invoke-static {p1, v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    const-string v2, "keep"

    .line 126
    .line 127
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_a5

    .line 132
    .line 133
    new-instance v0, Lorg/json/JSONObject;

    .line 134
    .line 135
    const-string v2, "preservation.refresh.prepared.json"

    .line 136
    .line 137
    const/16 v3, 0x4000

    .line 138
    .line 139
    invoke-static {p1, v2, v3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-direct {v0, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const-string v2, "users.apk.sha"

    .line 147
    .line 148
    invoke-static {p1, v2, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-static {v0, p0, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->validateReceiptSummary(Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 164
    .line 165
    goto :goto_b2

    .line 166
    :cond_a5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 167
    .line 168
    const-string p1, "Check failed."

    .line 169
    .line 170
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p0
    :try_end_ad
    .catchall {:try_start_3 .. :try_end_ad} :catchall_ad

    .line 174
    :catchall_ad
    move-exception p0

    .line 175
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    :goto_b2
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 180
    .line 181
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 182
    .line 183
    if-eqz v0, :cond_b9

    .line 184
    .line 185
    move-object p0, p1

    .line 186
    :cond_b9
    check-cast p0, Ljava/lang/Boolean;

    .line 187
    .line 188
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    return p0
.end method

.method public static isDeepGnssFlow(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_23

    .line 9
    .line 10
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/GeneratedOemPolicy;->VIVO_RF_UPGRADE_POLICIES:Ljava/util/Map;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoRfUpgradePolicy;

    .line 19
    .line 20
    if-eqz p0, :cond_18

    .line 21
    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/GeneratedVivoRfUpgradePolicy;->mode:Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_19

    .line 25
    :cond_18
    const/4 p0, 0x0

    .line 26
    :goto_19
    const-string v0, "gnss_v2"

    .line 27
    .line 28
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_23

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_23
    const/4 p0, 0x0

    .line 37
    return p0
.end method

.method public static isFinishedJob(Ljava/io/File;)Z
    .registers 13

    .line 1
    const-string v0, "done"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2d

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 13
    .line 14
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 15
    .line 16
    const/4 v10, 0x0

    .line 17
    const/16 v11, 0xfef

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const-string v6, ""

    .line 24
    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    invoke-direct/range {v1 .. v11}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0, v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->engineCancelled:Z

    .line 40
    .line 41
    if-eqz p0, :cond_2b

    .line 42
    .line 43
    goto :goto_2d

    .line 44
    :cond_2b
    const/4 p0, 0x0

    .line 45
    return p0

    .line 46
    :cond_2d
    :goto_2d
    const/4 p0, 0x1

    .line 47
    return p0
.end method

.method public static isFinishedReselectableJob(Ljava/io/File;)Z
    .registers 3

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 2
    .line 3
    const-string v0, "done"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->cancelled(Ljava/io/File;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->vivoSm31CleanRollback(Ljava/io/File;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez v0, :cond_19

    .line 18
    .line 19
    if-nez v1, :cond_19

    .line 20
    .line 21
    if-eqz p0, :cond_17

    .line 22
    .line 23
    goto :goto_19

    .line 24
    :cond_17
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_19
    :goto_19
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public static isVivoArbConfirmed(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 10

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRequiresArbConfirmation()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    return v1

    .line 15
    :cond_e
    new-instance v0, Ljava/io/File;

    .line 16
    .line 17
    const-string v2, "vivo_arb_confirmed.txt"

    .line 18
    .line 19
    invoke-direct {v0, p1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 27
    .line 28
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {p1, v3}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 v3, 0x0

    .line 37
    if-eqz p1, :cond_27

    .line 38
    .line 39
    return v3

    .line 40
    :cond_27
    :try_start_27
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {p1, v2}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_85

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 55
    .line 56
    .line 57
    move-result-wide v4

    .line 58
    const-wide/16 v6, 0x1

    .line 59
    .line 60
    cmp-long p1, v6, v4

    .line 61
    .line 62
    if-gtz p1, :cond_85

    .line 63
    .line 64
    const-wide/16 v6, 0x401

    .line 65
    .line 66
    cmp-long p1, v4, v6

    .line 67
    .line 68
    if-gez p1, :cond_85

    .line 69
    .line 70
    new-instance p1, Lorg/json/JSONObject;

    .line 71
    .line 72
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 73
    .line 74
    invoke-static {v0, v2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-direct {p1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v0, "schema"

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-ne v0, v1, :cond_7f

    .line 88
    .line 89
    const-string v0, "profileHash"

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_7f

    .line 102
    .line 103
    const-string v0, "targetArb"

    .line 104
    .line 105
    const/4 v2, -0x1

    .line 106
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoTargetArb()Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    if-nez p0, :cond_78

    .line 115
    .line 116
    const/4 p0, -0x2

    .line 117
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    :cond_78
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    if-ne p1, p0, :cond_7f

    .line 126
    .line 127
    goto :goto_80

    .line 128
    :cond_7f
    move v1, v3

    .line 129
    :goto_80
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    goto :goto_92

    .line 134
    :cond_85
    const-string p0, "Failed requirement."

    .line 135
    .line 136
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 137
    .line 138
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw p1
    :try_end_8d
    .catchall {:try_start_27 .. :try_end_8d} :catchall_8d

    .line 142
    :catchall_8d
    move-exception p0

    .line 143
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    :goto_92
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 148
    .line 149
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 150
    .line 151
    if-eqz v0, :cond_99

    .line 152
    .line 153
    move-object p0, p1

    .line 154
    :cond_99
    check-cast p0, Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    return p0
.end method

.method public static keepRefused(Ljava/io/File;)Z
    .registers 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    const-string v1, "keep.refused"

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 16
    .line 17
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {p0, v0}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public static log(Ljava/io/File;Ljava/lang/String;ZLorg/json/JSONObject;)V
    .registers 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v0, Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "time"

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "message"

    .line 23
    .line 24
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "advanced"

    .line 29
    .line 30
    invoke-virtual {p1, v0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p3, :cond_28

    .line 35
    .line 36
    const-string p2, "uiText"

    .line 37
    .line 38
    invoke-virtual {p1, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    :cond_28
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, "\n"

    .line 50
    .line 51
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    sget-object p2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    new-instance p2, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;

    .line 68
    .line 69
    const/16 p3, 0x19

    .line 70
    .line 71
    invoke-direct {p2, p3}, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;-><init>(B)V

    .line 72
    .line 73
    .line 74
    iput-object p0, p2, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$0:Ljava/lang/Object;

    .line 75
    .line 76
    iput-object p1, p2, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$1:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 79
    .line 80
    .line 81
    :try_start_50
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-eqz p0, :cond_60

    .line 86
    .line 87
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-ne p1, p0, :cond_60

    .line 92
    .line 93
    const/4 p0, 0x1

    .line 94
    goto :goto_61

    .line 95
    :catchall_5e
    move-exception p0

    .line 96
    goto :goto_66

    .line 97
    :cond_60
    const/4 p0, 0x0

    .line 98
    :goto_61
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 99
    .line 100
    .line 101
    move-result-object p0
    :try_end_65
    .catchall {:try_start_50 .. :try_end_65} :catchall_5e

    .line 102
    goto :goto_6a

    .line 103
    :goto_66
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    :goto_6a
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 108
    .line 109
    instance-of p3, p0, Lkotlin/Result$Failure;

    .line 110
    .line 111
    if-eqz p3, :cond_71

    .line 112
    .line 113
    move-object p0, p1

    .line 114
    :cond_71
    check-cast p0, Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-eqz p0, :cond_8b

    .line 121
    .line 122
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/JobStore;->logWriter:Ljava/util/concurrent/ExecutorService;

    .line 123
    .line 124
    new-instance p1, Landroidx/activity/ComponentDialog$$ExternalSyntheticLambda0;

    .line 125
    .line 126
    const/16 p3, 0xc

    .line 127
    .line 128
    invoke-direct {p1, p3}, Landroidx/activity/ComponentDialog$$ExternalSyntheticLambda0;-><init>(B)V

    .line 129
    .line 130
    .line 131
    iput-object p2, p1, Landroidx/activity/ComponentDialog$$ExternalSyntheticLambda0;->f$0:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 134
    .line 135
    .line 136
    invoke-interface {p0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 137
    .line 138
    .line 139
    goto :goto_8e

    .line 140
    :cond_8b
    invoke-virtual {p2}, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->invoke()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    :goto_8e
    return-void
.end method

.method public static synthetic log$default(Ljava/io/File;Ljava/lang/String;)V
    .registers 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, p1, v1, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->log(Ljava/io/File;Ljava/lang/String;ZLorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static membership(Ljava/lang/Object;ILjava/util/ArrayList;Z)Ljava/util/LinkedHashMap;
    .registers 13

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, p0, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packages(ILjava/lang/Object;Z)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :cond_e
    :goto_e
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_29

    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    move-object v3, v2

    .line 26
    check-cast v3, Landroid/content/pm/PackageInfo;

    .line 27
    .line 28
    iget-object v3, v3, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 29
    .line 30
    const-string v4, "com.devsync.app"

    .line 31
    .line 32
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_e

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_e

    .line 42
    :cond_29
    invoke-static {v1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-static {p0}, Lkotlin/collections/MapsKt__MapsKt;->mapCapacity(I)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    const/16 v2, 0x10

    .line 51
    .line 52
    if-ge p0, v2, :cond_36

    .line 53
    .line 54
    move p0, v2

    .line 55
    :cond_36
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 56
    .line 57
    invoke-direct {v3, p0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    move v4, v0

    .line 65
    :goto_40
    const/4 v5, 0x0

    .line 66
    const-string v6, "Required value was null."

    .line 67
    .line 68
    if-ge v4, p0, :cond_61

    .line 69
    .line 70
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    add-int/lit8 v4, v4, 0x1

    .line 75
    .line 76
    check-cast v7, Landroid/content/pm/PackageInfo;

    .line 77
    .line 78
    iget-object v8, v7, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 79
    .line 80
    iget-object v7, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 81
    .line 82
    if-eqz v7, :cond_5d

    .line 83
    .line 84
    iget v5, v7, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 85
    .line 86
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-interface {v3, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    goto :goto_40

    .line 94
    :cond_5d
    invoke-static {v6}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    return-object v5

    .line 98
    :cond_61
    invoke-static {p2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    invoke-static {p0}, Lkotlin/collections/MapsKt__MapsKt;->mapCapacity(I)I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-ge p0, v2, :cond_6c

    .line 107
    .line 108
    move p0, v2

    .line 109
    :cond_6c
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 110
    .line 111
    invoke-direct {v1, p0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    move v4, v0

    .line 119
    :goto_76
    if-ge v4, p0, :cond_94

    .line 120
    .line 121
    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    add-int/lit8 v4, v4, 0x1

    .line 126
    .line 127
    check-cast v7, Landroid/content/pm/PackageInfo;

    .line 128
    .line 129
    iget-object v8, v7, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 130
    .line 131
    iget-object v7, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 132
    .line 133
    if-eqz v7, :cond_90

    .line 134
    .line 135
    iget v7, v7, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 136
    .line 137
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    goto :goto_76

    .line 145
    :cond_90
    invoke-static {v6}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return-object v5

    .line 149
    :cond_94
    const-string p0, "/data/user_de/"

    .line 150
    .line 151
    if-eqz p3, :cond_ab

    .line 152
    .line 153
    invoke-static {p1, p0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    const-string p2, "/data/user/"

    .line 158
    .line 159
    invoke-static {p1, p2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    filled-new-array {p0, p1}, [Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    goto :goto_bb

    .line 172
    :cond_ab
    new-instance p2, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {p2, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    :goto_bb
    new-instance p1, Ljava/util/ArrayList;

    .line 189
    .line 190
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 191
    .line 192
    .line 193
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    :goto_c4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 198
    .line 199
    .line 200
    move-result p2

    .line 201
    if-eqz p2, :cond_108

    .line 202
    .line 203
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    check-cast p2, Ljava/lang/String;

    .line 208
    .line 209
    new-instance v4, Ljava/io/File;

    .line 210
    .line 211
    invoke-direct {v4, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->stat(Ljava/io/File;)Landroid/system/StructStat;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    if-nez p2, :cond_e0

    .line 219
    .line 220
    if-nez p3, :cond_e0

    .line 221
    .line 222
    sget-object p2, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 223
    .line 224
    goto :goto_f4

    .line 225
    :cond_e0
    if-eqz p2, :cond_104

    .line 226
    .line 227
    iget p2, p2, Landroid/system/StructStat;->st_mode:I

    .line 228
    .line 229
    invoke-static {p2}, Landroid/system/OsConstants;->S_ISDIR(I)Z

    .line 230
    .line 231
    .line 232
    move-result p2

    .line 233
    if-eqz p2, :cond_fe

    .line 234
    .line 235
    invoke-virtual {v4}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    if-eqz p2, :cond_f8

    .line 240
    .line 241
    invoke-static {p2}, Lkotlin/collections/ArraysKt;->toList([Ljava/lang/Object;)Ljava/util/List;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    :goto_f4
    invoke-static {p2, p1}, Lkotlin/collections/CollectionsKt__MutableCollectionsKt;->addAll(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    .line 246
    .line 247
    .line 248
    goto :goto_c4

    .line 249
    :cond_f8
    const-string p0, "CMT_USERS_DATA_UNREADABLE"

    .line 250
    .line 251
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    return-object v5

    .line 255
    :cond_fe
    const-string p0, "CMT_USERS_DATA_TYPE"

    .line 256
    .line 257
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    return-object v5

    .line 261
    :cond_104
    invoke-static {v6}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    return-object v5

    .line 265
    :cond_108
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    if-eqz p1, :cond_113

    .line 274
    .line 275
    goto :goto_14a

    .line 276
    :cond_113
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    :goto_11b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 285
    .line 286
    .line 287
    move-result p2

    .line 288
    if-eqz p2, :cond_14a

    .line 289
    .line 290
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object p2

    .line 294
    check-cast p2, Ljava/util/Map$Entry;

    .line 295
    .line 296
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object p3

    .line 300
    invoke-virtual {v1, p3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object p3

    .line 304
    check-cast p3, Ljava/lang/Integer;

    .line 305
    .line 306
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object p2

    .line 310
    check-cast p2, Ljava/lang/Number;

    .line 311
    .line 312
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 313
    .line 314
    .line 315
    move-result p2

    .line 316
    if-eqz p3, :cond_144

    .line 317
    .line 318
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 319
    .line 320
    .line 321
    move-result p3

    .line 322
    if-ne p3, p2, :cond_144

    .line 323
    .line 324
    goto :goto_11b

    .line 325
    :cond_144
    const-string p0, "CMT_USERS_PACKAGE_LIST_CHANGED"

    .line 326
    .line 327
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    return-object v5

    .line 331
    :cond_14a
    :goto_14a
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    check-cast p1, Ljava/lang/Iterable;

    .line 336
    .line 337
    new-instance p2, Ljava/util/ArrayList;

    .line 338
    .line 339
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 340
    .line 341
    .line 342
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    :cond_159
    :goto_159
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 347
    .line 348
    .line 349
    move-result p3

    .line 350
    if-eqz p3, :cond_176

    .line 351
    .line 352
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object p3

    .line 356
    move-object v1, p3

    .line 357
    check-cast v1, Ljava/lang/String;

    .line 358
    .line 359
    invoke-interface {v3, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    if-nez v4, :cond_172

    .line 364
    .line 365
    invoke-interface {p0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    if-eqz v1, :cond_159

    .line 370
    .line 371
    :cond_172
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    goto :goto_159

    .line 375
    :cond_176
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 376
    .line 377
    invoke-static {p2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 378
    .line 379
    .line 380
    move-result p1

    .line 381
    invoke-static {p1}, Lkotlin/collections/MapsKt__MapsKt;->mapCapacity(I)I

    .line 382
    .line 383
    .line 384
    move-result p1

    .line 385
    if-ge p1, v2, :cond_183

    .line 386
    .line 387
    goto :goto_184

    .line 388
    :cond_183
    move v2, p1

    .line 389
    :goto_184
    invoke-direct {p0, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 393
    .line 394
    .line 395
    move-result p1

    .line 396
    :goto_18b
    if-ge v0, p1, :cond_1a2

    .line 397
    .line 398
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object p3

    .line 402
    add-int/lit8 v0, v0, 0x1

    .line 403
    .line 404
    move-object v1, p3

    .line 405
    check-cast v1, Ljava/lang/String;

    .line 406
    .line 407
    invoke-interface {v3, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    invoke-interface {p0, p3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    goto :goto_18b

    .line 419
    :cond_1a2
    return-object p0
.end method

.method public static monitorFor(Ljava/io/File;Ljava/lang/String;)Ljava/lang/Object;
    .registers 5

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->lockMonitors:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->canonicalKey(Ljava/io/File;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v1, ":"

    .line 8
    .line 9
    invoke-static {p1, v1, p0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;

    .line 14
    .line 15
    const/4 v1, 0x7

    .line 16
    invoke-direct {p1, v1}, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;-><init>(B)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda5;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v1, v2}, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda5;-><init>(B)V

    .line 23
    .line 24
    .line 25
    iput-object p1, v1, Lcom/xuannguyen/cmtoppo/service/ServiceClient$$ExternalSyntheticLambda5;->f$0:Lkotlin/jvm/functions/Function1;

    .line 26
    .line 27
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public static otaRestoreSettled(Ljava/io/File;)Z
    .registers 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_3
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    const-string v1, "ota-restore.json"

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 16
    .line 17
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {p0, v1}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_50

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    const-wide/16 v3, 0x1

    .line 32
    .line 33
    cmp-long p0, v3, v1

    .line 34
    .line 35
    if-gtz p0, :cond_50

    .line 36
    .line 37
    const-wide/16 v3, 0x1001

    .line 38
    .line 39
    cmp-long p0, v1, v3

    .line 40
    .line 41
    if-gez p0, :cond_50

    .line 42
    .line 43
    const-string p0, "RESTORED"

    .line 44
    .line 45
    const-string v1, "NOT_BLOCKED"

    .line 46
    .line 47
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {p0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance v1, Lorg/json/JSONObject;

    .line 56
    .line 57
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 58
    .line 59
    invoke-static {v0, v2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v0, "outcome"

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    goto :goto_5d

    .line 81
    :cond_50
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 82
    .line 83
    const-string v0, "Check failed."

    .line 84
    .line 85
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p0
    :try_end_58
    .catchall {:try_start_3 .. :try_end_58} :catchall_58

    .line 89
    :catchall_58
    move-exception p0

    .line 90
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    :goto_5d
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 95
    .line 96
    instance-of v1, p0, Lkotlin/Result$Failure;

    .line 97
    .line 98
    if-eqz v1, :cond_64

    .line 99
    .line 100
    move-object p0, v0

    .line 101
    :cond_64
    check-cast p0, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    return p0
.end method

.method public static packageIdentities(ILjava/lang/String;Z)Ljava/util/Set;
    .registers 11

    .line 1
    const-string v0, "android.app.AppGlobals"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getPackageManager"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_bc

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-static {p0, v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packages(ILjava/lang/Object;Z)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    new-instance v4, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    :cond_21
    :goto_21
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_3c

    .line 39
    .line 40
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    move-object v6, v5

    .line 45
    check-cast v6, Landroid/content/pm/PackageInfo;

    .line 46
    .line 47
    iget-object v6, v6, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 48
    .line 49
    const-string v7, "com.devsync.app"

    .line 50
    .line 51
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-nez v6, :cond_21

    .line 56
    .line 57
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_21

    .line 61
    :cond_3c
    const-string v3, "data_apps_user_v2"

    .line 62
    .line 63
    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    const/4 v3, 0x0

    .line 68
    if-nez p1, :cond_7e

    .line 69
    .line 70
    new-instance p0, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-static {v4}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    move p2, v3

    .line 84
    :goto_53
    if-ge p2, p1, :cond_79

    .line 85
    .line 86
    invoke-virtual {v4, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    add-int/lit8 p2, p2, 0x1

    .line 91
    .line 92
    check-cast v0, Landroid/content/pm/PackageInfo;

    .line 93
    .line 94
    iget-object v5, v0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 95
    .line 96
    if-eqz v5, :cond_73

    .line 97
    .line 98
    iget v5, v5, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 99
    .line 100
    const/high16 v6, 0x800000

    .line 101
    .line 102
    and-int/2addr v5, v6

    .line 103
    if-eqz v5, :cond_6a

    .line 104
    .line 105
    move v5, v1

    .line 106
    goto :goto_6b

    .line 107
    :cond_6a
    move v5, v3

    .line 108
    :goto_6b
    invoke-static {v0, v5}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packageIdentity(Landroid/content/pm/PackageInfo;Z)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    goto :goto_53

    .line 116
    :cond_73
    const-string p0, "Required value was null."

    .line 117
    .line 118
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    return-object v2

    .line 122
    :cond_79
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    return-object p0

    .line 127
    :cond_7e
    if-eqz p2, :cond_b6

    .line 128
    .line 129
    invoke-static {v0, p0, v4, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->membership(Ljava/lang/Object;ILjava/util/ArrayList;Z)Ljava/util/LinkedHashMap;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    new-instance p1, Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    :cond_8d
    :goto_8d
    if-ge v3, p2, :cond_b1

    .line 143
    .line 144
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    add-int/lit8 v3, v3, 0x1

    .line 149
    .line 150
    check-cast v0, Landroid/content/pm/PackageInfo;

    .line 151
    .line 152
    iget-object v1, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Ljava/lang/Boolean;

    .line 159
    .line 160
    if-eqz v1, :cond_aa

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packageIdentity(Landroid/content/pm/PackageInfo;Z)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    goto :goto_ab

    .line 171
    :cond_aa
    move-object v0, v2

    .line 172
    :goto_ab
    if-eqz v0, :cond_8d

    .line 173
    .line 174
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    goto :goto_8d

    .line 178
    :cond_b1
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0

    .line 183
    :cond_b6
    const-string p0, "CMT_USERS_UNLOCK_REQUIRED"

    .line 184
    .line 185
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    return-object v2

    .line 189
    :cond_bc
    const-string p0, "CMT_USERS_PM_UNAVAILABLE"

    .line 190
    .line 191
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    return-object v2
.end method

.method public static packageIdentity(Landroid/content/pm/PackageInfo;Z)Ljava/lang/String;
    .registers 5

    .line 1
    iget-object v0, p0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_39

    .line 4
    .line 5
    new-instance v1, Lorg/json/JSONArray;

    .line 6
    .line 7
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 13
    .line 14
    const v2, 0x186a0

    .line 15
    .line 16
    .line 17
    rem-int/2addr v0, v2

    .line 18
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    filled-new-array {p0, v0, p1}, [Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-direct {v1, p0}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    sget-object p1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :cond_39
    const-string p0, "Required value was null."

    .line 59
    .line 60
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x0

    .line 64
    return-object p0
.end method

.method public static packages(ILjava/lang/Object;Z)Ljava/util/List;
    .registers 6

    .line 1
    if-eqz p2, :cond_5

    .line 2
    .line 3
    const/16 p2, 0x2000

    .line 4
    .line 5
    goto :goto_6

    .line 6
    :cond_5
    const/4 p2, 0x0

    .line 7
    :goto_6
    or-int/lit16 p2, p2, 0x200

    .line 8
    .line 9
    const-string v0, "android.content.pm.IPackageManager"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 16
    .line 17
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 18
    .line 19
    filled-new-array {v1, v2}, [Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "getInstalledPackages"

    .line 24
    .line 25
    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    int-to-long v1, p2

    .line 30
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    filled-new-array {p2, p0}, [Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v0, p1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const-string p1, "CMT_USERS_PACKAGES_UNREADABLE"

    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    if-eqz p0, :cond_94

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v1, "getList"

    .line 56
    .line 57
    invoke-virtual {v0, v1, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, p0, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    instance-of v0, p0, Ljava/util/List;

    .line 66
    .line 67
    if-eqz v0, :cond_47

    .line 68
    .line 69
    check-cast p0, Ljava/util/List;

    .line 70
    .line 71
    goto :goto_48

    .line 72
    :cond_47
    move-object p0, p2

    .line 73
    :goto_48
    if-eqz p0, :cond_90

    .line 74
    .line 75
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    const/16 v0, 0x1000

    .line 80
    .line 81
    if-gt p1, v0, :cond_8a

    .line 82
    .line 83
    new-instance p1, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-static {p0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    :goto_5f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_71

    .line 101
    .line 102
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Landroid/content/pm/PackageInfo;

    .line 107
    .line 108
    iget-object v1, v1, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_5f

    .line 114
    :cond_71
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-ne p1, v0, :cond_8a

    .line 127
    .line 128
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/RuntimeStore$profiles$$inlined$sortedBy$1;

    .line 129
    .line 130
    const/4 p2, 0x4

    .line 131
    invoke-direct {p1, p2}, Lcom/xuannguyen/cmtoppo/core/RuntimeStore$profiles$$inlined$sortedBy$1;-><init>(B)V

    .line 132
    .line 133
    .line 134
    invoke-static {p0, p1}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0

    .line 139
    :cond_8a
    const-string p0, "Check failed."

    .line 140
    .line 141
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    return-object p2

    .line 145
    :cond_90
    invoke-static {p1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return-object p2

    .line 149
    :cond_94
    invoke-static {p1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-object p2
.end method

.method public static parse(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/WorkerObservation;
    .registers 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_c

    .line 3
    .line 4
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    goto :goto_d

    .line 13
    :cond_c
    move-object p0, v0

    .line 14
    :goto_d
    if-nez p0, :cond_11

    .line 15
    .line 16
    const-string p0, ""

    .line 17
    .line 18
    :cond_11
    const-string v1, "{"

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {p0, v1, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_32

    .line 26
    .line 27
    :try_start_1a
    new-instance v1, Lorg/json/JSONObject;

    .line 28
    .line 29
    invoke-direct {v1, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string p0, "state"

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_25
    .catchall {:try_start_1a .. :try_end_25} :catchall_26

    .line 38
    goto :goto_2b

    .line 39
    :catchall_26
    move-exception p0

    .line 40
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :goto_2b
    instance-of v1, p0, Lkotlin/Result$Failure;

    .line 45
    .line 46
    if-eqz v1, :cond_30

    .line 47
    .line 48
    move-object p0, v0

    .line 49
    :cond_30
    check-cast p0, Ljava/lang/String;

    .line 50
    .line 51
    :cond_32
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->$ENTRIES:Lkotlin/enums/EnumEntriesList;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    new-instance v2, Lkotlin/jvm/internal/ArrayIterator;

    .line 57
    .line 58
    invoke-direct {v2, v1}, Lkotlin/jvm/internal/ArrayIterator;-><init>(Lkotlin/collections/AbstractList;)V

    .line 59
    .line 60
    .line 61
    :cond_3c
    invoke-virtual {v2}, Lkotlin/jvm/internal/ArrayIterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_54

    .line 66
    .line 67
    invoke-virtual {v2}, Lkotlin/jvm/internal/ArrayIterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    move-object v3, v1

    .line 72
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-static {v3, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-eqz v3, :cond_3c

    .line 83
    .line 84
    move-object v0, v1

    .line 85
    :cond_54
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 86
    .line 87
    if-nez v0, :cond_5a

    .line 88
    .line 89
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 90
    .line 91
    :cond_5a
    return-object v0
.end method

.method public static pendingPrebootWork(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Z)Lcom/xuannguyen/cmtoppo/core/KeepCompletion$PendingPrebootWork;
    .registers 12

    .line 1
    const-string v0, "done"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 8
    .line 9
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v0, v2}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    if-nez v0, :cond_19

    .line 19
    .line 20
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$PendingPrebootWork;

    .line 21
    .line 22
    invoke-direct {p0, v2, v2}, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$PendingPrebootWork;-><init>(ZZ)V

    .line 23
    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_19
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$PendingPrebootWork;

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    if-nez p2, :cond_a6

    .line 30
    .line 31
    invoke-virtual {p1, v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->prebootDisplaySyncFor(Z)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_a6

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    :try_start_27
    new-instance v4, Ljava/io/File;

    .line 41
    .line 42
    const-string v5, "keep-display-preboot.ok"

    .line 43
    .line 44
    invoke-direct {v4, p0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v5, v1}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_89

    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/io/File;->length()J

    .line 62
    .line 63
    .line 64
    move-result-wide v5

    .line 65
    const-wide/16 v7, 0x1

    .line 66
    .line 67
    cmp-long v1, v7, v5

    .line 68
    .line 69
    if-gtz v1, :cond_89

    .line 70
    .line 71
    const-wide/16 v7, 0x1001

    .line 72
    .line 73
    cmp-long v1, v5, v7

    .line 74
    .line 75
    if-gez v1, :cond_89

    .line 76
    .line 77
    invoke-static {v4}, Lkotlin/io/FilesKt;->readLines$default(Ljava/io/File;)Ljava/util/ArrayList;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    const/4 v5, 0x2

    .line 86
    if-lt v4, v5, :cond_83

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Ljava/lang/CharSequence;

    .line 93
    .line 94
    const-string v5, "[a-f0-9]{64}"

    .line 95
    .line 96
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eqz v4, :cond_83

    .line 115
    .line 116
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iget-object v4, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetVersion:Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_83

    .line 127
    .line 128
    move v1, v3

    .line 129
    goto :goto_84

    .line 130
    :catchall_81
    move-exception v1

    .line 131
    goto :goto_91

    .line 132
    :cond_83
    move v1, v2

    .line 133
    :goto_84
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    goto :goto_95

    .line 138
    :cond_89
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 139
    .line 140
    const-string v4, "Check failed."

    .line 141
    .line 142
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw v1
    :try_end_91
    .catchall {:try_start_27 .. :try_end_91} :catchall_81

    .line 146
    :goto_91
    invoke-static {v1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    :goto_95
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 151
    .line 152
    instance-of v5, v1, Lkotlin/Result$Failure;

    .line 153
    .line 154
    if-eqz v5, :cond_9c

    .line 155
    .line 156
    move-object v1, v4

    .line 157
    :cond_9c
    check-cast v1, Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-nez v1, :cond_a6

    .line 164
    .line 165
    move v1, v3

    .line 166
    goto :goto_a7

    .line 167
    :cond_a6
    move v1, v2

    .line 168
    :goto_a7
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    if-eqz v4, :cond_c2

    .line 173
    .line 174
    if-nez p2, :cond_c2

    .line 175
    .line 176
    invoke-virtual {p1, v3}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->restoresOtaFor(Z)Z

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    if-nez p2, :cond_bb

    .line 181
    .line 182
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getProtectsConversionFromOta()Z

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    if-nez p1, :cond_c2

    .line 187
    .line 188
    :cond_bb
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->otaRestoreSettled(Ljava/io/File;)Z

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    if-nez p0, :cond_c2

    .line 193
    .line 194
    move v2, v3

    .line 195
    :cond_c2
    invoke-direct {v0, v1, v2}, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$PendingPrebootWork;-><init>(ZZ)V

    .line 196
    .line 197
    .line 198
    return-object v0
.end method

.method public static preloadOnlyChange(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z
    .registers 41

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "runtimeRevision"

    .line 6
    .line 7
    const-string v3, "oplus_system_space_same_build_v1"

    .line 8
    .line 9
    const-string v4, "displayTitle"

    .line 10
    .line 11
    const-string v5, "keepDataRelease"

    .line 12
    .line 13
    const-string v6, "payment_or_approval"

    .line 14
    .line 15
    const-string v7, "packageRetentionPolicy"

    .line 16
    .line 17
    const-string v8, "targetFirmware"

    .line 18
    .line 19
    const-string v9, "rootKind"

    .line 20
    .line 21
    const-string v10, "rootLabel"

    .line 22
    .line 23
    const-string v11, "rootAsset"

    .line 24
    .line 25
    const-string v12, "rootSha256"

    .line 26
    .line 27
    const-string v13, "sha256"

    .line 28
    .line 29
    const-string v14, "bytes"

    .line 30
    .line 31
    const-string v15, "forbiddenOperations"

    .line 32
    .line 33
    move-object/from16 v16, v2

    .line 34
    .line 35
    const-string v2, "admission"

    .line 36
    .line 37
    move-object/from16 v17, v15

    .line 38
    .line 39
    const-string v15, "any_binary_byte"

    .line 40
    .line 41
    move-object/from16 v18, v3

    .line 42
    .line 43
    const-string v3, "nvPolicy"

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-object/from16 v19, v4

    .line 49
    .line 50
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 51
    .line 52
    move-object/from16 v20, v4

    .line 53
    .line 54
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    .line 55
    .line 56
    move-object/from16 v21, v5

    .line 57
    .line 58
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 59
    .line 60
    move-object/from16 v22, v6

    .line 61
    .line 62
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-object/from16 v23, v2

    .line 68
    .line 69
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;

    .line 70
    .line 71
    move-object/from16 v24, v2

    .line 72
    .line 73
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rootHash:Ljava/lang/String;

    .line 74
    .line 75
    move-object/from16 v25, v15

    .line 76
    .line 77
    iget-object v15, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    .line 78
    .line 79
    move-object/from16 v26, v3

    .line 80
    .line 81
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 82
    .line 83
    move-object/from16 v27, v2

    .line 84
    .line 85
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 86
    .line 87
    :try_start_56
    invoke-static/range {p0 .. p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->currentCn105BeforeOrder(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 88
    .line 89
    .line 90
    move-result v28

    .line 91
    const/16 v29, 0x1

    .line 92
    .line 93
    if-eqz v28, :cond_60

    .line 94
    .line 95
    goto/16 :goto_596

    .line 96
    .line 97
    :cond_60
    if-eqz v3, :cond_67

    .line 98
    .line 99
    move-object/from16 v28, v4

    .line 100
    .line 101
    iget-object v4, v3, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->repairs:Ljava/util/Set;

    .line 102
    .line 103
    goto :goto_6a

    .line 104
    :cond_67
    move-object/from16 v28, v4

    .line 105
    .line 106
    const/4 v4, 0x0

    .line 107
    :goto_6a
    if-nez v4, :cond_6e

    .line 108
    .line 109
    sget-object v4, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 110
    .line 111
    :cond_6e
    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v4
    :try_end_72
    .catchall {:try_start_56 .. :try_end_72} :catchall_5a1

    .line 115
    move/from16 v30, v4

    .line 116
    .line 117
    const-string v4, "Failed requirement."

    .line 118
    .line 119
    if-nez v30, :cond_99

    .line 120
    .line 121
    :try_start_78
    const-string v31, "v2_x10pm_cn114_global106"

    .line 122
    .line 123
    const-string v32, "v2_x8_glo16_cn500"

    .line 124
    .line 125
    const-string v33, "v2_x9u_cn16_global602"

    .line 126
    .line 127
    const-string v34, "v2_x9u_glo16_sim_sms"

    .line 128
    .line 129
    const-string v35, "v2_cn16_global170102_cnmcf_guard"

    .line 130
    .line 131
    const-string v36, "v2_glo500_global170102_cnmcf_guard"

    .line 132
    .line 133
    const-string v37, "v2_glo600_global170102_cnmcf_guard"

    .line 134
    .line 135
    const-string v38, "v2_glo17_cn170102_restore"

    .line 136
    .line 137
    filled-new-array/range {v31 .. v38}, [Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v31

    .line 141
    move-object/from16 v32, v7

    .line 142
    .line 143
    invoke-static/range {v31 .. v31}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-interface {v7, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-eqz v7, :cond_59b

    .line 152
    .line 153
    goto :goto_9b

    .line 154
    :cond_99
    move-object/from16 v32, v7

    .line 155
    .line 156
    :goto_9b
    iget-object v7, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 157
    .line 158
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    if-eqz v7, :cond_59b

    .line 163
    .line 164
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    if-nez v7, :cond_59b

    .line 169
    .line 170
    new-instance v7, Lorg/json/JSONObject;

    .line 171
    .line 172
    move-object/from16 v31, v6

    .line 173
    .line 174
    new-instance v6, Ljava/lang/String;

    .line 175
    .line 176
    move-object/from16 v33, v8

    .line 177
    .line 178
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->raw:[B

    .line 179
    .line 180
    move-object/from16 v34, v2

    .line 181
    .line 182
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 183
    .line 184
    invoke-direct {v6, v8, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 185
    .line 186
    .line 187
    invoke-direct {v7, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    new-instance v6, Lorg/json/JSONObject;

    .line 191
    .line 192
    new-instance v8, Ljava/lang/String;

    .line 193
    .line 194
    move-object/from16 v35, v5

    .line 195
    .line 196
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->raw:[B

    .line 197
    .line 198
    invoke-direct {v8, v5, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 199
    .line 200
    .line 201
    invoke-direct {v6, v8}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_cb
    .catchall {:try_start_78 .. :try_end_cb} :catchall_5a1

    .line 202
    .line 203
    .line 204
    const-string v2, "Required value was null."

    .line 205
    .line 206
    if-eqz v30, :cond_1a6

    .line 207
    .line 208
    :try_start_cf
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    if-eqz v5, :cond_1a6

    .line 213
    .line 214
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getPublicOem()Z

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    if-eqz v5, :cond_1a6

    .line 219
    .line 220
    if-eqz v3, :cond_1a0

    .line 221
    .line 222
    iget-boolean v1, v3, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->enabled:Z

    .line 223
    .line 224
    if-eqz v1, :cond_19a

    .line 225
    .line 226
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getEnginePackages()Ljava/util/List;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    if-nez v1, :cond_19a

    .line 235
    .line 236
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->fields:Ljava/util/Set;

    .line 237
    .line 238
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->base(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-static {v1}, Landroidx/tracing/Trace;->encode(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/OemProfilePolicy;->base(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-static {v2}, Landroidx/tracing/Trace;->encode(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-eqz v1, :cond_194

    .line 259
    .line 260
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 261
    .line 262
    if-eqz v0, :cond_596

    .line 263
    .line 264
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->channel:Ljava/lang/String;

    .line 265
    .line 266
    iget-object v2, v3, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->channel:Ljava/lang/String;

    .line 267
    .line 268
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    if-eqz v1, :cond_18e

    .line 273
    .line 274
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getEnginePackages()Ljava/util/List;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-nez v1, :cond_18e

    .line 283
    .line 284
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getEnginePackages()Ljava/util/List;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    :goto_123
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    if-eqz v1, :cond_596

    .line 297
    .line 298
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;

    .line 303
    .line 304
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getPayloadFileSpec$app()Lorg/json/JSONObject;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    invoke-virtual {v3}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getEnginePackages()Ljava/util/List;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    if-eqz v5, :cond_13f

    .line 313
    .line 314
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 315
    .line 316
    .line 317
    move-result v6

    .line 318
    if-nez v6, :cond_188

    .line 319
    .line 320
    :cond_13f
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 321
    .line 322
    .line 323
    move-result-object v5

    .line 324
    :cond_143
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 325
    .line 326
    .line 327
    move-result v6

    .line 328
    if-eqz v6, :cond_188

    .line 329
    .line 330
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v6

    .line 334
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/EnginePackage;

    .line 335
    .line 336
    invoke-virtual {v6}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->getPayloadFileSpec$app()Lorg/json/JSONObject;

    .line 337
    .line 338
    .line 339
    move-result-object v7

    .line 340
    invoke-virtual {v6, v1}, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->compatibleRepairFor$app(Lcom/xuannguyen/cmtoppo/core/EnginePackage;)Z

    .line 341
    .line 342
    .line 343
    move-result v8

    .line 344
    if-eqz v8, :cond_143

    .line 345
    .line 346
    iget-object v8, v6, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->deliveryFormat:Ljava/lang/String;

    .line 347
    .line 348
    iget-object v9, v1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->deliveryFormat:Ljava/lang/String;

    .line 349
    .line 350
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v8

    .line 354
    if-eqz v8, :cond_143

    .line 355
    .line 356
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 357
    .line 358
    iget-object v8, v1, Lcom/xuannguyen/cmtoppo/core/EnginePackage;->archive:Lcom/xuannguyen/cmtoppo/download/RomSource;

    .line 359
    .line 360
    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v6

    .line 364
    if-eqz v6, :cond_143

    .line 365
    .line 366
    invoke-virtual {v7, v14}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 367
    .line 368
    .line 369
    move-result-wide v8

    .line 370
    invoke-virtual {v2, v14}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 371
    .line 372
    .line 373
    move-result-wide v10

    .line 374
    cmp-long v6, v8, v10

    .line 375
    .line 376
    if-nez v6, :cond_143

    .line 377
    .line 378
    invoke-virtual {v7, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    invoke-virtual {v2, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v7

    .line 386
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v6

    .line 390
    if-eqz v6, :cond_143

    .line 391
    .line 392
    goto :goto_123

    .line 393
    :cond_188
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 394
    .line 395
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    throw v0

    .line 399
    :cond_18e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 400
    .line 401
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    throw v0

    .line 405
    :cond_194
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 406
    .line 407
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    throw v0

    .line 411
    :cond_19a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 412
    .line 413
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    throw v0

    .line 417
    :cond_1a0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 418
    .line 419
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    throw v0

    .line 423
    :cond_1a6
    filled-new-array {v12, v11, v10, v9}, [Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v3

    .line 427
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    :cond_1b2
    :goto_1b2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 436
    .line 437
    .line 438
    move-result v5
    :try_end_1b6
    .catchall {:try_start_cf .. :try_end_1b6} :catchall_5a1

    .line 439
    const-string v8, "source"

    .line 440
    .line 441
    if-eqz v5, :cond_1e1

    .line 442
    .line 443
    :try_start_1ba
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v5

    .line 447
    check-cast v5, Ljava/lang/String;

    .line 448
    .line 449
    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v13

    .line 453
    invoke-virtual {v7, v5, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 457
    .line 458
    .line 459
    move-result-object v13

    .line 460
    invoke-virtual {v13, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 461
    .line 462
    .line 463
    move-result v13

    .line 464
    if-eqz v13, :cond_1b2

    .line 465
    .line 466
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 467
    .line 468
    .line 469
    move-result-object v13

    .line 470
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 471
    .line 472
    .line 473
    move-result-object v8

    .line 474
    invoke-virtual {v8, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v8

    .line 478
    invoke-virtual {v13, v5, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 479
    .line 480
    .line 481
    goto :goto_1b2

    .line 482
    :cond_1e1
    if-eqz v30, :cond_580

    .line 483
    .line 484
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 485
    .line 486
    .line 487
    move-result v3

    .line 488
    if-eqz v3, :cond_580

    .line 489
    .line 490
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 491
    .line 492
    .line 493
    move-result v3

    .line 494
    if-eqz v3, :cond_580

    .line 495
    .line 496
    new-instance v3, Lorg/json/JSONObject;

    .line 497
    .line 498
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    .line 499
    .line 500
    invoke-direct {v3, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    new-instance v5, Lorg/json/JSONObject;

    .line 504
    .line 505
    invoke-direct {v5, v15}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    filled-new-array {v12, v11, v10, v9}, [Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v9

    .line 512
    invoke-static {v9}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 513
    .line 514
    .line 515
    move-result-object v9

    .line 516
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 517
    .line 518
    .line 519
    move-result-object v9

    .line 520
    :goto_207
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 521
    .line 522
    .line 523
    move-result v10

    .line 524
    if-eqz v10, :cond_223

    .line 525
    .line 526
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v10

    .line 530
    check-cast v10, Ljava/lang/String;

    .line 531
    .line 532
    invoke-virtual {v3, v8}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 533
    .line 534
    .line 535
    move-result-object v11

    .line 536
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 537
    .line 538
    .line 539
    move-result-object v12

    .line 540
    invoke-virtual {v12, v10}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v12

    .line 544
    invoke-virtual {v11, v10, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 545
    .line 546
    .line 547
    goto :goto_207

    .line 548
    :cond_223
    const-string v8, "7e1eaadc2fb68fcaae33fad6e791b190b8cdefad7b52945acace4bbf23badb93"

    .line 549
    .line 550
    move-object/from16 v9, v35

    .line 551
    .line 552
    invoke-static {v9, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    move-result v8
    :try_end_22b
    .catchall {:try_start_1ba .. :try_end_22b} :catchall_5a1

    .line 556
    const-string v10, "identityLoaders"

    .line 557
    .line 558
    const-string v11, "qualificationSha256"

    .line 559
    .line 560
    const-string v12, "sourceFirmware"

    .line 561
    .line 562
    const-string v13, "familyProofSha256"

    .line 563
    .line 564
    if-eqz v8, :cond_294

    .line 565
    .line 566
    :try_start_235
    const-string v8, "1e8b071f3b3f59ad6023126c914672de5109978d176711e0312b228d5bdc8874"

    .line 567
    .line 568
    move-object/from16 v14, v34

    .line 569
    .line 570
    invoke-static {v14, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    move-result v8

    .line 574
    if-eqz v8, :cond_28f

    .line 575
    .line 576
    move-object/from16 v8, v33

    .line 577
    .line 578
    filled-new-array {v13, v10, v12, v8}, [Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v29

    .line 582
    invoke-static/range {v29 .. v29}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 583
    .line 584
    .line 585
    move-result-object v29

    .line 586
    invoke-interface/range {v29 .. v29}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 587
    .line 588
    .line 589
    move-result-object v29

    .line 590
    :goto_24d
    invoke-interface/range {v29 .. v29}, Ljava/util/Iterator;->hasNext()Z

    .line 591
    .line 592
    .line 593
    move-result v33

    .line 594
    if-eqz v33, :cond_26b

    .line 595
    .line 596
    invoke-interface/range {v29 .. v29}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v33

    .line 600
    move-object/from16 v34, v15

    .line 601
    .line 602
    move-object/from16 v15, v33

    .line 603
    .line 604
    check-cast v15, Ljava/lang/String;

    .line 605
    .line 606
    move-object/from16 v33, v2

    .line 607
    .line 608
    invoke-virtual {v6, v15}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v2

    .line 612
    invoke-virtual {v7, v15, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 613
    .line 614
    .line 615
    move-object/from16 v2, v33

    .line 616
    .line 617
    move-object/from16 v15, v34

    .line 618
    .line 619
    goto :goto_24d

    .line 620
    :cond_26b
    move-object/from16 v33, v2

    .line 621
    .line 622
    move-object/from16 v34, v15

    .line 623
    .line 624
    filled-new-array {v11, v10, v12, v8}, [Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 629
    .line 630
    .line 631
    move-result-object v2

    .line 632
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    move-result v8

    .line 640
    if-eqz v8, :cond_299

    .line 641
    .line 642
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v8

    .line 646
    check-cast v8, Ljava/lang/String;

    .line 647
    .line 648
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v15

    .line 652
    invoke-virtual {v3, v8, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 653
    .line 654
    .line 655
    goto :goto_27b

    .line 656
    :cond_28f
    move-object/from16 v33, v2

    .line 657
    .line 658
    :goto_291
    move-object/from16 v34, v15

    .line 659
    .line 660
    goto :goto_299

    .line 661
    :cond_294
    move-object/from16 v33, v2

    .line 662
    .line 663
    move-object/from16 v14, v34

    .line 664
    .line 665
    goto :goto_291

    .line 666
    :cond_299
    :goto_299
    const-string v2, "e8e863c61b493c048905efbf6e82026742ad0c6bcf8da6e7af8b17165d4dcfdc"

    .line 667
    .line 668
    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 669
    .line 670
    .line 671
    move-result v2

    .line 672
    if-eqz v2, :cond_2ef

    .line 673
    .line 674
    const-string v2, "e06810ed9b7c00b13d2d755a5a9b08053829f3b4855c17b3f89380833d75262e"

    .line 675
    .line 676
    invoke-static {v14, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 677
    .line 678
    .line 679
    move-result v2

    .line 680
    if-eqz v2, :cond_2ef

    .line 681
    .line 682
    const-string v2, "factoryAttestation"

    .line 683
    .line 684
    move-object/from16 v8, v32

    .line 685
    .line 686
    filled-new-array {v13, v10, v2, v8}, [Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v2

    .line 690
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 691
    .line 692
    .line 693
    move-result-object v2

    .line 694
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 695
    .line 696
    .line 697
    move-result-object v2

    .line 698
    :goto_2b9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 699
    .line 700
    .line 701
    move-result v9

    .line 702
    if-eqz v9, :cond_2cd

    .line 703
    .line 704
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    move-result-object v9

    .line 708
    check-cast v9, Ljava/lang/String;

    .line 709
    .line 710
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v14

    .line 714
    invoke-virtual {v7, v9, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 715
    .line 716
    .line 717
    goto :goto_2b9

    .line 718
    :cond_2cd
    const-string v2, "identity"

    .line 719
    .line 720
    filled-new-array {v11, v10, v2, v8}, [Ljava/lang/String;

    .line 721
    .line 722
    .line 723
    move-result-object v2

    .line 724
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 725
    .line 726
    .line 727
    move-result-object v2

    .line 728
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 729
    .line 730
    .line 731
    move-result-object v2

    .line 732
    :goto_2db
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 733
    .line 734
    .line 735
    move-result v8

    .line 736
    if-eqz v8, :cond_2ef

    .line 737
    .line 738
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v8

    .line 742
    check-cast v8, Ljava/lang/String;

    .line 743
    .line 744
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v9

    .line 748
    invoke-virtual {v3, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 749
    .line 750
    .line 751
    goto :goto_2db

    .line 752
    :cond_2ef
    const-string v2, "v2_n6_cn17_109_glo17_101_keep"

    .line 753
    .line 754
    move-object/from16 v8, v31

    .line 755
    .line 756
    invoke-static {v8, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 757
    .line 758
    .line 759
    move-result v2

    .line 760
    if-eqz v2, :cond_34c

    .line 761
    .line 762
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6PublicTrial()Z

    .line 763
    .line 764
    .line 765
    move-result v2

    .line 766
    if-eqz v2, :cond_34c

    .line 767
    .line 768
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getN6PublicTrial()Z

    .line 769
    .line 770
    .line 771
    move-result v2

    .line 772
    if-eqz v2, :cond_34c

    .line 773
    .line 774
    iget-boolean v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->manualRoot:Z

    .line 775
    .line 776
    if-nez v2, :cond_317

    .line 777
    .line 778
    const-string v2, "4d43e8ab421b92eb9e4614cdfe92369291f10ccbbf99b2d0f0edde90bf429074"

    .line 779
    .line 780
    move-object/from16 v9, v28

    .line 781
    .line 782
    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 783
    .line 784
    .line 785
    move-result v2

    .line 786
    if-eqz v2, :cond_314

    .line 787
    .line 788
    goto :goto_319

    .line 789
    :cond_314
    move-object/from16 v10, v27

    .line 790
    .line 791
    goto :goto_350

    .line 792
    :cond_317
    move-object/from16 v9, v28

    .line 793
    .line 794
    :goto_319
    const-string v2, "eebcfa7c5997c5c929434ef2d7eabf92a0a240f6be26bef6248360bbf904ffd3"

    .line 795
    .line 796
    move-object/from16 v10, v27

    .line 797
    .line 798
    invoke-static {v10, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 799
    .line 800
    .line 801
    move-result v2

    .line 802
    if-eqz v2, :cond_350

    .line 803
    .line 804
    invoke-virtual {v6, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 805
    .line 806
    .line 807
    move-result-object v2

    .line 808
    invoke-virtual {v3, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v14

    .line 812
    invoke-virtual {v7, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 813
    .line 814
    .line 815
    move-result-object v15

    .line 816
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 817
    .line 818
    .line 819
    move-result v14

    .line 820
    if-eqz v14, :cond_346

    .line 821
    .line 822
    invoke-virtual {v5, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v14

    .line 826
    invoke-static {v14, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 827
    .line 828
    .line 829
    move-result v14

    .line 830
    if-eqz v14, :cond_346

    .line 831
    .line 832
    invoke-virtual {v7, v13, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 833
    .line 834
    .line 835
    invoke-virtual {v3, v11, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 836
    .line 837
    .line 838
    goto :goto_350

    .line 839
    :cond_346
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 840
    .line 841
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 842
    .line 843
    .line 844
    throw v0

    .line 845
    :cond_34c
    move-object/from16 v10, v27

    .line 846
    .line 847
    move-object/from16 v9, v28

    .line 848
    .line 849
    :cond_350
    :goto_350
    const-string v2, "v2_x9_glo17_100_full_keep"

    .line 850
    .line 851
    invoke-static {v8, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 852
    .line 853
    .line 854
    move-result v2

    .line 855
    if-eqz v2, :cond_397

    .line 856
    .line 857
    invoke-virtual {v6, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 858
    .line 859
    .line 860
    move-result-object v2

    .line 861
    move-object/from16 v11, v26

    .line 862
    .line 863
    invoke-virtual {v2, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 864
    .line 865
    .line 866
    move-result-object v2

    .line 867
    move-object/from16 v13, v25

    .line 868
    .line 869
    invoke-static {v2, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 870
    .line 871
    .line 872
    move-result v2

    .line 873
    if-eqz v2, :cond_397

    .line 874
    .line 875
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 876
    .line 877
    .line 878
    move-result v2

    .line 879
    if-eqz v2, :cond_391

    .line 880
    .line 881
    invoke-virtual {v7, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 882
    .line 883
    .line 884
    move-result-object v2

    .line 885
    invoke-virtual {v3, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 886
    .line 887
    .line 888
    move-result-object v9

    .line 889
    invoke-virtual {v2, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 890
    .line 891
    .line 892
    move-result v10

    .line 893
    if-nez v10, :cond_38b

    .line 894
    .line 895
    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 896
    .line 897
    .line 898
    move-result v10

    .line 899
    if-nez v10, :cond_38b

    .line 900
    .line 901
    invoke-virtual {v2, v11, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 902
    .line 903
    .line 904
    invoke-virtual {v9, v11, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 905
    .line 906
    .line 907
    goto :goto_397

    .line 908
    :cond_38b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 909
    .line 910
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 911
    .line 912
    .line 913
    throw v0

    .line 914
    :cond_391
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 915
    .line 916
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 917
    .line 918
    .line 919
    throw v0

    .line 920
    :cond_397
    :goto_397
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getApprovalOnlyKeep()Z

    .line 921
    .line 922
    .line 923
    move-result v2
    :try_end_39b
    .catchall {:try_start_235 .. :try_end_39b} :catchall_5a1

    .line 924
    const-string v9, "v2_x9pro_glo17_102_full_keep"

    .line 925
    .line 926
    if-eqz v2, :cond_3ec

    .line 927
    .line 928
    :try_start_39f
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getQrKeep()Z

    .line 929
    .line 930
    .line 931
    move-result v2

    .line 932
    if-eqz v2, :cond_3ec

    .line 933
    .line 934
    const-string v2, "v2_x9pro_cn17_105_glo17_102_keep"

    .line 935
    .line 936
    filled-new-array {v9, v2}, [Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v2

    .line 940
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 941
    .line 942
    .line 943
    move-result-object v2

    .line 944
    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 945
    .line 946
    .line 947
    move-result v2

    .line 948
    if-eqz v2, :cond_3ec

    .line 949
    .line 950
    move-object/from16 v2, v23

    .line 951
    .line 952
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object v10

    .line 956
    const-string v11, "approval_only"

    .line 957
    .line 958
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 959
    .line 960
    .line 961
    move-result v10

    .line 962
    if-eqz v10, :cond_3e6

    .line 963
    .line 964
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object v10

    .line 968
    move-object/from16 v11, v22

    .line 969
    .line 970
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 971
    .line 972
    .line 973
    move-result v10

    .line 974
    if-eqz v10, :cond_3e6

    .line 975
    .line 976
    invoke-virtual {v3, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 977
    .line 978
    .line 979
    move-object/from16 v2, v21

    .line 980
    .line 981
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 982
    .line 983
    .line 984
    move-result-object v10

    .line 985
    invoke-virtual {v7, v2, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 986
    .line 987
    .line 988
    move-result-object v2

    .line 989
    move-object/from16 v10, v19

    .line 990
    .line 991
    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 992
    .line 993
    .line 994
    move-result-object v11

    .line 995
    invoke-virtual {v2, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 996
    .line 997
    .line 998
    goto :goto_3ec

    .line 999
    :cond_3e6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1000
    .line 1001
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1002
    .line 1003
    .line 1004
    throw v0
    :try_end_3ec
    .catchall {:try_start_39f .. :try_end_3ec} :catchall_5a1

    .line 1005
    :cond_3ec
    :goto_3ec
    const-string v2, "supportedUsers"

    .line 1006
    .line 1007
    const-string v10, "userPolicy"

    .line 1008
    .line 1009
    const-string v11, "keepUserPolicy"

    .line 1010
    .line 1011
    if-eqz v24, :cond_538

    .line 1012
    .line 1013
    :try_start_3f4
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;

    .line 1014
    .line 1015
    if-nez v12, :cond_538

    .line 1016
    .line 1017
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1018
    .line 1019
    .line 1020
    move-result v8

    .line 1021
    if-eqz v8, :cond_532

    .line 1022
    .line 1023
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 1024
    .line 1025
    if-nez v0, :cond_532

    .line 1026
    .line 1027
    move-object/from16 v0, v18

    .line 1028
    .line 1029
    move-object/from16 v8, v24

    .line 1030
    .line 1031
    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1032
    .line 1033
    .line 1034
    move-result v8

    .line 1035
    if-eqz v8, :cond_532

    .line 1036
    .line 1037
    new-instance v8, Lorg/json/JSONObject;

    .line 1038
    .line 1039
    if-eqz v20, :cond_52a

    .line 1040
    .line 1041
    invoke-virtual/range {v20 .. v20}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v9

    .line 1045
    invoke-direct {v8, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 1046
    .line 1047
    .line 1048
    const-string v9, "initializedSystemSpace"

    .line 1049
    .line 1050
    invoke-virtual {v8, v9, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1051
    .line 1052
    .line 1053
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/ArtPolicy;->canonical(Ljava/lang/Object;)Ljava/lang/String;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v0

    .line 1057
    iget-object v8, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 1058
    .line 1059
    if-eqz v8, :cond_522

    .line 1060
    .line 1061
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/ArtPolicy;->canonical(Ljava/lang/Object;)Ljava/lang/String;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v8

    .line 1065
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1066
    .line 1067
    .line 1068
    move-result v0

    .line 1069
    if-eqz v0, :cond_51c

    .line 1070
    .line 1071
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v0

    .line 1075
    invoke-virtual {v7, v11, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v0

    .line 1082
    invoke-virtual {v3, v10, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v0

    .line 1086
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v8

    .line 1090
    invoke-virtual {v0, v2, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1091
    .line 1092
    .line 1093
    const-string v0, "systemSpaceFirmwarePolicy"

    .line 1094
    .line 1095
    const-string v8, "systemSpaceEvidenceSha256"

    .line 1096
    .line 1097
    filled-new-array {v0, v8}, [Ljava/lang/String;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v0

    .line 1101
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v0

    .line 1109
    :goto_454
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1110
    .line 1111
    .line 1112
    move-result v8

    .line 1113
    if-eqz v8, :cond_468

    .line 1114
    .line 1115
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v8

    .line 1119
    check-cast v8, Ljava/lang/String;

    .line 1120
    .line 1121
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v9

    .line 1125
    invoke-virtual {v3, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1126
    .line 1127
    .line 1128
    goto :goto_454

    .line 1129
    :cond_468
    const-string v0, "start_system_space"

    .line 1130
    .line 1131
    const-string v8, "unlock_system_space"

    .line 1132
    .line 1133
    const-string v9, "register_probe_in_system_space"

    .line 1134
    .line 1135
    filled-new-array {v0, v8, v9}, [Ljava/lang/String;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v0

    .line 1139
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v0

    .line 1143
    move-object/from16 v8, v17

    .line 1144
    .line 1145
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v9

    .line 1149
    invoke-virtual {v9}, Lorg/json/JSONArray;->length()I

    .line 1150
    .line 1151
    .line 1152
    move-result v12

    .line 1153
    const/4 v13, 0x0

    .line 1154
    invoke-static {v13, v12}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v12

    .line 1158
    new-instance v14, Ljava/util/ArrayList;

    .line 1159
    .line 1160
    invoke-static {v12}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 1161
    .line 1162
    .line 1163
    move-result v15

    .line 1164
    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 1165
    .line 1166
    .line 1167
    invoke-virtual {v12}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v12

    .line 1171
    :goto_492
    move-object v15, v12

    .line 1172
    check-cast v15, Lkotlin/ranges/IntProgressionIterator;

    .line 1173
    .line 1174
    iget-boolean v15, v15, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 1175
    .line 1176
    if-eqz v15, :cond_4a8

    .line 1177
    .line 1178
    move-object v15, v12

    .line 1179
    check-cast v15, Lkotlin/ranges/IntProgressionIterator;

    .line 1180
    .line 1181
    invoke-virtual {v15}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 1182
    .line 1183
    .line 1184
    move-result v15

    .line 1185
    invoke-virtual {v9, v15}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v15

    .line 1189
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1190
    .line 1191
    .line 1192
    goto :goto_492

    .line 1193
    :cond_4a8
    new-instance v12, Ljava/util/ArrayList;

    .line 1194
    .line 1195
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 1196
    .line 1197
    .line 1198
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 1199
    .line 1200
    .line 1201
    move-result v15

    .line 1202
    :goto_4b1
    if-ge v13, v15, :cond_4ce

    .line 1203
    .line 1204
    move/from16 v17, v15

    .line 1205
    .line 1206
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v15

    .line 1210
    add-int/lit8 v13, v13, 0x1

    .line 1211
    .line 1212
    move/from16 v18, v13

    .line 1213
    .line 1214
    move-object v13, v15

    .line 1215
    check-cast v13, Ljava/lang/String;

    .line 1216
    .line 1217
    invoke-interface {v0, v13}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 1218
    .line 1219
    .line 1220
    move-result v13

    .line 1221
    if-eqz v13, :cond_4c9

    .line 1222
    .line 1223
    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1224
    .line 1225
    .line 1226
    :cond_4c9
    move/from16 v15, v17

    .line 1227
    .line 1228
    move/from16 v13, v18

    .line 1229
    .line 1230
    goto :goto_4b1

    .line 1231
    :cond_4ce
    invoke-virtual {v12, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1232
    .line 1233
    .line 1234
    move-result v12

    .line 1235
    if-eqz v12, :cond_516

    .line 1236
    .line 1237
    new-instance v12, Ljava/util/ArrayList;

    .line 1238
    .line 1239
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 1240
    .line 1241
    .line 1242
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 1243
    .line 1244
    .line 1245
    move-result v13

    .line 1246
    const/4 v15, 0x0

    .line 1247
    :goto_4de
    if-ge v15, v13, :cond_4fb

    .line 1248
    .line 1249
    move/from16 p0, v13

    .line 1250
    .line 1251
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v13

    .line 1255
    add-int/lit8 v15, v15, 0x1

    .line 1256
    .line 1257
    move-object/from16 v17, v14

    .line 1258
    .line 1259
    move-object v14, v13

    .line 1260
    check-cast v14, Ljava/lang/String;

    .line 1261
    .line 1262
    invoke-interface {v0, v14}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 1263
    .line 1264
    .line 1265
    move-result v14

    .line 1266
    if-nez v14, :cond_4f6

    .line 1267
    .line 1268
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1269
    .line 1270
    .line 1271
    :cond_4f6
    move/from16 v13, p0

    .line 1272
    .line 1273
    move-object/from16 v14, v17

    .line 1274
    .line 1275
    goto :goto_4de

    .line 1276
    :cond_4fb
    new-instance v0, Lorg/json/JSONArray;

    .line 1277
    .line 1278
    invoke-direct {v0, v12}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 1279
    .line 1280
    .line 1281
    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v0

    .line 1285
    invoke-virtual {v3, v8}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v12

    .line 1289
    invoke-virtual {v12}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v12

    .line 1293
    invoke-static {v0, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1294
    .line 1295
    .line 1296
    move-result v0

    .line 1297
    if-eqz v0, :cond_516

    .line 1298
    .line 1299
    invoke-virtual {v3, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1300
    .line 1301
    .line 1302
    goto :goto_538

    .line 1303
    :cond_516
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1304
    .line 1305
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1306
    .line 1307
    .line 1308
    throw v0

    .line 1309
    :cond_51c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1310
    .line 1311
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1312
    .line 1313
    .line 1314
    throw v0

    .line 1315
    :cond_522
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1316
    .line 1317
    move-object/from16 v1, v33

    .line 1318
    .line 1319
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1320
    .line 1321
    .line 1322
    throw v0

    .line 1323
    :cond_52a
    move-object/from16 v1, v33

    .line 1324
    .line 1325
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1326
    .line 1327
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1328
    .line 1329
    .line 1330
    throw v0

    .line 1331
    :cond_532
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1332
    .line 1333
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1334
    .line 1335
    .line 1336
    throw v0

    .line 1337
    :cond_538
    :goto_538
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 1338
    .line 1339
    if-eqz v0, :cond_55a

    .line 1340
    .line 1341
    if-eqz v20, :cond_554

    .line 1342
    .line 1343
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v0

    .line 1347
    invoke-virtual {v7, v11, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1348
    .line 1349
    .line 1350
    invoke-virtual {v5, v10}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v0

    .line 1354
    invoke-virtual {v3, v10, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1355
    .line 1356
    .line 1357
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v0

    .line 1361
    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1362
    .line 1363
    .line 1364
    goto :goto_55a

    .line 1365
    :cond_554
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1366
    .line 1367
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1368
    .line 1369
    .line 1370
    throw v0

    .line 1371
    :cond_55a
    :goto_55a
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/ArtPolicy;->canonical(Ljava/lang/Object;)Ljava/lang/String;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v0

    .line 1375
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/ArtPolicy;->canonical(Ljava/lang/Object;)Ljava/lang/String;

    .line 1376
    .line 1377
    .line 1378
    move-result-object v2

    .line 1379
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1380
    .line 1381
    .line 1382
    move-result v0

    .line 1383
    if-eqz v0, :cond_578

    .line 1384
    .line 1385
    const-string v0, "effectiveContract"

    .line 1386
    .line 1387
    move-object/from16 v2, v34

    .line 1388
    .line 1389
    invoke-virtual {v7, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v0

    .line 1393
    const-string v2, "effectiveContractSha256"

    .line 1394
    .line 1395
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 1396
    .line 1397
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1398
    .line 1399
    .line 1400
    goto :goto_580

    .line 1401
    :cond_578
    const-string v0, "Preload repair changed the execution contract"

    .line 1402
    .line 1403
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1404
    .line 1405
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1406
    .line 1407
    .line 1408
    throw v1

    .line 1409
    :cond_580
    :goto_580
    if-eqz v30, :cond_58a

    .line 1410
    .line 1411
    move-object/from16 v0, v16

    .line 1412
    .line 1413
    invoke-virtual {v7, v0}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 1414
    .line 1415
    .line 1416
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 1417
    .line 1418
    .line 1419
    :cond_58a
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/ArtPolicy;->canonical(Ljava/lang/Object;)Ljava/lang/String;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v0

    .line 1423
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/ArtPolicy;->canonical(Ljava/lang/Object;)Ljava/lang/String;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v1

    .line 1427
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1428
    .line 1429
    .line 1430
    move-result v29

    .line 1431
    :cond_596
    :goto_596
    invoke-static/range {v29 .. v29}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v0

    .line 1435
    goto :goto_5a6

    .line 1436
    :cond_59b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1437
    .line 1438
    invoke-direct {v0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1439
    .line 1440
    .line 1441
    throw v0
    :try_end_5a1
    .catchall {:try_start_3f4 .. :try_end_5a1} :catchall_5a1

    .line 1442
    :catchall_5a1
    move-exception v0

    .line 1443
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v0

    .line 1447
    :goto_5a6
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1448
    .line 1449
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 1450
    .line 1451
    if-eqz v2, :cond_5ad

    .line 1452
    .line 1453
    move-object v0, v1

    .line 1454
    :cond_5ad
    check-cast v0, Ljava/lang/Boolean;

    .line 1455
    .line 1456
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1457
    .line 1458
    .line 1459
    move-result v0

    .line 1460
    return v0
.end method

.method public static readCnCameraMode(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/CnCameraMode;
    .registers 3

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->CN_CAMERA_LOCK_SPEC:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readJsonModeRaw(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_b

    .line 8
    .line 9
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->Install:Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_b
    const-string v0, "install"

    .line 13
    .line 14
    const-string v1, "rollback"

    .line 15
    .line 16
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_24

    .line 29
    .line 30
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 31
    .line 32
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fromWireOrDefault$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_24
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->Install:Lcom/xuannguyen/cmtoppo/core/CnCameraMode;

    .line 38
    .line 39
    return-object p0
.end method

.method public static readJsonModeRaw(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;)Ljava/lang/String;
    .registers 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_4

    .line 3
    .line 4
    goto :goto_1b

    .line 5
    :cond_4
    new-instance v1, Ljava/io/File;

    .line 6
    .line 7
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;->fileName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 17
    .line 18
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {p0, v3}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1c

    .line 27
    .line 28
    :goto_1b
    return-object v0

    .line 29
    :cond_1c
    :try_start_1c
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {p0, v2}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_5c

    .line 42
    .line 43
    iget-short p0, p1, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;->maxBytes:S

    .line 44
    .line 45
    int-to-long p0, p0

    .line 46
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    const-wide/16 v4, 0x1

    .line 51
    .line 52
    cmp-long v4, v4, v2

    .line 53
    .line 54
    if-gtz v4, :cond_5c

    .line 55
    .line 56
    cmp-long p0, v2, p0

    .line 57
    .line 58
    if-gtz p0, :cond_5c

    .line 59
    .line 60
    new-instance p0, Lorg/json/JSONObject;

    .line 61
    .line 62
    sget-object p1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 63
    .line 64
    invoke-static {v1, p1}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string p1, "mode"

    .line 72
    .line 73
    const-string v1, ""

    .line 74
    .line 75
    invoke-virtual {p0, p1, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    goto :goto_68

    .line 91
    :catchall_5a
    move-exception p0

    .line 92
    goto :goto_64

    .line 93
    :cond_5c
    const-string p0, "Failed requirement."

    .line 94
    .line 95
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 96
    .line 97
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1
    :try_end_64
    .catchall {:try_start_1c .. :try_end_64} :catchall_5a

    .line 101
    :goto_64
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    :goto_68
    instance-of p1, p0, Lkotlin/Result$Failure;

    .line 106
    .line 107
    if-eqz p1, :cond_6d

    .line 108
    .line 109
    goto :goto_6e

    .line 110
    :cond_6d
    move-object v0, p0

    .line 111
    :goto_6e
    check-cast v0, Ljava/lang/String;

    .line 112
    .line 113
    return-object v0
.end method

.method public static readPersistedRfAiSummary(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;
    .registers 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    if-nez v0, :cond_5

    .line 4
    .line 5
    goto :goto_28

    .line 6
    :cond_5
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readRfCommittedRawMode(Ljava/io/File;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/RfMode;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 11
    .line 12
    const-string v2, "revert"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_14

    .line 19
    .line 20
    goto :goto_28

    .line 21
    :cond_14
    const-string v1, "vivo-rf-ai-summary.json"

    .line 22
    .line 23
    const/high16 v2, 0x10000

    .line 24
    .line 25
    invoke-static {v0, v1, v2}, Lkotlin/TuplesKt;->readBoundedJson(Ljava/io/File;Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_1f

    .line 30
    .line 31
    goto :goto_28

    .line 32
    :cond_1f
    const-string v1, "schema"

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eq v1, v2, :cond_2a

    .line 40
    .line 41
    :goto_28
    const/4 v0, 0x0

    .line 42
    return-object v0

    .line 43
    :cond_2a
    invoke-static {}, Lkotlin/UnsignedKt;->createListBuilder()Lkotlin/collections/builders/ListBuilder;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-string v3, "vivoRfUnprovisionedVolteSims"

    .line 48
    .line 49
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const/4 v4, 0x0

    .line 54
    if-eqz v3, :cond_8d

    .line 55
    .line 56
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    move v6, v4

    .line 61
    :goto_3c
    if-ge v6, v5, :cond_8d

    .line 62
    .line 63
    invoke-virtual {v3, v6}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    if-nez v7, :cond_45

    .line 68
    .line 69
    goto :goto_8a

    .line 70
    :cond_45
    const-string v8, "slot"

    .line 71
    .line 72
    invoke-virtual {v7, v8, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    if-gt v2, v10, :cond_8a

    .line 77
    .line 78
    const/4 v8, 0x3

    .line 79
    if-ge v10, v8, :cond_8a

    .line 80
    .line 81
    const-string v8, "plmn"

    .line 82
    .line 83
    invoke-static {v8, v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v11

    .line 87
    const-string v8, "carrier"

    .line 88
    .line 89
    invoke-static {v8, v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    if-nez v9, :cond_69

    .line 98
    .line 99
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-nez v9, :cond_69

    .line 104
    .line 105
    goto :goto_8a

    .line 106
    :cond_69
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    if-nez v9, :cond_75

    .line 111
    .line 112
    const-string v8, "SIM "

    .line 113
    .line 114
    invoke-static {v10, v8}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILjava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    :cond_75
    move-object v12, v8

    .line 119
    const-string v8, "smsNumber"

    .line 120
    .line 121
    invoke-static {v8, v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v13

    .line 125
    const-string v8, "smsBody"

    .line 126
    .line 127
    invoke-static {v8, v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v14

    .line 131
    new-instance v9, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;

    .line 132
    .line 133
    invoke-direct/range {v9 .. v14}, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v9}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    :cond_8a
    :goto_8a
    add-int/lit8 v6, v6, 0x1

    .line 140
    .line 141
    goto :goto_3c

    .line 142
    :cond_8d
    invoke-static {v1}, Lkotlin/UnsignedKt;->build(Lkotlin/collections/builders/ListBuilder;)Lkotlin/collections/builders/ListBuilder;

    .line 143
    .line 144
    .line 145
    move-result-object v13

    .line 146
    invoke-static {}, Lkotlin/UnsignedKt;->createListBuilder()Lkotlin/collections/builders/ListBuilder;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    const-string v3, "vivoRfChatMessages"

    .line 151
    .line 152
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    const-string v5, "round"

    .line 157
    .line 158
    if-eqz v3, :cond_d9

    .line 159
    .line 160
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    move v7, v4

    .line 165
    :goto_a4
    if-ge v7, v6, :cond_d9

    .line 166
    .line 167
    invoke-virtual {v3, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    if-nez v8, :cond_ad

    .line 172
    .line 173
    goto :goto_d6

    .line 174
    :cond_ad
    const-string v9, "role"

    .line 175
    .line 176
    invoke-static {v9, v8}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v9

    .line 180
    const-string v10, "textVi"

    .line 181
    .line 182
    invoke-static {v10, v8}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    if-nez v11, :cond_c0

    .line 191
    .line 192
    goto :goto_d6

    .line 193
    :cond_c0
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    if-nez v11, :cond_c7

    .line 198
    .line 199
    goto :goto_d6

    .line 200
    :cond_c7
    new-instance v11, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    .line 201
    .line 202
    invoke-virtual {v8, v5, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    if-ge v8, v2, :cond_d0

    .line 207
    .line 208
    move v8, v2

    .line 209
    :cond_d0
    invoke-direct {v11, v9, v8, v10}, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1, v11}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    :goto_d6
    add-int/lit8 v7, v7, 0x1

    .line 216
    .line 217
    goto :goto_a4

    .line 218
    :cond_d9
    invoke-static {v1}, Lkotlin/UnsignedKt;->build(Lkotlin/collections/builders/ListBuilder;)Lkotlin/collections/builders/ListBuilder;

    .line 219
    .line 220
    .line 221
    move-result-object v15

    .line 222
    const-string v1, "diagId"

    .line 223
    .line 224
    invoke-static {v1, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    const-string v1, "status"

    .line 229
    .line 230
    invoke-static {v1, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    invoke-virtual {v0, v5, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-ge v1, v2, :cond_f1

    .line 239
    .line 240
    move v10, v2

    .line 241
    goto :goto_f2

    .line 242
    :cond_f1
    move v10, v1

    .line 243
    :goto_f2
    const-string v1, "vivoRfAiDiagSummary"

    .line 244
    .line 245
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 250
    .line 251
    .line 252
    move-result v2

    .line 253
    if-eqz v2, :cond_104

    .line 254
    .line 255
    const-string v1, "summary"

    .line 256
    .line 257
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    :cond_104
    invoke-static {v1, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v11

    .line 265
    const-string v1, "vivoRfAiDiagRootCause"

    .line 266
    .line 267
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    if-eqz v2, :cond_11a

    .line 276
    .line 277
    const-string v1, "category"

    .line 278
    .line 279
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    :cond_11a
    invoke-static {v1, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v12

    .line 287
    const-string v1, "vivoRfEscalationRecommended"

    .line 288
    .line 289
    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 290
    .line 291
    .line 292
    move-result v14

    .line 293
    const-string v1, "noRebootRequired"

    .line 294
    .line 295
    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 296
    .line 297
    .line 298
    move-result v16

    .line 299
    const-string v1, "canFollowUp"

    .line 300
    .line 301
    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 302
    .line 303
    .line 304
    move-result v17

    .line 305
    const-string v1, "followUpRemaining"

    .line 306
    .line 307
    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    if-gez v1, :cond_13b

    .line 312
    .line 313
    move/from16 v18, v4

    .line 314
    .line 315
    goto :goto_13d

    .line 316
    :cond_13b
    move/from16 v18, v1

    .line 317
    .line 318
    :goto_13d
    const-string v1, "rfTelemetryDegraded"

    .line 319
    .line 320
    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 321
    .line 322
    .line 323
    move-result v19

    .line 324
    const-string v1, "recipeCalPlan"

    .line 325
    .line 326
    invoke-static {v1, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 331
    .line 332
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v20

    .line 336
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 337
    .line 338
    .line 339
    new-instance v7, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;

    .line 340
    .line 341
    invoke-direct/range {v7 .. v20}, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;ZZIZLjava/lang/String;)V

    .line 342
    .line 343
    .line 344
    return-object v7
.end method

.method public static readPinnedRoot(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;
    .registers 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    const-string v1, "root.pin.json"

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 16
    .line 17
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {p0, v2}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz p0, :cond_1c

    .line 27
    .line 28
    return-object v2

    .line 29
    :cond_1c
    :try_start_1c
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {p0, v1}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_4c

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 44
    .line 45
    .line 46
    move-result-wide v3

    .line 47
    const-wide/16 v5, 0x1

    .line 48
    .line 49
    cmp-long p0, v5, v3

    .line 50
    .line 51
    if-gtz p0, :cond_4c

    .line 52
    .line 53
    const-wide/16 v5, 0x4001

    .line 54
    .line 55
    cmp-long p0, v3, v5

    .line 56
    .line 57
    if-gez p0, :cond_4c

    .line 58
    .line 59
    new-instance p0, Lorg/json/JSONObject;

    .line 60
    .line 61
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 62
    .line 63
    invoke-static {v0, v1}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-direct {p0, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0}, Lkotlin/TuplesKt;->fromJson(Lorg/json/JSONObject;)Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    goto :goto_58

    .line 75
    :catchall_4a
    move-exception p0

    .line 76
    goto :goto_54

    .line 77
    :cond_4c
    const-string p0, "Failed requirement."

    .line 78
    .line 79
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0
    :try_end_54
    .catchall {:try_start_1c .. :try_end_54} :catchall_4a

    .line 85
    :goto_54
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    :goto_58
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 90
    .line 91
    if-eqz v0, :cond_5d

    .line 92
    .line 93
    goto :goto_5e

    .line 94
    :cond_5d
    move-object v2, p0

    .line 95
    :goto_5e
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;

    .line 96
    .line 97
    return-object v2
.end method

.method public static readRfCommittedRawMode(Ljava/io/File;)Ljava/lang/String;
    .registers 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_5

    .line 3
    .line 4
    goto/16 :goto_ac

    .line 5
    .line 6
    :cond_5
    const-string v1, "vivo.rf_upgrade.ok"

    .line 7
    .line 8
    const-string v2, "vivo.rf_upgrade.finalized.json"

    .line 9
    .line 10
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_15
    :goto_15
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_ac

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/String;

    .line 33
    .line 34
    new-instance v3, Ljava/io/File;

    .line 35
    .line 36
    invoke-direct {v3, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    sget-object v4, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 44
    .line 45
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-static {v2, v4}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_15

    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    const-wide/16 v6, 0x1

    .line 60
    .line 61
    cmp-long v2, v6, v4

    .line 62
    .line 63
    if-gtz v2, :cond_15

    .line 64
    .line 65
    const-wide/16 v6, 0x2001

    .line 66
    .line 67
    cmp-long v2, v4, v6

    .line 68
    .line 69
    if-gez v2, :cond_15

    .line 70
    .line 71
    :try_start_46
    new-instance v2, Lorg/json/JSONObject;

    .line 72
    .line 73
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 74
    .line 75
    invoke-static {v3, v4}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_51
    .catchall {:try_start_46 .. :try_end_51} :catchall_52

    .line 80
    .line 81
    .line 82
    goto :goto_57

    .line 83
    :catchall_52
    move-exception v2

    .line 84
    invoke-static {v2}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    :goto_57
    instance-of v3, v2, Lkotlin/Result$Failure;

    .line 89
    .line 90
    if-eqz v3, :cond_5c

    .line 91
    .line 92
    move-object v2, v0

    .line 93
    :cond_5c
    check-cast v2, Lorg/json/JSONObject;

    .line 94
    .line 95
    if-nez v2, :cond_61

    .line 96
    .line 97
    goto :goto_15

    .line 98
    :cond_61
    const-string v3, "verdict"

    .line 99
    .line 100
    invoke-static {v3, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 105
    .line 106
    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    const-string v5, "mode"

    .line 114
    .line 115
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    const-string v4, "revert"

    .line 138
    .line 139
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    if-nez v5, :cond_ab

    .line 144
    .line 145
    const-string v5, "reverted"

    .line 146
    .line 147
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    if-eqz v5, :cond_99

    .line 152
    .line 153
    goto :goto_ab

    .line 154
    :cond_99
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    if-lez v4, :cond_a0

    .line 159
    .line 160
    return-object v2

    .line 161
    :cond_a0
    const-string v2, "restored"

    .line 162
    .line 163
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    if-eqz v2, :cond_15

    .line 168
    .line 169
    const-string p0, "restore"

    .line 170
    .line 171
    return-object p0

    .line 172
    :cond_ab
    :goto_ab
    return-object v4

    .line 173
    :cond_ac
    :goto_ac
    return-object v0
.end method

.method public static readTargetOem(Ljava/io/File;)Ljava/lang/String;
    .registers 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_4

    .line 3
    .line 4
    goto :goto_1b

    .line 5
    :cond_4
    new-instance v1, Ljava/io/File;

    .line 6
    .line 7
    const-string v2, "vivo_target_oem.txt"

    .line 8
    .line 9
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 17
    .line 18
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {p0, v3}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1c

    .line 27
    .line 28
    :goto_1b
    return-object v0

    .line 29
    :cond_1c
    :try_start_1c
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {p0, v2}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 38
    .line 39
    .line 40
    move-result p0
    :try_end_28
    .catchall {:try_start_1c .. :try_end_28} :catchall_5c

    .line 41
    const-string v2, "Failed requirement."

    .line 42
    .line 43
    if-eqz p0, :cond_5e

    .line 44
    .line 45
    :try_start_2c
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->TARGET_OEM_LOCK_SPEC:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;

    .line 46
    .line 47
    iget-short p0, p0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;->maxBytes:S

    .line 48
    .line 49
    int-to-long v3, p0

    .line 50
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 51
    .line 52
    .line 53
    move-result-wide v5

    .line 54
    const-wide/16 v7, 0x1

    .line 55
    .line 56
    cmp-long p0, v7, v5

    .line 57
    .line 58
    if-gtz p0, :cond_5e

    .line 59
    .line 60
    cmp-long p0, v5, v3

    .line 61
    .line 62
    if-gtz p0, :cond_5e

    .line 63
    .line 64
    sget-object p0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 65
    .line 66
    invoke-static {v1, p0}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->LABELS:Ljava/util/Map;

    .line 79
    .line 80
    invoke-static {p0, v0, v0}, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->isValidTargetOem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_56

    .line 85
    .line 86
    goto :goto_68

    .line 87
    :cond_56
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 88
    .line 89
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p0

    .line 93
    :catchall_5c
    move-exception p0

    .line 94
    goto :goto_64

    .line 95
    :cond_5e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 96
    .line 97
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p0
    :try_end_64
    .catchall {:try_start_2c .. :try_end_64} :catchall_5c

    .line 101
    :goto_64
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    :goto_68
    instance-of v1, p0, Lkotlin/Result$Failure;

    .line 106
    .line 107
    if-eqz v1, :cond_6d

    .line 108
    .line 109
    goto :goto_6e

    .line 110
    :cond_6d
    move-object v0, p0

    .line 111
    :goto_6e
    check-cast v0, Ljava/lang/String;

    .line 112
    .line 113
    return-object v0
.end method

.method public static readVivoSatelliteGpsConfirmedKey(Ljava/io/File;)Ljava/lang/String;
    .registers 8

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p0, :cond_5

    .line 4
    .line 5
    goto :goto_1c

    .line 6
    :cond_5
    new-instance v1, Ljava/io/File;

    .line 7
    .line 8
    const-string v2, "vivo_sat_gps_confirmed.txt"

    .line 9
    .line 10
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 18
    .line 19
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-static {p0, v3}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1d

    .line 28
    .line 29
    :goto_1c
    return-object v0

    .line 30
    :cond_1d
    :try_start_1d
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {p0, v2}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 39
    .line 40
    .line 41
    move-result p0
    :try_end_29
    .catchall {:try_start_1d .. :try_end_29} :catchall_9d

    .line 42
    const-string v2, "Failed requirement."

    .line 43
    .line 44
    if-eqz p0, :cond_ab

    .line 45
    .line 46
    :try_start_2d
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 47
    .line 48
    .line 49
    move-result-wide v3

    .line 50
    const-wide/16 v5, 0x1

    .line 51
    .line 52
    cmp-long p0, v5, v3

    .line 53
    .line 54
    if-gtz p0, :cond_ab

    .line 55
    .line 56
    const-wide/16 v5, 0x401

    .line 57
    .line 58
    cmp-long p0, v3, v5

    .line 59
    .line 60
    if-gez p0, :cond_ab

    .line 61
    .line 62
    new-instance p0, Lorg/json/JSONObject;

    .line 63
    .line 64
    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 65
    .line 66
    invoke-static {v1, v3}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-direct {p0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v1, "schema"

    .line 74
    .line 75
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    const/4 v3, 0x1

    .line 80
    if-ne v1, v3, :cond_a5

    .line 81
    .line 82
    const-string v1, "profileHash"

    .line 83
    .line 84
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const-string v3, "modelCode"

    .line 100
    .line 101
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 117
    .line 118
    invoke-virtual {p0, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-lez v3, :cond_9f

    .line 130
    .line 131
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-lez v3, :cond_9f

    .line 136
    .line 137
    new-instance v2, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v1, ":"

    .line 146
    .line 147
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    goto :goto_b5

    .line 158
    :catchall_9d
    move-exception p0

    .line 159
    goto :goto_b1

    .line 160
    :cond_9f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 161
    .line 162
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p0

    .line 166
    :cond_a5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 167
    .line 168
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw p0

    .line 172
    :cond_ab
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 173
    .line 174
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw p0
    :try_end_b1
    .catchall {:try_start_2d .. :try_end_b1} :catchall_9d

    .line 178
    :goto_b1
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    :goto_b5
    instance-of v1, p0, Lkotlin/Result$Failure;

    .line 183
    .line 184
    if-eqz v1, :cond_ba

    .line 185
    .line 186
    goto :goto_bb

    .line 187
    :cond_ba
    move-object v0, p0

    .line 188
    :goto_bb
    check-cast v0, Ljava/lang/String;

    .line 189
    .line 190
    return-object v0
.end method

.method public static readZaloAudioMode(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;
    .registers 3

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->ZALO_LOCK_SPEC:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readJsonModeRaw(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_b

    .line 8
    .line 9
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;->Apply:Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_b
    const-string v0, "apply"

    .line 13
    .line 14
    const-string v1, "revert"

    .line 15
    .line 16
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2c

    .line 29
    .line 30
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 31
    .line 32
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;->Apply:Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->fromWire(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-nez p0, :cond_2b

    .line 42
    .line 43
    return-object v1

    .line 44
    :cond_2b
    return-object p0

    .line 45
    :cond_2c
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;->Apply:Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;

    .line 46
    .line 47
    return-object p0
.end method

.method public static receipt(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/SessionReceipt;
    .registers 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "system-components"

    .line 6
    .line 7
    const-string v3, "otaPolicy"

    .line 8
    .line 9
    const-string v4, "recipe"

    .line 10
    .line 11
    const-string v5, "sourceVersion"

    .line 12
    .line 13
    const-string v6, "sourceFingerprint"

    .line 14
    .line 15
    const-string v7, "b"

    .line 16
    .line 17
    const-string v8, "schemaVersion"

    .line 18
    .line 19
    const-string v9, "a"

    .line 20
    .line 21
    const-string v10, "[a-f0-9]{64}"

    .line 22
    .line 23
    const-string v11, "system_"

    .line 24
    .line 25
    const-string v12, "system_ext_"

    .line 26
    .line 27
    const-string v13, "vendor_boot_"

    .line 28
    .line 29
    const-string v14, "abl_"

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->simManifest:[B

    .line 38
    .line 39
    const/16 v16, 0x0

    .line 40
    .line 41
    :try_start_28
    invoke-virtual {v0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 42
    .line 43
    .line 44
    move-result v17
    :try_end_2c
    .catchall {:try_start_28 .. :try_end_2c} :catchall_1f4

    .line 45
    move-object/from16 v18, v10

    .line 46
    .line 47
    const-string v10, "Failed requirement."

    .line 48
    .line 49
    if-eqz v17, :cond_488

    .line 50
    .line 51
    move-object/from16 v17, v10

    .line 52
    .line 53
    :try_start_34
    new-instance v10, Ljava/io/File;

    .line 54
    .line 55
    move-object/from16 v19, v2

    .line 56
    .line 57
    const-string v2, "data.policy"

    .line 58
    .line 59
    invoke-direct {v10, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 63
    .line 64
    invoke-static {v10, v2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    move-object/from16 v20, v3

    .line 69
    .line 70
    const-string v3, "keep"

    .line 71
    .line 72
    invoke-virtual {v10, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_485

    .line 77
    .line 78
    new-instance v3, Ljava/io/File;

    .line 79
    .line 80
    const-string v10, "sim-session.json"

    .line 81
    .line 82
    invoke-direct {v3, v1, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 86
    .line 87
    .line 88
    move-result-wide v21

    .line 89
    const-wide/16 v23, 0x1

    .line 90
    .line 91
    cmp-long v10, v23, v21

    .line 92
    .line 93
    if-gtz v10, :cond_47d

    .line 94
    .line 95
    const-wide/32 v23, 0x10000

    .line 96
    .line 97
    .line 98
    cmp-long v10, v21, v23

    .line 99
    .line 100
    if-gez v10, :cond_47d

    .line 101
    .line 102
    invoke-static {v3}, Lkotlin/io/FilesKt;->readBytes(Ljava/io/File;)[B

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    move-object/from16 v21, v4

    .line 111
    .line 112
    new-instance v4, Lorg/json/JSONObject;

    .line 113
    .line 114
    move-object/from16 v22, v15

    .line 115
    .line 116
    new-instance v15, Ljava/lang/String;

    .line 117
    .line 118
    invoke-direct {v15, v3, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 119
    .line 120
    .line 121
    invoke-direct {v4, v15}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    new-instance v3, Ljava/io/File;

    .line 125
    .line 126
    const-string v15, "session.sha"

    .line 127
    .line 128
    invoke-direct {v3, v1, v15}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v3, v2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-virtual {v3, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-eqz v3, :cond_475

    .line 140
    .line 141
    const-string v3, "profileSha256"

    .line 142
    .line 143
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    iget-object v15, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 148
    .line 149
    invoke-static {v3, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz v3, :cond_475

    .line 154
    .line 155
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    const/4 v15, 0x1

    .line 160
    if-ne v3, v15, :cond_46d

    .line 161
    .line 162
    const-string v3, "operation"

    .line 163
    .line 164
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    const-string v15, "sim_sms"

    .line 169
    .line 170
    invoke-static {v3, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-eqz v3, :cond_46d

    .line 175
    .line 176
    const-string v3, "packageSha256"

    .line 177
    .line 178
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-static/range {v22 .. v22}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v15

    .line 186
    invoke-static {v3, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-eqz v3, :cond_46d

    .line 191
    .line 192
    new-instance v3, Ljava/io/File;

    .line 193
    .line 194
    const-string v15, "source.slot"

    .line 195
    .line 196
    invoke-direct {v3, v1, v15}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v3, v2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    filled-new-array {v9, v7}, [Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    if-eqz v3, :cond_465

    .line 224
    .line 225
    const-string v3, "sourceSlot"

    .line 226
    .line 227
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    if-eqz v3, :cond_45d

    .line 236
    .line 237
    const-string v3, "targetSlot"

    .line 238
    .line 239
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    if-eqz v3, :cond_45d

    .line 248
    .line 249
    const-string v3, "wipeData"

    .line 250
    .line 251
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    if-nez v3, :cond_45d

    .line 256
    .line 257
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v15

    .line 268
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    move-object/from16 v24, v7

    .line 272
    .line 273
    const-string v7, ""

    .line 274
    .line 275
    invoke-virtual {v0, v3, v15, v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->recognizes(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    if-eqz v3, :cond_455

    .line 280
    .line 281
    const-string v3, "deviceHash"

    .line 282
    .line 283
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    invoke-static/range {v18 .. v18}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v7, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->matches()Z

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    if-eqz v3, :cond_44d

    .line 306
    .line 307
    const-string v3, "layoutSha256"

    .line 308
    .line 309
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 314
    .line 315
    .line 316
    invoke-static/range {v18 .. v18}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 317
    .line 318
    .line 319
    move-result-object v7

    .line 320
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v7, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->matches()Z

    .line 328
    .line 329
    .line 330
    move-result v3

    .line 331
    if-eqz v3, :cond_44d

    .line 332
    .line 333
    const-string v25, "efisp"

    .line 334
    .line 335
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v3

    .line 339
    if-eqz v3, :cond_157

    .line 340
    .line 341
    move-object/from16 v7, v24

    .line 342
    .line 343
    goto :goto_158

    .line 344
    :cond_157
    move-object v7, v9

    .line 345
    :goto_158
    invoke-virtual {v14, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v26

    .line 349
    new-instance v3, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    invoke-direct {v3, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v27

    .line 361
    new-instance v3, Ljava/lang/StringBuilder;

    .line 362
    .line 363
    invoke-direct {v3, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v28

    .line 373
    new-instance v3, Ljava/lang/StringBuilder;

    .line 374
    .line 375
    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v29

    .line 385
    new-instance v3, Ljava/lang/StringBuilder;

    .line 386
    .line 387
    invoke-direct {v3, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v30

    .line 397
    filled-new-array/range {v25 .. v30}, [Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    const-string v3, "images"

    .line 406
    .line 407
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 412
    .line 413
    .line 414
    move-result v7

    .line 415
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 416
    .line 417
    .line 418
    move-result v9

    .line 419
    if-ne v7, v9, :cond_445

    .line 420
    .line 421
    new-instance v7, Lorg/json/JSONObject;

    .line 422
    .line 423
    new-instance v9, Ljava/lang/String;

    .line 424
    .line 425
    move-object/from16 v11, v22

    .line 426
    .line 427
    invoke-direct {v9, v11, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 428
    .line 429
    .line 430
    invoke-direct {v7, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    const/4 v8, 0x2

    .line 438
    if-ne v2, v8, :cond_43d

    .line 439
    .line 440
    move-object/from16 v2, v21

    .line 441
    .line 442
    invoke-virtual {v4, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v9

    .line 446
    invoke-virtual {v7, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v2

    .line 450
    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v2

    .line 454
    if-eqz v2, :cond_43d

    .line 455
    .line 456
    const-string v2, "servicesSha256"

    .line 457
    .line 458
    const-string v9, "pluginSha256"

    .line 459
    .line 460
    filled-new-array {v2, v9}, [Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    move-object/from16 v9, v20

    .line 469
    .line 470
    invoke-virtual {v7, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v11

    .line 474
    move-object/from16 v12, v19

    .line 475
    .line 476
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v11
    :try_end_1df
    .catchall {:try_start_34 .. :try_end_1df} :catchall_1f4

    .line 480
    sget-object v13, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 481
    .line 482
    const-string v14, "otaApkSha256"

    .line 483
    .line 484
    const-string v15, "postboot"

    .line 485
    .line 486
    if-nez v11, :cond_1f7

    .line 487
    .line 488
    :try_start_1e7
    invoke-virtual {v4, v15}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 489
    .line 490
    .line 491
    move-result-object v11

    .line 492
    invoke-virtual {v11, v14}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 493
    .line 494
    .line 495
    move-result v11

    .line 496
    if-eqz v11, :cond_1f2

    .line 497
    .line 498
    goto :goto_1f7

    .line 499
    :cond_1f2
    move-object v11, v13

    .line 500
    goto :goto_1fb

    .line 501
    :catchall_1f4
    move-exception v0

    .line 502
    goto/16 :goto_48f

    .line 503
    .line 504
    :cond_1f7
    :goto_1f7
    invoke-static {v14}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 505
    .line 506
    .line 507
    move-result-object v11

    .line 508
    :goto_1fb
    invoke-static {v2, v11}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 509
    .line 510
    .line 511
    move-result-object v2

    .line 512
    invoke-virtual {v7, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v7

    .line 516
    invoke-static {v7, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result v7

    .line 520
    if-eqz v7, :cond_20f

    .line 521
    .line 522
    const-string v7, "otaConfigSha256"

    .line 523
    .line 524
    invoke-static {v7}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 525
    .line 526
    .line 527
    move-result-object v13

    .line 528
    :cond_20f
    invoke-static {v2, v13}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 533
    .line 534
    invoke-static {v2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 535
    .line 536
    .line 537
    move-result v9

    .line 538
    invoke-static {v9}, Lkotlin/collections/MapsKt__MapsKt;->mapCapacity(I)I

    .line 539
    .line 540
    .line 541
    move-result v9

    .line 542
    const/16 v11, 0x10

    .line 543
    .line 544
    if-ge v9, v11, :cond_222

    .line 545
    .line 546
    move v9, v11

    .line 547
    :cond_222
    invoke-direct {v7, v9}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 551
    .line 552
    .line 553
    move-result v9

    .line 554
    const/4 v12, 0x0

    .line 555
    :goto_22a
    if-ge v12, v9, :cond_245

    .line 556
    .line 557
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v13

    .line 561
    add-int/lit8 v12, v12, 0x1

    .line 562
    .line 563
    move-object v14, v13

    .line 564
    check-cast v14, Ljava/lang/String;

    .line 565
    .line 566
    move/from16 p1, v8

    .line 567
    .line 568
    invoke-virtual {v4, v15}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 569
    .line 570
    .line 571
    move-result-object v8

    .line 572
    invoke-virtual {v8, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 573
    .line 574
    .line 575
    move-result-object v8

    .line 576
    invoke-interface {v7, v13, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move/from16 v8, p1

    .line 580
    .line 581
    goto :goto_22a

    .line 582
    :cond_245
    move/from16 p1, v8

    .line 583
    .line 584
    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 585
    .line 586
    .line 587
    move-result-object v2

    .line 588
    check-cast v2, Ljava/lang/Iterable;

    .line 589
    .line 590
    instance-of v8, v2, Ljava/util/Collection;

    .line 591
    .line 592
    if-eqz v8, :cond_25d

    .line 593
    .line 594
    move-object v8, v2

    .line 595
    check-cast v8, Ljava/util/Collection;

    .line 596
    .line 597
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 598
    .line 599
    .line 600
    move-result v8

    .line 601
    if-eqz v8, :cond_25d

    .line 602
    .line 603
    :cond_25a
    move-object/from16 v2, v17

    .line 604
    .line 605
    goto :goto_28a

    .line 606
    :cond_25d
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    :goto_261
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 611
    .line 612
    .line 613
    move-result v8

    .line 614
    if-eqz v8, :cond_25a

    .line 615
    .line 616
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v8

    .line 620
    check-cast v8, Ljava/lang/String;

    .line 621
    .line 622
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 623
    .line 624
    .line 625
    invoke-static/range {v18 .. v18}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 626
    .line 627
    .line 628
    move-result-object v9

    .line 629
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 630
    .line 631
    .line 632
    invoke-virtual {v9, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 633
    .line 634
    .line 635
    move-result-object v8

    .line 636
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->matches()Z

    .line 637
    .line 638
    .line 639
    move-result v8

    .line 640
    if-eqz v8, :cond_282

    .line 641
    .line 642
    goto :goto_261

    .line 643
    :cond_282
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 644
    .line 645
    move-object/from16 v2, v17

    .line 646
    .line 647
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    throw v0

    .line 651
    :goto_28a
    new-instance v8, Ljava/util/ArrayList;

    .line 652
    .line 653
    invoke-static {v1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 654
    .line 655
    .line 656
    move-result v9

    .line 657
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 658
    .line 659
    .line 660
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 661
    .line 662
    .line 663
    move-result-object v1

    .line 664
    const/4 v9, 0x0

    .line 665
    :goto_298
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 666
    .line 667
    .line 668
    move-result v12

    .line 669
    if-eqz v12, :cond_41f

    .line 670
    .line 671
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v12

    .line 675
    add-int/lit8 v13, v9, 0x1

    .line 676
    .line 677
    if-ltz v9, :cond_41b

    .line 678
    .line 679
    check-cast v12, Ljava/lang/String;

    .line 680
    .line 681
    invoke-virtual {v3, v9}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 682
    .line 683
    .line 684
    move-result-object v14

    .line 685
    const-string v15, "bytes"

    .line 686
    .line 687
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 688
    .line 689
    .line 690
    move-result-wide v27

    .line 691
    const-string v15, "sha256"

    .line 692
    .line 693
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v15

    .line 697
    const-string v11, "name"

    .line 698
    .line 699
    invoke-virtual {v14, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v11

    .line 703
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 704
    .line 705
    .line 706
    move-result v11

    .line 707
    if-eqz v11, :cond_415

    .line 708
    .line 709
    const-wide/16 v19, 0x0

    .line 710
    .line 711
    cmp-long v11, v27, v19

    .line 712
    .line 713
    if-lez v11, :cond_415

    .line 714
    .line 715
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 716
    .line 717
    .line 718
    invoke-static/range {v18 .. v18}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 719
    .line 720
    .line 721
    move-result-object v11

    .line 722
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 723
    .line 724
    .line 725
    invoke-virtual {v11, v15}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 726
    .line 727
    .line 728
    move-result-object v11

    .line 729
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->matches()Z

    .line 730
    .line 731
    .line 732
    move-result v11

    .line 733
    if-eqz v11, :cond_415

    .line 734
    .line 735
    const-string v11, "sourceSha256"

    .line 736
    .line 737
    invoke-virtual {v14, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v11

    .line 741
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 742
    .line 743
    .line 744
    invoke-static/range {v18 .. v18}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 745
    .line 746
    .line 747
    move-result-object v14

    .line 748
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 749
    .line 750
    .line 751
    invoke-virtual {v14, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 752
    .line 753
    .line 754
    move-result-object v11

    .line 755
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->matches()Z

    .line 756
    .line 757
    .line 758
    move-result v11
    :try_end_2f6
    .catchall {:try_start_1e7 .. :try_end_2f6} :catchall_1f4

    .line 759
    if-eqz v11, :cond_415

    .line 760
    .line 761
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 762
    .line 763
    const-string v14, "Collection contains no element matching the predicate."

    .line 764
    .line 765
    const-string v0, "Collection contains more than one matching element."

    .line 766
    .line 767
    move-object/from16 v21, v1

    .line 768
    .line 769
    const/4 v1, 0x3

    .line 770
    if-ge v9, v1, :cond_369

    .line 771
    .line 772
    :try_start_303
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 773
    .line 774
    .line 775
    move-result-object v1

    .line 776
    move-object/from16 v19, v16

    .line 777
    .line 778
    const/4 v11, 0x0

    .line 779
    :goto_30a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 780
    .line 781
    .line 782
    move-result v20

    .line 783
    if-eqz v20, :cond_343

    .line 784
    .line 785
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    move-result-object v20

    .line 789
    move-object/from16 v22, v1

    .line 790
    .line 791
    move-object/from16 v1, v20

    .line 792
    .line 793
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 794
    .line 795
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 796
    .line 797
    if-nez v9, :cond_325

    .line 798
    .line 799
    const-string v24, "efisp"

    .line 800
    .line 801
    :goto_320
    move-object/from16 v33, v3

    .line 802
    .line 803
    move-object/from16 v3, v24

    .line 804
    .line 805
    goto :goto_328

    .line 806
    :cond_325
    const-string v24, "abl"

    .line 807
    .line 808
    goto :goto_320

    .line 809
    :goto_328
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 810
    .line 811
    .line 812
    move-result v1

    .line 813
    if-eqz v1, :cond_33e

    .line 814
    .line 815
    if-nez v11, :cond_338

    .line 816
    .line 817
    move-object/from16 v19, v20

    .line 818
    .line 819
    move-object/from16 v1, v22

    .line 820
    .line 821
    move-object/from16 v3, v33

    .line 822
    .line 823
    const/4 v11, 0x1

    .line 824
    goto :goto_30a

    .line 825
    :cond_338
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 826
    .line 827
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 828
    .line 829
    .line 830
    throw v1

    .line 831
    :cond_33e
    move-object/from16 v1, v22

    .line 832
    .line 833
    move-object/from16 v3, v33

    .line 834
    .line 835
    goto :goto_30a

    .line 836
    :cond_343
    move-object/from16 v33, v3

    .line 837
    .line 838
    if-eqz v11, :cond_363

    .line 839
    .line 840
    move-object/from16 v0, v19

    .line 841
    .line 842
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 843
    .line 844
    move-object/from16 v22, v10

    .line 845
    .line 846
    iget-wide v10, v0, Lcom/xuannguyen/cmtoppo/core/RomImage;->bytes:J

    .line 847
    .line 848
    cmp-long v1, v27, v10

    .line 849
    .line 850
    if-nez v1, :cond_35d

    .line 851
    .line 852
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomImage;->hash:Ljava/lang/String;

    .line 853
    .line 854
    invoke-virtual {v15, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 855
    .line 856
    .line 857
    move-result v0

    .line 858
    if-eqz v0, :cond_35d

    .line 859
    .line 860
    goto/16 :goto_3d0

    .line 861
    .line 862
    :cond_35d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 863
    .line 864
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 865
    .line 866
    .line 867
    throw v0

    .line 868
    :cond_363
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 869
    .line 870
    invoke-direct {v0, v14}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 871
    .line 872
    .line 873
    throw v0

    .line 874
    :cond_369
    move-object/from16 v33, v3

    .line 875
    .line 876
    move-object/from16 v22, v10

    .line 877
    .line 878
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 879
    .line 880
    .line 881
    move-result-object v1

    .line 882
    move-object/from16 v10, v16

    .line 883
    .line 884
    const/4 v3, 0x0

    .line 885
    :goto_374
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 886
    .line 887
    .line 888
    move-result v11

    .line 889
    if-eqz v11, :cond_3b2

    .line 890
    .line 891
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 892
    .line 893
    .line 894
    move-result-object v11

    .line 895
    move-object/from16 v24, v1

    .line 896
    .line 897
    move-object v1, v11

    .line 898
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 899
    .line 900
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 901
    .line 902
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 903
    .line 904
    .line 905
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 906
    .line 907
    .line 908
    move-result v25

    .line 909
    add-int/lit8 v25, v25, -0x2

    .line 910
    .line 911
    move/from16 v26, v3

    .line 912
    .line 913
    if-gez v25, :cond_394

    .line 914
    .line 915
    const/4 v3, 0x0

    .line 916
    goto :goto_396

    .line 917
    :cond_394
    move/from16 v3, v25

    .line 918
    .line 919
    :goto_396
    invoke-static {v3, v12}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object v3

    .line 923
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 924
    .line 925
    .line 926
    move-result v1

    .line 927
    if-eqz v1, :cond_3ad

    .line 928
    .line 929
    if-nez v26, :cond_3a7

    .line 930
    .line 931
    move-object v10, v11

    .line 932
    move-object/from16 v1, v24

    .line 933
    .line 934
    const/4 v3, 0x1

    .line 935
    goto :goto_374

    .line 936
    :cond_3a7
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 937
    .line 938
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 939
    .line 940
    .line 941
    throw v1

    .line 942
    :cond_3ad
    move-object/from16 v1, v24

    .line 943
    .line 944
    move/from16 v3, v26

    .line 945
    .line 946
    goto :goto_374

    .line 947
    :cond_3b2
    move/from16 v26, v3

    .line 948
    .line 949
    if-eqz v26, :cond_40f

    .line 950
    .line 951
    check-cast v10, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 952
    .line 953
    iget-object v0, v10, Lcom/xuannguyen/cmtoppo/core/RomImage;->input:Ljava/lang/String;

    .line 954
    .line 955
    const-string v1, "generated"

    .line 956
    .line 957
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 958
    .line 959
    .line 960
    move-result v0

    .line 961
    if-eqz v0, :cond_409

    .line 962
    .line 963
    const-wide/16 v0, 0x1000

    .line 964
    .line 965
    rem-long v0, v27, v0

    .line 966
    .line 967
    cmp-long v0, v0, v19

    .line 968
    .line 969
    if-nez v0, :cond_409

    .line 970
    .line 971
    iget-wide v0, v10, Lcom/xuannguyen/cmtoppo/core/RomImage;->capacity:J

    .line 972
    .line 973
    cmp-long v0, v27, v0

    .line 974
    .line 975
    if-gtz v0, :cond_409

    .line 976
    .line 977
    :goto_3d0
    new-instance v24, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 978
    .line 979
    new-instance v0, Ljava/lang/StringBuilder;

    .line 980
    .line 981
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 982
    .line 983
    .line 984
    const-string v1, "images/"

    .line 985
    .line 986
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 987
    .line 988
    .line 989
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 990
    .line 991
    .line 992
    const-string v1, ".img"

    .line 993
    .line 994
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 995
    .line 996
    .line 997
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v26

    .line 1001
    const/4 v0, 0x4

    .line 1002
    if-lt v9, v0, :cond_3ee

    .line 1003
    .line 1004
    const/16 v32, 0x1

    .line 1005
    .line 1006
    goto :goto_3f0

    .line 1007
    :cond_3ee
    const/16 v32, 0x0

    .line 1008
    .line 1009
    :goto_3f0
    move-wide/from16 v29, v27

    .line 1010
    .line 1011
    move-object/from16 v25, v12

    .line 1012
    .line 1013
    move-object/from16 v31, v15

    .line 1014
    .line 1015
    invoke-direct/range {v24 .. v32}, Lcom/xuannguyen/cmtoppo/core/RomImage;-><init>(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Z)V

    .line 1016
    .line 1017
    .line 1018
    move-object/from16 v0, v24

    .line 1019
    .line 1020
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1021
    .line 1022
    .line 1023
    move-object/from16 v0, p0

    .line 1024
    .line 1025
    move v9, v13

    .line 1026
    move-object/from16 v1, v21

    .line 1027
    .line 1028
    move-object/from16 v10, v22

    .line 1029
    .line 1030
    move-object/from16 v3, v33

    .line 1031
    .line 1032
    goto/16 :goto_298

    .line 1033
    .line 1034
    :cond_409
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1035
    .line 1036
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1037
    .line 1038
    .line 1039
    throw v0

    .line 1040
    :cond_40f
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1041
    .line 1042
    invoke-direct {v0, v14}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 1043
    .line 1044
    .line 1045
    throw v0

    .line 1046
    :cond_415
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1047
    .line 1048
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1049
    .line 1050
    .line 1051
    throw v0

    .line 1052
    :cond_41b
    invoke-static {}, Lkotlin/UnsignedKt;->throwIndexOverflow()V

    .line 1053
    .line 1054
    .line 1055
    throw v16

    .line 1056
    :cond_41f
    move-object/from16 v22, v10

    .line 1057
    .line 1058
    new-instance v21, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 1059
    .line 1060
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v24

    .line 1064
    invoke-virtual/range {v24 .. v24}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1065
    .line 1066
    .line 1067
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v26

    .line 1071
    invoke-virtual/range {v26 .. v26}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1072
    .line 1073
    .line 1074
    const/16 v23, 0x0

    .line 1075
    .line 1076
    move-object/from16 v27, v7

    .line 1077
    .line 1078
    move-object/from16 v25, v8

    .line 1079
    .line 1080
    invoke-direct/range {v21 .. v27}, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;-><init>(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;)V

    .line 1081
    .line 1082
    .line 1083
    :goto_43a
    move-object/from16 v0, v21

    .line 1084
    .line 1085
    goto :goto_494

    .line 1086
    :cond_43d
    move-object/from16 v2, v17

    .line 1087
    .line 1088
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1089
    .line 1090
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1091
    .line 1092
    .line 1093
    throw v0

    .line 1094
    :cond_445
    move-object/from16 v2, v17

    .line 1095
    .line 1096
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1097
    .line 1098
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1099
    .line 1100
    .line 1101
    throw v0

    .line 1102
    :cond_44d
    move-object/from16 v2, v17

    .line 1103
    .line 1104
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1105
    .line 1106
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1107
    .line 1108
    .line 1109
    throw v0

    .line 1110
    :cond_455
    move-object/from16 v2, v17

    .line 1111
    .line 1112
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1113
    .line 1114
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1115
    .line 1116
    .line 1117
    throw v0

    .line 1118
    :cond_45d
    move-object/from16 v2, v17

    .line 1119
    .line 1120
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1121
    .line 1122
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1123
    .line 1124
    .line 1125
    throw v0

    .line 1126
    :cond_465
    move-object/from16 v2, v17

    .line 1127
    .line 1128
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1129
    .line 1130
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1131
    .line 1132
    .line 1133
    throw v0

    .line 1134
    :cond_46d
    move-object/from16 v2, v17

    .line 1135
    .line 1136
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1137
    .line 1138
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1139
    .line 1140
    .line 1141
    throw v0

    .line 1142
    :cond_475
    move-object/from16 v2, v17

    .line 1143
    .line 1144
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1145
    .line 1146
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1147
    .line 1148
    .line 1149
    throw v0

    .line 1150
    :cond_47d
    move-object/from16 v2, v17

    .line 1151
    .line 1152
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1153
    .line 1154
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1155
    .line 1156
    .line 1157
    throw v0

    .line 1158
    :cond_485
    move-object/from16 v2, v17

    .line 1159
    .line 1160
    goto :goto_489

    .line 1161
    :cond_488
    move-object v2, v10

    .line 1162
    :goto_489
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1163
    .line 1164
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1165
    .line 1166
    .line 1167
    throw v0
    :try_end_48f
    .catchall {:try_start_303 .. :try_end_48f} :catchall_1f4

    .line 1168
    :goto_48f
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v21

    .line 1172
    goto :goto_43a

    .line 1173
    :goto_494
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 1174
    .line 1175
    if-eqz v1, :cond_499

    .line 1176
    .line 1177
    goto :goto_49b

    .line 1178
    :cond_499
    move-object/from16 v16, v0

    .line 1179
    .line 1180
    :goto_49b
    check-cast v16, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 1181
    .line 1182
    return-object v16
.end method

.method public static recognizes(Lcom/xuannguyen/cmtoppo/DeviceInfo;)Z
    .registers 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "CPH2841"

    .line 5
    .line 6
    const-string v1, "CPH2841IN"

    .line 7
    .line 8
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_17

    .line 22
    .line 23
    goto :goto_50

    .line 24
    :cond_17
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_1b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_50

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 41
    .line 42
    new-instance v4, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v5, "OPPO/"

    .line 45
    .line 46
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, "/"

    .line 53
    .line 54
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v3, v1, v2}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_1b

    .line 66
    .line 67
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 68
    .line 69
    const-string v0, "16.0.6.0"

    .line 70
    .line 71
    const-string v1, "16.0.10.500"

    .line 72
    .line 73
    invoke-static {p0, v0, v1}, Landroidx/tracing/Trace;->inRange(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-eqz p0, :cond_50

    .line 78
    .line 79
    const/4 p0, 0x1

    .line 80
    return p0

    .line 81
    :cond_50
    :goto_50
    return v2
.end method

.method public static recordCleanup(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/KeepCompletion$Cleanup;Ljava/lang/String;)V
    .registers 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 8
    .line 9
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    const-string v1, "root-cleanup.json"

    .line 12
    .line 13
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "schema"

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-static {v1, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(ILjava/lang/String;)Lorg/json/JSONObject;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    const-string v1, "outcome"

    .line 37
    .line 38
    invoke-virtual {p0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 43
    .line 44
    invoke-static {p2}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/16 p2, 0x200

    .line 49
    .line 50
    invoke-static {p2, p1}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string p2, "detail"

    .line 55
    .line 56
    invoke-virtual {p0, p2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string p1, "at"

    .line 61
    .line 62
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 63
    .line 64
    .line 65
    move-result-wide v1

    .line 66
    invoke-virtual {p0, p1, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public static releasePayload(Ljava/io/File;Z)Z
    .registers 14

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 5
    .line 6
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 7
    .line 8
    const/4 v10, 0x0

    .line 9
    const/16 v11, 0xfef

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const-string v6, ""

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v9, 0x0

    .line 20
    invoke-direct/range {v1 .. v11}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0, v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->isOem:Z

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    if-nez v1, :cond_24

    .line 35
    .line 36
    goto :goto_63

    .line 37
    :cond_24
    if-eqz p1, :cond_59

    .line 38
    .line 39
    const-string p1, "worker.requested"

    .line 40
    .line 41
    const-string v1, "run.admission.requested"

    .line 42
    .line 43
    const-string v3, "engine.session"

    .line 44
    .line 45
    const-string v4, "engine.step"

    .line 46
    .line 47
    const-string v5, "write.started"

    .line 48
    .line 49
    filled-new-array {v3, v4, v5, p1, v1}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3f

    .line 62
    .line 63
    goto :goto_64

    .line 64
    :cond_3f
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    :cond_43
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_64

    .line 73
    .line 74
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {v0}, Lkotlin/UnsignedKt;->getFacts(Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v3, v1}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_43

    .line 89
    .line 90
    :cond_59
    iget-boolean p1, v0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->engineCancelled:Z

    .line 91
    .line 92
    if-nez p1, :cond_64

    .line 93
    .line 94
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->acceptedRecord(Ljava/io/File;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-nez p1, :cond_64

    .line 99
    .line 100
    :goto_63
    return v2

    .line 101
    :cond_64
    :goto_64
    new-instance p1, Ljava/io/File;

    .line 102
    .line 103
    const-string v0, "payload.bin"

    .line 104
    .line 105
    invoke-direct {p1, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {p1}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    const/4 v1, 0x0

    .line 117
    :try_start_74
    const-string v0, "engine-package.json"

    .line 118
    .line 119
    const/high16 v3, 0x200000

    .line 120
    .line 121
    invoke-static {p0, v0, v3}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-nez v0, :cond_7f

    .line 126
    .line 127
    goto :goto_c4

    .line 128
    :cond_7f
    new-instance v3, Lorg/json/JSONObject;

    .line 129
    .line 130
    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string v0, "deliveryFormat"

    .line 134
    .line 135
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v4, "raw_zip"

    .line 140
    .line 141
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_93

    .line 146
    .line 147
    goto :goto_c4

    .line 148
    :cond_93
    const-string v0, "vivoPackage"

    .line 149
    .line 150
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    if-eqz v0, :cond_c4

    .line 155
    .line 156
    const-string v3, "outerZipFilename"

    .line 157
    .line 158
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-eqz v0, :cond_c4

    .line 163
    .line 164
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    if-nez v3, :cond_c4

    .line 169
    .line 170
    const/16 v3, 0x2f

    .line 171
    .line 172
    invoke-static {v0, v3}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;C)Z

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    if-nez v3, :cond_c4

    .line 177
    .line 178
    const/16 v3, 0x5c

    .line 179
    .line 180
    invoke-static {v0, v3}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;C)Z

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    if-nez v3, :cond_c4

    .line 185
    .line 186
    const-string v3, ".."

    .line 187
    .line 188
    invoke-static {v0, v3, v2}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 189
    .line 190
    .line 191
    move-result v2
    :try_end_bf
    .catchall {:try_start_74 .. :try_end_bf} :catchall_c2

    .line 192
    if-nez v2, :cond_c4

    .line 193
    .line 194
    goto :goto_ca

    .line 195
    :catchall_c2
    move-exception v0

    .line 196
    goto :goto_c6

    .line 197
    :cond_c4
    :goto_c4
    move-object v0, v1

    .line 198
    goto :goto_ca

    .line 199
    :goto_c6
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    :goto_ca
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 204
    .line 205
    if-eqz v2, :cond_cf

    .line 206
    .line 207
    goto :goto_d0

    .line 208
    :cond_cf
    move-object v1, v0

    .line 209
    :goto_d0
    check-cast v1, Ljava/lang/String;

    .line 210
    .line 211
    if-eqz v1, :cond_e4

    .line 212
    .line 213
    new-instance v0, Ljava/io/File;

    .line 214
    .line 215
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    invoke-static {p0}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z

    .line 223
    .line 224
    .line 225
    move-result p0

    .line 226
    if-eqz p0, :cond_e4

    .line 227
    .line 228
    const/4 p1, 0x1

    .line 229
    :cond_e4
    return p1
.end method

.method public static requestHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;
    .registers 13

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->keepLayout:Z

    .line 8
    .line 9
    new-instance v1, Ljava/io/File;

    .line 10
    .line 11
    const-string v2, "session.request"

    .line 12
    .line 13
    invoke-direct {v1, p1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getLegacyLayoutSession()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const-string v3, "Failed requirement."

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-nez v2, :cond_23

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1f

    .line 30
    .line 31
    return-object v4

    .line 32
    :cond_1f
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object v4

    .line 36
    :cond_23
    new-instance v2, Lorg/json/JSONObject;

    .line 37
    .line 38
    new-instance v5, Ljava/io/File;

    .line 39
    .line 40
    const-string v6, "session.json"

    .line 41
    .line 42
    invoke-direct {v5, p1, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object v6, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 46
    .line 47
    invoke-static {v5, v6}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-direct {v2, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v5, "schemaVersion"

    .line 55
    .line 56
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    const/4 v7, 0x3

    .line 61
    if-ne v5, v7, :cond_112

    .line 62
    .line 63
    const-string v5, "id"

    .line 64
    .line 65
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_112

    .line 78
    .line 79
    const-string v5, "profile"

    .line 80
    .line 81
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-eqz v5, :cond_112

    .line 92
    .line 93
    const-string v5, "hash"

    .line 94
    .line 95
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    iget-object v7, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-eqz v5, :cond_112

    .line 106
    .line 107
    const-string v5, "resizeTargetSuperBytes"

    .line 108
    .line 109
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 110
    .line 111
    .line 112
    move-result-wide v7

    .line 113
    iget-object v5, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    .line 114
    .line 115
    if-eqz v5, :cond_10e

    .line 116
    .line 117
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 118
    .line 119
    .line 120
    move-result-wide v9

    .line 121
    cmp-long v5, v7, v9

    .line 122
    .line 123
    if-nez v5, :cond_10e

    .line 124
    .line 125
    const-string v5, "resizeTargetGroupBytes"

    .line 126
    .line 127
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 128
    .line 129
    .line 130
    move-result-wide v7

    .line 131
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetGroupBytes:Ljava/lang/Long;

    .line 132
    .line 133
    if-eqz v2, :cond_10e

    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 136
    .line 137
    .line 138
    move-result-wide v9

    .line 139
    cmp-long v2, v7, v9

    .line 140
    .line 141
    if-nez v2, :cond_10e

    .line 142
    .line 143
    new-instance v2, Ljava/io/File;

    .line 144
    .line 145
    const-string v5, "source.slot"

    .line 146
    .line 147
    invoke-direct {v2, p1, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v2, v6}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    new-instance v5, Ljava/io/File;

    .line 163
    .line 164
    const-string v7, "data.policy"

    .line 165
    .line 166
    invoke-direct {v5, p1, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v5, v6}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    const-string v7, "a"

    .line 174
    .line 175
    const-string v8, "b"

    .line 176
    .line 177
    filled-new-array {v7, v8}, [Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-static {v7}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    invoke-interface {v7, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    if-eqz v7, :cond_10a

    .line 190
    .line 191
    const-string v7, "wipe"

    .line 192
    .line 193
    invoke-virtual {v5, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v7

    .line 197
    if-eqz v7, :cond_c8

    .line 198
    .line 199
    if-eqz v0, :cond_d8

    .line 200
    .line 201
    :cond_c8
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimLockUpgrade()Z

    .line 202
    .line 203
    .line 204
    move-result v7

    .line 205
    if-nez v7, :cond_d0

    .line 206
    .line 207
    if-eqz v0, :cond_10a

    .line 208
    .line 209
    :cond_d0
    const-string v0, "keep"

    .line 210
    .line 211
    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_10a

    .line 216
    .line 217
    :cond_d8
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->rescueSetupHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v2, p0, p1, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->ultraRequest(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-virtual {p0, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    .line 233
    .line 234
    .line 235
    move-result p1

    .line 236
    if-eqz p1, :cond_106

    .line 237
    .line 238
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 239
    .line 240
    .line 241
    move-result-wide v5

    .line 242
    array-length p1, p0

    .line 243
    int-to-long v7, p1

    .line 244
    cmp-long p1, v5, v7

    .line 245
    .line 246
    if-nez p1, :cond_106

    .line 247
    .line 248
    invoke-static {v1}, Lkotlin/io/FilesKt;->readBytes(Ljava/io/File;)[B

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-static {p1, p0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 253
    .line 254
    .line 255
    move-result p1

    .line 256
    if-eqz p1, :cond_106

    .line 257
    .line 258
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    return-object p0

    .line 263
    :cond_106
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    return-object v4

    .line 267
    :cond_10a
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    return-object v4

    .line 271
    :cond_10e
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    return-object v4

    .line 275
    :cond_112
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    return-object v4
.end method

.method public static requireArtCoverage(Ljava/util/Set;Ljava/util/ArrayList;Ljava/util/Set;Ljava/util/HashSet;)V
    .registers 14

    .line 1
    const-string v0, "android.app.AppGlobals"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getPackageManager"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_8d

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    move v3, v2

    .line 26
    :cond_19
    if-ge v3, v1, :cond_8c

    .line 27
    .line 28
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    add-int/lit8 v3, v3, 0x1

    .line 33
    .line 34
    check-cast v4, Ljava/lang/Number;

    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    const/4 v5, 0x1

    .line 41
    invoke-static {v4, v0, v5}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packages(ILjava/lang/Object;Z)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    :cond_30
    :goto_30
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_19

    .line 54
    .line 55
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    check-cast v6, Landroid/content/pm/PackageInfo;

    .line 60
    .line 61
    iget-object v7, v6, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 62
    .line 63
    if-eqz v7, :cond_87

    .line 64
    .line 65
    iget v8, v7, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 66
    .line 67
    const/high16 v9, 0x800000

    .line 68
    .line 69
    and-int/2addr v9, v8

    .line 70
    if-eqz v9, :cond_30

    .line 71
    .line 72
    and-int/lit8 v8, v8, 0x4

    .line 73
    .line 74
    if-eqz v8, :cond_30

    .line 75
    .line 76
    iget-object v8, v6, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v9, v7, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 79
    .line 80
    if-nez v9, :cond_65

    .line 81
    .line 82
    iget-object v9, v7, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 83
    .line 84
    if-nez v9, :cond_65

    .line 85
    .line 86
    iget-object v9, v7, Landroid/content/pm/ApplicationInfo;->splitSourceDirs:[Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v9, :cond_5c

    .line 89
    .line 90
    array-length v9, v9

    .line 91
    if-nez v9, :cond_65

    .line 92
    .line 93
    :cond_5c
    iget-object v7, v7, Landroid/content/pm/ApplicationInfo;->splitPublicSourceDirs:[Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v7, :cond_63

    .line 96
    .line 97
    array-length v7, v7

    .line 98
    if-nez v7, :cond_65

    .line 99
    .line 100
    :cond_63
    move v7, v2

    .line 101
    goto :goto_66

    .line 102
    :cond_65
    move v7, v5

    .line 103
    :goto_66
    invoke-interface {p0, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    if-nez v9, :cond_30

    .line 108
    .line 109
    invoke-interface {p2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    if-nez v9, :cond_30

    .line 114
    .line 115
    if-nez v7, :cond_7b

    .line 116
    .line 117
    invoke-virtual {p3, v8}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-eqz v7, :cond_7b

    .line 122
    .line 123
    goto :goto_30

    .line 124
    :cond_7b
    iget-object p0, v6, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 125
    .line 126
    const-string p1, "CMT_USERS_ART_SCOPE_MISSING: "

    .line 127
    .line 128
    invoke-static {p1, p0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_87
    const-string p0, "Required value was null."

    .line 137
    .line 138
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    :cond_8c
    return-void

    .line 142
    :cond_8d
    const-string p0, "CMT_USERS_PM_UNAVAILABLE"

    .line 143
    .line 144
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public static requireCancelHelper$app(Ljava/io/File;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;)V
    .registers 8

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RetainedWorker;->HEX_64:Lkotlin/text/Regex;

    .line 4
    .line 5
    new-instance v1, Ljava/io/File;

    .line 6
    .line 7
    const-string v2, "executor.request"

    .line 8
    .line 9
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/16 v2, 0x800

    .line 13
    .line 14
    invoke-static {v1, v2}, Lcom/xuannguyen/cmtoppo/core/RetainedWorker;->read(Ljava/io/File;I)[B

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v1, "engine_cancel_original_helper_required"

    .line 36
    .line 37
    const-string v2, "engine-cancel"

    .line 38
    .line 39
    if-eqz p2, :cond_45

    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->getX9proUeCancelRepair$app()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const/4 v4, 0x1

    .line 46
    if-ne v3, v4, :cond_45

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, v2, v3}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->deploymentHelperHash(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_41

    .line 64
    .line 65
    goto :goto_45

    .line 66
    :cond_41
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_45
    :goto_45
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    const/4 v4, 0x7

    .line 75
    if-ne v3, v4, :cond_8b

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    const-string v4, "CMT_EXECUTOR_REQUEST_2"

    .line 83
    .line 84
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_8b

    .line 89
    .line 90
    const/4 v3, 0x4

    .line 91
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-static {v4, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-nez v4, :cond_8a

    .line 100
    .line 101
    if-eqz p2, :cond_8b

    .line 102
    .line 103
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p2, v0, v3}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->acceptsCancelHelper$app(Ljava/lang/String;Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_8b

    .line 121
    .line 122
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, v2, p0}, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->deploymentHelperHash(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    if-eqz p0, :cond_8b

    .line 138
    .line 139
    :cond_8a
    return-void

    .line 140
    :cond_8b
    invoke-static {v1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method public static requireIdentity(Lorg/json/JSONObject;)V
    .registers 12

    .line 1
    const-string v0, "systemSpace"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "dormantEvidence"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "CMT_USERS_SYSTEM_SPACE_IDENTITY"

    .line 14
    .line 15
    const-string v3, "confirmed"

    .line 16
    .line 17
    const/16 v4, 0xa

    .line 18
    .line 19
    const-string v5, "designated"

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    if-eqz v1, :cond_40

    .line 23
    .line 24
    invoke-static {p0, v6}, Landroidx/core/os/BundleKt;->requireDormant(Lorg/json/JSONObject;Z)V

    .line 25
    .line 26
    .line 27
    const-string p0, "deBaseline"

    .line 28
    .line 29
    invoke-virtual {v1, p0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v1, "sha256"

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string v1, "1ddb9b775e6ebf0aa37d9c883f10f67459c14821d0bfac31acb1a558c3da14b7"

    .line 40
    .line 41
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_3c

    .line 46
    .line 47
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-ne p0, v4, :cond_3c

    .line 52
    .line 53
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_3c

    .line 58
    .line 59
    goto/16 :goto_e4

    .line 60
    .line 61
    :cond_3c
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_40
    const-string v1, "id"

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    const-string v7, "initialized"

    .line 72
    .line 73
    invoke-virtual {p0, v7}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    const-string v8, "flags"

    .line 78
    .line 79
    const/4 v9, 0x0

    .line 80
    if-eqz v7, :cond_5d

    .line 81
    .line 82
    invoke-virtual {p0, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    const v8, 0x20000410

    .line 87
    .line 88
    .line 89
    if-ne v7, v8, :cond_5b

    .line 90
    .line 91
    goto :goto_7e

    .line 92
    :cond_5b
    move v6, v9

    .line 93
    goto :goto_7e

    .line 94
    :cond_5d
    invoke-virtual {p0, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    const v8, 0x20000400

    .line 99
    .line 100
    .line 101
    if-ne v7, v8, :cond_5b

    .line 102
    .line 103
    const-string v7, "preservationEvidence"

    .line 104
    .line 105
    invoke-virtual {p0, v7}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    if-eqz v7, :cond_7b

    .line 110
    .line 111
    const-string v8, "credentialAbsent"

    .line 112
    .line 113
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 118
    .line 119
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    goto :goto_7c

    .line 124
    :cond_7b
    move v7, v9

    .line 125
    :goto_7c
    if-eqz v7, :cond_5b

    .line 126
    .line 127
    :goto_7e
    if-gt v4, v1, :cond_e5

    .line 128
    .line 129
    const/16 v4, 0x3e3

    .line 130
    .line 131
    if-ge v1, v4, :cond_e5

    .line 132
    .line 133
    const-string v4, "serial"

    .line 134
    .line 135
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 136
    .line 137
    .line 138
    move-result-wide v7

    .line 139
    const-wide/16 v9, 0x0

    .line 140
    .line 141
    cmp-long v4, v7, v9

    .line 142
    .line 143
    if-ltz v4, :cond_e5

    .line 144
    .line 145
    const-string v4, "type"

    .line 146
    .line 147
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    const-string v7, "android.os.usertype.full.SECONDARY"

    .line 152
    .line 153
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    if-eqz v4, :cond_e5

    .line 158
    .line 159
    const-string v4, "parent"

    .line 160
    .line 161
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    const/16 v7, -0x2710

    .line 166
    .line 167
    if-ne v4, v7, :cond_e5

    .line 168
    .line 169
    if-eqz v6, :cond_e5

    .line 170
    .line 171
    const-string v4, "metadataMatches"

    .line 172
    .line 173
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 174
    .line 175
    .line 176
    move-result v4

    .line 177
    if-eqz v4, :cond_e5

    .line 178
    .line 179
    const-string v4, "partial"

    .line 180
    .line 181
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    if-nez v4, :cond_e5

    .line 186
    .line 187
    const-string v4, "removing"

    .line 188
    .line 189
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    if-nez v4, :cond_e5

    .line 194
    .line 195
    const-string v4, "preCreated"

    .line 196
    .line 197
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 198
    .line 199
    .line 200
    move-result p0

    .line 201
    if-nez p0, :cond_e5

    .line 202
    .line 203
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 204
    .line 205
    .line 206
    move-result p0

    .line 207
    if-ne p0, v1, :cond_e5

    .line 208
    .line 209
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 210
    .line 211
    .line 212
    move-result p0

    .line 213
    if-eqz p0, :cond_e5

    .line 214
    .line 215
    const-string p0, "storageSha256"

    .line 216
    .line 217
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    const-string v0, "[a-f0-9]{64}"

    .line 222
    .line 223
    invoke-static {p0, v0, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 224
    .line 225
    .line 226
    move-result p0

    .line 227
    if-eqz p0, :cond_e5

    .line 228
    .line 229
    :goto_e4
    return-void

    .line 230
    :cond_e5
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method public static requireNoOrder(Ljava/io/File;)V
    .registers 4

    .line 1
    const-string v0, "service.json"

    .line 2
    .line 3
    const-string v1, "recovery.secret"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_13

    .line 18
    .line 19
    goto :goto_39

    .line 20
    :cond_13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_39

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p0, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 41
    .line 42
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v1, v2}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_34

    .line 51
    .line 52
    goto :goto_17

    .line 53
    :cond_34
    const-string p0, "Preserve a potentially existing order"

    .line 54
    .line 55
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :cond_39
    :goto_39
    return-void
.end method

.method public static requireObserverRefreshReady(Ljava/io/File;Lorg/json/JSONObject;ZZ)V
    .registers 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 7
    .line 8
    invoke-static/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->applies(Lorg/json/JSONObject;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x1

    .line 14
    if-eqz v1, :cond_19

    .line 15
    .line 16
    const-string v1, "users.before.json"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_19

    .line 23
    .line 24
    move v4, v7

    .line 25
    goto :goto_1a

    .line 26
    :cond_19
    move v4, v6

    .line 27
    :goto_1a
    if-nez v4, :cond_33

    .line 28
    .line 29
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 30
    .line 31
    if-nez p3, :cond_21

    .line 32
    .line 33
    goto :goto_29

    .line 34
    :cond_21
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-boolean v2, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isDirectory:Z

    .line 39
    .line 40
    if-nez v2, :cond_2b

    .line 41
    .line 42
    :goto_29
    move v1, v6

    .line 43
    goto :goto_2f

    .line 44
    :cond_2b
    invoke-static {v0, v1, v7}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateIncompleteLauncherPrepare(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Z)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    :goto_2f
    if-eqz v1, :cond_33

    .line 49
    .line 50
    move v5, v7

    .line 51
    goto :goto_34

    .line 52
    :cond_33
    move v5, v6

    .line 53
    :goto_34
    const/4 v1, 0x1

    .line 54
    move-object/from16 v2, p1

    .line 55
    .line 56
    move/from16 v3, p2

    .line 57
    .line 58
    invoke-static/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireUnstartedJob(Ljava/io/File;ZLorg/json/JSONObject;ZZZ)V

    .line 59
    .line 60
    .line 61
    const-string v1, "ota.prepare.requested"

    .line 62
    .line 63
    if-nez v4, :cond_8f

    .line 64
    .line 65
    if-nez v5, :cond_8f

    .line 66
    .line 67
    const-string v12, "users.before.json"

    .line 68
    .line 69
    const-string v13, "users.prepared.json"

    .line 70
    .line 71
    const-string v8, "identity.admitted"

    .line 72
    .line 73
    const-string v9, "ota.prepare.ok"

    .line 74
    .line 75
    const-string v10, "prepare.apk"

    .line 76
    .line 77
    const-string v11, "prepare.apk.sha"

    .line 78
    .line 79
    filled-new-array/range {v8 .. v13}, [Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_5d

    .line 92
    .line 93
    goto :goto_7e

    .line 94
    :cond_5d
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    :cond_61
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_7e

    .line 103
    .line 104
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    check-cast v3, Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {v0, v3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    sget-object v8, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 115
    .line 116
    filled-new-array {v8}, [Ljava/nio/file/LinkOption;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    invoke-static {v3, v8}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-nez v3, :cond_61

    .line 125
    .line 126
    goto :goto_8f

    .line 127
    :cond_7e
    :goto_7e
    invoke-static {v0, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 132
    .line 133
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-static {v2, v3}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-eqz v2, :cond_8f

    .line 142
    .line 143
    goto :goto_90

    .line 144
    :cond_8f
    :goto_8f
    move v7, v6

    .line 145
    :goto_90
    const-string v2, "ota.after.json"

    .line 146
    .line 147
    const-string v3, "ota.before.json"

    .line 148
    .line 149
    if-nez v4, :cond_9e

    .line 150
    .line 151
    if-nez v5, :cond_9e

    .line 152
    .line 153
    if-eqz v7, :cond_9b

    .line 154
    .line 155
    goto :goto_9e

    .line 156
    :cond_9b
    sget-object v8, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 157
    .line 158
    goto :goto_a6

    .line 159
    :cond_9e
    :goto_9e
    filled-new-array {v1, v3, v2}, [Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    invoke-static {v8}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    :goto_a6
    const-string v14, "prepare.apk"

    .line 168
    .line 169
    const-string v15, "prepare.apk.sha"

    .line 170
    .line 171
    const-string v9, "identity.admitted"

    .line 172
    .line 173
    const-string v10, "ota.prepare.requested"

    .line 174
    .line 175
    const-string v11, "ota.prepare.ok"

    .line 176
    .line 177
    const-string v12, "ota.before.json"

    .line 178
    .line 179
    const-string v13, "ota.after.json"

    .line 180
    .line 181
    filled-new-array/range {v9 .. v15}, [Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    invoke-static {v9}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    if-eqz v10, :cond_c3

    .line 194
    .line 195
    goto :goto_f0

    .line 196
    :cond_c3
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 197
    .line 198
    .line 199
    move-result-object v9

    .line 200
    :cond_c7
    :goto_c7
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 201
    .line 202
    .line 203
    move-result v10

    .line 204
    if-eqz v10, :cond_f0

    .line 205
    .line 206
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v10

    .line 210
    check-cast v10, Ljava/lang/String;

    .line 211
    .line 212
    invoke-interface {v8, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v11

    .line 216
    if-nez v11, :cond_c7

    .line 217
    .line 218
    invoke-static {v0, v10}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 219
    .line 220
    .line 221
    move-result-object v10

    .line 222
    sget-object v11, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 223
    .line 224
    filled-new-array {v11}, [Ljava/nio/file/LinkOption;

    .line 225
    .line 226
    .line 227
    move-result-object v11

    .line 228
    invoke-static {v10, v11}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 229
    .line 230
    .line 231
    move-result v10

    .line 232
    if-eqz v10, :cond_ea

    .line 233
    .line 234
    goto :goto_c7

    .line 235
    :cond_ea
    const-string v0, "Keep preparation already started; keep its APK observer"

    .line 236
    .line 237
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :cond_f0
    :goto_f0
    const-wide/16 v8, 0x1

    .line 242
    .line 243
    const-wide/16 v10, 0x100

    .line 244
    .line 245
    const-string v12, "session.sha"

    .line 246
    .line 247
    const-string v13, "effective-contract.sha"

    .line 248
    .line 249
    const-string v14, "profile.sha"

    .line 250
    .line 251
    const-string v15, "Failed requirement."

    .line 252
    .line 253
    if-nez v4, :cond_102

    .line 254
    .line 255
    if-nez v5, :cond_102

    .line 256
    .line 257
    if-eqz v7, :cond_19c

    .line 258
    .line 259
    :cond_102
    new-instance v4, Ljava/io/File;

    .line 260
    .line 261
    invoke-direct {v4, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    filled-new-array {v14, v13, v12}, [Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v16

    .line 272
    new-instance v1, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda26;

    .line 273
    .line 274
    const/16 v5, 0x1a

    .line 275
    .line 276
    invoke-direct {v1, v5}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda26;-><init>(B)V

    .line 277
    .line 278
    .line 279
    iput-object v0, v1, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda26;->f$0:Ljava/io/File;

    .line 280
    .line 281
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 282
    .line 283
    .line 284
    const/16 v21, 0x1e

    .line 285
    .line 286
    const-string v17, ""

    .line 287
    .line 288
    const/16 v18, 0x0

    .line 289
    .line 290
    const/16 v19, 0x0

    .line 291
    .line 292
    move-object/from16 v20, v1

    .line 293
    .line 294
    invoke-static/range {v16 .. v21}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-virtual {v4}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 299
    .line 300
    .line 301
    move-result-object v5

    .line 302
    sget-object v7, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 303
    .line 304
    filled-new-array {v7}, [Ljava/nio/file/LinkOption;

    .line 305
    .line 306
    .line 307
    move-result-object v7

    .line 308
    invoke-static {v5, v7}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 309
    .line 310
    .line 311
    move-result v5

    .line 312
    if-eqz v5, :cond_2bd

    .line 313
    .line 314
    invoke-virtual {v4}, Ljava/io/File;->length()J

    .line 315
    .line 316
    .line 317
    move-result-wide v16

    .line 318
    cmp-long v5, v16, v10

    .line 319
    .line 320
    if-gtz v5, :cond_2bd

    .line 321
    .line 322
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 323
    .line 324
    invoke-static {v4, v5}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    invoke-virtual {v4, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    if-eqz v1, :cond_2bd

    .line 333
    .line 334
    filled-new-array {v3, v2}, [Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    :cond_159
    :goto_159
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_19c

    .line 351
    .line 352
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    check-cast v2, Ljava/lang/String;

    .line 357
    .line 358
    new-instance v3, Ljava/io/File;

    .line 359
    .line 360
    invoke-direct {v3, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    sget-object v4, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 368
    .line 369
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 370
    .line 371
    .line 372
    move-result-object v5

    .line 373
    invoke-static {v2, v5}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    if-nez v2, :cond_159

    .line 378
    .line 379
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    invoke-static {v2, v4}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 388
    .line 389
    .line 390
    move-result v2

    .line 391
    if-eqz v2, :cond_198

    .line 392
    .line 393
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 394
    .line 395
    .line 396
    move-result-wide v2

    .line 397
    cmp-long v4, v8, v2

    .line 398
    .line 399
    if-gtz v4, :cond_198

    .line 400
    .line 401
    const-wide/32 v4, 0x40001

    .line 402
    .line 403
    .line 404
    cmp-long v2, v2, v4

    .line 405
    .line 406
    if-gez v2, :cond_198

    .line 407
    .line 408
    goto :goto_159

    .line 409
    :cond_198
    invoke-static {v15}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    return-void

    .line 413
    :cond_19c
    new-instance v1, Ljava/io/File;

    .line 414
    .line 415
    const-string v2, "identity.wire"

    .line 416
    .line 417
    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    new-instance v2, Ljava/io/File;

    .line 421
    .line 422
    const-string v3, "identity.sig"

    .line 423
    .line 424
    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    sget-object v4, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 432
    .line 433
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 434
    .line 435
    .line 436
    move-result-object v5

    .line 437
    invoke-static {v3, v5}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 438
    .line 439
    .line 440
    move-result v3

    .line 441
    if-eqz v3, :cond_1ce

    .line 442
    .line 443
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    invoke-static {v0, v1}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 452
    .line 453
    .line 454
    move-result v0

    .line 455
    if-eqz v0, :cond_1ca

    .line 456
    .line 457
    goto/16 :goto_2b2

    .line 458
    .line 459
    :cond_1ca
    invoke-static {v15}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    return-void

    .line 463
    :cond_1ce
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 464
    .line 465
    .line 466
    move-result-object v3

    .line 467
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    invoke-static {v3, v5}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 472
    .line 473
    .line 474
    move-result v3

    .line 475
    if-eqz v3, :cond_2b9

    .line 476
    .line 477
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 478
    .line 479
    .line 480
    move-result-wide v16

    .line 481
    cmp-long v3, v8, v16

    .line 482
    .line 483
    if-gtz v3, :cond_2b9

    .line 484
    .line 485
    const-wide/16 v7, 0x801

    .line 486
    .line 487
    cmp-long v3, v16, v7

    .line 488
    .line 489
    if-gez v3, :cond_2b9

    .line 490
    .line 491
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 496
    .line 497
    .line 498
    move-result-object v4

    .line 499
    invoke-static {v3, v4}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 500
    .line 501
    .line 502
    move-result v3

    .line 503
    if-eqz v3, :cond_2b9

    .line 504
    .line 505
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 506
    .line 507
    .line 508
    move-result-wide v2

    .line 509
    cmp-long v2, v2, v10

    .line 510
    .line 511
    if-nez v2, :cond_2b9

    .line 512
    .line 513
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 514
    .line 515
    invoke-static {v1, v2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    invoke-static {v1}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    invoke-static {v1}, Lkotlin/sequences/SequencesKt;->toList(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 528
    .line 529
    .line 530
    move-result v2

    .line 531
    const/16 v3, 0xd

    .line 532
    .line 533
    if-ne v2, v3, :cond_2b3

    .line 534
    .line 535
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->last(Ljava/util/List;)Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v2

    .line 539
    check-cast v2, Ljava/lang/CharSequence;

    .line 540
    .line 541
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 542
    .line 543
    .line 544
    move-result v2

    .line 545
    if-nez v2, :cond_2b3

    .line 546
    .line 547
    const/4 v2, 0x2

    .line 548
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->take(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    const-string v4, "CMT_IDENTITY_1"

    .line 553
    .line 554
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v5

    .line 558
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v4

    .line 562
    invoke-static {v4}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 563
    .line 564
    .line 565
    move-result-object v4

    .line 566
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move-result v3

    .line 570
    if-eqz v3, :cond_2b3

    .line 571
    .line 572
    filled-new-array {v14, v12, v13}, [Ljava/lang/String;

    .line 573
    .line 574
    .line 575
    move-result-object v3

    .line 576
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 577
    .line 578
    .line 579
    move-result-object v3

    .line 580
    new-instance v4, Lkotlin/collections/IndexingIterable;

    .line 581
    .line 582
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/RomProfile$$ExternalSyntheticLambda0;

    .line 583
    .line 584
    const/4 v7, 0x5

    .line 585
    invoke-direct {v5, v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile$$ExternalSyntheticLambda0;-><init>(B)V

    .line 586
    .line 587
    .line 588
    iput-object v3, v5, Lcom/xuannguyen/cmtoppo/core/RomProfile$$ExternalSyntheticLambda0;->f$0:Ljava/lang/Object;

    .line 589
    .line 590
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 591
    .line 592
    .line 593
    invoke-direct {v4, v6}, Lkotlin/collections/IndexingIterable;-><init>(B)V

    .line 594
    .line 595
    .line 596
    iput-object v5, v4, Lkotlin/collections/IndexingIterable;->iteratorFactory:Ljava/lang/Object;

    .line 597
    .line 598
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 599
    .line 600
    .line 601
    instance-of v3, v4, Ljava/util/Collection;

    .line 602
    .line 603
    if-eqz v3, :cond_266

    .line 604
    .line 605
    move-object v3, v4

    .line 606
    check-cast v3, Ljava/util/Collection;

    .line 607
    .line 608
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 609
    .line 610
    .line 611
    move-result v3

    .line 612
    if-eqz v3, :cond_266

    .line 613
    .line 614
    goto :goto_2b2

    .line 615
    :cond_266
    invoke-virtual {v4}, Lkotlin/collections/IndexingIterable;->iterator()Ljava/util/Iterator;

    .line 616
    .line 617
    .line 618
    move-result-object v3

    .line 619
    :goto_26a
    move-object v4, v3

    .line 620
    check-cast v4, Lkotlin/collections/IndexingIterator;

    .line 621
    .line 622
    iget-object v5, v4, Lkotlin/collections/IndexingIterator;->iterator:Ljava/util/Iterator;

    .line 623
    .line 624
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 625
    .line 626
    .line 627
    move-result v5

    .line 628
    if-eqz v5, :cond_2b2

    .line 629
    .line 630
    invoke-virtual {v4}, Lkotlin/collections/IndexingIterator;->next()Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v4

    .line 634
    check-cast v4, Lkotlin/collections/IndexedValue;

    .line 635
    .line 636
    iget v5, v4, Lkotlin/collections/IndexedValue;->index:I

    .line 637
    .line 638
    iget-object v4, v4, Lkotlin/collections/IndexedValue;->value:Ljava/lang/Object;

    .line 639
    .line 640
    check-cast v4, Ljava/lang/String;

    .line 641
    .line 642
    new-instance v6, Ljava/io/File;

    .line 643
    .line 644
    invoke-direct {v6, v0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v6}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 648
    .line 649
    .line 650
    move-result-object v4

    .line 651
    sget-object v7, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 652
    .line 653
    filled-new-array {v7}, [Ljava/nio/file/LinkOption;

    .line 654
    .line 655
    .line 656
    move-result-object v7

    .line 657
    invoke-static {v4, v7}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 658
    .line 659
    .line 660
    move-result v4

    .line 661
    if-eqz v4, :cond_2b3

    .line 662
    .line 663
    invoke-virtual {v6}, Ljava/io/File;->length()J

    .line 664
    .line 665
    .line 666
    move-result-wide v7

    .line 667
    const-wide/16 v9, 0x40

    .line 668
    .line 669
    cmp-long v4, v7, v9

    .line 670
    .line 671
    if-nez v4, :cond_2b3

    .line 672
    .line 673
    add-int/2addr v5, v2

    .line 674
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v4

    .line 678
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 679
    .line 680
    invoke-static {v6, v5}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v5

    .line 684
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 685
    .line 686
    .line 687
    move-result v4

    .line 688
    if-eqz v4, :cond_2b3

    .line 689
    .line 690
    goto :goto_26a

    .line 691
    :cond_2b2
    :goto_2b2
    return-void

    .line 692
    :cond_2b3
    const-string v0, "Unadmitted identity belongs to a different Keep session"

    .line 693
    .line 694
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 695
    .line 696
    .line 697
    return-void

    .line 698
    :cond_2b9
    invoke-static {v15}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 699
    .line 700
    .line 701
    return-void

    .line 702
    :cond_2bd
    invoke-static {v15}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 703
    .line 704
    .line 705
    return-void
.end method

.method public static requireObserverRefreshReady$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/io/File;Lorg/json/JSONObject;I)V
    .registers 4

    .line 1
    and-int/lit8 p0, p3, 0x2

    .line 2
    .line 3
    if-eqz p0, :cond_5

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_5
    and-int/lit8 p0, p3, 0x8

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    if-eqz p0, :cond_c

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_d

    .line 13
    :cond_c
    move p0, p3

    .line 14
    :goto_d
    invoke-static {p1, p2, p3, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireObserverRefreshReady(Ljava/io/File;Lorg/json/JSONObject;ZZ)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic requirePreloadUpgradeReady$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/io/File;ZI)V
    .registers 4

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_5

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_5
    const/4 p3, 0x0

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requirePreloadUpgradeReady(Ljava/io/File;ZLorg/json/JSONObject;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static requireRejectedDraft(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/RomProfile;)V
    .registers 5

    .line 1
    iget-object v0, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->runtime:Lcom/xuannguyen/cmtoppo/core/RuntimePackage;

    .line 2
    .line 3
    if-eqz v0, :cond_5f

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_59

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getKeepLab()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_59

    .line 16
    .line 17
    iget-boolean v1, v0, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->enabled:Z

    .line 18
    .line 19
    if-eqz v1, :cond_59

    .line 20
    .line 21
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->channel:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_59

    .line 31
    .line 32
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RuntimePackage;->repairs:Ljava/util/Set;

    .line 33
    .line 34
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_59

    .line 41
    .line 42
    invoke-static {p1, p2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->preloadOnlyChange(Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_59

    .line 47
    .line 48
    const-string p1, "service.json"

    .line 49
    .line 50
    invoke-static {p0, p1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    sget-object p2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 55
    .line 56
    filled-new-array {p2}, [Ljava/nio/file/LinkOption;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-static {p1, p2}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_53

    .line 65
    .line 66
    new-instance p1, Ljava/io/File;

    .line 67
    .line 68
    const-string p2, "recovery.secret"

    .line 69
    .line 70
    invoke-direct {p1, p0, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p0}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-nez p0, :cond_53

    .line 82
    .line 83
    return-void

    .line 84
    :cond_53
    const-string p0, "Preserve a potentially existing order"

    .line 85
    .line 86
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_59
    const-string p0, "Draft repair must preserve the signed ROM contract"

    .line 91
    .line 92
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_5f
    const-string p0, "Required value was null."

    .line 97
    .line 98
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public static requireUnstartedJob(Ljava/io/File;ZLorg/json/JSONObject;ZZZ)V
    .registers 19

    .line 1
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-boolean v2, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isDirectory:Z

    .line 11
    .line 12
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 13
    .line 14
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->profileSha:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v2, :cond_1b9

    .line 17
    .line 18
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned$default(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_1b3

    .line 23
    .line 24
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 25
    .line 26
    const-string v2, ""

    .line 27
    .line 28
    if-nez v4, :cond_1f

    .line 29
    .line 30
    move-object v5, v2

    .line 31
    goto :goto_20

    .line 32
    :cond_1f
    move-object v5, v4

    .line 33
    :goto_20
    invoke-static {p2}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->applies(Lorg/json/JSONObject;)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_32

    .line 38
    .line 39
    if-eqz p2, :cond_2c

    .line 40
    .line 41
    invoke-static {p0, p2}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->requireArchive(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 42
    .line 43
    .line 44
    goto :goto_32

    .line 45
    :cond_2c
    const-string p0, "Required value was null."

    .line 46
    .line 47
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_32
    :goto_32
    const-string v0, "Failed requirement."

    .line 52
    .line 53
    if-eqz p3, :cond_4b

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-static {v7, v5}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->glo(Ljava/lang/String;Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_47

    .line 67
    .line 68
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->requireArchive(Ljava/io/File;)Lorg/json/JSONObject;

    .line 69
    .line 70
    .line 71
    goto :goto_4b

    .line 72
    :cond_47
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_4b
    :goto_4b
    if-eqz p4, :cond_54

    .line 77
    .line 78
    if-eqz v6, :cond_50

    .line 79
    .line 80
    goto :goto_54

    .line 81
    :cond_50
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_54
    :goto_54
    sget-object v0, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;

    .line 86
    .line 87
    if-nez v6, :cond_5d

    .line 88
    .line 89
    if-eqz p3, :cond_5b

    .line 90
    .line 91
    goto :goto_5d

    .line 92
    :cond_5b
    move-object v5, v0

    .line 93
    goto :goto_6b

    .line 94
    :cond_5d
    :goto_5d
    const-string v5, "preservation.backup.json"

    .line 95
    .line 96
    const-string v6, "preservation.prepared.json"

    .line 97
    .line 98
    const-string v7, "preservation-private"

    .line 99
    .line 100
    filled-new-array {v7, v5, v6}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    :goto_6b
    if-nez p4, :cond_6f

    .line 109
    .line 110
    if-eqz p5, :cond_75

    .line 111
    .line 112
    :cond_6f
    const-string v0, "users.before.json"

    .line 113
    .line 114
    invoke-static {v0}, Lkotlin/TuplesKt;->setOf(Ljava/lang/Object;)Ljava/util/Set;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    :cond_75
    check-cast v0, Ljava/lang/Iterable;

    .line 119
    .line 120
    invoke-static {v5, v0}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const/4 v5, 0x0

    .line 125
    invoke-static {v1, v5}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->detectCrossedWriteBoundary(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    if-nez v5, :cond_1ad

    .line 130
    .line 131
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->TIER1_PREWRITE_MARKERS:Ljava/util/Set;

    .line 132
    .line 133
    check-cast v5, Ljava/lang/Iterable;

    .line 134
    .line 135
    instance-of v6, v5, Ljava/util/Collection;

    .line 136
    .line 137
    if-eqz v6, :cond_94

    .line 138
    .line 139
    move-object v6, v5

    .line 140
    check-cast v6, Ljava/util/Collection;

    .line 141
    .line 142
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    if-eqz v6, :cond_94

    .line 147
    .line 148
    goto :goto_b1

    .line 149
    :cond_94
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    :cond_98
    :goto_98
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-eqz v6, :cond_b1

    .line 158
    .line 159
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    check-cast v6, Ljava/lang/String;

    .line 164
    .line 165
    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    if-nez v7, :cond_98

    .line 170
    .line 171
    invoke-virtual {v1, v6}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-nez v6, :cond_1ad

    .line 176
    .line 177
    goto :goto_98

    .line 178
    :cond_b1
    :goto_b1
    const-string v11, "preservation.prepared.json"

    .line 179
    .line 180
    const-string v12, "art-source.json"

    .line 181
    .line 182
    const-string v7, "users.before.json"

    .line 183
    .line 184
    const-string v8, "users.prepared.json"

    .line 185
    .line 186
    const-string v9, "preservation-private"

    .line 187
    .line 188
    const-string v10, "preservation.backup.json"

    .line 189
    .line 190
    filled-new-array/range {v7 .. v12}, [Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    invoke-static {v5}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    if-eqz v6, :cond_cc

    .line 203
    .line 204
    goto :goto_e9

    .line 205
    :cond_cc
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    :cond_d0
    :goto_d0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    if-eqz v6, :cond_e9

    .line 214
    .line 215
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    check-cast v6, Ljava/lang/String;

    .line 220
    .line 221
    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    if-nez v7, :cond_d0

    .line 226
    .line 227
    invoke-virtual {v1, v6}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    if-nez v6, :cond_1ad

    .line 232
    .line 233
    goto :goto_d0

    .line 234
    :cond_e9
    :goto_e9
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    check-cast v0, Ljava/lang/Iterable;

    .line 239
    .line 240
    instance-of v5, v0, Ljava/util/Collection;

    .line 241
    .line 242
    if-eqz v5, :cond_fd

    .line 243
    .line 244
    move-object v5, v0

    .line 245
    check-cast v5, Ljava/util/Collection;

    .line 246
    .line 247
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    if-eqz v5, :cond_fd

    .line 252
    .line 253
    goto :goto_138

    .line 254
    :cond_fd
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    :cond_101
    :goto_101
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    if-eqz v5, :cond_138

    .line 263
    .line 264
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v5

    .line 268
    check-cast v5, Ljava/lang/String;

    .line 269
    .line 270
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->USER_PROOF_RE:Lkotlin/text/Regex;

    .line 271
    .line 272
    invoke-virtual {v6, v5}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    if-eqz v6, :cond_101

    .line 277
    .line 278
    if-eqz p4, :cond_11f

    .line 279
    .line 280
    const-string v6, "users\\.(0|995|996|997|998|999)\\.(intent|proof)\\.json"

    .line 281
    .line 282
    invoke-static {v6, v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 283
    .line 284
    .line 285
    move-result v6

    .line 286
    if-nez v6, :cond_101

    .line 287
    .line 288
    :cond_11f
    if-eqz p5, :cond_132

    .line 289
    .line 290
    const-string v6, "users.0.proof.json"

    .line 291
    .line 292
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v6

    .line 296
    if-nez v6, :cond_101

    .line 297
    .line 298
    const-string v6, "users\\.(0|995|996|997|998|999)\\.intent\\.json"

    .line 299
    .line 300
    invoke-static {v6, v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    if-eqz v5, :cond_132

    .line 305
    .line 306
    goto :goto_101

    .line 307
    :cond_132
    const-string p0, "User preparation already started; keep its pinned profile"

    .line 308
    .line 309
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    return-void

    .line 313
    :cond_138
    :goto_138
    if-eqz p1, :cond_177

    .line 314
    .line 315
    const-string v0, "users.profile.json"

    .line 316
    .line 317
    invoke-interface {v3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    if-eqz v3, :cond_177

    .line 322
    .line 323
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    .line 324
    .line 325
    .line 326
    move-result v3

    .line 327
    if-eqz v3, :cond_171

    .line 328
    .line 329
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sizeOf(Ljava/lang/String;)J

    .line 330
    .line 331
    .line 332
    move-result-wide v5

    .line 333
    const-wide/16 v7, 0x1

    .line 334
    .line 335
    cmp-long v3, v7, v5

    .line 336
    .line 337
    if-gtz v3, :cond_171

    .line 338
    .line 339
    const-wide/32 v7, 0x40001

    .line 340
    .line 341
    .line 342
    cmp-long v3, v5, v7

    .line 343
    .line 344
    if-gez v3, :cond_171

    .line 345
    .line 346
    new-instance v3, Ljava/io/FileInputStream;

    .line 347
    .line 348
    new-instance v5, Ljava/io/File;

    .line 349
    .line 350
    invoke-direct {v5, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    invoke-direct {v3, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 354
    .line 355
    .line 356
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256(Ljava/io/InputStream;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p0

    .line 360
    if-nez v4, :cond_16a

    .line 361
    .line 362
    move-object v4, v2

    .line 363
    :cond_16a
    invoke-virtual {p0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result p0

    .line 367
    if-eqz p0, :cond_171

    .line 368
    .line 369
    goto :goto_177

    .line 370
    :cond_171
    const-string p0, "Staged user profile changed"

    .line 371
    .line 372
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    return-void

    .line 376
    :cond_177
    :goto_177
    if-nez p1, :cond_1ac

    .line 377
    .line 378
    const-string p0, "resolved-session.json"

    .line 379
    .line 380
    const-string p1, "sim-session.json"

    .line 381
    .line 382
    const-string v0, "session.plan"

    .line 383
    .line 384
    const-string v2, "session.sha"

    .line 385
    .line 386
    filled-new-array {v0, v2, p0, p1}, [Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object p0

    .line 390
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 391
    .line 392
    .line 393
    move-result-object p0

    .line 394
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 395
    .line 396
    .line 397
    move-result p1

    .line 398
    if-eqz p1, :cond_190

    .line 399
    .line 400
    goto :goto_1ac

    .line 401
    :cond_190
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 402
    .line 403
    .line 404
    move-result-object p0

    .line 405
    :goto_194
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 406
    .line 407
    .line 408
    move-result p1

    .line 409
    if-eqz p1, :cond_1ac

    .line 410
    .line 411
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object p1

    .line 415
    check-cast p1, Ljava/lang/String;

    .line 416
    .line 417
    invoke-virtual {v1, p1}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 418
    .line 419
    .line 420
    move-result p1

    .line 421
    if-nez p1, :cond_1a7

    .line 422
    .line 423
    goto :goto_194

    .line 424
    :cond_1a7
    const-string p0, "Session already prepared; keep its pinned profile"

    .line 425
    .line 426
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    :cond_1ac
    :goto_1ac
    return-void

    .line 430
    :cond_1ad
    const-string p0, "Session already writing; keep its pinned profile"

    .line 431
    .line 432
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    return-void

    .line 436
    :cond_1b3
    const-string p0, "engine_owned_session"

    .line 437
    .line 438
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    return-void

    .line 442
    :cond_1b9
    const-string p0, "Invalid job directory"

    .line 443
    .line 444
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    return-void
.end method

.method public static synthetic requireUnstartedJob$default(Ljava/io/File;ZLorg/json/JSONObject;I)V
    .registers 10

    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 2
    .line 3
    if-eqz p3, :cond_5

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_5
    move-object v2, p2

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move v1, p1

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireUnstartedJob(Ljava/io/File;ZLorg/json/JSONObject;ZZZ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static rescueChoiceEditable(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z
    .registers 16

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    :try_start_6
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;
    :try_end_8
    .catchall {:try_start_6 .. :try_end_8} :catchall_bb

    .line 8
    .line 9
    const-string v1, "Failed requirement."

    .line 10
    .line 11
    if-eqz v0, :cond_b5

    .line 12
    .line 13
    :try_start_c
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    .line 14
    .line 15
    if-eqz v0, :cond_b5

    .line 16
    .line 17
    new-instance v0, Ljava/io/File;

    .line 18
    .line 19
    const-string v2, "profile.sha"

    .line 20
    .line 21
    invoke-direct {v0, p1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 25
    .line 26
    invoke-static {v0, v2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_af

    .line 37
    .line 38
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 39
    .line 40
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 41
    .line 42
    const-string v8, ""

    .line 43
    .line 44
    const/4 v12, 0x0

    .line 45
    const/16 v13, 0xfee

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v7, 0x0

    .line 50
    const/4 v9, 0x0

    .line 51
    const/4 v10, 0x0

    .line 52
    const/4 v11, 0x0

    .line 53
    move-object v4, p0

    .line 54
    invoke-direct/range {v3 .. v13}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {p0, v3}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->getCanEditRescueChoiceMarkers()Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_a9

    .line 70
    .line 71
    new-instance p0, Ljava/io/File;

    .line 72
    .line 73
    const-string v0, "license.wire"

    .line 74
    .line 75
    invoke-direct {p0, p1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_a3

    .line 83
    .line 84
    invoke-static {p0}, Lkotlin/io/FilesKt;->readBytes(Ljava/io/File;)[B

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    new-instance v0, Ljava/lang/String;

    .line 89
    .line 90
    invoke-direct {v0, p0, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 91
    .line 92
    .line 93
    const/4 p0, 0x1

    .line 94
    new-array p0, p0, [C

    .line 95
    .line 96
    const/4 v2, 0x0

    .line 97
    const/16 v3, 0xa

    .line 98
    .line 99
    aput-char v3, p0, v2

    .line 100
    .line 101
    invoke-static {v0, p0}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    const/16 v3, 0xc

    .line 110
    .line 111
    if-ne v0, v3, :cond_9d

    .line 112
    .line 113
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const-string v2, "CMT_LICENSE_1"

    .line 118
    .line 119
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_9d

    .line 124
    .line 125
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->last(Ljava/util/List;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Ljava/lang/CharSequence;

    .line 130
    .line 131
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-nez v0, :cond_9d

    .line 136
    .line 137
    const/16 v0, 0x8

    .line 138
    .line 139
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    const-string v0, "root"

    .line 144
    .line 145
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-eqz p0, :cond_97

    .line 150
    .line 151
    goto :goto_a3

    .line 152
    :cond_97
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 153
    .line 154
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw p0

    .line 158
    :cond_9d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 159
    .line 160
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p0

    .line 164
    :cond_a3
    :goto_a3
    invoke-static {v4, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requestHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 168
    .line 169
    goto :goto_c1

    .line 170
    :cond_a9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 171
    .line 172
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw p0

    .line 176
    :cond_af
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 177
    .line 178
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p0

    .line 182
    :cond_b5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 183
    .line 184
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw p0
    :try_end_bb
    .catchall {:try_start_c .. :try_end_bb} :catchall_bb

    .line 188
    :catchall_bb
    move-exception v0

    .line 189
    move-object p0, v0

    .line 190
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    :goto_c1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 195
    .line 196
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 197
    .line 198
    if-eqz v0, :cond_c8

    .line 199
    .line 200
    move-object p0, p1

    .line 201
    :cond_c8
    check-cast p0, Ljava/lang/Boolean;

    .line 202
    .line 203
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 204
    .line 205
    .line 206
    move-result p0

    .line 207
    return p0
.end method

.method public static rescueSetupHash(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Ljava/lang/String;
    .registers 12

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/io/File;

    .line 8
    .line 9
    const-string v1, "rescue.policy"

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lorg/json/JSONObject;

    .line 15
    .line 16
    new-instance v2, Ljava/io/File;

    .line 17
    .line 18
    const-string v3, "session.json"

    .line 19
    .line 20
    invoke-direct {v2, p1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 24
    .line 25
    invoke-static {v2, p1}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v2, "rescueSetupSha256"

    .line 33
    .line 34
    const-string v3, "none"

    .line 35
    .line 36
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->rescueSetupHash:Ljava/lang/String;

    .line 41
    .line 42
    const-string v4, "Failed requirement."

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    if-nez v2, :cond_3f

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-nez p0, :cond_3b

    .line 52
    .line 53
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_3b

    .line 58
    .line 59
    goto :goto_83

    .line 60
    :cond_3b
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-object v5

    .line 64
    :cond_3f
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_88

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 71
    .line 72
    .line 73
    move-result-wide v6

    .line 74
    const-wide/16 v8, 0x1

    .line 75
    .line 76
    cmp-long v8, v8, v6

    .line 77
    .line 78
    if-gtz v8, :cond_88

    .line 79
    .line 80
    const-wide/16 v8, 0x41

    .line 81
    .line 82
    cmp-long v6, v6, v8

    .line 83
    .line 84
    if-gez v6, :cond_88

    .line 85
    .line 86
    invoke-static {v0, p1}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_84

    .line 95
    .line 96
    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_6b

    .line 101
    .line 102
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_84

    .line 107
    .line 108
    :cond_6b
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getBootSetupRequired()Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_7c

    .line 113
    .line 114
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-eqz p0, :cond_78

    .line 119
    .line 120
    goto :goto_7c

    .line 121
    :cond_78
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    return-object v5

    .line 125
    :cond_7c
    :goto_7c
    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-nez p0, :cond_83

    .line 130
    .line 131
    return-object p1

    .line 132
    :cond_83
    :goto_83
    return-object v5

    .line 133
    :cond_84
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-object v5

    .line 137
    :cond_88
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-object v5
.end method

.method public static resolveRfNoRebootRequired(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 14

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1cb

    .line 16
    .line 17
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->isDeepGnssFlow(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_18

    .line 22
    .line 23
    goto/16 :goto_1cb

    .line 24
    .line 25
    :cond_18
    const-string p1, "vivo.rf_upgrade.ok"

    .line 26
    .line 27
    const/16 v0, 0x4000

    .line 28
    .line 29
    invoke-static {p0, p1, v0}, Lkotlin/TuplesKt;->readBoundedJson(Ljava/io/File;Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const-string v3, ""

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    if-eqz v2, :cond_36

    .line 41
    .line 42
    if-eqz p1, :cond_32

    .line 43
    .line 44
    const-string p3, "mode"

    .line 45
    .line 46
    invoke-virtual {p1, p3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    goto :goto_33

    .line 51
    :cond_32
    move-object p3, v4

    .line 52
    :goto_33
    if-nez p3, :cond_36

    .line 53
    .line 54
    move-object p3, v3

    .line 55
    :cond_36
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
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 64
    .line 65
    invoke-virtual {p3, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {p4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_5a

    .line 77
    .line 78
    if-eqz p1, :cond_56

    .line 79
    .line 80
    const-string p4, "verdict"

    .line 81
    .line 82
    invoke-virtual {p1, p4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p4

    .line 86
    goto :goto_57

    .line 87
    :cond_56
    move-object p4, v4

    .line 88
    :goto_57
    if-nez p4, :cond_5a

    .line 89
    .line 90
    move-object p4, v3

    .line 91
    :cond_5a
    invoke-static {p4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 92
    .line 93
    .line 94
    move-result-object p4

    .line 95
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p4

    .line 99
    invoke-virtual {p4, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p4

    .line 103
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    const-string v5, "revert"

    .line 115
    .line 116
    invoke-static {p2, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-nez p2, :cond_1cb

    .line 121
    .line 122
    invoke-virtual {p3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    if-nez p2, :cond_1cb

    .line 127
    .line 128
    const-string p2, "restore"

    .line 129
    .line 130
    invoke-virtual {p3, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result p2

    .line 134
    if-nez p2, :cond_1cb

    .line 135
    .line 136
    const-string p2, "reverted"

    .line 137
    .line 138
    const-string p3, "restored"

    .line 139
    .line 140
    filled-new-array {p2, p3}, [Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    invoke-static {p2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    invoke-interface {p2, p4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p2

    .line 152
    if-eqz p2, :cond_9b

    .line 153
    .line 154
    goto/16 :goto_1cb

    .line 155
    .line 156
    :cond_9b
    if-eqz p1, :cond_bd

    .line 157
    .line 158
    const-string p2, "restoreMaskSource"

    .line 159
    .line 160
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    if-eqz p2, :cond_bd

    .line 165
    .line 166
    invoke-virtual {p2, v1}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    if-eqz p2, :cond_bd

    .line 171
    .line 172
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    if-eqz p2, :cond_bd

    .line 181
    .line 182
    invoke-virtual {p2, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    goto :goto_be

    .line 190
    :cond_bd
    move-object p2, v4

    .line 191
    :goto_be
    if-nez p2, :cond_c1

    .line 192
    .line 193
    move-object p2, v3

    .line 194
    :cond_c1
    if-eqz p1, :cond_d4

    .line 195
    .line 196
    const-string p3, "bomVariant"

    .line 197
    .line 198
    invoke-virtual {p1, p3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    if-eqz p1, :cond_d4

    .line 203
    .line 204
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    goto :goto_d5

    .line 213
    :cond_d4
    move-object p1, v4

    .line 214
    :goto_d5
    if-nez p1, :cond_d8

    .line 215
    .line 216
    move-object p1, v3

    .line 217
    :cond_d8
    invoke-virtual {p4}, Ljava/lang/String;->hashCode()I

    .line 218
    .line 219
    .line 220
    move-result p3

    .line 221
    const-string v5, "none"

    .line 222
    .line 223
    sparse-switch p3, :sswitch_data_1cc

    .line 224
    .line 225
    .line 226
    goto/16 :goto_1bc

    .line 227
    .line 228
    :sswitch_e3
    const-string p1, "recipe_applied"

    .line 229
    .line 230
    invoke-virtual {p4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    if-nez p1, :cond_ed

    .line 235
    .line 236
    goto/16 :goto_1bc

    .line 237
    .line 238
    :cond_ed
    const-string p1, "recipe_fast"

    .line 239
    .line 240
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-eqz p1, :cond_f7

    .line 245
    .line 246
    goto/16 :goto_1ba

    .line 247
    .line 248
    :cond_f7
    const-string p1, "vivo-rf-recipe.wire"

    .line 249
    .line 250
    invoke-static {p0, p1, v0}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    if-eqz p6, :cond_10b

    .line 255
    .line 256
    invoke-static {p6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 257
    .line 258
    .line 259
    move-result p2

    .line 260
    if-nez p2, :cond_106

    .line 261
    .line 262
    goto :goto_107

    .line 263
    :cond_106
    move-object p6, v4

    .line 264
    :goto_107
    if-nez p6, :cond_10a

    .line 265
    .line 266
    goto :goto_10b

    .line 267
    :cond_10a
    move-object p1, p6

    .line 268
    :cond_10b
    :goto_10b
    invoke-static {p1, v4}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->extractWireCalPlan(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    if-nez p1, :cond_136

    .line 273
    .line 274
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readPersistedRfAiSummary(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    if-eqz p0, :cond_131

    .line 279
    .line 280
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->recipeCalPlan:Ljava/lang/String;

    .line 281
    .line 282
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    if-eqz p0, :cond_131

    .line 291
    .line 292
    invoke-virtual {p0, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 297
    .line 298
    .line 299
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 300
    .line 301
    .line 302
    move-result p1

    .line 303
    if-nez p1, :cond_131

    .line 304
    .line 305
    move-object v4, p0

    .line 306
    :cond_131
    if-nez v4, :cond_134

    .line 307
    .line 308
    goto :goto_137

    .line 309
    :cond_134
    move-object v3, v4

    .line 310
    goto :goto_137

    .line 311
    :cond_136
    move-object v3, p1

    .line 312
    :goto_137
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result p0

    .line 316
    return p0

    .line 317
    :sswitch_13c
    const-string p0, "probe_completed"

    .line 318
    .line 319
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result p0

    .line 323
    if-nez p0, :cond_1b2

    .line 324
    .line 325
    goto/16 :goto_1bc

    .line 326
    .line 327
    :sswitch_146
    const-string p0, "diagnosed"

    .line 328
    .line 329
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result p0

    .line 333
    if-nez p0, :cond_1b2

    .line 334
    .line 335
    goto/16 :goto_1bc

    .line 336
    .line 337
    :sswitch_150
    const-string p0, "hygiene_only"

    .line 338
    .line 339
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result p0

    .line 343
    if-nez p0, :cond_1b2

    .line 344
    .line 345
    goto :goto_1bc

    .line 346
    :sswitch_159
    const-string p0, "mipc_autotuned"

    .line 347
    .line 348
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result p0

    .line 352
    if-nez p0, :cond_174

    .line 353
    .line 354
    goto :goto_1bc

    .line 355
    :sswitch_162
    const-string p0, "applied"

    .line 356
    .line 357
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result p0

    .line 361
    if-nez p0, :cond_174

    .line 362
    .line 363
    goto :goto_1bc

    .line 364
    :sswitch_16b
    const-string p0, "mipc_fast_applied"

    .line 365
    .line 366
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result p0

    .line 370
    if-nez p0, :cond_174

    .line 371
    .line 372
    goto :goto_1bc

    .line 373
    :cond_174
    const-string p0, "mipc_fast"

    .line 374
    .line 375
    const-string p3, "already_full"

    .line 376
    .line 377
    filled-new-array {p0, p3}, [Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object p0

    .line 381
    invoke-static {p0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 382
    .line 383
    .line 384
    move-result-object p0

    .line 385
    invoke-interface {p0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result p0

    .line 389
    if-eqz p0, :cond_187

    .line 390
    .line 391
    goto :goto_1ba

    .line 392
    :cond_187
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 393
    .line 394
    .line 395
    move-result p0

    .line 396
    if-lez p0, :cond_191

    .line 397
    .line 398
    invoke-static {p7, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->extractWireCalPlan(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    :cond_191
    if-nez v4, :cond_19c

    .line 403
    .line 404
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->BUILTIN_BOM_CAL_PLANS:Ljava/util/Map;

    .line 405
    .line 406
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object p0

    .line 410
    move-object v4, p0

    .line 411
    check-cast v4, Ljava/lang/String;

    .line 412
    .line 413
    :cond_19c
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result p0

    .line 417
    return p0

    .line 418
    :sswitch_1a1
    const-string p0, "gated_skipped"

    .line 419
    .line 420
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    move-result p0

    .line 424
    if-nez p0, :cond_1b2

    .line 425
    .line 426
    goto :goto_1bc

    .line 427
    :sswitch_1aa
    const-string p0, "native_global_skipped"

    .line 428
    .line 429
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result p0

    .line 433
    if-eqz p0, :cond_1bc

    .line 434
    .line 435
    :cond_1b2
    const-string p0, "pd2502_v1_repaired_stock"

    .line 436
    .line 437
    invoke-virtual {p2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result p0

    .line 441
    if-nez p0, :cond_1cb

    .line 442
    .line 443
    :goto_1ba
    const/4 p0, 0x1

    .line 444
    return p0

    .line 445
    :cond_1bc
    :goto_1bc
    invoke-static {p5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 446
    .line 447
    .line 448
    move-result-object p0

    .line 449
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object p0

    .line 453
    const-string p1, "DIAGNOSED_NO_RECIPE"

    .line 454
    .line 455
    invoke-static {p0, p1}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 456
    .line 457
    .line 458
    move-result p0

    .line 459
    return p0

    .line 460
    :cond_1cb
    :goto_1cb
    return v1

    .line 461
    :sswitch_data_1cc
    .sparse-switch
        -0x7d4d3444 -> :sswitch_1aa
        -0x4f13ae16 -> :sswitch_1a1
        -0x32be06b6 -> :sswitch_16b
        -0x2f47cf83 -> :sswitch_162
        -0x33b3093 -> :sswitch_159
        0x26e2fe2 -> :sswitch_150
        0x4758aa66 -> :sswitch_146
        0x536fdc7c -> :sswitch_13c
        0x765ebecc -> :sswitch_e3
    .end sparse-switch
.end method

.method public static resumePreloadUpgrade(Ljava/io/File;Ljava/util/ArrayList;)Z
    .registers 14

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_9d

    .line 3
    .line 4
    new-instance v1, Ljava/io/File;

    .line 5
    .line 6
    const-string v2, "preload-upgrade.json"

    .line 7
    .line 8
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_12

    .line 16
    .line 17
    goto/16 :goto_9d

    .line 18
    .line 19
    :cond_12
    new-instance v1, Ljava/io/File;

    .line 20
    .line 21
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lorg/json/JSONObject;

    .line 25
    .line 26
    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x0

    .line 40
    move v5, v0

    .line 41
    move v6, v5

    .line 42
    :cond_29
    :goto_29
    if-ge v6, v3, :cond_4d

    .line 43
    .line 44
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    add-int/lit8 v6, v6, 0x1

    .line 49
    .line 50
    move-object v8, v7

    .line 51
    check-cast v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 52
    .line 53
    iget-object v8, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 54
    .line 55
    const-string v9, "to"

    .line 56
    .line 57
    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_29

    .line 66
    .line 67
    if-nez v5, :cond_47

    .line 68
    .line 69
    const/4 v5, 0x1

    .line 70
    move-object v4, v7

    .line 71
    goto :goto_29

    .line 72
    :cond_47
    const-string p0, "Collection contains more than one matching element."

    .line 73
    .line 74
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    return v0

    .line 78
    :cond_4d
    if-eqz v5, :cond_98

    .line 79
    .line 80
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 81
    .line 82
    new-instance v5, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 83
    .line 84
    const-string p1, "profile"

    .line 85
    .line 86
    invoke-virtual {v2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    const/4 v10, 0x0

    .line 103
    const/16 v11, 0x1e

    .line 104
    .line 105
    const/4 v7, 0x0

    .line 106
    const/4 v8, 0x0

    .line 107
    const/4 v9, 0x0

    .line 108
    invoke-direct/range {v5 .. v11}, Lcom/xuannguyen/cmtoppo/core/RomProfile;-><init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    new-instance p1, Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-direct {p1, v4, v0}, Lcom/xuannguyen/cmtoppo/core/JobStore;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)V

    .line 121
    .line 122
    .line 123
    new-instance p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;

    .line 124
    .line 125
    const/4 v0, 0x2

    .line 126
    invoke-direct {p1, v0}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;-><init>(B)V

    .line 127
    .line 128
    .line 129
    iput-object v2, p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$1:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object p0, p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$2:Ljava/lang/Object;

    .line 132
    .line 133
    iput-object v5, p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$3:Ljava/lang/Object;

    .line 134
    .line 135
    iput-object v4, p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$4:Ljava/lang/Object;

    .line 136
    .line 137
    iput-object v1, p1, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt$$ExternalSyntheticLambda16;->f$5:Ljava/lang/Object;

    .line 138
    .line 139
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 140
    .line 141
    .line 142
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/core/JobStore;->withLock(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    check-cast p0, Ljava/lang/Boolean;

    .line 147
    .line 148
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    return p0

    .line 153
    :cond_98
    const-string p0, "Collection contains no element matching the predicate."

    .line 154
    .line 155
    invoke-static {p0}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    :cond_9d
    :goto_9d
    return v0
.end method

.method public static stat(Ljava/io/File;)Landroid/system/StructStat;
    .registers 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroid/system/Os;->lstat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_8
    .catch Landroid/system/ErrnoException; {:try_start_0 .. :try_end_8} :catch_9

    .line 9
    return-object p0

    .line 10
    :catch_9
    move-exception p0

    .line 11
    iget v0, p0, Landroid/system/ErrnoException;->errno:I

    .line 12
    .line 13
    sget v1, Landroid/system/OsConstants;->ENOENT:I

    .line 14
    .line 15
    if-ne v0, v1, :cond_12

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return-object p0

    .line 19
    :cond_12
    throw p0
.end method

.method public static store()Ljava/security/KeyStore;
    .registers 4

    .line 1
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x7d0

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_28

    .line 9
    .line 10
    const-string v0, "AndroidKeyStore"

    .line 11
    .line 12
    invoke-static {v0}, Ljava/security/Security;->getProvider(Ljava/lang/String;)Ljava/security/Provider;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_20

    .line 17
    .line 18
    const-string v1, "android.security.keystore2.AndroidKeyStoreProvider"

    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v3, "install"

    .line 25
    .line 26
    invoke-virtual {v1, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    :cond_20
    invoke-static {v0}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, v2}, Ljava/security/KeyStore;->load(Ljava/security/KeyStore$LoadStoreParameter;)V

    .line 38
    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_28
    const-string v0, "RECOVERY_SHELL_REQUIRED"

    .line 42
    .line 43
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object v2
.end method

.method public static storedProfile(Ljava/io/File;Lkotlin/jvm/functions/Function1;)Lcom/xuannguyen/cmtoppo/core/RomProfile;
    .registers 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v3, "core/session_legacy_"

    .line 6
    .line 7
    const-string v0, "done"

    .line 8
    .line 9
    const-string v4, "core/sim_sms_legacy_"

    .line 10
    .line 11
    const-string v5, "[a-f0-9]{64}"

    .line 12
    .line 13
    const-string v6, "profile.sha"

    .line 14
    .line 15
    const-string v7, "/profile.json"

    .line 16
    .line 17
    const-string v8, "Failed requirement."

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    if-eqz v1, :cond_94

    .line 21
    .line 22
    :try_start_15
    new-instance v10, Ljava/io/File;

    .line 23
    .line 24
    invoke-direct {v10, v1, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object v11, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 28
    .line 29
    invoke-static {v10, v11}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v10

    .line 33
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 34
    .line 35
    .line 36
    move-result-object v12

    .line 37
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v12, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 41
    .line 42
    .line 43
    move-result-object v12

    .line 44
    invoke-virtual {v12}, Ljava/util/regex/Matcher;->matches()Z

    .line 45
    .line 46
    .line 47
    move-result v12

    .line 48
    if-eqz v12, :cond_8e

    .line 49
    .line 50
    invoke-virtual {v4, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v15

    .line 54
    new-instance v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 55
    .line 56
    invoke-virtual {v15, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-interface {v2, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    move-object v14, v4

    .line 65
    check-cast v14, [B

    .line 66
    .line 67
    const/16 v18, 0x0

    .line 68
    .line 69
    const/16 v19, 0x1c

    .line 70
    .line 71
    const/16 v16, 0x0

    .line 72
    .line 73
    const/16 v17, 0x0

    .line 74
    .line 75
    invoke-direct/range {v13 .. v19}, Lcom/xuannguyen/cmtoppo/core/RomProfile;-><init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v13}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-eqz v4, :cond_88

    .line 83
    .line 84
    iget-object v4, v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_88

    .line 91
    .line 92
    new-instance v4, Ljava/io/File;

    .line 93
    .line 94
    invoke-direct {v4, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-eqz v4, :cond_9e

    .line 102
    .line 103
    invoke-static {v13, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->receipt(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/SessionReceipt;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    if-eqz v4, :cond_71

    .line 108
    .line 109
    iget-object v4, v4, Lcom/xuannguyen/cmtoppo/core/SessionReceipt;->hash:Ljava/lang/String;

    .line 110
    .line 111
    goto :goto_72

    .line 112
    :catchall_6f
    move-exception v0

    .line 113
    goto :goto_9a

    .line 114
    :cond_71
    move-object v4, v9

    .line 115
    :goto_72
    new-instance v10, Ljava/io/File;

    .line 116
    .line 117
    invoke-direct {v10, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v10, v11}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_82

    .line 129
    .line 130
    goto :goto_9e

    .line 131
    :cond_82
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 132
    .line 133
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw v0

    .line 137
    :cond_88
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 138
    .line 139
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v0

    .line 143
    :cond_8e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 144
    .line 145
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw v0

    .line 149
    :cond_94
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 150
    .line 151
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw v0
    :try_end_9a
    .catchall {:try_start_15 .. :try_end_9a} :catchall_6f

    .line 155
    :goto_9a
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 156
    .line 157
    .line 158
    move-result-object v13

    .line 159
    :cond_9e
    :goto_9e
    instance-of v0, v13, Lkotlin/Result$Failure;

    .line 160
    .line 161
    if-eqz v0, :cond_a3

    .line 162
    .line 163
    move-object v13, v9

    .line 164
    :cond_a3
    check-cast v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 165
    .line 166
    if-nez v13, :cond_14e

    .line 167
    .line 168
    if-eqz v1, :cond_13b

    .line 169
    .line 170
    :try_start_a9
    new-instance v0, Ljava/io/File;

    .line 171
    .line 172
    invoke-direct {v0, v1, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 176
    .line 177
    invoke-static {v0, v4}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v5, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    if-eqz v5, :cond_135

    .line 197
    .line 198
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v12

    .line 202
    new-instance v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 203
    .line 204
    invoke-virtual {v12, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    move-object v11, v2

    .line 213
    check-cast v11, [B

    .line 214
    .line 215
    const/4 v15, 0x0

    .line 216
    const/16 v16, 0x1c

    .line 217
    .line 218
    const/4 v13, 0x0

    .line 219
    const/4 v14, 0x0

    .line 220
    invoke-direct/range {v10 .. v16}, Lcom/xuannguyen/cmtoppo/core/RomProfile;-><init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;I)V

    .line 221
    .line 222
    .line 223
    new-instance v2, Lorg/json/JSONObject;

    .line 224
    .line 225
    new-instance v3, Ljava/io/File;

    .line 226
    .line 227
    const-string v5, "session.json"

    .line 228
    .line 229
    invoke-direct {v3, v1, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-static {v3, v4}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v10}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSimUpgrade()Z

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    if-nez v3, :cond_12f

    .line 244
    .line 245
    iget-object v3, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 246
    .line 247
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    if-eqz v3, :cond_12f

    .line 252
    .line 253
    const-string v3, "hash"

    .line 254
    .line 255
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_12f

    .line 264
    .line 265
    const-string v0, "id"

    .line 266
    .line 267
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_129

    .line 280
    .line 281
    const-string v0, "profile"

    .line 282
    .line 283
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    iget-object v1, v10, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 288
    .line 289
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_129

    .line 294
    .line 295
    goto :goto_145

    .line 296
    :catchall_127
    move-exception v0

    .line 297
    goto :goto_141

    .line 298
    :cond_129
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 299
    .line 300
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    throw v0

    .line 304
    :cond_12f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 305
    .line 306
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw v0

    .line 310
    :cond_135
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 311
    .line 312
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    throw v0

    .line 316
    :cond_13b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 317
    .line 318
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    throw v0
    :try_end_141
    .catchall {:try_start_a9 .. :try_end_141} :catchall_127

    .line 322
    :goto_141
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    :goto_145
    instance-of v0, v10, Lkotlin/Result$Failure;

    .line 327
    .line 328
    if-eqz v0, :cond_14a

    .line 329
    .line 330
    goto :goto_14b

    .line 331
    :cond_14a
    move-object v9, v10

    .line 332
    :goto_14b
    move-object v13, v9

    .line 333
    check-cast v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 334
    .line 335
    :cond_14e
    return-object v13
.end method

.method public static supportedRfModes(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/util/Set;)Ljava/util/List;
    .registers 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    invoke-static {p0, v0, v0, v0}, Lcom/xuannguyen/cmtoppo/core/VivoNvBackup;->isVivoRfDoctorTierADevice(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_16

    .line 15
    .line 16
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/RfMode;->Vn:Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 17
    .line 18
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_16
    const-string v0, "vivo_x300"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_34

    .line 30
    .line 31
    const-string p0, "PD2509"

    .line 32
    .line 33
    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_27

    .line 38
    .line 39
    goto :goto_34

    .line 40
    :cond_27
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/RfMode;->Vn:Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 41
    .line 42
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/RfMode;->NoN41:Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 43
    .line 44
    filled-new-array {p0, p1}, [Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_34
    :goto_34
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/RfMode;->Vn:Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 54
    .line 55
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/RfMode;->B28:Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 56
    .line 57
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/RfMode;->NoN41:Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 58
    .line 59
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RfMode;->B28NoN41:Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 60
    .line 61
    filled-new-array {p0, p1, v0, v1}, [Lcom/xuannguyen/cmtoppo/core/RfMode;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public static text(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;
    .registers 12

    .line 1
    invoke-static {p0, p1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object p1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 6
    .line 7
    filled-new-array {p1}, [Ljava/nio/file/LinkOption;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p0, v0}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    const-string v2, "CMT_SPACE_REFRESH_RECORD"

    .line 17
    .line 18
    if-eqz v0, :cond_61

    .line 19
    .line 20
    int-to-long v3, p2

    .line 21
    invoke-static {p0}, Ljava/nio/file/Files;->size(Ljava/nio/file/Path;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    const-wide/16 v7, 0x1

    .line 26
    .line 27
    cmp-long v0, v7, v5

    .line 28
    .line 29
    if-gtz v0, :cond_61

    .line 30
    .line 31
    cmp-long v0, v5, v3

    .line 32
    .line 33
    if-gtz v0, :cond_61

    .line 34
    .line 35
    const-string v0, "unix:nlink"

    .line 36
    .line 37
    filled-new-array {p1}, [Ljava/nio/file/LinkOption;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-static {p0, v0, v3}, Ljava/nio/file/Files;->getAttribute(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    check-cast v0, Ljava/lang/Number;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/4 v3, 0x1

    .line 55
    if-ne v0, v3, :cond_61

    .line 56
    .line 57
    sget-object v0, Ljava/nio/file/StandardOpenOption;->READ:Ljava/nio/file/StandardOpenOption;

    .line 58
    .line 59
    filled-new-array {v0, p1}, [Ljava/nio/file/OpenOption;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {p0, p1}, Ljava/nio/file/Files;->newInputStream(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/InputStream;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    add-int/lit8 p1, p2, 0x1

    .line 68
    .line 69
    :try_start_44
    invoke-virtual {p0, p1}, Ljava/io/InputStream;->readNBytes(I)[B

    .line 70
    .line 71
    .line 72
    move-result-object p1
    :try_end_48
    .catchall {:try_start_44 .. :try_end_48} :catchall_5a

    .line 73
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 74
    .line 75
    .line 76
    array-length p0, p1

    .line 77
    if-gt p0, p2, :cond_56

    .line 78
    .line 79
    new-instance p0, Ljava/lang/String;

    .line 80
    .line 81
    sget-object p2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 82
    .line 83
    invoke-direct {p0, p1, p2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 84
    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_56
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-object v1

    .line 91
    :catchall_5a
    move-exception p1

    .line 92
    :try_start_5b
    throw p1
    :try_end_5c
    .catchall {:try_start_5b .. :try_end_5c} :catchall_5c

    .line 93
    :catchall_5c
    move-exception p2

    .line 94
    invoke-static {p0, p1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    throw p2

    .line 98
    :cond_61
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-object v1
.end method

.method public static ultraRequest(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;
    .registers 13

    .line 1
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->deviceId:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    const-string v4, "data.policy"

    .line 12
    .line 13
    invoke-direct {v0, p2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 17
    .line 18
    invoke-static {v0, p2}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    iget-object p2, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetBytes:Ljava/lang/Long;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    const-string v4, "Required value was null."

    .line 26
    .line 27
    if-eqz p2, :cond_51

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 30
    .line 31
    .line 32
    move-result-wide v6

    .line 33
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->resizeTargetGroupBytes:Ljava/lang/Long;

    .line 38
    .line 39
    if-eqz p1, :cond_4d

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 42
    .line 43
    .line 44
    move-result-wide p1

    .line 45
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    if-nez p3, :cond_34

    .line 50
    .line 51
    const-string p3, "none"

    .line 52
    .line 53
    :cond_34
    move-object v8, p3

    .line 54
    const-string v0, "CMT_SESSION_REQUEST_3"

    .line 55
    .line 56
    move-object v4, p0

    .line 57
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v4, 0x0

    .line 66
    const/16 v5, 0x3a

    .line 67
    .line 68
    const-string v1, "\n"

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    const-string v3, "\n"

    .line 72
    .line 73
    invoke-static/range {v0 .. v5}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :cond_4d
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_51
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-object v0
.end method

.method public static final userIds$read(Ljava/lang/reflect/Method;Ljava/lang/Object;Z)Ljava/util/Set;
    .registers 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getParameterCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_14

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    goto :goto_22

    .line 21
    :cond_14
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    filled-new-array {v0, p2, v0}, [Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    :goto_22
    instance-of p1, p0, Ljava/util/List;

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    if-eqz p1, :cond_2a

    .line 39
    .line 40
    check-cast p0, Ljava/util/List;

    .line 41
    .line 42
    goto :goto_2b

    .line 43
    :cond_2a
    move-object p0, p2

    .line 44
    :goto_2b
    const-string p1, "CMT_USERS_LIST_UNREADABLE"

    .line 45
    .line 46
    if-eqz p0, :cond_b0

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-gt v1, v0, :cond_ac

    .line 53
    .line 54
    const/16 v1, 0x11

    .line 55
    .line 56
    if-ge v0, v1, :cond_ac

    .line 57
    .line 58
    new-instance p1, Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-static {p0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :goto_46
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_6f

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_69

    .line 82
    .line 83
    const-string v2, "id"

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v3, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    check-cast v1, Ljava/lang/Integer;

    .line 101
    .line 102
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    goto :goto_46

    .line 106
    :cond_69
    const-string p0, "Required value was null."

    .line 107
    .line 108
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    return-object p2

    .line 112
    :cond_6f
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    if-ne v0, p0, :cond_a6

    .line 125
    .line 126
    move-object p0, p1

    .line 127
    check-cast p0, Ljava/lang/Iterable;

    .line 128
    .line 129
    instance-of v0, p0, Ljava/util/Collection;

    .line 130
    .line 131
    if-eqz v0, :cond_8e

    .line 132
    .line 133
    move-object v0, p0

    .line 134
    check-cast v0, Ljava/util/Collection;

    .line 135
    .line 136
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_8e

    .line 141
    .line 142
    goto :goto_a5

    .line 143
    :cond_8e
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    :goto_92
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_a5

    .line 152
    .line 153
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    check-cast v0, Ljava/lang/Number;

    .line 158
    .line 159
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-ltz v0, :cond_a6

    .line 164
    .line 165
    goto :goto_92

    .line 166
    :cond_a5
    :goto_a5
    return-object p1

    .line 167
    :cond_a6
    const-string p0, "CMT_USERS_LIST_INCONSISTENT"

    .line 168
    .line 169
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    return-object p2

    .line 173
    :cond_ac
    invoke-static {p1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    return-object p2

    .line 177
    :cond_b0
    invoke-static {p1}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    return-object p2
.end method

.method public static validateReceiptSummary(Lorg/json/JSONObject;Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)V
    .registers 8

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 5
    .line 6
    const-string v1, "e89de93ecb82a79559deac41a139a2efde1c27660492451925a82ba12329d07b"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1a9

    .line 13
    .line 14
    iget-boolean v0, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->wipeData:Z

    .line 15
    .line 16
    if-nez v0, :cond_1a9

    .line 17
    .line 18
    const-string v0, "[a-f0-9]{64}"

    .line 19
    .line 20
    invoke-static {v0, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1a9

    .line 25
    .line 26
    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    array-length v2, v2

    .line 43
    const/16 v3, 0x4000

    .line 44
    .line 45
    if-gt v2, v3, :cond_1a9

    .line 46
    .line 47
    const-string v2, "schema"

    .line 48
    .line 49
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/4 v3, 0x1

    .line 54
    const-string v4, "Check failed."

    .line 55
    .line 56
    if-ne v2, v3, :cond_1a5

    .line 57
    .line 58
    const-string v2, "session"

    .line 59
    .line 60
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const-string v3, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 65
    .line 66
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_1a5

    .line 71
    .line 72
    const-string v2, "profileSha256"

    .line 73
    .line 74
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_1a5

    .line 83
    .line 84
    const-string v1, "planSha256"

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    const-string v2, "99f87205e467613cbeb829f214066e3d8e9b78d2a27fdffacda14da043828741"

    .line 91
    .line 92
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_1a5

    .line 97
    .line 98
    const-string v1, "contractSha256"

    .line 99
    .line 100
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_1a5

    .line 111
    .line 112
    const-string p1, "sourceBoot"

    .line 113
    .line 114
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    const/16 v1, 0x45

    .line 119
    .line 120
    if-ne p1, v1, :cond_1a5

    .line 121
    .line 122
    const-string p1, "state"

    .line 123
    .line 124
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    const-string v2, "PREPARATION_ONLY"

    .line 129
    .line 130
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_1a5

    .line 135
    .line 136
    const-string v1, "basis"

    .line 137
    .line 138
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    const-string v2, "FRESH_SOURCE_BASELINE"

    .line 143
    .line 144
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_1a5

    .line 149
    .line 150
    const-string v1, "originalProbeContinuity"

    .line 151
    .line 152
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-nez v1, :cond_1a5

    .line 157
    .line 158
    const-string v1, "probeApkSha256"

    .line 159
    .line 160
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-static {v1, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    if-eqz p2, :cond_1a5

    .line 169
    .line 170
    const-string p2, "probeSession"

    .line 171
    .line 172
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-nez v1, :cond_1a5

    .line 181
    .line 182
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    const-string v1, "[a-f0-9]{8}(-[a-f0-9]{4}){3}-[a-f0-9]{12}"

    .line 187
    .line 188
    invoke-static {p2, v1, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result p2

    .line 192
    if-eqz p2, :cond_1a5

    .line 193
    .line 194
    const-string p2, "archiveSha256"

    .line 195
    .line 196
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-static {p2, v0, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 201
    .line 202
    .line 203
    move-result p2

    .line 204
    if-eqz p2, :cond_1a5

    .line 205
    .line 206
    const-string p2, "deTreeSha256"

    .line 207
    .line 208
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    invoke-static {p2, v0, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 213
    .line 214
    .line 215
    move-result p2

    .line 216
    if-eqz p2, :cond_1a5

    .line 217
    .line 218
    const-string p2, "archiveBytes"

    .line 219
    .line 220
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 221
    .line 222
    .line 223
    move-result-wide v0

    .line 224
    const-wide/16 v2, 0x1

    .line 225
    .line 226
    cmp-long p2, v2, v0

    .line 227
    .line 228
    if-gtz p2, :cond_1a5

    .line 229
    .line 230
    const-wide/32 v2, 0x4000001

    .line 231
    .line 232
    .line 233
    cmp-long p2, v0, v2

    .line 234
    .line 235
    if-gez p2, :cond_1a5

    .line 236
    .line 237
    const-string p2, "originalArchiveSha256"

    .line 238
    .line 239
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    const-string v0, "799707e92be7e14edd1fbab935a85d0868efb0fbb12d81d4074f0f8fc3304fe6"

    .line 244
    .line 245
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result p2

    .line 249
    if-eqz p2, :cond_1a5

    .line 250
    .line 251
    const-string p2, "backupVerified"

    .line 252
    .line 253
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 254
    .line 255
    .line 256
    move-result p2

    .line 257
    if-eqz p2, :cond_1a5

    .line 258
    .line 259
    const-string p2, "romWriteAllowed"

    .line 260
    .line 261
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 262
    .line 263
    .line 264
    move-result p2

    .line 265
    if-nez p2, :cond_1a5

    .line 266
    .line 267
    const-string p2, "dataRetentionAccepted"

    .line 268
    .line 269
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 270
    .line 271
    .line 272
    move-result p2

    .line 273
    if-nez p2, :cond_1a5

    .line 274
    .line 275
    const-string p2, "protectedUsers"

    .line 276
    .line 277
    invoke-virtual {p0, p2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 282
    .line 283
    .line 284
    move-result p2

    .line 285
    const/4 v0, 0x2

    .line 286
    if-ne p2, v0, :cond_1a1

    .line 287
    .line 288
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 289
    .line 290
    .line 291
    move-result p2

    .line 292
    const/4 v0, 0x0

    .line 293
    invoke-static {v0, p2}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    new-instance v1, Ljava/util/ArrayList;

    .line 298
    .line 299
    invoke-static {p2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p2}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 307
    .line 308
    .line 309
    move-result-object p2

    .line 310
    :goto_135
    move-object v2, p2

    .line 311
    check-cast v2, Lkotlin/ranges/IntProgressionIterator;

    .line 312
    .line 313
    iget-boolean v3, v2, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 314
    .line 315
    if-eqz v3, :cond_152

    .line 316
    .line 317
    invoke-virtual {v2}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    invoke-virtual {p0, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    const-string v3, "id"

    .line 326
    .line 327
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    goto :goto_135

    .line 339
    :cond_152
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    const/16 v2, 0x3e7

    .line 344
    .line 345
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    filled-new-array {p2, v2}, [Ljava/lang/Integer;

    .line 350
    .line 351
    .line 352
    move-result-object p2

    .line 353
    invoke-static {p2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 354
    .line 355
    .line 356
    move-result-object p2

    .line 357
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result p2

    .line 361
    if-eqz p2, :cond_1a1

    .line 362
    .line 363
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 364
    .line 365
    .line 366
    move-result p2

    .line 367
    invoke-static {v0, p2}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 368
    .line 369
    .line 370
    move-result-object p2

    .line 371
    instance-of v0, p2, Ljava/util/Collection;

    .line 372
    .line 373
    if-eqz v0, :cond_180

    .line 374
    .line 375
    move-object v0, p2

    .line 376
    check-cast v0, Ljava/util/Collection;

    .line 377
    .line 378
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    if-eqz v0, :cond_180

    .line 383
    .line 384
    goto :goto_1a0

    .line 385
    :cond_180
    invoke-virtual {p2}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 386
    .line 387
    .line 388
    move-result-object p2

    .line 389
    :goto_184
    move-object v0, p2

    .line 390
    check-cast v0, Lkotlin/ranges/IntProgressionIterator;

    .line 391
    .line 392
    iget-boolean v1, v0, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 393
    .line 394
    if-eqz v1, :cond_1a0

    .line 395
    .line 396
    invoke-virtual {v0}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    invoke-virtual {p0, v0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    const-string v1, "VERIFIED"

    .line 409
    .line 410
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    move-result v0

    .line 414
    if-eqz v0, :cond_1a1

    .line 415
    .line 416
    goto :goto_184

    .line 417
    :cond_1a0
    :goto_1a0
    return-void

    .line 418
    :cond_1a1
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    return-void

    .line 422
    :cond_1a5
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    return-void

    .line 426
    :cond_1a9
    const-string p0, "CMT_SPACE_REFRESH_UNCONFIRMED"

    .line 427
    .line 428
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    return-void
.end method

.method public static vivoSm31CleanRollback(Ljava/io/File;)Z
    .registers 13

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 5
    .line 6
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 7
    .line 8
    const/4 v10, 0x0

    .line 9
    const/16 v11, 0xfef

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const-string v6, ""

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v9, 0x0

    .line 20
    invoke-direct/range {v1 .. v11}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0, v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->vivoSm31CleanRollback:Z

    .line 32
    .line 33
    return p0
.end method

.method public static writeCnCameraMode(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/CnCameraMode;)V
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
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->CN_CAMERA_LOCK_SPEC:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/CnCameraMode;->wire:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {p0, v0, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->writeJsonSchema1Mode(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static writeJsonSchema1Mode(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;Ljava/lang/String;)V
    .registers 6

    .line 1
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->canMutateWire(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_32

    .line 6
    .line 7
    new-instance v0, Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "schema"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "mode"

    .line 20
    .line 21
    invoke-virtual {v0, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 33
    .line 34
    new-instance v0, Ljava/io/File;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;->fileName:Ljava/lang/String;

    .line 37
    .line 38
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "\n"

    .line 42
    .line 43
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_32
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;->lockedError:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public static writePersistedRfAiSummary(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;)V
    .registers 10

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    if-nez p0, :cond_6

    .line 5
    .line 6
    goto :goto_16

    .line 7
    :cond_6
    :try_start_6
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 12
    .line 13
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_17

    .line 22
    .line 23
    :goto_16
    return-void

    .line 24
    :cond_17
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->readRfCommittedRawMode(Ljava/io/File;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/RfMode;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 29
    .line 30
    const-string v1, "revert"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_29

    .line 37
    .line 38
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->clearPersistedRfAiSummary(Ljava/io/File;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_29
    new-instance v0, Lorg/json/JSONArray;

    .line 43
    .line 44
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->vivoRfUnprovisionedVolteSims:Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    :goto_34
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_71

    .line 58
    .line 59
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;

    .line 64
    .line 65
    new-instance v3, Lorg/json/JSONObject;

    .line 66
    .line 67
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v4, "slot"

    .line 71
    .line 72
    iget v5, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;->slot:I

    .line 73
    .line 74
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const-string v4, "plmn"

    .line 79
    .line 80
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;->plmn:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    const-string v4, "carrier"

    .line 87
    .line 88
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;->carrier:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    const-string v4, "smsNumber"

    .line 95
    .line 96
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;->smsNumber:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    const-string v4, "smsBody"

    .line 103
    .line 104
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/VivoRfUnprovisionedVolteSim;->smsBody:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 111
    .line 112
    .line 113
    goto :goto_34

    .line 114
    :cond_71
    new-instance v1, Lorg/json/JSONArray;

    .line 115
    .line 116
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 117
    .line 118
    .line 119
    iget-object v2, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->vivoRfChatMessages:Ljava/util/List;

    .line 120
    .line 121
    const/16 v3, 0x18

    .line 122
    .line 123
    invoke-static {v3, v2}, Lkotlin/collections/CollectionsKt;->takeLast(ILjava/util/List;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    :goto_82
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v3
    :try_end_86
    .catchall {:try_start_6 .. :try_end_86} :catchall_146

    .line 135
    const-string v4, "round"

    .line 136
    .line 137
    if-eqz v3, :cond_af

    .line 138
    .line 139
    :try_start_8a
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    check-cast v3, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;

    .line 144
    .line 145
    new-instance v5, Lorg/json/JSONObject;

    .line 146
    .line 147
    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v6, "role"

    .line 151
    .line 152
    iget-object v7, v3, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->role:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    const-string v6, "textVi"

    .line 159
    .line 160
    iget-object v7, v3, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->textVi:Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    iget v3, v3, Lcom/xuannguyen/cmtoppo/core/VivoRfChatBubble;->round:I

    .line 167
    .line 168
    invoke-virtual {v5, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 173
    .line 174
    .line 175
    goto :goto_82

    .line 176
    :cond_af
    new-instance v2, Lorg/json/JSONObject;

    .line 177
    .line 178
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 179
    .line 180
    .line 181
    const-string v3, "schema"

    .line 182
    .line 183
    const/4 v5, 0x1

    .line 184
    invoke-virtual {v2, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    const-string v3, "diagId"

    .line 189
    .line 190
    iget-object v6, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->diagId:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v2, v3, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    const-string v3, "status"

    .line 197
    .line 198
    iget-object v6, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->status:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v2, v3, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    iget v3, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->round:I

    .line 205
    .line 206
    if-ge v3, v5, :cond_d0

    .line 207
    .line 208
    goto :goto_d1

    .line 209
    :cond_d0
    move v5, v3

    .line 210
    :goto_d1
    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    const-string v3, "vivoRfAiDiagSummary"

    .line 215
    .line 216
    iget-object v4, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->vivoRfAiDiagSummary:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    const-string v3, "vivoRfAiDiagRootCause"

    .line 223
    .line 224
    iget-object v4, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->vivoRfAiDiagRootCause:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    const-string v3, "vivoRfEscalationRecommended"

    .line 231
    .line 232
    iget-boolean v4, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->vivoRfEscalationRecommended:Z

    .line 233
    .line 234
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    const-string v3, "canFollowUp"

    .line 239
    .line 240
    iget-boolean v4, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->canFollowUp:Z

    .line 241
    .line 242
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    const-string v3, "followUpRemaining"

    .line 247
    .line 248
    iget v4, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->followUpRemaining:I

    .line 249
    .line 250
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    const-string v3, "rfTelemetryDegraded"

    .line 255
    .line 256
    iget-boolean v4, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->rfTelemetryDegraded:Z

    .line 257
    .line 258
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    const-string v3, "noRebootRequired"

    .line 263
    .line 264
    iget-boolean v4, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->noRebootRequired:Z

    .line 265
    .line 266
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    const-string v3, "recipeCalPlan"

    .line 271
    .line 272
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/PersistedVivoRfAiSummary;->recipeCalPlan:Ljava/lang/String;

    .line 273
    .line 274
    invoke-virtual {v2, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    const-string v2, "vivoRfUnprovisionedVolteSims"

    .line 279
    .line 280
    invoke-virtual {p1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    const-string v0, "vivoRfChatMessages"

    .line 285
    .line 286
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 298
    .line 299
    new-instance v0, Ljava/io/File;

    .line 300
    .line 301
    const-string v1, "vivo-rf-ai-summary.json"

    .line 302
    .line 303
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    new-instance p0, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    const-string p1, "\n"

    .line 315
    .line 316
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V
    :try_end_145
    .catchall {:try_start_8a .. :try_end_145} :catchall_146

    .line 324
    .line 325
    .line 326
    return-void

    .line 327
    :catchall_146
    move-exception p0

    .line 328
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 329
    .line 330
    .line 331
    return-void
.end method

.method public static writePinnedRoot(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;)V
    .registers 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    const-string v1, "root.pin.json"

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->versionMax:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->products:Ljava/util/List;

    .line 14
    .line 15
    new-instance v2, Lorg/json/JSONObject;

    .line 16
    .line 17
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v3, "id"

    .line 21
    .line 22
    iget-object v4, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->id:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-string v3, "deviceId"

    .line 29
    .line 30
    iget-object v4, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->deviceId:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->region:Ljava/lang/String;

    .line 37
    .line 38
    if-eqz v3, :cond_2c

    .line 39
    .line 40
    const-string v4, "region"

    .line 41
    .line 42
    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 43
    .line 44
    .line 45
    :cond_2c
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_3c

    .line 50
    .line 51
    new-instance v3, Lorg/json/JSONArray;

    .line 52
    .line 53
    invoke-direct {v3, v1}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 54
    .line 55
    .line 56
    const-string v1, "products"

    .line 57
    .line 58
    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 59
    .line 60
    .line 61
    :cond_3c
    new-instance v1, Lorg/json/JSONArray;

    .line 62
    .line 63
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->kernels:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-direct {v1, v3}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 66
    .line 67
    .line 68
    const-string v3, "kernels"

    .line 69
    .line 70
    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 71
    .line 72
    .line 73
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->versionMin:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v1, :cond_58

    .line 76
    .line 77
    if-eqz p0, :cond_58

    .line 78
    .line 79
    const-string v3, "versionMin"

    .line 80
    .line 81
    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 82
    .line 83
    .line 84
    const-string v1, "versionMax"

    .line 85
    .line 86
    invoke-virtual {v2, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 87
    .line 88
    .line 89
    :cond_58
    const-string p0, "rootKind"

    .line 90
    .line 91
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootKind:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v2, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 94
    .line 95
    .line 96
    const-string p0, "rootSha256"

    .line 97
    .line 98
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootSha256:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v2, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 101
    .line 102
    .line 103
    const-string p0, "needsMemfd"

    .line 104
    .line 105
    iget-boolean v1, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->needsMemfd:Z

    .line 106
    .line 107
    invoke-virtual {v2, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 108
    .line 109
    .line 110
    const-string p0, "maxBytes"

    .line 111
    .line 112
    iget v1, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->maxBytes:I

    .line 113
    .line 114
    invoke-virtual {v2, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 115
    .line 116
    .line 117
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootMinUptimeSeconds:Ljava/lang/Integer;

    .line 118
    .line 119
    if-eqz p0, :cond_81

    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    const-string v1, "rootMinUptimeSeconds"

    .line 126
    .line 127
    invoke-virtual {v2, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 128
    .line 129
    .line 130
    :cond_81
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->rootSettleSeconds:Ljava/lang/Integer;

    .line 131
    .line 132
    if-eqz p0, :cond_8e

    .line 133
    .line 134
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    const-string v1, "rootSettleSeconds"

    .line 139
    .line 140
    invoke-virtual {v2, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 141
    .line 142
    .line 143
    :cond_8e
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->n6WorkDir:Ljava/lang/String;

    .line 144
    .line 145
    if-eqz p0, :cond_97

    .line 146
    .line 147
    const-string v1, "n6WorkDir"

    .line 148
    .line 149
    invoke-virtual {v2, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 150
    .line 151
    .line 152
    :cond_97
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->n6SuPath:Ljava/lang/String;

    .line 153
    .line 154
    if-eqz p0, :cond_a0

    .line 155
    .line 156
    const-string v1, "n6SuPath"

    .line 157
    .line 158
    invoke-virtual {v2, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 159
    .line 160
    .line 161
    :cond_a0
    iget-boolean p0, p1, Lcom/xuannguyen/cmtoppo/core/UeCatalog$KernelRoot;->singleFirePerBoot:Z

    .line 162
    .line 163
    if-eqz p0, :cond_aa

    .line 164
    .line 165
    const-string p0, "singleFirePerBoot"

    .line 166
    .line 167
    const/4 p1, 0x1

    .line 168
    invoke-virtual {v2, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 169
    .line 170
    .line 171
    :cond_aa
    invoke-static {v0, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 172
    .line 173
    .line 174
    return-void
.end method

.method public static writeRfMode(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RfMode;)V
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
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->RF_LOCK_SPEC:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/RfMode;->wire:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {p0, v0, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->writeJsonSchema1Mode(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static writeTargetOem(Ljava/io/File;Ljava/lang/String;Ljava/util/Map;)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->LABELS:Ljava/util/Map;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-static {p1, v0, v0}, Lcom/xuannguyen/cmtoppo/core/VivoMarketSelection;->isValidTargetOem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_48

    .line 23
    .line 24
    invoke-interface {p2}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-interface {p2, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_42

    .line 33
    .line 34
    sget-object p2, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->TARGET_OEM_LOCK_SPEC:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;

    .line 35
    .line 36
    invoke-static {p0, p2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->canMutateWire(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3c

    .line 41
    .line 42
    sget-object p2, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 43
    .line 44
    new-instance p2, Ljava/io/File;

    .line 45
    .line 46
    const-string v0, "vivo_target_oem.txt"

    .line 47
    .line 48
    invoke-direct {p2, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "\n"

    .line 52
    .line 53
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p2, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_3c
    iget-object p0, p2, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;->lockedError:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_42
    const-string p0, "unknown_vivo_target_oem"

    .line 68
    .line 69
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_48
    const-string p0, "invalid_vivo_target_oem"

    .line 74
    .line 75
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public static writeZaloAudioMode(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;)V
    .registers 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession;->ZALO_LOCK_SPEC:Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/ZaloAudioMode;->wire:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p0, v0, p1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->writeJsonSchema1Mode(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/ReversibleFlowSession$Companion$WireLockSpec;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public canRefreshSource(Ljava/io/File;)Z
    .registers 6

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_5
    invoke-virtual {p0, p1, v0, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requirePreloadUpgradeReady(Ljava/io/File;ZLorg/json/JSONObject;)V

    .line 7
    .line 8
    .line 9
    const/16 v2, 0xe

    .line 10
    .line 11
    invoke-static {p0, p1, v1, v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireObserverRefreshReady$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/io/File;Lorg/json/JSONObject;I)V

    .line 12
    .line 13
    .line 14
    const-string p0, "service.json"

    .line 15
    .line 16
    const-string v1, "root.requested"

    .line 17
    .line 18
    const-string v2, "reboot.pending"

    .line 19
    .line 20
    const-string v3, "preload-upgrade.json"

    .line 21
    .line 22
    filled-new-array {p0, v1, v2, v3}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz v1, :cond_26

    .line 36
    .line 37
    :cond_24
    move v0, v2

    .line 38
    goto :goto_4b

    .line 39
    :cond_26
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    :cond_2a
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_24

    .line 48
    .line 49
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/lang/String;

    .line 54
    .line 55
    new-instance v3, Ljava/io/File;

    .line 56
    .line 57
    invoke-direct {v3, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 65
    .line 66
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-static {v1, v3}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_2a

    .line 75
    .line 76
    :goto_4b
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 77
    .line 78
    .line 79
    move-result-object p0
    :try_end_4f
    .catchall {:try_start_5 .. :try_end_4f} :catchall_50

    .line 80
    goto :goto_55

    .line 81
    :catchall_50
    move-exception p0

    .line 82
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    :goto_55
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 87
    .line 88
    instance-of v0, p0, Lkotlin/Result$Failure;

    .line 89
    .line 90
    if-eqz v0, :cond_5c

    .line 91
    .line 92
    move-object p0, p1

    .line 93
    :cond_5c
    check-cast p0, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    return p0
.end method

.method public connectWithRetry(Ljava/lang/Integer;Lcom/xuannguyen/cmtoppo/core/ShellBroker$$ExternalSyntheticLambda1;Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$2;Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$4;Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$2;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 34

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    move-object/from16 v1, p9

    .line 4
    .line 5
    instance-of v2, v1, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;

    .line 6
    .line 7
    if-eqz v2, :cond_17

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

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
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 22
    .line 23
    goto :goto_1e

    .line 24
    :cond_17
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;

    .line 25
    .line 26
    move-object/from16 v3, p0

    .line 27
    .line 28
    invoke-direct {v2, v3, v1}, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;-><init>(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 29
    .line 30
    .line 31
    :goto_1e
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 34
    .line 35
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 36
    .line 37
    const/4 v5, 0x2

    .line 38
    const-string v6, "service (2 attempts): "

    .line 39
    .line 40
    const/4 v10, 0x0

    .line 41
    packed-switch v4, :pswitch_data_636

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
    return-object v10

    .line 50
    :pswitch_31
    iget v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 51
    .line 52
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 53
    .line 54
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 55
    .line 56
    check-cast v5, Ljava/lang/Integer;

    .line 57
    .line 58
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 59
    .line 60
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 61
    .line 62
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 63
    .line 64
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 65
    .line 66
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 67
    .line 68
    iget-object v15, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 69
    .line 70
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 71
    .line 72
    iget-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 73
    .line 74
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 75
    .line 76
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 77
    .line 78
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    move-object/from16 v22, v6

    .line 82
    .line 83
    move-object v6, v3

    .line 84
    goto/16 :goto_5e9

    .line 85
    .line 86
    :pswitch_55
    iget v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 87
    .line 88
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 89
    .line 90
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$11:Ljava/lang/Integer;

    .line 91
    .line 92
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 93
    .line 94
    check-cast v7, Ljava/lang/Integer;

    .line 95
    .line 96
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 97
    .line 98
    iget-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 99
    .line 100
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 101
    .line 102
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 103
    .line 104
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 105
    .line 106
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 107
    .line 108
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 109
    .line 110
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 111
    .line 112
    iget-object v15, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 113
    .line 114
    move/from16 p1, v0

    .line 115
    .line 116
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 117
    .line 118
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    move-object/from16 v18, v5

    .line 122
    .line 123
    move-object v5, v3

    .line 124
    move-object/from16 v3, v18

    .line 125
    .line 126
    move-object/from16 v18, v6

    .line 127
    .line 128
    move-object v6, v15

    .line 129
    move-object v15, v13

    .line 130
    move-object v13, v11

    .line 131
    move-object v11, v9

    .line 132
    move-object v9, v7

    .line 133
    move/from16 v7, p1

    .line 134
    .line 135
    goto/16 :goto_546

    .line 136
    .line 137
    :pswitch_88
    iget v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$4:I

    .line 138
    .line 139
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$3:I

    .line 140
    .line 141
    iget v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 142
    .line 143
    iget v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 144
    .line 145
    iget v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 146
    .line 147
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 148
    .line 149
    check-cast v9, Ljava/lang/Integer;

    .line 150
    .line 151
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 152
    .line 153
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 154
    .line 155
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 156
    .line 157
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 158
    .line 159
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 160
    .line 161
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 162
    .line 163
    iget-object v15, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 164
    .line 165
    move/from16 p1, v0

    .line 166
    .line 167
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 168
    .line 169
    move-object/from16 p2, v0

    .line 170
    .line 171
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 172
    .line 173
    move-object/from16 p3, v0

    .line 174
    .line 175
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 176
    .line 177
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    move/from16 v20, p1

    .line 181
    .line 182
    move-object/from16 p1, v1

    .line 183
    .line 184
    move-object/from16 v19, v3

    .line 185
    .line 186
    move v3, v4

    .line 187
    move-object/from16 v18, v6

    .line 188
    .line 189
    move v4, v8

    .line 190
    move-object v8, v10

    .line 191
    move-object v10, v12

    .line 192
    move-object/from16 v6, p2

    .line 193
    .line 194
    move-object/from16 v12, p3

    .line 195
    .line 196
    goto/16 :goto_505

    .line 197
    .line 198
    :pswitch_c5
    iget v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$4:I

    .line 199
    .line 200
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$3:I

    .line 201
    .line 202
    iget v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 203
    .line 204
    iget v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 205
    .line 206
    iget v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 207
    .line 208
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 209
    .line 210
    check-cast v9, Ljava/lang/Integer;

    .line 211
    .line 212
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 213
    .line 214
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 215
    .line 216
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 217
    .line 218
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 219
    .line 220
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 221
    .line 222
    iget-object v15, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 223
    .line 224
    move/from16 p1, v0

    .line 225
    .line 226
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 227
    .line 228
    move-object/from16 p2, v0

    .line 229
    .line 230
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 231
    .line 232
    move-object/from16 p3, v0

    .line 233
    .line 234
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 235
    .line 236
    move-object/from16 p4, v0

    .line 237
    .line 238
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 239
    .line 240
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    move-object/from16 v18, v9

    .line 244
    .line 245
    move-object v9, v0

    .line 246
    move-object v0, v15

    .line 247
    move-object v15, v12

    .line 248
    move-object/from16 v12, v18

    .line 249
    .line 250
    move-object/from16 v19, v3

    .line 251
    .line 252
    move-object/from16 v18, v6

    .line 253
    .line 254
    move-object v3, v2

    .line 255
    move v6, v5

    .line 256
    move-object v2, v13

    .line 257
    move v5, v4

    .line 258
    move v4, v8

    .line 259
    move-object v13, v11

    .line 260
    move-object/from16 v11, p2

    .line 261
    .line 262
    move-object/from16 v8, p3

    .line 263
    .line 264
    move/from16 p2, p1

    .line 265
    .line 266
    move-object/from16 p1, v1

    .line 267
    .line 268
    move-object v1, v14

    .line 269
    move-object/from16 v14, p4

    .line 270
    .line 271
    goto/16 :goto_472

    .line 272
    .line 273
    :pswitch_110
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 274
    .line 275
    check-cast v0, Ljava/lang/Exception;

    .line 276
    .line 277
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    goto/16 :goto_3c1

    .line 281
    .line 282
    :pswitch_119
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$4:I

    .line 283
    .line 284
    iget v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$3:I

    .line 285
    .line 286
    iget v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 287
    .line 288
    iget v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 289
    .line 290
    iget v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 291
    .line 292
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 293
    .line 294
    move-object v10, v0

    .line 295
    check-cast v10, Ljava/lang/Integer;

    .line 296
    .line 297
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 298
    .line 299
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 300
    .line 301
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 302
    .line 303
    iget-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 304
    .line 305
    iget-object v15, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 306
    .line 307
    move-object/from16 v18, v1

    .line 308
    .line 309
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 310
    .line 311
    move-object/from16 p1, v1

    .line 312
    .line 313
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 314
    .line 315
    move-object/from16 p2, v1

    .line 316
    .line 317
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 318
    .line 319
    move-object/from16 p3, v1

    .line 320
    .line 321
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 322
    .line 323
    move-object/from16 p4, v1

    .line 324
    .line 325
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 326
    .line 327
    :try_start_146
    invoke-static/range {v18 .. v18}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_149
    .catch Ljava/util/concurrent/CancellationException; {:try_start_146 .. :try_end_149} :catch_167
    .catch Ljava/lang/Exception; {:try_start_146 .. :try_end_149} :catch_14a

    .line 328
    .line 329
    .line 330
    return-object v18

    .line 331
    :catch_14a
    move-exception v0

    .line 332
    move/from16 v18, v7

    .line 333
    .line 334
    move-object v7, v3

    .line 335
    move/from16 v3, v18

    .line 336
    .line 337
    move-object/from16 v18, v6

    .line 338
    .line 339
    move-object/from16 v19, v13

    .line 340
    .line 341
    move-object v6, v15

    .line 342
    move-object/from16 v13, p4

    .line 343
    .line 344
    move-object v15, v12

    .line 345
    move-object v12, v10

    .line 346
    move-object/from16 v10, p2

    .line 347
    .line 348
    move/from16 p2, v9

    .line 349
    .line 350
    move-object/from16 v9, p1

    .line 351
    .line 352
    move-object/from16 p1, v1

    .line 353
    .line 354
    move-object v1, v14

    .line 355
    move-object v14, v11

    .line 356
    move-object/from16 v11, p3

    .line 357
    .line 358
    goto/16 :goto_38a

    .line 359
    .line 360
    :catch_167
    move-exception v0

    .line 361
    move-object/from16 v18, v6

    .line 362
    .line 363
    move v6, v7

    .line 364
    move-object/from16 v19, v13

    .line 365
    .line 366
    move-object/from16 v20, v14

    .line 367
    .line 368
    move-object/from16 v21, v15

    .line 369
    .line 370
    move-object/from16 v13, p4

    .line 371
    .line 372
    move-object v7, v3

    .line 373
    move-object v14, v11

    .line 374
    move-object v15, v12

    .line 375
    move-object/from16 v11, p3

    .line 376
    .line 377
    move-object v3, v2

    .line 378
    move-object v12, v10

    .line 379
    move-object v2, v1

    .line 380
    move v10, v9

    .line 381
    move-object/from16 v9, p1

    .line 382
    .line 383
    move-object/from16 p1, p2

    .line 384
    .line 385
    goto/16 :goto_403

    .line 386
    .line 387
    :pswitch_182
    move-object/from16 v18, v1

    .line 388
    .line 389
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 390
    .line 391
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 392
    .line 393
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 394
    .line 395
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 396
    .line 397
    iget-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 398
    .line 399
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 400
    .line 401
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 402
    .line 403
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 404
    .line 405
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 406
    .line 407
    invoke-static/range {v18 .. v18}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    move-object v13, v11

    .line 411
    move-object v11, v10

    .line 412
    move-object v10, v9

    .line 413
    move-object v9, v8

    .line 414
    move-object v8, v7

    .line 415
    move-object v7, v4

    .line 416
    move-object v4, v1

    .line 417
    move-object/from16 v1, v18

    .line 418
    .line 419
    goto/16 :goto_2a5

    .line 420
    .line 421
    :pswitch_1a4
    move-object/from16 v18, v1

    .line 422
    .line 423
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 424
    .line 425
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 426
    .line 427
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 428
    .line 429
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 430
    .line 431
    iget-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 432
    .line 433
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 434
    .line 435
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 436
    .line 437
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 438
    .line 439
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 440
    .line 441
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 442
    .line 443
    invoke-static/range {v18 .. v18}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    move-object v14, v13

    .line 447
    move-object v13, v12

    .line 448
    move-object v12, v1

    .line 449
    move-object/from16 v1, v18

    .line 450
    .line 451
    goto/16 :goto_256

    .line 452
    .line 453
    :pswitch_1c4
    move-object/from16 v18, v1

    .line 454
    .line 455
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 456
    .line 457
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 458
    .line 459
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 460
    .line 461
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 462
    .line 463
    iget-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 464
    .line 465
    iget-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 466
    .line 467
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 468
    .line 469
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 470
    .line 471
    invoke-static/range {v18 .. v18}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    move-object v12, v4

    .line 475
    move-object v4, v0

    .line 476
    move-object v0, v7

    .line 477
    move-object v7, v9

    .line 478
    move-object v9, v12

    .line 479
    move-object/from16 v12, v18

    .line 480
    .line 481
    goto :goto_21c

    .line 482
    :pswitch_1e1
    move-object/from16 v18, v1

    .line 483
    .line 484
    invoke-static/range {v18 .. v18}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 485
    .line 486
    .line 487
    move-object/from16 v1, p1

    .line 488
    .line 489
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 490
    .line 491
    move-object/from16 v4, p2

    .line 492
    .line 493
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 494
    .line 495
    move-object/from16 v7, p3

    .line 496
    .line 497
    iput-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 498
    .line 499
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 500
    .line 501
    move-object/from16 v8, p5

    .line 502
    .line 503
    iput-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 504
    .line 505
    move-object/from16 v9, p6

    .line 506
    .line 507
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 508
    .line 509
    move-object/from16 v10, p7

    .line 510
    .line 511
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 512
    .line 513
    move-object/from16 v11, p8

    .line 514
    .line 515
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 516
    .line 517
    const/4 v12, 0x1

    .line 518
    iput v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 519
    .line 520
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/ShellBroker$connect$3$3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v12

    .line 524
    if-ne v12, v3, :cond_210

    .line 525
    .line 526
    :goto_20d
    move-object v6, v3

    .line 527
    goto/16 :goto_5de

    .line 528
    .line 529
    :cond_210
    move-object/from16 v23, v8

    .line 530
    .line 531
    move-object v8, v0

    .line 532
    move-object/from16 v0, v23

    .line 533
    .line 534
    move-object/from16 v23, v11

    .line 535
    .line 536
    move-object v11, v1

    .line 537
    move-object v1, v10

    .line 538
    move-object v10, v4

    .line 539
    move-object/from16 v4, v23

    .line 540
    .line 541
    :goto_21c
    if-eqz v12, :cond_21f

    .line 542
    .line 543
    return-object v12

    .line 544
    :cond_21f
    new-instance v12, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 545
    .line 546
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 547
    .line 548
    .line 549
    if-nez v11, :cond_274

    .line 550
    .line 551
    invoke-interface {v10}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v13

    .line 555
    check-cast v13, Ljava/lang/Integer;

    .line 556
    .line 557
    if-nez v13, :cond_268

    .line 558
    .line 559
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 560
    .line 561
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 562
    .line 563
    iput-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 564
    .line 565
    iput-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 566
    .line 567
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 568
    .line 569
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 570
    .line 571
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 572
    .line 573
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 574
    .line 575
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 576
    .line 577
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 578
    .line 579
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 580
    .line 581
    const/4 v13, 0x0

    .line 582
    invoke-interface {v7, v13, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v14

    .line 586
    if-ne v14, v3, :cond_24c

    .line 587
    .line 588
    goto :goto_20d

    .line 589
    :cond_24c
    move-object v13, v7

    .line 590
    move-object v7, v1

    .line 591
    move-object v1, v14

    .line 592
    move-object v14, v11

    .line 593
    move-object v11, v13

    .line 594
    move-object v13, v10

    .line 595
    move-object v10, v8

    .line 596
    move-object v8, v9

    .line 597
    move-object v9, v0

    .line 598
    move-object v0, v12

    .line 599
    :goto_256
    check-cast v1, Ljava/lang/Integer;

    .line 600
    .line 601
    move-object/from16 v23, v12

    .line 602
    .line 603
    move-object v12, v0

    .line 604
    move-object/from16 v0, v23

    .line 605
    .line 606
    move-object/from16 v23, v11

    .line 607
    .line 608
    move-object v11, v1

    .line 609
    move-object v1, v4

    .line 610
    move-object v4, v7

    .line 611
    move-object v7, v8

    .line 612
    move-object v8, v9

    .line 613
    move-object v9, v10

    .line 614
    move-object/from16 v10, v23

    .line 615
    .line 616
    goto :goto_27a

    .line 617
    :cond_268
    move-object v14, v4

    .line 618
    move-object v4, v1

    .line 619
    move-object v1, v14

    .line 620
    move-object v14, v11

    .line 621
    move-object v11, v13

    .line 622
    move-object v13, v10

    .line 623
    :goto_26e
    move-object v10, v7

    .line 624
    move-object v7, v9

    .line 625
    move-object v9, v8

    .line 626
    move-object v8, v0

    .line 627
    move-object v0, v12

    .line 628
    goto :goto_27a

    .line 629
    :cond_274
    move-object v13, v4

    .line 630
    move-object v4, v1

    .line 631
    move-object v1, v13

    .line 632
    move-object v13, v10

    .line 633
    move-object v14, v11

    .line 634
    goto :goto_26e

    .line 635
    :goto_27a
    iput-object v11, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 636
    .line 637
    iput-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 638
    .line 639
    iput-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 640
    .line 641
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 642
    .line 643
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 644
    .line 645
    iput-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 646
    .line 647
    iput-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 648
    .line 649
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 650
    .line 651
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 652
    .line 653
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 654
    .line 655
    const/4 v11, 0x0

    .line 656
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 657
    .line 658
    const/4 v11, 0x3

    .line 659
    iput v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 660
    .line 661
    invoke-interface {v9, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 662
    .line 663
    .line 664
    move-result-object v11

    .line 665
    if-ne v11, v3, :cond_29c

    .line 666
    .line 667
    goto/16 :goto_20d

    .line 668
    .line 669
    :cond_29c
    move-object v12, v4

    .line 670
    move-object v4, v1

    .line 671
    move-object v1, v11

    .line 672
    move-object v11, v10

    .line 673
    move-object v10, v9

    .line 674
    move-object v9, v8

    .line 675
    move-object v8, v7

    .line 676
    move-object v7, v12

    .line 677
    move-object v12, v14

    .line 678
    :goto_2a5
    if-eqz v1, :cond_2a8

    .line 679
    .line 680
    return-object v1

    .line 681
    :cond_2a8
    iget-object v1, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 682
    .line 683
    if-eqz v1, :cond_62e

    .line 684
    .line 685
    new-instance v1, Lkotlin/ranges/IntRange;

    .line 686
    .line 687
    const v14, 0xffff

    .line 688
    .line 689
    .line 690
    const/4 v15, 0x1

    .line 691
    invoke-direct {v1, v15, v14, v15}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 692
    .line 693
    .line 694
    iget-object v14, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 695
    .line 696
    check-cast v14, Ljava/lang/Number;

    .line 697
    .line 698
    invoke-virtual {v14}, Ljava/lang/Number;->intValue()I

    .line 699
    .line 700
    .line 701
    move-result v14

    .line 702
    invoke-virtual {v1, v14}, Lkotlin/ranges/IntRange;->contains(I)Z

    .line 703
    .line 704
    .line 705
    move-result v1

    .line 706
    if-eqz v1, :cond_62e

    .line 707
    .line 708
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 709
    .line 710
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 711
    .line 712
    .line 713
    const-string v14, "not started"

    .line 714
    .line 715
    iput-object v14, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 716
    .line 717
    move-object v14, v7

    .line 718
    move-object v15, v8

    .line 719
    const/4 v7, 0x0

    .line 720
    move-object v8, v4

    .line 721
    move-object v4, v1

    .line 722
    move-object v1, v12

    .line 723
    move-object v12, v0

    .line 724
    :goto_2d3
    if-ge v7, v5, :cond_625

    .line 725
    .line 726
    if-nez v7, :cond_2df

    .line 727
    .line 728
    iget-object v0, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 729
    .line 730
    check-cast v0, Ljava/lang/Integer;

    .line 731
    .line 732
    move-object/from16 v18, v6

    .line 733
    .line 734
    :cond_2dd
    :goto_2dd
    move-object v6, v0

    .line 735
    goto :goto_308

    .line 736
    :cond_2df
    if-nez v1, :cond_305

    .line 737
    .line 738
    invoke-interface {v13}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v0

    .line 742
    check-cast v0, Ljava/lang/Integer;

    .line 743
    .line 744
    if-eqz v0, :cond_2fb

    .line 745
    .line 746
    move-object/from16 p1, v0

    .line 747
    .line 748
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Number;->intValue()I

    .line 749
    .line 750
    .line 751
    move-result v0

    .line 752
    move-object/from16 v18, v6

    .line 753
    .line 754
    const/4 v6, 0x1

    .line 755
    if-gt v6, v0, :cond_2fd

    .line 756
    .line 757
    const/high16 v6, 0x10000

    .line 758
    .line 759
    if-ge v0, v6, :cond_2fd

    .line 760
    .line 761
    move-object/from16 v0, p1

    .line 762
    .line 763
    goto :goto_2fe

    .line 764
    :cond_2fb
    move-object/from16 v18, v6

    .line 765
    .line 766
    :cond_2fd
    const/4 v0, 0x0

    .line 767
    :goto_2fe
    if-nez v0, :cond_2dd

    .line 768
    .line 769
    iget-object v0, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 770
    .line 771
    check-cast v0, Ljava/lang/Integer;

    .line 772
    .line 773
    goto :goto_2dd

    .line 774
    :cond_305
    move-object/from16 v18, v6

    .line 775
    .line 776
    move-object v6, v1

    .line 777
    :goto_308
    if-eqz v6, :cond_619

    .line 778
    .line 779
    new-instance v0, Lkotlin/ranges/IntRange;

    .line 780
    .line 781
    move-object/from16 v19, v3

    .line 782
    .line 783
    move/from16 p1, v7

    .line 784
    .line 785
    const v3, 0xffff

    .line 786
    .line 787
    .line 788
    const/4 v7, 0x1

    .line 789
    invoke-direct {v0, v7, v3, v7}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 790
    .line 791
    .line 792
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 793
    .line 794
    .line 795
    move-result v3

    .line 796
    invoke-virtual {v0, v3}, Lkotlin/ranges/IntRange;->contains(I)Z

    .line 797
    .line 798
    .line 799
    move-result v0

    .line 800
    if-eqz v0, :cond_619

    .line 801
    .line 802
    :try_start_321
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 803
    .line 804
    iput-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 805
    .line 806
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 807
    .line 808
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 809
    .line 810
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 811
    .line 812
    iput-object v15, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 813
    .line 814
    iput-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 815
    .line 816
    iput-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 817
    .line 818
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 819
    .line 820
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 821
    .line 822
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 823
    .line 824
    const/4 v3, 0x0

    .line 825
    iput-object v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$11:Ljava/lang/Integer;

    .line 826
    .line 827
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I
    :try_end_33c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_321 .. :try_end_33c} :catch_386
    .catch Ljava/lang/Exception; {:try_start_321 .. :try_end_33c} :catch_382

    .line 828
    .line 829
    move/from16 v3, p1

    .line 830
    .line 831
    :try_start_33e
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 832
    .line 833
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 834
    .line 835
    const/4 v7, 0x0

    .line 836
    iput v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$3:I

    .line 837
    .line 838
    iput v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$4:I

    .line 839
    .line 840
    const/4 v0, 0x4

    .line 841
    iput v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 842
    .line 843
    invoke-interface {v9, v6, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 844
    .line 845
    .line 846
    move-result-object v0
    :try_end_34e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_33e .. :try_end_34e} :catch_36b
    .catch Ljava/lang/Exception; {:try_start_33e .. :try_end_34e} :catch_356

    .line 847
    move-object/from16 v1, v19

    .line 848
    .line 849
    if-ne v0, v1, :cond_355

    .line 850
    .line 851
    :goto_352
    move-object v6, v1

    .line 852
    goto/16 :goto_5de

    .line 853
    .line 854
    :cond_355
    return-object v0

    .line 855
    :catch_356
    move-exception v0

    .line 856
    :goto_357
    move-object/from16 v7, v19

    .line 857
    .line 858
    move-object/from16 p1, v12

    .line 859
    .line 860
    move-object v12, v6

    .line 861
    move-object v6, v15

    .line 862
    move-object/from16 v15, p1

    .line 863
    .line 864
    move-object/from16 p1, v1

    .line 865
    .line 866
    move/from16 p2, v5

    .line 867
    .line 868
    move-object/from16 v19, v8

    .line 869
    .line 870
    move-object v1, v14

    .line 871
    const/4 v5, 0x0

    .line 872
    move v8, v3

    .line 873
    move-object v14, v4

    .line 874
    const/4 v4, 0x0

    .line 875
    goto :goto_38a

    .line 876
    :catch_36b
    move-exception v0

    .line 877
    :goto_36c
    move-object/from16 v7, v19

    .line 878
    .line 879
    move-object/from16 v19, v8

    .line 880
    .line 881
    move-object/from16 p1, v10

    .line 882
    .line 883
    move-object/from16 v20, v14

    .line 884
    .line 885
    move-object/from16 v21, v15

    .line 886
    .line 887
    move v8, v3

    .line 888
    move-object v14, v4

    .line 889
    move v10, v5

    .line 890
    move-object v15, v12

    .line 891
    const/4 v4, 0x0

    .line 892
    const/4 v5, 0x0

    .line 893
    move-object v3, v2

    .line 894
    move-object v12, v6

    .line 895
    move-object v2, v1

    .line 896
    move v6, v8

    .line 897
    goto/16 :goto_403

    .line 898
    .line 899
    :catch_382
    move-exception v0

    .line 900
    move/from16 v3, p1

    .line 901
    .line 902
    goto :goto_357

    .line 903
    :catch_386
    move-exception v0

    .line 904
    move/from16 v3, p1

    .line 905
    .line 906
    goto :goto_36c

    .line 907
    :goto_38a
    invoke-interface {v6, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 908
    .line 909
    .line 910
    move-result-object v20

    .line 911
    check-cast v20, Ljava/lang/Boolean;

    .line 912
    .line 913
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Boolean;->booleanValue()Z

    .line 914
    .line 915
    .line 916
    move-result v20

    .line 917
    if-eqz v20, :cond_3c2

    .line 918
    .line 919
    const/4 v6, 0x0

    .line 920
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 921
    .line 922
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 923
    .line 924
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 925
    .line 926
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 927
    .line 928
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 929
    .line 930
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 931
    .line 932
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 933
    .line 934
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 935
    .line 936
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 937
    .line 938
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 939
    .line 940
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 941
    .line 942
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$11:Ljava/lang/Integer;

    .line 943
    .line 944
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 945
    .line 946
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 947
    .line 948
    iput v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 949
    .line 950
    const/4 v3, 0x5

    .line 951
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 952
    .line 953
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 954
    .line 955
    .line 956
    move-result-object v1

    .line 957
    if-ne v1, v7, :cond_3c1

    .line 958
    .line 959
    move-object v6, v7

    .line 960
    goto/16 :goto_5de

    .line 961
    .line 962
    :cond_3c1
    :goto_3c1
    throw v0

    .line 963
    :cond_3c2
    move-object/from16 v20, v6

    .line 964
    .line 965
    new-instance v4, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;

    .line 966
    .line 967
    const/16 v6, 0x10

    .line 968
    .line 969
    invoke-direct {v4, v6}, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;-><init>(B)V

    .line 970
    .line 971
    .line 972
    invoke-static {v0, v4}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 973
    .line 974
    .line 975
    move-result-object v4

    .line 976
    invoke-interface {v4}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 977
    .line 978
    .line 979
    move-result-object v4

    .line 980
    :cond_3d3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 981
    .line 982
    .line 983
    move-result v6

    .line 984
    if-eqz v6, :cond_3e5

    .line 985
    .line 986
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    move-result-object v6

    .line 990
    check-cast v6, Ljava/lang/Throwable;

    .line 991
    .line 992
    instance-of v6, v6, Ljava/net/ConnectException;

    .line 993
    .line 994
    if-eqz v6, :cond_3d3

    .line 995
    .line 996
    const/4 v4, 0x1

    .line 997
    goto :goto_3e6

    .line 998
    :cond_3e5
    const/4 v4, 0x0

    .line 999
    :goto_3e6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v0

    .line 1003
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v0

    .line 1007
    iput-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1008
    .line 1009
    move-object v0, v1

    .line 1010
    move-object/from16 v6, v20

    .line 1011
    .line 1012
    move-object/from16 v1, p1

    .line 1013
    .line 1014
    move/from16 v20, v4

    .line 1015
    .line 1016
    move-object/from16 v4, v19

    .line 1017
    .line 1018
    move-object/from16 v19, v7

    .line 1019
    .line 1020
    move-object v7, v15

    .line 1021
    move-object v15, v14

    .line 1022
    move-object v14, v13

    .line 1023
    move-object v13, v11

    .line 1024
    move-object v11, v10

    .line 1025
    move/from16 v10, p2

    .line 1026
    .line 1027
    goto :goto_41e

    .line 1028
    :goto_403
    instance-of v1, v0, Lkotlinx/coroutines/TimeoutCancellationException;

    .line 1029
    .line 1030
    if-eqz v1, :cond_618

    .line 1031
    .line 1032
    const-string v0, "timeout"

    .line 1033
    .line 1034
    iput-object v0, v14, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1035
    .line 1036
    move-object v1, v2

    .line 1037
    move-object v2, v3

    .line 1038
    move v3, v6

    .line 1039
    move-object/from16 v0, v20

    .line 1040
    .line 1041
    move-object/from16 v6, v21

    .line 1042
    .line 1043
    move/from16 v20, v4

    .line 1044
    .line 1045
    move-object/from16 v4, v19

    .line 1046
    .line 1047
    move-object/from16 v19, v7

    .line 1048
    .line 1049
    move-object v7, v15

    .line 1050
    move-object v15, v14

    .line 1051
    move-object v14, v13

    .line 1052
    move-object v13, v11

    .line 1053
    move-object/from16 v11, p1

    .line 1054
    .line 1055
    :goto_41e
    if-nez v3, :cond_5fb

    .line 1056
    .line 1057
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 1058
    .line 1059
    iput-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 1060
    .line 1061
    iput-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 1062
    .line 1063
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 1064
    .line 1065
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 1066
    .line 1067
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 1068
    .line 1069
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 1070
    .line 1071
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 1072
    .line 1073
    iput-object v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1074
    .line 1075
    iput-object v15, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1076
    .line 1077
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 1078
    .line 1079
    move-object/from16 v21, v1

    .line 1080
    .line 1081
    const/4 v1, 0x0

    .line 1082
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$11:Ljava/lang/Integer;

    .line 1083
    .line 1084
    iput v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 1085
    .line 1086
    iput v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 1087
    .line 1088
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 1089
    .line 1090
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$3:I

    .line 1091
    .line 1092
    move/from16 v1, v20

    .line 1093
    .line 1094
    iput v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$4:I

    .line 1095
    .line 1096
    move-object/from16 v20, v0

    .line 1097
    .line 1098
    const/4 v0, 0x6

    .line 1099
    iput v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 1100
    .line 1101
    invoke-interface {v11, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    move/from16 p1, v1

    .line 1106
    .line 1107
    move-object/from16 v1, v19

    .line 1108
    .line 1109
    if-ne v0, v1, :cond_458

    .line 1110
    .line 1111
    goto/16 :goto_352

    .line 1112
    .line 1113
    :cond_458
    move-object/from16 p2, v15

    .line 1114
    .line 1115
    move-object v15, v4

    .line 1116
    move v4, v10

    .line 1117
    move-object/from16 v10, p2

    .line 1118
    .line 1119
    move-object/from16 p2, v13

    .line 1120
    .line 1121
    move-object v13, v7

    .line 1122
    move v7, v8

    .line 1123
    move-object/from16 v8, p2

    .line 1124
    .line 1125
    move/from16 p2, p1

    .line 1126
    .line 1127
    move-object/from16 p1, v0

    .line 1128
    .line 1129
    move-object/from16 v19, v1

    .line 1130
    .line 1131
    move-object v1, v6

    .line 1132
    move-object v0, v9

    .line 1133
    move-object/from16 v9, v21

    .line 1134
    .line 1135
    move v6, v3

    .line 1136
    move-object v3, v2

    .line 1137
    move-object/from16 v2, v20

    .line 1138
    .line 1139
    :goto_472
    if-eqz p1, :cond_475

    .line 1140
    .line 1141
    return-object p1

    .line 1142
    :cond_475
    if-nez v9, :cond_584

    .line 1143
    .line 1144
    if-eqz p2, :cond_584

    .line 1145
    .line 1146
    invoke-interface {v14}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v20

    .line 1150
    move/from16 v21, v5

    .line 1151
    .line 1152
    move-object/from16 v5, v20

    .line 1153
    .line 1154
    check-cast v5, Ljava/lang/Integer;

    .line 1155
    .line 1156
    if-eqz v5, :cond_4ae

    .line 1157
    .line 1158
    move/from16 v20, v6

    .line 1159
    .line 1160
    new-instance v6, Lkotlin/ranges/IntRange;

    .line 1161
    .line 1162
    move/from16 p3, v4

    .line 1163
    .line 1164
    move/from16 p1, v7

    .line 1165
    .line 1166
    const/4 v4, 0x1

    .line 1167
    const v7, 0xffff

    .line 1168
    .line 1169
    .line 1170
    invoke-direct {v6, v4, v7, v4}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 1171
    .line 1172
    .line 1173
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 1174
    .line 1175
    .line 1176
    move-result v4

    .line 1177
    invoke-virtual {v6, v4}, Lkotlin/ranges/IntRange;->contains(I)Z

    .line 1178
    .line 1179
    .line 1180
    move-result v4

    .line 1181
    if-eqz v4, :cond_4b4

    .line 1182
    .line 1183
    invoke-virtual {v5, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1184
    .line 1185
    .line 1186
    move-result v4

    .line 1187
    if-nez v4, :cond_4b4

    .line 1188
    .line 1189
    iput-object v5, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1190
    .line 1191
    move/from16 v7, p1

    .line 1192
    .line 1193
    move/from16 v4, p3

    .line 1194
    .line 1195
    move-object/from16 v22, v18

    .line 1196
    .line 1197
    goto/16 :goto_59c

    .line 1198
    .line 1199
    :cond_4ae
    move/from16 p3, v4

    .line 1200
    .line 1201
    move/from16 v20, v6

    .line 1202
    .line 1203
    move/from16 p1, v7

    .line 1204
    .line 1205
    :cond_4b4
    iput-object v9, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 1206
    .line 1207
    iput-object v14, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 1208
    .line 1209
    iput-object v8, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 1210
    .line 1211
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 1212
    .line 1213
    iput-object v0, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 1214
    .line 1215
    iput-object v1, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 1216
    .line 1217
    iput-object v2, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 1218
    .line 1219
    iput-object v15, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 1220
    .line 1221
    iput-object v13, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1222
    .line 1223
    iput-object v10, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1224
    .line 1225
    const/4 v6, 0x0

    .line 1226
    iput-object v6, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 1227
    .line 1228
    iput-object v6, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$11:Ljava/lang/Integer;

    .line 1229
    .line 1230
    move/from16 v4, p3

    .line 1231
    .line 1232
    iput v4, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 1233
    .line 1234
    move/from16 v7, p1

    .line 1235
    .line 1236
    iput v7, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 1237
    .line 1238
    move/from16 v5, v20

    .line 1239
    .line 1240
    iput v5, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 1241
    .line 1242
    move/from16 v6, v21

    .line 1243
    .line 1244
    iput v6, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$3:I

    .line 1245
    .line 1246
    move/from16 v6, p2

    .line 1247
    .line 1248
    iput v6, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$4:I

    .line 1249
    .line 1250
    move/from16 v20, v6

    .line 1251
    .line 1252
    const/4 v6, 0x7

    .line 1253
    iput v6, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 1254
    .line 1255
    invoke-interface {v8, v12, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v6

    .line 1259
    move-object/from16 v12, v19

    .line 1260
    .line 1261
    if-ne v6, v12, :cond_4f1

    .line 1262
    .line 1263
    move-object v6, v12

    .line 1264
    goto/16 :goto_5de

    .line 1265
    .line 1266
    :cond_4f1
    move-object/from16 p1, v15

    .line 1267
    .line 1268
    move-object v15, v11

    .line 1269
    move-object/from16 v11, p1

    .line 1270
    .line 1271
    move-object/from16 p1, v6

    .line 1272
    .line 1273
    move-object v6, v8

    .line 1274
    move-object/from16 v19, v12

    .line 1275
    .line 1276
    move-object v8, v13

    .line 1277
    move-object v12, v14

    .line 1278
    move-object v14, v0

    .line 1279
    move-object v13, v1

    .line 1280
    move-object v0, v9

    .line 1281
    move-object v9, v10

    .line 1282
    move-object v10, v2

    .line 1283
    move-object v2, v3

    .line 1284
    move/from16 v3, v21

    .line 1285
    .line 1286
    :goto_505
    move-object/from16 v1, p1

    .line 1287
    .line 1288
    check-cast v1, Ljava/lang/Integer;

    .line 1289
    .line 1290
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 1291
    .line 1292
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 1293
    .line 1294
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 1295
    .line 1296
    iput-object v15, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 1297
    .line 1298
    iput-object v14, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 1299
    .line 1300
    iput-object v13, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 1301
    .line 1302
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 1303
    .line 1304
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 1305
    .line 1306
    iput-object v8, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1307
    .line 1308
    iput-object v9, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1309
    .line 1310
    move-object/from16 v21, v6

    .line 1311
    .line 1312
    const/4 v6, 0x0

    .line 1313
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 1314
    .line 1315
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$11:Ljava/lang/Integer;

    .line 1316
    .line 1317
    iput v4, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 1318
    .line 1319
    iput v7, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 1320
    .line 1321
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 1322
    .line 1323
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$3:I

    .line 1324
    .line 1325
    move/from16 v3, v20

    .line 1326
    .line 1327
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$4:I

    .line 1328
    .line 1329
    const/16 v3, 0x8

    .line 1330
    .line 1331
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 1332
    .line 1333
    invoke-interface {v15, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v3

    .line 1337
    move-object/from16 v5, v19

    .line 1338
    .line 1339
    if-ne v3, v5, :cond_53f

    .line 1340
    .line 1341
    move-object v6, v5

    .line 1342
    goto/16 :goto_5de

    .line 1343
    .line 1344
    :cond_53f
    move-object v6, v3

    .line 1345
    move-object v3, v1

    .line 1346
    move-object v1, v6

    .line 1347
    move-object v6, v12

    .line 1348
    move-object v12, v14

    .line 1349
    move-object/from16 v14, v21

    .line 1350
    .line 1351
    :goto_546
    if-eqz v1, :cond_549

    .line 1352
    .line 1353
    return-object v1

    .line 1354
    :cond_549
    if-eqz v3, :cond_57a

    .line 1355
    .line 1356
    new-instance v1, Lkotlin/ranges/IntRange;

    .line 1357
    .line 1358
    move-object/from16 p2, v2

    .line 1359
    .line 1360
    move-object/from16 p1, v6

    .line 1361
    .line 1362
    const/4 v2, 0x1

    .line 1363
    const v6, 0xffff

    .line 1364
    .line 1365
    .line 1366
    invoke-direct {v1, v2, v6, v2}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 1367
    .line 1368
    .line 1369
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 1370
    .line 1371
    .line 1372
    move-result v2

    .line 1373
    invoke-virtual {v1, v2}, Lkotlin/ranges/IntRange;->contains(I)Z

    .line 1374
    .line 1375
    .line 1376
    move-result v1

    .line 1377
    if-eqz v1, :cond_57a

    .line 1378
    .line 1379
    iput-object v3, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1380
    .line 1381
    move-object/from16 v2, p2

    .line 1382
    .line 1383
    move-object v1, v0

    .line 1384
    move-object v6, v5

    .line 1385
    move-object/from16 v20, v10

    .line 1386
    .line 1387
    move-object v10, v15

    .line 1388
    move-object/from16 v22, v18

    .line 1389
    .line 1390
    const/16 v17, 0x1

    .line 1391
    .line 1392
    move v5, v4

    .line 1393
    move-object v4, v9

    .line 1394
    move-object v9, v12

    .line 1395
    move-object v15, v13

    .line 1396
    move-object v13, v14

    .line 1397
    move-object/from16 v14, p1

    .line 1398
    .line 1399
    move-object v12, v8

    .line 1400
    :goto_577
    move v8, v7

    .line 1401
    goto/16 :goto_60c

    .line 1402
    .line 1403
    :cond_57a
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1404
    .line 1405
    move-object/from16 v1, v18

    .line 1406
    .line 1407
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1408
    .line 1409
    .line 1410
    const/16 v16, 0x0

    .line 1411
    .line 1412
    return-object v16

    .line 1413
    :cond_584
    move/from16 v20, p2

    .line 1414
    .line 1415
    move/from16 v21, v5

    .line 1416
    .line 1417
    move v5, v6

    .line 1418
    move-object/from16 v22, v18

    .line 1419
    .line 1420
    move-object/from16 v6, v19

    .line 1421
    .line 1422
    move-object/from16 v19, v6

    .line 1423
    .line 1424
    if-nez v9, :cond_5ad

    .line 1425
    .line 1426
    invoke-interface {v14}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v6

    .line 1430
    invoke-static {v6, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1431
    .line 1432
    .line 1433
    move-result v6

    .line 1434
    if-eqz v6, :cond_59c

    .line 1435
    .line 1436
    goto :goto_5ad

    .line 1437
    :cond_59c
    :goto_59c
    move-object/from16 v20, v2

    .line 1438
    .line 1439
    move-object v2, v3

    .line 1440
    move v5, v4

    .line 1441
    move-object v4, v10

    .line 1442
    move-object v10, v11

    .line 1443
    move-object v12, v13

    .line 1444
    move-object v11, v15

    .line 1445
    move-object/from16 v6, v19

    .line 1446
    .line 1447
    const/16 v17, 0x1

    .line 1448
    .line 1449
    move-object v15, v1

    .line 1450
    move-object v13, v8

    .line 1451
    move-object v1, v9

    .line 1452
    move-object v9, v0

    .line 1453
    goto :goto_577

    .line 1454
    :cond_5ad
    :goto_5ad
    iput-object v9, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$0:Ljava/lang/Integer;

    .line 1455
    .line 1456
    iput-object v14, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$1:Lkotlin/jvm/functions/Function0;

    .line 1457
    .line 1458
    iput-object v8, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$2:Lkotlin/jvm/functions/Function2;

    .line 1459
    .line 1460
    iput-object v11, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$3:Lkotlin/jvm/functions/Function1;

    .line 1461
    .line 1462
    iput-object v0, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 1463
    .line 1464
    iput-object v1, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$5:Lkotlin/jvm/functions/Function1;

    .line 1465
    .line 1466
    iput-object v2, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$6:Lkotlin/jvm/functions/Function1;

    .line 1467
    .line 1468
    iput-object v15, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$7:Lkotlin/jvm/functions/Function1;

    .line 1469
    .line 1470
    iput-object v13, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$8:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1471
    .line 1472
    iput-object v10, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$9:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 1473
    .line 1474
    const/4 v6, 0x0

    .line 1475
    iput-object v6, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->L$10:Ljava/io/Serializable;

    .line 1476
    .line 1477
    iput v4, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$0:I

    .line 1478
    .line 1479
    iput v7, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$1:I

    .line 1480
    .line 1481
    iput v5, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$2:I

    .line 1482
    .line 1483
    move/from16 v6, v21

    .line 1484
    .line 1485
    iput v6, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$3:I

    .line 1486
    .line 1487
    move/from16 v6, v20

    .line 1488
    .line 1489
    iput v6, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->I$4:I

    .line 1490
    .line 1491
    const/16 v5, 0x9

    .line 1492
    .line 1493
    iput v5, v3, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$connectWithRetry$1;->label:I

    .line 1494
    .line 1495
    invoke-interface {v15, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v5

    .line 1499
    move-object/from16 v6, v19

    .line 1500
    .line 1501
    if-ne v5, v6, :cond_5df

    .line 1502
    .line 1503
    :goto_5de
    return-object v6

    .line 1504
    :cond_5df
    move-object v5, v10

    .line 1505
    move-object v10, v14

    .line 1506
    move-object v12, v15

    .line 1507
    move-object v15, v0

    .line 1508
    move-object v14, v1

    .line 1509
    move v0, v7

    .line 1510
    move-object v7, v11

    .line 1511
    move-object v11, v13

    .line 1512
    move-object v13, v2

    .line 1513
    move-object v2, v3

    .line 1514
    :goto_5e9
    move-object v1, v5

    .line 1515
    move v5, v4

    .line 1516
    move-object v4, v1

    .line 1517
    move-object v1, v12

    .line 1518
    move-object v12, v11

    .line 1519
    move-object v11, v1

    .line 1520
    move-object v1, v9

    .line 1521
    move-object/from16 v20, v13

    .line 1522
    .line 1523
    move-object v9, v15

    .line 1524
    const/16 v17, 0x1

    .line 1525
    .line 1526
    move-object v13, v8

    .line 1527
    move-object v15, v14

    .line 1528
    move v8, v0

    .line 1529
    move-object v14, v10

    .line 1530
    move-object v10, v7

    .line 1531
    goto :goto_60c

    .line 1532
    :cond_5fb
    move-object/from16 v20, v0

    .line 1533
    .line 1534
    move-object/from16 v21, v1

    .line 1535
    .line 1536
    move-object v0, v6

    .line 1537
    move-object/from16 v22, v18

    .line 1538
    .line 1539
    move-object/from16 v6, v19

    .line 1540
    .line 1541
    move-object v12, v7

    .line 1542
    move v5, v10

    .line 1543
    move-object v10, v11

    .line 1544
    const/16 v17, 0x1

    .line 1545
    .line 1546
    move-object v11, v4

    .line 1547
    move-object v4, v15

    .line 1548
    move-object v15, v0

    .line 1549
    :goto_60c
    add-int/lit8 v7, v8, 0x1

    .line 1550
    .line 1551
    move-object v3, v6

    .line 1552
    move-object v8, v11

    .line 1553
    move-object v11, v13

    .line 1554
    move-object v13, v14

    .line 1555
    move-object/from16 v14, v20

    .line 1556
    .line 1557
    move-object/from16 v6, v22

    .line 1558
    .line 1559
    goto/16 :goto_2d3

    .line 1560
    .line 1561
    :cond_618
    throw v0

    .line 1562
    :cond_619
    move-object/from16 v22, v18

    .line 1563
    .line 1564
    iget-object v0, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1565
    .line 1566
    move-object/from16 v1, v22

    .line 1567
    .line 1568
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1569
    .line 1570
    .line 1571
    const/16 v16, 0x0

    .line 1572
    .line 1573
    return-object v16

    .line 1574
    :cond_625
    move-object v1, v6

    .line 1575
    const/16 v16, 0x0

    .line 1576
    .line 1577
    iget-object v0, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1578
    .line 1579
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1580
    .line 1581
    .line 1582
    return-object v16

    .line 1583
    :cond_62e
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/ShellConnectPolicy$NoPortException;

    .line 1584
    .line 1585
    const-string v1, "discovery"

    .line 1586
    .line 1587
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1588
    .line 1589
    .line 1590
    throw v0

    .line 1591
    :pswitch_data_636
    .packed-switch 0x0
        :pswitch_1e1
        :pswitch_1c4
        :pswitch_1a4
        :pswitch_182
        :pswitch_119
        :pswitch_110
        :pswitch_c5
        :pswitch_88
        :pswitch_55
        :pswitch_31
    .end packed-switch
.end method

.method public declared-synchronized proof(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
    .registers 16

    .line 1
    monitor-enter p0

    .line 2
    :try_start_1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    .line 4
    .line 5
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x7d0

    .line 10
    .line 11
    if-ne v0, v1, :cond_2b1

    .line 12
    .line 13
    const-string v0, "[a-f0-9]{64}"

    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2a9

    .line 31
    .line 32
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    array-length v1, v1

    .line 42
    const/16 v2, 0x1000

    .line 43
    .line 44
    if-gt v1, v2, :cond_2a9

    .line 45
    .line 46
    new-instance v1, Lorg/json/JSONArray;

    .line 47
    .line 48
    invoke-direct {v1, p2}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    const/16 v3, 0x9

    .line 56
    .line 57
    if-ne v2, v3, :cond_2a1

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const-string v5, "CMT_RECOVERY_1"

    .line 65
    .line 66
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_2a1

    .line 71
    .line 72
    const-string v4, "recovery-enroll"

    .line 73
    .line 74
    const-string v5, "recovery-restore"

    .line 75
    .line 76
    const-string v6, "session-create"

    .line 77
    .line 78
    filled-new-array {v4, v5, v6}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    const/4 v5, 0x1

    .line 87
    invoke-virtual {v1, v5}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-interface {v4, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-eqz v4, :cond_2a1

    .line 96
    .line 97
    const/4 v4, 0x2

    .line 98
    invoke-virtual {v1, v4}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    const-string v7, "[a-f0-9-]{36}"

    .line 106
    .line 107
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->matches()Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-eqz v6, :cond_2a1

    .line 123
    .line 124
    const/4 v6, 0x3

    .line 125
    invoke-virtual {v1, v6}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-static {v6, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    if-eqz v6, :cond_2a1

    .line 134
    .line 135
    const/4 v6, 0x4

    .line 136
    invoke-virtual {v1, v6}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-static {v6, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result p3

    .line 144
    if-eqz p3, :cond_2a1

    .line 145
    .line 146
    const/4 p3, 0x5

    .line 147
    invoke-virtual {v1, p3}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p3

    .line 151
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    const-string v6, "v2_[a-z0-9_]{1,76}"

    .line 155
    .line 156
    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v6, p3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 164
    .line 165
    .line 166
    move-result-object p3

    .line 167
    invoke-virtual {p3}, Ljava/util/regex/Matcher;->matches()Z

    .line 168
    .line 169
    .line 170
    move-result p3

    .line 171
    if-eqz p3, :cond_2a1

    .line 172
    .line 173
    const/4 p3, 0x6

    .line 174
    invoke-virtual {v1, p3}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p3

    .line 178
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    const-string v6, "[a-f0-9]{64}"

    .line 182
    .line 183
    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v6, p3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 191
    .line 192
    .line 193
    move-result-object p3

    .line 194
    invoke-virtual {p3}, Ljava/util/regex/Matcher;->matches()Z

    .line 195
    .line 196
    .line 197
    move-result p3

    .line 198
    if-eqz p3, :cond_2a1

    .line 199
    .line 200
    const/4 p3, 0x7

    .line 201
    invoke-virtual {v1, p3}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p3

    .line 205
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    const-string v6, "[a-f0-9-]{36}"

    .line 209
    .line 210
    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 211
    .line 212
    .line 213
    move-result-object v6

    .line 214
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v6, p3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 218
    .line 219
    .line 220
    move-result-object p3

    .line 221
    invoke-virtual {p3}, Ljava/util/regex/Matcher;->matches()Z

    .line 222
    .line 223
    .line 224
    move-result p3

    .line 225
    if-eqz p3, :cond_2a1

    .line 226
    .line 227
    const/16 p3, 0x8

    .line 228
    .line 229
    invoke-virtual {v1, p3}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p3

    .line 233
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    const-string v1, "[a-f0-9]{64}"

    .line 237
    .line 238
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, p3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 246
    .line 247
    .line 248
    move-result-object p3

    .line 249
    invoke-virtual {p3}, Ljava/util/regex/Matcher;->matches()Z

    .line 250
    .line 251
    .line 252
    move-result p3

    .line 253
    if-eqz p3, :cond_2a1

    .line 254
    .line 255
    const-string p3, "/data/local/tmp/.com.devsync.app.access-recovery.v1.lock"

    .line 256
    .line 257
    new-array v1, v2, [Ljava/lang/String;

    .line 258
    .line 259
    invoke-static {p3, v1}, Ljava/nio/file/Path;->of(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 260
    .line 261
    .line 262
    move-result-object p3

    .line 263
    sget-object v1, Ljava/nio/file/StandardOpenOption;->CREATE:Ljava/nio/file/StandardOpenOption;

    .line 264
    .line 265
    sget-object v6, Ljava/nio/file/StandardOpenOption;->WRITE:Ljava/nio/file/StandardOpenOption;

    .line 266
    .line 267
    sget-object v7, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 268
    .line 269
    filled-new-array {v1, v6, v7}, [Ljava/nio/file/OpenOption;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-static {p3, v1}, Ljava/nio/channels/FileChannel;->open(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/nio/channels/FileChannel;

    .line 274
    .line 275
    .line 276
    move-result-object v1
    :try_end_114
    .catchall {:try_start_1 .. :try_end_114} :catchall_279

    .line 277
    :try_start_114
    sget-object v6, Ljava/nio/file/attribute/PosixFilePermission;->OWNER_READ:Ljava/nio/file/attribute/PosixFilePermission;

    .line 278
    .line 279
    sget-object v7, Ljava/nio/file/attribute/PosixFilePermission;->OWNER_WRITE:Ljava/nio/file/attribute/PosixFilePermission;

    .line 280
    .line 281
    filled-new-array {v6, v7}, [Ljava/nio/file/attribute/PosixFilePermission;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    invoke-static {v6}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    invoke-static {p3, v6}, Ljava/nio/file/Files;->setPosixFilePermissions(Ljava/nio/file/Path;Ljava/util/Set;)Ljava/nio/file/Path;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v1}, Ljava/nio/channels/FileChannel;->lock()Ljava/nio/channels/FileLock;

    .line 293
    .line 294
    .line 295
    move-result-object p3
    :try_end_127
    .catchall {:try_start_114 .. :try_end_127} :catchall_27b

    .line 296
    :try_start_127
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->store()Ljava/security/KeyStore;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    const-string v7, "com.devsync.app.access-recovery.v1"

    .line 301
    .line 302
    invoke-virtual {v6, v7}, Ljava/security/KeyStore;->containsAlias(Ljava/lang/String;)Z

    .line 303
    .line 304
    .line 305
    move-result v7

    .line 306
    const/4 v8, 0x0

    .line 307
    if-nez v7, :cond_188

    .line 308
    .line 309
    if-nez p4, :cond_14d

    .line 310
    .line 311
    new-instance p1, Lorg/json/JSONObject;

    .line 312
    .line 313
    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    .line 314
    .line 315
    .line 316
    const-string p2, "available"

    .line 317
    .line 318
    invoke-virtual {p1, p2, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 327
    .line 328
    .line 329
    goto/16 :goto_271

    .line 330
    .line 331
    :catchall_14a
    move-exception p1

    .line 332
    goto/16 :goto_295

    .line 333
    .line 334
    :cond_14d
    const-string p4, "EC"

    .line 335
    .line 336
    const-string v7, "AndroidKeyStore"

    .line 337
    .line 338
    invoke-static {p4, v7}, Ljava/security/KeyPairGenerator;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyPairGenerator;

    .line 339
    .line 340
    .line 341
    move-result-object p4

    .line 342
    new-instance v7, Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 343
    .line 344
    const-string v9, "com.devsync.app.access-recovery.v1"

    .line 345
    .line 346
    const/16 v10, 0xc

    .line 347
    .line 348
    invoke-direct {v7, v9, v10}, Landroid/security/keystore/KeyGenParameterSpec$Builder;-><init>(Ljava/lang/String;I)V

    .line 349
    .line 350
    .line 351
    new-instance v9, Ljava/security/spec/ECGenParameterSpec;

    .line 352
    .line 353
    const-string v10, "secp256r1"

    .line 354
    .line 355
    invoke-direct {v9, v10}, Ljava/security/spec/ECGenParameterSpec;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v7, v9}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setAlgorithmParameterSpec(Ljava/security/spec/AlgorithmParameterSpec;)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    const-string v9, "SHA-256"

    .line 363
    .line 364
    filled-new-array {v9}, [Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v9

    .line 368
    invoke-virtual {v7, v9}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setDigests([Ljava/lang/String;)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 369
    .line 370
    .line 371
    move-result-object v7

    .line 372
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 373
    .line 374
    .line 375
    move-result-object p1

    .line 376
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v7, p1}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->setAttestationChallenge([B)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    invoke-virtual {p1}, Landroid/security/keystore/KeyGenParameterSpec$Builder;->build()Landroid/security/keystore/KeyGenParameterSpec;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    invoke-virtual {p4, p1}, Ljava/security/KeyPairGenerator;->initialize(Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p4}, Ljava/security/KeyPairGenerator;->generateKeyPair()Ljava/security/KeyPair;

    .line 391
    .line 392
    .line 393
    :cond_188
    const-string p1, "com.devsync.app.access-recovery.v1"

    .line 394
    .line 395
    invoke-virtual {v6, p1, v8}, Ljava/security/KeyStore;->getKey(Ljava/lang/String;[C)Ljava/security/Key;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    check-cast p1, Ljava/security/PrivateKey;

    .line 403
    .line 404
    const-string p4, "EC"

    .line 405
    .line 406
    const-string v7, "AndroidKeyStore"

    .line 407
    .line 408
    invoke-static {p4, v7}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyFactory;

    .line 409
    .line 410
    .line 411
    move-result-object p4

    .line 412
    const-class v7, Landroid/security/keystore/KeyInfo;

    .line 413
    .line 414
    invoke-virtual {p4, p1, v7}, Ljava/security/KeyFactory;->getKeySpec(Ljava/security/Key;Ljava/lang/Class;)Ljava/security/spec/KeySpec;

    .line 415
    .line 416
    .line 417
    move-result-object p4

    .line 418
    check-cast p4, Landroid/security/keystore/KeyInfo;

    .line 419
    .line 420
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 421
    .line 422
    .line 423
    move-result-object v7

    .line 424
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 425
    .line 426
    .line 427
    move-result-object v9

    .line 428
    filled-new-array {v7, v9}, [Ljava/lang/Integer;

    .line 429
    .line 430
    .line 431
    move-result-object v7

    .line 432
    invoke-static {v7}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    invoke-virtual {p4}, Landroid/security/keystore/KeyInfo;->getSecurityLevel()I

    .line 437
    .line 438
    .line 439
    move-result p4

    .line 440
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 441
    .line 442
    .line 443
    move-result-object p4

    .line 444
    invoke-interface {v7, p4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    move-result p4

    .line 448
    if-eqz p4, :cond_28d

    .line 449
    .line 450
    invoke-interface {p1}, Ljava/security/Key;->getEncoded()[B

    .line 451
    .line 452
    .line 453
    move-result-object p4

    .line 454
    if-nez p4, :cond_28d

    .line 455
    .line 456
    const-string p4, "com.devsync.app.access-recovery.v1"

    .line 457
    .line 458
    invoke-virtual {v6, p4}, Ljava/security/KeyStore;->getCertificateChain(Ljava/lang/String;)[Ljava/security/cert/Certificate;

    .line 459
    .line 460
    .line 461
    move-result-object p4

    .line 462
    array-length v6, p4

    .line 463
    if-gt v4, v6, :cond_285

    .line 464
    .line 465
    if-ge v6, v3, :cond_285

    .line 466
    .line 467
    aget-object v3, p4, v2

    .line 468
    .line 469
    invoke-virtual {v3}, Ljava/security/cert/Certificate;->getPublicKey()Ljava/security/PublicKey;

    .line 470
    .line 471
    .line 472
    move-result-object v3

    .line 473
    invoke-interface {v3}, Ljava/security/Key;->getEncoded()[B

    .line 474
    .line 475
    .line 476
    move-result-object v3

    .line 477
    const-string v4, "SHA256withECDSA"

    .line 478
    .line 479
    invoke-static {v4}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    .line 480
    .line 481
    .line 482
    move-result-object v4

    .line 483
    invoke-virtual {v4, p1}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 487
    .line 488
    .line 489
    move-result-object p1

    .line 490
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 491
    .line 492
    .line 493
    invoke-virtual {v4, p1}, Ljava/security/Signature;->update([B)V

    .line 494
    .line 495
    .line 496
    invoke-virtual {v4}, Ljava/security/Signature;->sign()[B

    .line 497
    .line 498
    .line 499
    move-result-object p1

    .line 500
    new-instance v0, Lorg/json/JSONObject;

    .line 501
    .line 502
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 503
    .line 504
    .line 505
    const-string v4, "available"

    .line 506
    .line 507
    invoke-virtual {v0, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    const-string v4, "version"

    .line 512
    .line 513
    invoke-virtual {v0, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    const-string v4, "keyId"

    .line 518
    .line 519
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 520
    .line 521
    .line 522
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v5

    .line 526
    invoke-virtual {v0, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    const-string v4, "publicKey"

    .line 531
    .line 532
    invoke-static {}, Ljava/util/Base64;->getEncoder()Ljava/util/Base64$Encoder;

    .line 533
    .line 534
    .line 535
    move-result-object v5

    .line 536
    invoke-virtual {v5, v3}, Ljava/util/Base64$Encoder;->encodeToString([B)Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    const-string v3, "certificates"

    .line 545
    .line 546
    new-instance v4, Ljava/util/ArrayList;

    .line 547
    .line 548
    array-length v5, p4

    .line 549
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 550
    .line 551
    .line 552
    array-length v5, p4

    .line 553
    :goto_228
    if-ge v2, v5, :cond_23e

    .line 554
    .line 555
    aget-object v6, p4, v2

    .line 556
    .line 557
    invoke-static {}, Ljava/util/Base64;->getEncoder()Ljava/util/Base64$Encoder;

    .line 558
    .line 559
    .line 560
    move-result-object v7

    .line 561
    invoke-virtual {v6}, Ljava/security/cert/Certificate;->getEncoded()[B

    .line 562
    .line 563
    .line 564
    move-result-object v6

    .line 565
    invoke-virtual {v7, v6}, Ljava/util/Base64$Encoder;->encodeToString([B)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v6

    .line 569
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    add-int/lit8 v2, v2, 0x1

    .line 573
    .line 574
    goto :goto_228

    .line 575
    :cond_23e
    new-instance p4, Lorg/json/JSONArray;

    .line 576
    .line 577
    invoke-direct {p4, v4}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v0, v3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 581
    .line 582
    .line 583
    move-result-object p4

    .line 584
    const-string v0, "message"

    .line 585
    .line 586
    invoke-virtual {p4, v0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 587
    .line 588
    .line 589
    move-result-object p2

    .line 590
    const-string p4, "signature"

    .line 591
    .line 592
    invoke-static {}, Ljava/util/Base64;->getEncoder()Ljava/util/Base64$Encoder;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    invoke-virtual {v0, p1}, Ljava/util/Base64$Encoder;->encodeToString([B)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object p1

    .line 600
    invoke-virtual {p2, p4, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 601
    .line 602
    .line 603
    move-result-object p1

    .line 604
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object p1

    .line 608
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 609
    .line 610
    .line 611
    sget-object p2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 612
    .line 613
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 614
    .line 615
    .line 616
    move-result-object p2

    .line 617
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 618
    .line 619
    .line 620
    array-length p2, p2
    :try_end_26c
    .catchall {:try_start_127 .. :try_end_26c} :catchall_14a

    .line 621
    const p4, 0x8000

    .line 622
    .line 623
    .line 624
    if-gt p2, p4, :cond_27d

    .line 625
    .line 626
    :goto_271
    :try_start_271
    invoke-static {p3, v8}, Lkotlin/ResultKt;->closeFinally(Ljava/nio/channels/FileLock;Ljava/lang/Throwable;)V
    :try_end_274
    .catchall {:try_start_271 .. :try_end_274} :catchall_27b

    .line 627
    .line 628
    .line 629
    :try_start_274
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_277
    .catchall {:try_start_274 .. :try_end_277} :catchall_279

    .line 630
    .line 631
    .line 632
    monitor-exit p0

    .line 633
    return-object p1

    .line 634
    :catchall_279
    move-exception p1

    .line 635
    goto :goto_2b9

    .line 636
    :catchall_27b
    move-exception p1

    .line 637
    goto :goto_29b

    .line 638
    :cond_27d
    :try_start_27d
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 639
    .line 640
    const-string p2, "Check failed."

    .line 641
    .line 642
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    throw p1

    .line 646
    :cond_285
    const-string p1, "RECOVERY_ATTESTATION_REQUIRED"

    .line 647
    .line 648
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 649
    .line 650
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    throw p2

    .line 654
    :cond_28d
    const-string p1, "RECOVERY_HARDWARE_REQUIRED"

    .line 655
    .line 656
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 657
    .line 658
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    throw p2
    :try_end_295
    .catchall {:try_start_27d .. :try_end_295} :catchall_14a

    .line 662
    :goto_295
    :try_start_295
    throw p1
    :try_end_296
    .catchall {:try_start_295 .. :try_end_296} :catchall_296

    .line 663
    :catchall_296
    move-exception p2

    .line 664
    :try_start_297
    invoke-static {p3, p1}, Lkotlin/ResultKt;->closeFinally(Ljava/nio/channels/FileLock;Ljava/lang/Throwable;)V

    .line 665
    .line 666
    .line 667
    throw p2
    :try_end_29b
    .catchall {:try_start_297 .. :try_end_29b} :catchall_27b

    .line 668
    :goto_29b
    :try_start_29b
    throw p1
    :try_end_29c
    .catchall {:try_start_29b .. :try_end_29c} :catchall_29c

    .line 669
    :catchall_29c
    move-exception p2

    .line 670
    :try_start_29d
    invoke-static {v1, p1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 671
    .line 672
    .line 673
    throw p2

    .line 674
    :cond_2a1
    const-string p1, "RECOVERY_PROOF_INVALID"

    .line 675
    .line 676
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 677
    .line 678
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    throw p2

    .line 682
    :cond_2a9
    const-string p1, "Failed requirement."

    .line 683
    .line 684
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 685
    .line 686
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    throw p2

    .line 690
    :cond_2b1
    const-string p1, "RECOVERY_SHELL_REQUIRED"

    .line 691
    .line 692
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 693
    .line 694
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 695
    .line 696
    .line 697
    throw p2

    .line 698
    :goto_2b9
    monitor-exit p0
    :try_end_2ba
    .catchall {:try_start_29d .. :try_end_2ba} :catchall_279

    .line 699
    throw p1
.end method

.method public requestOnce(Ljava/lang/Object;Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$1;Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$3;Lcom/xuannguyen/cmtoppo/MainActivityKt$App$4$1;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    .registers 14

    .line 1
    instance-of v0, p6, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->label:I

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
    iput v1, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->label:I

    .line 18
    .line 19
    goto :goto_18

    .line 20
    :cond_13
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p6}, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;-><init>(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)V

    .line 23
    .line 24
    .line 25
    :goto_18
    iget-object p0, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    .line 29
    iget v1, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x3

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v1, :cond_4f

    .line 36
    .line 37
    if-eq v1, v4, :cond_41

    .line 38
    .line 39
    if-eq v1, v3, :cond_39

    .line 40
    .line 41
    if-ne v1, v2, :cond_33

    .line 42
    .line 43
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$6:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object p2, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$5:Ljava/lang/Exception;

    .line 46
    .line 47
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_a1

    .line 51
    .line 52
    :cond_33
    const-string p0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v5

    .line 58
    :cond_39
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$5:Ljava/lang/Exception;

    .line 59
    .line 60
    iget-object p2, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 61
    .line 62
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_88

    .line 66
    :cond_41
    iget-object p5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 67
    .line 68
    iget-object p4, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$3:Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$3;

    .line 69
    .line 70
    iget-object p3, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$2:Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 71
    .line 72
    iget-object p1, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$0:Ljava/lang/Object;

    .line 73
    .line 74
    :try_start_49
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_4c
    .catch Ljava/lang/Exception; {:try_start_49 .. :try_end_4c} :catch_4d

    .line 75
    .line 76
    .line 77
    return-object p1

    .line 78
    :catch_4d
    move-exception p0

    .line 79
    goto :goto_65

    .line 80
    :cond_4f
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :try_start_52
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$0:Ljava/lang/Object;

    .line 84
    .line 85
    iput-object p3, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$2:Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 86
    .line 87
    iput-object p4, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$3:Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$3;

    .line 88
    .line 89
    iput-object p5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 90
    .line 91
    iput v4, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->label:I

    .line 92
    .line 93
    invoke-virtual {p2, p1, v0}, Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$1;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_61
    .catch Ljava/lang/Exception; {:try_start_52 .. :try_end_61} :catch_4d

    .line 97
    .line 98
    if-ne p0, p6, :cond_64

    .line 99
    .line 100
    goto :goto_9c

    .line 101
    :cond_64
    return-object p1

    .line 102
    :goto_65
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_ab

    .line 113
    .line 114
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$0:Ljava/lang/Object;

    .line 115
    .line 116
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$2:Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 117
    .line 118
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$3:Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$3;

    .line 119
    .line 120
    iput-object p5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 121
    .line 122
    iput-object p0, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$5:Ljava/lang/Exception;

    .line 123
    .line 124
    iput v3, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->label:I

    .line 125
    .line 126
    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-ne p1, p6, :cond_84

    .line 131
    .line 132
    goto :goto_9c

    .line 133
    :cond_84
    move-object p2, p1

    .line 134
    move-object p1, p0

    .line 135
    move-object p0, p2

    .line 136
    move-object p2, p5

    .line 137
    :goto_88
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$0:Ljava/lang/Object;

    .line 138
    .line 139
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$2:Lcom/xuannguyen/cmtoppo/UiTextKt$$ExternalSyntheticLambda0;

    .line 140
    .line 141
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$3:Lcom/xuannguyen/cmtoppo/MainViewModel$ensureRoot$2$recovered$3;

    .line 142
    .line 143
    iput-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$4:Lkotlin/jvm/functions/Function2;

    .line 144
    .line 145
    iput-object p1, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$5:Ljava/lang/Exception;

    .line 146
    .line 147
    iput-object p0, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->L$6:Ljava/lang/Object;

    .line 148
    .line 149
    iput v2, v0, Lcom/xuannguyen/cmtoppo/core/RootChannelRecovery$requestOnce$1;->label:I

    .line 150
    .line 151
    invoke-interface {p2, p0, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    if-ne p2, p6, :cond_9d

    .line 156
    .line 157
    :goto_9c
    return-object p6

    .line 158
    :cond_9d
    move-object v6, p1

    .line 159
    move-object p1, p0

    .line 160
    move-object p0, p2

    .line 161
    move-object p2, v6

    .line 162
    :goto_a1
    check-cast p0, Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    if-eqz p0, :cond_aa

    .line 169
    .line 170
    return-object p1

    .line 171
    :cond_aa
    throw p2

    .line 172
    :cond_ab
    throw p0
.end method

.method public requirePreloadUpgradeReady(Ljava/io/File;ZLorg/json/JSONObject;)V
    .registers 6

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 5
    .line 6
    if-eqz p3, :cond_3a

    .line 7
    .line 8
    const-string v0, "schema"

    .line 9
    .line 10
    invoke-virtual {p3, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x2

    .line 15
    if-ne v0, v1, :cond_3a

    .line 16
    .line 17
    const-string v0, "session"

    .line 18
    .line 19
    invoke-virtual {p3, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "4e0ebb8e-e566-488d-a872-2c817b0a3f15"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3a

    .line 30
    .line 31
    const-string v0, "archiveSha256"

    .line 32
    .line 33
    invoke-virtual {p3, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v1, "e615f42634d97715b83920b5339e34b55e7bc0884cbc03a436020bde27da4c25"

    .line 38
    .line 39
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_3a

    .line 44
    .line 45
    if-eqz p2, :cond_34

    .line 46
    .line 47
    const/16 p2, 0xc

    .line 48
    .line 49
    invoke-static {p0, p1, p3, p2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireObserverRefreshReady$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/io/File;Lorg/json/JSONObject;I)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_34
    const-string p0, "Failed requirement."

    .line 54
    .line 55
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_3a
    const-string p0, "identity.wire"

    .line 60
    .line 61
    invoke-static {p1, p0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    sget-object v0, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 66
    .line 67
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {p0, v0}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_52

    .line 76
    .line 77
    const/16 p0, 0x38

    .line 78
    .line 79
    invoke-static {p1, p2, p3, p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireUnstartedJob$default(Ljava/io/File;ZLorg/json/JSONObject;I)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_52
    const-string p0, "Session identity already staged; keep its pinned profile"

    .line 84
    .line 85
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public unstartedReplaceableOrderDraft(Ljava/io/File;)Z
    .registers 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "accessGrantId"

    .line 4
    .line 5
    const-string v2, "PENDING"

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :try_start_9
    new-instance v3, Ljava/io/File;

    .line 11
    .line 12
    const-string v4, "service.json"

    .line 13
    .line 14
    invoke-direct {v3, v0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    sget-object v5, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 22
    .line 23
    filled-new-array {v5}, [Ljava/nio/file/LinkOption;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-static {v4, v5}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 28
    .line 29
    .line 30
    move-result v4
    :try_end_1e
    .catchall {:try_start_9 .. :try_end_1e} :catchall_18c

    .line 31
    const-string v5, "Failed requirement."

    .line 32
    .line 33
    if-eqz v4, :cond_186

    .line 34
    .line 35
    :try_start_22
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 36
    .line 37
    .line 38
    move-result-wide v6

    .line 39
    const-wide/16 v8, 0x1

    .line 40
    .line 41
    cmp-long v4, v8, v6

    .line 42
    .line 43
    if-gtz v4, :cond_186

    .line 44
    .line 45
    const-wide/32 v8, 0x10001

    .line 46
    .line 47
    .line 48
    cmp-long v4, v6, v8

    .line 49
    .line 50
    if-gez v4, :cond_186

    .line 51
    .line 52
    new-instance v4, Lorg/json/JSONObject;

    .line 53
    .line 54
    sget-object v6, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 55
    .line 56
    invoke-static {v3, v6}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-direct {v4, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v3, "runIssued"

    .line 64
    .line 65
    const/4 v6, 0x0

    .line 66
    invoke-virtual {v4, v3, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_180

    .line 71
    .line 72
    const-string v3, "request"

    .line 73
    .line 74
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 75
    .line 76
    .line 77
    move-result-object v3
    :try_end_4d
    .catchall {:try_start_22 .. :try_end_4d} :catchall_18c

    .line 78
    const-string v7, "state"

    .line 79
    .line 80
    const/4 v8, 0x0

    .line 81
    if-eqz v3, :cond_57

    .line 82
    .line 83
    :try_start_52
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3
    :try_end_56
    .catchall {:try_start_52 .. :try_end_56} :catchall_18c

    .line 87
    goto :goto_58

    .line 88
    :cond_57
    move-object v3, v8

    .line 89
    :goto_58
    const-string v9, ""

    .line 90
    .line 91
    if-nez v3, :cond_5d

    .line 92
    .line 93
    move-object v3, v9

    .line 94
    :cond_5d
    :try_start_5d
    const-string v10, "APPROVED"

    .line 95
    .line 96
    filled-new-array {v2, v10}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    invoke-static {v10}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    invoke-interface {v10, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-nez v3, :cond_17a

    .line 109
    .line 110
    const-string v3, "usdtClaim"

    .line 111
    .line 112
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    if-eqz v3, :cond_7a

    .line 117
    .line 118
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    goto :goto_7b

    .line 123
    :cond_7a
    move-object v3, v8

    .line 124
    :goto_7b
    if-nez v3, :cond_7e

    .line 125
    .line 126
    goto :goto_7f

    .line 127
    :cond_7e
    move-object v9, v3

    .line 128
    :goto_7f
    invoke-virtual {v9, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-nez v3, :cond_174

    .line 133
    .line 134
    invoke-virtual {v4, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    const-string v7, "source"

    .line 139
    .line 140
    invoke-virtual {v4, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    const-string v9, "amount"

    .line 145
    .line 146
    const-wide/16 v10, -0x1

    .line 147
    .line 148
    invoke-virtual {v4, v9, v10, v11}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 149
    .line 150
    .line 151
    move-result-wide v9

    .line 152
    const-string v11, "discountReason"

    .line 153
    .line 154
    invoke-virtual {v4, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    const-string v12, "PAYMENT"

    .line 159
    .line 160
    const-string v13, "USDT"

    .line 161
    .line 162
    filled-new-array {v12, v13}, [Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v12

    .line 166
    invoke-static {v12}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 167
    .line 168
    .line 169
    move-result-object v12

    .line 170
    invoke-interface {v12, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v7
    :try_end_ad
    .catchall {:try_start_5d .. :try_end_ad} :catchall_18c

    .line 174
    const-string v12, "EXPIRED"

    .line 175
    .line 176
    const/4 v13, 0x1

    .line 177
    if-eqz v7, :cond_d5

    .line 178
    .line 179
    :try_start_b2
    filled-new-array {v2, v12}, [Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-static {v7}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    invoke-interface {v7, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v7

    .line 191
    if-eqz v7, :cond_d5

    .line 192
    .line 193
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 194
    .line 195
    .line 196
    move-result v7

    .line 197
    if-nez v7, :cond_d3

    .line 198
    .line 199
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    if-eqz v1, :cond_d5

    .line 211
    .line 212
    :cond_d3
    move v1, v13

    .line 213
    goto :goto_d6

    .line 214
    :cond_d5
    move v1, v6

    .line 215
    :goto_d6
    const-wide/16 v14, 0x0

    .line 216
    .line 217
    cmp-long v4, v9, v14

    .line 218
    .line 219
    if-nez v4, :cond_f6

    .line 220
    .line 221
    const-string v4, "prior_activation_free"

    .line 222
    .line 223
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_f6

    .line 228
    .line 229
    const-string v4, "ACTIVE"

    .line 230
    .line 231
    filled-new-array {v2, v4, v12}, [Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_f6

    .line 244
    .line 245
    move v2, v13

    .line 246
    goto :goto_f7

    .line 247
    :cond_f6
    move v2, v6

    .line 248
    :goto_f7
    if-nez v1, :cond_102

    .line 249
    .line 250
    if-eqz v2, :cond_fc

    .line 251
    .line 252
    goto :goto_102

    .line 253
    :cond_fc
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 254
    .line 255
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    throw v0

    .line 259
    :cond_102
    :goto_102
    const-string v1, "wipe.authorized"

    .line 260
    .line 261
    const-string v3, "reboot.pending"

    .line 262
    .line 263
    const-string v4, "preload-upgrade.json"

    .line 264
    .line 265
    filled-new-array {v1, v3, v4}, [Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    if-eqz v3, :cond_117

    .line 278
    .line 279
    goto :goto_143

    .line 280
    :cond_117
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    :goto_11b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 285
    .line 286
    .line 287
    move-result v3

    .line 288
    if-eqz v3, :cond_143

    .line 289
    .line 290
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    check-cast v3, Ljava/lang/String;

    .line 295
    .line 296
    new-instance v4, Ljava/io/File;

    .line 297
    .line 298
    invoke-direct {v4, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v4}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    sget-object v4, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 306
    .line 307
    filled-new-array {v4}, [Ljava/nio/file/LinkOption;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    invoke-static {v3, v4}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    if-eqz v3, :cond_13d

    .line 316
    .line 317
    goto :goto_11b

    .line 318
    :cond_13d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 319
    .line 320
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    throw v0

    .line 324
    :cond_143
    :goto_143
    const/16 v1, 0x3c

    .line 325
    .line 326
    if-eqz v2, :cond_151

    .line 327
    .line 328
    const/4 v2, 0x6

    .line 329
    move-object/from16 v3, p0

    .line 330
    .line 331
    invoke-static {v3, v0, v8, v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireObserverRefreshReady$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/io/File;Lorg/json/JSONObject;I)V

    .line 332
    .line 333
    .line 334
    invoke-static {v0, v13, v8, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireUnstartedJob$default(Ljava/io/File;ZLorg/json/JSONObject;I)V

    .line 335
    .line 336
    .line 337
    goto :goto_16b

    .line 338
    :cond_151
    new-instance v2, Ljava/io/File;

    .line 339
    .line 340
    const-string v3, "root.requested"

    .line 341
    .line 342
    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    sget-object v3, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 350
    .line 351
    filled-new-array {v3}, [Ljava/nio/file/LinkOption;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-static {v2, v3}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 356
    .line 357
    .line 358
    move-result v2

    .line 359
    if-eqz v2, :cond_16e

    .line 360
    .line 361
    invoke-static {v0, v6, v8, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireUnstartedJob$default(Ljava/io/File;ZLorg/json/JSONObject;I)V

    .line 362
    .line 363
    .line 364
    :goto_16b
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 365
    .line 366
    goto :goto_191

    .line 367
    :cond_16e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 368
    .line 369
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    throw v0

    .line 373
    :cond_174
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 374
    .line 375
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    throw v0

    .line 379
    :cond_17a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 380
    .line 381
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    throw v0

    .line 385
    :cond_180
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 386
    .line 387
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    throw v0

    .line 391
    :cond_186
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 392
    .line 393
    invoke-direct {v0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    throw v0
    :try_end_18c
    .catchall {:try_start_b2 .. :try_end_18c} :catchall_18c

    .line 397
    :catchall_18c
    move-exception v0

    .line 398
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    :goto_191
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 403
    .line 404
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 405
    .line 406
    if-eqz v2, :cond_198

    .line 407
    .line 408
    move-object v0, v1

    .line 409
    :cond_198
    check-cast v0, Ljava/lang/Boolean;

    .line 410
    .line 411
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 412
    .line 413
    .line 414
    move-result v0

    .line 415
    return v0
.end method

.method public withWritableShellBridge(Ljava/lang/String;Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$17$1;Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda4;Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda31;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 24

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    instance-of v2, v1, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;

    .line 6
    .line 7
    if-eqz v2, :cond_17

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->label:I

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
    iput v3, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->label:I

    .line 22
    .line 23
    goto :goto_1e

    .line 24
    :cond_17
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;

    .line 25
    .line 26
    move-object/from16 v3, p0

    .line 27
    .line 28
    invoke-direct {v2, v3, v1}, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;-><init>(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    :goto_1e
    iget-object v1, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 34
    .line 35
    iget v4, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->label:I

    .line 36
    .line 37
    const/4 v5, 0x4

    .line 38
    const/4 v6, 0x3

    .line 39
    const/4 v7, 0x2

    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v9, 0x1

    .line 42
    const/4 v10, 0x0

    .line 43
    if-eqz v4, :cond_74

    .line 44
    .line 45
    if-eq v4, v9, :cond_61

    .line 46
    .line 47
    if-eq v4, v7, :cond_50

    .line 48
    .line 49
    if-eq v4, v6, :cond_45

    .line 50
    .line 51
    if-ne v4, v5, :cond_3f

    .line 52
    .line 53
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$4:Lkotlin/jvm/functions/Function1;

    .line 54
    .line 55
    iget-object v3, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$3:Lkotlin/jvm/functions/Function2;

    .line 56
    .line 57
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$0:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_1b8

    .line 63
    .line 64
    :cond_3f
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-object v10

    .line 70
    :cond_45
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$4:Lkotlin/jvm/functions/Function1;

    .line 71
    .line 72
    iget-object v3, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$3:Lkotlin/jvm/functions/Function2;

    .line 73
    .line 74
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$0:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_18a

    .line 80
    .line 81
    :cond_50
    iget-boolean v0, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->Z$0:Z

    .line 82
    .line 83
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$4:Lkotlin/jvm/functions/Function1;

    .line 84
    .line 85
    iget-object v7, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$3:Lkotlin/jvm/functions/Function2;

    .line 86
    .line 87
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 88
    .line 89
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$1:Lkotlin/jvm/functions/Function1;

    .line 90
    .line 91
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$0:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_10e

    .line 97
    .line 98
    :cond_61
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$4:Lkotlin/jvm/functions/Function1;

    .line 99
    .line 100
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$3:Lkotlin/jvm/functions/Function2;

    .line 101
    .line 102
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 103
    .line 104
    iget-object v12, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$1:Lkotlin/jvm/functions/Function1;

    .line 105
    .line 106
    iget-object v13, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$0:Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    move-object/from16 v16, v1

    .line 112
    .line 113
    move-object v1, v0

    .line 114
    move-object/from16 v0, v16

    .line 115
    .line 116
    goto :goto_9f

    .line 117
    :cond_74
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    move-object/from16 v1, p1

    .line 121
    .line 122
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$0:Ljava/lang/String;

    .line 123
    .line 124
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$1:Lkotlin/jvm/functions/Function1;

    .line 125
    .line 126
    move-object/from16 v4, p3

    .line 127
    .line 128
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 129
    .line 130
    move-object/from16 v11, p4

    .line 131
    .line 132
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$3:Lkotlin/jvm/functions/Function2;

    .line 133
    .line 134
    move-object/from16 v12, p5

    .line 135
    .line 136
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$4:Lkotlin/jvm/functions/Function1;

    .line 137
    .line 138
    iput v9, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->label:I

    .line 139
    .line 140
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/MainViewModel$bridge$17$1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    if-ne v13, v3, :cond_93

    .line 145
    .line 146
    goto/16 :goto_1b2

    .line 147
    .line 148
    :cond_93
    move-object/from16 v16, v12

    .line 149
    .line 150
    move-object v12, v0

    .line 151
    move-object v0, v13

    .line 152
    move-object v13, v1

    .line 153
    move-object/from16 v1, v16

    .line 154
    .line 155
    move-object/from16 v16, v11

    .line 156
    .line 157
    move-object v11, v4

    .line 158
    move-object/from16 v4, v16

    .line 159
    .line 160
    :goto_9f
    move-object v14, v0

    .line 161
    check-cast v14, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 162
    .line 163
    :try_start_a2
    new-instance v0, Lorg/json/JSONObject;

    .line 164
    .line 165
    invoke-interface {v14}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->identity()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v15

    .line 169
    invoke-direct {v0, v15}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const-string v15, "readOnlyObserver"

    .line 173
    .line 174
    invoke-virtual {v0, v15, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 175
    .line 176
    .line 177
    move-result v15

    .line 178
    if-nez v15, :cond_d0

    .line 179
    .line 180
    const-string v15, "observe-worker"

    .line 181
    .line 182
    const-string v9, "boot-check"

    .line 183
    .line 184
    filled-new-array {v15, v9}, [Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v9

    .line 188
    invoke-static {v9}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 189
    .line 190
    .line 191
    move-result-object v9

    .line 192
    const-string v15, "deployedPhase"

    .line 193
    .line 194
    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-interface {v9, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_cc

    .line 203
    .line 204
    goto :goto_d0

    .line 205
    :cond_cc
    move v0, v8

    .line 206
    goto :goto_d1

    .line 207
    :catchall_ce
    move-exception v0

    .line 208
    goto :goto_d6

    .line 209
    :cond_d0
    :goto_d0
    const/4 v0, 0x1

    .line 210
    :goto_d1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 211
    .line 212
    .line 213
    move-result-object v0
    :try_end_d5
    .catchall {:try_start_a2 .. :try_end_d5} :catchall_ce

    .line 214
    goto :goto_da

    .line 215
    :goto_d6
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    :goto_da
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 220
    .line 221
    instance-of v15, v0, Lkotlin/Result$Failure;

    .line 222
    .line 223
    if-eqz v15, :cond_e1

    .line 224
    .line 225
    move-object v0, v9

    .line 226
    :cond_e1
    check-cast v0, Ljava/lang/Boolean;

    .line 227
    .line 228
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    if-eqz v9, :cond_114

    .line 233
    .line 234
    :try_start_e9
    invoke-interface {v14}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->destroy()V
    :try_end_ec
    .catchall {:try_start_e9 .. :try_end_ec} :catchall_ed

    .line 235
    .line 236
    .line 237
    goto :goto_f1

    .line 238
    :catchall_ed
    move-exception v0

    .line 239
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 240
    .line 241
    .line 242
    :goto_f1
    invoke-interface {v11}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    iput-object v13, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$0:Ljava/lang/String;

    .line 246
    .line 247
    iput-object v12, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$1:Lkotlin/jvm/functions/Function1;

    .line 248
    .line 249
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 250
    .line 251
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$3:Lkotlin/jvm/functions/Function2;

    .line 252
    .line 253
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$4:Lkotlin/jvm/functions/Function1;

    .line 254
    .line 255
    iput-boolean v9, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->Z$0:Z

    .line 256
    .line 257
    iput v7, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->label:I

    .line 258
    .line 259
    invoke-interface {v12, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    if-ne v0, v3, :cond_10a

    .line 264
    .line 265
    goto/16 :goto_1b2

    .line 266
    .line 267
    :cond_10a
    move-object v7, v4

    .line 268
    move-object v4, v1

    .line 269
    move-object v1, v0

    .line 270
    move v0, v9

    .line 271
    :goto_10e
    move-object v14, v1

    .line 272
    check-cast v14, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 273
    .line 274
    move v9, v0

    .line 275
    move-object v1, v4

    .line 276
    move-object v4, v7

    .line 277
    :cond_114
    :try_start_114
    invoke-interface {v4, v14, v13}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_117
    .catch Ljava/lang/Exception; {:try_start_114 .. :try_end_117} :catch_120

    .line 278
    .line 279
    .line 280
    :try_start_117
    invoke-interface {v1, v14}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0
    :try_end_11b
    .catch Ljava/lang/Exception; {:try_start_117 .. :try_end_11b} :catch_11d

    .line 284
    goto/16 :goto_1c1

    .line 285
    .line 286
    :catch_11d
    move-exception v0

    .line 287
    const/4 v7, 0x1

    .line 288
    goto :goto_122

    .line 289
    :catch_120
    move-exception v0

    .line 290
    move v7, v8

    .line 291
    :goto_122
    instance-of v15, v0, Ljava/util/concurrent/CancellationException;

    .line 292
    .line 293
    if-nez v15, :cond_1c3

    .line 294
    .line 295
    new-instance v15, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;

    .line 296
    .line 297
    const/16 v5, 0x8

    .line 298
    .line 299
    invoke-direct {v15, v5}, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;-><init>(B)V

    .line 300
    .line 301
    .line 302
    invoke-static {v0, v15}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    invoke-interface {v5}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    :goto_135
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 311
    .line 312
    .line 313
    move-result v15

    .line 314
    if-eqz v15, :cond_194

    .line 315
    .line 316
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v15

    .line 320
    check-cast v15, Ljava/lang/Throwable;

    .line 321
    .line 322
    invoke-virtual {v15}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v15

    .line 326
    if-nez v15, :cond_149

    .line 327
    .line 328
    const-string v15, ""

    .line 329
    .line 330
    :cond_149
    const-string v6, "CMT_WORKER_OBSERVER_READ_ONLY"

    .line 331
    .line 332
    invoke-static {v15, v6, v8}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 333
    .line 334
    .line 335
    move-result v6

    .line 336
    if-nez v6, :cond_164

    .line 337
    .line 338
    const-string v6, "CMT_BOOT_CHECK_READ_ONLY"

    .line 339
    .line 340
    invoke-static {v15, v6, v8}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 341
    .line 342
    .line 343
    move-result v6

    .line 344
    if-nez v6, :cond_164

    .line 345
    .line 346
    const-string v6, "CMT_BOOT_DIAGNOSTIC_READ_ONLY"

    .line 347
    .line 348
    invoke-static {v15, v6, v8}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 349
    .line 350
    .line 351
    move-result v6

    .line 352
    if-eqz v6, :cond_162

    .line 353
    .line 354
    goto :goto_164

    .line 355
    :cond_162
    const/4 v6, 0x3

    .line 356
    goto :goto_135

    .line 357
    :cond_164
    :goto_164
    :try_start_164
    invoke-interface {v14}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->destroy()V
    :try_end_167
    .catchall {:try_start_164 .. :try_end_167} :catchall_168

    .line 358
    .line 359
    .line 360
    goto :goto_16c

    .line 361
    :catchall_168
    move-exception v0

    .line 362
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 363
    .line 364
    .line 365
    :goto_16c
    invoke-interface {v11}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    iput-object v13, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$0:Ljava/lang/String;

    .line 369
    .line 370
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$1:Lkotlin/jvm/functions/Function1;

    .line 371
    .line 372
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 373
    .line 374
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$3:Lkotlin/jvm/functions/Function2;

    .line 375
    .line 376
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$4:Lkotlin/jvm/functions/Function1;

    .line 377
    .line 378
    iput-boolean v9, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->Z$0:Z

    .line 379
    .line 380
    const/4 v5, 0x3

    .line 381
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->label:I

    .line 382
    .line 383
    invoke-interface {v12, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    if-ne v0, v3, :cond_185

    .line 388
    .line 389
    goto :goto_1b2

    .line 390
    :cond_185
    move-object v2, v1

    .line 391
    move-object v1, v0

    .line 392
    move-object v0, v2

    .line 393
    move-object v3, v4

    .line 394
    move-object v2, v13

    .line 395
    :goto_18a
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 396
    .line 397
    invoke-interface {v3, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    goto :goto_1c1

    .line 405
    :cond_194
    if-nez v7, :cond_1c2

    .line 406
    .line 407
    instance-of v5, v0, Landroid/os/DeadObjectException;

    .line 408
    .line 409
    if-eqz v5, :cond_1c2

    .line 410
    .line 411
    invoke-interface {v11}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    iput-object v13, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$0:Ljava/lang/String;

    .line 415
    .line 416
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$1:Lkotlin/jvm/functions/Function1;

    .line 417
    .line 418
    iput-object v10, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$2:Lkotlin/jvm/functions/Function0;

    .line 419
    .line 420
    iput-object v4, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$3:Lkotlin/jvm/functions/Function2;

    .line 421
    .line 422
    iput-object v1, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->L$4:Lkotlin/jvm/functions/Function1;

    .line 423
    .line 424
    iput-boolean v9, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->Z$0:Z

    .line 425
    .line 426
    const/4 v5, 0x4

    .line 427
    iput v5, v2, Lcom/xuannguyen/cmtoppo/core/KeepCompletion$withWritableShellBridge$1;->label:I

    .line 428
    .line 429
    invoke-interface {v12, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    if-ne v0, v3, :cond_1b3

    .line 434
    .line 435
    :goto_1b2
    return-object v3

    .line 436
    :cond_1b3
    move-object v2, v1

    .line 437
    move-object v1, v0

    .line 438
    move-object v0, v2

    .line 439
    move-object v3, v4

    .line 440
    move-object v2, v13

    .line 441
    :goto_1b8
    check-cast v1, Lcom/xuannguyen/cmtoppo/core/IShellBridge;

    .line 442
    .line 443
    invoke-interface {v3, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    :goto_1c1
    return-object v0

    .line 451
    :cond_1c2
    throw v0

    .line 452
    :cond_1c3
    throw v0
.end method
