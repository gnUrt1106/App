###### Class com.xuannguyen.cmtoppo.core.CoreEvent (com.xuannguyen.cmtoppo.core.CoreEvent)
.class public final Lcom/xuannguyen/cmtoppo/core/CoreEvent;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public done:J

.field public image:Ljava/lang/String;

.field public phase:Ljava/lang/String;

.field public pid:I

.field public time:J

.field public total:J


# virtual methods
.method public final displaySummary(ZZZ)Lcom/xuannguyen/cmtoppo/UiText;
    .registers 7

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p3, :cond_17

    .line 5
    .line 6
    const-string v2, "vivo_rf_upgrade_at"

    .line 7
    .line 8
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_17

    .line 13
    .line 14
    const p0, 0x7f0b0ab3

    .line 15
    .line 16
    .line 17
    new-array p1, v1, [Ljava/lang/Object;

    .line 18
    .line 19
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_17
    if-eqz p3, :cond_2b

    .line 25
    .line 26
    const-string p3, "vivo_rf_upgrade_done"

    .line 27
    .line 28
    invoke-static {v0, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-eqz p3, :cond_2b

    .line 33
    .line 34
    const p0, 0x7f0b0ab4

    .line 35
    .line 36
    .line 37
    new-array p1, v1, [Ljava/lang/Object;

    .line 38
    .line 39
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2b
    if-eqz p2, :cond_32

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->getLabel()Lcom/xuannguyen/cmtoppo/UiText;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_32
    if-nez p1, :cond_64

    .line 52
    .line 53
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->image:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-nez p2, :cond_5f

    .line 60
    .line 61
    const-string p2, "vivo_rf_autotune_stage"

    .line 62
    .line 63
    const-string p3, "vivo_cn_camera"

    .line 64
    .line 65
    filled-new-array {p2, p3}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-static {p2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_4f

    .line 78
    .line 79
    goto :goto_5f

    .line 80
    :cond_4f
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->getLabel()Lcom/xuannguyen/cmtoppo/UiText;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    const p1, 0x7f0b01a4

    .line 89
    .line 90
    .line 91
    invoke-static {p1, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_5f
    :goto_5f
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->getLabel()Lcom/xuannguyen/cmtoppo/UiText;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :cond_64
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    const p2, -0x33af5c83    # -5.4693364E7f

    .line 106
    .line 107
    .line 108
    if-eq p1, p2, :cond_9e

    .line 109
    .line 110
    const p2, -0xc6c02d4

    .line 111
    .line 112
    .line 113
    if-eq p1, p2, :cond_8b

    .line 114
    .line 115
    const p2, 0x5f8bf8dc

    .line 116
    .line 117
    .line 118
    if-eq p1, p2, :cond_78

    .line 119
    .line 120
    goto :goto_a6

    .line 121
    :cond_78
    const-string p1, "writing"

    .line 122
    .line 123
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-nez p1, :cond_81

    .line 128
    .line 129
    goto :goto_a6

    .line 130
    :cond_81
    const p0, 0x7f0b065c

    .line 131
    .line 132
    .line 133
    new-array p1, v1, [Ljava/lang/Object;

    .line 134
    .line 135
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :cond_8b
    const-string p1, "image_verified"

    .line 141
    .line 142
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-nez p1, :cond_94

    .line 147
    .line 148
    goto :goto_a6

    .line 149
    :cond_94
    const p0, 0x7f0b062f

    .line 150
    .line 151
    .line 152
    new-array p1, v1, [Ljava/lang/Object;

    .line 153
    .line 154
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    return-object p0

    .line 159
    :cond_9e
    const-string p1, "readback"

    .line 160
    .line 161
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    if-nez p1, :cond_ab

    .line 166
    .line 167
    :goto_a6
    invoke-virtual {p0}, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->getLabel()Lcom/xuannguyen/cmtoppo/UiText;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    return-object p0

    .line 172
    :cond_ab
    const p0, 0x7f0b065b

    .line 173
    .line 174
    .line 175
    new-array p1, v1, [Ljava/lang/Object;

    .line 176
    .line 177
    invoke-static {p0, p1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .registers 9

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_4

    .line 3
    .line 4
    return v0

    .line 5
    :cond_4
    instance-of v1, p1, Lcom/xuannguyen/cmtoppo/core/CoreEvent;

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
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/CoreEvent;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_17

    .line 22
    .line 23
    return v2

    .line 24
    :cond_17
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->image:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->image:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_22

    .line 33
    .line 34
    return v2

    .line 35
    :cond_22
    iget-wide v3, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->done:J

    .line 36
    .line 37
    iget-wide v5, p1, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->done:J

    .line 38
    .line 39
    cmp-long v1, v3, v5

    .line 40
    .line 41
    if-eqz v1, :cond_2b

    .line 42
    .line 43
    return v2

    .line 44
    :cond_2b
    iget-wide v3, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->total:J

    .line 45
    .line 46
    iget-wide v5, p1, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->total:J

    .line 47
    .line 48
    cmp-long v1, v3, v5

    .line 49
    .line 50
    if-eqz v1, :cond_34

    .line 51
    .line 52
    return v2

    .line 53
    :cond_34
    iget-wide v3, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->time:J

    .line 54
    .line 55
    iget-wide v5, p1, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->time:J

    .line 56
    .line 57
    cmp-long v1, v3, v5

    .line 58
    .line 59
    if-eqz v1, :cond_3d

    .line 60
    .line 61
    return v2

    .line 62
    :cond_3d
    iget p0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->pid:I

    .line 63
    .line 64
    iget p1, p1, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->pid:I

    .line 65
    .line 66
    if-eq p0, p1, :cond_44

    .line 67
    .line 68
    return v2

    .line 69
    :cond_44
    return v0
.end method

.method public final getDetail()Lcom/xuannguyen/cmtoppo/UiText;
    .registers 11

    .line 1
    iget-wide v0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->total:J

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->done:J

    .line 4
    .line 5
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    const/4 v5, 0x0

    .line 12
    sparse-switch v4, :sswitch_data_c0

    .line 13
    .line 14
    .line 15
    goto/16 :goto_a3

    .line 16
    .line 17
    :sswitch_10
    const-string v4, "writing"

    .line 18
    .line 19
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_66

    .line 24
    .line 25
    goto/16 :goto_a3

    .line 26
    .line 27
    :sswitch_1a
    const-string v4, "hashing"

    .line 28
    .line 29
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-nez p0, :cond_66

    .line 34
    .line 35
    goto/16 :goto_a3

    .line 36
    .line 37
    :sswitch_24
    const-string v4, "checking_resize_cow"

    .line 38
    .line 39
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_2e

    .line 44
    .line 45
    goto/16 :goto_a3

    .line 46
    .line 47
    :cond_2e
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    filled-new-array {p0, v0}, [Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const v0, 0x7f0b01a0

    .line 60
    .line 61
    .line 62
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :sswitch_42
    const-string v4, "checking_source"

    .line 68
    .line 69
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_ac

    .line 74
    .line 75
    goto :goto_a3

    .line 76
    :sswitch_4b
    const-string v4, "reading_source"

    .line 77
    .line 78
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-nez p0, :cond_66

    .line 83
    .line 84
    goto :goto_a3

    .line 85
    :sswitch_54
    const-string v4, "checking_images"

    .line 86
    .line 87
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-nez p0, :cond_ac

    .line 92
    .line 93
    goto :goto_a3

    .line 94
    :sswitch_5d
    const-string v4, "readback"

    .line 95
    .line 96
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-nez p0, :cond_66

    .line 101
    .line 102
    goto :goto_a3

    .line 103
    :cond_66
    long-to-double v2, v2

    .line 104
    const-wide v6, 0x412e848000000000L    # 1000000.0

    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    div-double v8, v2, v6

    .line 110
    .line 111
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    long-to-double v8, v0

    .line 116
    div-double/2addr v8, v6

    .line 117
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    const-wide/high16 v6, 0x4059000000000000L    # 100.0

    .line 122
    .line 123
    mul-double/2addr v2, v6

    .line 124
    const-wide/16 v6, 0x1

    .line 125
    .line 126
    cmp-long v8, v0, v6

    .line 127
    .line 128
    if-gez v8, :cond_82

    .line 129
    .line 130
    move-wide v0, v6

    .line 131
    :cond_82
    long-to-double v0, v0

    .line 132
    div-double/2addr v2, v0

    .line 133
    double-to-int v0, v2

    .line 134
    const/16 v1, 0x64

    .line 135
    .line 136
    invoke-static {v0, v5, v1}, Lkotlin/UnsignedKt;->coerceIn(III)I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    filled-new-array {p0, v4, v0}, [Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    const v0, 0x7f0b019c

    .line 149
    .line 150
    .line 151
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    return-object p0

    .line 156
    :sswitch_9b
    const-string v4, "verifying"

    .line 157
    .line 158
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result p0

    .line 162
    if-nez p0, :cond_ac

    .line 163
    .line 164
    :goto_a3
    new-instance p0, Lcom/xuannguyen/cmtoppo/UiText;

    .line 165
    .line 166
    const/16 v0, 0xf

    .line 167
    .line 168
    const/4 v1, 0x0

    .line 169
    invoke-direct {p0, v5, v1, v1, v0}, Lcom/xuannguyen/cmtoppo/UiText;-><init>(ILjava/util/List;Ljava/lang/String;I)V

    .line 170
    .line 171
    .line 172
    return-object p0

    .line 173
    :cond_ac
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    filled-new-array {p0, v0}, [Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    const v0, 0x7f0b01aa

    .line 186
    .line 187
    .line 188
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    return-object p0

    .line 193
    :sswitch_data_c0
    .sparse-switch
        -0x6514ef37 -> :sswitch_9b
        -0x33af5c83 -> :sswitch_5d
        -0x21261f83 -> :sswitch_54
        -0x1ec49ed2 -> :sswitch_4b
        -0xff039e0 -> :sswitch_42
        -0xae458fb -> :sswitch_24
        0x29939414 -> :sswitch_1a
        0x5f8bf8dc -> :sswitch_10
    .end sparse-switch
.end method

.method public final getLabel()Lcom/xuannguyen/cmtoppo/UiText;
    .registers 7

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->image:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const v2, 0x7f0b0aa2

    .line 10
    .line 11
    .line 12
    const v3, 0x7f0b010d

    .line 13
    .line 14
    .line 15
    const v4, 0x7f0b01b4

    .line 16
    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    sparse-switch v1, :sswitch_data_6a8

    .line 20
    .line 21
    .line 22
    goto/16 :goto_691

    .line 23
    .line 24
    :sswitch_17
    const-string v0, "sim_rollback"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_44d

    .line 31
    .line 32
    goto/16 :goto_691

    .line 33
    .line 34
    :sswitch_21
    const-string v0, "sim_restored"

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_44d

    .line 41
    .line 42
    goto/16 :goto_691

    .line 43
    .line 44
    :sswitch_2b
    const-string v1, "vivo_rf_autotune_stage"

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_35

    .line 51
    .line 52
    goto/16 :goto_691

    .line 53
    .line 54
    :cond_35
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    const v1, 0x7f0b0aad

    .line 59
    .line 60
    .line 61
    sparse-switch p0, :sswitch_data_7f6

    .line 62
    .line 63
    .line 64
    goto :goto_87

    .line 65
    :sswitch_40
    const-string p0, "s0_backup"

    .line 66
    .line 67
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-nez p0, :cond_49

    .line 72
    .line 73
    goto :goto_87

    .line 74
    :cond_49
    const v1, 0x7f0b0aac

    .line 75
    .line 76
    .line 77
    goto :goto_87

    .line 78
    :sswitch_4d
    const-string p0, "s2_lte_sweep"

    .line 79
    .line 80
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    goto :goto_87

    .line 85
    :sswitch_54
    const-string p0, "s6_done"

    .line 86
    .line 87
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-nez p0, :cond_5d

    .line 92
    .line 93
    goto :goto_87

    .line 94
    :cond_5d
    const v1, 0x7f0b0ab1

    .line 95
    .line 96
    .line 97
    goto :goto_87

    .line 98
    :sswitch_61
    const-string p0, "s4_nr_verify"

    .line 99
    .line 100
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-nez p0, :cond_6a

    .line 105
    .line 106
    goto :goto_87

    .line 107
    :cond_6a
    const v1, 0x7f0b0aaf

    .line 108
    .line 109
    .line 110
    goto :goto_87

    .line 111
    :sswitch_6e
    const-string p0, "s5_ab_gate"

    .line 112
    .line 113
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    if-nez p0, :cond_77

    .line 118
    .line 119
    goto :goto_87

    .line 120
    :cond_77
    const v1, 0x7f0b0ab0

    .line 121
    .line 122
    .line 123
    goto :goto_87

    .line 124
    :sswitch_7b
    const-string p0, "s3_nt00_cal"

    .line 125
    .line 126
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    if-nez p0, :cond_84

    .line 131
    .line 132
    goto :goto_87

    .line 133
    :cond_84
    const v1, 0x7f0b0aae

    .line 134
    .line 135
    .line 136
    :goto_87
    new-array p0, v5, [Ljava/lang/Object;

    .line 137
    .line 138
    invoke-static {v1, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :sswitch_8e
    const-string v0, "sim_recovery_required"

    .line 144
    .line 145
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-nez v0, :cond_98

    .line 150
    .line 151
    goto/16 :goto_691

    .line 152
    .line 153
    :cond_98
    const p0, 0x7f0b0057

    .line 154
    .line 155
    .line 156
    new-array v0, v5, [Ljava/lang/Object;

    .line 157
    .line 158
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :sswitch_a2
    const-string v0, "vivo_sm31_mint"

    .line 164
    .line 165
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-nez v0, :cond_ac

    .line 170
    .line 171
    goto/16 :goto_691

    .line 172
    .line 173
    :cond_ac
    const p0, 0x7f0b0ab9

    .line 174
    .line 175
    .line 176
    new-array v0, v5, [Ljava/lang/Object;

    .line 177
    .line 178
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0

    .line 183
    :sswitch_b6
    const-string v0, "vivo_sm31_done"

    .line 184
    .line 185
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_c0

    .line 190
    .line 191
    goto/16 :goto_691

    .line 192
    .line 193
    :cond_c0
    const p0, 0x7f0b0ab7

    .line 194
    .line 195
    .line 196
    new-array v0, v5, [Ljava/lang/Object;

    .line 197
    .line 198
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    return-object p0

    .line 203
    :sswitch_ca
    const-string v0, "reboot_requested"

    .line 204
    .line 205
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-nez v0, :cond_d4

    .line 210
    .line 211
    goto/16 :goto_691

    .line 212
    .line 213
    :cond_d4
    const p0, 0x7f0b01b1

    .line 214
    .line 215
    .line 216
    new-array v0, v5, [Ljava/lang/Object;

    .line 217
    .line 218
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    return-object p0

    .line 223
    :sswitch_de
    const-string v0, "writing"

    .line 224
    .line 225
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    if-nez v0, :cond_e8

    .line 230
    .line 231
    goto/16 :goto_691

    .line 232
    .line 233
    :cond_e8
    const p0, 0x7f0b01c0

    .line 234
    .line 235
    .line 236
    new-array v0, v5, [Ljava/lang/Object;

    .line 237
    .line 238
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    return-object p0

    .line 243
    :sswitch_f2
    const-string v0, "sim_rebooting"

    .line 244
    .line 245
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-nez v0, :cond_fc

    .line 250
    .line 251
    goto/16 :goto_691

    .line 252
    .line 253
    :cond_fc
    const p0, 0x7f0b0620

    .line 254
    .line 255
    .line 256
    new-array v0, v5, [Ljava/lang/Object;

    .line 257
    .line 258
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    return-object p0

    .line 263
    :sswitch_106
    const-string v0, "vivo_sm31_discover"

    .line 264
    .line 265
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    if-nez v0, :cond_110

    .line 270
    .line 271
    goto/16 :goto_691

    .line 272
    .line 273
    :cond_110
    const p0, 0x7f0b0ab6

    .line 274
    .line 275
    .line 276
    new-array v0, v5, [Ljava/lang/Object;

    .line 277
    .line 278
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    return-object p0

    .line 283
    :sswitch_11a
    const-string v0, "resize_verified"

    .line 284
    .line 285
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    if-nez v0, :cond_124

    .line 290
    .line 291
    goto/16 :goto_691

    .line 292
    .line 293
    :cond_124
    const p0, 0x7f0b01b3

    .line 294
    .line 295
    .line 296
    new-array v0, v5, [Ljava/lang/Object;

    .line 297
    .line 298
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    return-object p0

    .line 303
    :sswitch_12e
    const-string v0, "snapshot_cleanup_complete"

    .line 304
    .line 305
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    if-nez v0, :cond_138

    .line 310
    .line 311
    goto/16 :goto_691

    .line 312
    .line 313
    :cond_138
    const p0, 0x7f0b01b9

    .line 314
    .line 315
    .line 316
    new-array v0, v5, [Ljava/lang/Object;

    .line 317
    .line 318
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 319
    .line 320
    .line 321
    move-result-object p0

    .line 322
    return-object p0

    .line 323
    :sswitch_142
    const-string v0, "ota_restored"

    .line 324
    .line 325
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-nez v0, :cond_14c

    .line 330
    .line 331
    goto/16 :goto_691

    .line 332
    .line 333
    :cond_14c
    const p0, 0x7f0b01a9

    .line 334
    .line 335
    .line 336
    new-array v0, v5, [Ljava/lang/Object;

    .line 337
    .line 338
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 339
    .line 340
    .line 341
    move-result-object p0

    .line 342
    return-object p0

    .line 343
    :sswitch_156
    const-string v0, "root_probe_passed"

    .line 344
    .line 345
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    if-nez v0, :cond_160

    .line 350
    .line 351
    goto/16 :goto_691

    .line 352
    .line 353
    :cond_160
    const p0, 0x7f0b01b6

    .line 354
    .line 355
    .line 356
    new-array v0, v5, [Ljava/lang/Object;

    .line 357
    .line 358
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    return-object p0

    .line 363
    :sswitch_16a
    const-string v0, "installing_rescue"

    .line 364
    .line 365
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-nez v0, :cond_174

    .line 370
    .line 371
    goto/16 :goto_691

    .line 372
    .line 373
    :cond_174
    const p0, 0x7f0b01a6

    .line 374
    .line 375
    .line 376
    new-array v0, v5, [Ljava/lang/Object;

    .line 377
    .line 378
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 379
    .line 380
    .line 381
    move-result-object p0

    .line 382
    return-object p0

    .line 383
    :sswitch_17e
    const-string v0, "vivo_sm31_restore"

    .line 384
    .line 385
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    if-nez v0, :cond_188

    .line 390
    .line 391
    goto/16 :goto_691

    .line 392
    .line 393
    :cond_188
    const p0, 0x7f0b0abb

    .line 394
    .line 395
    .line 396
    new-array v0, v5, [Ljava/lang/Object;

    .line 397
    .line 398
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 399
    .line 400
    .line 401
    move-result-object p0

    .line 402
    return-object p0

    .line 403
    :sswitch_192
    const-string v0, "rescue_verified"

    .line 404
    .line 405
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    if-nez v0, :cond_19c

    .line 410
    .line 411
    goto/16 :goto_691

    .line 412
    .line 413
    :cond_19c
    const p0, 0x7f0b01b2

    .line 414
    .line 415
    .line 416
    new-array v0, v5, [Ljava/lang/Object;

    .line 417
    .line 418
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 419
    .line 420
    .line 421
    move-result-object p0

    .line 422
    return-object p0

    .line 423
    :sswitch_1a6
    const-string v0, "sim_building"

    .line 424
    .line 425
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    if-nez v0, :cond_1b0

    .line 430
    .line 431
    goto/16 :goto_691

    .line 432
    .line 433
    :cond_1b0
    const p0, 0x7f0b0623

    .line 434
    .line 435
    .line 436
    new-array v0, v5, [Ljava/lang/Object;

    .line 437
    .line 438
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 439
    .line 440
    .line 441
    move-result-object p0

    .line 442
    return-object p0

    .line 443
    :sswitch_1ba
    const-string v0, "preloader_verified"

    .line 444
    .line 445
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v0

    .line 449
    if-nez v0, :cond_1c4

    .line 450
    .line 451
    goto/16 :goto_691

    .line 452
    .line 453
    :cond_1c4
    const p0, 0x7f0b01ac

    .line 454
    .line 455
    .line 456
    new-array v0, v5, [Ljava/lang/Object;

    .line 457
    .line 458
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 459
    .line 460
    .line 461
    move-result-object p0

    .line 462
    return-object p0

    .line 463
    :sswitch_1ce
    const-string v0, "capacity_writing"

    .line 464
    .line 465
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v0

    .line 469
    if-nez v0, :cond_1d8

    .line 470
    .line 471
    goto/16 :goto_691

    .line 472
    .line 473
    :cond_1d8
    new-array p0, v5, [Ljava/lang/Object;

    .line 474
    .line 475
    invoke-static {v4, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 476
    .line 477
    .line 478
    move-result-object p0

    .line 479
    return-object p0

    .line 480
    :sswitch_1df
    const-string v0, "vivo_nv_backup_verified"

    .line 481
    .line 482
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    move-result v0

    .line 486
    if-nez v0, :cond_649

    .line 487
    .line 488
    goto/16 :goto_691

    .line 489
    .line 490
    :sswitch_1e9
    const-string v0, "ready_to_reboot"

    .line 491
    .line 492
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    if-nez v0, :cond_1f3

    .line 497
    .line 498
    goto/16 :goto_691

    .line 499
    .line 500
    :cond_1f3
    const p0, 0x7f0b01b0

    .line 501
    .line 502
    .line 503
    new-array v0, v5, [Ljava/lang/Object;

    .line 504
    .line 505
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 506
    .line 507
    .line 508
    move-result-object p0

    .line 509
    return-object p0

    .line 510
    :sswitch_1fd
    const-string v0, "hashing"

    .line 511
    .line 512
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-nez v0, :cond_207

    .line 517
    .line 518
    goto/16 :goto_691

    .line 519
    .line 520
    :cond_207
    const p0, 0x7f0b01a3

    .line 521
    .line 522
    .line 523
    new-array v0, v5, [Ljava/lang/Object;

    .line 524
    .line 525
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 526
    .line 527
    .line 528
    move-result-object p0

    .line 529
    return-object p0

    .line 530
    :sswitch_211
    const-string v0, "engine_cancelled"

    .line 531
    .line 532
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    if-nez v0, :cond_21b

    .line 537
    .line 538
    goto/16 :goto_691

    .line 539
    .line 540
    :cond_21b
    const p0, 0x7f0b0106

    .line 541
    .line 542
    .line 543
    new-array v0, v5, [Ljava/lang/Object;

    .line 544
    .line 545
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 546
    .line 547
    .line 548
    move-result-object p0

    .line 549
    return-object p0

    .line 550
    :sswitch_225
    const-string v0, "resume_verified"

    .line 551
    .line 552
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    move-result v0

    .line 556
    if-nez v0, :cond_22f

    .line 557
    .line 558
    goto/16 :goto_691

    .line 559
    .line 560
    :cond_22f
    const p0, 0x7f0b01b5

    .line 561
    .line 562
    .line 563
    new-array v0, v5, [Ljava/lang/Object;

    .line 564
    .line 565
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 566
    .line 567
    .line 568
    move-result-object p0

    .line 569
    return-object p0

    .line 570
    :sswitch_239
    const-string v0, "engine_cancel_releasing"

    .line 571
    .line 572
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    move-result v0

    .line 576
    if-nez v0, :cond_243

    .line 577
    .line 578
    goto/16 :goto_691

    .line 579
    .line 580
    :cond_243
    const p0, 0x7f0b0105

    .line 581
    .line 582
    .line 583
    new-array v0, v5, [Ljava/lang/Object;

    .line 584
    .line 585
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 586
    .line 587
    .line 588
    move-result-object p0

    .line 589
    return-object p0

    .line 590
    :sswitch_24d
    const-string v0, "vivo_done"

    .line 591
    .line 592
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v0

    .line 596
    if-nez v0, :cond_55b

    .line 597
    .line 598
    goto/16 :goto_691

    .line 599
    .line 600
    :sswitch_257
    const-string v0, "write_complete"

    .line 601
    .line 602
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 603
    .line 604
    .line 605
    move-result v0

    .line 606
    if-nez v0, :cond_261

    .line 607
    .line 608
    goto/16 :goto_691

    .line 609
    .line 610
    :cond_261
    const p0, 0x7f0b01bf

    .line 611
    .line 612
    .line 613
    new-array v0, v5, [Ljava/lang/Object;

    .line 614
    .line 615
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 616
    .line 617
    .line 618
    move-result-object p0

    .line 619
    return-object p0

    .line 620
    :sswitch_26b
    const-string v0, "sim_backup"

    .line 621
    .line 622
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    move-result v0

    .line 626
    if-nez v0, :cond_275

    .line 627
    .line 628
    goto/16 :goto_691

    .line 629
    .line 630
    :cond_275
    const p0, 0x7f0b0621

    .line 631
    .line 632
    .line 633
    new-array v0, v5, [Ljava/lang/Object;

    .line 634
    .line 635
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 636
    .line 637
    .line 638
    move-result-object p0

    .line 639
    return-object p0

    .line 640
    :sswitch_27f
    const-string v0, "finalized"

    .line 641
    .line 642
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 643
    .line 644
    .line 645
    move-result v0

    .line 646
    if-nez v0, :cond_289

    .line 647
    .line 648
    goto/16 :goto_691

    .line 649
    .line 650
    :cond_289
    const p0, 0x7f0b01a2

    .line 651
    .line 652
    .line 653
    new-array v0, v5, [Ljava/lang/Object;

    .line 654
    .line 655
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 656
    .line 657
    .line 658
    move-result-object p0

    .line 659
    return-object p0

    .line 660
    :sswitch_293
    const-string v0, "engine_activated"

    .line 661
    .line 662
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    move-result v0

    .line 666
    if-nez v0, :cond_29d

    .line 667
    .line 668
    goto/16 :goto_691

    .line 669
    .line 670
    :cond_29d
    const p0, 0x7f0b0100

    .line 671
    .line 672
    .line 673
    new-array v0, v5, [Ljava/lang/Object;

    .line 674
    .line 675
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 676
    .line 677
    .line 678
    move-result-object p0

    .line 679
    return-object p0

    .line 680
    :sswitch_2a7
    const-string v0, "sim_committing"

    .line 681
    .line 682
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 683
    .line 684
    .line 685
    move-result v0

    .line 686
    if-nez v0, :cond_2b1

    .line 687
    .line 688
    goto/16 :goto_691

    .line 689
    .line 690
    :cond_2b1
    const p0, 0x7f0b062a

    .line 691
    .line 692
    .line 693
    new-array v0, v5, [Ljava/lang/Object;

    .line 694
    .line 695
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 696
    .line 697
    .line 698
    move-result-object p0

    .line 699
    return-object p0

    .line 700
    :sswitch_2bb
    const-string v0, "vivo_post_fix_rf_upgrade"

    .line 701
    .line 702
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    move-result v0

    .line 706
    if-nez v0, :cond_69d

    .line 707
    .line 708
    goto/16 :goto_691

    .line 709
    .line 710
    :sswitch_2c5
    const-string v0, "activated"

    .line 711
    .line 712
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v0

    .line 716
    if-nez v0, :cond_2cf

    .line 717
    .line 718
    goto/16 :goto_691

    .line 719
    .line 720
    :cond_2cf
    const p0, 0x7f0b0197

    .line 721
    .line 722
    .line 723
    new-array v0, v5, [Ljava/lang/Object;

    .line 724
    .line 725
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 726
    .line 727
    .line 728
    move-result-object p0

    .line 729
    return-object p0

    .line 730
    :sswitch_2d9
    const-string v0, "session_ready"

    .line 731
    .line 732
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 733
    .line 734
    .line 735
    move-result v0

    .line 736
    if-nez v0, :cond_2e3

    .line 737
    .line 738
    goto/16 :goto_691

    .line 739
    .line 740
    :cond_2e3
    const p0, 0x7f0b01b7

    .line 741
    .line 742
    .line 743
    new-array v0, v5, [Ljava/lang/Object;

    .line 744
    .line 745
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 746
    .line 747
    .line 748
    move-result-object p0

    .line 749
    return-object p0

    .line 750
    :sswitch_2ed
    const-string v0, "vivo_update_engine"

    .line 751
    .line 752
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 753
    .line 754
    .line 755
    move-result v0

    .line 756
    if-nez v0, :cond_2f7

    .line 757
    .line 758
    goto/16 :goto_691

    .line 759
    .line 760
    :cond_2f7
    new-array p0, v5, [Ljava/lang/Object;

    .line 761
    .line 762
    invoke-static {v3, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 763
    .line 764
    .line 765
    move-result-object p0

    .line 766
    return-object p0

    .line 767
    :sswitch_2fe
    const-string v0, "verification_complete"

    .line 768
    .line 769
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 770
    .line 771
    .line 772
    move-result v0

    .line 773
    if-nez v0, :cond_308

    .line 774
    .line 775
    goto/16 :goto_691

    .line 776
    .line 777
    :cond_308
    const p0, 0x7f0b01bc

    .line 778
    .line 779
    .line 780
    new-array v0, v5, [Ljava/lang/Object;

    .line 781
    .line 782
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 783
    .line 784
    .line 785
    move-result-object p0

    .line 786
    return-object p0

    .line 787
    :sswitch_312
    const-string v0, "engine_installed"

    .line 788
    .line 789
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v0

    .line 793
    if-nez v0, :cond_31c

    .line 794
    .line 795
    goto/16 :goto_691

    .line 796
    .line 797
    :cond_31c
    const p0, 0x7f0b010c

    .line 798
    .line 799
    .line 800
    new-array v0, v5, [Ljava/lang/Object;

    .line 801
    .line 802
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 803
    .line 804
    .line 805
    move-result-object p0

    .line 806
    return-object p0

    .line 807
    :sswitch_326
    const-string v0, "resizing_super"

    .line 808
    .line 809
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 810
    .line 811
    .line 812
    move-result v0

    .line 813
    if-nez v0, :cond_330

    .line 814
    .line 815
    goto/16 :goto_691

    .line 816
    .line 817
    :cond_330
    new-array p0, v5, [Ljava/lang/Object;

    .line 818
    .line 819
    invoke-static {v4, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 820
    .line 821
    .line 822
    move-result-object p0

    .line 823
    return-object p0

    .line 824
    :sswitch_337
    const-string v0, "vivo_post_fix_local_prop"

    .line 825
    .line 826
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 827
    .line 828
    .line 829
    move-result v0

    .line 830
    if-nez v0, :cond_341

    .line 831
    .line 832
    goto/16 :goto_691

    .line 833
    .line 834
    :cond_341
    const p0, 0x7f0b0aa5

    .line 835
    .line 836
    .line 837
    new-array v0, v5, [Ljava/lang/Object;

    .line 838
    .line 839
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 840
    .line 841
    .line 842
    move-result-object p0

    .line 843
    return-object p0

    .line 844
    :sswitch_34b
    const-string v0, "sim_plan_ready"

    .line 845
    .line 846
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 847
    .line 848
    .line 849
    move-result v0

    .line 850
    if-nez v0, :cond_355

    .line 851
    .line 852
    goto/16 :goto_691

    .line 853
    .line 854
    :cond_355
    const p0, 0x7f0b0671

    .line 855
    .line 856
    .line 857
    new-array v0, v5, [Ljava/lang/Object;

    .line 858
    .line 859
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 860
    .line 861
    .line 862
    move-result-object p0

    .line 863
    return-object p0

    .line 864
    :sswitch_35f
    const-string v0, "preflight_complete"

    .line 865
    .line 866
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    move-result v0

    .line 870
    if-nez v0, :cond_369

    .line 871
    .line 872
    goto/16 :goto_691

    .line 873
    .line 874
    :cond_369
    const p0, 0x7f0b01ab

    .line 875
    .line 876
    .line 877
    new-array v0, v5, [Ljava/lang/Object;

    .line 878
    .line 879
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 880
    .line 881
    .line 882
    move-result-object p0

    .line 883
    return-object p0

    .line 884
    :sswitch_373
    const-string v1, "vivo_cn_camera"

    .line 885
    .line 886
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 887
    .line 888
    .line 889
    move-result v1

    .line 890
    if-nez v1, :cond_37d

    .line 891
    .line 892
    goto/16 :goto_691

    .line 893
    .line 894
    :cond_37d
    const-string p0, "verified"

    .line 895
    .line 896
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 897
    .line 898
    .line 899
    move-result p0

    .line 900
    if-eqz p0, :cond_386

    .line 901
    .line 902
    goto :goto_395

    .line 903
    :cond_386
    const-string p0, "rollback_"

    .line 904
    .line 905
    invoke-static {v0, p0, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 906
    .line 907
    .line 908
    move-result p0

    .line 909
    if-eqz p0, :cond_392

    .line 910
    .line 911
    const v2, 0x7f0b0aa3

    .line 912
    .line 913
    .line 914
    goto :goto_395

    .line 915
    :cond_392
    const v2, 0x7f0b0aa1

    .line 916
    .line 917
    .line 918
    :goto_395
    new-array p0, v5, [Ljava/lang/Object;

    .line 919
    .line 920
    invoke-static {v2, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 921
    .line 922
    .line 923
    move-result-object p0

    .line 924
    return-object p0

    .line 925
    :sswitch_39c
    const-string v0, "vivo_post_fix_reserved"

    .line 926
    .line 927
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 928
    .line 929
    .line 930
    move-result v0

    .line 931
    if-nez v0, :cond_3a6

    .line 932
    .line 933
    goto/16 :goto_691

    .line 934
    .line 935
    :cond_3a6
    const p0, 0x7f0b0aa7

    .line 936
    .line 937
    .line 938
    new-array v0, v5, [Ljava/lang/Object;

    .line 939
    .line 940
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 941
    .line 942
    .line 943
    move-result-object p0

    .line 944
    return-object p0

    .line 945
    :sswitch_3b0
    const-string v0, "checking_resize_cow"

    .line 946
    .line 947
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 948
    .line 949
    .line 950
    move-result v0

    .line 951
    if-nez v0, :cond_3ba

    .line 952
    .line 953
    goto/16 :goto_691

    .line 954
    .line 955
    :cond_3ba
    const p0, 0x7f0b019e

    .line 956
    .line 957
    .line 958
    new-array v0, v5, [Ljava/lang/Object;

    .line 959
    .line 960
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 961
    .line 962
    .line 963
    move-result-object p0

    .line 964
    return-object p0

    .line 965
    :sswitch_3c4
    const-string v0, "vivo_target_slot_verify"

    .line 966
    .line 967
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 968
    .line 969
    .line 970
    move-result v0

    .line 971
    if-nez v0, :cond_3ce

    .line 972
    .line 973
    goto/16 :goto_691

    .line 974
    .line 975
    :cond_3ce
    const p0, 0x7f0b0abd

    .line 976
    .line 977
    .line 978
    new-array v0, v5, [Ljava/lang/Object;

    .line 979
    .line 980
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 981
    .line 982
    .line 983
    move-result-object p0

    .line 984
    return-object p0

    .line 985
    :sswitch_3d8
    const-string v0, "art_deferred_to_target_boot"

    .line 986
    .line 987
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 988
    .line 989
    .line 990
    move-result v0

    .line 991
    if-nez v0, :cond_3e2

    .line 992
    .line 993
    goto/16 :goto_691

    .line 994
    .line 995
    :cond_3e2
    const p0, 0x7f0b0199

    .line 996
    .line 997
    .line 998
    new-array v0, v5, [Ljava/lang/Object;

    .line 999
    .line 1000
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1001
    .line 1002
    .line 1003
    move-result-object p0

    .line 1004
    return-object p0

    .line 1005
    :sswitch_3ec
    const-string v0, "image_verified"

    .line 1006
    .line 1007
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1008
    .line 1009
    .line 1010
    move-result v0

    .line 1011
    if-nez v0, :cond_3f6

    .line 1012
    .line 1013
    goto/16 :goto_691

    .line 1014
    .line 1015
    :cond_3f6
    const p0, 0x7f0b01a5

    .line 1016
    .line 1017
    .line 1018
    new-array v0, v5, [Ljava/lang/Object;

    .line 1019
    .line 1020
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1021
    .line 1022
    .line 1023
    move-result-object p0

    .line 1024
    return-object p0

    .line 1025
    :sswitch_400
    const-string v0, "vivo_post_fix_started"

    .line 1026
    .line 1027
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1028
    .line 1029
    .line 1030
    move-result v0

    .line 1031
    if-nez v0, :cond_4f7

    .line 1032
    .line 1033
    goto/16 :goto_691

    .line 1034
    .line 1035
    :sswitch_40a
    const-string v0, "checking_source"

    .line 1036
    .line 1037
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1038
    .line 1039
    .line 1040
    move-result v0

    .line 1041
    if-nez v0, :cond_414

    .line 1042
    .line 1043
    goto/16 :goto_691

    .line 1044
    .line 1045
    :cond_414
    const p0, 0x7f0b019f

    .line 1046
    .line 1047
    .line 1048
    new-array v0, v5, [Ljava/lang/Object;

    .line 1049
    .line 1050
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1051
    .line 1052
    .line 1053
    move-result-object p0

    .line 1054
    return-object p0

    .line 1055
    :sswitch_41e
    const-string v0, "vivo_sm31_purge"

    .line 1056
    .line 1057
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1058
    .line 1059
    .line 1060
    move-result v0

    .line 1061
    if-nez v0, :cond_428

    .line 1062
    .line 1063
    goto/16 :goto_691

    .line 1064
    .line 1065
    :cond_428
    const p0, 0x7f0b0aba

    .line 1066
    .line 1067
    .line 1068
    new-array v0, v5, [Ljava/lang/Object;

    .line 1069
    .line 1070
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1071
    .line 1072
    .line 1073
    move-result-object p0

    .line 1074
    return-object p0

    .line 1075
    :sswitch_432
    const-string v0, "vivo_cn_camera_done"

    .line 1076
    .line 1077
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1078
    .line 1079
    .line 1080
    move-result v0

    .line 1081
    if-nez v0, :cond_43c

    .line 1082
    .line 1083
    goto/16 :goto_691

    .line 1084
    .line 1085
    :cond_43c
    new-array p0, v5, [Ljava/lang/Object;

    .line 1086
    .line 1087
    invoke-static {v2, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1088
    .line 1089
    .line 1090
    move-result-object p0

    .line 1091
    return-object p0

    .line 1092
    :sswitch_443
    const-string v0, "sim_restoring"

    .line 1093
    .line 1094
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1095
    .line 1096
    .line 1097
    move-result v0

    .line 1098
    if-nez v0, :cond_44d

    .line 1099
    .line 1100
    goto/16 :goto_691

    .line 1101
    .line 1102
    :cond_44d
    const p0, 0x7f0b064c

    .line 1103
    .line 1104
    .line 1105
    new-array v0, v5, [Ljava/lang/Object;

    .line 1106
    .line 1107
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1108
    .line 1109
    .line 1110
    move-result-object p0

    .line 1111
    return-object p0

    .line 1112
    :sswitch_457
    const-string v0, "dry_run_passed"

    .line 1113
    .line 1114
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1115
    .line 1116
    .line 1117
    move-result v0

    .line 1118
    if-nez v0, :cond_461

    .line 1119
    .line 1120
    goto/16 :goto_691

    .line 1121
    .line 1122
    :cond_461
    const p0, 0x7f0b01a1

    .line 1123
    .line 1124
    .line 1125
    new-array v0, v5, [Ljava/lang/Object;

    .line 1126
    .line 1127
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1128
    .line 1129
    .line 1130
    move-result-object p0

    .line 1131
    return-object p0

    .line 1132
    :sswitch_46b
    const-string v0, "vivo_stage"

    .line 1133
    .line 1134
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1135
    .line 1136
    .line 1137
    move-result v0

    .line 1138
    if-nez v0, :cond_623

    .line 1139
    .line 1140
    goto/16 :goto_691

    .line 1141
    .line 1142
    :sswitch_475
    const-string v0, "target_quarantined"

    .line 1143
    .line 1144
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1145
    .line 1146
    .line 1147
    move-result v0

    .line 1148
    if-nez v0, :cond_47f

    .line 1149
    .line 1150
    goto/16 :goto_691

    .line 1151
    .line 1152
    :cond_47f
    const p0, 0x7f0b01ba

    .line 1153
    .line 1154
    .line 1155
    new-array v0, v5, [Ljava/lang/Object;

    .line 1156
    .line 1157
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1158
    .line 1159
    .line 1160
    move-result-object p0

    .line 1161
    return-object p0

    .line 1162
    :sswitch_489
    const-string v0, "sim_rollback_complete"

    .line 1163
    .line 1164
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1165
    .line 1166
    .line 1167
    move-result v0

    .line 1168
    if-nez v0, :cond_493

    .line 1169
    .line 1170
    goto/16 :goto_691

    .line 1171
    .line 1172
    :cond_493
    const p0, 0x7f0b064b

    .line 1173
    .line 1174
    .line 1175
    new-array v0, v5, [Ljava/lang/Object;

    .line 1176
    .line 1177
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1178
    .line 1179
    .line 1180
    move-result-object p0

    .line 1181
    return-object p0

    .line 1182
    :sswitch_49d
    const-string v0, "sim_bootchain"

    .line 1183
    .line 1184
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1185
    .line 1186
    .line 1187
    move-result v0

    .line 1188
    if-nez v0, :cond_4a7

    .line 1189
    .line 1190
    goto/16 :goto_691

    .line 1191
    .line 1192
    :cond_4a7
    const p0, 0x7f0b0622

    .line 1193
    .line 1194
    .line 1195
    new-array v0, v5, [Ljava/lang/Object;

    .line 1196
    .line 1197
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1198
    .line 1199
    .line 1200
    move-result-object p0

    .line 1201
    return-object p0

    .line 1202
    :sswitch_4b1
    const-string v0, "reading_source"

    .line 1203
    .line 1204
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1205
    .line 1206
    .line 1207
    move-result v0

    .line 1208
    if-nez v0, :cond_4bb

    .line 1209
    .line 1210
    goto/16 :goto_691

    .line 1211
    .line 1212
    :cond_4bb
    const p0, 0x7f0b01af

    .line 1213
    .line 1214
    .line 1215
    new-array v0, v5, [Ljava/lang/Object;

    .line 1216
    .line 1217
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1218
    .line 1219
    .line 1220
    move-result-object p0

    .line 1221
    return-object p0

    .line 1222
    :sswitch_4c5
    const-string v0, "checking_images"

    .line 1223
    .line 1224
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1225
    .line 1226
    .line 1227
    move-result v0

    .line 1228
    if-nez v0, :cond_4cf

    .line 1229
    .line 1230
    goto/16 :goto_691

    .line 1231
    .line 1232
    :cond_4cf
    const p0, 0x7f0b019d

    .line 1233
    .line 1234
    .line 1235
    new-array v0, v5, [Ljava/lang/Object;

    .line 1236
    .line 1237
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1238
    .line 1239
    .line 1240
    move-result-object p0

    .line 1241
    return-object p0

    .line 1242
    :sswitch_4d9
    const-string v0, "vivo_preload_stage2_done"

    .line 1243
    .line 1244
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1245
    .line 1246
    .line 1247
    move-result v0

    .line 1248
    if-nez v0, :cond_4e3

    .line 1249
    .line 1250
    goto/16 :goto_691

    .line 1251
    .line 1252
    :cond_4e3
    const p0, 0x7f0b0aaa

    .line 1253
    .line 1254
    .line 1255
    new-array v0, v5, [Ljava/lang/Object;

    .line 1256
    .line 1257
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1258
    .line 1259
    .line 1260
    move-result-object p0

    .line 1261
    return-object p0

    .line 1262
    :sswitch_4ed
    const-string v0, "vivo_post_fix"

    .line 1263
    .line 1264
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1265
    .line 1266
    .line 1267
    move-result v0

    .line 1268
    if-nez v0, :cond_4f7

    .line 1269
    .line 1270
    goto/16 :goto_691

    .line 1271
    .line 1272
    :cond_4f7
    const p0, 0x7f0b0aa8

    .line 1273
    .line 1274
    .line 1275
    new-array v0, v5, [Ljava/lang/Object;

    .line 1276
    .line 1277
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1278
    .line 1279
    .line 1280
    move-result-object p0

    .line 1281
    return-object p0

    .line 1282
    :sswitch_501
    const-string v0, "vivo_sm31_backup"

    .line 1283
    .line 1284
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1285
    .line 1286
    .line 1287
    move-result v0

    .line 1288
    if-nez v0, :cond_50b

    .line 1289
    .line 1290
    goto/16 :goto_691

    .line 1291
    .line 1292
    :cond_50b
    const p0, 0x7f0b0ab5

    .line 1293
    .line 1294
    .line 1295
    new-array v0, v5, [Ljava/lang/Object;

    .line 1296
    .line 1297
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1298
    .line 1299
    .line 1300
    move-result-object p0

    .line 1301
    return-object p0

    .line 1302
    :sswitch_515
    const-string v0, "ota_protected"

    .line 1303
    .line 1304
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1305
    .line 1306
    .line 1307
    move-result v0

    .line 1308
    if-nez v0, :cond_51f

    .line 1309
    .line 1310
    goto/16 :goto_691

    .line 1311
    .line 1312
    :cond_51f
    const p0, 0x7f0b01a8

    .line 1313
    .line 1314
    .line 1315
    new-array v0, v5, [Ljava/lang/Object;

    .line 1316
    .line 1317
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1318
    .line 1319
    .line 1320
    move-result-object p0

    .line 1321
    return-object p0

    .line 1322
    :sswitch_529
    const-string v0, "readback"

    .line 1323
    .line 1324
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1325
    .line 1326
    .line 1327
    move-result v0

    .line 1328
    if-nez v0, :cond_533

    .line 1329
    .line 1330
    goto/16 :goto_691

    .line 1331
    .line 1332
    :cond_533
    const p0, 0x7f0b01ae

    .line 1333
    .line 1334
    .line 1335
    new-array v0, v5, [Ljava/lang/Object;

    .line 1336
    .line 1337
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1338
    .line 1339
    .line 1340
    move-result-object p0

    .line 1341
    return-object p0

    .line 1342
    :sswitch_53d
    const-string v0, "engine_activating"

    .line 1343
    .line 1344
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1345
    .line 1346
    .line 1347
    move-result v0

    .line 1348
    if-nez v0, :cond_547

    .line 1349
    .line 1350
    goto/16 :goto_691

    .line 1351
    .line 1352
    :cond_547
    const p0, 0x7f0b0101

    .line 1353
    .line 1354
    .line 1355
    new-array v0, v5, [Ljava/lang/Object;

    .line 1356
    .line 1357
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1358
    .line 1359
    .line 1360
    move-result-object p0

    .line 1361
    return-object p0

    .line 1362
    :sswitch_551
    const-string v0, "vivo_post_fix_passed"

    .line 1363
    .line 1364
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1365
    .line 1366
    .line 1367
    move-result v0

    .line 1368
    if-nez v0, :cond_55b

    .line 1369
    .line 1370
    goto/16 :goto_691

    .line 1371
    .line 1372
    :cond_55b
    const p0, 0x7f0b0aa6

    .line 1373
    .line 1374
    .line 1375
    new-array v0, v5, [Ljava/lang/Object;

    .line 1376
    .line 1377
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1378
    .line 1379
    .line 1380
    move-result-object p0

    .line 1381
    return-object p0

    .line 1382
    :sswitch_565
    const-string v0, "engine_cancelling"

    .line 1383
    .line 1384
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1385
    .line 1386
    .line 1387
    move-result v0

    .line 1388
    if-nez v0, :cond_56f

    .line 1389
    .line 1390
    goto/16 :goto_691

    .line 1391
    .line 1392
    :cond_56f
    const p0, 0x7f0b0107

    .line 1393
    .line 1394
    .line 1395
    new-array v0, v5, [Ljava/lang/Object;

    .line 1396
    .line 1397
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1398
    .line 1399
    .line 1400
    move-result-object p0

    .line 1401
    return-object p0

    .line 1402
    :sswitch_579
    const-string v0, "vivo_preload_stage2"

    .line 1403
    .line 1404
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1405
    .line 1406
    .line 1407
    move-result v0

    .line 1408
    if-nez v0, :cond_583

    .line 1409
    .line 1410
    goto/16 :goto_691

    .line 1411
    .line 1412
    :cond_583
    const p0, 0x7f0b0aa9

    .line 1413
    .line 1414
    .line 1415
    new-array v0, v5, [Ljava/lang/Object;

    .line 1416
    .line 1417
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1418
    .line 1419
    .line 1420
    move-result-object p0

    .line 1421
    return-object p0

    .line 1422
    :sswitch_58d
    const-string v0, "snapshot_abi_passed"

    .line 1423
    .line 1424
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1425
    .line 1426
    .line 1427
    move-result v0

    .line 1428
    if-nez v0, :cond_597

    .line 1429
    .line 1430
    goto/16 :goto_691

    .line 1431
    .line 1432
    :cond_597
    const p0, 0x7f0b01b8

    .line 1433
    .line 1434
    .line 1435
    new-array v0, v5, [Ljava/lang/Object;

    .line 1436
    .line 1437
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1438
    .line 1439
    .line 1440
    move-result-object p0

    .line 1441
    return-object p0

    .line 1442
    :sswitch_5a1
    const-string v0, "apex_late_activation_ready"

    .line 1443
    .line 1444
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1445
    .line 1446
    .line 1447
    move-result v0

    .line 1448
    if-nez v0, :cond_5ab

    .line 1449
    .line 1450
    goto/16 :goto_691

    .line 1451
    .line 1452
    :cond_5ab
    const p0, 0x7f0b0198

    .line 1453
    .line 1454
    .line 1455
    new-array v0, v5, [Ljava/lang/Object;

    .line 1456
    .line 1457
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1458
    .line 1459
    .line 1460
    move-result-object p0

    .line 1461
    return-object p0

    .line 1462
    :sswitch_5b5
    const-string v0, "prepared"

    .line 1463
    .line 1464
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1465
    .line 1466
    .line 1467
    move-result v0

    .line 1468
    if-nez v0, :cond_5bf

    .line 1469
    .line 1470
    goto/16 :goto_691

    .line 1471
    .line 1472
    :cond_5bf
    const p0, 0x7f0b01ad

    .line 1473
    .line 1474
    .line 1475
    new-array v0, v5, [Ljava/lang/Object;

    .line 1476
    .line 1477
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1478
    .line 1479
    .line 1480
    move-result-object p0

    .line 1481
    return-object p0

    .line 1482
    :sswitch_5c9
    const-string v0, "art_preparing"

    .line 1483
    .line 1484
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1485
    .line 1486
    .line 1487
    move-result v0

    .line 1488
    if-nez v0, :cond_5d3

    .line 1489
    .line 1490
    goto/16 :goto_691

    .line 1491
    .line 1492
    :cond_5d3
    const p0, 0x7f0b019b

    .line 1493
    .line 1494
    .line 1495
    new-array v0, v5, [Ljava/lang/Object;

    .line 1496
    .line 1497
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1498
    .line 1499
    .line 1500
    move-result-object p0

    .line 1501
    return-object p0

    .line 1502
    :sswitch_5dd
    const-string v0, "art_prepared"

    .line 1503
    .line 1504
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1505
    .line 1506
    .line 1507
    move-result v0

    .line 1508
    if-nez v0, :cond_5e7

    .line 1509
    .line 1510
    goto/16 :goto_691

    .line 1511
    .line 1512
    :cond_5e7
    const p0, 0x7f0b019a

    .line 1513
    .line 1514
    .line 1515
    new-array v0, v5, [Ljava/lang/Object;

    .line 1516
    .line 1517
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1518
    .line 1519
    .line 1520
    move-result-object p0

    .line 1521
    return-object p0

    .line 1522
    :sswitch_5f1
    const-string v0, "vivo_rf_upgrade_done"

    .line 1523
    .line 1524
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1525
    .line 1526
    .line 1527
    move-result v0

    .line 1528
    if-nez v0, :cond_5fb

    .line 1529
    .line 1530
    goto/16 :goto_691

    .line 1531
    .line 1532
    :cond_5fb
    const p0, 0x7f0b0ab2

    .line 1533
    .line 1534
    .line 1535
    new-array v0, v5, [Ljava/lang/Object;

    .line 1536
    .line 1537
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1538
    .line 1539
    .line 1540
    move-result-object p0

    .line 1541
    return-object p0

    .line 1542
    :sswitch_605
    const-string v0, "engine_verifying"

    .line 1543
    .line 1544
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1545
    .line 1546
    .line 1547
    move-result v0

    .line 1548
    if-nez v0, :cond_60f

    .line 1549
    .line 1550
    goto/16 :goto_691

    .line 1551
    .line 1552
    :cond_60f
    const p0, 0x7f0b011a

    .line 1553
    .line 1554
    .line 1555
    new-array v0, v5, [Ljava/lang/Object;

    .line 1556
    .line 1557
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1558
    .line 1559
    .line 1560
    move-result-object p0

    .line 1561
    return-object p0

    .line 1562
    :sswitch_619
    const-string v0, "vivo_staging"

    .line 1563
    .line 1564
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1565
    .line 1566
    .line 1567
    move-result v0

    .line 1568
    if-nez v0, :cond_623

    .line 1569
    .line 1570
    goto/16 :goto_691

    .line 1571
    .line 1572
    :cond_623
    const p0, 0x7f0b0abc

    .line 1573
    .line 1574
    .line 1575
    new-array v0, v5, [Ljava/lang/Object;

    .line 1576
    .line 1577
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1578
    .line 1579
    .line 1580
    move-result-object p0

    .line 1581
    return-object p0

    .line 1582
    :sswitch_62d
    const-string v0, "verifying"

    .line 1583
    .line 1584
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1585
    .line 1586
    .line 1587
    move-result v0

    .line 1588
    if-nez v0, :cond_636

    .line 1589
    .line 1590
    goto :goto_691

    .line 1591
    :cond_636
    const p0, 0x7f0b01bd

    .line 1592
    .line 1593
    .line 1594
    new-array v0, v5, [Ljava/lang/Object;

    .line 1595
    .line 1596
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1597
    .line 1598
    .line 1599
    move-result-object p0

    .line 1600
    return-object p0

    .line 1601
    :sswitch_640
    const-string v0, "vivo_nv_backup"

    .line 1602
    .line 1603
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1604
    .line 1605
    .line 1606
    move-result v0

    .line 1607
    if-nez v0, :cond_649

    .line 1608
    .line 1609
    goto :goto_691

    .line 1610
    :cond_649
    const p0, 0x7f0b0aa4

    .line 1611
    .line 1612
    .line 1613
    new-array v0, v5, [Ljava/lang/Object;

    .line 1614
    .line 1615
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1616
    .line 1617
    .line 1618
    move-result-object p0

    .line 1619
    return-object p0

    .line 1620
    :sswitch_653
    const-string v0, "vivo_sm31_md1_wait"

    .line 1621
    .line 1622
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1623
    .line 1624
    .line 1625
    move-result v0

    .line 1626
    if-nez v0, :cond_65c

    .line 1627
    .line 1628
    goto :goto_691

    .line 1629
    :cond_65c
    const p0, 0x7f0b0ab8

    .line 1630
    .line 1631
    .line 1632
    new-array v0, v5, [Ljava/lang/Object;

    .line 1633
    .line 1634
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1635
    .line 1636
    .line 1637
    move-result-object p0

    .line 1638
    return-object p0

    .line 1639
    :sswitch_666
    const-string v0, "wipe_scheduled"

    .line 1640
    .line 1641
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1642
    .line 1643
    .line 1644
    move-result v0

    .line 1645
    if-nez v0, :cond_66f

    .line 1646
    .line 1647
    goto :goto_691

    .line 1648
    :cond_66f
    const p0, 0x7f0b01be

    .line 1649
    .line 1650
    .line 1651
    new-array v0, v5, [Ljava/lang/Object;

    .line 1652
    .line 1653
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1654
    .line 1655
    .line 1656
    move-result-object p0

    .line 1657
    return-object p0

    .line 1658
    :sswitch_679
    const-string v0, "engine_installing"

    .line 1659
    .line 1660
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1661
    .line 1662
    .line 1663
    move-result v0

    .line 1664
    if-nez v0, :cond_682

    .line 1665
    .line 1666
    goto :goto_691

    .line 1667
    :cond_682
    new-array p0, v5, [Ljava/lang/Object;

    .line 1668
    .line 1669
    invoke-static {v3, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1670
    .line 1671
    .line 1672
    move-result-object p0

    .line 1673
    return-object p0

    .line 1674
    :sswitch_689
    const-string v0, "vivo_rf_upgrade_at"

    .line 1675
    .line 1676
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1677
    .line 1678
    .line 1679
    move-result v0

    .line 1680
    if-nez v0, :cond_69d

    .line 1681
    .line 1682
    :goto_691
    const v0, 0x7f0b01bb

    .line 1683
    .line 1684
    .line 1685
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 1686
    .line 1687
    .line 1688
    move-result-object p0

    .line 1689
    invoke-static {v0, p0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1690
    .line 1691
    .line 1692
    move-result-object p0

    .line 1693
    return-object p0

    .line 1694
    :cond_69d
    const p0, 0x7f0b0aab

    .line 1695
    .line 1696
    .line 1697
    new-array v0, v5, [Ljava/lang/Object;

    .line 1698
    .line 1699
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 1700
    .line 1701
    .line 1702
    move-result-object p0

    .line 1703
    return-object p0

    .line 1704
    nop

    .line 1705
    :sswitch_data_6a8
    .sparse-switch
        -0x7d921e32 -> :sswitch_689
        -0x7921797c -> :sswitch_679
        -0x748a014b -> :sswitch_666
        -0x7406c312 -> :sswitch_653
        -0x6857dbba -> :sswitch_640
        -0x6514ef37 -> :sswitch_62d
        -0x63547058 -> :sswitch_619
        -0x627664f4 -> :sswitch_605
        -0x618201a3 -> :sswitch_5f1
        -0x5d70b567 -> :sswitch_5dd
        -0x50a5e6d8 -> :sswitch_5c9
        -0x4c446bc3 -> :sswitch_5b5
        -0x4b0195aa -> :sswitch_5a1
        -0x4a43927e -> :sswitch_58d
        -0x43bd3c23 -> :sswitch_579
        -0x3e303073 -> :sswitch_565
        -0x381edcba -> :sswitch_551
        -0x3522c0f3 -> :sswitch_53d
        -0x33af5c83 -> :sswitch_529
        -0x2b0e1db5 -> :sswitch_515
        -0x29e0696a -> :sswitch_501
        -0x27f285d7 -> :sswitch_4ed
        -0x2378055c -> :sswitch_4d9
        -0x21261f83 -> :sswitch_4c5
        -0x1ec49ed2 -> :sswitch_4b1
        -0x1e678659 -> :sswitch_49d
        -0x1cee5d34 -> :sswitch_489
        -0x1c42c9b8 -> :sswitch_475
        -0x1bcece55 -> :sswitch_46b
        -0x1656c848 -> :sswitch_457
        -0x14a5a59d -> :sswitch_443
        -0x13f5d185 -> :sswitch_432
        -0x110f5aa9 -> :sswitch_41e
        -0xff039e0 -> :sswitch_40a
        -0xd9bd795 -> :sswitch_400
        -0xc6c02d4 -> :sswitch_3ec
        -0xbe78c60 -> :sswitch_3d8
        -0xae56d61 -> :sswitch_3c4
        -0xae458fb -> :sswitch_3b0
        -0x93e5f82 -> :sswitch_39c
        -0x498ba5a -> :sswitch_373
        -0x2ecd0db -> :sswitch_35f
        -0x14cfe8b -> :sswitch_34b
        0xa77f8d -> :sswitch_337
        0x42c562d -> :sswitch_326
        0x459c1bd -> :sswitch_312
        0x8143add -> :sswitch_2fe
        0x93c6c25 -> :sswitch_2ed
        0xbdff6ba -> :sswitch_2d9
        0xc2ec9d1 -> :sswitch_2c5
        0xdb4f2e7 -> :sswitch_2bb
        0xea1050d -> :sswitch_2a7
        0xecd5414 -> :sswitch_293
        0x1536a806 -> :sswitch_27f
        0x161fe62a -> :sswitch_26b
        0x16937599 -> :sswitch_257
        0x17d9ab35 -> :sswitch_24d
        0x196f2bdc -> :sswitch_239
        0x1e216a9a -> :sswitch_225
        0x1f06b394 -> :sswitch_211
        0x29939414 -> :sswitch_1fd
        0x2bf41a4d -> :sswitch_1e9
        0x33da9aa1 -> :sswitch_1df
        0x35755a57 -> :sswitch_1ce
        0x383dd871 -> :sswitch_1ba
        0x39ff091c -> :sswitch_1a6
        0x3ac95ff4 -> :sswitch_192
        0x43efcc3a -> :sswitch_17e
        0x4459c86b -> :sswitch_16a
        0x46b2c81c -> :sswitch_156
        0x4ed04159 -> :sswitch_142
        0x4eea918f -> :sswitch_12e
        0x516abdf3 -> :sswitch_11a
        0x5e62b3bd -> :sswitch_106
        0x5f8918b5 -> :sswitch_f2
        0x5f8bf8dc -> :sswitch_de
        0x6681ff54 -> :sswitch_ca
        0x6ac86956 -> :sswitch_b6
        0x6acc6a36 -> :sswitch_a2
        0x72fb53a1 -> :sswitch_8e
        0x758c1f7e -> :sswitch_2b
        0x7b3475fe -> :sswitch_21
        0x7fc9f54c -> :sswitch_17
    .end sparse-switch

    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    :sswitch_data_7f6
    .sparse-switch
        -0x7d6f226c -> :sswitch_7b
        -0x4c6526f4 -> :sswitch_6e
        -0x3d3f394a -> :sswitch_61
        0x24fc2c1e -> :sswitch_54
        0x571e49ea -> :sswitch_4d
        0x6326ba24 -> :sswitch_40
    .end sparse-switch
.end method

.method public final hashCode()I
    .registers 5

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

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
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->image:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->done:J

    .line 17
    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(JII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->total:J

    .line 23
    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(JII)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-wide v2, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->time:J

    .line 29
    .line 30
    invoke-static {v2, v3, v0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(JII)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget p0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->pid:I

    .line 35
    .line 36
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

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
    .registers 12

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->phase:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->image:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->done:J

    .line 6
    .line 7
    iget-wide v4, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->total:J

    .line 8
    .line 9
    iget-wide v6, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->time:J

    .line 10
    .line 11
    iget p0, p0, Lcom/xuannguyen/cmtoppo/core/CoreEvent;->pid:I

    .line 12
    .line 13
    const-string v8, ", image="

    .line 14
    .line 15
    const-string v9, ", done="

    .line 16
    .line 17
    const-string v10, "CoreEvent(phase="

    .line 18
    .line 19
    invoke-static {v10, v0, v8, v1, v9}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", total="

    .line 27
    .line 28
    const-string v2, ", time="

    .line 29
    .line 30
    invoke-static {v0, v1, v4, v5, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", pid="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p0, ")"

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method
