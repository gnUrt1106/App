###### Class com.xuannguyen.cmtoppo.core.KeepUsersMain (com.xuannguyen.cmtoppo.core.KeepUsersMain)
.class public final Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final $stable:I

.field private static final HEX64:Lkotlin/text/Regex;

.field public static final INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

.field public static final LAUNCHER_CLASS:Ljava/lang/String; = "com.xuannguyen.cmtoppo.MainActivity"

.field private static final PACKAGE:Ljava/lang/String; = "com.devsync.app"


# direct methods
.method public static synthetic $r8$lambda$PlTF--lzdEzcPWCBRHiTSKlqxzI(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Z)Lkotlin/Unit;
    .registers 3

    .line 1
    invoke-static {p0, p2, p1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->main$lambda$78(Ljava/io/File;ZLcom/xuannguyen/cmtoppo/core/RomProfile;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic $r8$lambda$W14xsdFneYq8VJqMUUFOPEYxNaY(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lkotlin/Unit;
    .registers 2

    .line 1
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->main$lambda$76(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic $r8$lambda$eHbq21MT8QAcjYKQAeTzr2yTKQ8(Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .registers 1

    .line 1
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->main$lambda$84(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic $r8$lambda$oxn3DNVHyUKQK1NjwbNJmZdxtLE(Ljava/lang/String;)Z
    .registers 1

    .line 1
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->main$lambda$79(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic $r8$lambda$tyPFpZ0l_xDAVEqbpHGJT3adMvE(Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .registers 1

    .line 1
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->observe$lambda$72(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic $r8$lambda$uEdB3lMKwyEqCndD2hY7R8z15eE(Ljava/lang/Process;)Ljava/lang/String;
    .registers 1

    .line 1
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$lambda$4(Ljava/lang/Process;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 7
    .line 8
    new-instance v0, Lkotlin/text/Regex;

    .line 9
    .line 10
    const-string v1, "[a-f0-9]{64}"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->HEX64:Lkotlin/text/Regex;

    .line 16
    .line 17
    const/16 v0, 0x8

    .line 18
    .line 19
    sput v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->$stable:I

    .line 20
    .line 21
    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;
    .registers 10

    .line 1
    const-string v0, "schema"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(ILjava/lang/String;)Lorg/json/JSONObject;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "session"

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "profileSha256"

    .line 19
    .line 20
    iget-object v2, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "contractSha256"

    .line 27
    .line 28
    iget-object p2, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    const/4 v5, 0x4

    .line 35
    const/4 v6, 0x0

    .line 36
    const-string v2, "session.sha"

    .line 37
    .line 38
    const-wide/16 v3, 0x0

    .line 39
    .line 40
    move-object v0, p0

    .line 41
    move-object v1, p1

    .line 42
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const-string p1, "planSha256"

    .line 55
    .line 56
    invoke-virtual {p2, p1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string v2, "users.apk.sha"

    .line 61
    .line 62
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const-string p2, "probeApkSha256"

    .line 75
    .line 76
    invoke-virtual {p0, p2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

.method private static final command$lambda$4(Ljava/lang/Process;)Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x10001

    .line 6
    .line 7
    .line 8
    :try_start_7
    invoke-virtual {p0, v0}, Ljava/io/InputStream;->readNBytes(I)[B

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    new-instance v2, Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {v2, v0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_15
    .catchall {:try_start_7 .. :try_end_15} :catchall_1a

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p0, v0}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    return-object v2

    .line 27
    :catchall_1a
    move-exception v0

    .line 28
    :try_start_1b
    throw v0
    :try_end_1c
    .catchall {:try_start_1b .. :try_end_1c} :catchall_1c

    .line 29
    :catchall_1c
    move-exception v1

    .line 30
    invoke-static {p0, v0}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    throw v1
.end method

.method private final hideOwnedLauncher(Ljava/io/File;I)V
    .registers 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v9, 0x1

    .line 9
    invoke-static {v0, v8, v9, v8}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->ownedLauncherComponent$app$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/String;ILjava/lang/Object;)Landroid/content/ComponentName;

    .line 10
    .line 11
    .line 12
    move-result-object v10

    .line 13
    const-string v2, "android.app.AppGlobals"

    .line 14
    .line 15
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "getPackageManager"

    .line 20
    .line 21
    invoke-virtual {v2, v3, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2, v8, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v11

    .line 29
    const-string v2, "android.content.pm.IPackageManager"

    .line 30
    .line 31
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-class v3, Landroid/content/ComponentName;

    .line 36
    .line 37
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 38
    .line 39
    filled-new-array {v3, v4}, [Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const-string v4, "getComponentEnabledSetting"

    .line 44
    .line 45
    invoke-virtual {v2, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 46
    .line 47
    .line 48
    move-result-object v12

    .line 49
    const-string v2, "users."

    .line 50
    .line 51
    const-string v3, ".launcher.json"

    .line 52
    .line 53
    invoke-static {v2, v7, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    new-instance v3, Ljava/io/File;

    .line 58
    .line 59
    invoke-direct {v3, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    filled-new-array {v10, v4}, [Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v12, v11, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    move-object v13, v4

    .line 78
    check-cast v13, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result v14

    .line 84
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    const-string v15, "INTENT"

    .line 89
    .line 90
    const-string v4, "after"

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    const-string v6, "before"

    .line 94
    .line 95
    const-string v8, "userId"

    .line 96
    .line 97
    const-string v16, "CMT_USERS_LAUNCHER_STATE_CHANGED"

    .line 98
    .line 99
    move/from16 v17, v3

    .line 100
    .line 101
    const-string v3, "state"

    .line 102
    .line 103
    if-nez v17, :cond_8b

    .line 104
    .line 105
    if-nez v14, :cond_87

    .line 106
    .line 107
    new-instance v9, Lorg/json/JSONObject;

    .line 108
    .line 109
    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v9, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    invoke-virtual {v9, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    const/4 v5, 0x2

    .line 121
    invoke-virtual {v9, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    invoke-virtual {v9, v3, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-direct {v0, v1, v2, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 133
    .line 134
    .line 135
    goto :goto_8b

    .line 136
    :cond_87
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_8b
    :goto_8b
    new-instance v9, Lorg/json/JSONObject;

    .line 141
    .line 142
    const/4 v5, 0x4

    .line 143
    move-object/from16 v19, v6

    .line 144
    .line 145
    const/4 v6, 0x0

    .line 146
    move-object/from16 v21, v3

    .line 147
    .line 148
    move-object/from16 v20, v4

    .line 149
    .line 150
    const-wide/16 v3, 0x0

    .line 151
    .line 152
    move-object/from16 v18, v19

    .line 153
    .line 154
    move-object/from16 v19, v11

    .line 155
    .line 156
    move-object/from16 v11, v18

    .line 157
    .line 158
    move/from16 v22, v14

    .line 159
    .line 160
    move-object/from16 v14, v20

    .line 161
    .line 162
    const/16 v18, 0x0

    .line 163
    .line 164
    move-object/from16 v20, v12

    .line 165
    .line 166
    move-object/from16 v12, v21

    .line 167
    .line 168
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-direct {v9, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->hashes:Ljava/util/List;

    .line 176
    .line 177
    const/16 v3, 0x3e3

    .line 178
    .line 179
    if-gt v3, v7, :cond_147

    .line 180
    .line 181
    const/16 v3, 0x3e8

    .line 182
    .line 183
    if-ge v7, v3, :cond_147

    .line 184
    .line 185
    invoke-virtual {v9, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-ne v3, v7, :cond_147

    .line 190
    .line 191
    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    if-nez v3, :cond_147

    .line 196
    .line 197
    invoke-virtual {v9, v14}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    const/4 v5, 0x2

    .line 202
    if-ne v3, v5, :cond_147

    .line 203
    .line 204
    const-string v3, "COMMITTED"

    .line 205
    .line 206
    filled-new-array {v15, v3}, [Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    invoke-virtual {v9, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v6

    .line 218
    invoke-interface {v4, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    if-eqz v4, :cond_147

    .line 223
    .line 224
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    filled-new-array {v4, v6}, [Ljava/lang/Integer;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-interface {v4, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    if-eqz v4, :cond_143

    .line 245
    .line 246
    if-nez v22, :cond_10e

    .line 247
    .line 248
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    const/4 v5, 0x0

    .line 253
    const/4 v6, 0x1

    .line 254
    invoke-static {v0, v5, v6, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->ownedLauncherTarget$app$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    const-string v6, "/system/bin/pm"

    .line 259
    .line 260
    const-string v8, "disable"

    .line 261
    .line 262
    const-string v11, "--user"

    .line 263
    .line 264
    filled-new-array {v6, v8, v11, v4, v5}, [Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    invoke-virtual {v0, v4}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$app([Ljava/lang/String;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    :cond_10e
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    filled-new-array {v10, v4}, [Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    move-object/from16 v5, v19

    .line 280
    .line 281
    move-object/from16 v6, v20

    .line 282
    .line 283
    invoke-virtual {v6, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    check-cast v4, Ljava/lang/Integer;

    .line 291
    .line 292
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 293
    .line 294
    .line 295
    move-result v4

    .line 296
    const/4 v5, 0x2

    .line 297
    if-ne v4, v5, :cond_13f

    .line 298
    .line 299
    invoke-virtual {v9, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    if-nez v4, :cond_13e

    .line 308
    .line 309
    invoke-virtual {v9, v12, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 314
    .line 315
    .line 316
    invoke-direct {v0, v1, v2, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 317
    .line 318
    .line 319
    :cond_13e
    return-void

    .line 320
    :cond_13f
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :cond_143
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    return-void

    .line 328
    :cond_147
    const-string v0, "CMT_USERS_LAUNCHER_OUTCOME_UNKNOWN"

    .line 329
    .line 330
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    return-void
.end method

.method public static final main([Ljava/lang/String;)V
    .registers 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "users"

    .line 4
    .line 5
    const-string v2, "postboot-check"

    .line 6
    .line 7
    const-string v3, "observe-preservation"

    .line 8
    .line 9
    const-string v4, "prepare-refresh"

    .line 10
    .line 11
    const-string v5, "prepare-preservation"

    .line 12
    .line 13
    const-string v6, "CMT_USERS_SYSTEM_SPACE_DIAGNOSTIC "

    .line 14
    .line 15
    const-string v7, "/data/(user/0|data)/"

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const/4 v9, 0x0

    .line 21
    const/4 v10, 0x0

    .line 22
    :try_start_15
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    const/16 v12, 0x7d0

    .line 27
    .line 28
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v12

    .line 32
    filled-new-array {v11, v12}, [Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v11

    .line 36
    invoke-static {v11}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v11

    .line 40
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 41
    .line 42
    .line 43
    move-result v12

    .line 44
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v12

    .line 48
    invoke-interface {v11, v12}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v11
    :try_end_33
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_33} :catch_8f

    .line 52
    const-string v12, "Check failed."

    .line 53
    .line 54
    if-eqz v11, :cond_512

    .line 55
    .line 56
    :try_start_37
    array-length v11, v1
    :try_end_38
    .catch Ljava/lang/Exception; {:try_start_37 .. :try_end_38} :catch_8f

    .line 57
    const-string v13, "prepare"

    .line 58
    .line 59
    const/4 v14, 0x3

    .line 60
    const-string v15, "Failed requirement."

    .line 61
    .line 62
    move/from16 v16, v9

    .line 63
    .line 64
    const-string v9, "observe"

    .line 65
    .line 66
    const/16 v17, 0x1

    .line 67
    .line 68
    const/4 v8, 0x2

    .line 69
    if-ne v11, v14, :cond_a0

    .line 70
    .line 71
    :try_start_46
    aget-object v11, v1, v16

    .line 72
    .line 73
    const-string v14, "probe"

    .line 74
    .line 75
    invoke-static {v11, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v11

    .line 79
    if-eqz v11, :cond_a0

    .line 80
    .line 81
    filled-new-array {v13, v9}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    aget-object v2, v1, v17

    .line 90
    .line 91
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_9a

    .line 96
    .line 97
    aget-object v0, v1, v8

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    const/16 v2, 0x2ee0

    .line 104
    .line 105
    if-ge v0, v2, :cond_9a

    .line 106
    .line 107
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 108
    .line 109
    aget-object v2, v1, v17

    .line 110
    .line 111
    new-instance v6, Lorg/json/JSONObject;

    .line 112
    .line 113
    invoke-static {}, Ljava/util/Base64;->getDecoder()Ljava/util/Base64$Decoder;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    aget-object v9, v1, v8

    .line 118
    .line 119
    invoke-virtual {v7, v9}, Ljava/util/Base64$Decoder;->decode(Ljava/lang/String;)[B

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    new-instance v9, Ljava/lang/String;

    .line 127
    .line 128
    sget-object v11, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 129
    .line 130
    invoke-direct {v9, v7, v11}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 131
    .line 132
    .line 133
    invoke-direct {v6, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-direct {v0, v2, v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->probe(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-static {v0, v2, v10, v8, v10}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/Object;Ljava/io/FileDescriptor;ILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :catch_8f
    move-exception v0

    .line 145
    move-object/from16 v19, v3

    .line 146
    .line 147
    move-object/from16 v20, v4

    .line 148
    .line 149
    move-object/from16 v21, v5

    .line 150
    .line 151
    move-object v1, v10

    .line 152
    :goto_97
    move-object v2, v1

    .line 153
    goto/16 :goto_51f

    .line 154
    .line 155
    :cond_9a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 156
    .line 157
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v0

    .line 161
    :cond_a0
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 162
    .line 163
    .line 164
    move-result v11

    .line 165
    if-nez v11, :cond_505

    .line 166
    .line 167
    const-string v11, "inventory"

    .line 168
    .line 169
    filled-new-array {v11}, [Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v11

    .line 173
    invoke-static {v1, v11}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v11

    .line 177
    if-eqz v11, :cond_bd

    .line 178
    .line 179
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 180
    .line 181
    const/4 v2, 0x3

    .line 182
    invoke-static {v2, v10}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$default(ILjava/lang/String;)Lorg/json/JSONObject;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-static {v0, v2, v10, v8, v10}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/Object;Ljava/io/FileDescriptor;ILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_bd
    array-length v11, v1

    .line 191
    move/from16 v14, v17

    .line 192
    .line 193
    if-ne v11, v14, :cond_c5

    .line 194
    .line 195
    aget-object v11, v1, v16

    .line 196
    .line 197
    goto :goto_c6

    .line 198
    :cond_c5
    move-object v11, v10

    .line 199
    :goto_c6
    const-string v14, "n6-system-space-diagnostics"

    .line 200
    .line 201
    invoke-static {v11, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v14
    :try_end_cc
    .catch Ljava/lang/Exception; {:try_start_46 .. :try_end_cc} :catch_8f

    .line 205
    const-string v10, "x9pro-dormant-space-diagnostics"

    .line 206
    .line 207
    if-nez v14, :cond_d6

    .line 208
    .line 209
    :try_start_d0
    invoke-static {v11, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v14

    .line 213
    if-eqz v14, :cond_de

    .line 214
    .line 215
    :cond_d6
    move-object/from16 v19, v3

    .line 216
    .line 217
    move-object/from16 v20, v4

    .line 218
    .line 219
    move-object/from16 v21, v5

    .line 220
    .line 221
    goto/16 :goto_4e3

    .line 222
    .line 223
    :cond_de
    array-length v10, v1

    .line 224
    if-ne v10, v8, :cond_4d7

    .line 225
    .line 226
    const-string v18, "inspect"

    .line 227
    .line 228
    const-string v19, "prepare"

    .line 229
    .line 230
    const-string v20, "verify"

    .line 231
    .line 232
    const-string v21, "verify-art"

    .line 233
    .line 234
    const-string v22, "postboot-check"

    .line 235
    .line 236
    const-string v23, "observe"

    .line 237
    .line 238
    const-string v24, "prepare-preservation"

    .line 239
    .line 240
    const-string v25, "observe-preservation"

    .line 241
    .line 242
    const-string v26, "prepare-refresh"

    .line 243
    .line 244
    filled-new-array/range {v18 .. v26}, [Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v10

    .line 248
    invoke-static {v10}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 249
    .line 250
    .line 251
    move-result-object v10

    .line 252
    aget-object v11, v1, v16

    .line 253
    .line 254
    invoke-interface {v10, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v10

    .line 258
    if-eqz v10, :cond_4d7

    .line 259
    .line 260
    new-instance v10, Ljava/io/File;

    .line 261
    .line 262
    const/16 v17, 0x1

    .line 263
    .line 264
    aget-object v11, v1, v17

    .line 265
    .line 266
    invoke-direct {v10, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v10}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 270
    .line 271
    .line 272
    move-result-object v10

    .line 273
    invoke-virtual {v10}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v11

    .line 277
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    const-string v14, "com.devsync.app"
    :try_end_119
    .catch Ljava/lang/Exception; {:try_start_d0 .. :try_end_119} :catch_1e2

    .line 281
    .line 282
    :try_start_119
    invoke-static {v14}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v14

    .line 286
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_120
    .catch Ljava/lang/Exception; {:try_start_119 .. :try_end_120} :catch_4c4

    .line 287
    .line 288
    .line 289
    :try_start_120
    new-instance v8, Ljava/lang/StringBuilder;

    .line 290
    .line 291
    invoke-direct {v8, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v8, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    const-string v7, "/no_backup/jobs/[a-f0-9-]{36}"

    .line 298
    .line 299
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v7
    :try_end_131
    .catch Ljava/lang/Exception; {:try_start_120 .. :try_end_131} :catch_1e2

    .line 306
    :try_start_131
    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 307
    .line 308
    .line 309
    move-result-object v7

    .line 310
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v7, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->matches()Z

    .line 318
    .line 319
    .line 320
    move-result v7
    :try_end_140
    .catch Ljava/lang/Exception; {:try_start_131 .. :try_end_140} :catch_4c4

    .line 321
    if-eqz v7, :cond_4cb

    .line 322
    .line 323
    :try_start_142
    invoke-virtual {v10}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v7

    .line 327
    invoke-static {v7}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 328
    .line 329
    .line 330
    move-result-object v7

    .line 331
    iget v7, v7, Landroid/system/StructStat;->st_uid:I

    .line 332
    .line 333
    const/16 v8, 0x2710

    .line 334
    .line 335
    if-gt v8, v7, :cond_4cb

    .line 336
    .line 337
    const v8, 0x186a0

    .line 338
    .line 339
    .line 340
    if-ge v7, v8, :cond_4cb

    .line 341
    .line 342
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 343
    .line 344
    const-string v8, "users.profile.json"

    .line 345
    .line 346
    const-wide/32 v14, 0x40000

    .line 347
    .line 348
    .line 349
    invoke-direct {v7, v10, v8, v14, v15}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    sget-object v11, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 354
    .line 355
    invoke-virtual {v8, v11}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 356
    .line 357
    .line 358
    move-result-object v19

    .line 359
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 360
    .line 361
    .line 362
    new-instance v18, Lcom/xuannguyen/cmtoppo/core/RomProfile;
    :try_end_16b
    .catch Ljava/lang/Exception; {:try_start_142 .. :try_end_16b} :catch_1e2

    .line 363
    .line 364
    const/16 v23, 0x0

    .line 365
    .line 366
    const/16 v24, 0x1e

    .line 367
    .line 368
    const/16 v20, 0x0

    .line 369
    .line 370
    const/16 v21, 0x0

    .line 371
    .line 372
    const/16 v22, 0x0

    .line 373
    .line 374
    :try_start_175
    invoke-direct/range {v18 .. v24}, Lcom/xuannguyen/cmtoppo/core/RomProfile;-><init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;I)V

    .line 375
    .line 376
    .line 377
    move-object/from16 v8, v18

    .line 378
    .line 379
    iget-object v11, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;
    :try_end_17c
    .catch Ljava/lang/Exception; {:try_start_175 .. :try_end_17c} :catch_4c4

    .line 380
    .line 381
    :try_start_17c
    iget-object v14, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 382
    .line 383
    const-string v20, "profile.sha"

    .line 384
    .line 385
    const/16 v23, 0x4

    .line 386
    .line 387
    const/16 v24, 0x0

    .line 388
    .line 389
    const-wide/16 v21, 0x0

    .line 390
    .line 391
    move-object/from16 v18, v7

    .line 392
    .line 393
    move-object/from16 v19, v10

    .line 394
    .line 395
    invoke-static/range {v18 .. v24}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    invoke-static {v7}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 400
    .line 401
    .line 402
    move-result-object v7

    .line 403
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    invoke-static {v14, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    move-result v7

    .line 411
    if-eqz v7, :cond_4b8

    .line 412
    .line 413
    iget-object v7, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 414
    .line 415
    const-string v20, "effective-contract.sha"

    .line 416
    .line 417
    const/16 v23, 0x4

    .line 418
    .line 419
    const/16 v24, 0x0

    .line 420
    .line 421
    const-wide/16 v21, 0x0

    .line 422
    .line 423
    invoke-static/range {v18 .. v24}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v10

    .line 427
    move-object/from16 v15, v18

    .line 428
    .line 429
    move-object/from16 v14, v19

    .line 430
    .line 431
    invoke-static {v10}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 432
    .line 433
    .line 434
    move-result-object v10

    .line 435
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v10

    .line 439
    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v7

    .line 443
    if-eqz v7, :cond_4b8

    .line 444
    .line 445
    aget-object v7, v1, v16

    .line 446
    .line 447
    invoke-static {v7, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 448
    .line 449
    .line 450
    move-result v7

    .line 451
    if-eqz v7, :cond_1ed

    .line 452
    .line 453
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 454
    .line 455
    invoke-virtual {v14}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 460
    .line 461
    .line 462
    invoke-direct {v0, v8, v2}, Lcom/xuannguyen/cmtoppo/core/JobStore;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)V

    .line 463
    .line 464
    .line 465
    new-instance v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;

    .line 466
    .line 467
    const/16 v2, 0x1a

    .line 468
    .line 469
    invoke-direct {v0, v2}, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;-><init>(B)V

    .line 470
    .line 471
    .line 472
    iput-object v8, v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$0:Ljava/lang/Object;

    .line 473
    .line 474
    iput-object v14, v0, Landroidx/compose/runtime/Recomposer$$ExternalSyntheticLambda6;->f$1:Ljava/lang/Object;

    .line 475
    .line 476
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 477
    .line 478
    .line 479
    invoke-static {v14, v0}, Lcom/xuannguyen/cmtoppo/core/JobStore;->withLock(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    return-void

    .line 483
    :catch_1e2
    move-exception v0

    .line 484
    move-object/from16 v19, v3

    .line 485
    .line 486
    :goto_1e5
    move-object/from16 v20, v4

    .line 487
    .line 488
    :goto_1e7
    move-object/from16 v21, v5

    .line 489
    .line 490
    :goto_1e9
    const/4 v1, 0x0

    .line 491
    const/4 v2, 0x0

    .line 492
    goto/16 :goto_51f

    .line 493
    .line 494
    :cond_1ed
    filled-new-array {v5, v3}, [Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v7

    .line 498
    invoke-static {v7}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 499
    .line 500
    .line 501
    move-result-object v7

    .line 502
    aget-object v10, v1, v16

    .line 503
    .line 504
    invoke-interface {v7, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result v7

    .line 508
    if-eqz v7, :cond_222

    .line 509
    .line 510
    aget-object v0, v1, v16

    .line 511
    .line 512
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobStore;

    .line 517
    .line 518
    invoke-virtual {v14}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 519
    .line 520
    .line 521
    move-result-object v6

    .line 522
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 523
    .line 524
    .line 525
    invoke-direct {v2, v8, v6}, Lcom/xuannguyen/cmtoppo/core/JobStore;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)V

    .line 526
    .line 527
    .line 528
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda4;

    .line 529
    .line 530
    const/4 v6, 0x2

    .line 531
    invoke-direct {v2, v6}, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda4;-><init>(B)V

    .line 532
    .line 533
    .line 534
    iput-object v14, v2, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda4;->f$1:Ljava/lang/Object;

    .line 535
    .line 536
    iput-boolean v0, v2, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda4;->f$2:Z

    .line 537
    .line 538
    iput-object v8, v2, Lcom/xuannguyen/cmtoppo/core/JobStore$$ExternalSyntheticLambda4;->f$0:Ljava/lang/Object;

    .line 539
    .line 540
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 541
    .line 542
    .line 543
    invoke-static {v14, v2}, Lcom/xuannguyen/cmtoppo/core/JobStore;->withLock(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    return-void

    .line 547
    :cond_222
    iget-object v7, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 548
    .line 549
    if-eqz v7, :cond_4aa

    .line 550
    .line 551
    filled-new-array {v9, v2}, [Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v10

    .line 555
    invoke-static {v10}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 556
    .line 557
    .line 558
    move-result-object v10

    .line 559
    aget-object v12, v1, v16

    .line 560
    .line 561
    invoke-interface {v10, v12}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v10

    .line 565
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 566
    .line 567
    move-object/from16 v18, v11

    .line 568
    .line 569
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 570
    .line 571
    .line 572
    move-result v11

    .line 573
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 574
    .line 575
    .line 576
    move-result v1
    :try_end_240
    .catch Ljava/lang/Exception; {:try_start_17c .. :try_end_240} :catch_1e2

    .line 577
    move-object/from16 v19, v3

    .line 578
    .line 579
    :try_start_242
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 580
    .line 581
    .line 582
    move-result v3
    :try_end_246
    .catch Ljava/lang/Exception; {:try_start_242 .. :try_end_246} :catch_4a7

    .line 583
    move-object/from16 v20, v4

    .line 584
    .line 585
    :try_start_248
    invoke-direct {v15, v14, v8, v10}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->snapshot(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Z)Lorg/json/JSONObject;

    .line 586
    .line 587
    .line 588
    move-result-object v4
    :try_end_24c
    .catch Ljava/lang/Exception; {:try_start_248 .. :try_end_24c} :catch_257

    .line 589
    move/from16 v21, v10

    .line 590
    .line 591
    const-string v10, "inspect"

    .line 592
    .line 593
    if-eqz v21, :cond_259

    .line 594
    .line 595
    :try_start_252
    const-string v6, "POSTBOOT"
    :try_end_254
    .catch Ljava/lang/Exception; {:try_start_252 .. :try_end_254} :catch_257

    .line 596
    .line 597
    :goto_254
    move-object/from16 v21, v5

    .line 598
    .line 599
    goto :goto_260

    .line 600
    :catch_257
    move-exception v0

    .line 601
    goto :goto_1e7

    .line 602
    :cond_259
    :try_start_259
    sget-object v21, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 603
    .line 604
    invoke-static {v4, v7, v11, v1, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->classify(Lorg/json/JSONObject;Lorg/json/JSONObject;ZZZ)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v6
    :try_end_25f
    .catch Ljava/lang/IllegalArgumentException; {:try_start_259 .. :try_end_25f} :catch_45d
    .catch Ljava/lang/Exception; {:try_start_259 .. :try_end_25f} :catch_257

    .line 608
    goto :goto_254

    .line 609
    :goto_260
    const-string v5, "snapshot"

    .line 610
    .line 611
    move-object/from16 v23, v12

    .line 612
    .line 613
    move-object/from16 v22, v13

    .line 614
    .line 615
    const-string v12, "users.prepared.json"

    .line 616
    .line 617
    if-nez v18, :cond_274

    .line 618
    .line 619
    if-eqz v11, :cond_26d

    .line 620
    .line 621
    goto :goto_274

    .line 622
    :cond_26d
    move-object/from16 v28, v0

    .line 623
    .line 624
    move-object/from16 v24, v9

    .line 625
    .line 626
    move-object/from16 v27, v10

    .line 627
    .line 628
    goto :goto_2be

    .line 629
    :cond_274
    :goto_274
    :try_start_274
    aget-object v13, p0, v16

    .line 630
    .line 631
    invoke-static {v13, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    move-result v13

    .line 635
    if-eqz v13, :cond_2b7

    .line 636
    .line 637
    new-instance v13, Ljava/io/File;

    .line 638
    .line 639
    invoke-direct {v13, v14, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    invoke-virtual {v13}, Ljava/io/File;->exists()Z

    .line 643
    .line 644
    .line 645
    move-result v13

    .line 646
    if-eqz v13, :cond_2b7

    .line 647
    .line 648
    new-instance v13, Lorg/json/JSONObject;

    .line 649
    .line 650
    move-object/from16 v28, v0

    .line 651
    .line 652
    move-object/from16 v24, v9

    .line 653
    .line 654
    move-object/from16 v27, v10

    .line 655
    .line 656
    const-wide/32 v9, 0x200000

    .line 657
    .line 658
    .line 659
    invoke-direct {v15, v14, v12, v9, v10}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    invoke-direct {v13, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 664
    .line 665
    .line 666
    invoke-direct {v15, v14, v8}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 671
    .line 672
    .line 673
    invoke-virtual {v15, v14, v13, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBindingAllowingPriorObserver$app(Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 674
    .line 675
    .line 676
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 677
    .line 678
    invoke-virtual {v13, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 679
    .line 680
    .line 681
    move-result-object v0

    .line 682
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 683
    .line 684
    .line 685
    move/from16 v9, v16

    .line 686
    .line 687
    invoke-static {v0, v4, v9}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requireSameIdentity(Lorg/json/JSONObject;Lorg/json/JSONObject;Z)V

    .line 688
    .line 689
    .line 690
    :goto_2b1
    const/16 v16, 0x0

    .line 691
    .line 692
    goto :goto_2be

    .line 693
    :catch_2b4
    move-exception v0

    .line 694
    goto/16 :goto_1e9

    .line 695
    .line 696
    :cond_2b7
    move-object/from16 v28, v0

    .line 697
    .line 698
    move-object/from16 v24, v9

    .line 699
    .line 700
    move-object/from16 v27, v10

    .line 701
    .line 702
    goto :goto_2b1

    .line 703
    :goto_2be
    aget-object v0, p0, v16

    .line 704
    .line 705
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 706
    .line 707
    .line 708
    move-result v9
    :try_end_2c4
    .catch Ljava/lang/Exception; {:try_start_274 .. :try_end_2c4} :catch_2b4

    .line 709
    const-string v10, "verify-art"

    .line 710
    .line 711
    const-string v13, "verify"

    .line 712
    .line 713
    sparse-switch v9, :sswitch_data_5da

    .line 714
    .line 715
    .line 716
    :goto_2cb
    move-object v2, v10

    .line 717
    goto/16 :goto_3e6

    .line 718
    .line 719
    :sswitch_2ce
    :try_start_2ce
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 720
    .line 721
    .line 722
    move-result v0

    .line 723
    if-nez v0, :cond_2d5

    .line 724
    .line 725
    goto :goto_2cb

    .line 726
    :cond_2d5
    new-instance v0, Lorg/json/JSONObject;

    .line 727
    .line 728
    move-object v2, v10

    .line 729
    const-wide/32 v9, 0x200000

    .line 730
    .line 731
    .line 732
    invoke-direct {v15, v14, v12, v9, v10}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 733
    .line 734
    .line 735
    move-result-object v6

    .line 736
    invoke-direct {v0, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 737
    .line 738
    .line 739
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 740
    .line 741
    .line 742
    move-result-object v0

    .line 743
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 744
    .line 745
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 746
    .line 747
    .line 748
    invoke-static {v0, v7, v11, v1, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->classify(Lorg/json/JSONObject;Lorg/json/JSONObject;ZZZ)Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    invoke-static {v0, v4, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requireSameIdentity(Lorg/json/JSONObject;Lorg/json/JSONObject;Z)V

    .line 752
    .line 753
    .line 754
    if-eqz v11, :cond_2f8

    .line 755
    .line 756
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->dormantUserId(Lorg/json/JSONObject;)Ljava/lang/Integer;

    .line 757
    .line 758
    .line 759
    move-result-object v3

    .line 760
    goto :goto_2f9

    .line 761
    :cond_2f8
    const/4 v3, 0x0

    .line 762
    :goto_2f9
    if-eqz v3, :cond_316

    .line 763
    .line 764
    invoke-direct {v15, v14, v8}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 765
    .line 766
    .line 767
    move-result-object v0

    .line 768
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 769
    .line 770
    .line 771
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 772
    .line 773
    .line 774
    move-result v1

    .line 775
    invoke-direct {v15, v4, v1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 776
    .line 777
    .line 778
    move-result-object v1

    .line 779
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 780
    .line 781
    .line 782
    move-object/from16 v3, v23

    .line 783
    .line 784
    invoke-virtual {v3, v14, v0}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->requireBackupVerified(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 785
    .line 786
    .line 787
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->requireDormant(Lorg/json/JSONObject;)V

    .line 788
    .line 789
    .line 790
    goto :goto_32c

    .line 791
    :cond_316
    if-eqz v1, :cond_32c

    .line 792
    .line 793
    invoke-static {v0}, Landroidx/compose/ui/unit/DpKt;->preservedUserId(Lorg/json/JSONObject;)Ljava/lang/Integer;

    .line 794
    .line 795
    .line 796
    move-result-object v0

    .line 797
    if-eqz v0, :cond_32c

    .line 798
    .line 799
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 800
    .line 801
    .line 802
    move-result v0

    .line 803
    invoke-direct {v15, v4, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 804
    .line 805
    .line 806
    move-result-object v0

    .line 807
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 808
    .line 809
    .line 810
    invoke-static {v0}, Landroidx/compose/ui/unit/DpKt;->requireInitialized(Lorg/json/JSONObject;)V

    .line 811
    .line 812
    .line 813
    :cond_32c
    :goto_32c
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 814
    .line 815
    if-eqz v0, :cond_3e6

    .line 816
    .line 817
    const/16 v1, 0xa

    .line 818
    .line 819
    invoke-direct {v15, v4, v1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 820
    .line 821
    .line 822
    move-result-object v1

    .line 823
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 824
    .line 825
    .line 826
    invoke-static {v1, v0}, Landroidx/tracing/Trace;->requireDormant(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 827
    .line 828
    .line 829
    goto/16 :goto_3e6

    .line 830
    .line 831
    :sswitch_33e
    move-object v2, v10

    .line 832
    move-object/from16 v1, v22

    .line 833
    .line 834
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 835
    .line 836
    .line 837
    move-result v0

    .line 838
    if-nez v0, :cond_349

    .line 839
    .line 840
    goto/16 :goto_3e6

    .line 841
    .line 842
    :cond_349
    invoke-direct {v15, v14, v8, v4, v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->prepare(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 843
    .line 844
    .line 845
    goto/16 :goto_3e6

    .line 846
    .line 847
    :sswitch_34e
    move-object v2, v10

    .line 848
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 849
    .line 850
    .line 851
    move-result v0

    .line 852
    if-nez v0, :cond_357

    .line 853
    .line 854
    goto/16 :goto_3e6

    .line 855
    .line 856
    :cond_357
    invoke-direct {v15, v14, v8, v4}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->verify(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lorg/json/JSONObject;)V

    .line 857
    .line 858
    .line 859
    goto/16 :goto_3e6

    .line 860
    .line 861
    :sswitch_35c
    move-object v2, v10

    .line 862
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 863
    .line 864
    .line 865
    move-result v0

    .line 866
    if-nez v0, :cond_365

    .line 867
    .line 868
    goto/16 :goto_3e6

    .line 869
    .line 870
    :cond_365
    const-string v0, "art-package-selection.txt"

    .line 871
    .line 872
    const-wide/32 v5, 0x100000

    .line 873
    .line 874
    .line 875
    invoke-direct {v15, v14, v0, v5, v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v0

    .line 879
    invoke-static {v0}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    new-instance v1, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;

    .line 884
    .line 885
    const/16 v3, 0x13

    .line 886
    .line 887
    invoke-direct {v1, v3}, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;-><init>(B)V

    .line 888
    .line 889
    .line 890
    new-instance v3, Lkotlin/sequences/FilteringSequence;

    .line 891
    .line 892
    const/4 v5, 0x1

    .line 893
    invoke-direct {v3, v0, v5, v1}, Lkotlin/sequences/FilteringSequence;-><init>(Lkotlin/sequences/Sequence;ZLkotlin/jvm/functions/Function1;)V

    .line 894
    .line 895
    .line 896
    invoke-static {v3}, Lkotlin/sequences/SequencesKt;->toSet(Lkotlin/sequences/Sequence;)Ljava/util/Set;

    .line 897
    .line 898
    .line 899
    move-result-object v0

    .line 900
    new-instance v1, Lorg/json/JSONObject;

    .line 901
    .line 902
    iget-object v3, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContract:Ljava/lang/String;

    .line 903
    .line 904
    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 905
    .line 906
    .line 907
    const-string v3, "art"

    .line 908
    .line 909
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 910
    .line 911
    .line 912
    move-result-object v1

    .line 913
    const-string v3, "deferredPackages"

    .line 914
    .line 915
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 916
    .line 917
    .line 918
    move-result-object v1

    .line 919
    const-string v3, "art-packages-before.txt"

    .line 920
    .line 921
    const-wide/32 v5, 0x2000000

    .line 922
    .line 923
    .line 924
    invoke-direct {v15, v14, v3, v5, v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 925
    .line 926
    .line 927
    move-result-object v3

    .line 928
    invoke-static {v3}, Landroidx/core/os/BundleKt;->unloaded(Ljava/lang/String;)Ljava/util/HashSet;

    .line 929
    .line 930
    .line 931
    move-result-object v3

    .line 932
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 933
    .line 934
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requiredUsers(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 935
    .line 936
    .line 937
    move-result-object v5

    .line 938
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 939
    .line 940
    .line 941
    move-result v6

    .line 942
    const/4 v9, 0x0

    .line 943
    invoke-static {v9, v6}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 944
    .line 945
    .line 946
    move-result-object v6

    .line 947
    new-instance v7, Ljava/util/ArrayList;

    .line 948
    .line 949
    invoke-static {v6}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 950
    .line 951
    .line 952
    move-result v8

    .line 953
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 954
    .line 955
    .line 956
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 957
    .line 958
    .line 959
    move-result-object v6

    .line 960
    :goto_3bf
    move-object v8, v6

    .line 961
    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    .line 962
    .line 963
    iget-boolean v8, v8, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 964
    .line 965
    if-eqz v8, :cond_3d5

    .line 966
    .line 967
    move-object v8, v6

    .line 968
    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    .line 969
    .line 970
    invoke-virtual {v8}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 971
    .line 972
    .line 973
    move-result v8

    .line 974
    invoke-virtual {v1, v8}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 975
    .line 976
    .line 977
    move-result-object v8

    .line 978
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 979
    .line 980
    .line 981
    goto :goto_3bf

    .line 982
    :cond_3d5
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 983
    .line 984
    .line 985
    move-result-object v1

    .line 986
    invoke-static {v0, v5, v1, v3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireArtCoverage(Ljava/util/Set;Ljava/util/ArrayList;Ljava/util/Set;Ljava/util/HashSet;)V

    .line 987
    .line 988
    .line 989
    goto :goto_3e6

    .line 990
    :sswitch_3dd
    move-object v2, v10

    .line 991
    move-object/from16 v1, v24

    .line 992
    .line 993
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 994
    .line 995
    .line 996
    move-result v0

    .line 997
    if-nez v0, :cond_44e

    .line 998
    .line 999
    :cond_3e6
    :goto_3e6
    if-eqz v18, :cond_429

    .line 1000
    .line 1001
    move-object/from16 v0, v28

    .line 1002
    .line 1003
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v1

    .line 1007
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 1008
    .line 1009
    .line 1010
    move-result v1

    .line 1011
    const/4 v9, 0x0

    .line 1012
    invoke-static {v9, v1}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v1

    .line 1016
    instance-of v3, v1, Ljava/util/Collection;

    .line 1017
    .line 1018
    if-eqz v3, :cond_405

    .line 1019
    .line 1020
    move-object v3, v1

    .line 1021
    check-cast v3, Ljava/util/Collection;

    .line 1022
    .line 1023
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 1024
    .line 1025
    .line 1026
    move-result v3

    .line 1027
    if-eqz v3, :cond_405

    .line 1028
    .line 1029
    goto :goto_429

    .line 1030
    :cond_405
    invoke-virtual {v1}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v1

    .line 1034
    :cond_409
    move-object v3, v1

    .line 1035
    check-cast v3, Lkotlin/ranges/IntProgressionIterator;

    .line 1036
    .line 1037
    iget-boolean v3, v3, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 1038
    .line 1039
    if-eqz v3, :cond_429

    .line 1040
    .line 1041
    move-object v3, v1

    .line 1042
    check-cast v3, Lkotlin/ranges/IntProgressionIterator;

    .line 1043
    .line 1044
    invoke-virtual {v3}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    .line 1045
    .line 1046
    .line 1047
    move-result v3

    .line 1048
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v5

    .line 1052
    invoke-virtual {v5, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v3

    .line 1056
    const-string v5, "systemSpace"

    .line 1057
    .line 1058
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1059
    .line 1060
    .line 1061
    move-result v3

    .line 1062
    if-eqz v3, :cond_409

    .line 1063
    .line 1064
    const/4 v0, 0x1

    .line 1065
    goto :goto_42a

    .line 1066
    :cond_429
    :goto_429
    const/4 v0, 0x0

    .line 1067
    :goto_42a
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 1068
    .line 1069
    if-eqz v0, :cond_447

    .line 1070
    .line 1071
    move-object/from16 v3, v27

    .line 1072
    .line 1073
    filled-new-array {v3, v13, v2}, [Ljava/lang/String;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v0

    .line 1077
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v0

    .line 1081
    const/16 v16, 0x0

    .line 1082
    .line 1083
    aget-object v2, p0, v16

    .line 1084
    .line 1085
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1086
    .line 1087
    .line 1088
    move-result v0

    .line 1089
    if-eqz v0, :cond_447

    .line 1090
    .line 1091
    const-string v0, "CMT_USERS_PARKED_OK"

    .line 1092
    .line 1093
    :goto_444
    const/4 v2, 0x0

    .line 1094
    const/4 v6, 0x2

    .line 1095
    goto :goto_44a

    .line 1096
    :cond_447
    const-string v0, "CMT_USERS_OK"

    .line 1097
    .line 1098
    goto :goto_444

    .line 1099
    :goto_44a
    invoke-static {v1, v0, v2, v6, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/Object;Ljava/io/FileDescriptor;ILjava/lang/Object;)V

    .line 1100
    .line 1101
    .line 1102
    return-void

    .line 1103
    :cond_44e
    invoke-direct {v15, v14, v8, v4}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->observe(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v0

    .line 1107
    const-string v1, "users.after.json"

    .line 1108
    .line 1109
    invoke-direct {v15, v14, v1, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 1110
    .line 1111
    .line 1112
    const/4 v2, 0x0

    .line 1113
    const/4 v6, 0x2

    .line 1114
    invoke-static {v15, v0, v2, v6, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/Object;Ljava/io/FileDescriptor;ILjava/lang/Object;)V

    .line 1115
    .line 1116
    .line 1117
    return-void

    .line 1118
    :catch_45d
    move-exception v0

    .line 1119
    move-object/from16 v21, v5

    .line 1120
    .line 1121
    move-object v3, v10

    .line 1122
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v1

    .line 1126
    const-string v2, "CMT_USERS_UNSUPPORTED"

    .line 1127
    .line 1128
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1129
    .line 1130
    .line 1131
    move-result v1

    .line 1132
    if-eqz v1, :cond_4a1

    .line 1133
    .line 1134
    const/16 v16, 0x0

    .line 1135
    .line 1136
    aget-object v1, p0, v16

    .line 1137
    .line 1138
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1139
    .line 1140
    .line 1141
    move-result v1

    .line 1142
    if-eqz v1, :cond_49c

    .line 1143
    .line 1144
    iget-object v1, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 1145
    .line 1146
    const-string v2, "v2_n6_cn17_109_glo17_101_keep"

    .line 1147
    .line 1148
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1149
    .line 1150
    .line 1151
    move-result v1

    .line 1152
    if-eqz v1, :cond_49c

    .line 1153
    .line 1154
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 1155
    .line 1156
    const/4 v9, 0x0

    .line 1157
    invoke-direct {v1, v4, v9}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->systemSpaceEvidence(Lorg/json/JSONObject;Z)Lorg/json/JSONObject;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v2

    .line 1161
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1162
    .line 1163
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1164
    .line 1165
    .line 1166
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1167
    .line 1168
    .line 1169
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v2

    .line 1173
    sget-object v3, Ljava/io/FileDescriptor;->err:Ljava/io/FileDescriptor;

    .line 1174
    .line 1175
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1176
    .line 1177
    .line 1178
    invoke-direct {v1, v2, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply(Ljava/lang/Object;Ljava/io/FileDescriptor;)V

    .line 1179
    .line 1180
    .line 1181
    :cond_49c
    invoke-static {v4}, Landroidx/compose/ui/unit/DpKt;->diagnosticLine(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v2
    :try_end_4a0
    .catch Ljava/lang/Exception; {:try_start_2ce .. :try_end_4a0} :catch_2b4

    .line 1185
    goto :goto_4a2

    .line 1186
    :cond_4a1
    const/4 v2, 0x0

    .line 1187
    :goto_4a2
    :try_start_4a2
    throw v0
    :try_end_4a3
    .catch Ljava/lang/Exception; {:try_start_4a2 .. :try_end_4a3} :catch_4a3

    .line 1188
    :catch_4a3
    move-exception v0

    .line 1189
    const/4 v1, 0x0

    .line 1190
    goto/16 :goto_51f

    .line 1191
    .line 1192
    :catch_4a7
    move-exception v0

    .line 1193
    goto/16 :goto_1e5

    .line 1194
    .line 1195
    :cond_4aa
    move-object/from16 v19, v3

    .line 1196
    .line 1197
    move-object/from16 v20, v4

    .line 1198
    .line 1199
    move-object/from16 v21, v5

    .line 1200
    .line 1201
    :try_start_4b0
    const-string v0, "Required value was null."

    .line 1202
    .line 1203
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1204
    .line 1205
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1206
    .line 1207
    .line 1208
    throw v1

    .line 1209
    :cond_4b8
    move-object/from16 v19, v3

    .line 1210
    .line 1211
    move-object/from16 v20, v4

    .line 1212
    .line 1213
    move-object/from16 v21, v5

    .line 1214
    .line 1215
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1216
    .line 1217
    invoke-direct {v0, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1218
    .line 1219
    .line 1220
    throw v0

    .line 1221
    :catch_4c4
    move-exception v0

    .line 1222
    move-object/from16 v19, v3

    .line 1223
    .line 1224
    move-object/from16 v20, v4

    .line 1225
    .line 1226
    goto/16 :goto_1e7

    .line 1227
    .line 1228
    :cond_4cb
    move-object/from16 v19, v3

    .line 1229
    .line 1230
    move-object/from16 v20, v4

    .line 1231
    .line 1232
    move-object/from16 v21, v5

    .line 1233
    .line 1234
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1235
    .line 1236
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1237
    .line 1238
    .line 1239
    throw v0

    .line 1240
    :cond_4d7
    move-object/from16 v19, v3

    .line 1241
    .line 1242
    move-object/from16 v20, v4

    .line 1243
    .line 1244
    move-object/from16 v21, v5

    .line 1245
    .line 1246
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1247
    .line 1248
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1249
    .line 1250
    .line 1251
    throw v0
    :try_end_4e3
    .catch Ljava/lang/Exception; {:try_start_4b0 .. :try_end_4e3} :catch_2b4

    .line 1252
    :goto_4e3
    :try_start_4e3
    invoke-static {v11, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1253
    .line 1254
    .line 1255
    move-result v0
    :try_end_4e7
    .catch Ljava/lang/Exception; {:try_start_4e3 .. :try_end_4e7} :catch_501

    .line 1256
    if-eqz v0, :cond_4ec

    .line 1257
    .line 1258
    :try_start_4e9
    const-string v1, "data_apps_v1"
    :try_end_4eb
    .catch Ljava/lang/Exception; {:try_start_4e9 .. :try_end_4eb} :catch_2b4

    .line 1259
    .line 1260
    goto :goto_4ee

    .line 1261
    :cond_4ec
    :try_start_4ec
    const-string v1, "data_apps_user_v2"

    .line 1262
    .line 1263
    :goto_4ee
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 1264
    .line 1265
    const/4 v6, 0x2

    .line 1266
    invoke-static {v6, v1}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$default(ILjava/lang/String;)Lorg/json/JSONObject;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v1

    .line 1270
    invoke-direct {v2, v1, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->systemSpaceEvidence(Lorg/json/JSONObject;Z)Lorg/json/JSONObject;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v0
    :try_end_4f9
    .catch Ljava/lang/Exception; {:try_start_4ec .. :try_end_4f9} :catch_501

    .line 1274
    const/4 v1, 0x0

    .line 1275
    :try_start_4fa
    invoke-static {v2, v0, v1, v6, v1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/Object;Ljava/io/FileDescriptor;ILjava/lang/Object;)V

    .line 1276
    .line 1277
    .line 1278
    return-void

    .line 1279
    :catch_4fe
    move-exception v0

    .line 1280
    goto/16 :goto_97

    .line 1281
    .line 1282
    :catch_501
    move-exception v0

    .line 1283
    const/4 v1, 0x0

    .line 1284
    goto/16 :goto_97

    .line 1285
    .line 1286
    :cond_505
    move-object/from16 v19, v3

    .line 1287
    .line 1288
    move-object/from16 v20, v4

    .line 1289
    .line 1290
    move-object/from16 v21, v5

    .line 1291
    .line 1292
    move-object v1, v10

    .line 1293
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1294
    .line 1295
    invoke-direct {v0, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1296
    .line 1297
    .line 1298
    throw v0

    .line 1299
    :cond_512
    move-object/from16 v19, v3

    .line 1300
    .line 1301
    move-object/from16 v20, v4

    .line 1302
    .line 1303
    move-object/from16 v21, v5

    .line 1304
    .line 1305
    move-object v1, v10

    .line 1306
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1307
    .line 1308
    invoke-direct {v0, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1309
    .line 1310
    .line 1311
    throw v0
    :try_end_51f
    .catch Ljava/lang/Exception; {:try_start_4fa .. :try_end_51f} :catch_4fe

    .line 1312
    :goto_51f
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;

    .line 1313
    .line 1314
    const/16 v4, 0x14

    .line 1315
    .line 1316
    invoke-direct {v3, v4}, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;-><init>(B)V

    .line 1317
    .line 1318
    .line 1319
    invoke-static {v0, v3}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v0

    .line 1323
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->last(Lkotlin/sequences/Sequence;)Ljava/lang/Object;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v0

    .line 1327
    check-cast v0, Ljava/lang/Throwable;

    .line 1328
    .line 1329
    move-object/from16 v3, v19

    .line 1330
    .line 1331
    move-object/from16 v4, v20

    .line 1332
    .line 1333
    move-object/from16 v5, v21

    .line 1334
    .line 1335
    filled-new-array {v5, v3, v4}, [Ljava/lang/String;

    .line 1336
    .line 1337
    .line 1338
    move-result-object v3

    .line 1339
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v3

    .line 1343
    check-cast v3, Ljava/lang/Iterable;

    .line 1344
    .line 1345
    move-object/from16 v4, p0

    .line 1346
    .line 1347
    array-length v5, v4

    .line 1348
    if-nez v5, :cond_547

    .line 1349
    .line 1350
    move-object v4, v1

    .line 1351
    goto :goto_54b

    .line 1352
    :cond_547
    const/16 v16, 0x0

    .line 1353
    .line 1354
    aget-object v4, v4, v16

    .line 1355
    .line 1356
    :goto_54b
    invoke-static {v3, v4}, Lkotlin/collections/CollectionsKt;->contains(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 1357
    .line 1358
    .line 1359
    move-result v3

    .line 1360
    const-string v4, ""

    .line 1361
    .line 1362
    if-eqz v3, :cond_58c

    .line 1363
    .line 1364
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v3

    .line 1368
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v3

    .line 1372
    const-string v5, "CMT_(?:SPACE|USERS)_[A-Z0-9_]+"

    .line 1373
    .line 1374
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v5

    .line 1378
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1379
    .line 1380
    .line 1381
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v0

    .line 1385
    if-nez v0, :cond_56b

    .line 1386
    .line 1387
    move-object v0, v4

    .line 1388
    :cond_56b
    invoke-virtual {v5, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1389
    .line 1390
    .line 1391
    move-result-object v5

    .line 1392
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1393
    .line 1394
    .line 1395
    const/4 v9, 0x0

    .line 1396
    invoke-static {v5, v9, v0}, Lkotlin/ResultKt;->findNext(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 1397
    .line 1398
    .line 1399
    move-result-object v0

    .line 1400
    if-eqz v0, :cond_57e

    .line 1401
    .line 1402
    invoke-virtual {v0}, Lkotlin/text/MatcherMatchResult;->getValue()Ljava/lang/String;

    .line 1403
    .line 1404
    .line 1405
    move-result-object v10

    .line 1406
    goto :goto_57f

    .line 1407
    :cond_57e
    move-object v10, v1

    .line 1408
    :goto_57f
    if-nez v10, :cond_582

    .line 1409
    .line 1410
    goto :goto_583

    .line 1411
    :cond_582
    move-object v4, v10

    .line 1412
    :goto_583
    const-string v0, "CMT_SPACE_PRESERVATION_FAILED "

    .line 1413
    .line 1414
    const-string v1, " "

    .line 1415
    .line 1416
    invoke-static {v0, v3, v1, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v0

    .line 1420
    goto :goto_5ae

    .line 1421
    :cond_58c
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1422
    .line 1423
    .line 1424
    move-result-object v1

    .line 1425
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v1

    .line 1429
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 1430
    .line 1431
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v0

    .line 1435
    if-nez v0, :cond_59d

    .line 1436
    .line 1437
    goto :goto_59e

    .line 1438
    :cond_59d
    move-object v4, v0

    .line 1439
    :goto_59e
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v0

    .line 1443
    const/16 v3, 0x300

    .line 1444
    .line 1445
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v0

    .line 1449
    const-string v3, ": "

    .line 1450
    .line 1451
    invoke-static {v1, v3, v0}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v0

    .line 1455
    :goto_5ae
    const-string v1, "CMT_USERS_FAILED: "

    .line 1456
    .line 1457
    if-eqz v2, :cond_5b9

    .line 1458
    .line 1459
    const-string v3, " | "

    .line 1460
    .line 1461
    invoke-static {v1, v0, v3, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v0

    .line 1465
    goto :goto_5bd

    .line 1466
    :cond_5b9
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1467
    .line 1468
    .line 1469
    move-result-object v0

    .line 1470
    :goto_5bd
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 1471
    .line 1472
    sget-object v3, Ljava/io/FileDescriptor;->err:Ljava/io/FileDescriptor;

    .line 1473
    .line 1474
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1475
    .line 1476
    .line 1477
    invoke-direct {v1, v0, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply(Ljava/lang/Object;Ljava/io/FileDescriptor;)V

    .line 1478
    .line 1479
    .line 1480
    if-eqz v2, :cond_5cc

    .line 1481
    .line 1482
    invoke-direct {v1, v2, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply(Ljava/lang/Object;Ljava/io/FileDescriptor;)V

    .line 1483
    .line 1484
    .line 1485
    :cond_5cc
    const/16 v17, 0x1

    .line 1486
    .line 1487
    invoke-static/range {v17 .. v17}, Ljava/lang/System;->exit(I)V

    .line 1488
    .line 1489
    .line 1490
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1491
    .line 1492
    const-string v1, "System.exit returned normally, while it was supposed to halt JVM."

    .line 1493
    .line 1494
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1495
    .line 1496
    .line 1497
    throw v0

    .line 1498
    nop

    .line 1499
    :sswitch_data_5da
    .sparse-switch
        -0x626d2ee4 -> :sswitch_3dd
        -0x3da46cf1 -> :sswitch_35c
        -0x30df7787 -> :sswitch_34e
        -0x12f9f2f9 -> :sswitch_33e
        0x4b73070d -> :sswitch_2ce
    .end sparse-switch
.end method

.method private static final main$lambda$76(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Lkotlin/Unit;
    .registers 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const-string v3, "source.slot"

    .line 12
    .line 13
    const-wide/16 v4, 0x10

    .line 14
    .line 15
    invoke-direct {v2, p1, v3, v4, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const-string v4, "a"

    .line 34
    .line 35
    const-string v5, "b"

    .line 36
    .line 37
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_79

    .line 50
    .line 51
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v4, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_79

    .line 58
    .line 59
    iget-boolean v3, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 60
    .line 61
    if-eqz v3, :cond_79

    .line 62
    .line 63
    invoke-static {v1, p0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->bootStateAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_79

    .line 68
    .line 69
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->kernel:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p0, v3, v4, v5, v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->matches(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_79

    .line 82
    .line 83
    const-string v1, "global"

    .line 84
    .line 85
    const-string v3, "boot_count"

    .line 86
    .line 87
    const-string v4, "/system/bin/settings"

    .line 88
    .line 89
    const-string v5, "get"

    .line 90
    .line 91
    filled-new-array {v4, v5, v1, v3}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v2, v1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$app([Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    invoke-direct {v2, p1, p0, v1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->refreshPreservation(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;I)Lorg/json/JSONObject;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    const/4 p1, 0x2

    .line 116
    invoke-static {v2, p0, v0, p1, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/Object;Ljava/io/FileDescriptor;ILjava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0

    .line 122
    :cond_79
    const-string p0, "CMT_SPACE_REFRESH_SOURCE_BOOT"

    .line 123
    .line 124
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    return-object v0
.end method

.method private static final main$lambda$78(Ljava/io/File;ZLcom/xuannguyen/cmtoppo/core/RomProfile;)Lkotlin/Unit;
    .registers 12

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 7
    .line 8
    iget-boolean v3, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 9
    .line 10
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const-string v5, "source.slot"

    .line 16
    .line 17
    const-wide/16 v6, 0x10

    .line 18
    .line 19
    invoke-direct {v4, p0, v5, v6, v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    const-string v6, "b"

    .line 32
    .line 33
    const-string v7, "a"

    .line 34
    .line 35
    if-nez p1, :cond_4e

    .line 36
    .line 37
    filled-new-array {v7, v6}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    invoke-static {v8}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    invoke-interface {v8, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-eqz v8, :cond_4e

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/DeviceInfo;->getOtherSlot()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {v8, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-eqz v8, :cond_4e

    .line 60
    .line 61
    if-eqz v3, :cond_4e

    .line 62
    .line 63
    invoke-static {v1, p2}, Lcom/xuannguyen/cmtoppo/DeviceKt;->bootStateAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_4e

    .line 68
    .line 69
    iget-object v8, p2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->targetFingerprint:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-eqz v8, :cond_4e

    .line 76
    .line 77
    const/4 v8, 0x1

    .line 78
    goto :goto_4f

    .line 79
    :cond_4e
    const/4 v8, 0x0

    .line 80
    :goto_4f
    if-nez v8, :cond_88

    .line 81
    .line 82
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    filled-new-array {v7, v6}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-static {v6}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-interface {v6, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-eqz v6, :cond_82

    .line 101
    .line 102
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 103
    .line 104
    invoke-static {v6, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-eqz v5, :cond_82

    .line 109
    .line 110
    if-eqz v3, :cond_82

    .line 111
    .line 112
    invoke-static {v1, p2}, Lcom/xuannguyen/cmtoppo/DeviceKt;->bootStateAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-eqz v3, :cond_82

    .line 117
    .line 118
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->kernel:Ljava/lang/String;

    .line 119
    .line 120
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {p2, v2, v3, v5, v1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->matches(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_82

    .line 129
    .line 130
    goto :goto_88

    .line 131
    :cond_82
    const-string p0, "CMT_SPACE_PRESERVATION_SOURCE_BOOT"

    .line 132
    .line 133
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-object v0

    .line 137
    :cond_88
    :goto_88
    invoke-direct {v4, p0, p2, p1, v8}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->preservation(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZZ)Lorg/json/JSONObject;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    const/4 p1, 0x2

    .line 142
    invoke-static {v4, p0, v0, p1, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/Object;Ljava/io/FileDescriptor;ILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 146
    .line 147
    return-object p0
.end method

.method private static final main$lambda$79(Ljava/lang/String;)Z
    .registers 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    xor-int/lit8 p0, p0, 0x1

    .line 9
    .line 10
    return p0
.end method

.method private static final main$lambda$84(Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .registers 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method private final nonce()Ljava/lang/String;
    .registers 8

    .line 1
    const/16 p0, 0x20

    .line 2
    .line 3
    new-array p0, p0, [B

    .line 4
    .line 5
    new-instance v0, Ljava/security/SecureRandom;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, ""

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 21
    .line 22
    .line 23
    array-length v2, p0

    .line 24
    const/4 v3, 0x0

    .line 25
    move v4, v3

    .line 26
    :goto_19
    if-ge v3, v2, :cond_2e

    .line 27
    .line 28
    aget-byte v5, p0, v3

    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    add-int/2addr v4, v6

    .line 32
    if-le v4, v6, :cond_24

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 35
    .line 36
    .line 37
    :cond_24
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->nonce$lambda$1(B)Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 42
    .line 43
    .line 44
    add-int/lit8 v3, v3, 0x1

    .line 45
    .line 46
    goto :goto_19

    .line 47
    :cond_2e
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method private static final nonce$lambda$1(B)Ljava/lang/CharSequence;
    .registers 2

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "%02x"

    .line 17
    .line 18
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private final observe(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .registers 63

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    move-object/from16 v9, p3

    .line 8
    .line 9
    const-string v10, "deSha256"

    .line 10
    .line 11
    const-string v11, "userId"

    .line 12
    .line 13
    sget-object v12, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 14
    .line 15
    invoke-direct/range {p0 .. p2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 16
    .line 17
    .line 18
    move-result-object v13

    .line 19
    new-instance v14, Lorg/json/JSONObject;

    .line 20
    .line 21
    const-string v0, "users.prepared.json"

    .line 22
    .line 23
    const-wide/32 v3, 0x200000

    .line 24
    .line 25
    .line 26
    invoke-direct {v1, v2, v0, v3, v4}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-direct {v14, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2, v14, v13}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBindingAllowingPriorObserver$app(Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 37
    .line 38
    .line 39
    move-result v15

    .line 40
    new-instance v3, Lorg/json/JSONArray;

    .line 41
    .line 42
    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v0, "snapshot"

    .line 46
    .line 47
    invoke-virtual {v14, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 52
    .line 53
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    iget-object v6, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v7, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 60
    .line 61
    move-object/from16 v16, v12

    .line 62
    .line 63
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 64
    .line 65
    .line 66
    move-result v12

    .line 67
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    sget-object v17, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move-object/from16 v17, v3

    .line 77
    .line 78
    iget-object v3, v8, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 79
    .line 80
    const/16 v18, 0x0

    .line 81
    .line 82
    move/from16 v19, v15

    .line 83
    .line 84
    const-string v15, "Required value was null."

    .line 85
    .line 86
    if-eqz v3, :cond_8d6

    .line 87
    .line 88
    invoke-static {v4, v3, v5, v12, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->classify(Lorg/json/JSONObject;Lorg/json/JSONObject;ZZZ)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    const-string v3, "inventorySha256"

    .line 92
    .line 93
    invoke-virtual {v14, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    move/from16 v20, v5

    .line 98
    .line 99
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    move/from16 v21, v12

    .line 104
    .line 105
    sget-object v12, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 106
    .line 107
    invoke-virtual {v5, v12}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_8d0

    .line 123
    .line 124
    :try_start_7b
    invoke-static {v4, v9, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requireSameIdentity(Lorg/json/JSONObject;Lorg/json/JSONObject;Z)V
    :try_end_7e
    .catchall {:try_start_7b .. :try_end_7e} :catchall_81

    .line 125
    .line 126
    .line 127
    move-object/from16 v12, v16

    .line 128
    .line 129
    goto :goto_87

    .line 130
    :catchall_81
    move-exception v0

    .line 131
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    move-object v12, v0

    .line 136
    :goto_87
    const-string v3, "users"

    .line 137
    .line 138
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    move-object/from16 v22, v15

    .line 147
    .line 148
    move-object/from16 v24, v10

    .line 149
    .line 150
    const/4 v15, 0x0

    .line 151
    :goto_96
    const-string v10, "observerApkSha256"

    .line 152
    .line 153
    move-object/from16 v25, v11

    .line 154
    .line 155
    const-string v11, "probeApkSha256"

    .line 156
    .line 157
    if-ge v15, v5, :cond_89a

    .line 158
    .line 159
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    move-object/from16 v26, v4

    .line 164
    .line 165
    invoke-virtual {v0, v15}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    const-string v0, "id"

    .line 170
    .line 171
    move/from16 v27, v5

    .line 172
    .line 173
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    invoke-static {v5, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(ILjava/lang/String;)Lorg/json/JSONObject;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    move-object/from16 v28, v3

    .line 182
    .line 183
    const-string v3, "serial"

    .line 184
    .line 185
    move-object/from16 v29, v14

    .line 186
    .line 187
    move/from16 v30, v15

    .line 188
    .line 189
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 190
    .line 191
    .line 192
    move-result-wide v14

    .line 193
    invoke-virtual {v0, v3, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    const-string v14, "kind"

    .line 198
    .line 199
    invoke-virtual {v4, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-virtual {v0, v14, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    const-string v3, "packageScope"

    .line 208
    .line 209
    invoke-virtual {v0, v3, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 210
    .line 211
    .line 212
    move-result-object v15

    .line 213
    new-instance v0, Lorg/json/JSONObject;

    .line 214
    .line 215
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 216
    .line 217
    .line 218
    instance-of v3, v12, Lkotlin/Result$Failure;

    .line 219
    .line 220
    move-object/from16 v31, v12

    .line 221
    .line 222
    const-string v12, "PASSED"

    .line 223
    .line 224
    move-object/from16 v32, v12

    .line 225
    .line 226
    const-string v12, "FAILED"

    .line 227
    .line 228
    move/from16 v33, v3

    .line 229
    .line 230
    if-nez v3, :cond_ec

    .line 231
    .line 232
    move-object/from16 v3, v32

    .line 233
    .line 234
    :goto_e9
    move-object/from16 v34, v10

    .line 235
    .line 236
    goto :goto_ee

    .line 237
    :cond_ec
    move-object v3, v12

    .line 238
    goto :goto_e9

    .line 239
    :goto_ee
    const-string v10, "identity"

    .line 240
    .line 241
    invoke-virtual {v0, v10, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    const-string v10, "packages"

    .line 246
    .line 247
    const-string v3, "UNOBSERVED"

    .line 248
    .line 249
    invoke-virtual {v0, v10, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    move-object/from16 v35, v7

    .line 254
    .line 255
    const-string v36, ""

    .line 256
    .line 257
    const-string v7, "unlocked"

    .line 258
    .line 259
    const/16 v38, 0x1

    .line 260
    .line 261
    move-object/from16 v39, v11

    .line 262
    .line 263
    const-string v11, "DORMANT_SECONDARY"

    .line 264
    .line 265
    move-object/from16 v40, v13

    .line 266
    .line 267
    const-string v13, "NOT_REQUIRED"

    .line 268
    .line 269
    const-string v8, "STOPPED_SECONDARY"

    .line 270
    .line 271
    move-object/from16 v41, v12

    .line 272
    .line 273
    const-string v12, "PRESERVED_SYSTEM_SPACE"

    .line 274
    .line 275
    if-nez v33, :cond_263

    .line 276
    .line 277
    const-string v0, "protectedPackageIdentities"

    .line 278
    .line 279
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 280
    .line 281
    .line 282
    move-result v42

    .line 283
    move-object/from16 v43, v3

    .line 284
    .line 285
    invoke-virtual {v4, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    if-eqz v3, :cond_12b

    .line 294
    .line 295
    invoke-virtual {v2, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 296
    .line 297
    .line 298
    goto/16 :goto_265

    .line 299
    .line 300
    :cond_12b
    invoke-virtual {v4, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    invoke-static {v3, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v3

    .line 308
    if-nez v3, :cond_14f

    .line 309
    .line 310
    invoke-virtual {v4, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-static {v3, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v3

    .line 318
    if-eqz v3, :cond_157

    .line 319
    .line 320
    const-string v3, "systemSpace"

    .line 321
    .line 322
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 323
    .line 324
    .line 325
    move-result v3

    .line 326
    if-nez v3, :cond_14f

    .line 327
    .line 328
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 329
    .line 330
    invoke-static/range {v35 .. v35}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8(Lorg/json/JSONObject;)Z

    .line 331
    .line 332
    .line 333
    move-result v3

    .line 334
    if-eqz v3, :cond_157

    .line 335
    .line 336
    :cond_14f
    move-object/from16 v44, v6

    .line 337
    .line 338
    move-object/from16 v45, v7

    .line 339
    .line 340
    const/16 v6, 0x200

    .line 341
    .line 342
    goto/16 :goto_1ee

    .line 343
    .line 344
    :cond_157
    if-eqz v42, :cond_171

    .line 345
    .line 346
    :try_start_159
    const-string v0, "packageRetentionPolicy"

    .line 347
    .line 348
    invoke-virtual {v4, v0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 353
    .line 354
    .line 355
    invoke-direct {v1, v9, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 360
    .line 361
    .line 362
    move-result v3

    .line 363
    invoke-static {v5, v0, v3}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->packageIdentities(ILjava/lang/String;Z)Ljava/util/Set;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    goto :goto_178

    .line 368
    :catchall_16f
    move-exception v0

    .line 369
    goto :goto_174

    .line 370
    :cond_171
    sget-object v0, Lkotlin/collections/EmptySet;->INSTANCE:Lkotlin/collections/EmptySet;
    :try_end_173
    .catchall {:try_start_159 .. :try_end_173} :catchall_16f

    .line 371
    .line 372
    goto :goto_178

    .line 373
    :goto_174
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    :goto_178
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 378
    .line 379
    move/from16 v44, v3

    .line 380
    .line 381
    const-string v3, "packageError"

    .line 382
    .line 383
    if-nez v44, :cond_1e1

    .line 384
    .line 385
    :try_start_180
    sget-object v44, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;
    :try_end_182
    .catchall {:try_start_180 .. :try_end_182} :catchall_1a9

    .line 386
    .line 387
    move-object/from16 v44, v6

    .line 388
    .line 389
    :try_start_184
    invoke-direct {v1, v9, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 390
    .line 391
    .line 392
    move-result-object v6

    .line 393
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_18b
    .catchall {:try_start_184 .. :try_end_18b} :catchall_1a5

    .line 394
    .line 395
    .line 396
    move-object/from16 v45, v7

    .line 397
    .line 398
    :try_start_18d
    instance-of v7, v0, Lkotlin/Result$Failure;

    .line 399
    .line 400
    if-eqz v7, :cond_193

    .line 401
    .line 402
    move-object/from16 v0, v18

    .line 403
    .line 404
    :cond_193
    move-object v7, v0

    .line 405
    check-cast v7, Ljava/util/Set;

    .line 406
    .line 407
    if-eqz v42, :cond_199

    .line 408
    .line 409
    goto :goto_19b

    .line 410
    :cond_199
    move-object/from16 v0, v18

    .line 411
    .line 412
    :goto_19b
    check-cast v0, Ljava/util/Set;

    .line 413
    .line 414
    invoke-static {v4, v6, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requirePrivatePackageRow(Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Set;)V
    :try_end_1a0
    .catchall {:try_start_18d .. :try_end_1a0} :catchall_1a3

    .line 415
    .line 416
    .line 417
    move-object/from16 v0, v16

    .line 418
    .line 419
    goto :goto_1b1

    .line 420
    :catchall_1a3
    move-exception v0

    .line 421
    goto :goto_1ad

    .line 422
    :catchall_1a5
    move-exception v0

    .line 423
    :goto_1a6
    move-object/from16 v45, v7

    .line 424
    .line 425
    goto :goto_1ad

    .line 426
    :catchall_1a9
    move-exception v0

    .line 427
    move-object/from16 v44, v6

    .line 428
    .line 429
    goto :goto_1a6

    .line 430
    :goto_1ad
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    :goto_1b1
    instance-of v6, v0, Lkotlin/Result$Failure;

    .line 435
    .line 436
    if-nez v6, :cond_1b8

    .line 437
    .line 438
    move-object/from16 v6, v32

    .line 439
    .line 440
    goto :goto_1bf

    .line 441
    :cond_1b8
    if-eqz v42, :cond_1bd

    .line 442
    .line 443
    move-object/from16 v6, v41

    .line 444
    .line 445
    goto :goto_1bf

    .line 446
    :cond_1bd
    move-object/from16 v6, v43

    .line 447
    .line 448
    :goto_1bf
    invoke-virtual {v2, v10, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 449
    .line 450
    .line 451
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    if-eqz v0, :cond_269

    .line 456
    .line 457
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 458
    .line 459
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    if-nez v0, :cond_1d2

    .line 464
    .line 465
    move-object/from16 v0, v36

    .line 466
    .line 467
    :cond_1d2
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    const/16 v6, 0x200

    .line 472
    .line 473
    invoke-static {v6, v0}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    invoke-virtual {v15, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 478
    .line 479
    .line 480
    goto/16 :goto_269

    .line 481
    .line 482
    :cond_1e1
    move-object/from16 v44, v6

    .line 483
    .line 484
    move-object/from16 v45, v7

    .line 485
    .line 486
    const/16 v6, 0x200

    .line 487
    .line 488
    const-string v0, "CMT_USERS_PACKAGE_METADATA_UNOBSERVED"

    .line 489
    .line 490
    invoke-virtual {v15, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 491
    .line 492
    .line 493
    goto/16 :goto_269

    .line 494
    .line 495
    :goto_1ee
    invoke-direct {v1, v9, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 496
    .line 497
    .line 498
    move-result-object v3

    .line 499
    invoke-virtual {v4, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v7

    .line 503
    invoke-static {v7, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    move-result v7

    .line 507
    if-eqz v7, :cond_242

    .line 508
    .line 509
    if-eqz v21, :cond_242

    .line 510
    .line 511
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 516
    .line 517
    .line 518
    move-result v7

    .line 519
    const/4 v6, 0x0

    .line 520
    invoke-static {v6, v7}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 521
    .line 522
    .line 523
    move-result-object v7

    .line 524
    new-instance v6, Ljava/util/ArrayList;

    .line 525
    .line 526
    move-object/from16 v42, v7

    .line 527
    .line 528
    invoke-static/range {v42 .. v42}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 529
    .line 530
    .line 531
    move-result v7

    .line 532
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 533
    .line 534
    .line 535
    invoke-virtual/range {v42 .. v42}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 536
    .line 537
    .line 538
    move-result-object v7

    .line 539
    move-object/from16 v42, v7

    .line 540
    .line 541
    :goto_21c
    move-object/from16 v7, v42

    .line 542
    .line 543
    check-cast v7, Lkotlin/ranges/IntProgressionIterator;

    .line 544
    .line 545
    move-object/from16 v46, v13

    .line 546
    .line 547
    iget-boolean v13, v7, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 548
    .line 549
    if-eqz v13, :cond_22c

    .line 550
    .line 551
    invoke-static {v7, v0, v6}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 552
    .line 553
    .line 554
    move-object/from16 v13, v46

    .line 555
    .line 556
    goto :goto_21c

    .line 557
    :cond_22c
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    :try_start_230
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 562
    .line 563
    invoke-static {v4, v3, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requirePrivatePackageRow(Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Set;)V
    :try_end_235
    .catchall {:try_start_230 .. :try_end_235} :catchall_238

    .line 564
    .line 565
    .line 566
    move-object/from16 v0, v16

    .line 567
    .line 568
    goto :goto_23d

    .line 569
    :catchall_238
    move-exception v0

    .line 570
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    :goto_23d
    instance-of v0, v0, Lkotlin/Result$Failure;

    .line 575
    .line 576
    xor-int/lit8 v0, v0, 0x1

    .line 577
    .line 578
    goto :goto_258

    .line 579
    :cond_242
    move-object/from16 v46, v13

    .line 580
    .line 581
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 582
    .line 583
    .line 584
    move-result-object v6

    .line 585
    invoke-virtual {v6}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v6

    .line 589
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    :goto_258
    if-eqz v0, :cond_25d

    .line 602
    .line 603
    move-object/from16 v0, v32

    .line 604
    .line 605
    goto :goto_25f

    .line 606
    :cond_25d
    move-object/from16 v0, v41

    .line 607
    .line 608
    :goto_25f
    invoke-virtual {v2, v10, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 609
    .line 610
    .line 611
    goto :goto_26b

    .line 612
    :cond_263
    move-object/from16 v43, v3

    .line 613
    .line 614
    :goto_265
    move-object/from16 v44, v6

    .line 615
    .line 616
    move-object/from16 v45, v7

    .line 617
    .line 618
    :cond_269
    :goto_269
    move-object/from16 v46, v13

    .line 619
    .line 620
    :goto_26b
    const-string v13, "de"

    .line 621
    .line 622
    const-string v3, "ce"

    .line 623
    .line 624
    const-string v6, "canary"

    .line 625
    .line 626
    const-string v7, "existing_key"

    .line 627
    .line 628
    filled-new-array {v13, v3, v6, v7}, [Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    :goto_27f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 641
    .line 642
    .line 643
    move-result v42

    .line 644
    if-eqz v42, :cond_29b

    .line 645
    .line 646
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v42

    .line 650
    move-object/from16 v47, v0

    .line 651
    .line 652
    move-object/from16 v0, v42

    .line 653
    .line 654
    check-cast v0, Ljava/lang/String;

    .line 655
    .line 656
    move-object/from16 v42, v3

    .line 657
    .line 658
    move-object/from16 v3, v43

    .line 659
    .line 660
    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 661
    .line 662
    .line 663
    move-object/from16 v3, v42

    .line 664
    .line 665
    move-object/from16 v0, v47

    .line 666
    .line 667
    goto :goto_27f

    .line 668
    :cond_29b
    move-object/from16 v42, v3

    .line 669
    .line 670
    const-string v3, "Check failed."

    .line 671
    .line 672
    move-object/from16 v43, v10

    .line 673
    .line 674
    const-string v10, "DORMANT"

    .line 675
    .line 676
    if-nez v33, :cond_6ab

    .line 677
    .line 678
    filled-new-array {v10, v11, v12, v8}, [Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v0

    .line 682
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 683
    .line 684
    .line 685
    move-result-object v0

    .line 686
    move-object/from16 v47, v3

    .line 687
    .line 688
    invoke-virtual {v4, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object v3

    .line 692
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 693
    .line 694
    .line 695
    move-result v0

    .line 696
    if-nez v0, :cond_691

    .line 697
    .line 698
    invoke-direct {v1, v9, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 699
    .line 700
    .line 701
    move-result-object v0

    .line 702
    const-string v3, "cmtInstalled"

    .line 703
    .line 704
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 705
    .line 706
    .line 707
    move-result v3

    .line 708
    move-object/from16 v48, v4

    .line 709
    .line 710
    const-string v4, "error"

    .line 711
    .line 712
    if-nez v3, :cond_2fe

    .line 713
    .line 714
    const-string v0, "CMT_USERS_PROBE_REMOVED"

    .line 715
    .line 716
    invoke-virtual {v15, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 717
    .line 718
    .line 719
    move-object/from16 v3, v41

    .line 720
    .line 721
    invoke-virtual {v2, v6, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 722
    .line 723
    .line 724
    move-result-object v0

    .line 725
    invoke-virtual {v0, v7, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 726
    .line 727
    .line 728
    move-object v9, v2

    .line 729
    move-object v4, v7

    .line 730
    move-object/from16 v54, v8

    .line 731
    .line 732
    move-object/from16 v23, v10

    .line 733
    .line 734
    move-object v7, v14

    .line 735
    move-object v10, v15

    .line 736
    move-object/from16 v55, v17

    .line 737
    .line 738
    move-object/from16 v14, v25

    .line 739
    .line 740
    move-object/from16 v39, v28

    .line 741
    .line 742
    move-object/from16 v50, v35

    .line 743
    .line 744
    move-object/from16 v15, v42

    .line 745
    .line 746
    move-object/from16 v57, v45

    .line 747
    .line 748
    const/16 v42, 0x0

    .line 749
    .line 750
    move-object/from16 v2, p1

    .line 751
    .line 752
    move-object v8, v3

    .line 753
    move-object/from16 v17, v11

    .line 754
    .line 755
    move-object/from16 v28, v12

    .line 756
    .line 757
    move-object/from16 v11, v40

    .line 758
    .line 759
    move-object/from16 v3, v48

    .line 760
    .line 761
    move v12, v5

    .line 762
    move-object v5, v6

    .line 763
    move-object/from16 v6, v47

    .line 764
    .line 765
    goto/16 :goto_6d2

    .line 766
    .line 767
    :cond_2fe
    move-object/from16 v3, v41

    .line 768
    .line 769
    const-string v1, "running"

    .line 770
    .line 771
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 772
    .line 773
    .line 774
    move-result v0

    .line 775
    if-eqz v0, :cond_66a

    .line 776
    .line 777
    :try_start_308
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 778
    .line 779
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v0

    .line 783
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 784
    .line 785
    .line 786
    move-object/from16 v1, p2

    .line 787
    .line 788
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->isArchivedSpaceTrial(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z

    .line 789
    .line 790
    .line 791
    move-result v0
    :try_end_317
    .catch Ljava/lang/Exception; {:try_start_308 .. :try_end_317} :catch_5c5

    .line 792
    move-object/from16 v41, v4

    .line 793
    .line 794
    const-string v4, "users."

    .line 795
    .line 796
    if-eqz v0, :cond_3a0

    .line 797
    .line 798
    move-object/from16 v49, v39

    .line 799
    .line 800
    move-object/from16 v39, v7

    .line 801
    .line 802
    move-object/from16 v7, v49

    .line 803
    .line 804
    move-object/from16 v49, v6

    .line 805
    .line 806
    move-object/from16 v6, v40

    .line 807
    .line 808
    move/from16 v40, v0

    .line 809
    .line 810
    :try_start_329
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v0

    .line 814
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_330
    .catch Ljava/lang/Exception; {:try_start_329 .. :try_end_330} :catch_397

    .line 815
    .line 816
    .line 817
    move-object/from16 v1, v35

    .line 818
    .line 819
    move-object/from16 v35, v2

    .line 820
    .line 821
    move-object v2, v1

    .line 822
    move-object/from16 v1, p1

    .line 823
    .line 824
    :try_start_337
    invoke-static {v1, v5, v0, v2}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->archivedProbeRequest(Ljava/io/File;ILjava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    move-object/from16 v54, v8

    .line 829
    .line 830
    move-object/from16 v23, v10

    .line 831
    .line 832
    move-object/from16 v37, v15

    .line 833
    .line 834
    move-object/from16 v55, v17

    .line 835
    .line 836
    move-object/from16 v9, v35

    .line 837
    .line 838
    move-object/from16 v56, v41

    .line 839
    .line 840
    move-object/from16 v15, v42

    .line 841
    .line 842
    move-object/from16 v57, v45

    .line 843
    .line 844
    move-object/from16 v58, v49

    .line 845
    .line 846
    const/16 v42, 0x0

    .line 847
    .line 848
    move-object v10, v2

    .line 849
    move-object/from16 v41, v3

    .line 850
    .line 851
    move-object v8, v4

    .line 852
    move-object/from16 v17, v11

    .line 853
    .line 854
    move-object/from16 v35, v14

    .line 855
    .line 856
    move-object/from16 v49, v39

    .line 857
    .line 858
    move-object v2, v1

    .line 859
    move-object v11, v6

    .line 860
    move-object v14, v7

    .line 861
    move-object/from16 v39, v28

    .line 862
    .line 863
    move-object/from16 v1, p0

    .line 864
    .line 865
    move-object/from16 v28, v12

    .line 866
    .line 867
    move v12, v5

    .line 868
    goto/16 :goto_40a

    .line 869
    .line 870
    :catch_365
    move-exception v0

    .line 871
    :goto_366
    move-object/from16 v50, v2

    .line 872
    .line 873
    move-object/from16 v54, v8

    .line 874
    .line 875
    move-object/from16 v23, v10

    .line 876
    .line 877
    move-object/from16 v37, v15

    .line 878
    .line 879
    move-object/from16 v55, v17

    .line 880
    .line 881
    move-object/from16 v7, v32

    .line 882
    .line 883
    move-object/from16 v9, v35

    .line 884
    .line 885
    move-object/from16 v4, v39

    .line 886
    .line 887
    move-object/from16 v56, v41

    .line 888
    .line 889
    move-object/from16 v15, v42

    .line 890
    .line 891
    move-object/from16 v57, v45

    .line 892
    .line 893
    const/16 v42, 0x0

    .line 894
    .line 895
    move-object v2, v1

    .line 896
    move-object/from16 v41, v3

    .line 897
    .line 898
    move-object/from16 v17, v11

    .line 899
    .line 900
    move-object/from16 v35, v14

    .line 901
    .line 902
    move-object/from16 v3, v24

    .line 903
    .line 904
    move-object/from16 v14, v25

    .line 905
    .line 906
    move-object/from16 v39, v28

    .line 907
    .line 908
    move-object/from16 v1, p0

    .line 909
    .line 910
    :goto_38d
    move-object v11, v6

    .line 911
    move-object/from16 v28, v12

    .line 912
    .line 913
    move-object/from16 v6, v47

    .line 914
    .line 915
    move v12, v5

    .line 916
    move-object/from16 v5, v49

    .line 917
    .line 918
    goto/16 :goto_5f4

    .line 919
    .line 920
    :catch_397
    move-exception v0

    .line 921
    move-object/from16 v1, v35

    .line 922
    .line 923
    move-object/from16 v35, v2

    .line 924
    .line 925
    move-object v2, v1

    .line 926
    move-object/from16 v1, p1

    .line 927
    .line 928
    goto :goto_366

    .line 929
    :cond_3a0
    move-object/from16 v1, v35

    .line 930
    .line 931
    move-object/from16 v35, v2

    .line 932
    .line 933
    move-object v2, v1

    .line 934
    move-object/from16 v1, v39

    .line 935
    .line 936
    move-object/from16 v39, v7

    .line 937
    .line 938
    move-object v7, v1

    .line 939
    move-object/from16 v1, p1

    .line 940
    .line 941
    move-object/from16 v49, v6

    .line 942
    .line 943
    move-object/from16 v6, v40

    .line 944
    .line 945
    move/from16 v40, v0

    .line 946
    .line 947
    new-instance v0, Lorg/json/JSONObject;
    :try_end_3b4
    .catch Ljava/lang/Exception; {:try_start_337 .. :try_end_3b4} :catch_365

    .line 948
    .line 949
    :try_start_3b4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 950
    .line 951
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 952
    .line 953
    .line 954
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 955
    .line 956
    .line 957
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
    :try_end_3bf
    .catch Ljava/lang/Exception; {:try_start_3b4 .. :try_end_3bf} :catch_5a7

    .line 958
    .line 959
    .line 960
    move-object/from16 v50, v2

    .line 961
    .line 962
    :try_start_3c1
    const-string v2, ".intent.json"

    .line 963
    .line 964
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 965
    .line 966
    .line 967
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 968
    .line 969
    .line 970
    move-result-object v1
    :try_end_3ca
    .catch Ljava/lang/Exception; {:try_start_3c1 .. :try_end_3ca} :catch_57e

    .line 971
    move-object v2, v6

    .line 972
    const/4 v6, 0x4

    .line 973
    move-object/from16 v51, v7

    .line 974
    .line 975
    const/4 v7, 0x0

    .line 976
    move-object/from16 v53, v4

    .line 977
    .line 978
    move/from16 v52, v5

    .line 979
    .line 980
    const-wide/16 v4, 0x0

    .line 981
    .line 982
    move-object/from16 v54, v8

    .line 983
    .line 984
    move-object/from16 v23, v10

    .line 985
    .line 986
    move-object/from16 v37, v15

    .line 987
    .line 988
    move-object/from16 v55, v17

    .line 989
    .line 990
    move-object/from16 v9, v35

    .line 991
    .line 992
    move-object/from16 v56, v41

    .line 993
    .line 994
    move-object/from16 v15, v42

    .line 995
    .line 996
    move-object/from16 v57, v45

    .line 997
    .line 998
    move-object/from16 v58, v49

    .line 999
    .line 1000
    move-object/from16 v10, v50

    .line 1001
    .line 1002
    move-object/from16 v8, v53

    .line 1003
    .line 1004
    const/16 v42, 0x0

    .line 1005
    .line 1006
    move-object/from16 v41, v3

    .line 1007
    .line 1008
    move-object/from16 v17, v11

    .line 1009
    .line 1010
    move-object/from16 v35, v14

    .line 1011
    .line 1012
    move-object/from16 v49, v39

    .line 1013
    .line 1014
    move-object/from16 v14, v51

    .line 1015
    .line 1016
    move-object v3, v1

    .line 1017
    move-object v11, v2

    .line 1018
    move-object/from16 v39, v28

    .line 1019
    .line 1020
    move-object/from16 v1, p0

    .line 1021
    .line 1022
    move-object/from16 v2, p1

    .line 1023
    .line 1024
    move-object/from16 v28, v12

    .line 1025
    .line 1026
    move/from16 v12, v52

    .line 1027
    .line 1028
    :try_start_403
    invoke-static/range {v1 .. v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v3

    .line 1032
    invoke-direct {v0, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 1033
    .line 1034
    .line 1035
    :goto_40a
    const-string v3, "nonce"

    .line 1036
    .line 1037
    invoke-direct {v1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->nonce()Ljava/lang/String;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v4

    .line 1041
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v0
    :try_end_414
    .catch Ljava/lang/Exception; {:try_start_403 .. :try_end_414} :catch_439

    .line 1045
    const-string v3, "CMT_USERS_PROBE_CODE_CHANGED"

    .line 1046
    .line 1047
    if-eqz v40, :cond_44a

    .line 1048
    .line 1049
    :try_start_418
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1050
    .line 1051
    .line 1052
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->requireOriginal(Lorg/json/JSONObject;)V

    .line 1053
    .line 1054
    .line 1055
    move-object/from16 v4, v34

    .line 1056
    .line 1057
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v4

    .line 1061
    invoke-virtual {v11, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v5

    .line 1065
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1066
    .line 1067
    .line 1068
    move-result v4

    .line 1069
    if-eqz v4, :cond_433

    .line 1070
    .line 1071
    move-object/from16 v14, v25

    .line 1072
    .line 1073
    move-object/from16 v5, v29

    .line 1074
    .line 1075
    goto :goto_479

    .line 1076
    :cond_433
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1077
    .line 1078
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1079
    .line 1080
    .line 1081
    throw v0
    :try_end_439
    .catch Ljava/lang/Exception; {:try_start_418 .. :try_end_439} :catch_439

    .line 1082
    :catch_439
    move-exception v0

    .line 1083
    :goto_43a
    move-object/from16 v50, v10

    .line 1084
    .line 1085
    move-object/from16 v3, v24

    .line 1086
    .line 1087
    move-object/from16 v14, v25

    .line 1088
    .line 1089
    :goto_440
    move-object/from16 v7, v32

    .line 1090
    .line 1091
    move-object/from16 v6, v47

    .line 1092
    .line 1093
    move-object/from16 v4, v49

    .line 1094
    .line 1095
    move-object/from16 v5, v58

    .line 1096
    .line 1097
    goto/16 :goto_5f4

    .line 1098
    .line 1099
    :cond_44a
    if-eqz v19, :cond_476

    .line 1100
    .line 1101
    :try_start_44c
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v4
    :try_end_450
    .catch Ljava/lang/Exception; {:try_start_44c .. :try_end_450} :catch_472

    .line 1105
    move-object/from16 v5, v29

    .line 1106
    .line 1107
    :try_start_452
    invoke-virtual {v5, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v6

    .line 1111
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1112
    .line 1113
    .line 1114
    move-result v4

    .line 1115
    if-eqz v4, :cond_46c

    .line 1116
    .line 1117
    const-string v3, "updatedObserverApkSha256"

    .line 1118
    .line 1119
    invoke-virtual {v11, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v4

    .line 1123
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1124
    .line 1125
    .line 1126
    :goto_465
    move-object/from16 v14, v25

    .line 1127
    .line 1128
    goto :goto_479

    .line 1129
    :catch_468
    move-exception v0

    .line 1130
    move-object/from16 v29, v5

    .line 1131
    .line 1132
    goto :goto_43a

    .line 1133
    :cond_46c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1134
    .line 1135
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1136
    .line 1137
    .line 1138
    throw v0
    :try_end_472
    .catch Ljava/lang/Exception; {:try_start_452 .. :try_end_472} :catch_468

    .line 1139
    :catch_472
    move-exception v0

    .line 1140
    move-object/from16 v5, v29

    .line 1141
    .line 1142
    goto :goto_43a

    .line 1143
    :cond_476
    move-object/from16 v5, v29

    .line 1144
    .line 1145
    goto :goto_465

    .line 1146
    :goto_479
    :try_start_479
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1147
    .line 1148
    .line 1149
    move-result v3

    .line 1150
    if-ne v3, v12, :cond_568

    .line 1151
    .line 1152
    const-string v3, "observe"

    .line 1153
    .line 1154
    invoke-direct {v1, v3, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->probe(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v3

    .line 1158
    if-eqz v40, :cond_499

    .line 1159
    .line 1160
    invoke-static {v2, v12, v10}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->archivedExpectedProof(Ljava/io/File;ILorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v4

    .line 1164
    move-object v8, v3

    .line 1165
    move-object/from16 v29, v5

    .line 1166
    .line 1167
    move-object/from16 v50, v10

    .line 1168
    .line 1169
    goto :goto_4c6

    .line 1170
    :catch_491
    move-exception v0

    .line 1171
    move-object/from16 v29, v5

    .line 1172
    .line 1173
    move-object/from16 v50, v10

    .line 1174
    .line 1175
    :goto_496
    move-object/from16 v3, v24

    .line 1176
    .line 1177
    goto :goto_440

    .line 1178
    :cond_499
    new-instance v4, Lorg/json/JSONObject;

    .line 1179
    .line 1180
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1181
    .line 1182
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1186
    .line 1187
    .line 1188
    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1189
    .line 1190
    .line 1191
    const-string v7, ".proof.json"

    .line 1192
    .line 1193
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1194
    .line 1195
    .line 1196
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v6
    :try_end_4af
    .catch Ljava/lang/Exception; {:try_start_479 .. :try_end_4af} :catch_491

    .line 1200
    move-object v7, v3

    .line 1201
    move-object v3, v6

    .line 1202
    const/4 v6, 0x4

    .line 1203
    move-object v8, v7

    .line 1204
    const/4 v7, 0x0

    .line 1205
    move-object/from16 v25, v4

    .line 1206
    .line 1207
    move-object/from16 v29, v5

    .line 1208
    .line 1209
    const-wide/16 v4, 0x0

    .line 1210
    .line 1211
    move-object/from16 v50, v10

    .line 1212
    .line 1213
    move-object/from16 v10, v25

    .line 1214
    .line 1215
    :try_start_4be
    invoke-static/range {v1 .. v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v3

    .line 1219
    invoke-direct {v10, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 1220
    .line 1221
    .line 1222
    move-object v4, v10

    .line 1223
    :goto_4c6
    const-string v3, "binding"

    .line 1224
    .line 1225
    invoke-virtual {v8, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v3

    .line 1229
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->binding(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v5

    .line 1233
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1234
    .line 1235
    .line 1236
    move-result v3
    :try_end_4d4
    .catch Ljava/lang/Exception; {:try_start_4be .. :try_end_4d4} :catch_565

    .line 1237
    if-eqz v3, :cond_54d

    .line 1238
    .line 1239
    :try_start_4d6
    invoke-virtual {v8, v14}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1240
    .line 1241
    .line 1242
    move-result v3
    :try_end_4da
    .catch Ljava/lang/Exception; {:try_start_4d6 .. :try_end_4da} :catch_556

    .line 1243
    if-ne v3, v12, :cond_54d

    .line 1244
    .line 1245
    move-object/from16 v3, v24

    .line 1246
    .line 1247
    :try_start_4de
    invoke-virtual {v8, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v5

    .line 1251
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v6

    .line 1255
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1256
    .line 1257
    .line 1258
    move-result v5

    .line 1259
    if-eqz v5, :cond_4ef

    .line 1260
    .line 1261
    move-object/from16 v5, v32

    .line 1262
    .line 1263
    goto :goto_4f1

    .line 1264
    :cond_4ef
    move-object/from16 v5, v41

    .line 1265
    .line 1266
    :goto_4f1
    invoke-virtual {v9, v13, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1267
    .line 1268
    .line 1269
    const-string v5, "state"

    .line 1270
    .line 1271
    invoke-virtual {v8, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v5

    .line 1275
    const-string v6, "READY"

    .line 1276
    .line 1277
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1278
    .line 1279
    .line 1280
    move-result v5

    .line 1281
    if-eqz v5, :cond_548

    .line 1282
    .line 1283
    invoke-static {v0, v8, v4}, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->verify(Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V
    :try_end_505
    .catch Ljava/lang/Exception; {:try_start_4de .. :try_end_505} :catch_540

    .line 1284
    .line 1285
    .line 1286
    move-object/from16 v4, v49

    .line 1287
    .line 1288
    move-object/from16 v5, v58

    .line 1289
    .line 1290
    :try_start_509
    filled-new-array {v15, v5, v4}, [Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v0

    .line 1294
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v0

    .line 1298
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v0

    .line 1302
    :goto_515
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1303
    .line 1304
    .line 1305
    move-result v6

    .line 1306
    if-eqz v6, :cond_532

    .line 1307
    .line 1308
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1309
    .line 1310
    .line 1311
    move-result-object v6

    .line 1312
    check-cast v6, Ljava/lang/String;
    :try_end_521
    .catch Ljava/lang/Exception; {:try_start_509 .. :try_end_521} :catch_52e

    .line 1313
    .line 1314
    move-object/from16 v7, v32

    .line 1315
    .line 1316
    :try_start_523
    invoke-virtual {v9, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1317
    .line 1318
    .line 1319
    move-object/from16 v32, v7

    .line 1320
    .line 1321
    goto :goto_515

    .line 1322
    :catch_529
    move-exception v0

    .line 1323
    :goto_52a
    move-object/from16 v6, v47

    .line 1324
    .line 1325
    goto/16 :goto_5f4

    .line 1326
    .line 1327
    :catch_52e
    move-exception v0

    .line 1328
    move-object/from16 v7, v32

    .line 1329
    .line 1330
    goto :goto_52a

    .line 1331
    :cond_532
    :goto_532
    move-object/from16 v24, v3

    .line 1332
    .line 1333
    move-object/from16 v7, v35

    .line 1334
    .line 1335
    move-object/from16 v10, v37

    .line 1336
    .line 1337
    move-object/from16 v8, v41

    .line 1338
    .line 1339
    move-object/from16 v6, v47

    .line 1340
    .line 1341
    :goto_53c
    move-object/from16 v3, v48

    .line 1342
    .line 1343
    goto/16 :goto_6d2

    .line 1344
    .line 1345
    :catch_540
    move-exception v0

    .line 1346
    :goto_541
    move-object/from16 v7, v32

    .line 1347
    .line 1348
    move-object/from16 v4, v49

    .line 1349
    .line 1350
    move-object/from16 v5, v58

    .line 1351
    .line 1352
    goto :goto_52a

    .line 1353
    :cond_548
    move-object/from16 v4, v49

    .line 1354
    .line 1355
    move-object/from16 v5, v58

    .line 1356
    .line 1357
    goto :goto_532

    .line 1358
    :cond_54d
    move-object/from16 v3, v24

    .line 1359
    .line 1360
    move-object/from16 v7, v32

    .line 1361
    .line 1362
    move-object/from16 v4, v49

    .line 1363
    .line 1364
    move-object/from16 v5, v58

    .line 1365
    .line 1366
    goto :goto_55a

    .line 1367
    :catch_556
    move-exception v0

    .line 1368
    move-object/from16 v3, v24

    .line 1369
    .line 1370
    goto :goto_541

    .line 1371
    :goto_55a
    new-instance v0, Ljava/lang/IllegalStateException;
    :try_end_55c
    .catch Ljava/lang/Exception; {:try_start_523 .. :try_end_55c} :catch_529

    .line 1372
    .line 1373
    move-object/from16 v6, v47

    .line 1374
    .line 1375
    :try_start_55e
    invoke-direct {v0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1376
    .line 1377
    .line 1378
    throw v0

    .line 1379
    :catch_562
    move-exception v0

    .line 1380
    goto/16 :goto_5f4

    .line 1381
    .line 1382
    :catch_565
    move-exception v0

    .line 1383
    goto/16 :goto_496

    .line 1384
    .line 1385
    :cond_568
    move-object/from16 v29, v5

    .line 1386
    .line 1387
    move-object/from16 v50, v10

    .line 1388
    .line 1389
    move-object/from16 v3, v24

    .line 1390
    .line 1391
    move-object/from16 v7, v32

    .line 1392
    .line 1393
    move-object/from16 v6, v47

    .line 1394
    .line 1395
    move-object/from16 v4, v49

    .line 1396
    .line 1397
    move-object/from16 v5, v58

    .line 1398
    .line 1399
    const-string v0, "CMT_USERS_PROOF_UID"

    .line 1400
    .line 1401
    new-instance v8, Ljava/lang/IllegalStateException;

    .line 1402
    .line 1403
    invoke-direct {v8, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1404
    .line 1405
    .line 1406
    throw v8
    :try_end_57e
    .catch Ljava/lang/Exception; {:try_start_55e .. :try_end_57e} :catch_562

    .line 1407
    :catch_57e
    move-exception v0

    .line 1408
    move-object/from16 v1, p0

    .line 1409
    .line 1410
    move-object/from16 v2, p1

    .line 1411
    .line 1412
    move-object/from16 v54, v8

    .line 1413
    .line 1414
    move-object/from16 v23, v10

    .line 1415
    .line 1416
    move-object/from16 v37, v15

    .line 1417
    .line 1418
    move-object/from16 v55, v17

    .line 1419
    .line 1420
    move-object/from16 v7, v32

    .line 1421
    .line 1422
    move-object/from16 v9, v35

    .line 1423
    .line 1424
    move-object/from16 v4, v39

    .line 1425
    .line 1426
    move-object/from16 v56, v41

    .line 1427
    .line 1428
    move-object/from16 v15, v42

    .line 1429
    .line 1430
    move-object/from16 v57, v45

    .line 1431
    .line 1432
    const/16 v42, 0x0

    .line 1433
    .line 1434
    :goto_599
    move-object/from16 v41, v3

    .line 1435
    .line 1436
    move-object/from16 v17, v11

    .line 1437
    .line 1438
    move-object/from16 v35, v14

    .line 1439
    .line 1440
    move-object/from16 v3, v24

    .line 1441
    .line 1442
    move-object/from16 v14, v25

    .line 1443
    .line 1444
    move-object/from16 v39, v28

    .line 1445
    .line 1446
    goto/16 :goto_38d

    .line 1447
    .line 1448
    :catch_5a7
    move-exception v0

    .line 1449
    move-object/from16 v1, p0

    .line 1450
    .line 1451
    move-object/from16 v50, v2

    .line 1452
    .line 1453
    move-object/from16 v54, v8

    .line 1454
    .line 1455
    move-object/from16 v23, v10

    .line 1456
    .line 1457
    move-object/from16 v37, v15

    .line 1458
    .line 1459
    move-object/from16 v55, v17

    .line 1460
    .line 1461
    move-object/from16 v7, v32

    .line 1462
    .line 1463
    move-object/from16 v9, v35

    .line 1464
    .line 1465
    move-object/from16 v4, v39

    .line 1466
    .line 1467
    move-object/from16 v56, v41

    .line 1468
    .line 1469
    move-object/from16 v15, v42

    .line 1470
    .line 1471
    move-object/from16 v57, v45

    .line 1472
    .line 1473
    const/16 v42, 0x0

    .line 1474
    .line 1475
    move-object/from16 v2, p1

    .line 1476
    .line 1477
    goto :goto_599

    .line 1478
    :catch_5c5
    move-exception v0

    .line 1479
    move-object/from16 v1, p0

    .line 1480
    .line 1481
    move-object v9, v2

    .line 1482
    move-object/from16 v41, v3

    .line 1483
    .line 1484
    move-object/from16 v56, v4

    .line 1485
    .line 1486
    move-object v4, v7

    .line 1487
    move-object/from16 v54, v8

    .line 1488
    .line 1489
    move-object/from16 v23, v10

    .line 1490
    .line 1491
    move-object/from16 v37, v15

    .line 1492
    .line 1493
    move-object/from16 v55, v17

    .line 1494
    .line 1495
    move-object/from16 v3, v24

    .line 1496
    .line 1497
    move-object/from16 v39, v28

    .line 1498
    .line 1499
    move-object/from16 v7, v32

    .line 1500
    .line 1501
    move-object/from16 v50, v35

    .line 1502
    .line 1503
    move-object/from16 v15, v42

    .line 1504
    .line 1505
    move-object/from16 v57, v45

    .line 1506
    .line 1507
    const/16 v42, 0x0

    .line 1508
    .line 1509
    move-object/from16 v2, p1

    .line 1510
    .line 1511
    move-object/from16 v17, v11

    .line 1512
    .line 1513
    move-object/from16 v28, v12

    .line 1514
    .line 1515
    move-object/from16 v35, v14

    .line 1516
    .line 1517
    move-object/from16 v14, v25

    .line 1518
    .line 1519
    move-object/from16 v11, v40

    .line 1520
    .line 1521
    move v12, v5

    .line 1522
    move-object v5, v6

    .line 1523
    goto/16 :goto_52a

    .line 1524
    .line 1525
    :goto_5f4
    new-instance v8, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;

    .line 1526
    .line 1527
    const/16 v10, 0x15

    .line 1528
    .line 1529
    invoke-direct {v8, v10}, Lcom/xuannguyen/cmtoppo/core/RomArchive$$ExternalSyntheticLambda2;-><init>(B)V

    .line 1530
    .line 1531
    .line 1532
    invoke-static {v0, v8}, Lkotlin/sequences/SequencesKt;->generateSequence(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 1533
    .line 1534
    .line 1535
    move-result-object v0

    .line 1536
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->last(Lkotlin/sequences/Sequence;)Ljava/lang/Object;

    .line 1537
    .line 1538
    .line 1539
    move-result-object v0

    .line 1540
    check-cast v0, Ljava/lang/Throwable;

    .line 1541
    .line 1542
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 1543
    .line 1544
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v8

    .line 1548
    if-nez v8, :cond_60e

    .line 1549
    .line 1550
    goto :goto_610

    .line 1551
    :cond_60e
    move-object/from16 v36, v8

    .line 1552
    .line 1553
    :goto_610
    invoke-static/range {v36 .. v36}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v8

    .line 1557
    const/16 v10, 0x200

    .line 1558
    .line 1559
    invoke-static {v10, v8}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v8

    .line 1563
    move-object/from16 v24, v3

    .line 1564
    .line 1565
    move-object/from16 v10, v37

    .line 1566
    .line 1567
    move-object/from16 v3, v56

    .line 1568
    .line 1569
    invoke-virtual {v10, v3, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1570
    .line 1571
    .line 1572
    instance-of v3, v0, Ljava/lang/IllegalArgumentException;

    .line 1573
    .line 1574
    if-nez v3, :cond_638

    .line 1575
    .line 1576
    instance-of v3, v0, Ljava/lang/IllegalStateException;

    .line 1577
    .line 1578
    if-nez v3, :cond_638

    .line 1579
    .line 1580
    instance-of v3, v0, Ljava/security/UnrecoverableKeyException;

    .line 1581
    .line 1582
    if-eqz v3, :cond_630

    .line 1583
    .line 1584
    goto :goto_638

    .line 1585
    :cond_630
    move-object/from16 v32, v7

    .line 1586
    .line 1587
    move-object/from16 v7, v35

    .line 1588
    .line 1589
    move-object/from16 v8, v41

    .line 1590
    .line 1591
    goto/16 :goto_53c

    .line 1592
    .line 1593
    :cond_638
    :goto_638
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1594
    .line 1595
    .line 1596
    move-result-object v0

    .line 1597
    const-string v3, "CMT_USERS_PROVIDER_UNAVAILABLE"

    .line 1598
    .line 1599
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1600
    .line 1601
    .line 1602
    move-result v0

    .line 1603
    if-nez v0, :cond_662

    .line 1604
    .line 1605
    filled-new-array {v15, v5, v4}, [Ljava/lang/String;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v0

    .line 1609
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v0

    .line 1613
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1614
    .line 1615
    .line 1616
    move-result-object v0

    .line 1617
    :goto_650
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1618
    .line 1619
    .line 1620
    move-result v3

    .line 1621
    if-eqz v3, :cond_662

    .line 1622
    .line 1623
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v3

    .line 1627
    check-cast v3, Ljava/lang/String;

    .line 1628
    .line 1629
    move-object/from16 v8, v41

    .line 1630
    .line 1631
    invoke-virtual {v9, v3, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1632
    .line 1633
    .line 1634
    goto :goto_650

    .line 1635
    :cond_662
    move-object/from16 v8, v41

    .line 1636
    .line 1637
    move-object/from16 v32, v7

    .line 1638
    .line 1639
    :goto_666
    move-object/from16 v7, v35

    .line 1640
    .line 1641
    goto/16 :goto_53c

    .line 1642
    .line 1643
    :cond_66a
    move-object/from16 v1, p0

    .line 1644
    .line 1645
    move-object v9, v2

    .line 1646
    move-object v4, v7

    .line 1647
    move-object/from16 v54, v8

    .line 1648
    .line 1649
    move-object/from16 v23, v10

    .line 1650
    .line 1651
    move-object v10, v15

    .line 1652
    move-object/from16 v55, v17

    .line 1653
    .line 1654
    move-object/from16 v39, v28

    .line 1655
    .line 1656
    move-object/from16 v50, v35

    .line 1657
    .line 1658
    move-object/from16 v15, v42

    .line 1659
    .line 1660
    move-object/from16 v57, v45

    .line 1661
    .line 1662
    const/16 v42, 0x0

    .line 1663
    .line 1664
    move-object/from16 v2, p1

    .line 1665
    .line 1666
    move-object v8, v3

    .line 1667
    :goto_682
    move-object/from16 v17, v11

    .line 1668
    .line 1669
    move-object/from16 v28, v12

    .line 1670
    .line 1671
    move-object/from16 v35, v14

    .line 1672
    .line 1673
    move-object/from16 v14, v25

    .line 1674
    .line 1675
    move-object/from16 v11, v40

    .line 1676
    .line 1677
    move v12, v5

    .line 1678
    move-object v5, v6

    .line 1679
    move-object/from16 v6, v47

    .line 1680
    .line 1681
    goto :goto_666

    .line 1682
    :cond_691
    move-object v9, v2

    .line 1683
    move-object/from16 v48, v4

    .line 1684
    .line 1685
    move-object v4, v7

    .line 1686
    move-object/from16 v54, v8

    .line 1687
    .line 1688
    move-object/from16 v23, v10

    .line 1689
    .line 1690
    move-object v10, v15

    .line 1691
    move-object/from16 v55, v17

    .line 1692
    .line 1693
    move-object/from16 v39, v28

    .line 1694
    .line 1695
    move-object/from16 v50, v35

    .line 1696
    .line 1697
    move-object/from16 v8, v41

    .line 1698
    .line 1699
    move-object/from16 v15, v42

    .line 1700
    .line 1701
    move-object/from16 v57, v45

    .line 1702
    .line 1703
    const/16 v42, 0x0

    .line 1704
    .line 1705
    move-object/from16 v2, p1

    .line 1706
    .line 1707
    goto :goto_682

    .line 1708
    :cond_6ab
    move-object v9, v2

    .line 1709
    move-object/from16 v48, v4

    .line 1710
    .line 1711
    move-object v4, v7

    .line 1712
    move-object/from16 v54, v8

    .line 1713
    .line 1714
    move-object/from16 v23, v10

    .line 1715
    .line 1716
    move-object v10, v15

    .line 1717
    move-object/from16 v55, v17

    .line 1718
    .line 1719
    move-object/from16 v39, v28

    .line 1720
    .line 1721
    move-object/from16 v50, v35

    .line 1722
    .line 1723
    move-object/from16 v8, v41

    .line 1724
    .line 1725
    move-object/from16 v15, v42

    .line 1726
    .line 1727
    move-object/from16 v57, v45

    .line 1728
    .line 1729
    const/16 v42, 0x0

    .line 1730
    .line 1731
    move-object/from16 v2, p1

    .line 1732
    .line 1733
    move-object/from16 v17, v11

    .line 1734
    .line 1735
    move-object/from16 v28, v12

    .line 1736
    .line 1737
    move-object/from16 v35, v14

    .line 1738
    .line 1739
    move-object/from16 v14, v25

    .line 1740
    .line 1741
    move-object/from16 v11, v40

    .line 1742
    .line 1743
    move v12, v5

    .line 1744
    move-object v5, v6

    .line 1745
    move-object v6, v3

    .line 1746
    goto :goto_666

    .line 1747
    :goto_6d2
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1748
    .line 1749
    .line 1750
    move-result-object v0

    .line 1751
    move-object/from16 v41, v8

    .line 1752
    .line 1753
    move-object/from16 v8, v28

    .line 1754
    .line 1755
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1756
    .line 1757
    .line 1758
    move-result v0

    .line 1759
    if-eqz v0, :cond_71a

    .line 1760
    .line 1761
    if-nez v33, :cond_704

    .line 1762
    .line 1763
    if-eqz v21, :cond_6ff

    .line 1764
    .line 1765
    move-object/from16 v25, v14

    .line 1766
    .line 1767
    move-object/from16 v14, p3

    .line 1768
    .line 1769
    :try_start_6e8
    invoke-direct {v1, v14, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v0

    .line 1773
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1774
    .line 1775
    .line 1776
    invoke-static {v0}, Landroidx/compose/ui/unit/DpKt;->requireInitialized(Lorg/json/JSONObject;)V
    :try_end_6f2
    .catchall {:try_start_6e8 .. :try_end_6f2} :catchall_6f5

    .line 1777
    .line 1778
    .line 1779
    move-object/from16 v0, v16

    .line 1780
    .line 1781
    goto :goto_6fa

    .line 1782
    :catchall_6f5
    move-exception v0

    .line 1783
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1784
    .line 1785
    .line 1786
    move-result-object v0

    .line 1787
    :goto_6fa
    instance-of v0, v0, Lkotlin/Result$Failure;

    .line 1788
    .line 1789
    if-nez v0, :cond_708

    .line 1790
    .line 1791
    goto :goto_70a

    .line 1792
    :cond_6ff
    move-object/from16 v25, v14

    .line 1793
    .line 1794
    move-object/from16 v14, p3

    .line 1795
    .line 1796
    goto :goto_70a

    .line 1797
    :cond_704
    move-object/from16 v25, v14

    .line 1798
    .line 1799
    move-object/from16 v14, p3

    .line 1800
    .line 1801
    :cond_708
    move/from16 v38, v42

    .line 1802
    .line 1803
    :goto_70a
    if-eqz v38, :cond_711

    .line 1804
    .line 1805
    move-object/from16 v0, v32

    .line 1806
    .line 1807
    :goto_70e
    move-object/from16 v47, v6

    .line 1808
    .line 1809
    goto :goto_714

    .line 1810
    :cond_711
    move-object/from16 v0, v41

    .line 1811
    .line 1812
    goto :goto_70e

    .line 1813
    :goto_714
    const-string v6, "storage_shape"

    .line 1814
    .line 1815
    invoke-virtual {v9, v6, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1816
    .line 1817
    .line 1818
    goto :goto_720

    .line 1819
    :cond_71a
    move-object/from16 v47, v6

    .line 1820
    .line 1821
    move-object/from16 v25, v14

    .line 1822
    .line 1823
    move-object/from16 v14, p3

    .line 1824
    .line 1825
    :goto_720
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1826
    .line 1827
    .line 1828
    move-result-object v0

    .line 1829
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1830
    .line 1831
    .line 1832
    move-result v0

    .line 1833
    if-eqz v0, :cond_742

    .line 1834
    .line 1835
    if-nez v33, :cond_742

    .line 1836
    .line 1837
    invoke-direct {v1, v14, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 1838
    .line 1839
    .line 1840
    move-result-object v0

    .line 1841
    move-object/from16 v6, v57

    .line 1842
    .line 1843
    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 1844
    .line 1845
    .line 1846
    move-result v0

    .line 1847
    if-eqz v0, :cond_73b

    .line 1848
    .line 1849
    const-string v0, "AVAILABLE"

    .line 1850
    .line 1851
    goto :goto_73d

    .line 1852
    :cond_73b
    const-string v0, "LOCKED"

    .line 1853
    .line 1854
    :goto_73d
    const-string v6, "ceState"

    .line 1855
    .line 1856
    invoke-virtual {v10, v6, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1857
    .line 1858
    .line 1859
    :cond_742
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1860
    .line 1861
    .line 1862
    move-result-object v0

    .line 1863
    move-object/from16 v6, v23

    .line 1864
    .line 1865
    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1866
    .line 1867
    .line 1868
    move-result v0

    .line 1869
    if-eqz v0, :cond_78c

    .line 1870
    .line 1871
    if-nez v33, :cond_767

    .line 1872
    .line 1873
    invoke-direct {v1, v14, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 1874
    .line 1875
    .line 1876
    move-result-object v0

    .line 1877
    const-string v6, "templateSha256"

    .line 1878
    .line 1879
    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1880
    .line 1881
    .line 1882
    move-result-object v0

    .line 1883
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1884
    .line 1885
    .line 1886
    move-result-object v6

    .line 1887
    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1888
    .line 1889
    .line 1890
    move-result v0

    .line 1891
    if-eqz v0, :cond_767

    .line 1892
    .line 1893
    move-object/from16 v0, v32

    .line 1894
    .line 1895
    goto :goto_769

    .line 1896
    :cond_767
    move-object/from16 v0, v41

    .line 1897
    .line 1898
    :goto_769
    const-string v6, "template"

    .line 1899
    .line 1900
    invoke-virtual {v9, v6, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1901
    .line 1902
    .line 1903
    filled-new-array {v13, v15, v5, v4}, [Ljava/lang/String;

    .line 1904
    .line 1905
    .line 1906
    move-result-object v0

    .line 1907
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1908
    .line 1909
    .line 1910
    move-result-object v0

    .line 1911
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1912
    .line 1913
    .line 1914
    move-result-object v0

    .line 1915
    :goto_77a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1916
    .line 1917
    .line 1918
    move-result v6

    .line 1919
    if-eqz v6, :cond_78c

    .line 1920
    .line 1921
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1922
    .line 1923
    .line 1924
    move-result-object v6

    .line 1925
    check-cast v6, Ljava/lang/String;

    .line 1926
    .line 1927
    move-object/from16 v8, v46

    .line 1928
    .line 1929
    invoke-virtual {v9, v6, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1930
    .line 1931
    .line 1932
    goto :goto_77a

    .line 1933
    :cond_78c
    move-object/from16 v8, v46

    .line 1934
    .line 1935
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1936
    .line 1937
    .line 1938
    move-result-object v0

    .line 1939
    move-object/from16 v6, v17

    .line 1940
    .line 1941
    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1942
    .line 1943
    .line 1944
    move-result v0

    .line 1945
    if-eqz v0, :cond_83f

    .line 1946
    .line 1947
    move-object/from16 v6, v31

    .line 1948
    .line 1949
    :try_start_79c
    instance-of v0, v6, Lkotlin/Result$Failure;

    .line 1950
    .line 1951
    if-nez v0, :cond_80c

    .line 1952
    .line 1953
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 1954
    .line 1955
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1956
    .line 1957
    .line 1958
    move-result-object v0

    .line 1959
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_7a9
    .catchall {:try_start_79c .. :try_end_7a9} :catchall_800

    .line 1960
    .line 1961
    .line 1962
    move-object/from16 v31, v6

    .line 1963
    .line 1964
    move-object/from16 v37, v10

    .line 1965
    .line 1966
    move-object/from16 v6, p2

    .line 1967
    .line 1968
    :try_start_7af
    iget-object v10, v6, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 1969
    .line 1970
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1971
    .line 1972
    .line 1973
    invoke-static {v0, v10}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->glo(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1974
    .line 1975
    .line 1976
    move-result v0

    .line 1977
    if-eqz v0, :cond_7cd

    .line 1978
    .line 1979
    invoke-direct {v1, v14, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 1980
    .line 1981
    .line 1982
    move-result-object v0

    .line 1983
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1984
    .line 1985
    .line 1986
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireIdentity(Lorg/json/JSONObject;)V

    .line 1987
    .line 1988
    .line 1989
    :goto_7c4
    move-object/from16 v10, v50

    .line 1990
    .line 1991
    goto :goto_7ed

    .line 1992
    :catchall_7c7
    move-exception v0

    .line 1993
    move-object/from16 v12, v22

    .line 1994
    .line 1995
    move-object/from16 v10, v50

    .line 1996
    .line 1997
    goto :goto_81e

    .line 1998
    :cond_7cd
    if-eqz v20, :cond_7df

    .line 1999
    .line 2000
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 2001
    .line 2002
    invoke-direct {v1, v14, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 2003
    .line 2004
    .line 2005
    move-result-object v10

    .line 2006
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2007
    .line 2008
    .line 2009
    invoke-virtual {v0, v2, v11}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->requireBackupVerified(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 2010
    .line 2011
    .line 2012
    invoke-static {v10}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->requireDormant(Lorg/json/JSONObject;)V

    .line 2013
    .line 2014
    .line 2015
    goto :goto_7c4

    .line 2016
    :cond_7df
    invoke-direct {v1, v14, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 2017
    .line 2018
    .line 2019
    move-result-object v0

    .line 2020
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_7e6
    .catchall {:try_start_7af .. :try_end_7e6} :catchall_7c7

    .line 2021
    .line 2022
    .line 2023
    move-object/from16 v10, v50

    .line 2024
    .line 2025
    if-eqz v50, :cond_7f6

    .line 2026
    .line 2027
    :try_start_7ea
    invoke-static {v0, v10}, Landroidx/tracing/Trace;->requireDormant(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 2028
    .line 2029
    .line 2030
    :goto_7ed
    move-object/from16 v0, v16

    .line 2031
    .line 2032
    move-object/from16 v12, v22

    .line 2033
    .line 2034
    goto :goto_822

    .line 2035
    :catchall_7f2
    move-exception v0

    .line 2036
    move-object/from16 v12, v22

    .line 2037
    .line 2038
    goto :goto_81e

    .line 2039
    :cond_7f6
    new-instance v0, Ljava/lang/IllegalStateException;
    :try_end_7f8
    .catchall {:try_start_7ea .. :try_end_7f8} :catchall_7f2

    .line 2040
    .line 2041
    move-object/from16 v12, v22

    .line 2042
    .line 2043
    :try_start_7fa
    invoke-direct {v0, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2044
    .line 2045
    .line 2046
    throw v0

    .line 2047
    :catchall_7fe
    move-exception v0

    .line 2048
    goto :goto_81e

    .line 2049
    :catchall_800
    move-exception v0

    .line 2050
    move-object/from16 v31, v6

    .line 2051
    .line 2052
    move-object/from16 v37, v10

    .line 2053
    .line 2054
    move-object/from16 v12, v22

    .line 2055
    .line 2056
    move-object/from16 v10, v50

    .line 2057
    .line 2058
    move-object/from16 v6, p2

    .line 2059
    .line 2060
    goto :goto_81e

    .line 2061
    :cond_80c
    move-object/from16 v31, v6

    .line 2062
    .line 2063
    move-object/from16 v37, v10

    .line 2064
    .line 2065
    move-object/from16 v12, v22

    .line 2066
    .line 2067
    move-object/from16 v10, v50

    .line 2068
    .line 2069
    move-object/from16 v6, p2

    .line 2070
    .line 2071
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2072
    .line 2073
    move-object/from16 v1, v47

    .line 2074
    .line 2075
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2076
    .line 2077
    .line 2078
    throw v0
    :try_end_81e
    .catchall {:try_start_7fa .. :try_end_81e} :catchall_7fe

    .line 2079
    :goto_81e
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 2080
    .line 2081
    .line 2082
    move-result-object v0

    .line 2083
    :goto_822
    instance-of v0, v0, Lkotlin/Result$Failure;

    .line 2084
    .line 2085
    if-nez v0, :cond_82b

    .line 2086
    .line 2087
    move-object/from16 v1, v32

    .line 2088
    .line 2089
    :goto_828
    move/from16 v17, v0

    .line 2090
    .line 2091
    goto :goto_82e

    .line 2092
    :cond_82b
    move-object/from16 v1, v41

    .line 2093
    .line 2094
    goto :goto_828

    .line 2095
    :goto_82e
    const-string v0, "dormant_state"

    .line 2096
    .line 2097
    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2098
    .line 2099
    .line 2100
    move-result-object v0

    .line 2101
    if-nez v17, :cond_839

    .line 2102
    .line 2103
    move-object/from16 v1, v32

    .line 2104
    .line 2105
    goto :goto_83b

    .line 2106
    :cond_839
    move-object/from16 v1, v41

    .line 2107
    .line 2108
    :goto_83b
    invoke-virtual {v0, v13, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2109
    .line 2110
    .line 2111
    goto :goto_847

    .line 2112
    :cond_83f
    move-object/from16 v6, p2

    .line 2113
    .line 2114
    move-object/from16 v37, v10

    .line 2115
    .line 2116
    move-object/from16 v12, v22

    .line 2117
    .line 2118
    move-object/from16 v10, v50

    .line 2119
    .line 2120
    :goto_847
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2121
    .line 2122
    .line 2123
    move-result-object v0

    .line 2124
    move-object/from16 v1, v54

    .line 2125
    .line 2126
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2127
    .line 2128
    .line 2129
    move-result v0

    .line 2130
    if-eqz v0, :cond_871

    .line 2131
    .line 2132
    move-object/from16 v1, v43

    .line 2133
    .line 2134
    filled-new-array {v1, v13, v15, v5, v4}, [Ljava/lang/String;

    .line 2135
    .line 2136
    .line 2137
    move-result-object v0

    .line 2138
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2139
    .line 2140
    .line 2141
    move-result-object v0

    .line 2142
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2143
    .line 2144
    .line 2145
    move-result-object v0

    .line 2146
    :goto_861
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 2147
    .line 2148
    .line 2149
    move-result v1

    .line 2150
    if-eqz v1, :cond_871

    .line 2151
    .line 2152
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2153
    .line 2154
    .line 2155
    move-result-object v1

    .line 2156
    check-cast v1, Ljava/lang/String;

    .line 2157
    .line 2158
    invoke-virtual {v9, v1, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2159
    .line 2160
    .line 2161
    goto :goto_861

    .line 2162
    :cond_871
    const-string v0, "checks"

    .line 2163
    .line 2164
    move-object/from16 v1, v37

    .line 2165
    .line 2166
    invoke-virtual {v1, v0, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2167
    .line 2168
    .line 2169
    move-result-object v0

    .line 2170
    move-object/from16 v1, v55

    .line 2171
    .line 2172
    invoke-virtual {v1, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 2173
    .line 2174
    .line 2175
    add-int/lit8 v15, v30, 0x1

    .line 2176
    .line 2177
    move-object/from16 v17, v1

    .line 2178
    .line 2179
    move-object v8, v6

    .line 2180
    move-object v7, v10

    .line 2181
    move-object v13, v11

    .line 2182
    move-object/from16 v22, v12

    .line 2183
    .line 2184
    move-object v9, v14

    .line 2185
    move-object/from16 v11, v25

    .line 2186
    .line 2187
    move-object/from16 v4, v26

    .line 2188
    .line 2189
    move/from16 v5, v27

    .line 2190
    .line 2191
    move-object/from16 v14, v29

    .line 2192
    .line 2193
    move-object/from16 v12, v31

    .line 2194
    .line 2195
    move-object/from16 v3, v39

    .line 2196
    .line 2197
    move-object/from16 v6, v44

    .line 2198
    .line 2199
    move-object/from16 v1, p0

    .line 2200
    .line 2201
    goto/16 :goto_96

    .line 2202
    .line 2203
    :cond_89a
    move-object v4, v10

    .line 2204
    move-object v7, v11

    .line 2205
    move-object v11, v13

    .line 2206
    move-object/from16 v29, v14

    .line 2207
    .line 2208
    move-object/from16 v1, v17

    .line 2209
    .line 2210
    new-instance v0, Lorg/json/JSONObject;

    .line 2211
    .line 2212
    invoke-virtual {v11}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 2213
    .line 2214
    .line 2215
    move-result-object v2

    .line 2216
    invoke-direct {v0, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 2217
    .line 2218
    .line 2219
    const-string v2, "rows"

    .line 2220
    .line 2221
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2222
    .line 2223
    .line 2224
    move-result-object v0

    .line 2225
    const-string v1, "classification"

    .line 2226
    .line 2227
    move-object/from16 v5, v29

    .line 2228
    .line 2229
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2230
    .line 2231
    .line 2232
    move-result-object v2

    .line 2233
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2234
    .line 2235
    .line 2236
    move-result-object v0

    .line 2237
    if-eqz v19, :cond_8cc

    .line 2238
    .line 2239
    invoke-virtual {v11, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2240
    .line 2241
    .line 2242
    move-result-object v1

    .line 2243
    invoke-virtual {v0, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2244
    .line 2245
    .line 2246
    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2247
    .line 2248
    .line 2249
    move-result-object v1

    .line 2250
    invoke-virtual {v0, v7, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2251
    .line 2252
    .line 2253
    :cond_8cc
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2254
    .line 2255
    .line 2256
    return-object v0

    .line 2257
    :cond_8d0
    const-string v0, "CMT_USERS_RECEIPT_CHANGED"

    .line 2258
    .line 2259
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2260
    .line 2261
    .line 2262
    return-object v18

    .line 2263
    :cond_8d6
    move-object v12, v15

    .line 2264
    invoke-static {v12}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 2265
    .line 2266
    .line 2267
    return-object v18
.end method

.method private static final observe$lambda$72(Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .registers 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static synthetic ownedLauncherComponent$app$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/String;ILjava/lang/Object;)Landroid/content/ComponentName;
    .registers 4

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_6

    .line 4
    .line 5
    const-string p1, "com.devsync.app"

    .line 6
    .line 7
    :cond_6
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->ownedLauncherComponent$app(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic ownedLauncherTarget$app$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .registers 4

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_6

    .line 4
    .line 5
    const-string p1, "com.devsync.app"

    .line 6
    .line 7
    :cond_6
    invoke-virtual {p0, p1}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->ownedLauncherTarget$app(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private final prepare(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lorg/json/JSONObject;Ljava/lang/String;)V
    .registers 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v14, p3

    .line 6
    .line 7
    move-object/from16 v15, p4

    .line 8
    .line 9
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 10
    .line 11
    new-instance v3, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 12
    .line 13
    const/4 v12, 0x0

    .line 14
    const/16 v13, 0xfee

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    const-string v8, ""

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    move-object/from16 v4, p2

    .line 25
    .line 26
    invoke-direct/range {v3 .. v13}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 27
    .line 28
    .line 29
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0, v3}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-boolean v3, v0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->crossedWriteBoundary:Z

    .line 38
    .line 39
    if-nez v3, :cond_39c

    .line 40
    .line 41
    iget-boolean v0, v0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->hasWorkerRequested:Z

    .line 42
    .line 43
    if-nez v0, :cond_39c

    .line 44
    .line 45
    invoke-direct/range {p0 .. p2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    const-string v0, "users.before.json"

    .line 50
    .line 51
    invoke-static {v2, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    const-string v8, "classification"

    .line 56
    .line 57
    const-string v9, "snapshot"

    .line 58
    .line 59
    if-nez v3, :cond_53

    .line 60
    .line 61
    new-instance v3, Lorg/json/JSONObject;

    .line 62
    .line 63
    invoke-virtual {v7}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v9, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v3, v8, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-direct {v1, v2, v0, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 82
    .line 83
    .line 84
    :cond_53
    new-instance v3, Lorg/json/JSONObject;

    .line 85
    .line 86
    const-wide/32 v4, 0x200000

    .line 87
    .line 88
    .line 89
    invoke-direct {v1, v2, v0, v4, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-direct {v1, v3, v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 100
    .line 101
    .line 102
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 103
    .line 104
    invoke-static/range {p2 .. p2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    invoke-static/range {p2 .. p2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    invoke-static/range {p2 .. p2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    invoke-virtual {v3, v9}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 121
    .line 122
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    const-string v12, ")"

    .line 138
    .line 139
    if-nez v3, :cond_a6

    .line 140
    .line 141
    move-object/from16 v3, p2

    .line 142
    .line 143
    move-object v6, v14

    .line 144
    invoke-virtual/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->allowPreWritePackageDrift$app(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZLorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    move-object v14, v3

    .line 149
    move-object v3, v6

    .line 150
    if-eqz v13, :cond_98

    .line 151
    .line 152
    goto :goto_a9

    .line 153
    :cond_98
    invoke-static {v5, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->diffSummary(Lorg/json/JSONObject;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    const-string v1, "CMT_USERS_SOURCE_CHANGED ("

    .line 158
    .line 159
    invoke-static {v1, v0, v12}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_a6
    move-object v3, v14

    .line 168
    move-object/from16 v14, p2

    .line 169
    .line 170
    :goto_a9
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 171
    .line 172
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-static {v14, v1}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->isArchivedSpaceTrial(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    move v1, v4

    .line 184
    move-object v4, v7

    .line 185
    iget-object v7, v14, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 186
    .line 187
    const-string v5, "users"

    .line 188
    .line 189
    move-object/from16 v2, p1

    .line 190
    .line 191
    move v13, v1

    .line 192
    move-object/from16 v1, p0

    .line 193
    .line 194
    invoke-direct/range {v1 .. v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->prepareProofs(Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/String;ZLorg/json/JSONObject;)V

    .line 195
    .line 196
    .line 197
    move-object v7, v3

    .line 198
    move-object v1, v4

    .line 199
    if-eqz v13, :cond_31a

    .line 200
    .line 201
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->hasDormantUser(Lorg/json/JSONObject;)Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_31a

    .line 206
    .line 207
    const-string v3, "quarantine.requested"

    .line 208
    .line 209
    const-string v4, "done"

    .line 210
    .line 211
    const-string v5, "worker.requested"

    .line 212
    .line 213
    const-string v6, "write.started"

    .line 214
    .line 215
    filled-new-array {v5, v6, v3, v4}, [Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_e5

    .line 228
    .line 229
    goto :goto_102

    .line 230
    :cond_e5
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    :goto_e9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 235
    .line 236
    .line 237
    move-result v4

    .line 238
    if-eqz v4, :cond_102

    .line 239
    .line 240
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    check-cast v4, Ljava/lang/String;

    .line 245
    .line 246
    invoke-static {v2, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    if-nez v4, :cond_fc

    .line 251
    .line 252
    goto :goto_e9

    .line 253
    :cond_fc
    const-string v0, "CMT_SPACE_PRESERVATION_WRITE_PENDING"

    .line 254
    .line 255
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :cond_102
    :goto_102
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->dormantUserId(Lorg/json/JSONObject;)Ljava/lang/Integer;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    if-eqz v3, :cond_314

    .line 264
    .line 265
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    invoke-static {v3}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    const-string v5, "/data/system/users/"

    .line 274
    .line 275
    const-string v6, "/settings_secure.xml"

    .line 276
    .line 277
    invoke-static {v5, v3, v6}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    const/4 v6, 0x0

    .line 282
    new-array v14, v6, [Ljava/lang/String;

    .line 283
    .line 284
    invoke-static {v5, v14}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    .line 290
    .line 291
    const-string v14, "users"

    .line 292
    .line 293
    invoke-virtual {v7, v14}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 294
    .line 295
    .line 296
    move-result-object v14

    .line 297
    move-object/from16 v16, v8

    .line 298
    .line 299
    invoke-virtual {v14}, Lorg/json/JSONArray;->length()I

    .line 300
    .line 301
    .line 302
    move-result v8

    .line 303
    invoke-static {v6, v8}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    new-instance v6, Ljava/util/ArrayList;

    .line 308
    .line 309
    move-object/from16 v17, v8

    .line 310
    .line 311
    invoke-static/range {v17 .. v17}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 312
    .line 313
    .line 314
    move-result v8

    .line 315
    invoke-direct {v6, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 316
    .line 317
    .line 318
    invoke-virtual/range {v17 .. v17}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 319
    .line 320
    .line 321
    move-result-object v8

    .line 322
    move-object/from16 v17, v8

    .line 323
    .line 324
    :goto_143
    move-object/from16 v8, v17

    .line 325
    .line 326
    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    .line 327
    .line 328
    iget-boolean v15, v8, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 329
    .line 330
    if-eqz v15, :cond_151

    .line 331
    .line 332
    invoke-static {v8, v14, v6}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 333
    .line 334
    .line 335
    move-object/from16 v15, p4

    .line 336
    .line 337
    goto :goto_143

    .line 338
    :cond_151
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 339
    .line 340
    .line 341
    move-result v8

    .line 342
    const/4 v14, 0x0

    .line 343
    move-object/from16 v17, v14

    .line 344
    .line 345
    const/4 v14, 0x0

    .line 346
    const/16 v18, 0x0

    .line 347
    .line 348
    :goto_15b
    if-ge v14, v8, :cond_183

    .line 349
    .line 350
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v19

    .line 354
    add-int/lit8 v14, v14, 0x1

    .line 355
    .line 356
    move-object/from16 v15, v19

    .line 357
    .line 358
    check-cast v15, Lorg/json/JSONObject;

    .line 359
    .line 360
    move-object/from16 v20, v6

    .line 361
    .line 362
    const-string v6, "id"

    .line 363
    .line 364
    invoke-virtual {v15, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 365
    .line 366
    .line 367
    move-result v6

    .line 368
    if-ne v6, v3, :cond_180

    .line 369
    .line 370
    if-nez v18, :cond_17a

    .line 371
    .line 372
    move-object/from16 v17, v19

    .line 373
    .line 374
    move-object/from16 v6, v20

    .line 375
    .line 376
    const/16 v18, 0x1

    .line 377
    .line 378
    goto :goto_15b

    .line 379
    :cond_17a
    const-string v0, "Collection contains more than one matching element."

    .line 380
    .line 381
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    return-void

    .line 385
    :cond_180
    move-object/from16 v6, v20

    .line 386
    .line 387
    goto :goto_15b

    .line 388
    :cond_183
    if-eqz v18, :cond_30e

    .line 389
    .line 390
    move-object/from16 v6, v17

    .line 391
    .line 392
    check-cast v6, Lorg/json/JSONObject;

    .line 393
    .line 394
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->requireDormant(Lorg/json/JSONObject;)V

    .line 398
    .line 399
    .line 400
    const-string v8, "dormantEvidence"

    .line 401
    .line 402
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 403
    .line 404
    .line 405
    move-result-object v6

    .line 406
    const-string v8, "deBaseline"

    .line 407
    .line 408
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 409
    .line 410
    .line 411
    move-result-object v6

    .line 412
    const-string v8, "sha256"

    .line 413
    .line 414
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v6

    .line 418
    new-instance v8, Ljava/io/File;

    .line 419
    .line 420
    const-string v14, "preservation-private"

    .line 421
    .line 422
    invoke-direct {v8, v2, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v8}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 426
    .line 427
    .line 428
    move-result-object v14

    .line 429
    sget-object v15, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 430
    .line 431
    move-object/from16 v17, v15

    .line 432
    .line 433
    filled-new-array/range {v17 .. v17}, [Ljava/nio/file/LinkOption;

    .line 434
    .line 435
    .line 436
    move-result-object v15

    .line 437
    invoke-static {v14, v15}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 438
    .line 439
    .line 440
    move-result v14

    .line 441
    if-eqz v14, :cond_1d3

    .line 442
    .line 443
    invoke-virtual {v8}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 444
    .line 445
    .line 446
    move-result-object v14

    .line 447
    const-string v15, "rwx------"

    .line 448
    .line 449
    invoke-static {v15}, Ljava/nio/file/attribute/PosixFilePermissions;->fromString(Ljava/lang/String;)Ljava/util/Set;

    .line 450
    .line 451
    .line 452
    move-result-object v15

    .line 453
    invoke-static {v15}, Ljava/nio/file/attribute/PosixFilePermissions;->asFileAttribute(Ljava/util/Set;)Ljava/nio/file/attribute/FileAttribute;

    .line 454
    .line 455
    .line 456
    move-result-object v15

    .line 457
    filled-new-array {v15}, [Ljava/nio/file/attribute/FileAttribute;

    .line 458
    .line 459
    .line 460
    move-result-object v15

    .line 461
    invoke-static {v14, v15}, Ljava/nio/file/Files;->createDirectory(Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;

    .line 462
    .line 463
    .line 464
    const/4 v14, 0x1

    .line 465
    invoke-static {v8, v2, v14}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->syncPermissionsAndOwner(Ljava/io/File;Ljava/io/File;Z)V

    .line 466
    .line 467
    .line 468
    :cond_1d3
    invoke-virtual {v8}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 469
    .line 470
    .line 471
    move-result-object v14

    .line 472
    const-string v15, "unix:mode"

    .line 473
    .line 474
    move-object/from16 v18, v12

    .line 475
    .line 476
    filled-new-array/range {v17 .. v17}, [Ljava/nio/file/LinkOption;

    .line 477
    .line 478
    .line 479
    move-result-object v12

    .line 480
    invoke-static {v14, v15, v12}, Ljava/nio/file/Files;->getAttribute(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v12

    .line 484
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 485
    .line 486
    .line 487
    check-cast v12, Ljava/lang/Number;

    .line 488
    .line 489
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 490
    .line 491
    .line 492
    move-result v12

    .line 493
    invoke-virtual {v8}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 494
    .line 495
    .line 496
    move-result-object v14

    .line 497
    filled-new-array/range {v17 .. v17}, [Ljava/nio/file/LinkOption;

    .line 498
    .line 499
    .line 500
    move-result-object v15

    .line 501
    invoke-static {v14, v15}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 502
    .line 503
    .line 504
    move-result v14

    .line 505
    if-eqz v14, :cond_308

    .line 506
    .line 507
    and-int/lit8 v12, v12, 0x3f

    .line 508
    .line 509
    if-nez v12, :cond_308

    .line 510
    .line 511
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->isAndroidRoot()Z

    .line 512
    .line 513
    .line 514
    move-result v12

    .line 515
    if-eqz v12, :cond_21a

    .line 516
    .line 517
    invoke-virtual {v8}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v12

    .line 521
    invoke-static {v12}, Landroid/system/Os;->lstat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 522
    .line 523
    .line 524
    move-result-object v12

    .line 525
    iget v12, v12, Landroid/system/StructStat;->st_uid:I

    .line 526
    .line 527
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 528
    .line 529
    .line 530
    move-result-object v14

    .line 531
    invoke-static {v14}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 532
    .line 533
    .line 534
    move-result-object v14

    .line 535
    iget v14, v14, Landroid/system/StructStat;->st_uid:I

    .line 536
    .line 537
    if-ne v12, v14, :cond_308

    .line 538
    .line 539
    :cond_21a
    new-instance v12, Ljava/io/File;

    .line 540
    .line 541
    const/16 v14, 0xa

    .line 542
    .line 543
    if-ne v3, v14, :cond_223

    .line 544
    .line 545
    const-string v14, "user10.zip"

    .line 546
    .line 547
    goto :goto_22b

    .line 548
    :cond_223
    const-string v14, "user"

    .line 549
    .line 550
    const-string v15, ".zip"

    .line 551
    .line 552
    invoke-static {v14, v3, v15}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v14

    .line 556
    :goto_22b
    invoke-direct {v12, v8, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    const-string v8, "preservation.backup.json"

    .line 560
    .line 561
    invoke-static {v2, v8}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 562
    .line 563
    .line 564
    move-result-object v14

    .line 565
    filled-new-array/range {v17 .. v17}, [Ljava/nio/file/LinkOption;

    .line 566
    .line 567
    .line 568
    move-result-object v15

    .line 569
    invoke-static {v14, v15}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 570
    .line 571
    .line 572
    move-result v14

    .line 573
    const-string v15, "backup"

    .line 574
    .line 575
    const-string v17, "CMT_SPACE_PRESERVATION_SOURCE_CHANGED"

    .line 576
    .line 577
    if-eqz v14, :cond_27a

    .line 578
    .line 579
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 580
    .line 581
    .line 582
    move-result-object v14

    .line 583
    move/from16 v19, v10

    .line 584
    .line 585
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v10

    .line 589
    invoke-virtual {v10, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v6

    .line 593
    if-eqz v6, :cond_276

    .line 594
    .line 595
    invoke-virtual {v12}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 596
    .line 597
    .line 598
    move-result-object v6

    .line 599
    invoke-static {v4, v6, v1, v14}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->create(Ljava/util/List;Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 600
    .line 601
    .line 602
    move-result-object v6

    .line 603
    const/4 v10, 0x0

    .line 604
    invoke-static {v12, v2, v10}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->syncPermissionsAndOwner(Ljava/io/File;Ljava/io/File;Z)V

    .line 605
    .line 606
    .line 607
    new-instance v10, Lorg/json/JSONObject;

    .line 608
    .line 609
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v14

    .line 613
    invoke-direct {v10, v14}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v10, v15, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 617
    .line 618
    .line 619
    move-result-object v6

    .line 620
    invoke-virtual {v6, v9, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 621
    .line 622
    .line 623
    move-result-object v6

    .line 624
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 625
    .line 626
    .line 627
    invoke-static {v2, v8, v6}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->saveRecord(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 628
    .line 629
    .line 630
    goto :goto_27c

    .line 631
    :cond_276
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    return-void

    .line 635
    :cond_27a
    move/from16 v19, v10

    .line 636
    .line 637
    :goto_27c
    invoke-static {v0, v2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->readRecord$default(Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;Ljava/io/File;)Lorg/json/JSONObject;

    .line 638
    .line 639
    .line 640
    move-result-object v6

    .line 641
    invoke-static {v6, v1}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 642
    .line 643
    .line 644
    invoke-virtual {v6, v15}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 645
    .line 646
    .line 647
    move-result-object v8

    .line 648
    invoke-virtual {v12}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 649
    .line 650
    .line 651
    move-result-object v0

    .line 652
    invoke-static {v0, v8, v1}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->verify(Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 657
    .line 658
    .line 659
    move-result-object v4

    .line 660
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v10

    .line 664
    const-string v14, "treeSha256"

    .line 665
    .line 666
    invoke-virtual {v8, v14}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v14

    .line 670
    invoke-static {v14, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 671
    .line 672
    .line 673
    move-result v10

    .line 674
    if-nez v10, :cond_2c9

    .line 675
    .line 676
    :try_start_2a3
    invoke-virtual {v12}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 677
    .line 678
    .line 679
    move-result-object v10

    .line 680
    invoke-static {v10, v0, v4, v5}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->matchesSecureSettingsIds(Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/nio/file/Path;)Z

    .line 681
    .line 682
    .line 683
    move-result v0

    .line 684
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 685
    .line 686
    .line 687
    move-result-object v0
    :try_end_2af
    .catchall {:try_start_2a3 .. :try_end_2af} :catchall_2b0

    .line 688
    goto :goto_2b5

    .line 689
    :catchall_2b0
    move-exception v0

    .line 690
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    :goto_2b5
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 695
    .line 696
    instance-of v5, v0, Lkotlin/Result$Failure;

    .line 697
    .line 698
    if-eqz v5, :cond_2bc

    .line 699
    .line 700
    move-object v0, v4

    .line 701
    :cond_2bc
    check-cast v0, Ljava/lang/Boolean;

    .line 702
    .line 703
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 704
    .line 705
    .line 706
    move-result v0

    .line 707
    if-eqz v0, :cond_2c5

    .line 708
    .line 709
    goto :goto_2c9

    .line 710
    :cond_2c5
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    return-void

    .line 714
    :cond_2c9
    :goto_2c9
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 715
    .line 716
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 717
    .line 718
    .line 719
    move-result-object v0

    .line 720
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 721
    .line 722
    .line 723
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v4

    .line 731
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 732
    .line 733
    .line 734
    move-result v0

    .line 735
    if-eqz v0, :cond_304

    .line 736
    .line 737
    new-instance v0, Lorg/json/JSONObject;

    .line 738
    .line 739
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v4

    .line 743
    invoke-direct {v0, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 744
    .line 745
    .line 746
    invoke-virtual {v0, v15, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 747
    .line 748
    .line 749
    move-result-object v0

    .line 750
    const-string v4, "preservedUser"

    .line 751
    .line 752
    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 753
    .line 754
    .line 755
    move-result-object v0

    .line 756
    const-string v3, "scope"

    .line 757
    .line 758
    const-string v4, "DE data and user metadata; not a complete device or key backup"

    .line 759
    .line 760
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 761
    .line 762
    .line 763
    move-result-object v0

    .line 764
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 765
    .line 766
    .line 767
    const-string v3, "preservation.backup.summary.json"

    .line 768
    .line 769
    invoke-static {v2, v3, v0}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->saveRecord(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 770
    .line 771
    .line 772
    goto :goto_320

    .line 773
    :cond_304
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    return-void

    .line 777
    :cond_308
    const-string v0, "CMT_SPACE_BACKUP_DIRECTORY"

    .line 778
    .line 779
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 780
    .line 781
    .line 782
    return-void

    .line 783
    :cond_30e
    const-string v0, "Collection contains no element matching the predicate."

    .line 784
    .line 785
    invoke-static {v0}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    return-void

    .line 789
    :cond_314
    const-string v0, "CMT_USERS_UNSUPPORTED"

    .line 790
    .line 791
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 792
    .line 793
    .line 794
    return-void

    .line 795
    :cond_31a
    move-object/from16 v16, v8

    .line 796
    .line 797
    move/from16 v19, v10

    .line 798
    .line 799
    move-object/from16 v18, v12

    .line 800
    .line 801
    :goto_320
    const/4 v5, 0x4

    .line 802
    const/4 v6, 0x0

    .line 803
    const/4 v4, 0x0

    .line 804
    move-object/from16 v3, p2

    .line 805
    .line 806
    move-object v8, v1

    .line 807
    move-object/from16 v1, p0

    .line 808
    .line 809
    invoke-static/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->snapshot$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZILjava/lang/Object;)Lorg/json/JSONObject;

    .line 810
    .line 811
    .line 812
    move-result-object v6

    .line 813
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 814
    .line 815
    if-eqz v0, :cond_396

    .line 816
    .line 817
    move/from16 v1, v19

    .line 818
    .line 819
    invoke-static {v6, v0, v13, v1, v11}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->classify(Lorg/json/JSONObject;Lorg/json/JSONObject;ZZZ)Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v0

    .line 826
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v1

    .line 830
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 831
    .line 832
    .line 833
    move-result v0

    .line 834
    move-object/from16 v1, p0

    .line 835
    .line 836
    move-object/from16 v2, p1

    .line 837
    .line 838
    if-nez v0, :cond_361

    .line 839
    .line 840
    move-object v5, v7

    .line 841
    move v4, v13

    .line 842
    invoke-virtual/range {v1 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->allowPreWritePackageDrift$app(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZLorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 843
    .line 844
    .line 845
    move-result v0

    .line 846
    move-object v3, v5

    .line 847
    if-eqz v0, :cond_351

    .line 848
    .line 849
    goto :goto_361

    .line 850
    :cond_351
    invoke-static {v3, v6}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->diffSummary(Lorg/json/JSONObject;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 851
    .line 852
    .line 853
    move-result-object v0

    .line 854
    const-string v1, "CMT_USERS_CHANGED_DURING_PREPARE ("

    .line 855
    .line 856
    move-object/from16 v2, v18

    .line 857
    .line 858
    invoke-static {v1, v0, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 859
    .line 860
    .line 861
    move-result-object v0

    .line 862
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/Object;)V

    .line 863
    .line 864
    .line 865
    return-void

    .line 866
    :cond_361
    :goto_361
    new-instance v0, Lorg/json/JSONObject;

    .line 867
    .line 868
    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v3

    .line 872
    invoke-direct {v0, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    invoke-virtual {v0, v9, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 876
    .line 877
    .line 878
    move-result-object v0

    .line 879
    move-object/from16 v15, p4

    .line 880
    .line 881
    move-object/from16 v3, v16

    .line 882
    .line 883
    invoke-virtual {v0, v3, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 884
    .line 885
    .line 886
    move-result-object v0

    .line 887
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 888
    .line 889
    .line 890
    move-result-object v3

    .line 891
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 892
    .line 893
    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 894
    .line 895
    .line 896
    move-result-object v3

    .line 897
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 898
    .line 899
    .line 900
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 901
    .line 902
    .line 903
    move-result-object v3

    .line 904
    const-string v4, "inventorySha256"

    .line 905
    .line 906
    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 907
    .line 908
    .line 909
    move-result-object v0

    .line 910
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 911
    .line 912
    .line 913
    const-string v3, "users.prepared.json"

    .line 914
    .line 915
    invoke-direct {v1, v2, v3, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 916
    .line 917
    .line 918
    return-void

    .line 919
    :cond_396
    const-string v0, "Required value was null."

    .line 920
    .line 921
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 922
    .line 923
    .line 924
    return-void

    .line 925
    :cond_39c
    const-string v0, "CMT_USERS_PREPARE_AFTER_WRITE"

    .line 926
    .line 927
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 928
    .line 929
    .line 930
    return-void
.end method

.method private final prepareProofs(Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/String;ZLorg/json/JSONObject;)V
    .registers 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v7, p3

    .line 6
    .line 7
    move-object/from16 v8, p4

    .line 8
    .line 9
    move-object/from16 v9, p6

    .line 10
    .line 11
    const-string v2, "global"

    .line 12
    .line 13
    const-string v3, "boot_count"

    .line 14
    .line 15
    const-string v4, "/system/bin/settings"

    .line 16
    .line 17
    const-string v5, "get"

    .line 18
    .line 19
    filled-new-array {v4, v5, v2, v3}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$app([Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v10

    .line 39
    if-eqz p5, :cond_4f

    .line 40
    .line 41
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->original:Ljava/util/LinkedHashMap;

    .line 51
    .line 52
    invoke-static {v9}, Landroidx/compose/ui/unit/DpKt;->applies(Lorg/json/JSONObject;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_46

    .line 57
    .line 58
    invoke-static {}, Landroidx/compose/ui/unit/DpKt;->sourceBinding()Lorg/json/JSONObject;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    const-string v3, "session"

    .line 63
    .line 64
    const-string v4, "9aa16818-799f-4fbe-996b-3e78d5083d1b"

    .line 65
    .line 66
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    goto :goto_4a

    .line 71
    :cond_46
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->binding(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    :goto_4a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    move-object v11, v2

    .line 79
    goto :goto_50

    .line 80
    :cond_4f
    move-object v11, v7

    .line 81
    :goto_50
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 82
    .line 83
    invoke-static/range {p2 .. p2}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requiredUsers(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 84
    .line 85
    .line 86
    move-result-object v12

    .line 87
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 88
    .line 89
    .line 90
    move-result v13

    .line 91
    const/4 v2, 0x0

    .line 92
    :goto_5b
    if-ge v2, v13, :cond_2b4

    .line 93
    .line 94
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    add-int/lit8 v15, v2, 0x1

    .line 99
    .line 100
    check-cast v3, Ljava/lang/Number;

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    move-object/from16 v3, p2

    .line 107
    .line 108
    invoke-direct {v0, v3, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    const-string v5, "unlocked"

    .line 113
    .line 114
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-eqz v5, :cond_2af

    .line 119
    .line 120
    new-instance v5, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v6, "."

    .line 129
    .line 130
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v14, ".intent.json"

    .line 137
    .line 138
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    new-instance v14, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    const-string v6, ".proof.json"

    .line 160
    .line 161
    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v14

    .line 168
    const-string v6, "cmtInstalled"

    .line 169
    .line 170
    const-string v3, "nonce"

    .line 171
    .line 172
    move-object/from16 v16, v3

    .line 173
    .line 174
    const-string v3, "sourceBoot"

    .line 175
    .line 176
    move-object/from16 v17, v3

    .line 177
    .line 178
    const-string v3, "probeApkSha256"

    .line 179
    .line 180
    move-object/from16 v18, v4

    .line 181
    .line 182
    const-string v4, "installedByCmt"

    .line 183
    .line 184
    move-object/from16 v19, v4

    .line 185
    .line 186
    const-string v4, "userId"

    .line 187
    .line 188
    const/16 v20, 0x1

    .line 189
    .line 190
    move-object/from16 v21, v4

    .line 191
    .line 192
    const-string v4, "serial"

    .line 193
    .line 194
    if-eqz p5, :cond_f0

    .line 195
    .line 196
    sget-object v22, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 197
    .line 198
    invoke-virtual {v7, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    invoke-static {v1, v2, v0, v9}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->archivedProbeRequest(Ljava/io/File;ILjava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    move-object/from16 v7, v21

    .line 210
    .line 211
    move-object/from16 v21, v11

    .line 212
    .line 213
    move-object v11, v7

    .line 214
    move v8, v2

    .line 215
    move-object/from16 v26, v3

    .line 216
    .line 217
    move-object v7, v4

    .line 218
    move-object v2, v5

    .line 219
    move-object/from16 v9, v17

    .line 220
    .line 221
    move-object/from16 v5, v19

    .line 222
    .line 223
    move/from16 v17, v13

    .line 224
    .line 225
    move-object/from16 v19, v14

    .line 226
    .line 227
    move-object/from16 v14, v16

    .line 228
    .line 229
    move-object v13, v0

    .line 230
    move-object/from16 v16, v12

    .line 231
    .line 232
    move-object/from16 v12, v18

    .line 233
    .line 234
    move-object/from16 v0, p0

    .line 235
    .line 236
    move/from16 v18, v15

    .line 237
    .line 238
    move-object v15, v6

    .line 239
    goto/16 :goto_19c

    .line 240
    .line 241
    :cond_f0
    invoke-static {v1, v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_130

    .line 246
    .line 247
    new-instance v0, Lorg/json/JSONObject;

    .line 248
    .line 249
    move/from16 v22, v2

    .line 250
    .line 251
    move-object v2, v5

    .line 252
    const/4 v5, 0x4

    .line 253
    move-object/from16 v23, v6

    .line 254
    .line 255
    const/4 v6, 0x0

    .line 256
    move-object/from16 v24, v3

    .line 257
    .line 258
    move-object/from16 v25, v4

    .line 259
    .line 260
    const-wide/16 v3, 0x0

    .line 261
    .line 262
    move-object/from16 v7, v21

    .line 263
    .line 264
    move-object/from16 v21, v11

    .line 265
    .line 266
    move-object v11, v7

    .line 267
    move-object/from16 v9, v17

    .line 268
    .line 269
    move/from16 v8, v22

    .line 270
    .line 271
    move-object/from16 v26, v24

    .line 272
    .line 273
    move-object/from16 v7, v25

    .line 274
    .line 275
    move/from16 v17, v13

    .line 276
    .line 277
    move-object/from16 v22, v19

    .line 278
    .line 279
    move-object v13, v0

    .line 280
    move-object/from16 v19, v14

    .line 281
    .line 282
    move-object/from16 v14, v16

    .line 283
    .line 284
    move-object/from16 v0, p0

    .line 285
    .line 286
    move-object/from16 v16, v12

    .line 287
    .line 288
    move-object/from16 v12, v18

    .line 289
    .line 290
    move/from16 v18, v15

    .line 291
    .line 292
    move-object/from16 v15, v23

    .line 293
    .line 294
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-direct {v13, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    move-object/from16 v5, v22

    .line 302
    .line 303
    goto/16 :goto_19c

    .line 304
    .line 305
    :cond_130
    move-object/from16 v0, v21

    .line 306
    .line 307
    move-object/from16 v21, v11

    .line 308
    .line 309
    move-object v11, v0

    .line 310
    move-object/from16 v0, p0

    .line 311
    .line 312
    move v8, v2

    .line 313
    move-object/from16 v26, v3

    .line 314
    .line 315
    move-object v7, v4

    .line 316
    move-object v2, v5

    .line 317
    move-object/from16 v9, v17

    .line 318
    .line 319
    move-object/from16 v22, v19

    .line 320
    .line 321
    move/from16 v17, v13

    .line 322
    .line 323
    move-object/from16 v19, v14

    .line 324
    .line 325
    move-object/from16 v14, v16

    .line 326
    .line 327
    move-object/from16 v16, v12

    .line 328
    .line 329
    move-object/from16 v12, v18

    .line 330
    .line 331
    move/from16 v18, v15

    .line 332
    .line 333
    move-object v15, v6

    .line 334
    new-instance v3, Lorg/json/JSONObject;

    .line 335
    .line 336
    invoke-virtual/range {p3 .. p3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v3, v11, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    invoke-virtual {v12, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 348
    .line 349
    .line 350
    move-result-wide v4

    .line 351
    invoke-virtual {v3, v7, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-virtual {v3, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-direct {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->nonce()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    invoke-virtual {v3, v14, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-virtual {v12, v15}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 368
    .line 369
    .line 370
    move-result v4

    .line 371
    if-eqz v4, :cond_194

    .line 372
    .line 373
    const/16 v4, 0x3e3

    .line 374
    .line 375
    if-gt v4, v8, :cond_190

    .line 376
    .line 377
    const/16 v4, 0x3e8

    .line 378
    .line 379
    if-ge v8, v4, :cond_190

    .line 380
    .line 381
    new-instance v4, Ljava/io/File;

    .line 382
    .line 383
    const-string v5, "users."

    .line 384
    .line 385
    const-string v6, ".launcher.json"

    .line 386
    .line 387
    invoke-static {v5, v8, v6}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v5

    .line 391
    invoke-direct {v4, v1, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 395
    .line 396
    .line 397
    move-result v4

    .line 398
    if-eqz v4, :cond_190

    .line 399
    .line 400
    goto :goto_194

    .line 401
    :cond_190
    const/4 v4, 0x0

    .line 402
    :goto_191
    move-object/from16 v5, v22

    .line 403
    .line 404
    goto :goto_197

    .line 405
    :cond_194
    :goto_194
    move/from16 v4, v20

    .line 406
    .line 407
    goto :goto_191

    .line 408
    :goto_197
    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    move-object v13, v3

    .line 413
    :goto_19c
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 414
    .line 415
    .line 416
    move-object/from16 v3, v21

    .line 417
    .line 418
    invoke-direct {v0, v13, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v13, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 422
    .line 423
    .line 424
    move-result-wide v21

    .line 425
    invoke-virtual {v12, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 426
    .line 427
    .line 428
    move-result-wide v6

    .line 429
    cmp-long v4, v21, v6

    .line 430
    .line 431
    if-nez v4, :cond_2a9

    .line 432
    .line 433
    if-nez p5, :cond_1b8

    .line 434
    .line 435
    invoke-virtual {v13, v9}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 436
    .line 437
    .line 438
    move-result v4

    .line 439
    if-ne v4, v10, :cond_2a9

    .line 440
    .line 441
    :cond_1b8
    invoke-virtual {v13, v11}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 442
    .line 443
    .line 444
    move-result v4

    .line 445
    if-ne v4, v8, :cond_2a3

    .line 446
    .line 447
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->hashes:Ljava/util/List;

    .line 448
    .line 449
    invoke-virtual {v12, v15}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 450
    .line 451
    .line 452
    move-result v4

    .line 453
    move-object/from16 v7, p3

    .line 454
    .line 455
    move-object/from16 v6, v26

    .line 456
    .line 457
    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v6

    .line 461
    const/4 v9, 0x0

    .line 462
    if-eqz p5, :cond_1d0

    .line 463
    .line 464
    goto :goto_1d1

    .line 465
    :cond_1d0
    move-object v6, v9

    .line 466
    :goto_1d1
    invoke-static {v13}, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->validateBinding(Lorg/json/JSONObject;)V

    .line 467
    .line 468
    .line 469
    if-eqz v6, :cond_1e9

    .line 470
    .line 471
    const-string v12, "observerApkSha256"

    .line 472
    .line 473
    invoke-virtual {v13, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v12

    .line 477
    invoke-static {v12, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v6

    .line 481
    if-eqz v6, :cond_1e3

    .line 482
    .line 483
    goto :goto_1e9

    .line 484
    :cond_1e3
    const-string v0, "CMT_USERS_PROBE_CODE_CHANGED"

    .line 485
    .line 486
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    return-void

    .line 490
    :cond_1e9
    :goto_1e9
    if-eqz v4, :cond_1ee

    .line 491
    .line 492
    const/16 v20, 0x0

    .line 493
    .line 494
    goto :goto_1fa

    .line 495
    :cond_1ee
    invoke-virtual {v13, v5}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 496
    .line 497
    .line 498
    move-result v4

    .line 499
    if-eqz v4, :cond_29d

    .line 500
    .line 501
    invoke-virtual {v13, v11}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 502
    .line 503
    .line 504
    move-result v4

    .line 505
    if-eqz v4, :cond_29d

    .line 506
    .line 507
    :goto_1fa
    invoke-static {v1, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Z

    .line 508
    .line 509
    .line 510
    move-result v4

    .line 511
    if-nez v4, :cond_203

    .line 512
    .line 513
    invoke-direct {v0, v1, v2, v13}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 514
    .line 515
    .line 516
    :cond_203
    if-eqz v20, :cond_21a

    .line 517
    .line 518
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v25

    .line 522
    const-string v26, "com.devsync.app"

    .line 523
    .line 524
    const-string v21, "/system/bin/cmd"

    .line 525
    .line 526
    const-string v22, "package"

    .line 527
    .line 528
    const-string v23, "install-existing"

    .line 529
    .line 530
    const-string v24, "--user"

    .line 531
    .line 532
    filled-new-array/range {v21 .. v26}, [Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v2

    .line 536
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$app([Ljava/lang/String;)Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    :cond_21a
    invoke-virtual {v13, v5}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 540
    .line 541
    .line 542
    move-result v2

    .line 543
    if-eqz v2, :cond_223

    .line 544
    .line 545
    invoke-direct {v0, v1, v8}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->hideOwnedLauncher(Ljava/io/File;I)V

    .line 546
    .line 547
    .line 548
    :cond_223
    new-instance v2, Lorg/json/JSONObject;

    .line 549
    .line 550
    invoke-virtual {v13}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    invoke-direct {v2, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    invoke-direct {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->nonce()Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v4

    .line 561
    invoke-virtual {v2, v14, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 562
    .line 563
    .line 564
    move-result-object v11

    .line 565
    if-eqz p5, :cond_244

    .line 566
    .line 567
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 568
    .line 569
    move-object/from16 v12, p6

    .line 570
    .line 571
    invoke-static {v1, v8, v12}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->archivedExpectedProof(Ljava/io/File;ILorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 572
    .line 573
    .line 574
    move-result-object v9

    .line 575
    move-object v8, v0

    .line 576
    move-object/from16 v21, v3

    .line 577
    .line 578
    move-object/from16 v2, v19

    .line 579
    .line 580
    goto :goto_270

    .line 581
    :cond_244
    move-object/from16 v12, p6

    .line 582
    .line 583
    new-instance v2, Ljava/io/File;

    .line 584
    .line 585
    move-object/from16 v4, v19

    .line 586
    .line 587
    invoke-direct {v2, v1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 591
    .line 592
    .line 593
    move-result v5

    .line 594
    if-eqz v5, :cond_254

    .line 595
    .line 596
    goto :goto_255

    .line 597
    :cond_254
    move-object v2, v9

    .line 598
    :goto_255
    if-eqz v2, :cond_26c

    .line 599
    .line 600
    new-instance v9, Lorg/json/JSONObject;

    .line 601
    .line 602
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 603
    .line 604
    const/4 v5, 0x4

    .line 605
    const/4 v6, 0x0

    .line 606
    move-object/from16 v21, v3

    .line 607
    .line 608
    move-object v2, v4

    .line 609
    const-wide/16 v3, 0x0

    .line 610
    .line 611
    move-object/from16 v8, p0

    .line 612
    .line 613
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v0

    .line 617
    invoke-direct {v9, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    goto :goto_270

    .line 621
    :cond_26c
    move-object v8, v0

    .line 622
    move-object/from16 v21, v3

    .line 623
    .line 624
    move-object v2, v4

    .line 625
    :goto_270
    if-nez v9, :cond_275

    .line 626
    .line 627
    const-string v0, "prepare"

    .line 628
    .line 629
    goto :goto_277

    .line 630
    :cond_275
    const-string v0, "observe"

    .line 631
    .line 632
    :goto_277
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 633
    .line 634
    .line 635
    invoke-direct {v8, v0, v11}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->probe(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    invoke-static {v11, v0, v9}, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->verify(Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 640
    .line 641
    .line 642
    new-instance v3, Ljava/io/File;

    .line 643
    .line 644
    invoke-direct {v3, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 648
    .line 649
    .line 650
    move-result v3

    .line 651
    if-nez v3, :cond_28f

    .line 652
    .line 653
    invoke-direct {v8, v1, v2, v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 654
    .line 655
    .line 656
    :cond_28f
    move-object v0, v8

    .line 657
    move-object v9, v12

    .line 658
    move-object/from16 v12, v16

    .line 659
    .line 660
    move/from16 v13, v17

    .line 661
    .line 662
    move/from16 v2, v18

    .line 663
    .line 664
    move-object/from16 v11, v21

    .line 665
    .line 666
    move-object/from16 v8, p4

    .line 667
    .line 668
    goto/16 :goto_5b

    .line 669
    .line 670
    :cond_29d
    const-string v0, "CMT_USERS_PROBE_REMOVED"

    .line 671
    .line 672
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 673
    .line 674
    .line 675
    return-void

    .line 676
    :cond_2a3
    const-string v0, "CMT_USERS_PROOF_UID"

    .line 677
    .line 678
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    return-void

    .line 682
    :cond_2a9
    const-string v0, "CMT_USERS_PREPARE_BOOT_CHANGED"

    .line 683
    .line 684
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 685
    .line 686
    .line 687
    return-void

    .line 688
    :cond_2af
    const-string v0, "CMT_USERS_UNLOCK_REQUIRED"

    .line 689
    .line 690
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 691
    .line 692
    .line 693
    :cond_2b4
    return-void
.end method

.method public static synthetic prepareProofs$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/String;ZLorg/json/JSONObject;ILjava/lang/Object;)V
    .registers 16

    .line 1
    and-int/lit8 p8, p7, 0x10

    .line 2
    .line 3
    if-eqz p8, :cond_5

    .line 4
    .line 5
    const/4 p5, 0x0

    .line 6
    :cond_5
    move v5, p5

    .line 7
    and-int/lit8 p5, p7, 0x20

    .line 8
    .line 9
    if-eqz p5, :cond_b

    .line 10
    .line 11
    const/4 p6, 0x0

    .line 12
    :cond_b
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move-object v4, p4

    .line 17
    move-object v6, p6

    .line 18
    invoke-direct/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->prepareProofs(Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/String;ZLorg/json/JSONObject;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private final preservation(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZZ)Lorg/json/JSONObject;
    .registers 32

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
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const-string v5, "68e93028-3805-44ff-aa02-0ac9a151fe0c"

    .line 22
    .line 23
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_24

    .line 28
    .line 29
    const-string v5, "ac56b032921ec0c6a974272decd6dfeee44c4ed92fd795ee558f5521ce1bfc94"

    .line 30
    .line 31
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-nez v5, :cond_34

    .line 36
    .line 37
    :cond_24
    const-string v5, "9a08f0d7-8391-4fbb-8e30-96403c803276"

    .line 38
    .line 39
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_36

    .line 44
    .line 45
    const-string v3, "e0f17ea14809f19281abe5b89eeb99a327edfb2e1a96acbbe411c1ffb4ce2aa0"

    .line 46
    .line 47
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_36

    .line 52
    .line 53
    :cond_34
    const/4 v15, 0x1

    .line 54
    goto :goto_37

    .line 55
    :cond_36
    const/4 v15, 0x0

    .line 56
    :goto_37
    xor-int/lit8 v3, v15, 0x1

    .line 57
    .line 58
    const/16 v16, 0x0

    .line 59
    .line 60
    const-string v4, "CMT_SPACE_PRESERVATION_SCOPE"

    .line 61
    .line 62
    if-nez v15, :cond_53

    .line 63
    .line 64
    if-eqz p3, :cond_4f

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    invoke-static {v2, v5}, Landroidx/core/os/BundleKt;->needsReview(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_4f

    .line 78
    .line 79
    goto :goto_53

    .line 80
    :cond_4f
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-object v16

    .line 84
    :cond_53
    :goto_53
    const-string v5, "data.policy"

    .line 85
    .line 86
    const-wide/16 v6, 0x10

    .line 87
    .line 88
    invoke-direct {v0, v1, v5, v6, v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    const-string v6, "keep"

    .line 101
    .line 102
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-eqz v5, :cond_424

    .line 107
    .line 108
    if-eqz p3, :cond_ba

    .line 109
    .line 110
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 111
    .line 112
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 113
    .line 114
    const/4 v11, 0x0

    .line 115
    const/16 v12, 0xfee

    .line 116
    .line 117
    const/4 v4, 0x0

    .line 118
    const/4 v5, 0x0

    .line 119
    const/4 v6, 0x0

    .line 120
    const-string v7, ""

    .line 121
    .line 122
    const/4 v8, 0x0

    .line 123
    const/4 v9, 0x0

    .line 124
    const/4 v10, 0x0

    .line 125
    move v14, v3

    .line 126
    move-object/from16 v3, p2

    .line 127
    .line 128
    invoke-direct/range {v2 .. v12}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 129
    .line 130
    .line 131
    move-object v9, v3

    .line 132
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-static {v3, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    iget-object v3, v2, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->stage:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 141
    .line 142
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->UNSTARTED:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 143
    .line 144
    if-ne v3, v4, :cond_b4

    .line 145
    .line 146
    invoke-static {v2}, Lkotlin/UnsignedKt;->getFacts(Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    iget-object v3, v3, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 154
    .line 155
    const-string v4, "users.before.json"

    .line 156
    .line 157
    invoke-interface {v3, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    if-nez v3, :cond_b4

    .line 162
    .line 163
    invoke-static {v2}, Lkotlin/UnsignedKt;->getFacts(Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 171
    .line 172
    const-string v3, "users.prepared.json"

    .line 173
    .line 174
    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    if-nez v2, :cond_b4

    .line 179
    .line 180
    goto :goto_bc

    .line 181
    :cond_b4
    const-string v0, "CMT_SPACE_PRESERVATION_WRITE_PENDING"

    .line 182
    .line 183
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    return-object v16

    .line 187
    :cond_ba
    move-object v9, v2

    .line 188
    move v14, v3

    .line 189
    :goto_bc
    invoke-direct/range {p0 .. p2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    const-string v2, "global"

    .line 194
    .line 195
    const-string v3, "boot_count"

    .line 196
    .line 197
    const-string v4, "/system/bin/settings"

    .line 198
    .line 199
    const-string v5, "get"

    .line 200
    .line 201
    filled-new-array {v4, v5, v2, v3}, [Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$app([Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v10

    .line 221
    if-eqz p3, :cond_e1

    .line 222
    .line 223
    move-object/from16 v11, v16

    .line 224
    .line 225
    goto :goto_f1

    .line 226
    :cond_e1
    new-instance v8, Lorg/json/JSONObject;

    .line 227
    .line 228
    const/4 v5, 0x4

    .line 229
    const/4 v6, 0x0

    .line 230
    const-string v2, "preservation.prepared.json"

    .line 231
    .line 232
    const-wide/16 v3, 0x0

    .line 233
    .line 234
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-direct {v8, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    move-object v11, v8

    .line 242
    :goto_f1
    if-eqz v11, :cond_fb

    .line 243
    .line 244
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 245
    .line 246
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 247
    .line 248
    .line 249
    invoke-direct {v2, v11, v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 250
    .line 251
    .line 252
    :cond_fb
    const-string v12, "Required value was null."

    .line 253
    .line 254
    const-string v2, "sourceBoot"

    .line 255
    .line 256
    if-eqz p4, :cond_116

    .line 257
    .line 258
    if-nez p3, :cond_110

    .line 259
    .line 260
    if-eqz v11, :cond_10c

    .line 261
    .line 262
    invoke-virtual {v11, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    if-le v10, v3, :cond_110

    .line 267
    .line 268
    goto :goto_116

    .line 269
    :cond_10c
    invoke-static {v12}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    return-object v16

    .line 273
    :cond_110
    const-string v0, "CMT_SPACE_PRESERVATION_TARGET_BOOT_UNCONFIRMED"

    .line 274
    .line 275
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    return-object v16

    .line 279
    :cond_116
    :goto_116
    const-string v3, "preservation.prepared.json"

    .line 280
    .line 281
    const-string v4, "preservation-private"

    .line 282
    .line 283
    if-nez v15, :cond_13c

    .line 284
    .line 285
    invoke-static {v1, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    sget-object v6, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 290
    .line 291
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    invoke-static {v5, v8}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 296
    .line 297
    .line 298
    move-result v5

    .line 299
    if-eqz v5, :cond_13c

    .line 300
    .line 301
    invoke-static {v1, v3}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 306
    .line 307
    .line 308
    move-result-object v6

    .line 309
    invoke-static {v5, v6}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    if-eqz v5, :cond_13c

    .line 314
    .line 315
    const/4 v5, 0x1

    .line 316
    goto :goto_13d

    .line 317
    :cond_13c
    const/4 v5, 0x0

    .line 318
    :goto_13d
    invoke-direct {v0, v1, v9, v14, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->preservationSnapshot(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZZ)Lkotlin/Pair;

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    const-string v15, "state"

    .line 323
    .line 324
    if-nez v5, :cond_154

    .line 325
    .line 326
    new-instance v0, Lorg/json/JSONObject;

    .line 327
    .line 328
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 329
    .line 330
    .line 331
    const-string v1, "NOT_REQUIRED"

    .line 332
    .line 333
    invoke-virtual {v0, v15, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    return-object v0

    .line 341
    :cond_154
    iget-object v6, v5, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast v6, Lorg/json/JSONObject;

    .line 344
    .line 345
    iget-object v5, v5, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 346
    .line 347
    check-cast v5, Lorg/json/JSONObject;

    .line 348
    .line 349
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    new-instance v13, Ljava/io/File;

    .line 354
    .line 355
    invoke-direct {v13, v1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    if-eqz p3, :cond_1a6

    .line 359
    .line 360
    invoke-virtual {v13}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    sget-object v18, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 365
    .line 366
    move-object/from16 v19, v2

    .line 367
    .line 368
    filled-new-array/range {v18 .. v18}, [Ljava/nio/file/LinkOption;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    invoke-static {v4, v2}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    if-eqz v2, :cond_1a3

    .line 377
    .line 378
    invoke-virtual {v13}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    const-string v4, "rwx------"

    .line 383
    .line 384
    invoke-static {v4}, Ljava/nio/file/attribute/PosixFilePermissions;->fromString(Ljava/lang/String;)Ljava/util/Set;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    invoke-static {v4}, Ljava/nio/file/attribute/PosixFilePermissions;->asFileAttribute(Ljava/util/Set;)Ljava/nio/file/attribute/FileAttribute;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    filled-new-array {v4}, [Ljava/nio/file/attribute/FileAttribute;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    invoke-static {v2, v4}, Ljava/nio/file/Files;->createDirectory(Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v13}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    invoke-static {v4}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 408
    .line 409
    .line 410
    move-result-object v4

    .line 411
    iget v4, v4, Landroid/system/StructStat;->st_uid:I

    .line 412
    .line 413
    move-object/from16 v18, v3

    .line 414
    .line 415
    const/4 v3, -0x1

    .line 416
    invoke-static {v2, v4, v3}, Landroid/system/Os;->chown(Ljava/lang/String;II)V

    .line 417
    .line 418
    .line 419
    goto :goto_1a9

    .line 420
    :cond_1a3
    :goto_1a3
    move-object/from16 v18, v3

    .line 421
    .line 422
    goto :goto_1a9

    .line 423
    :cond_1a6
    move-object/from16 v19, v2

    .line 424
    .line 425
    goto :goto_1a3

    .line 426
    :goto_1a9
    invoke-virtual {v13}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    invoke-static {v2}, Landroid/system/Os;->lstat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    iget v3, v2, Landroid/system/StructStat;->st_mode:I

    .line 435
    .line 436
    invoke-static {v3}, Landroid/system/OsConstants;->S_ISDIR(I)Z

    .line 437
    .line 438
    .line 439
    move-result v3

    .line 440
    if-eqz v3, :cond_41e

    .line 441
    .line 442
    iget v3, v2, Landroid/system/StructStat;->st_mode:I

    .line 443
    .line 444
    and-int/lit8 v3, v3, 0x3f

    .line 445
    .line 446
    if-nez v3, :cond_41e

    .line 447
    .line 448
    iget v3, v2, Landroid/system/StructStat;->st_uid:I

    .line 449
    .line 450
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    invoke-static {v4}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 455
    .line 456
    .line 457
    move-result-object v4

    .line 458
    iget v4, v4, Landroid/system/StructStat;->st_uid:I

    .line 459
    .line 460
    if-ne v3, v4, :cond_41e

    .line 461
    .line 462
    new-instance v3, Ljava/io/File;

    .line 463
    .line 464
    const-string v4, "user10.zip"

    .line 465
    .line 466
    invoke-direct {v3, v13, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    const-string v4, "snapshot"

    .line 470
    .line 471
    const-string v13, "backup"

    .line 472
    .line 473
    const/16 v20, 0xa

    .line 474
    .line 475
    const-string v9, "preservation.backup.json"

    .line 476
    .line 477
    move-object/from16 v21, v3

    .line 478
    .line 479
    if-eqz p3, :cond_220

    .line 480
    .line 481
    invoke-static {v1, v9}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 482
    .line 483
    .line 484
    move-result-object v3

    .line 485
    sget-object v22, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 486
    .line 487
    move-object/from16 v23, v12

    .line 488
    .line 489
    filled-new-array/range {v22 .. v22}, [Ljava/nio/file/LinkOption;

    .line 490
    .line 491
    .line 492
    move-result-object v12

    .line 493
    invoke-static {v3, v12}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 494
    .line 495
    .line 496
    move-result v3

    .line 497
    if-eqz v3, :cond_222

    .line 498
    .line 499
    invoke-static/range {v20 .. v20}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 500
    .line 501
    .line 502
    move-result-object v3

    .line 503
    invoke-virtual/range {v21 .. v21}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 504
    .line 505
    .line 506
    move-result-object v12

    .line 507
    invoke-static {v3, v12, v7, v5}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->create(Ljava/util/List;Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    invoke-virtual/range {v21 .. v21}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v5

    .line 515
    iget v2, v2, Landroid/system/StructStat;->st_uid:I

    .line 516
    .line 517
    const/4 v12, -0x1

    .line 518
    invoke-static {v5, v2, v12}, Landroid/system/Os;->chown(Ljava/lang/String;II)V

    .line 519
    .line 520
    .line 521
    new-instance v2, Lorg/json/JSONObject;

    .line 522
    .line 523
    invoke-virtual {v7}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v5

    .line 527
    invoke-direct {v2, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v2, v13, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    invoke-virtual {v2, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 539
    .line 540
    .line 541
    invoke-direct {v0, v1, v9, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 542
    .line 543
    .line 544
    goto :goto_222

    .line 545
    :cond_220
    move-object/from16 v23, v12

    .line 546
    .line 547
    :cond_222
    :goto_222
    new-instance v2, Lorg/json/JSONObject;

    .line 548
    .line 549
    move-object v3, v6

    .line 550
    const-wide/32 v5, 0x200000

    .line 551
    .line 552
    .line 553
    invoke-direct {v0, v1, v9, v5, v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v5

    .line 557
    invoke-direct {v2, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 561
    .line 562
    .line 563
    invoke-direct {v0, v2, v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v2, v13}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 567
    .line 568
    .line 569
    move-result-object v9

    .line 570
    invoke-virtual/range {v21 .. v21}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 571
    .line 572
    .line 573
    move-result-object v5

    .line 574
    invoke-static {v5, v9, v7}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->verify(Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 575
    .line 576
    .line 577
    new-instance v5, Lorg/json/JSONObject;

    .line 578
    .line 579
    invoke-virtual {v7}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v6

    .line 583
    invoke-direct {v5, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v5, v13, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 587
    .line 588
    .line 589
    move-result-object v5

    .line 590
    const-string v12, "preservedUser"

    .line 591
    .line 592
    move/from16 v6, v20

    .line 593
    .line 594
    invoke-virtual {v5, v12, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 595
    .line 596
    .line 597
    move-result-object v5

    .line 598
    const-string v6, "scope"

    .line 599
    .line 600
    const-string v13, "DE data and user metadata; not a complete device or key backup"

    .line 601
    .line 602
    invoke-virtual {v5, v6, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 603
    .line 604
    .line 605
    move-result-object v5

    .line 606
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 607
    .line 608
    .line 609
    const-string v6, "preservation.backup.summary.json"

    .line 610
    .line 611
    invoke-direct {v0, v1, v6, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 612
    .line 613
    .line 614
    const-string v5, "treeSha256"

    .line 615
    .line 616
    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v5

    .line 620
    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    move-result v5

    .line 624
    const-string v13, "CMT_SPACE_PRESERVATION_SOURCE_CHANGED"

    .line 625
    .line 626
    if-eqz v5, :cond_418

    .line 627
    .line 628
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 629
    .line 630
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 631
    .line 632
    .line 633
    move-result-object v2

    .line 634
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 635
    .line 636
    .line 637
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v2

    .line 641
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v4

    .line 645
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 646
    .line 647
    .line 648
    move-result v2

    .line 649
    if-eqz v2, :cond_418

    .line 650
    .line 651
    if-eqz p3, :cond_2ac

    .line 652
    .line 653
    move-object v2, v3

    .line 654
    move-object v3, v7

    .line 655
    const/16 v7, 0x30

    .line 656
    .line 657
    move-object v4, v8

    .line 658
    const/4 v8, 0x0

    .line 659
    move-object v5, v4

    .line 660
    const-string v4, "preservation.users"

    .line 661
    .line 662
    move-object v6, v5

    .line 663
    const/4 v5, 0x0

    .line 664
    move-object/from16 v17, v6

    .line 665
    .line 666
    const/4 v6, 0x0

    .line 667
    move-object/from16 v26, v17

    .line 668
    .line 669
    move-object/from16 v17, v13

    .line 670
    .line 671
    move-object/from16 v13, v26

    .line 672
    .line 673
    move-object/from16 v26, v19

    .line 674
    .line 675
    move/from16 v19, v14

    .line 676
    .line 677
    move-object/from16 v14, v26

    .line 678
    .line 679
    invoke-static/range {v0 .. v8}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->prepareProofs$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/String;ZLorg/json/JSONObject;ILjava/lang/Object;)V

    .line 680
    .line 681
    .line 682
    move-object v8, v2

    .line 683
    move-object v7, v3

    .line 684
    goto :goto_2b6

    .line 685
    :cond_2ac
    move-object/from16 v17, v19

    .line 686
    .line 687
    move/from16 v19, v14

    .line 688
    .line 689
    move-object/from16 v14, v17

    .line 690
    .line 691
    move-object/from16 v17, v13

    .line 692
    .line 693
    move-object v13, v8

    .line 694
    move-object v8, v3

    .line 695
    :goto_2b6
    const/16 v5, 0x8

    .line 696
    .line 697
    const/4 v6, 0x0

    .line 698
    const/4 v4, 0x0

    .line 699
    move-object/from16 v0, p0

    .line 700
    .line 701
    move-object/from16 v1, p1

    .line 702
    .line 703
    move-object/from16 v2, p2

    .line 704
    .line 705
    move/from16 v3, v19

    .line 706
    .line 707
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->preservationSnapshot$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZZILjava/lang/Object;)Lkotlin/Pair;

    .line 708
    .line 709
    .line 710
    move-result-object v2

    .line 711
    if-eqz v2, :cond_414

    .line 712
    .line 713
    iget-object v0, v2, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 714
    .line 715
    check-cast v0, Lorg/json/JSONObject;

    .line 716
    .line 717
    iget-object v1, v2, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 718
    .line 719
    check-cast v1, Lorg/json/JSONObject;

    .line 720
    .line 721
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 722
    .line 723
    .line 724
    move-result-object v2

    .line 725
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v3

    .line 729
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 730
    .line 731
    .line 732
    move-result v2

    .line 733
    if-eqz v2, :cond_410

    .line 734
    .line 735
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    move-result-object v1

    .line 739
    invoke-virtual {v13, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 740
    .line 741
    .line 742
    move-result v1

    .line 743
    if-eqz v1, :cond_410

    .line 744
    .line 745
    new-instance v8, Lorg/json/JSONArray;

    .line 746
    .line 747
    invoke-direct {v8}, Lorg/json/JSONArray;-><init>()V

    .line 748
    .line 749
    .line 750
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requiredUsers(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 751
    .line 752
    .line 753
    move-result-object v0

    .line 754
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 755
    .line 756
    .line 757
    move-result v1

    .line 758
    const/4 v2, 0x0

    .line 759
    :goto_2f6
    if-ge v2, v1, :cond_38c

    .line 760
    .line 761
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 762
    .line 763
    .line 764
    move-result-object v3

    .line 765
    add-int/lit8 v16, v2, 0x1

    .line 766
    .line 767
    check-cast v3, Ljava/lang/Number;

    .line 768
    .line 769
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 770
    .line 771
    .line 772
    move-result v2

    .line 773
    new-instance v3, Lorg/json/JSONObject;

    .line 774
    .line 775
    const-string v4, ".intent.json"

    .line 776
    .line 777
    const-string v5, "preservation.users."

    .line 778
    .line 779
    invoke-static {v5, v2, v4}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v4

    .line 783
    move-object v6, v5

    .line 784
    const/4 v5, 0x4

    .line 785
    move-object/from16 v17, v6

    .line 786
    .line 787
    const/4 v6, 0x0

    .line 788
    move/from16 v21, v2

    .line 789
    .line 790
    move-object/from16 v19, v3

    .line 791
    .line 792
    move-object v2, v4

    .line 793
    const-wide/16 v3, 0x0

    .line 794
    .line 795
    move/from16 v22, v21

    .line 796
    .line 797
    move-object/from16 v21, v7

    .line 798
    .line 799
    move/from16 v7, v22

    .line 800
    .line 801
    move-object/from16 v24, v9

    .line 802
    .line 803
    move-object/from16 v22, v12

    .line 804
    .line 805
    move-object/from16 v9, v17

    .line 806
    .line 807
    move-object/from16 v12, v19

    .line 808
    .line 809
    move-object/from16 v17, v0

    .line 810
    .line 811
    move/from16 v19, v1

    .line 812
    .line 813
    move-object/from16 v0, p0

    .line 814
    .line 815
    move-object/from16 v1, p1

    .line 816
    .line 817
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 818
    .line 819
    .line 820
    move-result-object v2

    .line 821
    invoke-direct {v12, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 822
    .line 823
    .line 824
    const-string v1, "nonce"

    .line 825
    .line 826
    invoke-direct {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->nonce()Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v2

    .line 830
    invoke-virtual {v12, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 831
    .line 832
    .line 833
    move-result-object v12

    .line 834
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->hashes:Ljava/util/List;

    .line 835
    .line 836
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 837
    .line 838
    .line 839
    const-string v1, "observe"

    .line 840
    .line 841
    invoke-direct {v0, v1, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->probe(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 842
    .line 843
    .line 844
    move-result-object v1

    .line 845
    new-instance v2, Lorg/json/JSONObject;

    .line 846
    .line 847
    const-string v3, ".proof.json"

    .line 848
    .line 849
    invoke-static {v9, v7, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 850
    .line 851
    .line 852
    move-result-object v3

    .line 853
    move-object v9, v2

    .line 854
    move-object v2, v3

    .line 855
    const-wide/16 v3, 0x0

    .line 856
    .line 857
    move-object/from16 v25, v13

    .line 858
    .line 859
    move-object v13, v9

    .line 860
    move-object v9, v1

    .line 861
    move-object/from16 v1, p1

    .line 862
    .line 863
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 864
    .line 865
    .line 866
    move-result-object v2

    .line 867
    invoke-direct {v13, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 868
    .line 869
    .line 870
    invoke-static {v12, v9, v13}, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->verify(Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 871
    .line 872
    .line 873
    new-instance v2, Lorg/json/JSONObject;

    .line 874
    .line 875
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 876
    .line 877
    .line 878
    const-string v3, "id"

    .line 879
    .line 880
    invoke-virtual {v2, v3, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 881
    .line 882
    .line 883
    move-result-object v2

    .line 884
    const-string v3, "VERIFIED"

    .line 885
    .line 886
    invoke-virtual {v2, v15, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 887
    .line 888
    .line 889
    move-result-object v2

    .line 890
    invoke-virtual {v8, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 891
    .line 892
    .line 893
    move/from16 v2, v16

    .line 894
    .line 895
    move-object/from16 v0, v17

    .line 896
    .line 897
    move/from16 v1, v19

    .line 898
    .line 899
    move-object/from16 v7, v21

    .line 900
    .line 901
    move-object/from16 v12, v22

    .line 902
    .line 903
    move-object/from16 v9, v24

    .line 904
    .line 905
    move-object/from16 v13, v25

    .line 906
    .line 907
    goto/16 :goto_2f6

    .line 908
    .line 909
    :cond_38c
    move-object/from16 v0, p0

    .line 910
    .line 911
    move-object/from16 v1, p1

    .line 912
    .line 913
    move-object/from16 v21, v7

    .line 914
    .line 915
    move-object/from16 v24, v9

    .line 916
    .line 917
    move-object/from16 v22, v12

    .line 918
    .line 919
    move-object/from16 v25, v13

    .line 920
    .line 921
    new-instance v2, Lorg/json/JSONObject;

    .line 922
    .line 923
    invoke-virtual/range {v21 .. v21}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v3

    .line 927
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 928
    .line 929
    .line 930
    if-eqz p4, :cond_3a6

    .line 931
    .line 932
    const-string v3, "TARGET_OBSERVED_PENDING_REVIEW"

    .line 933
    .line 934
    goto :goto_3a8

    .line 935
    :cond_3a6
    const-string v3, "PREPARATION_ONLY"

    .line 936
    .line 937
    :goto_3a8
    invoke-virtual {v2, v15, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 938
    .line 939
    .line 940
    move-result-object v2

    .line 941
    if-eqz v11, :cond_3b3

    .line 942
    .line 943
    invoke-virtual {v11, v14}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 944
    .line 945
    .line 946
    move-result v3

    .line 947
    goto :goto_3b4

    .line 948
    :cond_3b3
    move v3, v10

    .line 949
    :goto_3b4
    invoke-virtual {v2, v14, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 950
    .line 951
    .line 952
    move-result-object v2

    .line 953
    const-string v3, "observedBoot"

    .line 954
    .line 955
    invoke-virtual {v2, v3, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 956
    .line 957
    .line 958
    move-result-object v2

    .line 959
    const-string v3, "dataRetentionAccepted"

    .line 960
    .line 961
    const/4 v4, 0x0

    .line 962
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 963
    .line 964
    .line 965
    move-result-object v2

    .line 966
    const-string v3, "romWriteAllowed"

    .line 967
    .line 968
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 969
    .line 970
    .line 971
    move-result-object v2

    .line 972
    const-string v3, "backupVerified"

    .line 973
    .line 974
    const/4 v4, 0x1

    .line 975
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 976
    .line 977
    .line 978
    move-result-object v2

    .line 979
    const-string v3, "deTreeSha256"

    .line 980
    .line 981
    move-object/from16 v13, v25

    .line 982
    .line 983
    invoke-virtual {v2, v3, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 984
    .line 985
    .line 986
    move-result-object v2

    .line 987
    const-string v3, "sha256"

    .line 988
    .line 989
    move-object/from16 v4, v24

    .line 990
    .line 991
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 992
    .line 993
    .line 994
    move-result-object v3

    .line 995
    const-string v5, "archiveSha256"

    .line 996
    .line 997
    invoke-virtual {v2, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 998
    .line 999
    .line 1000
    move-result-object v2

    .line 1001
    const-string v3, "bytes"

    .line 1002
    .line 1003
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 1004
    .line 1005
    .line 1006
    move-result-wide v3

    .line 1007
    const-string v5, "archiveBytes"

    .line 1008
    .line 1009
    invoke-virtual {v2, v5, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v2

    .line 1013
    const-string v3, "protectedUsers"

    .line 1014
    .line 1015
    invoke-virtual {v2, v3, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v2

    .line 1019
    move-object/from16 v3, v22

    .line 1020
    .line 1021
    const/16 v6, 0xa

    .line 1022
    .line 1023
    invoke-virtual {v2, v3, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v2

    .line 1027
    if-eqz p3, :cond_407

    .line 1028
    .line 1029
    move-object/from16 v3, v18

    .line 1030
    .line 1031
    goto :goto_409

    .line 1032
    :cond_407
    const-string v3, "preservation.observed.json"

    .line 1033
    .line 1034
    :goto_409
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1035
    .line 1036
    .line 1037
    invoke-direct {v0, v1, v3, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 1038
    .line 1039
    .line 1040
    return-object v2

    .line 1041
    :cond_410
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1042
    .line 1043
    .line 1044
    return-object v16

    .line 1045
    :cond_414
    invoke-static/range {v23 .. v23}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1046
    .line 1047
    .line 1048
    return-object v16

    .line 1049
    :cond_418
    move-object/from16 v17, v13

    .line 1050
    .line 1051
    invoke-static/range {v17 .. v17}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1052
    .line 1053
    .line 1054
    return-object v16

    .line 1055
    :cond_41e
    const-string v0, "CMT_SPACE_BACKUP_DIRECTORY"

    .line 1056
    .line 1057
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1058
    .line 1059
    .line 1060
    return-object v16

    .line 1061
    :cond_424
    invoke-static {v4}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1062
    .line 1063
    .line 1064
    return-object v16
.end method

.method private final preservationSnapshot(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZZ)Lkotlin/Pair;
    .registers 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Lcom/xuannguyen/cmtoppo/core/RomProfile;",
            "ZZ)",
            "Lkotlin/Pair;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v3, 0x2

    .line 11
    invoke-static {v3, v2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$default(ILjava/lang/String;)Lorg/json/JSONObject;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v4, "users"

    .line 16
    .line 17
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, 0x0

    .line 26
    invoke-static {v6, v5}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    new-instance v7, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-static {v5}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    :goto_2a
    move-object v8, v5

    .line 44
    check-cast v8, Lkotlin/ranges/IntProgressionIterator;

    .line 45
    .line 46
    iget-boolean v9, v8, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 47
    .line 48
    if-eqz v9, :cond_35

    .line 49
    .line 50
    invoke-static {v8, v4, v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 51
    .line 52
    .line 53
    goto :goto_2a

    .line 54
    :cond_35
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    const/4 v5, 0x0

    .line 59
    move-object v9, v5

    .line 60
    move v8, v6

    .line 61
    move v10, v8

    .line 62
    :cond_3d
    :goto_3d
    const/4 v11, 0x1

    .line 63
    const/16 v12, 0xa

    .line 64
    .line 65
    if-ge v10, v4, :cond_5a

    .line 66
    .line 67
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v13

    .line 71
    add-int/lit8 v10, v10, 0x1

    .line 72
    .line 73
    move-object v14, v13

    .line 74
    check-cast v14, Lorg/json/JSONObject;

    .line 75
    .line 76
    const-string v15, "id"

    .line 77
    .line 78
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v14

    .line 82
    if-ne v14, v12, :cond_3d

    .line 83
    .line 84
    if-eqz v8, :cond_57

    .line 85
    .line 86
    :goto_55
    move-object v9, v5

    .line 87
    goto :goto_5d

    .line 88
    :cond_57
    move v8, v11

    .line 89
    move-object v9, v13

    .line 90
    goto :goto_3d

    .line 91
    :cond_5a
    if-nez v8, :cond_5d

    .line 92
    .line 93
    goto :goto_55

    .line 94
    :cond_5d
    :goto_5d
    check-cast v9, Lorg/json/JSONObject;

    .line 95
    .line 96
    if-nez v9, :cond_64

    .line 97
    .line 98
    if-eqz p4, :cond_64

    .line 99
    .line 100
    goto :goto_7a

    .line 101
    :cond_64
    if-eqz v9, :cond_114

    .line 102
    .line 103
    invoke-static {v12}, Landroidx/compose/ui/unit/DpKt;->describe(I)Lorg/json/JSONObject;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    if-eqz p4, :cond_7b

    .line 108
    .line 109
    const-string v7, "identity"

    .line 110
    .line 111
    invoke-virtual {v4, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    const-string v8, "initialized"

    .line 116
    .line 117
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-eqz v7, :cond_7b

    .line 122
    .line 123
    :goto_7a
    return-object v5

    .line 124
    :cond_7b
    const-string v7, "preservationEvidence"

    .line 125
    .line 126
    invoke-virtual {v9, v7, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 127
    .line 128
    .line 129
    if-nez v1, :cond_8f

    .line 130
    .line 131
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->id:Ljava/lang/String;

    .line 132
    .line 133
    const-string v7, "v2_x9pro_glo17_102_full_keep"

    .line 134
    .line 135
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-eqz v4, :cond_8f

    .line 140
    .line 141
    invoke-static {v9, v11}, Landroidx/core/os/BundleKt;->requireDormant(Lorg/json/JSONObject;Z)V

    .line 142
    .line 143
    .line 144
    :cond_8f
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 145
    .line 146
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    const-string v8, "5f81e870a3f5aa32f9f897593ea22ab7619065ab1f8df0ccd23d2771f8407df5"

    .line 159
    .line 160
    invoke-virtual {v4, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    if-eqz v8, :cond_bb

    .line 165
    .line 166
    const-string v3, "0474cca1-3b7c-423b-86ae-428851778d95"

    .line 167
    .line 168
    invoke-virtual {v7, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-eqz v3, :cond_af

    .line 173
    .line 174
    move-object v3, v5

    .line 175
    goto :goto_b1

    .line 176
    :cond_af
    const-string v3, "070c6ab85914370a1c7e6e32ea7376f98a620eb6259a1d3eea4bfedc6764ce08"

    .line 177
    .line 178
    :goto_b1
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    new-instance v7, Lkotlin/Pair;

    .line 183
    .line 184
    invoke-direct {v7, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    goto :goto_d0

    .line 188
    :cond_bb
    const-string v7, "6f2dda3719b1e895b86761a998bfbb842dccfdf4f54ff48665d444cac575e2a3"

    .line 189
    .line 190
    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-eqz v4, :cond_cf

    .line 195
    .line 196
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    new-instance v7, Lkotlin/Pair;

    .line 201
    .line 202
    const-string v4, "2968c43c22e02aec51c9c69700be78cea5d3aa109634be0c4bc2aece05f721a8"

    .line 203
    .line 204
    invoke-direct {v7, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    goto :goto_d0

    .line 208
    :cond_cf
    move-object v7, v5

    .line 209
    :goto_d0
    if-eqz v7, :cond_ef

    .line 210
    .line 211
    iget-object v3, v7, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 212
    .line 213
    if-eqz v1, :cond_e9

    .line 214
    .line 215
    if-eqz v3, :cond_ef

    .line 216
    .line 217
    invoke-static {}, Landroidx/compose/ui/unit/DpKt;->deDigest()Lorg/json/JSONObject;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    const-string v8, "sha256"

    .line 222
    .line 223
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    if-eqz v3, :cond_e9

    .line 232
    .line 233
    goto :goto_ef

    .line 234
    :cond_e9
    const-string v0, "CMT_SPACE_PRESERVATION_SOURCE_CHANGED"

    .line 235
    .line 236
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    return-object v5

    .line 240
    :cond_ef
    :goto_ef
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 241
    .line 242
    if-eqz v0, :cond_10e

    .line 243
    .line 244
    if-eqz v7, :cond_fd

    .line 245
    .line 246
    iget-object v3, v7, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v3, Ljava/lang/Number;

    .line 249
    .line 250
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    :cond_fd
    invoke-static {v2, v0, v1, v6}, Landroidx/core/os/BundleKt;->classify(Lorg/json/JSONObject;Lorg/json/JSONObject;ZI)V

    .line 255
    .line 256
    .line 257
    invoke-static {v12}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    new-instance v1, Lkotlin/Pair;

    .line 266
    .line 267
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    return-object v1

    .line 271
    :cond_10e
    const-string v0, "Required value was null."

    .line 272
    .line 273
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    return-object v5

    .line 277
    :cond_114
    const-string v0, "CMT_SPACE_PRESERVATION_IDENTITY_CHANGED"

    .line 278
    .line 279
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    return-object v5
.end method

.method public static synthetic preservationSnapshot$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZZILjava/lang/Object;)Lkotlin/Pair;
    .registers 7

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_5

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_5
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->preservationSnapshot(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZZ)Lkotlin/Pair;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final probe(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .registers 13

    .line 1
    const-string p0, "removeContentProviderExternal"

    .line 2
    .line 3
    invoke-static {p2}, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->validateBinding(Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "userId"

    .line 7
    .line 8
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v1, "android.app.ActivityManager"

    .line 13
    .line 14
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "getService"

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v3, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const-class v4, Ljava/lang/String;

    .line 34
    .line 35
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 36
    .line 37
    const-class v6, Landroid/os/IBinder;

    .line 38
    .line 39
    filled-new-array {v4, v5, v6, v4}, [Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    const-string v7, "getContentProviderExternal"

    .line 44
    .line 45
    invoke-virtual {v2, v7, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const/4 v5, 0x0

    .line 50
    move-object v7, v3

    .line 51
    :goto_32
    const-string v8, "com.devsync.app.keep-profile-probe"

    .line 52
    .line 53
    const/16 v9, 0xa

    .line 54
    .line 55
    if-ge v5, v9, :cond_52

    .line 56
    .line 57
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    filled-new-array {v8, v7, v3, v8}, [Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {v2, v1, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    if-nez v7, :cond_52

    .line 70
    .line 71
    const/16 v8, 0x9

    .line 72
    .line 73
    if-ge v5, v8, :cond_4f

    .line 74
    .line 75
    const-wide/16 v8, 0x12c

    .line 76
    .line 77
    invoke-static {v8, v9}, Ljava/lang/Thread;->sleep(J)V

    .line 78
    .line 79
    .line 80
    :cond_4f
    add-int/lit8 v5, v5, 0x1

    .line 81
    .line 82
    goto :goto_32

    .line 83
    :cond_52
    if-eqz v7, :cond_e2

    .line 84
    .line 85
    :try_start_54
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v2, "provider"

    .line 90
    .line 91
    invoke-virtual {v0, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const-string v5, "call"

    .line 104
    .line 105
    const-class v7, Landroid/content/AttributionSource;

    .line 106
    .line 107
    const-class v9, Landroid/os/Bundle;

    .line 108
    .line 109
    filled-new-array {v7, v4, v4, v4, v9}, [Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    invoke-virtual {v2, v5, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    new-instance v5, Landroid/content/AttributionSource$Builder;

    .line 118
    .line 119
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    invoke-direct {v5, v7}, Landroid/content/AttributionSource$Builder;-><init>(I)V

    .line 124
    .line 125
    .line 126
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    const/16 v9, 0x7d0

    .line 131
    .line 132
    if-ne v7, v9, :cond_8a

    .line 133
    .line 134
    const-string v7, "com.android.shell"

    .line 135
    .line 136
    goto :goto_8c

    .line 137
    :catchall_88
    move-exception p1

    .line 138
    goto :goto_ce

    .line 139
    :cond_8a
    const-string v7, "root"

    .line 140
    .line 141
    :goto_8c
    invoke-virtual {v5, v7}, Landroid/content/AttributionSource$Builder;->setPackageName(Ljava/lang/String;)Landroid/content/AttributionSource$Builder;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-virtual {v5}, Landroid/content/AttributionSource$Builder;->build()Landroid/content/AttributionSource;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    filled-new-array {v5, v8, p1, p2, v3}, [Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {v2, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    check-cast p1, Landroid/os/Bundle;

    .line 165
    .line 166
    new-instance p2, Lorg/json/JSONObject;

    .line 167
    .line 168
    const-string v0, "result"

    .line 169
    .line 170
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    if-eqz p1, :cond_c6

    .line 175
    .line 176
    invoke-direct {p2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_b2
    .catchall {:try_start_54 .. :try_end_b2} :catchall_88

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    filled-new-array {v4, v6}, [Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {p1, p0, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    filled-new-array {v8, v3}, [Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {p0, v1, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    return-object p2

    .line 199
    :cond_c6
    :try_start_c6
    const-string p1, "Required value was null."

    .line 200
    .line 201
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 202
    .line 203
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw p2
    :try_end_ce
    .catchall {:try_start_c6 .. :try_end_ce} :catchall_88

    .line 207
    :goto_ce
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    filled-new-array {v4, v6}, [Ljava/lang/Class;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-virtual {p2, p0, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    filled-new-array {v8, v3}, [Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    invoke-virtual {p0, v1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    throw p1

    .line 227
    :cond_e2
    const-string p0, "CMT_USERS_PROVIDER_UNAVAILABLE"

    .line 228
    .line 229
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    return-object v3
.end method

.method private final read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;
    .registers 9

    .line 1
    new-instance p0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Landroid/system/Os;->lstat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget p2, p1, Landroid/system/StructStat;->st_mode:I

    .line 15
    .line 16
    invoke-static {p2}, Landroid/system/OsConstants;->S_ISREG(I)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_2e

    .line 21
    .line 22
    iget-wide v0, p1, Landroid/system/StructStat;->st_nlink:J

    .line 23
    .line 24
    const-wide/16 v2, 0x1

    .line 25
    .line 26
    cmp-long p2, v0, v2

    .line 27
    .line 28
    if-nez p2, :cond_2e

    .line 29
    .line 30
    iget-wide p1, p1, Landroid/system/StructStat;->st_size:J

    .line 31
    .line 32
    cmp-long v0, v2, p1

    .line 33
    .line 34
    if-gtz v0, :cond_2e

    .line 35
    .line 36
    cmp-long p1, p1, p3

    .line 37
    .line 38
    if-gtz p1, :cond_2e

    .line 39
    .line 40
    sget-object p1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 41
    .line 42
    invoke-static {p0, p1}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_2e
    const-string p0, "CMT_USERS_RECORD_UNREADABLE"

    .line 48
    .line 49
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    return-object p0
.end method

.method public static synthetic read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;
    .registers 7

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_7

    .line 4
    .line 5
    const-wide/32 p3, 0x10000

    .line 6
    .line 7
    .line 8
    :cond_7
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private final refreshPreservation(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;I)Lorg/json/JSONObject;
    .registers 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    move/from16 v10, p3

    .line 8
    .line 9
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 10
    .line 11
    invoke-static/range {p1 .. p3}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->requireFreshSourceRefreshReady(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;I)V

    .line 12
    .line 13
    .line 14
    invoke-direct/range {p0 .. p2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    move-result-object v11

    .line 18
    invoke-static {v9}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->refreshPreservation$collect(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lorg/json/JSONObject;

    .line 23
    .line 24
    const-string v4, "preservation.backup.json"

    .line 25
    .line 26
    const-wide/32 v5, 0x200000

    .line 27
    .line 28
    .line 29
    invoke-direct {v0, v1, v4, v5, v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v4, "snapshot"

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    const/4 v12, 0x0

    .line 48
    invoke-static {v3, v2, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requireSameIdentity(Lorg/json/JSONObject;Lorg/json/JSONObject;Z)V

    .line 49
    .line 50
    .line 51
    const-string v7, "users"

    .line 52
    .line 53
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    move v8, v12

    .line 62
    :goto_3d
    const-string v13, "id"

    .line 63
    .line 64
    if-ge v8, v7, :cond_89

    .line 65
    .line 66
    invoke-virtual {v3, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 67
    .line 68
    .line 69
    move-result-object v14

    .line 70
    invoke-virtual {v14, v13}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v13

    .line 74
    invoke-direct {v0, v2, v13}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 75
    .line 76
    .line 77
    move-result-object v13

    .line 78
    const-string v15, "protectedPackageIdentities"

    .line 79
    .line 80
    invoke-virtual {v13, v15}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 81
    .line 82
    .line 83
    move-result-object v15

    .line 84
    invoke-virtual {v15}, Lorg/json/JSONArray;->length()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    invoke-static {v12, v5}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    new-instance v6, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-static {v5}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 95
    .line 96
    .line 97
    move-result v12

    .line 98
    invoke-direct {v6, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    :goto_68
    move-object v12, v5

    .line 106
    check-cast v12, Lkotlin/ranges/IntProgressionIterator;

    .line 107
    .line 108
    move-object/from16 v18, v3

    .line 109
    .line 110
    iget-boolean v3, v12, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 111
    .line 112
    if-eqz v3, :cond_77

    .line 113
    .line 114
    invoke-static {v12, v15, v6}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 115
    .line 116
    .line 117
    move-object/from16 v3, v18

    .line 118
    .line 119
    goto :goto_68

    .line 120
    :cond_77
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 125
    .line 126
    invoke-static {v14, v13, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requirePrivatePackageRow(Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Set;)V

    .line 127
    .line 128
    .line 129
    add-int/lit8 v8, v8, 0x1

    .line 130
    .line 131
    move-object/from16 v3, v18

    .line 132
    .line 133
    const-wide/32 v5, 0x200000

    .line 134
    .line 135
    .line 136
    const/4 v12, 0x0

    .line 137
    goto :goto_3d

    .line 138
    :cond_89
    new-instance v3, Ljava/io/File;

    .line 139
    .line 140
    const-string v5, "preservation-private"

    .line 141
    .line 142
    invoke-direct {v3, v1, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-static {v5}, Landroid/system/Os;->lstat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    iget v6, v5, Landroid/system/StructStat;->st_mode:I

    .line 154
    .line 155
    invoke-static {v6}, Landroid/system/OsConstants;->S_ISDIR(I)Z

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    const-string v7, "CMT_SPACE_BACKUP_DIRECTORY"

    .line 160
    .line 161
    if-eqz v6, :cond_38a

    .line 162
    .line 163
    iget v6, v5, Landroid/system/StructStat;->st_mode:I

    .line 164
    .line 165
    and-int/lit8 v6, v6, 0x3f

    .line 166
    .line 167
    if-nez v6, :cond_38a

    .line 168
    .line 169
    iget v5, v5, Landroid/system/StructStat;->st_uid:I

    .line 170
    .line 171
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-static {v6}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    iget v6, v6, Landroid/system/StructStat;->st_uid:I

    .line 180
    .line 181
    if-ne v5, v6, :cond_38a

    .line 182
    .line 183
    new-instance v5, Ljava/io/File;

    .line 184
    .line 185
    const-string v6, "refresh"

    .line 186
    .line 187
    invoke-direct {v5, v3, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v5}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    sget-object v6, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 195
    .line 196
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    invoke-static {v3, v8}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    const/4 v8, -0x1

    .line 205
    if-eqz v3, :cond_f4

    .line 206
    .line 207
    invoke-virtual {v5}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    const-string v14, "rwx------"

    .line 212
    .line 213
    invoke-static {v14}, Ljava/nio/file/attribute/PosixFilePermissions;->fromString(Ljava/lang/String;)Ljava/util/Set;

    .line 214
    .line 215
    .line 216
    move-result-object v14

    .line 217
    invoke-static {v14}, Ljava/nio/file/attribute/PosixFilePermissions;->asFileAttribute(Ljava/util/Set;)Ljava/nio/file/attribute/FileAttribute;

    .line 218
    .line 219
    .line 220
    move-result-object v14

    .line 221
    filled-new-array {v14}, [Ljava/nio/file/attribute/FileAttribute;

    .line 222
    .line 223
    .line 224
    move-result-object v14

    .line 225
    invoke-static {v3, v14}, Ljava/nio/file/Files;->createDirectory(Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v14

    .line 236
    invoke-static {v14}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 237
    .line 238
    .line 239
    move-result-object v14

    .line 240
    iget v14, v14, Landroid/system/StructStat;->st_uid:I

    .line 241
    .line 242
    invoke-static {v3, v14, v8}, Landroid/system/Os;->chown(Ljava/lang/String;II)V

    .line 243
    .line 244
    .line 245
    :cond_f4
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-static {v3}, Landroid/system/Os;->lstat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    iget v14, v3, Landroid/system/StructStat;->st_mode:I

    .line 254
    .line 255
    invoke-static {v14}, Landroid/system/OsConstants;->S_ISDIR(I)Z

    .line 256
    .line 257
    .line 258
    move-result v14

    .line 259
    if-eqz v14, :cond_384

    .line 260
    .line 261
    iget v14, v3, Landroid/system/StructStat;->st_mode:I

    .line 262
    .line 263
    and-int/lit8 v14, v14, 0x3f

    .line 264
    .line 265
    if-nez v14, :cond_384

    .line 266
    .line 267
    iget v14, v3, Landroid/system/StructStat;->st_uid:I

    .line 268
    .line 269
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v15

    .line 273
    invoke-static {v15}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 274
    .line 275
    .line 276
    move-result-object v15

    .line 277
    iget v15, v15, Landroid/system/StructStat;->st_uid:I

    .line 278
    .line 279
    if-ne v14, v15, :cond_384

    .line 280
    .line 281
    const-string v7, "preservation-private/refresh/binding.json"

    .line 282
    .line 283
    invoke-static {v1, v7}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 284
    .line 285
    .line 286
    move-result-object v14

    .line 287
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 288
    .line 289
    .line 290
    move-result-object v15

    .line 291
    invoke-static {v14, v15}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 292
    .line 293
    .line 294
    move-result v14

    .line 295
    const-string v15, "ownerBinding"

    .line 296
    .line 297
    const/16 v18, 0x0

    .line 298
    .line 299
    const-string v12, "probeSession"

    .line 300
    .line 301
    move-object/from16 v19, v6

    .line 302
    .line 303
    const-string v6, "sourceBoot"

    .line 304
    .line 305
    if-eqz v14, :cond_151

    .line 306
    .line 307
    new-instance v14, Lorg/json/JSONObject;

    .line 308
    .line 309
    invoke-direct {v14}, Lorg/json/JSONObject;-><init>()V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v14, v15, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 313
    .line 314
    .line 315
    move-result-object v14

    .line 316
    invoke-virtual {v14, v6, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 317
    .line 318
    .line 319
    move-result-object v14

    .line 320
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 321
    .line 322
    .line 323
    move-result-object v20

    .line 324
    invoke-virtual/range {v20 .. v20}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    invoke-virtual {v14, v12, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 329
    .line 330
    .line 331
    move-result-object v8

    .line 332
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 333
    .line 334
    .line 335
    invoke-direct {v0, v1, v7, v8}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 336
    .line 337
    .line 338
    :cond_151
    new-instance v8, Lorg/json/JSONObject;

    .line 339
    .line 340
    move-object/from16 v20, v13

    .line 341
    .line 342
    const-wide/16 v13, 0x4000

    .line 343
    .line 344
    invoke-direct {v0, v1, v7, v13, v14}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v7

    .line 348
    invoke-direct {v8, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v8, v15}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 352
    .line 353
    .line 354
    move-result-object v7

    .line 355
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 359
    .line 360
    .line 361
    invoke-direct {v0, v7, v11}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v8, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 365
    .line 366
    .line 367
    move-result v7

    .line 368
    if-ne v7, v10, :cond_37e

    .line 369
    .line 370
    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v13

    .line 374
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v7

    .line 378
    invoke-static {v13, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v7

    .line 382
    if-nez v7, :cond_378

    .line 383
    .line 384
    const-string v7, "[a-f0-9]{8}(-[a-f0-9]{4}){3}-[a-f0-9]{12}"

    .line 385
    .line 386
    invoke-static {v13, v7, v13}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 387
    .line 388
    .line 389
    move-result v7

    .line 390
    if-eqz v7, :cond_378

    .line 391
    .line 392
    new-instance v7, Lorg/json/JSONObject;

    .line 393
    .line 394
    invoke-virtual {v11}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v8

    .line 398
    invoke-direct {v7, v8}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    const-string v8, "session"

    .line 402
    .line 403
    invoke-virtual {v7, v8, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    const/16 v14, 0xa

    .line 408
    .line 409
    invoke-static {v14}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 410
    .line 411
    .line 412
    move-result-object v8

    .line 413
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 414
    .line 415
    .line 416
    move-result-object v8

    .line 417
    new-instance v15, Ljava/io/File;

    .line 418
    .line 419
    move/from16 v21, v14

    .line 420
    .line 421
    const-string v14, "user10.zip"

    .line 422
    .line 423
    invoke-direct {v15, v5, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    const-string v5, "preservation-private/refresh/backup.json"

    .line 427
    .line 428
    invoke-static {v1, v5}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 429
    .line 430
    .line 431
    move-result-object v14

    .line 432
    move-object/from16 v22, v6

    .line 433
    .line 434
    filled-new-array/range {v19 .. v19}, [Ljava/nio/file/LinkOption;

    .line 435
    .line 436
    .line 437
    move-result-object v6

    .line 438
    invoke-static {v14, v6}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 439
    .line 440
    .line 441
    move-result v6

    .line 442
    const-string v14, "backup"

    .line 443
    .line 444
    if-eqz v6, :cond_1ef

    .line 445
    .line 446
    invoke-static/range {v21 .. v21}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 447
    .line 448
    .line 449
    move-result-object v6

    .line 450
    move-object/from16 v19, v7

    .line 451
    .line 452
    invoke-virtual {v15}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 453
    .line 454
    .line 455
    move-result-object v7

    .line 456
    invoke-static {v6, v7, v11, v8}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->create(Ljava/util/List;Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 457
    .line 458
    .line 459
    move-result-object v6

    .line 460
    invoke-virtual {v15}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v7

    .line 464
    iget v3, v3, Landroid/system/StructStat;->st_uid:I

    .line 465
    .line 466
    move-object/from16 v23, v8

    .line 467
    .line 468
    const/4 v8, -0x1

    .line 469
    invoke-static {v7, v3, v8}, Landroid/system/Os;->chown(Ljava/lang/String;II)V

    .line 470
    .line 471
    .line 472
    new-instance v3, Lorg/json/JSONObject;

    .line 473
    .line 474
    invoke-virtual {v11}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v7

    .line 478
    invoke-direct {v3, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v3, v14, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 482
    .line 483
    .line 484
    move-result-object v3

    .line 485
    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 490
    .line 491
    .line 492
    invoke-direct {v0, v1, v5, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 493
    .line 494
    .line 495
    goto :goto_1f3

    .line 496
    :cond_1ef
    move-object/from16 v19, v7

    .line 497
    .line 498
    move-object/from16 v23, v8

    .line 499
    .line 500
    :goto_1f3
    new-instance v3, Lorg/json/JSONObject;

    .line 501
    .line 502
    const-wide/32 v6, 0x200000

    .line 503
    .line 504
    .line 505
    invoke-direct {v0, v1, v5, v6, v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v5

    .line 509
    invoke-direct {v3, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    invoke-direct {v0, v3, v11}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v3, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 516
    .line 517
    .line 518
    move-result-object v14

    .line 519
    invoke-virtual {v15}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 520
    .line 521
    .line 522
    move-result-object v5

    .line 523
    invoke-static {v5, v14, v11}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->verify(Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 524
    .line 525
    .line 526
    const-string v15, "treeSha256"

    .line 527
    .line 528
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v5

    .line 532
    invoke-static/range {v23 .. v23}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    move-result v5

    .line 540
    const-string v16, "CMT_SPACE_REFRESH_SOURCE_CHANGED"

    .line 541
    .line 542
    if-eqz v5, :cond_374

    .line 543
    .line 544
    sget-object v5, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 545
    .line 546
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 547
    .line 548
    .line 549
    move-result-object v3

    .line 550
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 551
    .line 552
    .line 553
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v3

    .line 557
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v4

    .line 561
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v3

    .line 565
    if-eqz v3, :cond_374

    .line 566
    .line 567
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 568
    .line 569
    .line 570
    const/16 v7, 0x30

    .line 571
    .line 572
    const/4 v8, 0x0

    .line 573
    const-string v4, "preservation-private/refresh/users"

    .line 574
    .line 575
    const/4 v5, 0x0

    .line 576
    const/4 v6, 0x0

    .line 577
    move-object/from16 v17, v11

    .line 578
    .line 579
    move-object/from16 v3, v19

    .line 580
    .line 581
    move-object/from16 v11, v22

    .line 582
    .line 583
    invoke-static/range {v0 .. v8}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->prepareProofs$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/String;ZLorg/json/JSONObject;ILjava/lang/Object;)V

    .line 584
    .line 585
    .line 586
    invoke-static {v9}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->refreshPreservation$collect(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 587
    .line 588
    .line 589
    move-result-object v3

    .line 590
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v4

    .line 598
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v2

    .line 602
    if-eqz v2, :cond_370

    .line 603
    .line 604
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v2

    .line 608
    invoke-static/range {v21 .. v21}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 609
    .line 610
    .line 611
    move-result-object v4

    .line 612
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 613
    .line 614
    .line 615
    move-result-object v4

    .line 616
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v4

    .line 620
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    move-result v2

    .line 624
    if-eqz v2, :cond_370

    .line 625
    .line 626
    const-string v2, "global"

    .line 627
    .line 628
    const-string v4, "boot_count"

    .line 629
    .line 630
    const-string v5, "/system/bin/settings"

    .line 631
    .line 632
    const-string v6, "get"

    .line 633
    .line 634
    filled-new-array {v5, v6, v2, v4}, [Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v2

    .line 638
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$app([Ljava/lang/String;)Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 643
    .line 644
    .line 645
    move-result-object v2

    .line 646
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 651
    .line 652
    .line 653
    move-result v2

    .line 654
    if-ne v2, v10, :cond_370

    .line 655
    .line 656
    invoke-static/range {v18 .. v18}, Lcom/xuannguyen/cmtoppo/DeviceKt;->readDeviceInfo(Landroid/content/Context;)Lcom/xuannguyen/cmtoppo/DeviceInfo;

    .line 657
    .line 658
    .line 659
    move-result-object v2

    .line 660
    const-string v4, "b"

    .line 661
    .line 662
    const-string v5, "a"

    .line 663
    .line 664
    filled-new-array {v5, v4}, [Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v4

    .line 668
    invoke-static {v4}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 669
    .line 670
    .line 671
    move-result-object v4

    .line 672
    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 673
    .line 674
    .line 675
    move-result v4

    .line 676
    if-eqz v4, :cond_370

    .line 677
    .line 678
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/DeviceInfo;->slot:Ljava/lang/String;

    .line 679
    .line 680
    invoke-static {v4, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 681
    .line 682
    .line 683
    move-result v4

    .line 684
    if-eqz v4, :cond_370

    .line 685
    .line 686
    iget-boolean v4, v2, Lcom/xuannguyen/cmtoppo/DeviceInfo;->bootCompleted:Z

    .line 687
    .line 688
    if-eqz v4, :cond_370

    .line 689
    .line 690
    invoke-static {v2, v9}, Lcom/xuannguyen/cmtoppo/DeviceKt;->bootStateAllowed(Lcom/xuannguyen/cmtoppo/DeviceInfo;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 691
    .line 692
    .line 693
    move-result v4

    .line 694
    if-eqz v4, :cond_370

    .line 695
    .line 696
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/DeviceInfo;->fingerprint:Ljava/lang/String;

    .line 697
    .line 698
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/DeviceInfo;->kernel:Ljava/lang/String;

    .line 699
    .line 700
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/DeviceInfo;->version:Ljava/lang/String;

    .line 701
    .line 702
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/DeviceInfo;->projectId:Ljava/lang/String;

    .line 703
    .line 704
    invoke-virtual {v9, v4, v5, v6, v2}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->matches(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 705
    .line 706
    .line 707
    move-result v2

    .line 708
    if-eqz v2, :cond_370

    .line 709
    .line 710
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 711
    .line 712
    invoke-static/range {p1 .. p3}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->requireFreshSourceRefreshReady(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;I)V

    .line 713
    .line 714
    .line 715
    new-instance v2, Lorg/json/JSONArray;

    .line 716
    .line 717
    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    .line 718
    .line 719
    .line 720
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requiredUsers(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 721
    .line 722
    .line 723
    move-result-object v3

    .line 724
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 725
    .line 726
    .line 727
    move-result v4

    .line 728
    const/4 v5, 0x0

    .line 729
    :goto_2d8
    const-string v6, "state"

    .line 730
    .line 731
    if-ge v5, v4, :cond_2fd

    .line 732
    .line 733
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v7

    .line 737
    add-int/lit8 v5, v5, 0x1

    .line 738
    .line 739
    check-cast v7, Ljava/lang/Number;

    .line 740
    .line 741
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 742
    .line 743
    .line 744
    move-result v7

    .line 745
    new-instance v8, Lorg/json/JSONObject;

    .line 746
    .line 747
    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 748
    .line 749
    .line 750
    move-object/from16 v9, v20

    .line 751
    .line 752
    invoke-virtual {v8, v9, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 753
    .line 754
    .line 755
    move-result-object v7

    .line 756
    const-string v8, "VERIFIED"

    .line 757
    .line 758
    invoke-virtual {v7, v6, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 759
    .line 760
    .line 761
    move-result-object v6

    .line 762
    invoke-virtual {v2, v6}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 763
    .line 764
    .line 765
    goto :goto_2d8

    .line 766
    :cond_2fd
    new-instance v3, Lorg/json/JSONObject;

    .line 767
    .line 768
    invoke-virtual/range {v17 .. v17}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 769
    .line 770
    .line 771
    move-result-object v4

    .line 772
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 773
    .line 774
    .line 775
    const-string v4, "PREPARATION_ONLY"

    .line 776
    .line 777
    invoke-virtual {v3, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 778
    .line 779
    .line 780
    move-result-object v3

    .line 781
    invoke-virtual {v3, v11, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 782
    .line 783
    .line 784
    move-result-object v3

    .line 785
    invoke-virtual {v3, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 786
    .line 787
    .line 788
    move-result-object v3

    .line 789
    const-string v4, "basis"

    .line 790
    .line 791
    const-string v5, "FRESH_SOURCE_BASELINE"

    .line 792
    .line 793
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 794
    .line 795
    .line 796
    move-result-object v3

    .line 797
    const-string v4, "originalProbeContinuity"

    .line 798
    .line 799
    const/4 v5, 0x0

    .line 800
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 801
    .line 802
    .line 803
    move-result-object v3

    .line 804
    const-string v4, "originalArchiveSha256"

    .line 805
    .line 806
    const-string v5, "799707e92be7e14edd1fbab935a85d0868efb0fbb12d81d4074f0f8fc3304fe6"

    .line 807
    .line 808
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 809
    .line 810
    .line 811
    move-result-object v3

    .line 812
    const-string v4, "backupVerified"

    .line 813
    .line 814
    const/4 v5, 0x1

    .line 815
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 816
    .line 817
    .line 818
    move-result-object v3

    .line 819
    const-string v4, "sha256"

    .line 820
    .line 821
    invoke-virtual {v14, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    move-result-object v4

    .line 825
    const-string v5, "archiveSha256"

    .line 826
    .line 827
    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 828
    .line 829
    .line 830
    move-result-object v3

    .line 831
    const-string v4, "bytes"

    .line 832
    .line 833
    invoke-virtual {v14, v4}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 834
    .line 835
    .line 836
    move-result-wide v4

    .line 837
    const-string v6, "archiveBytes"

    .line 838
    .line 839
    invoke-virtual {v3, v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 840
    .line 841
    .line 842
    move-result-object v3

    .line 843
    const-string v4, "deTreeSha256"

    .line 844
    .line 845
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v5

    .line 849
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 850
    .line 851
    .line 852
    move-result-object v3

    .line 853
    const-string v4, "protectedUsers"

    .line 854
    .line 855
    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 856
    .line 857
    .line 858
    move-result-object v2

    .line 859
    const-string v3, "dataRetentionAccepted"

    .line 860
    .line 861
    const/4 v5, 0x0

    .line 862
    invoke-virtual {v2, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 863
    .line 864
    .line 865
    move-result-object v2

    .line 866
    const-string v3, "romWriteAllowed"

    .line 867
    .line 868
    invoke-virtual {v2, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 869
    .line 870
    .line 871
    move-result-object v2

    .line 872
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 873
    .line 874
    .line 875
    const-string v3, "preservation.refresh.prepared.json"

    .line 876
    .line 877
    invoke-direct {v0, v1, v3, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 878
    .line 879
    .line 880
    return-object v2

    .line 881
    :cond_370
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 882
    .line 883
    .line 884
    return-object v18

    .line 885
    :cond_374
    invoke-static/range {v16 .. v16}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 886
    .line 887
    .line 888
    return-object v18

    .line 889
    :cond_378
    const-string v0, "Check failed."

    .line 890
    .line 891
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 892
    .line 893
    .line 894
    return-object v18

    .line 895
    :cond_37e
    const-string v0, "CMT_SPACE_REFRESH_BINDING"

    .line 896
    .line 897
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 898
    .line 899
    .line 900
    return-object v18

    .line 901
    :cond_384
    const/16 v18, 0x0

    .line 902
    .line 903
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 904
    .line 905
    .line 906
    return-object v18

    .line 907
    :cond_38a
    const/16 v18, 0x0

    .line 908
    .line 909
    invoke-static {v7}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 910
    .line 911
    .line 912
    return-object v18
.end method

.method private static final refreshPreservation$collect(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;
    .registers 6

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect$default(ILjava/lang/String;)Lorg/json/JSONObject;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 12
    .line 13
    const/16 v3, 0xa

    .line 14
    .line 15
    invoke-direct {v2, v0, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v4, "preservationEvidence"

    .line 20
    .line 21
    invoke-static {v3}, Landroidx/compose/ui/unit/DpKt;->describe(I)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz p0, :cond_4a

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    invoke-static {v0, p0, v3, v1}, Landroidx/core/os/BundleKt;->classify(Lorg/json/JSONObject;Lorg/json/JSONObject;ZI)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requiredUsers(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const/16 v3, 0x3e7

    .line 49
    .line 50
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    filled-new-array {v1, v3}, [Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_44

    .line 67
    .line 68
    return-object v0

    .line 69
    :cond_44
    const-string p0, "CMT_SPACE_REFRESH_USERS"

    .line 70
    .line 71
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-object v2

    .line 75
    :cond_4a
    const-string p0, "Required value was null."

    .line 76
    .line 77
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-object v2
.end method

.method private final reply(Ljava/lang/Object;Ljava/io/FileDescriptor;)V
    .registers 3

    .line 1
    new-instance p0, Ljava/io/FileOutputStream;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, "\n"

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object p2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Ljava/io/FileOutputStream;->write([B)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static synthetic reply$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/lang/Object;Ljava/io/FileDescriptor;ILjava/lang/Object;)V
    .registers 5

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_9

    .line 4
    .line 5
    sget-object p2, Ljava/io/FileDescriptor;->out:Ljava/io/FileDescriptor;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :cond_9
    invoke-direct {p0, p1, p2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->reply(Ljava/lang/Object;Ljava/io/FileDescriptor;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V
    .registers 7

    .line 1
    const-string p0, "planSha256"

    .line 2
    .line 3
    const-string v0, "probeApkSha256"

    .line 4
    .line 5
    const-string v1, "session"

    .line 6
    .line 7
    const-string v2, "profileSha256"

    .line 8
    .line 9
    const-string v3, "contractSha256"

    .line 10
    .line 11
    filled-new-array {v1, v2, v3, p0, v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_16
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_36

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_31

    .line 48
    .line 49
    goto :goto_16

    .line 50
    :cond_31
    const-string p0, "CMT_USERS_SESSION_CHANGED"

    .line 51
    .line 52
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_36
    return-void
.end method

.method private final save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V
    .registers 4

    .line 1
    new-instance p0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-nez p2, :cond_37

    .line 15
    .line 16
    sget-object p2, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 17
    .line 18
    invoke-virtual {p3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-static {p0, p2}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->atomic(Ljava/io/File;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1}, Landroid/system/Os;->stat(Ljava/lang/String;)Landroid/system/StructStat;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget p1, p1, Landroid/system/StructStat;->st_uid:I

    .line 41
    .line 42
    const/4 p3, -0x1

    .line 43
    invoke-static {p2, p1, p3}, Landroid/system/Os;->chown(Ljava/lang/String;II)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const/16 p1, 0x180

    .line 51
    .line 52
    invoke-static {p0, p1}, Landroid/system/Os;->chmod(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_37
    const-string p0, "Check failed."

    .line 57
    .line 58
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private final snapshot(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Z)Lorg/json/JSONObject;
    .registers 40

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 6
    .line 7
    iget-object v3, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->systemSpacePolicy:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v0, :cond_22

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    const-string v6, "session"

    .line 17
    .line 18
    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1c

    .line 27
    .line 28
    goto :goto_22

    .line 29
    :cond_1c
    const-string v0, "CMT_DORMANT_WRONG_SESSION"

    .line 30
    .line 31
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-object v4

    .line 35
    :cond_22
    :goto_22
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {v0, v5}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->glo(Ljava/lang/String;Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->packageRetentionPolicy:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    const/4 v7, 0x1

    .line 59
    if-eqz v3, :cond_40

    .line 60
    .line 61
    if-nez v0, :cond_40

    .line 62
    .line 63
    move v8, v7

    .line 64
    goto :goto_41

    .line 65
    :cond_40
    const/4 v8, 0x0

    .line 66
    :goto_41
    invoke-static {v5, v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    const-string v8, "systemSpace"

    .line 71
    .line 72
    const-string v9, "sha256"

    .line 73
    .line 74
    const-string v10, "deBaseline"

    .line 75
    .line 76
    const-string v11, "dormantEvidence"

    .line 77
    .line 78
    const-string v12, "preservationEvidence"

    .line 79
    .line 80
    const/16 v13, 0xa

    .line 81
    .line 82
    if-eqz v0, :cond_9a

    .line 83
    .line 84
    const-string v0, "oplus_system_space_same_build_v1"

    .line 85
    .line 86
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_94

    .line 91
    .line 92
    move-object/from16 v3, p0

    .line 93
    .line 94
    invoke-direct {v3, v5, v13}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->requireArchive(Ljava/io/File;)Lorg/json/JSONObject;

    .line 102
    .line 103
    .line 104
    invoke-static {v13}, Landroidx/compose/ui/unit/DpKt;->describe(I)Lorg/json/JSONObject;

    .line 105
    .line 106
    .line 107
    move-result-object v14

    .line 108
    invoke-virtual {v0, v12, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 109
    .line 110
    .line 111
    invoke-static {v0, v7}, Landroidx/core/os/BundleKt;->requireDormant(Lorg/json/JSONObject;Z)V

    .line 112
    .line 113
    .line 114
    const-string v14, "1ddb9b775e6ebf0aa37d9c883f10f67459c14821d0bfac31acb1a558c3da14b7"

    .line 115
    .line 116
    invoke-static {v1, v14}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->checkedTree(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    new-instance v15, Lorg/json/JSONObject;

    .line 121
    .line 122
    invoke-direct {v15}, Lorg/json/JSONObject;-><init>()V

    .line 123
    .line 124
    .line 125
    new-instance v7, Lorg/json/JSONObject;

    .line 126
    .line 127
    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v7, v9, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    invoke-virtual {v15, v10, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    invoke-virtual {v0, v11, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 139
    .line 140
    .line 141
    invoke-static {v13}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect(I)Lorg/json/JSONObject;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    invoke-virtual {v0, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 146
    .line 147
    .line 148
    goto :goto_9c

    .line 149
    :cond_94
    const-string v0, "Check failed."

    .line 150
    .line 151
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-object v4

    .line 155
    :cond_9a
    move-object/from16 v3, p0

    .line 156
    .line 157
    :goto_9c
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 158
    .line 159
    const-string v7, "android.os.usertype.full.SECONDARY"

    .line 160
    .line 161
    const-string v14, "user"

    .line 162
    .line 163
    const-string v15, "flags"

    .line 164
    .line 165
    const-string v6, "CMT_SPACE_ADMISSION_DE_CHANGED"

    .line 166
    .line 167
    const-string v4, "initialized"

    .line 168
    .line 169
    const-string v13, "id"

    .line 170
    .line 171
    if-eqz v0, :cond_44e

    .line 172
    .line 173
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;

    .line 174
    .line 175
    move-object/from16 v18, v8

    .line 176
    .line 177
    const/16 v3, 0xa

    .line 178
    .line 179
    invoke-direct {v2, v5, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->applies(Lorg/json/JSONObject;)Z

    .line 187
    .line 188
    .line 189
    move-result v17

    .line 190
    if-eqz v17, :cond_222

    .line 191
    .line 192
    invoke-static {v0}, Landroidx/compose/ui/unit/DpKt;->applies(Lorg/json/JSONObject;)Z

    .line 193
    .line 194
    .line 195
    move-result v17

    .line 196
    const-string v19, "CMT_SPACE_PRESERVATION_PACKAGES_CHANGED"

    .line 197
    .line 198
    move/from16 v20, v3

    .line 199
    .line 200
    const-string v3, "observation"

    .line 201
    .line 202
    move-object/from16 v21, v6

    .line 203
    .line 204
    const-string v6, "unknownDataDirectories"

    .line 205
    .line 206
    if-eqz v17, :cond_1ae

    .line 207
    .line 208
    invoke-static {v1, v0}, Landroidx/compose/ui/unit/DpKt;->requireArchive(Ljava/io/File;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 209
    .line 210
    .line 211
    invoke-static/range {v20 .. v20}, Landroidx/compose/ui/unit/DpKt;->describe(I)Lorg/json/JSONObject;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-virtual {v8, v12, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 216
    .line 217
    .line 218
    move-object/from16 v23, v4

    .line 219
    .line 220
    move/from16 v4, v20

    .line 221
    .line 222
    invoke-static {v8, v4}, Landroidx/core/os/BundleKt;->requireDormantState(Lorg/json/JSONObject;I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v8, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    const/4 v4, 0x2

    .line 230
    if-ne v0, v4, :cond_1a8

    .line 231
    .line 232
    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 233
    .line 234
    const-string v4, "global"

    .line 235
    .line 236
    const-string v6, "boot_count"

    .line 237
    .line 238
    move-object/from16 v20, v15

    .line 239
    .line 240
    const-string v15, "/system/bin/settings"

    .line 241
    .line 242
    move-object/from16 v22, v7

    .line 243
    .line 244
    const-string v7, "get"

    .line 245
    .line 246
    filled-new-array {v15, v7, v4, v6}, [Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    invoke-virtual {v2, v4}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->command$app([Ljava/lang/String;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    const-string v4, "android.os.SystemProperties"

    .line 267
    .line 268
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    const-class v6, Ljava/lang/String;

    .line 273
    .line 274
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    move-result-object v6

    .line 278
    invoke-virtual {v4, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    const-string v6, "ro.boot.slot_suffix"

    .line 283
    .line 284
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v6

    .line 288
    const/4 v7, 0x0

    .line 289
    invoke-virtual {v4, v7, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    const-string v6, "OPPO/PKB110/OP5A3DL1:16/BP2A.250605.015/V.4a3be04-252ed6e-253767f:user/release-keys"

    .line 294
    .line 295
    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    const/16 v7, 0x45

    .line 300
    .line 301
    if-eqz v6, :cond_13c

    .line 302
    .line 303
    if-ne v2, v7, :cond_13c

    .line 304
    .line 305
    const-string v6, "_a"

    .line 306
    .line 307
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v6

    .line 311
    if-nez v6, :cond_139

    .line 312
    .line 313
    goto :goto_13c

    .line 314
    :cond_139
    :goto_139
    const/16 v17, 0xa

    .line 315
    .line 316
    goto :goto_14f

    .line 317
    :cond_13c
    :goto_13c
    const-string v6, "OPPO/CPH2651IN/OP5AA5L1:17/CP2A.260605.016/V.R4T3.a868a5_1c1fdb1_1bf956a:user/release-keys"

    .line 318
    .line 319
    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    if-eqz v0, :cond_1a0

    .line 324
    .line 325
    if-le v2, v7, :cond_1a0

    .line 326
    .line 327
    const-string v0, "_b"

    .line 328
    .line 329
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-eqz v0, :cond_1a0

    .line 334
    .line 335
    goto :goto_139

    .line 336
    :goto_14f
    invoke-static/range {v17 .. v17}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    const-string v2, "6ebe847ee1e9b45b7224fe66aac7db9b5e4459042a9d8238e931392aab28919d"

    .line 349
    .line 350
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    if-eqz v0, :cond_19a

    .line 355
    .line 356
    invoke-static/range {v17 .. v17}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    if-eqz v0, :cond_194

    .line 373
    .line 374
    new-instance v0, Lorg/json/JSONObject;

    .line 375
    .line 376
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 380
    .line 381
    .line 382
    move-result-object v4

    .line 383
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    new-instance v3, Lorg/json/JSONObject;

    .line 388
    .line 389
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v3, v9, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    invoke-virtual {v0, v10, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    invoke-virtual {v8, v11, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 401
    .line 402
    .line 403
    goto/16 :goto_20e

    .line 404
    .line 405
    :cond_194
    invoke-static/range {v21 .. v21}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    const/16 v16, 0x0

    .line 409
    .line 410
    return-object v16

    .line 411
    :cond_19a
    const/16 v16, 0x0

    .line 412
    .line 413
    invoke-static/range {v21 .. v21}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    return-object v16

    .line 417
    :cond_1a0
    const/16 v16, 0x0

    .line 418
    .line 419
    const-string v0, "CMT_SPACE_FRESH_BOOT"

    .line 420
    .line 421
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    return-object v16

    .line 425
    :cond_1a8
    const/16 v16, 0x0

    .line 426
    .line 427
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    return-object v16

    .line 431
    :cond_1ae
    move-object/from16 v23, v4

    .line 432
    .line 433
    move-object/from16 v22, v7

    .line 434
    .line 435
    move-object/from16 v20, v15

    .line 436
    .line 437
    const/4 v4, 0x2

    .line 438
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->requireArchive(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 439
    .line 440
    .line 441
    const/16 v2, 0xa

    .line 442
    .line 443
    invoke-static {v2}, Landroidx/compose/ui/unit/DpKt;->describe(I)Lorg/json/JSONObject;

    .line 444
    .line 445
    .line 446
    move-result-object v7

    .line 447
    invoke-virtual {v8, v12, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 448
    .line 449
    .line 450
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8(Lorg/json/JSONObject;)Z

    .line 451
    .line 452
    .line 453
    move-result v7

    .line 454
    if-eqz v7, :cond_1e0

    .line 455
    .line 456
    invoke-static {v8, v2}, Landroidx/core/os/BundleKt;->requireDormantState(Lorg/json/JSONObject;I)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v8, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->x8Cn16(Lorg/json/JSONObject;)Z

    .line 464
    .line 465
    .line 466
    move-result v6

    .line 467
    if-eqz v6, :cond_1d6

    .line 468
    .line 469
    move v6, v4

    .line 470
    goto :goto_1d7

    .line 471
    :cond_1d6
    const/4 v6, 0x1

    .line 472
    :goto_1d7
    if-ne v2, v6, :cond_1da

    .line 473
    .line 474
    goto :goto_1e4

    .line 475
    :cond_1da
    invoke-static/range {v19 .. v19}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    const/16 v16, 0x0

    .line 479
    .line 480
    return-object v16

    .line 481
    :cond_1e0
    const/4 v2, 0x0

    .line 482
    invoke-static {v8, v2}, Landroidx/core/os/BundleKt;->requireDormant(Lorg/json/JSONObject;Z)V

    .line 483
    .line 484
    .line 485
    :goto_1e4
    const-string v2, "deTreeSha256"

    .line 486
    .line 487
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 492
    .line 493
    .line 494
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->checkedTree(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v0

    .line 498
    new-instance v2, Lorg/json/JSONObject;

    .line 499
    .line 500
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 508
    .line 509
    .line 510
    move-result-object v2

    .line 511
    new-instance v3, Lorg/json/JSONObject;

    .line 512
    .line 513
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v3, v9, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    invoke-virtual {v2, v10, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    invoke-virtual {v8, v11, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 525
    .line 526
    .line 527
    :goto_20e
    move-object/from16 v27, v5

    .line 528
    .line 529
    move-object v3, v10

    .line 530
    move-object v4, v11

    .line 531
    move-object/from16 v24, v12

    .line 532
    .line 533
    move-object/from16 v26, v13

    .line 534
    .line 535
    move-object/from16 v7, v20

    .line 536
    .line 537
    move-object/from16 v25, v22

    .line 538
    .line 539
    move-object/from16 v1, v23

    .line 540
    .line 541
    move-object/from16 v20, v9

    .line 542
    .line 543
    move-object/from16 v23, v14

    .line 544
    .line 545
    goto/16 :goto_462

    .line 546
    .line 547
    :cond_222
    move-object/from16 v23, v4

    .line 548
    .line 549
    move-object/from16 v21, v6

    .line 550
    .line 551
    move-object/from16 v22, v7

    .line 552
    .line 553
    move-object/from16 v20, v15

    .line 554
    .line 555
    invoke-direct {v2, v5, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 560
    .line 561
    .line 562
    move-result-object v2

    .line 563
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 564
    .line 565
    .line 566
    move-result v3

    .line 567
    if-nez v3, :cond_446

    .line 568
    .line 569
    const-string v3, "android.os.IUserManager"

    .line 570
    .line 571
    invoke-static {v14, v3}, Landroidx/compose/ui/unit/DpKt;->service(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 576
    .line 577
    .line 578
    move-result-object v3

    .line 579
    const-string v6, "getUserInfo"

    .line 580
    .line 581
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 582
    .line 583
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 584
    .line 585
    .line 586
    move-result-object v8

    .line 587
    invoke-virtual {v3, v6, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 588
    .line 589
    .line 590
    move-result-object v6

    .line 591
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v8

    .line 595
    invoke-virtual {v6, v4, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 596
    .line 597
    .line 598
    move-result-object v6

    .line 599
    if-eqz v6, :cond_43e

    .line 600
    .line 601
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 602
    .line 603
    .line 604
    move-result-object v8

    .line 605
    invoke-virtual {v8, v13}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 606
    .line 607
    .line 608
    move-result-object v8

    .line 609
    invoke-virtual {v8, v6}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    .line 610
    .line 611
    .line 612
    move-result v8

    .line 613
    const/16 v15, 0xa

    .line 614
    .line 615
    if-ne v8, v15, :cond_43e

    .line 616
    .line 617
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 618
    .line 619
    .line 620
    move-result-object v8

    .line 621
    const-string v15, "serialNumber"

    .line 622
    .line 623
    invoke-virtual {v8, v15}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 624
    .line 625
    .line 626
    move-result-object v8

    .line 627
    invoke-virtual {v8, v6}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    .line 628
    .line 629
    .line 630
    move-result v8

    .line 631
    const/16 v15, 0x3e8

    .line 632
    .line 633
    if-ne v8, v15, :cond_43e

    .line 634
    .line 635
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 636
    .line 637
    .line 638
    move-result-object v8

    .line 639
    const-string v15, "userType"

    .line 640
    .line 641
    invoke-virtual {v8, v15}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 642
    .line 643
    .line 644
    move-result-object v8

    .line 645
    invoke-virtual {v8, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v8

    .line 649
    move-object/from16 v15, v22

    .line 650
    .line 651
    invoke-virtual {v15, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    move-result v8

    .line 655
    if-eqz v8, :cond_43e

    .line 656
    .line 657
    new-instance v8, Lorg/json/JSONObject;

    .line 658
    .line 659
    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 660
    .line 661
    .line 662
    move-object/from16 v19, v2

    .line 663
    .line 664
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 665
    .line 666
    .line 667
    move-result-object v2

    .line 668
    move-object/from16 v22, v7

    .line 669
    .line 670
    move-object/from16 v7, v20

    .line 671
    .line 672
    invoke-virtual {v2, v7}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 673
    .line 674
    .line 675
    move-result-object v2

    .line 676
    invoke-virtual {v2, v6}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    .line 677
    .line 678
    .line 679
    move-result v2

    .line 680
    invoke-virtual {v8, v7, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 681
    .line 682
    .line 683
    move-result-object v2

    .line 684
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 685
    .line 686
    .line 687
    move-result-object v8

    .line 688
    move-object/from16 v20, v9

    .line 689
    .line 690
    const-string v9, "isInitialized"

    .line 691
    .line 692
    const/4 v1, 0x0

    .line 693
    invoke-virtual {v8, v9, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 694
    .line 695
    .line 696
    move-result-object v8

    .line 697
    invoke-virtual {v8, v6, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v6

    .line 701
    move-object/from16 v1, v23

    .line 702
    .line 703
    invoke-virtual {v2, v1, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 704
    .line 705
    .line 706
    filled-new-array/range {v22 .. v22}, [Ljava/lang/Class;

    .line 707
    .line 708
    .line 709
    move-result-object v6

    .line 710
    const-string v8, "isUserRunning"

    .line 711
    .line 712
    invoke-virtual {v3, v8, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 713
    .line 714
    .line 715
    move-result-object v6

    .line 716
    filled-new-array/range {v19 .. v19}, [Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object v9

    .line 720
    invoke-virtual {v6, v4, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v6

    .line 724
    const-string v9, "running"

    .line 725
    .line 726
    invoke-virtual {v2, v9, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 727
    .line 728
    .line 729
    const-string v6, "isUserUnlocked"

    .line 730
    .line 731
    move-object/from16 v23, v14

    .line 732
    .line 733
    filled-new-array/range {v22 .. v22}, [Ljava/lang/Class;

    .line 734
    .line 735
    .line 736
    move-result-object v14

    .line 737
    invoke-virtual {v3, v6, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 738
    .line 739
    .line 740
    move-result-object v6

    .line 741
    filled-new-array/range {v19 .. v19}, [Ljava/lang/Object;

    .line 742
    .line 743
    .line 744
    move-result-object v14

    .line 745
    invoke-virtual {v6, v4, v14}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v6

    .line 749
    const-string v14, "unlocked"

    .line 750
    .line 751
    invoke-virtual {v2, v14, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 752
    .line 753
    .line 754
    const-string v6, "com.oplus.multiuser.OplusMultiUserManager"

    .line 755
    .line 756
    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 757
    .line 758
    .line 759
    move-result-object v6

    .line 760
    move-object/from16 v24, v12

    .line 761
    .line 762
    const-string v12, "getInstance"

    .line 763
    .line 764
    move-object/from16 v25, v15

    .line 765
    .line 766
    const/4 v15, 0x0

    .line 767
    invoke-virtual {v6, v12, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 768
    .line 769
    .line 770
    move-result-object v12

    .line 771
    invoke-virtual {v12, v15, v15}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 772
    .line 773
    .line 774
    move-result-object v12

    .line 775
    move-object/from16 v26, v13

    .line 776
    .line 777
    const-string v13, "getMultiSystemUserId"

    .line 778
    .line 779
    invoke-virtual {v6, v13, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 780
    .line 781
    .line 782
    move-result-object v13

    .line 783
    invoke-virtual {v13, v12, v15}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v13

    .line 787
    const-string v15, "oemSystemCloneUserId"

    .line 788
    .line 789
    invoke-virtual {v2, v15, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 790
    .line 791
    .line 792
    const-string v13, "isMultiSystemUserId"

    .line 793
    .line 794
    move-object/from16 v27, v5

    .line 795
    .line 796
    filled-new-array/range {v22 .. v22}, [Ljava/lang/Class;

    .line 797
    .line 798
    .line 799
    move-result-object v5

    .line 800
    invoke-virtual {v6, v13, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 801
    .line 802
    .line 803
    move-result-object v5

    .line 804
    filled-new-array/range {v19 .. v19}, [Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object v6

    .line 808
    invoke-virtual {v5, v12, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 809
    .line 810
    .line 811
    move-result-object v5

    .line 812
    const-string v6, "oemIsSystemClone10"

    .line 813
    .line 814
    invoke-virtual {v2, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 815
    .line 816
    .line 817
    const-string v5, "lock_settings"

    .line 818
    .line 819
    const-string v12, "com.android.internal.widget.ILockSettings"

    .line 820
    .line 821
    invoke-static {v5, v12}, Landroidx/compose/ui/unit/DpKt;->service(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 822
    .line 823
    .line 824
    move-result-object v5

    .line 825
    invoke-static {v12}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 826
    .line 827
    .line 828
    move-result-object v12

    .line 829
    const-string v13, "getCredentialType"

    .line 830
    .line 831
    move-object/from16 v28, v0

    .line 832
    .line 833
    filled-new-array/range {v22 .. v22}, [Ljava/lang/Class;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    invoke-virtual {v12, v13, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 838
    .line 839
    .line 840
    move-result-object v0

    .line 841
    filled-new-array/range {v19 .. v19}, [Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object v12

    .line 845
    invoke-virtual {v0, v5, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    const-string v5, "com.android.internal.widget.LockPatternUtils"

    .line 850
    .line 851
    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 852
    .line 853
    .line 854
    move-result-object v5

    .line 855
    const-string v12, "CREDENTIAL_TYPE_NONE"

    .line 856
    .line 857
    invoke-virtual {v5, v12}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 858
    .line 859
    .line 860
    move-result-object v5

    .line 861
    const/4 v12, 0x0

    .line 862
    invoke-virtual {v5, v12}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object v5

    .line 866
    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    move-result v0

    .line 870
    const-string v5, "credentialAbsent"

    .line 871
    .line 872
    invoke-virtual {v2, v5, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 873
    .line 874
    .line 875
    new-instance v0, Lorg/json/JSONObject;

    .line 876
    .line 877
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 878
    .line 879
    .line 880
    const-string v12, "/data/user/10"

    .line 881
    .line 882
    const-string v13, "/data/system_ce/10"

    .line 883
    .line 884
    move-object/from16 v29, v11

    .line 885
    .line 886
    const-string v11, "/data/misc_ce/10"

    .line 887
    .line 888
    move-object/from16 v30, v4

    .line 889
    .line 890
    const-string v4, "/data/vendor_ce/10"

    .line 891
    .line 892
    move-object/from16 v31, v3

    .line 893
    .line 894
    const-string v3, "/data/media/10"

    .line 895
    .line 896
    filled-new-array {v12, v13, v11, v4, v3}, [Ljava/lang/String;

    .line 897
    .line 898
    .line 899
    move-result-object v32

    .line 900
    move-object/from16 v33, v8

    .line 901
    .line 902
    move-object/from16 v34, v10

    .line 903
    .line 904
    const/4 v8, 0x0

    .line 905
    :goto_388
    const/4 v10, 0x5

    .line 906
    if-ge v8, v10, :cond_399

    .line 907
    .line 908
    aget-object v10, v32, v8

    .line 909
    .line 910
    move/from16 v35, v8

    .line 911
    .line 912
    invoke-static {v10}, Landroidx/compose/ui/unit/DpKt;->cePath(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 913
    .line 914
    .line 915
    move-result-object v8

    .line 916
    invoke-virtual {v0, v10, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 917
    .line 918
    .line 919
    add-int/lit8 v8, v35, 0x1

    .line 920
    .line 921
    goto :goto_388

    .line 922
    :cond_399
    const-string v8, "cePaths"

    .line 923
    .line 924
    invoke-virtual {v2, v8, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 925
    .line 926
    .line 927
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 928
    .line 929
    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 930
    .line 931
    .line 932
    move-result-object v9

    .line 933
    invoke-virtual {v8, v9}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 934
    .line 935
    .line 936
    move-result v8

    .line 937
    const-string v9, "CMT_DORMANT_RUNNING"

    .line 938
    .line 939
    if-eqz v8, :cond_438

    .line 940
    .line 941
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 942
    .line 943
    .line 944
    move-result v8

    .line 945
    if-nez v8, :cond_430

    .line 946
    .line 947
    invoke-virtual {v2, v14}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 948
    .line 949
    .line 950
    move-result v8

    .line 951
    if-nez v8, :cond_430

    .line 952
    .line 953
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 954
    .line 955
    .line 956
    move-result v5

    .line 957
    if-eqz v5, :cond_430

    .line 958
    .line 959
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 960
    .line 961
    .line 962
    move-result v5

    .line 963
    const v8, 0x20000400

    .line 964
    .line 965
    .line 966
    if-ne v5, v8, :cond_430

    .line 967
    .line 968
    invoke-virtual {v2, v15}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 969
    .line 970
    .line 971
    move-result v5

    .line 972
    const/16 v15, 0xa

    .line 973
    .line 974
    if-ne v5, v15, :cond_430

    .line 975
    .line 976
    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 977
    .line 978
    .line 979
    move-result v5

    .line 980
    if-eqz v5, :cond_430

    .line 981
    .line 982
    filled-new-array {v12, v13, v11, v4, v3}, [Ljava/lang/String;

    .line 983
    .line 984
    .line 985
    move-result-object v3

    .line 986
    const/4 v4, 0x0

    .line 987
    :goto_3da
    if-ge v4, v10, :cond_3fb

    .line 988
    .line 989
    aget-object v5, v3, v4

    .line 990
    .line 991
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 992
    .line 993
    .line 994
    move-result-object v5

    .line 995
    const-string v6, "state"

    .line 996
    .line 997
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v5

    .line 1001
    const-string v6, "ABSENT"

    .line 1002
    .line 1003
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1004
    .line 1005
    .line 1006
    move-result v5

    .line 1007
    if-eqz v5, :cond_3f3

    .line 1008
    .line 1009
    add-int/lit8 v4, v4, 0x1

    .line 1010
    .line 1011
    goto :goto_3da

    .line 1012
    :cond_3f3
    const-string v0, "CMT_DORMANT_CE_CHANGED"

    .line 1013
    .line 1014
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1015
    .line 1016
    .line 1017
    const/16 v16, 0x0

    .line 1018
    .line 1019
    return-object v16

    .line 1020
    :cond_3fb
    invoke-static {}, Landroidx/compose/ui/unit/DpKt;->deDigest()Lorg/json/JSONObject;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v0

    .line 1024
    move-object/from16 v3, v34

    .line 1025
    .line 1026
    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1027
    .line 1028
    .line 1029
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1030
    .line 1031
    filled-new-array/range {v22 .. v22}, [Ljava/lang/Class;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v4

    .line 1035
    move-object/from16 v5, v31

    .line 1036
    .line 1037
    move-object/from16 v6, v33

    .line 1038
    .line 1039
    invoke-virtual {v5, v6, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v4

    .line 1043
    filled-new-array/range {v19 .. v19}, [Ljava/lang/Object;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v5

    .line 1047
    move-object/from16 v6, v30

    .line 1048
    .line 1049
    invoke-virtual {v4, v6, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v4

    .line 1053
    invoke-virtual {v0, v4}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 1054
    .line 1055
    .line 1056
    move-result v0

    .line 1057
    if-eqz v0, :cond_42a

    .line 1058
    .line 1059
    move-object/from16 v0, v28

    .line 1060
    .line 1061
    move-object/from16 v4, v29

    .line 1062
    .line 1063
    invoke-virtual {v0, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1064
    .line 1065
    .line 1066
    goto :goto_462

    .line 1067
    :cond_42a
    invoke-static {v9}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1068
    .line 1069
    .line 1070
    const/16 v16, 0x0

    .line 1071
    .line 1072
    return-object v16

    .line 1073
    :cond_430
    const/16 v16, 0x0

    .line 1074
    .line 1075
    const-string v0, "CMT_DORMANT_STATE_CHANGED"

    .line 1076
    .line 1077
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1078
    .line 1079
    .line 1080
    return-object v16

    .line 1081
    :cond_438
    const/16 v16, 0x0

    .line 1082
    .line 1083
    invoke-static {v9}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1084
    .line 1085
    .line 1086
    return-object v16

    .line 1087
    :cond_43e
    const/16 v16, 0x0

    .line 1088
    .line 1089
    const-string v0, "CMT_DORMANT_IDENTITY_CHANGED"

    .line 1090
    .line 1091
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1092
    .line 1093
    .line 1094
    return-object v16

    .line 1095
    :cond_446
    new-instance v0, Ljava/lang/SecurityException;

    .line 1096
    .line 1097
    const-string v1, "Existing root required"

    .line 1098
    .line 1099
    invoke-direct {v0, v1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 1100
    .line 1101
    .line 1102
    throw v0

    .line 1103
    :cond_44e
    move-object v1, v4

    .line 1104
    move-object/from16 v27, v5

    .line 1105
    .line 1106
    move-object/from16 v21, v6

    .line 1107
    .line 1108
    move-object/from16 v25, v7

    .line 1109
    .line 1110
    move-object/from16 v18, v8

    .line 1111
    .line 1112
    move-object/from16 v20, v9

    .line 1113
    .line 1114
    move-object v3, v10

    .line 1115
    move-object v4, v11

    .line 1116
    move-object/from16 v24, v12

    .line 1117
    .line 1118
    move-object/from16 v26, v13

    .line 1119
    .line 1120
    move-object/from16 v23, v14

    .line 1121
    .line 1122
    move-object v7, v15

    .line 1123
    :goto_462
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 1124
    .line 1125
    invoke-static/range {p2 .. p2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 1126
    .line 1127
    .line 1128
    move-result v0

    .line 1129
    if-nez v0, :cond_470

    .line 1130
    .line 1131
    invoke-static/range {p2 .. p2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 1132
    .line 1133
    .line 1134
    move-result v0

    .line 1135
    if-eqz v0, :cond_749

    .line 1136
    .line 1137
    :cond_470
    const-string v0, "users"

    .line 1138
    .line 1139
    move-object/from16 v2, v27

    .line 1140
    .line 1141
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v5

    .line 1145
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 1146
    .line 1147
    .line 1148
    move-result v6

    .line 1149
    const/4 v8, 0x0

    .line 1150
    :goto_47d
    if-ge v8, v6, :cond_747

    .line 1151
    .line 1152
    invoke-virtual {v5, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v9

    .line 1156
    move-object/from16 v10, v26

    .line 1157
    .line 1158
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1159
    .line 1160
    .line 1161
    move-result v0

    .line 1162
    invoke-static {v0}, Landroidx/compose/ui/unit/DpKt;->isCandidateId(I)Z

    .line 1163
    .line 1164
    .line 1165
    move-result v11

    .line 1166
    if-eqz v11, :cond_716

    .line 1167
    .line 1168
    const-string v11, "type"

    .line 1169
    .line 1170
    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v12

    .line 1174
    move-object/from16 v15, v25

    .line 1175
    .line 1176
    invoke-static {v12, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1177
    .line 1178
    .line 1179
    move-result v12

    .line 1180
    if-eqz v12, :cond_6fc

    .line 1181
    .line 1182
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 1183
    .line 1184
    invoke-static/range {p2 .. p2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 1185
    .line 1186
    .line 1187
    move-result v13

    .line 1188
    const-string v14, "identity"

    .line 1189
    .line 1190
    if-eqz v13, :cond_68e

    .line 1191
    .line 1192
    invoke-direct/range {p0 .. p2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v0

    .line 1196
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1197
    .line 1198
    .line 1199
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1200
    .line 1201
    .line 1202
    move-result v13

    .line 1203
    invoke-static {v13}, Landroidx/core/os/BundleKt;->rootsForUser(I)Ljava/util/ArrayList;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v13

    .line 1207
    move-object/from16 v27, v2

    .line 1208
    .line 1209
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1210
    .line 1211
    .line 1212
    move-result v2

    .line 1213
    move-object/from16 v19, v5

    .line 1214
    .line 1215
    const-string v5, "/data/system/users/"

    .line 1216
    .line 1217
    move/from16 v22, v6

    .line 1218
    .line 1219
    const-string v6, "/settings_secure.xml"

    .line 1220
    .line 1221
    invoke-static {v5, v2, v6}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v2

    .line 1225
    const/4 v5, 0x0

    .line 1226
    new-array v6, v5, [Ljava/lang/String;

    .line 1227
    .line 1228
    invoke-static {v2, v6}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 1229
    .line 1230
    .line 1231
    move-result-object v2

    .line 1232
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1233
    .line 1234
    .line 1235
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1236
    .line 1237
    .line 1238
    move-result v6

    .line 1239
    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v11

    .line 1243
    const-string v5, "android.os.usertype.full.GUEST"

    .line 1244
    .line 1245
    invoke-static {v11, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v5

    .line 1249
    if-eqz v5, :cond_4fa

    .line 1250
    .line 1251
    move-object/from16 v29, v1

    .line 1252
    .line 1253
    move-object/from16 v26, v10

    .line 1254
    .line 1255
    move-object/from16 v2, v21

    .line 1256
    .line 1257
    move-object/from16 v13, v23

    .line 1258
    .line 1259
    move-object/from16 v11, v24

    .line 1260
    .line 1261
    const/16 v16, 0x0

    .line 1262
    .line 1263
    move-object/from16 v10, p1

    .line 1264
    .line 1265
    move/from16 v24, v8

    .line 1266
    .line 1267
    :goto_4f2
    move-object/from16 v23, v15

    .line 1268
    .line 1269
    move-object/from16 v15, v20

    .line 1270
    .line 1271
    :goto_4f6
    move-object/from16 v20, v7

    .line 1272
    .line 1273
    goto/16 :goto_6b1

    .line 1274
    .line 1275
    :cond_4fa
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1276
    .line 1277
    .line 1278
    move-result v5

    .line 1279
    invoke-static {v5}, Landroidx/compose/ui/unit/DpKt;->describe(I)Lorg/json/JSONObject;

    .line 1280
    .line 1281
    .line 1282
    move-result-object v5

    .line 1283
    move-object/from16 v11, v24

    .line 1284
    .line 1285
    invoke-virtual {v9, v11, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1286
    .line 1287
    .line 1288
    move/from16 v24, v8

    .line 1289
    .line 1290
    invoke-virtual {v5, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v8

    .line 1294
    if-eqz v8, :cond_525

    .line 1295
    .line 1296
    invoke-virtual {v8, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1297
    .line 1298
    .line 1299
    move-result v8

    .line 1300
    move-object/from16 v25, v13

    .line 1301
    .line 1302
    const/4 v13, 0x1

    .line 1303
    if-ne v8, v13, :cond_528

    .line 1304
    .line 1305
    :cond_518
    :goto_518
    move-object/from16 v29, v1

    .line 1306
    .line 1307
    move-object/from16 v26, v10

    .line 1308
    .line 1309
    move-object/from16 v2, v21

    .line 1310
    .line 1311
    move-object/from16 v13, v23

    .line 1312
    .line 1313
    const/16 v16, 0x0

    .line 1314
    .line 1315
    move-object/from16 v10, p1

    .line 1316
    .line 1317
    goto :goto_4f2

    .line 1318
    :cond_525
    move-object/from16 v25, v13

    .line 1319
    .line 1320
    const/4 v13, 0x1

    .line 1321
    :cond_528
    invoke-static {v9}, Landroidx/compose/ui/unit/DpKt;->isCredentialedUninitializedOemObservation(Lorg/json/JSONObject;)Z

    .line 1322
    .line 1323
    .line 1324
    move-result v8

    .line 1325
    if-eqz v8, :cond_52f

    .line 1326
    .line 1327
    goto :goto_518

    .line 1328
    :cond_52f
    const-string v8, "oem"

    .line 1329
    .line 1330
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v5

    .line 1334
    if-eqz v5, :cond_518

    .line 1335
    .line 1336
    const/4 v8, -0x1

    .line 1337
    move-object/from16 v13, v23

    .line 1338
    .line 1339
    invoke-virtual {v5, v13, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 1340
    .line 1341
    .line 1342
    move-result v8

    .line 1343
    if-ne v8, v6, :cond_67e

    .line 1344
    .line 1345
    const-string v8, "confirmed"

    .line 1346
    .line 1347
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1348
    .line 1349
    .line 1350
    move-result v5

    .line 1351
    if-eqz v5, :cond_67e

    .line 1352
    .line 1353
    invoke-static/range {v25 .. v25}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 1354
    .line 1355
    .line 1356
    move-result-object v5

    .line 1357
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v8

    .line 1361
    move-object/from16 v23, v15

    .line 1362
    .line 1363
    const-string v15, "preservation.backup.json"

    .line 1364
    .line 1365
    move-object/from16 v26, v10

    .line 1366
    .line 1367
    move-object/from16 v10, p1

    .line 1368
    .line 1369
    invoke-static {v10, v15}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v15

    .line 1373
    sget-object v28, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 1374
    .line 1375
    move-object/from16 v29, v1

    .line 1376
    .line 1377
    filled-new-array/range {v28 .. v28}, [Ljava/nio/file/LinkOption;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v1

    .line 1381
    invoke-static {v15, v1}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 1382
    .line 1383
    .line 1384
    move-result v1

    .line 1385
    if-eqz v1, :cond_593

    .line 1386
    .line 1387
    if-nez p3, :cond_58b

    .line 1388
    .line 1389
    new-instance v0, Lorg/json/JSONObject;

    .line 1390
    .line 1391
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 1392
    .line 1393
    .line 1394
    new-instance v1, Lorg/json/JSONObject;

    .line 1395
    .line 1396
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 1397
    .line 1398
    .line 1399
    move-object/from16 v15, v20

    .line 1400
    .line 1401
    invoke-virtual {v1, v15, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v1

    .line 1405
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v0

    .line 1409
    invoke-virtual {v9, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1410
    .line 1411
    .line 1412
    move-object/from16 v20, v7

    .line 1413
    .line 1414
    :goto_585
    move-object/from16 v2, v21

    .line 1415
    .line 1416
    const/16 v16, 0x0

    .line 1417
    .line 1418
    goto/16 :goto_6b1

    .line 1419
    .line 1420
    :cond_58b
    const-string v0, "CMT_SPACE_ADMISSION_RECORD"

    .line 1421
    .line 1422
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1423
    .line 1424
    .line 1425
    const/16 v16, 0x0

    .line 1426
    .line 1427
    return-object v16

    .line 1428
    :cond_593
    move-object/from16 v15, v20

    .line 1429
    .line 1430
    invoke-static {v12, v10}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->readRecord$default(Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;Ljava/io/File;)Lorg/json/JSONObject;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v1

    .line 1434
    invoke-static {v1, v0}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->requireBinding(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 1435
    .line 1436
    .line 1437
    const-string v12, "backup"

    .line 1438
    .line 1439
    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v1

    .line 1443
    const-string v12, "file"

    .line 1444
    .line 1445
    invoke-virtual {v1, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v12

    .line 1449
    move-object/from16 v20, v7

    .line 1450
    .line 1451
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->ARCHIVE_NAME_RE:Lkotlin/text/Regex;

    .line 1452
    .line 1453
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1454
    .line 1455
    .line 1456
    invoke-virtual {v7, v12}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1457
    .line 1458
    .line 1459
    move-result v7

    .line 1460
    if-eqz v7, :cond_5b7

    .line 1461
    .line 1462
    move-object v7, v12

    .line 1463
    goto :goto_5b8

    .line 1464
    :cond_5b7
    const/4 v7, 0x0

    .line 1465
    :goto_5b8
    const/16 v12, 0xa

    .line 1466
    .line 1467
    if-nez v7, :cond_5c9

    .line 1468
    .line 1469
    if-ne v6, v12, :cond_5c2

    .line 1470
    .line 1471
    const-string v6, "user10.zip"

    .line 1472
    .line 1473
    :goto_5c0
    move-object v7, v6

    .line 1474
    goto :goto_5c9

    .line 1475
    :cond_5c2
    const-string v7, ".zip"

    .line 1476
    .line 1477
    invoke-static {v13, v6, v7}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 1478
    .line 1479
    .line 1480
    move-result-object v6

    .line 1481
    goto :goto_5c0

    .line 1482
    :cond_5c9
    :goto_5c9
    new-instance v6, Ljava/io/File;

    .line 1483
    .line 1484
    const-string v12, "preservation-private/"

    .line 1485
    .line 1486
    invoke-virtual {v12, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v7

    .line 1490
    invoke-direct {v6, v10, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1491
    .line 1492
    .line 1493
    invoke-virtual {v6}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v6

    .line 1497
    invoke-static {v6, v1, v0}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->verify(Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v7

    .line 1501
    const-string v0, "treeSha256"

    .line 1502
    .line 1503
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1504
    .line 1505
    .line 1506
    move-result-object v1

    .line 1507
    if-eqz p3, :cond_5fa

    .line 1508
    .line 1509
    new-instance v0, Lorg/json/JSONObject;

    .line 1510
    .line 1511
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 1512
    .line 1513
    .line 1514
    new-instance v1, Lorg/json/JSONObject;

    .line 1515
    .line 1516
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 1517
    .line 1518
    .line 1519
    invoke-virtual {v1, v15, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v1

    .line 1523
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1524
    .line 1525
    .line 1526
    move-result-object v0

    .line 1527
    invoke-virtual {v9, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1528
    .line 1529
    .line 1530
    goto :goto_585

    .line 1531
    :cond_5fa
    invoke-virtual {v8, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1532
    .line 1533
    .line 1534
    move-result v0

    .line 1535
    if-nez v0, :cond_664

    .line 1536
    .line 1537
    :try_start_600
    invoke-static {v6, v7, v5, v2}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->matchesSecureSettingsIds(Ljava/nio/file/Path;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/nio/file/Path;)Z

    .line 1538
    .line 1539
    .line 1540
    move-result v0

    .line 1541
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v0
    :try_end_608
    .catchall {:try_start_600 .. :try_end_608} :catchall_609

    .line 1545
    goto :goto_60e

    .line 1546
    :catchall_609
    move-exception v0

    .line 1547
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1548
    .line 1549
    .line 1550
    move-result-object v0

    .line 1551
    :goto_60e
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1552
    .line 1553
    instance-of v6, v0, Lkotlin/Result$Failure;

    .line 1554
    .line 1555
    if-eqz v6, :cond_615

    .line 1556
    .line 1557
    move-object v0, v2

    .line 1558
    :cond_615
    check-cast v0, Ljava/lang/Boolean;

    .line 1559
    .line 1560
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1561
    .line 1562
    .line 1563
    move-result v0

    .line 1564
    if-eqz v0, :cond_648

    .line 1565
    .line 1566
    invoke-static/range {v25 .. v25}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->inspect(Ljava/util/List;)Lorg/json/JSONObject;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v0

    .line 1570
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->fingerprint(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v0

    .line 1574
    invoke-virtual {v0, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1575
    .line 1576
    .line 1577
    move-result v0

    .line 1578
    if-eqz v0, :cond_642

    .line 1579
    .line 1580
    new-instance v0, Lorg/json/JSONObject;

    .line 1581
    .line 1582
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 1583
    .line 1584
    .line 1585
    new-instance v2, Lorg/json/JSONObject;

    .line 1586
    .line 1587
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 1588
    .line 1589
    .line 1590
    invoke-virtual {v2, v15, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1591
    .line 1592
    .line 1593
    move-result-object v1

    .line 1594
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v0

    .line 1598
    invoke-virtual {v9, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1599
    .line 1600
    .line 1601
    goto/16 :goto_585

    .line 1602
    .line 1603
    :cond_642
    invoke-static/range {v21 .. v21}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 1604
    .line 1605
    .line 1606
    const/16 v16, 0x0

    .line 1607
    .line 1608
    return-object v16

    .line 1609
    :cond_648
    const/16 v16, 0x0

    .line 1610
    .line 1611
    invoke-static {v7, v5}, Lcom/xuannguyen/cmtoppo/core/PrivateTreeBackup;->difference(Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 1612
    .line 1613
    .line 1614
    move-result-object v0

    .line 1615
    const-string v1, "check"

    .line 1616
    .line 1617
    move-object/from16 v2, v21

    .line 1618
    .line 1619
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v0

    .line 1623
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1624
    .line 1625
    .line 1626
    const-string v1, "preservation.de-diagnostic.json"

    .line 1627
    .line 1628
    invoke-static {v10, v1, v0}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->saveRecord(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 1629
    .line 1630
    .line 1631
    const-string v1, "CMT_SPACE_ADMISSION_DE_CHANGED "

    .line 1632
    .line 1633
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m$2(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1634
    .line 1635
    .line 1636
    return-object v16

    .line 1637
    :cond_664
    move-object/from16 v2, v21

    .line 1638
    .line 1639
    const/16 v16, 0x0

    .line 1640
    .line 1641
    new-instance v0, Lorg/json/JSONObject;

    .line 1642
    .line 1643
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 1644
    .line 1645
    .line 1646
    new-instance v1, Lorg/json/JSONObject;

    .line 1647
    .line 1648
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 1649
    .line 1650
    .line 1651
    invoke-virtual {v1, v15, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1652
    .line 1653
    .line 1654
    move-result-object v1

    .line 1655
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1656
    .line 1657
    .line 1658
    move-result-object v0

    .line 1659
    invoke-virtual {v9, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1660
    .line 1661
    .line 1662
    goto :goto_6b1

    .line 1663
    :cond_67e
    move-object/from16 v29, v1

    .line 1664
    .line 1665
    move-object/from16 v26, v10

    .line 1666
    .line 1667
    move-object/from16 v23, v15

    .line 1668
    .line 1669
    move-object/from16 v15, v20

    .line 1670
    .line 1671
    move-object/from16 v2, v21

    .line 1672
    .line 1673
    const/16 v16, 0x0

    .line 1674
    .line 1675
    move-object/from16 v10, p1

    .line 1676
    .line 1677
    goto/16 :goto_4f6

    .line 1678
    .line 1679
    :cond_68e
    move-object/from16 v29, v1

    .line 1680
    .line 1681
    move-object/from16 v27, v2

    .line 1682
    .line 1683
    move-object/from16 v19, v5

    .line 1684
    .line 1685
    move/from16 v22, v6

    .line 1686
    .line 1687
    move-object/from16 v26, v10

    .line 1688
    .line 1689
    move-object/from16 v2, v21

    .line 1690
    .line 1691
    move-object/from16 v13, v23

    .line 1692
    .line 1693
    move-object/from16 v11, v24

    .line 1694
    .line 1695
    const/16 v16, 0x0

    .line 1696
    .line 1697
    move-object/from16 v10, p1

    .line 1698
    .line 1699
    move/from16 v24, v8

    .line 1700
    .line 1701
    move-object/from16 v23, v15

    .line 1702
    .line 1703
    move-object/from16 v15, v20

    .line 1704
    .line 1705
    move-object/from16 v20, v7

    .line 1706
    .line 1707
    invoke-static {v0}, Landroidx/compose/ui/unit/DpKt;->describe(I)Lorg/json/JSONObject;

    .line 1708
    .line 1709
    .line 1710
    move-result-object v0

    .line 1711
    invoke-virtual {v9, v11, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1712
    .line 1713
    .line 1714
    :goto_6b1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 1715
    .line 1716
    invoke-static/range {p2 .. p2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 1717
    .line 1718
    .line 1719
    move-result v0

    .line 1720
    if-eqz v0, :cond_6f3

    .line 1721
    .line 1722
    invoke-static {v9}, Landroidx/compose/ui/unit/DpKt;->isPreservableOemObservation(Lorg/json/JSONObject;)Z

    .line 1723
    .line 1724
    .line 1725
    move-result v0

    .line 1726
    if-eqz v0, :cond_6f3

    .line 1727
    .line 1728
    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1729
    .line 1730
    .line 1731
    move-result-object v0

    .line 1732
    if-nez v0, :cond_6c6

    .line 1733
    .line 1734
    goto :goto_6cc

    .line 1735
    :cond_6c6
    invoke-static {v9}, Landroidx/compose/ui/unit/DpKt;->isPreservableOemObservation(Lorg/json/JSONObject;)Z

    .line 1736
    .line 1737
    .line 1738
    move-result v1

    .line 1739
    if-nez v1, :cond_6cd

    .line 1740
    .line 1741
    :goto_6cc
    goto :goto_6f3

    .line 1742
    :cond_6cd
    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v0

    .line 1746
    move-object/from16 v7, v20

    .line 1747
    .line 1748
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1749
    .line 1750
    .line 1751
    move-result v1

    .line 1752
    invoke-virtual {v9, v7, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 1753
    .line 1754
    .line 1755
    move-object/from16 v1, v29

    .line 1756
    .line 1757
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 1758
    .line 1759
    .line 1760
    move-result v0

    .line 1761
    invoke-virtual {v9, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1762
    .line 1763
    .line 1764
    move-object/from16 v5, v26

    .line 1765
    .line 1766
    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1767
    .line 1768
    .line 1769
    move-result v0

    .line 1770
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect(I)Lorg/json/JSONObject;

    .line 1771
    .line 1772
    .line 1773
    move-result-object v0

    .line 1774
    move-object/from16 v6, v18

    .line 1775
    .line 1776
    invoke-virtual {v9, v6, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1777
    .line 1778
    .line 1779
    goto :goto_72f

    .line 1780
    :cond_6f3
    :goto_6f3
    move-object/from16 v6, v18

    .line 1781
    .line 1782
    move-object/from16 v7, v20

    .line 1783
    .line 1784
    move-object/from16 v5, v26

    .line 1785
    .line 1786
    move-object/from16 v1, v29

    .line 1787
    .line 1788
    goto :goto_72f

    .line 1789
    :cond_6fc
    move-object/from16 v27, v2

    .line 1790
    .line 1791
    move-object/from16 v19, v5

    .line 1792
    .line 1793
    move/from16 v22, v6

    .line 1794
    .line 1795
    move-object v5, v10

    .line 1796
    move-object/from16 v6, v18

    .line 1797
    .line 1798
    move-object/from16 v2, v21

    .line 1799
    .line 1800
    move-object/from16 v13, v23

    .line 1801
    .line 1802
    move-object/from16 v11, v24

    .line 1803
    .line 1804
    const/16 v16, 0x0

    .line 1805
    .line 1806
    move-object/from16 v10, p1

    .line 1807
    .line 1808
    move/from16 v24, v8

    .line 1809
    .line 1810
    move-object/from16 v23, v15

    .line 1811
    .line 1812
    move-object/from16 v15, v20

    .line 1813
    .line 1814
    goto :goto_72f

    .line 1815
    :cond_716
    move-object/from16 v27, v2

    .line 1816
    .line 1817
    move-object/from16 v19, v5

    .line 1818
    .line 1819
    move/from16 v22, v6

    .line 1820
    .line 1821
    move-object v5, v10

    .line 1822
    move-object/from16 v6, v18

    .line 1823
    .line 1824
    move-object/from16 v15, v20

    .line 1825
    .line 1826
    move-object/from16 v2, v21

    .line 1827
    .line 1828
    move-object/from16 v13, v23

    .line 1829
    .line 1830
    move-object/from16 v11, v24

    .line 1831
    .line 1832
    move-object/from16 v23, v25

    .line 1833
    .line 1834
    const/16 v16, 0x0

    .line 1835
    .line 1836
    move-object/from16 v10, p1

    .line 1837
    .line 1838
    move/from16 v24, v8

    .line 1839
    .line 1840
    :goto_72f
    add-int/lit8 v8, v24, 0x1

    .line 1841
    .line 1842
    move-object/from16 v21, v2

    .line 1843
    .line 1844
    move-object/from16 v26, v5

    .line 1845
    .line 1846
    move-object/from16 v18, v6

    .line 1847
    .line 1848
    move-object/from16 v24, v11

    .line 1849
    .line 1850
    move-object/from16 v20, v15

    .line 1851
    .line 1852
    move-object/from16 v5, v19

    .line 1853
    .line 1854
    move/from16 v6, v22

    .line 1855
    .line 1856
    move-object/from16 v25, v23

    .line 1857
    .line 1858
    move-object/from16 v2, v27

    .line 1859
    .line 1860
    move-object/from16 v23, v13

    .line 1861
    .line 1862
    goto/16 :goto_47d

    .line 1863
    .line 1864
    :cond_747
    move-object/from16 v27, v2

    .line 1865
    .line 1866
    :cond_749
    return-object v27
.end method

.method public static synthetic snapshot$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZILjava/lang/Object;)Lorg/json/JSONObject;
    .registers 6

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_5

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_5
    invoke-direct {p0, p1, p2, p3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->snapshot(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Z)Lorg/json/JSONObject;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;
    .registers 10

    .line 1
    const-string p0, "users"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0, p1}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-static {p1}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :goto_1c
    move-object v2, p1

    .line 30
    check-cast v2, Lkotlin/ranges/IntProgressionIterator;

    .line 31
    .line 32
    iget-boolean v3, v2, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 33
    .line 34
    if-eqz v3, :cond_27

    .line 35
    .line 36
    invoke-static {v2, p0, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1c

    .line 40
    :cond_27
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    const/4 p1, 0x0

    .line 45
    move-object v3, p1

    .line 46
    move v2, v0

    .line 47
    :cond_2e
    :goto_2e
    if-ge v2, p0, :cond_4c

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    add-int/lit8 v2, v2, 0x1

    .line 54
    .line 55
    move-object v5, v4

    .line 56
    check-cast v5, Lorg/json/JSONObject;

    .line 57
    .line 58
    const-string v6, "id"

    .line 59
    .line 60
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-ne v5, p2, :cond_2e

    .line 65
    .line 66
    if-nez v0, :cond_46

    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    move-object v3, v4

    .line 70
    goto :goto_2e

    .line 71
    :cond_46
    const-string p0, "Collection contains more than one matching element."

    .line 72
    .line 73
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-object p1

    .line 77
    :cond_4c
    if-eqz v0, :cond_51

    .line 78
    .line 79
    check-cast v3, Lorg/json/JSONObject;

    .line 80
    .line 81
    return-object v3

    .line 82
    :cond_51
    const-string p0, "Collection contains no element matching the predicate."

    .line 83
    .line 84
    invoke-static {p0}, Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;->m(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    return-object p1
.end method

.method private final systemSpaceEvidence(Lorg/json/JSONObject;Z)Lorg/json/JSONObject;
    .registers 15

    .line 1
    invoke-static {p1}, Landroidx/compose/ui/unit/DpKt;->secondaryCandidateId(Lorg/json/JSONObject;)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "absent"

    .line 6
    .line 7
    const-string v1, "secondaryUser"

    .line 8
    .line 9
    if-eqz p0, :cond_1a0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const-string v2, "users"

    .line 16
    .line 17
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static {v3, v2}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v4, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-static {v2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    :goto_2a
    move-object v5, v2

    .line 44
    check-cast v5, Lkotlin/ranges/IntProgressionIterator;

    .line 45
    .line 46
    iget-boolean v6, v5, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    .line 47
    .line 48
    if-eqz v6, :cond_35

    .line 49
    .line 50
    invoke-static {v5, p1, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Lkotlin/ranges/IntProgressionIterator;Lorg/json/JSONArray;Ljava/util/ArrayList;)V

    .line 51
    .line 52
    .line 53
    goto :goto_2a

    .line 54
    :cond_35
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    const/4 v2, 0x0

    .line 59
    move-object v6, v2

    .line 60
    move v5, v3

    .line 61
    move v7, v5

    .line 62
    :cond_3d
    :goto_3d
    const-string v8, "id"

    .line 63
    .line 64
    const/4 v9, 0x1

    .line 65
    if-ge v7, p1, :cond_58

    .line 66
    .line 67
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    add-int/lit8 v7, v7, 0x1

    .line 72
    .line 73
    move-object v11, v10

    .line 74
    check-cast v11, Lorg/json/JSONObject;

    .line 75
    .line 76
    invoke-virtual {v11, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    if-ne v11, p0, :cond_3d

    .line 81
    .line 82
    if-eqz v5, :cond_55

    .line 83
    .line 84
    :goto_53
    move-object v6, v2

    .line 85
    goto :goto_5b

    .line 86
    :cond_55
    move v5, v9

    .line 87
    move-object v6, v10

    .line 88
    goto :goto_3d

    .line 89
    :cond_58
    if-nez v5, :cond_5b

    .line 90
    .line 91
    goto :goto_53

    .line 92
    :cond_5b
    :goto_5b
    check-cast v6, Lorg/json/JSONObject;

    .line 93
    .line 94
    if-nez v6, :cond_6c

    .line 95
    .line 96
    new-instance p0, Lorg/json/JSONObject;

    .line 97
    .line 98
    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    return-object p0

    .line 109
    :cond_6c
    :try_start_6c
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->collect(I)Lorg/json/JSONObject;

    .line 110
    .line 111
    .line 112
    move-result-object p1
    :try_end_70
    .catchall {:try_start_6c .. :try_end_70} :catchall_71

    .line 113
    goto :goto_76

    .line 114
    :catchall_71
    move-exception p1

    .line 115
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :goto_76
    instance-of v0, p1, Lkotlin/Result$Failure;

    .line 120
    .line 121
    if-eqz v0, :cond_7c

    .line 122
    .line 123
    move-object v0, v2

    .line 124
    goto :goto_7d

    .line 125
    :cond_7c
    move-object v0, p1

    .line 126
    :goto_7d
    check-cast v0, Lorg/json/JSONObject;

    .line 127
    .line 128
    new-instance v4, Lorg/json/JSONObject;

    .line 129
    .line 130
    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v5, "present"

    .line 134
    .line 135
    invoke-virtual {v4, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    const-string v4, "secondaryUserId"

    .line 140
    .line 141
    invoke-virtual {v1, v4, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    const-string v4, "type"

    .line 146
    .line 147
    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-virtual {v1, v4, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    if-eqz v0, :cond_9f

    .line 156
    .line 157
    const-string v7, "confirmed"

    .line 158
    .line 159
    goto :goto_a1

    .line 160
    :cond_9f
    const-string v7, "unverified"

    .line 161
    .line 162
    :goto_a1
    const-string v10, "oemIdentity"

    .line 163
    .line 164
    invoke-virtual {v1, v10, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    const-string v7, "UNOBSERVED"

    .line 169
    .line 170
    if-eqz v0, :cond_ae

    .line 171
    .line 172
    const-string p1, "PASSED"

    .line 173
    .line 174
    goto :goto_c9

    .line 175
    :cond_ae
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    if-eqz p1, :cond_c8

    .line 180
    .line 181
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    if-eqz p1, :cond_c8

    .line 186
    .line 187
    const-string v10, "CMT_USERS_SYSTEM_SPACE_[A-Z_]+"

    .line 188
    .line 189
    invoke-static {v10, p1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    if-eqz v10, :cond_c3

    .line 194
    .line 195
    move-object v2, p1

    .line 196
    :cond_c3
    if-nez v2, :cond_c6

    .line 197
    .line 198
    goto :goto_c8

    .line 199
    :cond_c6
    move-object p1, v2

    .line 200
    goto :goto_c9

    .line 201
    :cond_c8
    :goto_c8
    move-object p1, v7

    .line 202
    :goto_c9
    const-string v2, "oemStorageCheck"

    .line 203
    .line 204
    invoke-virtual {v1, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    const-string v1, "running"

    .line 209
    .line 210
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    invoke-virtual {p1, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    const-string v1, "unlocked"

    .line 219
    .line 220
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    invoke-virtual {p1, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    const-string v1, "metadataMatches"

    .line 229
    .line 230
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    invoke-virtual {p1, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    if-eqz v0, :cond_f8

    .line 239
    .line 240
    const-string v1, "storageSha256"

    .line 241
    .line 242
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 247
    .line 248
    .line 249
    :cond_f8
    if-nez p2, :cond_fe

    .line 250
    .line 251
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    return-object p1

    .line 255
    :cond_fe
    const-string p2, "parent"

    .line 256
    .line 257
    invoke-virtual {v6, p2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    invoke-virtual {p1, p2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    const-string v1, "unknownDataDirectories"

    .line 266
    .line 267
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    const-string v1, "privatePackages"

    .line 276
    .line 277
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    const-string v1, "retainedPackages"

    .line 286
    .line 287
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    const-string v1, "dataDirectoriesSha256"

    .line 296
    .line 297
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    const-string v1, "privatePackagesSha256"

    .line 306
    .line 307
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 312
    .line 313
    .line 314
    :try_start_139
    invoke-static {p0}, Landroidx/compose/ui/unit/DpKt;->diagnose(I)Lorg/json/JSONObject;

    .line 315
    .line 316
    .line 317
    move-result-object v0
    :try_end_13d
    .catchall {:try_start_139 .. :try_end_13d} :catchall_13e

    .line 318
    goto :goto_143

    .line 319
    :catchall_13e
    move-exception v0

    .line 320
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    :goto_143
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    const-string v2, "userObservation"

    .line 329
    .line 330
    if-nez v1, :cond_198

    .line 331
    .line 332
    check-cast v0, Lorg/json/JSONObject;

    .line 333
    .line 334
    const-string v1, "identity"

    .line 335
    .line 336
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    if-eqz v5, :cond_18b

    .line 345
    .line 346
    const/4 v5, -0x1

    .line 347
    invoke-virtual {v1, v8, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 348
    .line 349
    .line 350
    move-result v5

    .line 351
    if-ne v5, p0, :cond_18b

    .line 352
    .line 353
    const-string p0, "userSerialNumber"

    .line 354
    .line 355
    const-wide/16 v7, -0x1

    .line 356
    .line 357
    invoke-virtual {v1, p0, v7, v8}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 358
    .line 359
    .line 360
    move-result-wide v7

    .line 361
    const-string p0, "serial"

    .line 362
    .line 363
    invoke-virtual {v6, p0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 364
    .line 365
    .line 366
    move-result-wide v10

    .line 367
    cmp-long p0, v7, v10

    .line 368
    .line 369
    if-nez p0, :cond_18b

    .line 370
    .line 371
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    invoke-virtual {v6, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v4

    .line 379
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result p0

    .line 383
    if-eqz p0, :cond_18b

    .line 384
    .line 385
    invoke-virtual {v1, p2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 386
    .line 387
    .line 388
    move-result p0

    .line 389
    invoke-virtual {v6, p2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 390
    .line 391
    .line 392
    move-result p2

    .line 393
    if-ne p0, p2, :cond_18b

    .line 394
    .line 395
    move v3, v9

    .line 396
    :cond_18b
    const-string p0, "matchesInventory"

    .line 397
    .line 398
    invoke-virtual {v0, p0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 399
    .line 400
    .line 401
    invoke-virtual {p1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 402
    .line 403
    .line 404
    move-result-object p0

    .line 405
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 406
    .line 407
    .line 408
    return-object p0

    .line 409
    :cond_198
    invoke-virtual {p1, v2, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 410
    .line 411
    .line 412
    move-result-object p0

    .line 413
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 414
    .line 415
    .line 416
    return-object p0

    .line 417
    :cond_1a0
    new-instance p0, Lorg/json/JSONObject;

    .line 418
    .line 419
    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 420
    .line 421
    .line 422
    invoke-virtual {p0, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 423
    .line 424
    .line 425
    move-result-object p0

    .line 426
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 427
    .line 428
    .line 429
    return-object p0
.end method

.method private final verify(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lorg/json/JSONObject;)V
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
    move-object/from16 v5, p3

    .line 8
    .line 9
    invoke-direct/range {p0 .. p2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->binding(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Lorg/json/JSONObject;

    .line 10
    .line 11
    .line 12
    move-result-object v7

    .line 13
    new-instance v8, Lorg/json/JSONObject;

    .line 14
    .line 15
    const-wide/32 v3, 0x200000

    .line 16
    .line 17
    .line 18
    const-string v9, "users.prepared.json"

    .line 19
    .line 20
    invoke-direct {v0, v1, v9, v3, v4}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read(Ljava/io/File;Ljava/lang/String;J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-direct {v8, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1, v8, v7}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->requireBindingAllowingPriorObserver$app(Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 31
    .line 32
    .line 33
    move-result v10

    .line 34
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 35
    .line 36
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 41
    .line 42
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->applies(Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 47
    .line 48
    .line 49
    move-result v12

    .line 50
    const-string v13, "snapshot"

    .line 51
    .line 52
    invoke-virtual {v8, v13}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 53
    .line 54
    .line 55
    move-result-object v14

    .line 56
    sget-object v15, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 57
    .line 58
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    iget-object v15, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->cloneUserPolicy:Lorg/json/JSONObject;

    .line 62
    .line 63
    if-eqz v15, :cond_22c

    .line 64
    .line 65
    invoke-static {v14, v15, v4, v6, v12}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->classify(Lorg/json/JSONObject;Lorg/json/JSONObject;ZZZ)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    if-eqz v4, :cond_54

    .line 69
    .line 70
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->hasDormantUser(Lorg/json/JSONObject;)Z

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    if-nez v12, :cond_51

    .line 75
    .line 76
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->hasDormantUser(Lorg/json/JSONObject;)Z

    .line 77
    .line 78
    .line 79
    move-result v12

    .line 80
    if-eqz v12, :cond_54

    .line 81
    .line 82
    :cond_51
    invoke-virtual {v3, v1, v7}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->requireBackupVerified(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 83
    .line 84
    .line 85
    :cond_54
    invoke-static {v14}, Landroidx/compose/ui/unit/DpKt;->preservedUserId(Lorg/json/JSONObject;)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    if-nez v3, :cond_5e

    .line 90
    .line 91
    invoke-static {v5}, Landroidx/compose/ui/unit/DpKt;->preservedUserId(Lorg/json/JSONObject;)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    :cond_5e
    if-eqz v6, :cond_70

    .line 96
    .line 97
    if-eqz v3, :cond_70

    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    invoke-direct {v0, v5, v3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    invoke-static {v3}, Landroidx/compose/ui/unit/DpKt;->requireInitialized(Lorg/json/JSONObject;)V

    .line 111
    .line 112
    .line 113
    :cond_70
    const-string v12, "inventorySha256"

    .line 114
    .line 115
    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    sget-object v15, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 124
    .line 125
    invoke-virtual {v6, v15}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    if-eqz v3, :cond_226

    .line 141
    .line 142
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v15

    .line 154
    if-nez v15, :cond_b6

    .line 155
    .line 156
    move v3, v4

    .line 157
    move-object v4, v14

    .line 158
    invoke-virtual/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->allowPreWritePackageDrift$app(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZLorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    move-object v14, v2

    .line 163
    move-object v2, v5

    .line 164
    if-eqz v3, :cond_a6

    .line 165
    .line 166
    goto :goto_b8

    .line 167
    :cond_a6
    invoke-static {v4, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->diffSummary(Lorg/json/JSONObject;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    const-string v1, "CMT_USERS_CHANGED_BEFORE_WRITE ("

    .line 172
    .line 173
    const-string v2, ")"

    .line 174
    .line 175
    invoke-static {v1, v0, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_b6
    move-object v14, v2

    .line 184
    move-object v2, v5

    .line 185
    :goto_b8
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->requiredUsers(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    const/4 v5, 0x0

    .line 194
    :goto_c1
    if-ge v5, v4, :cond_1ee

    .line 195
    .line 196
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    add-int/lit8 v16, v5, 0x1

    .line 201
    .line 202
    check-cast v6, Ljava/lang/Number;

    .line 203
    .line 204
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    invoke-direct {v0, v2, v5}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->state(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    const-string v0, "unlocked"

    .line 213
    .line 214
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_1e8

    .line 219
    .line 220
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 221
    .line 222
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 227
    .line 228
    .line 229
    invoke-static {v14, v0}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->isArchivedSpaceTrial(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z

    .line 230
    .line 231
    .line 232
    move-result v17

    .line 233
    const-string v0, "users."

    .line 234
    .line 235
    const-string v6, "probeApkSha256"

    .line 236
    .line 237
    if-eqz v17, :cond_10d

    .line 238
    .line 239
    invoke-virtual {v8, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    invoke-static {v1, v5, v2, v11}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->archivedProbeRequest(Ljava/io/File;ILjava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    move-object/from16 v20, v3

    .line 251
    .line 252
    move/from16 v21, v4

    .line 253
    .line 254
    move v14, v5

    .line 255
    move-object/from16 v19, v9

    .line 256
    .line 257
    move/from16 v22, v10

    .line 258
    .line 259
    move-object/from16 v23, v12

    .line 260
    .line 261
    move/from16 v18, v15

    .line 262
    .line 263
    move-object/from16 v10, p3

    .line 264
    .line 265
    move-object v9, v0

    .line 266
    move-object v12, v6

    .line 267
    move-object/from16 v0, p0

    .line 268
    .line 269
    goto :goto_13e

    .line 270
    :cond_10d
    new-instance v2, Lorg/json/JSONObject;

    .line 271
    .line 272
    const-string v1, ".intent.json"

    .line 273
    .line 274
    invoke-static {v0, v5, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    move/from16 v18, v5

    .line 279
    .line 280
    const/4 v5, 0x4

    .line 281
    move-object/from16 v19, v6

    .line 282
    .line 283
    const/4 v6, 0x0

    .line 284
    move-object/from16 v20, v3

    .line 285
    .line 286
    move/from16 v21, v4

    .line 287
    .line 288
    const-wide/16 v3, 0x0

    .line 289
    .line 290
    move/from16 v22, v10

    .line 291
    .line 292
    move-object/from16 v23, v12

    .line 293
    .line 294
    move/from16 v14, v18

    .line 295
    .line 296
    move-object/from16 v12, v19

    .line 297
    .line 298
    move-object/from16 v10, p3

    .line 299
    .line 300
    move-object/from16 v19, v9

    .line 301
    .line 302
    move/from16 v18, v15

    .line 303
    .line 304
    move-object v9, v0

    .line 305
    move-object v15, v2

    .line 306
    move-object/from16 v0, p0

    .line 307
    .line 308
    move-object v2, v1

    .line 309
    move-object/from16 v1, p1

    .line 310
    .line 311
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    invoke-direct {v15, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    move-object v2, v15

    .line 319
    :goto_13e
    const-string v3, "nonce"

    .line 320
    .line 321
    invoke-direct {v0}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->nonce()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 326
    .line 327
    .line 328
    move-result-object v15

    .line 329
    const-string v2, "CMT_USERS_PROBE_CODE_CHANGED"

    .line 330
    .line 331
    if-eqz v17, :cond_167

    .line 332
    .line 333
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 334
    .line 335
    .line 336
    invoke-static {v15}, Lcom/xuannguyen/cmtoppo/core/DormantSecondaryAdmission;->requireOriginal(Lorg/json/JSONObject;)V

    .line 337
    .line 338
    .line 339
    const-string v3, "observerApkSha256"

    .line 340
    .line 341
    invoke-virtual {v15, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v4

    .line 349
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v3

    .line 353
    if-eqz v3, :cond_163

    .line 354
    .line 355
    goto :goto_1a1

    .line 356
    :cond_163
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    return-void

    .line 360
    :cond_167
    if-eqz v22, :cond_1a1

    .line 361
    .line 362
    invoke-virtual {v15, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    invoke-virtual {v8, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    if-eqz v3, :cond_19d

    .line 375
    .line 376
    const-string v2, "updatedObserverApkSha256"

    .line 377
    .line 378
    invoke-virtual {v7, v12}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    invoke-virtual {v15, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 383
    .line 384
    .line 385
    const/16 v2, 0x3e3

    .line 386
    .line 387
    if-gt v2, v14, :cond_1a1

    .line 388
    .line 389
    const/16 v2, 0x3e8

    .line 390
    .line 391
    if-ge v14, v2, :cond_1a1

    .line 392
    .line 393
    new-instance v2, Ljava/io/File;

    .line 394
    .line 395
    const-string v3, ".launcher.json"

    .line 396
    .line 397
    invoke-static {v9, v14, v3}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 405
    .line 406
    .line 407
    move-result v2

    .line 408
    if-eqz v2, :cond_1a1

    .line 409
    .line 410
    invoke-direct {v0, v1, v14}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->hideOwnedLauncher(Ljava/io/File;I)V

    .line 411
    .line 412
    .line 413
    goto :goto_1a1

    .line 414
    :cond_19d
    invoke-static {v2}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    return-void

    .line 418
    :cond_1a1
    :goto_1a1
    const-string v2, "userId"

    .line 419
    .line 420
    invoke-virtual {v15, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 421
    .line 422
    .line 423
    move-result v2

    .line 424
    if-ne v2, v14, :cond_1e2

    .line 425
    .line 426
    if-eqz v17, :cond_1b0

    .line 427
    .line 428
    invoke-static {v1, v14, v11}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->archivedExpectedProof(Ljava/io/File;ILorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 429
    .line 430
    .line 431
    move-result-object v2

    .line 432
    goto :goto_1c4

    .line 433
    :cond_1b0
    new-instance v12, Lorg/json/JSONObject;

    .line 434
    .line 435
    const-string v2, ".proof.json"

    .line 436
    .line 437
    invoke-static {v9, v14, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    const/4 v5, 0x4

    .line 442
    const/4 v6, 0x0

    .line 443
    const-wide/16 v3, 0x0

    .line 444
    .line 445
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->read$default(Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;Ljava/io/File;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    invoke-direct {v12, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    move-object v2, v12

    .line 453
    :goto_1c4
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->hashes:Ljava/util/List;

    .line 454
    .line 455
    const-string v3, "observe"

    .line 456
    .line 457
    invoke-direct {v0, v3, v15}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->probe(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 458
    .line 459
    .line 460
    move-result-object v3

    .line 461
    invoke-static {v15, v3, v2}, Lcom/xuannguyen/cmtoppo/core/KeepProfileProof;->verify(Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 462
    .line 463
    .line 464
    move-object/from16 v14, p2

    .line 465
    .line 466
    move-object v2, v10

    .line 467
    move/from16 v5, v16

    .line 468
    .line 469
    move/from16 v15, v18

    .line 470
    .line 471
    move-object/from16 v9, v19

    .line 472
    .line 473
    move-object/from16 v3, v20

    .line 474
    .line 475
    move/from16 v4, v21

    .line 476
    .line 477
    move/from16 v10, v22

    .line 478
    .line 479
    move-object/from16 v12, v23

    .line 480
    .line 481
    goto/16 :goto_c1

    .line 482
    .line 483
    :cond_1e2
    const-string v0, "CMT_USERS_PROOF_UID"

    .line 484
    .line 485
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    return-void

    .line 489
    :cond_1e8
    const-string v0, "CMT_USERS_UNLOCK_REQUIRED"

    .line 490
    .line 491
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    return-void

    .line 495
    :cond_1ee
    move-object v10, v2

    .line 496
    move-object/from16 v19, v9

    .line 497
    .line 498
    move-object/from16 v23, v12

    .line 499
    .line 500
    move/from16 v18, v15

    .line 501
    .line 502
    if-nez v18, :cond_225

    .line 503
    .line 504
    new-instance v2, Lorg/json/JSONObject;

    .line 505
    .line 506
    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v3

    .line 510
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v2, v13, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 518
    .line 519
    invoke-static {v10}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->stable(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 524
    .line 525
    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 526
    .line 527
    .line 528
    move-result-object v3

    .line 529
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 530
    .line 531
    .line 532
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    move-object/from16 v4, v23

    .line 537
    .line 538
    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 543
    .line 544
    .line 545
    move-object/from16 v3, v19

    .line 546
    .line 547
    invoke-direct {v0, v1, v3, v2}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->save(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 548
    .line 549
    .line 550
    :cond_225
    return-void

    .line 551
    :cond_226
    const-string v0, "CMT_USERS_RECEIPT_CHANGED"

    .line 552
    .line 553
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    return-void

    .line 557
    :cond_22c
    const-string v0, "Required value was null."

    .line 558
    .line 559
    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    return-void
.end method


# virtual methods
.method public final allowPreWritePackageDrift$app(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RomProfile;ZLorg/json/JSONObject;Lorg/json/JSONObject;)Z
    .registers 17

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 14
    .line 15
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;

    .line 16
    .line 17
    const/4 v9, 0x0

    .line 18
    const/16 v10, 0xfee

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const-string v5, ""

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    move-object v1, p2

    .line 29
    invoke-direct/range {v0 .. v10}, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;-><init>(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;ZLjava/lang/Boolean;Lorg/json/JSONObject;I)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->crossedWriteBoundary:Z

    .line 41
    .line 42
    if-nez v0, :cond_5f

    .line 43
    .line 44
    iget-boolean p0, p0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->hasPreflightOk:Z

    .line 45
    .line 46
    if-nez p0, :cond_5f

    .line 47
    .line 48
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-static {p2, p0}, Lcom/xuannguyen/cmtoppo/core/HistoricalSessionPolicy;->isArchivedSpaceTrial(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_3f

    .line 62
    .line 63
    goto :goto_5f

    .line 64
    :cond_3f
    if-eqz p3, :cond_50

    .line 65
    .line 66
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;

    .line 67
    .line 68
    invoke-static {p4}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->hasDormantUser(Lorg/json/JSONObject;)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_5f

    .line 73
    .line 74
    invoke-static/range {p5 .. p5}, Lcom/xuannguyen/cmtoppo/core/OemDormantSecondary;->hasDormantUser(Lorg/json/JSONObject;)Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-eqz p0, :cond_50

    .line 79
    .line 80
    goto :goto_5f

    .line 81
    :cond_50
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->STOPPED_SECONDARY_TYPES:Ljava/util/Set;

    .line 82
    .line 83
    invoke-static {p4}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->structural(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-static/range {p5 .. p5}, Lcom/xuannguyen/cmtoppo/core/KeepUserPolicy;->structural(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    return p0

    .line 96
    :cond_5f
    :goto_5f
    const/4 p0, 0x0

    .line 97
    return p0
.end method

.method public final varargs command$app([Ljava/lang/String;)Ljava/lang/String;
    .registers 8

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance p0, Ljava/lang/ProcessBuilder;

    .line 5
    .line 6
    array-length v0, p1

    .line 7
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, [Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p0, v0}, Ljava/lang/ProcessBuilder;-><init>([Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/ProcessBuilder;->redirectErrorStream(Z)Ljava/lang/ProcessBuilder;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/ProcessBuilder;->start()Ljava/lang/Process;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain$$ExternalSyntheticLambda5;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p0, v0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain$$ExternalSyntheticLambda5;->f$0:Ljava/lang/Process;

    .line 31
    .line 32
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Ljava/util/concurrent/CompletableFuture;->supplyAsync(Ljava/util/function/Supplier;)Ljava/util/concurrent/CompletableFuture;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-wide/16 v1, 0x1e

    .line 40
    .line 41
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 42
    .line 43
    invoke-virtual {p0, v1, v2, v3}, Ljava/lang/Process;->waitFor(JLjava/util/concurrent/TimeUnit;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/4 v2, 0x0

    .line 48
    if-eqz v1, :cond_8c

    .line 49
    .line 50
    const-wide/16 v4, 0x5

    .line 51
    .line 52
    invoke-virtual {v0, v4, v5, v3}, Ljava/util/concurrent/CompletableFuture;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Ljava/lang/String;

    .line 57
    .line 58
    array-length v1, p1

    .line 59
    if-nez v1, :cond_3e

    .line 60
    .line 61
    move-object p1, v2

    .line 62
    goto :goto_41

    .line 63
    :cond_3e
    const/4 v1, 0x0

    .line 64
    aget-object p1, p1, v1

    .line 65
    .line 66
    :goto_41
    if-eqz p1, :cond_49

    .line 67
    .line 68
    const/16 v1, 0x2f

    .line 69
    .line 70
    invoke-static {p1, v1}, Lkotlin/text/StringsKt;->substringAfterLast$default(Ljava/lang/String;C)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    :cond_49
    if-nez v2, :cond_4d

    .line 75
    .line 76
    const-string v2, ""

    .line 77
    .line 78
    :cond_4d
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    const/high16 v1, 0x10000

    .line 83
    .line 84
    if-gt p1, v1, :cond_5c

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Process;->exitValue()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_5c

    .line 91
    .line 92
    return-object v0

    .line 93
    :cond_5c
    invoke-virtual {p0}, Ljava/lang/Process;->exitValue()I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    new-instance v0, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v1, "CMT_USERS_COMMAND_FAILED cmd="

    .line 104
    .line 105
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v1, " exit="

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string p0, " len="

    .line 120
    .line 121
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 132
    .line 133
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw p1

    .line 141
    :cond_8c
    invoke-virtual {p0}, Ljava/lang/Process;->destroyForcibly()Ljava/lang/Process;

    .line 142
    .line 143
    .line 144
    const-string p0, "CMT_USERS_COMMAND_UNKNOWN"

    .line 145
    .line 146
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    return-object v2
.end method

.method public final ownedLauncherComponent$app(Ljava/lang/String;)Landroid/content/ComponentName;
    .registers 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance p0, Landroid/content/ComponentName;

    .line 5
    .line 6
    const-string v0, "com.xuannguyen.cmtoppo.MainActivity"

    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final ownedLauncherTarget$app(Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string p0, "/com.xuannguyen.cmtoppo.MainActivity"

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final priorObserverApk$app(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Z
    .registers 9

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
    invoke-virtual {p2, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    const/4 v0, 0x0

    .line 15
    if-nez p0, :cond_b3

    .line 16
    .line 17
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->HEX64:Lkotlin/text/Regex;

    .line 18
    .line 19
    invoke-virtual {p0, p2}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_b3

    .line 24
    .line 25
    invoke-virtual {p0, p3}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_20

    .line 30
    .line 31
    goto/16 :goto_b3

    .line 32
    .line 33
    :cond_20
    new-instance p0, Ljava/io/File;

    .line 34
    .line 35
    const-string p3, "users.apk.sha.before-"

    .line 36
    .line 37
    invoke-virtual {p3, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {p0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v1, Ljava/io/File;

    .line 45
    .line 46
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 47
    .line 48
    invoke-virtual {p2, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {p3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-direct {v1, p1, p3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    filled-new-array {p0, v1}, [Ljava/io/File;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_50

    .line 79
    .line 80
    goto :goto_b3

    .line 81
    :cond_50
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    :cond_54
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_b3

    .line 90
    .line 91
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Ljava/io/File;

    .line 96
    .line 97
    const/4 p3, 0x1

    .line 98
    :try_start_61
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 103
    .line 104
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-static {v1, v2}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_99

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 115
    .line 116
    .line 117
    move-result-wide v1

    .line 118
    const-wide/16 v3, 0x40

    .line 119
    .line 120
    cmp-long v3, v3, v1

    .line 121
    .line 122
    if-gtz v3, :cond_99

    .line 123
    .line 124
    const-wide/16 v3, 0x81

    .line 125
    .line 126
    cmp-long v1, v1, v3

    .line 127
    .line 128
    if-gez v1, :cond_99

    .line 129
    .line 130
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 131
    .line 132
    invoke-static {p1, v1}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_99

    .line 149
    .line 150
    move p1, p3

    .line 151
    goto :goto_9a

    .line 152
    :catchall_97
    move-exception p1

    .line 153
    goto :goto_9f

    .line 154
    :cond_99
    move p1, v0

    .line 155
    :goto_9a
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 156
    .line 157
    .line 158
    move-result-object p1
    :try_end_9e
    .catchall {:try_start_61 .. :try_end_9e} :catchall_97

    .line 159
    goto :goto_a3

    .line 160
    :goto_9f
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    :goto_a3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 165
    .line 166
    instance-of v2, p1, Lkotlin/Result$Failure;

    .line 167
    .line 168
    if-eqz v2, :cond_aa

    .line 169
    .line 170
    move-object p1, v1

    .line 171
    :cond_aa
    check-cast p1, Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    if-eqz p1, :cond_54

    .line 178
    .line 179
    move v0, p3

    .line 180
    :cond_b3
    :goto_b3
    return v0
.end method

.method public final requireBindingAllowingPriorObserver$app(Ljava/io/File;Lorg/json/JSONObject;Lorg/json/JSONObject;)Z
    .registers 9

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
    const-string v0, "contractSha256"

    .line 11
    .line 12
    const-string v1, "planSha256"

    .line 13
    .line 14
    const-string v2, "session"

    .line 15
    .line 16
    const-string v3, "profileSha256"

    .line 17
    .line 18
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_1d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x0

    .line 35
    const-string v3, "CMT_USERS_SESSION_CHANGED"

    .line 36
    .line 37
    if-eqz v1, :cond_3f

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {p3, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3b

    .line 58
    .line 59
    goto :goto_1d

    .line 60
    :cond_3b
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return v2

    .line 64
    :cond_3f
    const-string v0, "probeApkSha256"

    .line 65
    .line 66
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p3, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_50

    .line 79
    .line 80
    return v2

    .line 81
    :cond_50
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p1, p2, p3}, Lcom/xuannguyen/cmtoppo/core/KeepUsersMain;->priorObserverApk$app(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-eqz p0, :cond_5e

    .line 92
    .line 93
    const/4 p0, 0x1

    .line 94
    return p0

    .line 95
    :cond_5e
    invoke-static {v3}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m$1(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    return v2
.end method
