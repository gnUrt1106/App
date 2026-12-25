###### Class com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt$$ExternalSyntheticLambda289 (com.xuannguyen.cmtoppo.ui.UeWorkflowUiKt$$ExternalSyntheticLambda289)
.class public final synthetic Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f$0:Ljava/lang/String;

.field public synthetic f$1:J

.field public synthetic f$10:Ljava/lang/String;

.field public synthetic f$11:Lkotlin/jvm/functions/Function2;

.field public synthetic f$2:Lcom/xuannguyen/cmtoppo/ui/WorkflowState;

.field public synthetic f$3:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

.field public synthetic f$4:Z

.field public synthetic f$5:Z

.field public synthetic f$6:Landroid/content/Context;

.field public synthetic f$7:Lkotlin/jvm/functions/Function1;

.field public synthetic f$8:Ljava/lang/String;

.field public synthetic f$9:Z


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 74

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$0:Ljava/lang/String;

    .line 4
    .line 5
    move-object v3, v1

    .line 6
    iget-wide v1, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$1:J

    .line 7
    .line 8
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$2:Lcom/xuannguyen/cmtoppo/ui/WorkflowState;

    .line 9
    .line 10
    iget-object v7, v4, Lcom/xuannguyen/cmtoppo/ui/WorkflowState;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 11
    .line 12
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$3:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 13
    .line 14
    iget-boolean v9, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$4:Z

    .line 15
    .line 16
    iget-boolean v10, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$5:Z

    .line 17
    .line 18
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$6:Landroid/content/Context;

    .line 19
    .line 20
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$7:Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    iget-object v13, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$8:Ljava/lang/String;

    .line 23
    .line 24
    iget-boolean v4, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$9:Z

    .line 25
    .line 26
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$10:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda289;->f$11:Lkotlin/jvm/functions/Function2;

    .line 29
    .line 30
    move-object/from16 v6, p1

    .line 31
    .line 32
    check-cast v6, Landroidx/compose/runtime/Composer;

    .line 33
    .line 34
    move-object/from16 v14, p2

    .line 35
    .line 36
    check-cast v14, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v14

    .line 42
    and-int/lit8 v15, v14, 0x3

    .line 43
    .line 44
    move-object/from16 p0, v0

    .line 45
    .line 46
    const/4 v0, 0x2

    .line 47
    move-object/from16 v36, v3

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    move-object/from16 v35, v5

    .line 51
    .line 52
    if-eq v15, v0, :cond_37

    .line 53
    .line 54
    move v0, v3

    .line 55
    goto :goto_38

    .line 56
    :cond_37
    const/4 v0, 0x0

    .line 57
    :goto_38
    and-int/2addr v14, v3

    .line 58
    check-cast v6, Landroidx/compose/runtime/ComposerImpl;

    .line 59
    .line 60
    invoke-virtual {v6, v0, v14}, Landroidx/compose/runtime/ComposerImpl;->shouldExecute(ZI)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_78c

    .line 65
    .line 66
    const/high16 v0, 0x41800000    # 16.0f

    .line 67
    .line 68
    sget-object v14, Landroidx/compose/ui/Modifier$Companion;->$$INSTANCE:Landroidx/compose/ui/Modifier$Companion;

    .line 69
    .line 70
    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/OffsetKt;->padding-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const/high16 v59, 0x41400000    # 12.0f

    .line 75
    .line 76
    invoke-static/range {v59 .. v59}, Landroidx/compose/foundation/layout/OffsetKt;->spacedBy-0680j_4(F)Landroidx/compose/foundation/layout/Arrangement$SpacedAligned;

    .line 77
    .line 78
    .line 79
    move-result-object v15

    .line 80
    sget-object v3, Landroidx/compose/ui/Alignment$Companion;->Start:Landroidx/compose/ui/BiasAlignment$Horizontal;

    .line 81
    .line 82
    const/4 v5, 0x6

    .line 83
    invoke-static {v15, v3, v6, v5}, Landroidx/compose/foundation/layout/ColumnKt;->columnMeasurePolicy(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/BiasAlignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/ColumnMeasurePolicy;

    .line 84
    .line 85
    .line 86
    move-result-object v15

    .line 87
    move-wide/from16 v60, v1

    .line 88
    .line 89
    iget-wide v1, v6, Landroidx/compose/runtime/ComposerImpl;->compositeKeyHashCode:J

    .line 90
    .line 91
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->currentCompositionLocalScope()Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-static {v6, v0}, Landroidx/compose/ui/AbsoluteAlignment;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sget-object v16, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    .line 104
    .line 105
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    sget-object v5, Landroidx/compose/ui/node/ComposeUiNode$Companion;->Constructor:Landroidx/compose/ui/node/LayoutNode$Companion$Constructor$1;

    .line 109
    .line 110
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->startReusableNode()V

    .line 111
    .line 112
    .line 113
    move/from16 v16, v1

    .line 114
    .line 115
    iget-boolean v1, v6, Landroidx/compose/runtime/ComposerImpl;->inserting:Z

    .line 116
    .line 117
    if-eqz v1, :cond_7a

    .line 118
    .line 119
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->createNode(Lkotlin/jvm/functions/Function0;)V

    .line 120
    .line 121
    .line 122
    goto :goto_7d

    .line 123
    :cond_7a
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->useNode()V

    .line 124
    .line 125
    .line 126
    :goto_7d
    sget-object v1, Landroidx/compose/ui/node/ComposeUiNode$Companion;->SetMeasurePolicy:Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;

    .line 127
    .line 128
    invoke-static {v6, v15, v1}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 129
    .line 130
    .line 131
    sget-object v15, Landroidx/compose/ui/node/ComposeUiNode$Companion;->SetResolvedCompositionLocals:Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;

    .line 132
    .line 133
    invoke-static {v6, v2, v15}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 134
    .line 135
    .line 136
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    move/from16 v63, v10

    .line 141
    .line 142
    sget-object v10, Landroidx/compose/ui/node/ComposeUiNode$Companion;->SetCompositeKeyHash:Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;

    .line 143
    .line 144
    invoke-static {v6, v2, v10}, Landroidx/compose/runtime/Updater;->init-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    .line 145
    .line 146
    .line 147
    sget-object v2, Landroidx/compose/ui/node/ComposeUiNode$Companion;->ApplyOnDeactivatedNodeAssertion:Landroidx/compose/ui/node/OwnerSnapshotObserver$onCommitAffectingLayout$1;

    .line 148
    .line 149
    invoke-static {v6, v2}, Landroidx/compose/runtime/Updater;->reconcile-impl(Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V

    .line 150
    .line 151
    .line 152
    move-object/from16 v64, v12

    .line 153
    .line 154
    sget-object v12, Landroidx/compose/ui/node/ComposeUiNode$Companion;->SetModifier:Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;

    .line 155
    .line 156
    invoke-static {v6, v0, v12}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 157
    .line 158
    .line 159
    const/high16 v0, 0x40000000    # 2.0f

    .line 160
    .line 161
    invoke-static {v0}, Landroidx/compose/foundation/layout/OffsetKt;->spacedBy-0680j_4(F)Landroidx/compose/foundation/layout/Arrangement$SpacedAligned;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    move/from16 v65, v4

    .line 166
    .line 167
    const/4 v4, 0x6

    .line 168
    invoke-static {v0, v3, v6, v4}, Landroidx/compose/foundation/layout/ColumnKt;->columnMeasurePolicy(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/BiasAlignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/ColumnMeasurePolicy;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    move-object/from16 v62, v5

    .line 173
    .line 174
    iget-wide v4, v6, Landroidx/compose/runtime/ComposerImpl;->compositeKeyHashCode:J

    .line 175
    .line 176
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->currentCompositionLocalScope()Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    move-object/from16 v66, v3

    .line 185
    .line 186
    invoke-static {v6, v14}, Landroidx/compose/ui/AbsoluteAlignment;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->startReusableNode()V

    .line 191
    .line 192
    .line 193
    move-object/from16 v16, v13

    .line 194
    .line 195
    iget-boolean v13, v6, Landroidx/compose/runtime/ComposerImpl;->inserting:Z

    .line 196
    .line 197
    if-eqz v13, :cond_cc

    .line 198
    .line 199
    move-object/from16 v13, v62

    .line 200
    .line 201
    invoke-virtual {v6, v13}, Landroidx/compose/runtime/ComposerImpl;->createNode(Lkotlin/jvm/functions/Function0;)V

    .line 202
    .line 203
    .line 204
    goto :goto_d1

    .line 205
    :cond_cc
    move-object/from16 v13, v62

    .line 206
    .line 207
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->useNode()V

    .line 208
    .line 209
    .line 210
    :goto_d1
    invoke-static {v6, v0, v1}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 211
    .line 212
    .line 213
    invoke-static {v6, v5, v15}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v4, v6, v10, v6, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILandroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/OwnerSnapshotObserver$onCommitAffectingLayout$1;)V

    .line 217
    .line 218
    .line 219
    invoke-static {v6, v3, v12}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v6}, Landroidx/compose/material3/ButtonKt;->getTypography(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    iget-object v0, v0, Landroidx/compose/material3/Typography;->bodySmall:Landroidx/compose/ui/text/TextStyle;

    .line 227
    .line 228
    sget-wide v39, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->Muted:J

    .line 229
    .line 230
    const/16 v33, 0x0

    .line 231
    .line 232
    const v34, 0x1fffa

    .line 233
    .line 234
    .line 235
    move-object v3, v14

    .line 236
    const/4 v14, 0x0

    .line 237
    const-wide/16 v17, 0x0

    .line 238
    .line 239
    const/16 v19, 0x0

    .line 240
    .line 241
    const/16 v20, 0x0

    .line 242
    .line 243
    const-wide/16 v21, 0x0

    .line 244
    .line 245
    const/16 v23, 0x0

    .line 246
    .line 247
    const-wide/16 v24, 0x0

    .line 248
    .line 249
    const/16 v26, 0x0

    .line 250
    .line 251
    const/16 v27, 0x0

    .line 252
    .line 253
    const/16 v28, 0x0

    .line 254
    .line 255
    const/16 v29, 0x0

    .line 256
    .line 257
    const/16 v32, 0x180

    .line 258
    .line 259
    move-object/from16 v30, v0

    .line 260
    .line 261
    move-object v4, v3

    .line 262
    move-object/from16 v31, v6

    .line 263
    .line 264
    move-object v0, v13

    .line 265
    move-object v3, v15

    .line 266
    move-object/from16 v13, v16

    .line 267
    .line 268
    move-wide/from16 v15, v39

    .line 269
    .line 270
    invoke-static/range {v13 .. v34}, Landroidx/compose/material3/TextKt;->Text-Nvy7gAk(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextAlign;JIZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V

    .line 271
    .line 272
    .line 273
    move-wide/from16 v67, v15

    .line 274
    .line 275
    const/high16 v13, 0x3f800000    # 1.0f

    .line 276
    .line 277
    invoke-static {v4, v13}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxWidth(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    sget-object v14, Landroidx/compose/foundation/layout/OffsetKt;->SpaceBetween:Landroidx/compose/foundation/layout/BoxScopeInstance;

    .line 282
    .line 283
    sget-object v15, Landroidx/compose/ui/Alignment$Companion;->CenterVertically:Landroidx/compose/ui/BiasAlignment$Vertical;

    .line 284
    .line 285
    const/16 v13, 0x36

    .line 286
    .line 287
    invoke-static {v14, v15, v6, v13}, Landroidx/compose/foundation/layout/RowKt;->rowMeasurePolicy(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/BiasAlignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/RowMeasurePolicy;

    .line 288
    .line 289
    .line 290
    move-result-object v14

    .line 291
    move-object/from16 v16, v14

    .line 292
    .line 293
    iget-wide v13, v6, Landroidx/compose/runtime/ComposerImpl;->compositeKeyHashCode:J

    .line 294
    .line 295
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 296
    .line 297
    .line 298
    move-result v13

    .line 299
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->currentCompositionLocalScope()Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;

    .line 300
    .line 301
    .line 302
    move-result-object v14

    .line 303
    invoke-static {v6, v5}, Landroidx/compose/ui/AbsoluteAlignment;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->startReusableNode()V

    .line 308
    .line 309
    .line 310
    move-object/from16 v69, v4

    .line 311
    .line 312
    iget-boolean v4, v6, Landroidx/compose/runtime/ComposerImpl;->inserting:Z

    .line 313
    .line 314
    if-eqz v4, :cond_141

    .line 315
    .line 316
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/ComposerImpl;->createNode(Lkotlin/jvm/functions/Function0;)V

    .line 317
    .line 318
    .line 319
    :goto_13e
    move-object/from16 v4, v16

    .line 320
    .line 321
    goto :goto_145

    .line 322
    :cond_141
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->useNode()V

    .line 323
    .line 324
    .line 325
    goto :goto_13e

    .line 326
    :goto_145
    invoke-static {v6, v4, v1}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 327
    .line 328
    .line 329
    invoke-static {v6, v14, v3}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 330
    .line 331
    .line 332
    invoke-static {v13, v6, v10, v6, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILandroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/OwnerSnapshotObserver$onCommitAffectingLayout$1;)V

    .line 333
    .line 334
    .line 335
    invoke-static {v6, v5, v12}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 336
    .line 337
    .line 338
    if-nez v65, :cond_1a6

    .line 339
    .line 340
    const v4, -0x3dab5d21

    .line 341
    .line 342
    .line 343
    invoke-virtual {v6, v4}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 344
    .line 345
    .line 346
    const v4, 0x7f0b05d0

    .line 347
    .line 348
    .line 349
    invoke-static {v4, v6}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v37

    .line 353
    invoke-static {}, Landroidx/compose/foundation/layout/RowScope;->weight$default()Landroidx/compose/ui/Modifier;

    .line 354
    .line 355
    .line 356
    move-result-object v16

    .line 357
    const/16 v20, 0x0

    .line 358
    .line 359
    const/16 v21, 0xb

    .line 360
    .line 361
    const/16 v17, 0x0

    .line 362
    .line 363
    const/16 v18, 0x0

    .line 364
    .line 365
    const/high16 v19, 0x41000000    # 8.0f

    .line 366
    .line 367
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/OffsetKt;->padding-qDBjuR0$default(Landroidx/compose/ui/Modifier;FFFFI)Landroidx/compose/ui/Modifier;

    .line 368
    .line 369
    .line 370
    move-result-object v38

    .line 371
    invoke-static {v6}, Landroidx/compose/material3/ButtonKt;->getTypography(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;

    .line 372
    .line 373
    .line 374
    move-result-object v4

    .line 375
    iget-object v4, v4, Landroidx/compose/material3/Typography;->titleMedium:Landroidx/compose/ui/text/TextStyle;

    .line 376
    .line 377
    sget-wide v39, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->Ink:J

    .line 378
    .line 379
    const/16 v57, 0x0

    .line 380
    .line 381
    const v58, 0x1fff8

    .line 382
    .line 383
    .line 384
    const-wide/16 v41, 0x0

    .line 385
    .line 386
    const/16 v43, 0x0

    .line 387
    .line 388
    const/16 v44, 0x0

    .line 389
    .line 390
    const-wide/16 v45, 0x0

    .line 391
    .line 392
    const/16 v47, 0x0

    .line 393
    .line 394
    const-wide/16 v48, 0x0

    .line 395
    .line 396
    const/16 v50, 0x0

    .line 397
    .line 398
    const/16 v51, 0x0

    .line 399
    .line 400
    const/16 v52, 0x0

    .line 401
    .line 402
    const/16 v53, 0x0

    .line 403
    .line 404
    const/16 v56, 0x180

    .line 405
    .line 406
    move-object/from16 v54, v4

    .line 407
    .line 408
    move-object/from16 v55, v6

    .line 409
    .line 410
    invoke-static/range {v37 .. v58}, Landroidx/compose/material3/TextKt;->Text-Nvy7gAk(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextAlign;JIZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V

    .line 411
    .line 412
    .line 413
    move-object/from16 v4, v55

    .line 414
    .line 415
    const/4 v5, 0x0

    .line 416
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 417
    .line 418
    .line 419
    move-object v13, v15

    .line 420
    move-object/from16 v14, v35

    .line 421
    .line 422
    goto :goto_1fd

    .line 423
    :cond_1a6
    move-object v4, v6

    .line 424
    const/4 v5, 0x0

    .line 425
    const v6, -0x3da85e5d

    .line 426
    .line 427
    .line 428
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 429
    .line 430
    .line 431
    if-nez v35, :cond_1bd

    .line 432
    .line 433
    const v6, -0x3da7c35e

    .line 434
    .line 435
    .line 436
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 440
    .line 441
    .line 442
    move-object v13, v15

    .line 443
    move-object/from16 v14, v35

    .line 444
    .line 445
    goto :goto_1fa

    .line 446
    :cond_1bd
    const v5, -0x3da7c35d

    .line 447
    .line 448
    .line 449
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 450
    .line 451
    .line 452
    invoke-static {v4}, Landroidx/compose/material3/ButtonKt;->getTypography(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    iget-object v5, v5, Landroidx/compose/material3/Typography;->headlineSmall:Landroidx/compose/ui/text/TextStyle;

    .line 457
    .line 458
    sget-object v6, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt;->Tabular:Landroidx/compose/ui/text/TextStyle;

    .line 459
    .line 460
    invoke-virtual {v5, v6}, Landroidx/compose/ui/text/TextStyle;->merge(Landroidx/compose/ui/text/TextStyle;)Landroidx/compose/ui/text/TextStyle;

    .line 461
    .line 462
    .line 463
    move-result-object v31

    .line 464
    sget-wide v16, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->Ink:J

    .line 465
    .line 466
    const/16 v34, 0x6c00

    .line 467
    .line 468
    move-object/from16 v14, v35

    .line 469
    .line 470
    const v35, 0x19ffa

    .line 471
    .line 472
    .line 473
    move-object v5, v15

    .line 474
    const/4 v15, 0x0

    .line 475
    const-wide/16 v18, 0x0

    .line 476
    .line 477
    const/16 v20, 0x0

    .line 478
    .line 479
    const/16 v21, 0x0

    .line 480
    .line 481
    const-wide/16 v22, 0x0

    .line 482
    .line 483
    const/16 v24, 0x0

    .line 484
    .line 485
    const-wide/16 v25, 0x0

    .line 486
    .line 487
    const/16 v27, 0x0

    .line 488
    .line 489
    const/16 v28, 0x0

    .line 490
    .line 491
    const/16 v29, 0x1

    .line 492
    .line 493
    const/16 v30, 0x0

    .line 494
    .line 495
    const/16 v33, 0x180

    .line 496
    .line 497
    move-object/from16 v32, v4

    .line 498
    .line 499
    move-object v13, v5

    .line 500
    invoke-static/range {v14 .. v35}, Landroidx/compose/material3/TextKt;->Text-Nvy7gAk(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextAlign;JIZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V

    .line 501
    .line 502
    .line 503
    const/4 v5, 0x0

    .line 504
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 505
    .line 506
    .line 507
    :goto_1fa
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 508
    .line 509
    .line 510
    :goto_1fd
    if-nez v65, :cond_23c

    .line 511
    .line 512
    if-eqz v14, :cond_23c

    .line 513
    .line 514
    const v5, -0x3da48baf

    .line 515
    .line 516
    .line 517
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 518
    .line 519
    .line 520
    invoke-static {v4}, Landroidx/compose/material3/ButtonKt;->getTypography(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;

    .line 521
    .line 522
    .line 523
    move-result-object v5

    .line 524
    iget-object v5, v5, Landroidx/compose/material3/Typography;->titleMedium:Landroidx/compose/ui/text/TextStyle;

    .line 525
    .line 526
    sget-object v6, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt;->Tabular:Landroidx/compose/ui/text/TextStyle;

    .line 527
    .line 528
    invoke-virtual {v5, v6}, Landroidx/compose/ui/text/TextStyle;->merge(Landroidx/compose/ui/text/TextStyle;)Landroidx/compose/ui/text/TextStyle;

    .line 529
    .line 530
    .line 531
    move-result-object v31

    .line 532
    sget-wide v16, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->Ink:J

    .line 533
    .line 534
    const/16 v34, 0x6c00

    .line 535
    .line 536
    const v35, 0x19ffa

    .line 537
    .line 538
    .line 539
    const/4 v15, 0x0

    .line 540
    const-wide/16 v18, 0x0

    .line 541
    .line 542
    const/16 v20, 0x0

    .line 543
    .line 544
    const/16 v21, 0x0

    .line 545
    .line 546
    const-wide/16 v22, 0x0

    .line 547
    .line 548
    const/16 v24, 0x0

    .line 549
    .line 550
    const-wide/16 v25, 0x0

    .line 551
    .line 552
    const/16 v27, 0x0

    .line 553
    .line 554
    const/16 v28, 0x0

    .line 555
    .line 556
    const/16 v29, 0x1

    .line 557
    .line 558
    const/16 v30, 0x0

    .line 559
    .line 560
    const/16 v33, 0x180

    .line 561
    .line 562
    move-object/from16 v32, v4

    .line 563
    .line 564
    invoke-static/range {v14 .. v35}, Landroidx/compose/material3/TextKt;->Text-Nvy7gAk(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextAlign;JIZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V

    .line 565
    .line 566
    .line 567
    const/4 v5, 0x0

    .line 568
    :goto_237
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 569
    .line 570
    .line 571
    const/4 v6, 0x1

    .line 572
    goto :goto_244

    .line 573
    :cond_23c
    const/4 v5, 0x0

    .line 574
    const v6, -0x57736981

    .line 575
    .line 576
    .line 577
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 578
    .line 579
    .line 580
    goto :goto_237

    .line 581
    :goto_244
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 585
    .line 586
    .line 587
    move v14, v5

    .line 588
    const/4 v5, 0x0

    .line 589
    move v15, v6

    .line 590
    const/4 v6, 0x4

    .line 591
    move-object/from16 v16, v3

    .line 592
    .line 593
    const/4 v3, 0x0

    .line 594
    move-object v15, v0

    .line 595
    move-object/from16 p2, v10

    .line 596
    .line 597
    move-object/from16 v22, v11

    .line 598
    .line 599
    move-object/from16 p1, v12

    .line 600
    .line 601
    move v10, v14

    .line 602
    move-object/from16 v11, v16

    .line 603
    .line 604
    move-object/from16 v0, v36

    .line 605
    .line 606
    move-object/from16 v70, v69

    .line 607
    .line 608
    move-object v14, v1

    .line 609
    move-object v12, v2

    .line 610
    move-wide/from16 v1, v60

    .line 611
    .line 612
    invoke-static/range {v0 .. v6}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->Notice-3IgeMak(Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getSuperSync()Z

    .line 616
    .line 617
    .line 618
    move-result v0

    .line 619
    const v1, 0x705661e5

    .line 620
    .line 621
    .line 622
    if-eqz v0, :cond_2ae

    .line 623
    .line 624
    if-nez v8, :cond_2ae

    .line 625
    .line 626
    const v0, -0x75d600bf

    .line 627
    .line 628
    .line 629
    invoke-virtual {v4, v0}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 630
    .line 631
    .line 632
    const v0, 0x7f0b06fb

    .line 633
    .line 634
    .line 635
    invoke-static {v0, v4}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v37

    .line 639
    invoke-static {v4}, Landroidx/compose/material3/ButtonKt;->getTypography(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;

    .line 640
    .line 641
    .line 642
    move-result-object v0

    .line 643
    iget-object v0, v0, Landroidx/compose/material3/Typography;->bodySmall:Landroidx/compose/ui/text/TextStyle;

    .line 644
    .line 645
    const/16 v57, 0x0

    .line 646
    .line 647
    const v58, 0x1fffa

    .line 648
    .line 649
    .line 650
    const/16 v38, 0x0

    .line 651
    .line 652
    const-wide/16 v41, 0x0

    .line 653
    .line 654
    const/16 v43, 0x0

    .line 655
    .line 656
    const/16 v44, 0x0

    .line 657
    .line 658
    const-wide/16 v45, 0x0

    .line 659
    .line 660
    const/16 v47, 0x0

    .line 661
    .line 662
    const-wide/16 v48, 0x0

    .line 663
    .line 664
    const/16 v50, 0x0

    .line 665
    .line 666
    const/16 v51, 0x0

    .line 667
    .line 668
    const/16 v52, 0x0

    .line 669
    .line 670
    const/16 v53, 0x0

    .line 671
    .line 672
    const/16 v56, 0x180

    .line 673
    .line 674
    move-object/from16 v54, v0

    .line 675
    .line 676
    move-object/from16 v55, v4

    .line 677
    .line 678
    move-wide/from16 v39, v67

    .line 679
    .line 680
    invoke-static/range {v37 .. v58}, Landroidx/compose/material3/TextKt;->Text-Nvy7gAk(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextAlign;JIZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V

    .line 681
    .line 682
    .line 683
    :goto_2aa
    invoke-virtual {v4, v10}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 684
    .line 685
    .line 686
    goto :goto_2b4

    .line 687
    :cond_2ae
    move-wide/from16 v39, v67

    .line 688
    .line 689
    invoke-virtual {v4, v1}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 690
    .line 691
    .line 692
    goto :goto_2aa

    .line 693
    :goto_2b4
    if-eqz v8, :cond_2f5

    .line 694
    .line 695
    iget-object v0, v8, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->discountReason:Ljava/lang/String;

    .line 696
    .line 697
    const-string v2, "prior_activation_free"

    .line 698
    .line 699
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 700
    .line 701
    .line 702
    move-result v0

    .line 703
    if-eqz v0, :cond_2f5

    .line 704
    .line 705
    iget-wide v2, v8, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->amount:J

    .line 706
    .line 707
    const-wide/16 v5, 0x0

    .line 708
    .line 709
    cmp-long v0, v2, v5

    .line 710
    .line 711
    if-nez v0, :cond_2f5

    .line 712
    .line 713
    const v0, -0x75d0dcb3

    .line 714
    .line 715
    .line 716
    invoke-virtual {v4, v0}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 717
    .line 718
    .line 719
    iget-object v0, v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;->flow:Ljava/lang/String;

    .line 720
    .line 721
    invoke-static {v0, v9}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->priorActivationFreeBadgeRes(Ljava/lang/String;Z)I

    .line 722
    .line 723
    .line 724
    move-result v0

    .line 725
    invoke-static {v0, v4}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v0

    .line 729
    sget-wide v16, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->Success:J

    .line 730
    .line 731
    const-string v2, "prior_activation_free_badge"

    .line 732
    .line 733
    move-object/from16 v3, v70

    .line 734
    .line 735
    invoke-static {v3, v2}, Landroidx/compose/ui/platform/TestTagKt;->testTag(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;

    .line 736
    .line 737
    .line 738
    move-result-object v18

    .line 739
    const/16 v20, 0x1b0

    .line 740
    .line 741
    const/16 v21, 0x0

    .line 742
    .line 743
    move-object/from16 v19, v4

    .line 744
    .line 745
    move-object v2, v15

    .line 746
    move-object v15, v0

    .line 747
    move-object/from16 v0, v66

    .line 748
    .line 749
    invoke-static/range {v15 .. v21}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->Notice-3IgeMak(Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    .line 750
    .line 751
    .line 752
    invoke-virtual {v4, v10}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 753
    .line 754
    .line 755
    move-object/from16 v25, v2

    .line 756
    .line 757
    goto :goto_359

    .line 758
    :cond_2f5
    move-object v2, v15

    .line 759
    move-object/from16 v0, v66

    .line 760
    .line 761
    move-object/from16 v3, v70

    .line 762
    .line 763
    if-nez v9, :cond_352

    .line 764
    .line 765
    if-eqz v8, :cond_352

    .line 766
    .line 767
    iget-wide v5, v8, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->amount:J

    .line 768
    .line 769
    move-object/from16 v25, v2

    .line 770
    .line 771
    iget-wide v1, v8, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->baseAmount:J

    .line 772
    .line 773
    iget-object v15, v8, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->discountReason:Ljava/lang/String;

    .line 774
    .line 775
    const-string v7, "returning_device"

    .line 776
    .line 777
    invoke-virtual {v15, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 778
    .line 779
    .line 780
    move-result v7

    .line 781
    if-eqz v7, :cond_34e

    .line 782
    .line 783
    cmp-long v7, v1, v5

    .line 784
    .line 785
    if-lez v7, :cond_34e

    .line 786
    .line 787
    const v7, -0x75cb29a4

    .line 788
    .line 789
    .line 790
    invoke-virtual {v4, v7}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 791
    .line 792
    .line 793
    invoke-static {v4}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt;->displayLocale(Landroidx/compose/runtime/Composer;)Ljava/util/Locale;

    .line 794
    .line 795
    .line 796
    move-result-object v7

    .line 797
    invoke-static {v7}, Ljava/text/NumberFormat;->getIntegerInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 798
    .line 799
    .line 800
    move-result-object v7

    .line 801
    invoke-virtual {v7, v5, v6}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v5

    .line 805
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 806
    .line 807
    .line 808
    invoke-virtual {v7, v1, v2}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v1

    .line 812
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 813
    .line 814
    .line 815
    filled-new-array {v5, v1}, [Ljava/lang/Object;

    .line 816
    .line 817
    .line 818
    move-result-object v1

    .line 819
    const v2, 0x7f0b04ba

    .line 820
    .line 821
    .line 822
    invoke-static {v2, v1, v4}, Landroidx/compose/ui/unit/DpKt;->stringResource(I[Ljava/lang/Object;Landroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v15

    .line 826
    sget-wide v16, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->Success:J

    .line 827
    .line 828
    const-string v1, "returning_discount_badge"

    .line 829
    .line 830
    invoke-static {v3, v1}, Landroidx/compose/ui/platform/TestTagKt;->testTag(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;

    .line 831
    .line 832
    .line 833
    move-result-object v18

    .line 834
    const/16 v20, 0x1b0

    .line 835
    .line 836
    const/16 v21, 0x0

    .line 837
    .line 838
    move-object/from16 v19, v4

    .line 839
    .line 840
    invoke-static/range {v15 .. v21}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->Notice-3IgeMak(Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    .line 841
    .line 842
    .line 843
    :goto_34a
    invoke-virtual {v4, v10}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 844
    .line 845
    .line 846
    goto :goto_359

    .line 847
    :cond_34e
    const v7, 0x705661e5

    .line 848
    .line 849
    .line 850
    goto :goto_355

    .line 851
    :cond_352
    move-object/from16 v25, v2

    .line 852
    .line 853
    move v7, v1

    .line 854
    :goto_355
    invoke-virtual {v4, v7}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 855
    .line 856
    .line 857
    goto :goto_34a

    .line 858
    :goto_359
    if-eqz v63, :cond_71d

    .line 859
    .line 860
    if-eqz v8, :cond_71d

    .line 861
    .line 862
    iget-object v2, v8, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->ctvApproveUrl:Ljava/lang/String;

    .line 863
    .line 864
    iget-object v5, v8, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->deviceCode:Ljava/lang/String;

    .line 865
    .line 866
    const v6, -0x75c2bfa0

    .line 867
    .line 868
    .line 869
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 870
    .line 871
    .line 872
    iget-object v6, v8, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestCode:Ljava/lang/String;

    .line 873
    .line 874
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 875
    .line 876
    .line 877
    move-result v6

    .line 878
    sget-object v15, Landroidx/compose/runtime/Composer$Companion;->Empty:Landroidx/compose/runtime/NeverEqualPolicy;

    .line 879
    .line 880
    if-nez v6, :cond_65e

    .line 881
    .line 882
    const v6, -0x75c25d8a

    .line 883
    .line 884
    .line 885
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 886
    .line 887
    .line 888
    if-nez v9, :cond_5c5

    .line 889
    .line 890
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 891
    .line 892
    .line 893
    move-result v6

    .line 894
    if-nez v6, :cond_5c5

    .line 895
    .line 896
    const v6, -0x75c21428

    .line 897
    .line 898
    .line 899
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 900
    .line 901
    .line 902
    invoke-virtual {v4, v2}, Landroidx/compose/runtime/ComposerImpl;->changed(Ljava/lang/Object;)Z

    .line 903
    .line 904
    .line 905
    move-result v6

    .line 906
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->rememberedValue()Ljava/lang/Object;

    .line 907
    .line 908
    .line 909
    move-result-object v7

    .line 910
    if-nez v6, :cond_391

    .line 911
    .line 912
    if-ne v7, v15, :cond_39a

    .line 913
    .line 914
    :cond_391
    sget-object v6, Lcom/xuannguyen/cmtoppo/ui/QrCode;->SPECS:Ljava/util/List;

    .line 915
    .line 916
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/ui/QrCode;->bitmap$default(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 917
    .line 918
    .line 919
    move-result-object v7

    .line 920
    invoke-virtual {v4, v7}, Landroidx/compose/runtime/ComposerImpl;->updateRememberedValue(Ljava/lang/Object;)V

    .line 921
    .line 922
    .line 923
    :cond_39a
    check-cast v7, Landroid/graphics/Bitmap;

    .line 924
    .line 925
    const-string v2, "ctv_open_bot"

    .line 926
    .line 927
    if-eqz v7, :cond_56d

    .line 928
    .line 929
    const v1, -0x75bfe94e

    .line 930
    .line 931
    .line 932
    invoke-virtual {v4, v1}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 933
    .line 934
    .line 935
    const/high16 v1, 0x3f800000    # 1.0f

    .line 936
    .line 937
    invoke-static {v3, v1}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxWidth(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    .line 938
    .line 939
    .line 940
    move-result-object v10

    .line 941
    invoke-static/range {v59 .. v59}, Landroidx/compose/foundation/layout/OffsetKt;->spacedBy-0680j_4(F)Landroidx/compose/foundation/layout/Arrangement$SpacedAligned;

    .line 942
    .line 943
    .line 944
    move-result-object v1

    .line 945
    const/16 v6, 0x36

    .line 946
    .line 947
    invoke-static {v1, v13, v4, v6}, Landroidx/compose/foundation/layout/RowKt;->rowMeasurePolicy(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/BiasAlignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/RowMeasurePolicy;

    .line 948
    .line 949
    .line 950
    move-result-object v1

    .line 951
    move-object v13, v5

    .line 952
    iget-wide v5, v4, Landroidx/compose/runtime/ComposerImpl;->compositeKeyHashCode:J

    .line 953
    .line 954
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 955
    .line 956
    .line 957
    move-result v5

    .line 958
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->currentCompositionLocalScope()Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;

    .line 959
    .line 960
    .line 961
    move-result-object v6

    .line 962
    invoke-static {v4, v10}, Landroidx/compose/ui/AbsoluteAlignment;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 963
    .line 964
    .line 965
    move-result-object v10

    .line 966
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->startReusableNode()V

    .line 967
    .line 968
    .line 969
    move/from16 v29, v9

    .line 970
    .line 971
    iget-boolean v9, v4, Landroidx/compose/runtime/ComposerImpl;->inserting:Z

    .line 972
    .line 973
    if-eqz v9, :cond_3d4

    .line 974
    .line 975
    move-object/from16 v9, v25

    .line 976
    .line 977
    invoke-virtual {v4, v9}, Landroidx/compose/runtime/ComposerImpl;->createNode(Lkotlin/jvm/functions/Function0;)V

    .line 978
    .line 979
    .line 980
    goto :goto_3d9

    .line 981
    :cond_3d4
    move-object/from16 v9, v25

    .line 982
    .line 983
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->useNode()V

    .line 984
    .line 985
    .line 986
    :goto_3d9
    invoke-static {v4, v1, v14}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 987
    .line 988
    .line 989
    invoke-static {v4, v6, v11}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 990
    .line 991
    .line 992
    move-object/from16 v1, p2

    .line 993
    .line 994
    invoke-static {v5, v4, v1, v4, v12}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILandroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/OwnerSnapshotObserver$onCommitAffectingLayout$1;)V

    .line 995
    .line 996
    .line 997
    move-object/from16 v5, p1

    .line 998
    .line 999
    invoke-static {v4, v10, v5}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1000
    .line 1001
    .line 1002
    invoke-static {}, Landroidx/compose/foundation/layout/RowScope;->weight$default()Landroidx/compose/ui/Modifier;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v6

    .line 1006
    const/high16 v10, 0x41000000    # 8.0f

    .line 1007
    .line 1008
    invoke-static {v10}, Landroidx/compose/foundation/layout/OffsetKt;->spacedBy-0680j_4(F)Landroidx/compose/foundation/layout/Arrangement$SpacedAligned;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v10

    .line 1012
    move-object/from16 p1, v13

    .line 1013
    .line 1014
    const/4 v13, 0x6

    .line 1015
    invoke-static {v10, v0, v4, v13}, Landroidx/compose/foundation/layout/ColumnKt;->columnMeasurePolicy(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/BiasAlignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/ColumnMeasurePolicy;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    move-object/from16 p2, v7

    .line 1020
    .line 1021
    move-object v10, v8

    .line 1022
    iget-wide v7, v4, Landroidx/compose/runtime/ComposerImpl;->compositeKeyHashCode:J

    .line 1023
    .line 1024
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 1025
    .line 1026
    .line 1027
    move-result v7

    .line 1028
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->currentCompositionLocalScope()Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v8

    .line 1032
    invoke-static {v4, v6}, Landroidx/compose/ui/AbsoluteAlignment;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v6

    .line 1036
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->startReusableNode()V

    .line 1037
    .line 1038
    .line 1039
    iget-boolean v13, v4, Landroidx/compose/runtime/ComposerImpl;->inserting:Z

    .line 1040
    .line 1041
    if-eqz v13, :cond_416

    .line 1042
    .line 1043
    invoke-virtual {v4, v9}, Landroidx/compose/runtime/ComposerImpl;->createNode(Lkotlin/jvm/functions/Function0;)V

    .line 1044
    .line 1045
    .line 1046
    goto :goto_419

    .line 1047
    :cond_416
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->useNode()V

    .line 1048
    .line 1049
    .line 1050
    :goto_419
    invoke-static {v4, v0, v14}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1051
    .line 1052
    .line 1053
    invoke-static {v4, v8, v11}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1054
    .line 1055
    .line 1056
    invoke-static {v7, v4, v1, v4, v12}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILandroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/OwnerSnapshotObserver$onCommitAffectingLayout$1;)V

    .line 1057
    .line 1058
    .line 1059
    invoke-static {v4, v6, v5}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1060
    .line 1061
    .line 1062
    const v0, 0x7f0b00cb

    .line 1063
    .line 1064
    .line 1065
    invoke-static {v0, v4}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v37

    .line 1069
    invoke-static {v4}, Landroidx/compose/material3/ButtonKt;->getTypography(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v6

    .line 1073
    iget-object v6, v6, Landroidx/compose/material3/Typography;->bodySmall:Landroidx/compose/ui/text/TextStyle;

    .line 1074
    .line 1075
    const/16 v57, 0x0

    .line 1076
    .line 1077
    const v58, 0x1fffa

    .line 1078
    .line 1079
    .line 1080
    const/16 v38, 0x0

    .line 1081
    .line 1082
    const-wide/16 v41, 0x0

    .line 1083
    .line 1084
    const/16 v43, 0x0

    .line 1085
    .line 1086
    const/16 v44, 0x0

    .line 1087
    .line 1088
    const-wide/16 v45, 0x0

    .line 1089
    .line 1090
    const/16 v47, 0x0

    .line 1091
    .line 1092
    const-wide/16 v48, 0x0

    .line 1093
    .line 1094
    const/16 v50, 0x0

    .line 1095
    .line 1096
    const/16 v51, 0x0

    .line 1097
    .line 1098
    const/16 v52, 0x0

    .line 1099
    .line 1100
    const/16 v53, 0x0

    .line 1101
    .line 1102
    const/16 v56, 0x180

    .line 1103
    .line 1104
    move-object/from16 v55, v4

    .line 1105
    .line 1106
    move-object/from16 v54, v6

    .line 1107
    .line 1108
    invoke-static/range {v37 .. v58}, Landroidx/compose/material3/TextKt;->Text-Nvy7gAk(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextAlign;JIZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V

    .line 1109
    .line 1110
    .line 1111
    const v6, 0x7f0b00ca

    .line 1112
    .line 1113
    .line 1114
    invoke-static {v6, v4}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v6

    .line 1118
    invoke-static {v3, v2}, Landroidx/compose/ui/platform/TestTagKt;->testTag(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v16

    .line 1122
    move-object/from16 v7, v22

    .line 1123
    .line 1124
    invoke-virtual {v4, v7}, Landroidx/compose/runtime/ComposerImpl;->changedInstance(Ljava/lang/Object;)Z

    .line 1125
    .line 1126
    .line 1127
    move-result v2

    .line 1128
    invoke-virtual {v4, v10}, Landroidx/compose/runtime/ComposerImpl;->changedInstance(Ljava/lang/Object;)Z

    .line 1129
    .line 1130
    .line 1131
    move-result v8

    .line 1132
    or-int/2addr v2, v8

    .line 1133
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->rememberedValue()Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v8

    .line 1137
    if-nez v2, :cond_474

    .line 1138
    .line 1139
    if-ne v8, v15, :cond_484

    .line 1140
    .line 1141
    :cond_474
    new-instance v8, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda394;

    .line 1142
    .line 1143
    const/4 v2, 0x0

    .line 1144
    invoke-direct {v8, v2}, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda394;-><init>(B)V

    .line 1145
    .line 1146
    .line 1147
    iput-object v7, v8, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda394;->f$1:Landroid/content/Context;

    .line 1148
    .line 1149
    iput-object v10, v8, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda394;->f$2:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1150
    .line 1151
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v4, v8}, Landroidx/compose/runtime/ComposerImpl;->updateRememberedValue(Ljava/lang/Object;)V

    .line 1155
    .line 1156
    .line 1157
    :cond_484
    move-object/from16 v21, v8

    .line 1158
    .line 1159
    check-cast v21, Lkotlin/jvm/functions/Function0;

    .line 1160
    .line 1161
    const/16 v23, 0x30

    .line 1162
    .line 1163
    const/16 v24, 0x1c

    .line 1164
    .line 1165
    const/16 v17, 0x0

    .line 1166
    .line 1167
    const-wide/16 v18, 0x0

    .line 1168
    .line 1169
    const/16 v20, 0x0

    .line 1170
    .line 1171
    move-object/from16 v22, v4

    .line 1172
    .line 1173
    move-object v4, v15

    .line 1174
    move-object v15, v6

    .line 1175
    invoke-static/range {v15 .. v24}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->SecondaryButton-fWhpE4E(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZJLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V

    .line 1176
    .line 1177
    .line 1178
    move-object/from16 v6, v22

    .line 1179
    .line 1180
    const/4 v8, 0x1

    .line 1181
    invoke-virtual {v6, v8}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1182
    .line 1183
    .line 1184
    move-object/from16 v7, p2

    .line 1185
    .line 1186
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/ComposerImpl;->changed(Ljava/lang/Object;)Z

    .line 1187
    .line 1188
    .line 1189
    move-result v2

    .line 1190
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->rememberedValue()Ljava/lang/Object;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v13

    .line 1194
    if-nez v2, :cond_4ad

    .line 1195
    .line 1196
    if-ne v13, v4, :cond_4b5

    .line 1197
    .line 1198
    :cond_4ad
    new-instance v13, Landroidx/compose/ui/graphics/AndroidImageBitmap;

    .line 1199
    .line 1200
    invoke-direct {v13, v7}, Landroidx/compose/ui/graphics/AndroidImageBitmap;-><init>(Landroid/graphics/Bitmap;)V

    .line 1201
    .line 1202
    .line 1203
    invoke-virtual {v6, v13}, Landroidx/compose/runtime/ComposerImpl;->updateRememberedValue(Ljava/lang/Object;)V

    .line 1204
    .line 1205
    .line 1206
    :cond_4b5
    check-cast v13, Landroidx/compose/ui/graphics/AndroidImageBitmap;

    .line 1207
    .line 1208
    const v2, 0x7f0b05ca

    .line 1209
    .line 1210
    .line 1211
    invoke-static {v2, v6}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v2

    .line 1215
    const/high16 v15, 0x42e80000    # 116.0f

    .line 1216
    .line 1217
    invoke-static {v3, v15}, Landroidx/compose/foundation/layout/SizeKt;->size-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v15

    .line 1221
    move-object/from16 p2, v1

    .line 1222
    .line 1223
    sget-wide v0, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->CanvasSurface:J

    .line 1224
    .line 1225
    sget-object v8, Lcom/xuannguyen/cmtoppo/ui/theme/ShapeKt;->ControlShape:Landroidx/compose/foundation/shape/RoundedCornerShape;

    .line 1226
    .line 1227
    invoke-static {v15, v0, v1, v8}, Landroidx/compose/foundation/ImageKt;->background-bw27NRU(Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v0

    .line 1231
    move-object v1, v12

    .line 1232
    move-object v15, v13

    .line 1233
    sget-wide v12, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->Separator:J

    .line 1234
    .line 1235
    move-object/from16 v17, v1

    .line 1236
    .line 1237
    const/high16 v1, 0x3f800000    # 1.0f

    .line 1238
    .line 1239
    invoke-static {v0, v1, v12, v13, v8}, Landroidx/compose/foundation/ImageKt;->border-xT4_qwU(Landroidx/compose/ui/Modifier;FJLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v18

    .line 1243
    move-object/from16 v0, p0

    .line 1244
    .line 1245
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/ComposerImpl;->changed(Ljava/lang/Object;)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v1

    .line 1249
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/ComposerImpl;->changedInstance(Ljava/lang/Object;)Z

    .line 1250
    .line 1251
    .line 1252
    move-result v8

    .line 1253
    or-int/2addr v1, v8

    .line 1254
    invoke-virtual {v6, v2}, Landroidx/compose/runtime/ComposerImpl;->changed(Ljava/lang/Object;)Z

    .line 1255
    .line 1256
    .line 1257
    move-result v8

    .line 1258
    or-int/2addr v1, v8

    .line 1259
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->rememberedValue()Ljava/lang/Object;

    .line 1260
    .line 1261
    .line 1262
    move-result-object v8

    .line 1263
    if-nez v1, :cond_4f2

    .line 1264
    .line 1265
    if-ne v8, v4, :cond_504

    .line 1266
    .line 1267
    :cond_4f2
    new-instance v8, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda366;

    .line 1268
    .line 1269
    const/4 v1, 0x1

    .line 1270
    invoke-direct {v8, v1}, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda366;-><init>(B)V

    .line 1271
    .line 1272
    .line 1273
    iput-object v0, v8, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda366;->f$0:Lkotlin/jvm/functions/Function2;

    .line 1274
    .line 1275
    iput-object v7, v8, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda366;->f$1:Landroid/graphics/Bitmap;

    .line 1276
    .line 1277
    iput-object v2, v8, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda366;->f$2:Ljava/lang/String;

    .line 1278
    .line 1279
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1280
    .line 1281
    .line 1282
    invoke-virtual {v6, v8}, Landroidx/compose/runtime/ComposerImpl;->updateRememberedValue(Ljava/lang/Object;)V

    .line 1283
    .line 1284
    .line 1285
    :cond_504
    move-object/from16 v22, v8

    .line 1286
    .line 1287
    check-cast v22, Lkotlin/jvm/functions/Function0;

    .line 1288
    .line 1289
    const/16 v23, 0xf

    .line 1290
    .line 1291
    const/16 v19, 0x0

    .line 1292
    .line 1293
    const/16 v20, 0x0

    .line 1294
    .line 1295
    const/16 v21, 0x0

    .line 1296
    .line 1297
    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/ImageKt;->clickable-oSLSa3U$default(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v0

    .line 1301
    const/high16 v1, 0x40c00000    # 6.0f

    .line 1302
    .line 1303
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/OffsetKt;->padding-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v0

    .line 1307
    sget-object v1, Landroidx/compose/ui/Alignment$Companion;->Center:Landroidx/compose/ui/BiasAlignment;

    .line 1308
    .line 1309
    const/4 v2, 0x0

    .line 1310
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/BoxKt;->maybeCachedBoxMeasurePolicy(Landroidx/compose/ui/BiasAlignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v1

    .line 1314
    iget-wide v7, v6, Landroidx/compose/runtime/ComposerImpl;->compositeKeyHashCode:J

    .line 1315
    .line 1316
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 1317
    .line 1318
    .line 1319
    move-result v2

    .line 1320
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->currentCompositionLocalScope()Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v7

    .line 1324
    invoke-static {v6, v0}, Landroidx/compose/ui/AbsoluteAlignment;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 1325
    .line 1326
    .line 1327
    move-result-object v0

    .line 1328
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->startReusableNode()V

    .line 1329
    .line 1330
    .line 1331
    iget-boolean v8, v6, Landroidx/compose/runtime/ComposerImpl;->inserting:Z

    .line 1332
    .line 1333
    if-eqz v8, :cond_53a

    .line 1334
    .line 1335
    invoke-virtual {v6, v9}, Landroidx/compose/runtime/ComposerImpl;->createNode(Lkotlin/jvm/functions/Function0;)V

    .line 1336
    .line 1337
    .line 1338
    goto :goto_53d

    .line 1339
    :cond_53a
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->useNode()V

    .line 1340
    .line 1341
    .line 1342
    :goto_53d
    invoke-static {v6, v1, v14}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1343
    .line 1344
    .line 1345
    invoke-static {v6, v7, v11}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1346
    .line 1347
    .line 1348
    move-object/from16 v1, p2

    .line 1349
    .line 1350
    move-object/from16 v12, v17

    .line 1351
    .line 1352
    invoke-static {v2, v6, v1, v6, v12}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(ILandroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/ComposeUiNode$Companion$SetModifier$1;Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/ui/node/OwnerSnapshotObserver$onCommitAffectingLayout$1;)V

    .line 1353
    .line 1354
    .line 1355
    invoke-static {v6, v0, v5}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1356
    .line 1357
    .line 1358
    const v0, 0x7f0b00cb

    .line 1359
    .line 1360
    .line 1361
    invoke-static {v0, v6}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v0

    .line 1365
    sget-object v1, Landroidx/compose/foundation/layout/SizeKt;->FillWholeMaxSize:Landroidx/compose/foundation/layout/FillElement;

    .line 1366
    .line 1367
    const-string v2, "ctv_approve_qr"

    .line 1368
    .line 1369
    invoke-static {v1, v2}, Landroidx/compose/ui/platform/TestTagKt;->testTag(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v1

    .line 1373
    const/16 v2, 0x180

    .line 1374
    .line 1375
    invoke-static {v15, v0, v1, v6, v2}, Landroidx/compose/foundation/ImageKt;->Image-5h-nEew(Landroidx/compose/ui/graphics/AndroidImageBitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 1376
    .line 1377
    .line 1378
    const/4 v15, 0x1

    .line 1379
    invoke-virtual {v6, v15}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1380
    .line 1381
    .line 1382
    invoke-virtual {v6, v15}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1383
    .line 1384
    .line 1385
    const/4 v5, 0x0

    .line 1386
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1387
    .line 1388
    .line 1389
    goto :goto_5bf

    .line 1390
    :cond_56d
    move-object v6, v4

    .line 1391
    move-object/from16 p1, v5

    .line 1392
    .line 1393
    move-object v10, v8

    .line 1394
    move/from16 v29, v9

    .line 1395
    .line 1396
    move-object v4, v15

    .line 1397
    move-object/from16 v7, v22

    .line 1398
    .line 1399
    const v0, -0x75a51d1a

    .line 1400
    .line 1401
    .line 1402
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1403
    .line 1404
    .line 1405
    const v0, 0x7f0b00ca

    .line 1406
    .line 1407
    .line 1408
    invoke-static {v0, v6}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1409
    .line 1410
    .line 1411
    move-result-object v15

    .line 1412
    invoke-static {v3, v2}, Landroidx/compose/ui/platform/TestTagKt;->testTag(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;

    .line 1413
    .line 1414
    .line 1415
    move-result-object v16

    .line 1416
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/ComposerImpl;->changedInstance(Ljava/lang/Object;)Z

    .line 1417
    .line 1418
    .line 1419
    move-result v0

    .line 1420
    invoke-virtual {v6, v10}, Landroidx/compose/runtime/ComposerImpl;->changedInstance(Ljava/lang/Object;)Z

    .line 1421
    .line 1422
    .line 1423
    move-result v1

    .line 1424
    or-int/2addr v0, v1

    .line 1425
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->rememberedValue()Ljava/lang/Object;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v1

    .line 1429
    if-nez v0, :cond_598

    .line 1430
    .line 1431
    if-ne v1, v4, :cond_5a8

    .line 1432
    .line 1433
    :cond_598
    new-instance v1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda394;

    .line 1434
    .line 1435
    const/4 v8, 0x1

    .line 1436
    invoke-direct {v1, v8}, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda394;-><init>(B)V

    .line 1437
    .line 1438
    .line 1439
    iput-object v7, v1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda394;->f$1:Landroid/content/Context;

    .line 1440
    .line 1441
    iput-object v10, v1, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda394;->f$2:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1442
    .line 1443
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1444
    .line 1445
    .line 1446
    invoke-virtual {v6, v1}, Landroidx/compose/runtime/ComposerImpl;->updateRememberedValue(Ljava/lang/Object;)V

    .line 1447
    .line 1448
    .line 1449
    :cond_5a8
    move-object/from16 v21, v1

    .line 1450
    .line 1451
    check-cast v21, Lkotlin/jvm/functions/Function0;

    .line 1452
    .line 1453
    const/16 v23, 0x30

    .line 1454
    .line 1455
    const/16 v24, 0x1c

    .line 1456
    .line 1457
    const/16 v17, 0x0

    .line 1458
    .line 1459
    const-wide/16 v18, 0x0

    .line 1460
    .line 1461
    const/16 v20, 0x0

    .line 1462
    .line 1463
    move-object/from16 v22, v6

    .line 1464
    .line 1465
    invoke-static/range {v15 .. v24}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->SecondaryButton-fWhpE4E(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZJLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V

    .line 1466
    .line 1467
    .line 1468
    const/4 v5, 0x0

    .line 1469
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1470
    .line 1471
    .line 1472
    :goto_5bf
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1473
    .line 1474
    .line 1475
    const/high16 v1, 0x3f800000    # 1.0f

    .line 1476
    .line 1477
    goto :goto_5d4

    .line 1478
    :cond_5c5
    move-object v6, v4

    .line 1479
    move-object/from16 p1, v5

    .line 1480
    .line 1481
    move/from16 v29, v9

    .line 1482
    .line 1483
    move v5, v10

    .line 1484
    move-object v4, v15

    .line 1485
    move-object v10, v8

    .line 1486
    const v7, 0x705661e5

    .line 1487
    .line 1488
    .line 1489
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1490
    .line 1491
    .line 1492
    goto :goto_5bf

    .line 1493
    :goto_5d4
    invoke-static {v3, v1}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxWidth(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v15

    .line 1497
    sget-object v16, Lcom/xuannguyen/cmtoppo/ui/theme/ShapeKt;->ControlShape:Landroidx/compose/foundation/shape/RoundedCornerShape;

    .line 1498
    .line 1499
    sget-wide v17, Lcom/xuannguyen/cmtoppo/ui/theme/ColorKt;->BrandContainer:J

    .line 1500
    .line 1501
    new-instance v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda15;

    .line 1502
    .line 1503
    const/4 v1, 0x5

    .line 1504
    invoke-direct {v0, v1}, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda15;-><init>(B)V

    .line 1505
    .line 1506
    .line 1507
    iput-object v10, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda15;->f$0:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1508
    .line 1509
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1510
    .line 1511
    .line 1512
    const v1, -0x5cd9f10c

    .line 1513
    .line 1514
    .line 1515
    invoke-static {v1, v0, v6}, Landroidx/compose/runtime/internal/Thread_jvmKt;->rememberComposableLambda(ILkotlin/Function;Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/internal/ComposableLambdaImpl;

    .line 1516
    .line 1517
    .line 1518
    move-result-object v23

    .line 1519
    const v25, 0xc00186

    .line 1520
    .line 1521
    .line 1522
    const/16 v26, 0x78

    .line 1523
    .line 1524
    const-wide/16 v19, 0x0

    .line 1525
    .line 1526
    const/16 v21, 0x0

    .line 1527
    .line 1528
    const/16 v22, 0x0

    .line 1529
    .line 1530
    move-object/from16 v24, v6

    .line 1531
    .line 1532
    invoke-static/range {v15 .. v26}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V

    .line 1533
    .line 1534
    .line 1535
    if-eqz v29, :cond_604

    .line 1536
    .line 1537
    const v0, 0x7f0b05cc

    .line 1538
    .line 1539
    .line 1540
    goto :goto_607

    .line 1541
    :cond_604
    const v0, 0x7f0b05cb

    .line 1542
    .line 1543
    .line 1544
    :goto_607
    invoke-static {v0, v6}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v37

    .line 1548
    invoke-static {v6}, Landroidx/compose/material3/ButtonKt;->getTypography(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;

    .line 1549
    .line 1550
    .line 1551
    move-result-object v0

    .line 1552
    iget-object v0, v0, Landroidx/compose/material3/Typography;->bodySmall:Landroidx/compose/ui/text/TextStyle;

    .line 1553
    .line 1554
    const/16 v57, 0x0

    .line 1555
    .line 1556
    const v58, 0x1fffa

    .line 1557
    .line 1558
    .line 1559
    const/16 v38, 0x0

    .line 1560
    .line 1561
    const-wide/16 v41, 0x0

    .line 1562
    .line 1563
    const/16 v43, 0x0

    .line 1564
    .line 1565
    const/16 v44, 0x0

    .line 1566
    .line 1567
    const-wide/16 v45, 0x0

    .line 1568
    .line 1569
    const/16 v47, 0x0

    .line 1570
    .line 1571
    const-wide/16 v48, 0x0

    .line 1572
    .line 1573
    const/16 v50, 0x0

    .line 1574
    .line 1575
    const/16 v51, 0x0

    .line 1576
    .line 1577
    const/16 v52, 0x0

    .line 1578
    .line 1579
    const/16 v53, 0x0

    .line 1580
    .line 1581
    const/16 v56, 0x180

    .line 1582
    .line 1583
    move-object/from16 v54, v0

    .line 1584
    .line 1585
    move-object/from16 v55, v6

    .line 1586
    .line 1587
    invoke-static/range {v37 .. v58}, Landroidx/compose/material3/TextKt;->Text-Nvy7gAk(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextAlign;JIZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V

    .line 1588
    .line 1589
    .line 1590
    invoke-static/range {p1 .. p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1591
    .line 1592
    .line 1593
    move-result v0

    .line 1594
    if-nez v0, :cond_652

    .line 1595
    .line 1596
    const v0, -0x75891174

    .line 1597
    .line 1598
    .line 1599
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1600
    .line 1601
    .line 1602
    const v0, 0x7f0b05bb

    .line 1603
    .line 1604
    .line 1605
    invoke-static {v0, v6}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v0

    .line 1609
    move-object/from16 v13, p1

    .line 1610
    .line 1611
    const/4 v5, 0x0

    .line 1612
    invoke-static {v0, v13, v6, v5}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->InfoRow(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 1613
    .line 1614
    .line 1615
    :goto_64e
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1616
    .line 1617
    .line 1618
    goto :goto_65a

    .line 1619
    :cond_652
    const/4 v5, 0x0

    .line 1620
    const v7, 0x705661e5

    .line 1621
    .line 1622
    .line 1623
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1624
    .line 1625
    .line 1626
    goto :goto_64e

    .line 1627
    :goto_65a
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1628
    .line 1629
    .line 1630
    goto :goto_685

    .line 1631
    :cond_65e
    move-object v6, v4

    .line 1632
    move-object v10, v8

    .line 1633
    move/from16 v29, v9

    .line 1634
    .line 1635
    move-object v4, v15

    .line 1636
    const/4 v13, 0x6

    .line 1637
    const v0, -0x7586def9

    .line 1638
    .line 1639
    .line 1640
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1641
    .line 1642
    .line 1643
    new-instance v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda15;

    .line 1644
    .line 1645
    invoke-direct {v0, v13}, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda15;-><init>(B)V

    .line 1646
    .line 1647
    .line 1648
    iput-object v10, v0, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt$$ExternalSyntheticLambda15;->f$0:Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;

    .line 1649
    .line 1650
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 1651
    .line 1652
    .line 1653
    const v1, -0x42234e7d

    .line 1654
    .line 1655
    .line 1656
    invoke-static {v1, v0, v6}, Landroidx/compose/runtime/internal/Thread_jvmKt;->rememberComposableLambda(ILkotlin/Function;Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/internal/ComposableLambdaImpl;

    .line 1657
    .line 1658
    .line 1659
    move-result-object v0

    .line 1660
    const/16 v1, 0x30

    .line 1661
    .line 1662
    const/4 v2, 0x0

    .line 1663
    invoke-static {v2, v0, v6, v1}, Landroidx/compose/foundation/text/selection/SimpleLayoutKt;->SelectionContainer(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/internal/ComposableLambdaImpl;Landroidx/compose/runtime/Composer;I)V

    .line 1664
    .line 1665
    .line 1666
    const/4 v5, 0x0

    .line 1667
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1668
    .line 1669
    .line 1670
    :goto_685
    iget-object v0, v10, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestCodeExpiresAt:Ljava/lang/String;

    .line 1671
    .line 1672
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1673
    .line 1674
    .line 1675
    move-result v1

    .line 1676
    if-eqz v1, :cond_68f

    .line 1677
    .line 1678
    iget-object v0, v10, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestExpiresAt:Ljava/lang/String;

    .line 1679
    .line 1680
    :cond_68f
    move-object v1, v0

    .line 1681
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1682
    .line 1683
    .line 1684
    move-result v0

    .line 1685
    if-nez v0, :cond_710

    .line 1686
    .line 1687
    const v0, -0x758299fb

    .line 1688
    .line 1689
    .line 1690
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1691
    .line 1692
    .line 1693
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/ui/WorkflowUiKt;->displayLocale(Landroidx/compose/runtime/Composer;)Ljava/util/Locale;

    .line 1694
    .line 1695
    .line 1696
    move-result-object v0

    .line 1697
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/ComposerImpl;->changed(Ljava/lang/Object;)Z

    .line 1698
    .line 1699
    .line 1700
    move-result v2

    .line 1701
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->rememberedValue()Ljava/lang/Object;

    .line 1702
    .line 1703
    .line 1704
    move-result-object v3

    .line 1705
    if-nez v2, :cond_6ac

    .line 1706
    .line 1707
    if-ne v3, v4, :cond_6c1

    .line 1708
    .line 1709
    :cond_6ac
    sget-object v2, Ljava/time/format/FormatStyle;->MEDIUM:Ljava/time/format/FormatStyle;

    .line 1710
    .line 1711
    invoke-static {v2}, Ljava/time/format/DateTimeFormatter;->ofLocalizedDateTime(Ljava/time/format/FormatStyle;)Ljava/time/format/DateTimeFormatter;

    .line 1712
    .line 1713
    .line 1714
    move-result-object v2

    .line 1715
    invoke-virtual {v2, v0}, Ljava/time/format/DateTimeFormatter;->withLocale(Ljava/util/Locale;)Ljava/time/format/DateTimeFormatter;

    .line 1716
    .line 1717
    .line 1718
    move-result-object v0

    .line 1719
    invoke-static {}, Ljava/time/ZoneId;->systemDefault()Ljava/time/ZoneId;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v2

    .line 1723
    invoke-virtual {v0, v2}, Ljava/time/format/DateTimeFormatter;->withZone(Ljava/time/ZoneId;)Ljava/time/format/DateTimeFormatter;

    .line 1724
    .line 1725
    .line 1726
    move-result-object v3

    .line 1727
    invoke-virtual {v6, v3}, Landroidx/compose/runtime/ComposerImpl;->updateRememberedValue(Ljava/lang/Object;)V

    .line 1728
    .line 1729
    .line 1730
    :cond_6c1
    check-cast v3, Ljava/time/format/DateTimeFormatter;

    .line 1731
    .line 1732
    invoke-virtual {v6, v1}, Landroidx/compose/runtime/ComposerImpl;->changed(Ljava/lang/Object;)Z

    .line 1733
    .line 1734
    .line 1735
    move-result v0

    .line 1736
    invoke-virtual {v6, v3}, Landroidx/compose/runtime/ComposerImpl;->changed(Ljava/lang/Object;)Z

    .line 1737
    .line 1738
    .line 1739
    move-result v2

    .line 1740
    or-int/2addr v0, v2

    .line 1741
    invoke-virtual {v6}, Landroidx/compose/runtime/ComposerImpl;->rememberedValue()Ljava/lang/Object;

    .line 1742
    .line 1743
    .line 1744
    move-result-object v2

    .line 1745
    if-nez v0, :cond_6d4

    .line 1746
    .line 1747
    if-ne v2, v4, :cond_6ee

    .line 1748
    .line 1749
    :cond_6d4
    :try_start_6d4
    invoke-static {v1}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 1750
    .line 1751
    .line 1752
    move-result-object v0

    .line 1753
    invoke-virtual {v3, v0}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    .line 1754
    .line 1755
    .line 1756
    move-result-object v0
    :try_end_6dc
    .catchall {:try_start_6d4 .. :try_end_6dc} :catchall_6dd

    .line 1757
    goto :goto_6e2

    .line 1758
    :catchall_6dd
    move-exception v0

    .line 1759
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1760
    .line 1761
    .line 1762
    move-result-object v0

    .line 1763
    :goto_6e2
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 1764
    .line 1765
    if-eqz v2, :cond_6e7

    .line 1766
    .line 1767
    goto :goto_6e8

    .line 1768
    :cond_6e7
    move-object v1, v0

    .line 1769
    :goto_6e8
    move-object v2, v1

    .line 1770
    check-cast v2, Ljava/lang/String;

    .line 1771
    .line 1772
    invoke-virtual {v6, v2}, Landroidx/compose/runtime/ComposerImpl;->updateRememberedValue(Ljava/lang/Object;)V

    .line 1773
    .line 1774
    .line 1775
    :cond_6ee
    check-cast v2, Ljava/lang/String;

    .line 1776
    .line 1777
    iget-object v0, v10, Lcom/xuannguyen/cmtoppo/service/ServiceReceipt;->requestState:Ljava/lang/String;

    .line 1778
    .line 1779
    const-string v1, "REJECTED"

    .line 1780
    .line 1781
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1782
    .line 1783
    .line 1784
    move-result v0

    .line 1785
    if-eqz v0, :cond_6fe

    .line 1786
    .line 1787
    const v0, 0x7f0b05c8

    .line 1788
    .line 1789
    .line 1790
    goto :goto_701

    .line 1791
    :cond_6fe
    const v0, 0x7f0b05ba

    .line 1792
    .line 1793
    .line 1794
    :goto_701
    invoke-static {v0, v6}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1795
    .line 1796
    .line 1797
    move-result-object v0

    .line 1798
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1799
    .line 1800
    .line 1801
    const/4 v5, 0x0

    .line 1802
    invoke-static {v0, v2, v6, v5}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->InfoRow(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V

    .line 1803
    .line 1804
    .line 1805
    :goto_70c
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1806
    .line 1807
    .line 1808
    goto :goto_718

    .line 1809
    :cond_710
    const/4 v5, 0x0

    .line 1810
    const v7, 0x705661e5

    .line 1811
    .line 1812
    .line 1813
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1814
    .line 1815
    .line 1816
    goto :goto_70c

    .line 1817
    :goto_718
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1818
    .line 1819
    .line 1820
    move-object v4, v6

    .line 1821
    goto :goto_75d

    .line 1822
    :cond_71d
    move-object v6, v4

    .line 1823
    move/from16 v29, v9

    .line 1824
    .line 1825
    const v0, -0x7578d9a2

    .line 1826
    .line 1827
    .line 1828
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1829
    .line 1830
    .line 1831
    const v0, 0x7f0b05bd

    .line 1832
    .line 1833
    .line 1834
    invoke-static {v0, v6}, Landroidx/compose/ui/unit/DpKt;->stringResource(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v37

    .line 1838
    invoke-static {v6}, Landroidx/compose/material3/ButtonKt;->getTypography(Landroidx/compose/runtime/Composer;)Landroidx/compose/material3/Typography;

    .line 1839
    .line 1840
    .line 1841
    move-result-object v0

    .line 1842
    iget-object v0, v0, Landroidx/compose/material3/Typography;->bodyMedium:Landroidx/compose/ui/text/TextStyle;

    .line 1843
    .line 1844
    const/16 v57, 0x0

    .line 1845
    .line 1846
    const v58, 0x1fffa

    .line 1847
    .line 1848
    .line 1849
    const/16 v38, 0x0

    .line 1850
    .line 1851
    const-wide/16 v41, 0x0

    .line 1852
    .line 1853
    const/16 v43, 0x0

    .line 1854
    .line 1855
    const/16 v44, 0x0

    .line 1856
    .line 1857
    const-wide/16 v45, 0x0

    .line 1858
    .line 1859
    const/16 v47, 0x0

    .line 1860
    .line 1861
    const-wide/16 v48, 0x0

    .line 1862
    .line 1863
    const/16 v50, 0x0

    .line 1864
    .line 1865
    const/16 v51, 0x0

    .line 1866
    .line 1867
    const/16 v52, 0x0

    .line 1868
    .line 1869
    const/16 v53, 0x0

    .line 1870
    .line 1871
    const/16 v56, 0x180

    .line 1872
    .line 1873
    move-object/from16 v54, v0

    .line 1874
    .line 1875
    move-object/from16 v55, v6

    .line 1876
    .line 1877
    invoke-static/range {v37 .. v58}, Landroidx/compose/material3/TextKt;->Text-Nvy7gAk(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextAlign;JIZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V

    .line 1878
    .line 1879
    .line 1880
    move-object/from16 v4, v55

    .line 1881
    .line 1882
    const/4 v5, 0x0

    .line 1883
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1884
    .line 1885
    .line 1886
    :goto_75d
    if-eqz v29, :cond_76f

    .line 1887
    .line 1888
    const v0, -0x7576723c

    .line 1889
    .line 1890
    .line 1891
    invoke-virtual {v4, v0}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1892
    .line 1893
    .line 1894
    move-object/from16 v12, v64

    .line 1895
    .line 1896
    invoke-static {v12, v4, v5}, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->UeIntlPaypalSupportHint(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V

    .line 1897
    .line 1898
    .line 1899
    :goto_76a
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1900
    .line 1901
    .line 1902
    const/4 v2, 0x0

    .line 1903
    goto :goto_778

    .line 1904
    :cond_76f
    move-object/from16 v12, v64

    .line 1905
    .line 1906
    const v7, 0x705661e5

    .line 1907
    .line 1908
    .line 1909
    invoke-virtual {v4, v7}, Landroidx/compose/runtime/ComposerImpl;->startReplaceGroup(I)V

    .line 1910
    .line 1911
    .line 1912
    goto :goto_76a

    .line 1913
    :goto_778
    invoke-static {v2, v4, v5}, Lcom/xuannguyen/cmtoppo/ui/KitKt;->Hairline(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V

    .line 1914
    .line 1915
    .line 1916
    const/16 v17, 0x0

    .line 1917
    .line 1918
    const/16 v18, 0xe

    .line 1919
    .line 1920
    const/4 v13, 0x0

    .line 1921
    const/4 v14, 0x0

    .line 1922
    const/4 v15, 0x0

    .line 1923
    move-object/from16 v16, v4

    .line 1924
    .line 1925
    invoke-static/range {v12 .. v18}, Lcom/xuannguyen/cmtoppo/ui/UeWorkflowUiKt;->UeSupportChannelsRow(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZILandroidx/compose/runtime/Composer;II)V

    .line 1926
    .line 1927
    .line 1928
    const/4 v15, 0x1

    .line 1929
    invoke-virtual {v4, v15}, Landroidx/compose/runtime/ComposerImpl;->end(Z)V

    .line 1930
    .line 1931
    .line 1932
    goto :goto_790

    .line 1933
    :cond_78c
    move-object v4, v6

    .line 1934
    invoke-virtual {v4}, Landroidx/compose/runtime/ComposerImpl;->skipToGroupEnd()V

    .line 1935
    .line 1936
    .line 1937
    :goto_790
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 1938
    .line 1939
    return-object v0
.end method
