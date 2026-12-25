###### Class com.xuannguyen.cmtoppo.core.SessionLedger (com.xuannguyen.cmtoppo.core.SessionLedger)
.class public final Lcom/xuannguyen/cmtoppo/core/SessionLedger;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# static fields
.field public static final BASE_DIAGNOSTIC_MARKER_NAMES:Ljava/util/List;

.field public static final EXECUTION_LEASE_PHASES:Ljava/util/Set;

.field public static final HEX32:Lkotlin/text/Regex;

.field public static final HEX64:Lkotlin/text/Regex;

.field public static final LAUNCHER_BACKUP_RE:Lkotlin/text/Regex;

.field public static final NON_IMAGE_REQUESTED_OR_OK:Ljava/util/Set;

.field public static final OEM_DIAGNOSTIC_MARKER_NAMES:Ljava/util/List;

.field public static final OEM_PRE_UPDATE_ABORT_STALE_MARKERS:Ljava/util/List;

.field public static final OEM_TIER2_MUTATION_MARKERS:Ljava/util/Set;

.field public static final OEM_UPDATE_STARTED_MARKERS:Ljava/util/List;

.field public static final OEM_UPDATE_STARTED_STEPS:Ljava/util/Set;

.field public static final TIER1_PREWRITE_MARKERS:Ljava/util/Set;

.field public static final TIER2_MUTATION_MARKERS:Ljava/util/Set;

.field public static final USER_ALL_RE:Lkotlin/text/Regex;

.field public static final USER_PROOF_RE:Lkotlin/text/Regex;

.field public static final VIVO_FAILURE_CODE_RE:Lkotlin/text/Regex;

.field public static final VIVO_STARTED_STEPS:Ljava/util/Set;

.field public static final jvmLeaseProbeLock:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .registers 83

    .line 1
    new-instance v0, Lkotlin/text/Regex;

    .line 2
    .line 3
    const-string v1, "[a-f0-9]{64}"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 9
    .line 10
    new-instance v0, Lkotlin/text/Regex;

    .line 11
    .line 12
    const-string v1, "[a-f0-9]{32}"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX32:Lkotlin/text/Regex;

    .line 18
    .line 19
    new-instance v0, Lkotlin/text/Regex;

    .line 20
    .line 21
    const-string v1, "users\\.([0-9]+)\\.(intent|proof)\\.json"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->USER_PROOF_RE:Lkotlin/text/Regex;

    .line 27
    .line 28
    new-instance v0, Lkotlin/text/Regex;

    .line 29
    .line 30
    const-string v1, "users\\.([0-9]+)\\.(intent|proof|launcher)\\.json"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->USER_ALL_RE:Lkotlin/text/Regex;

    .line 36
    .line 37
    new-instance v0, Lkotlin/text/Regex;

    .line 38
    .line 39
    const-string v1, "launcher-prepare-before-"

    .line 40
    .line 41
    invoke-static {v1}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const-string v2, "([a-f0-9]{64})"

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->LAUNCHER_BACKUP_RE:Lkotlin/text/Regex;

    .line 58
    .line 59
    new-instance v0, Lkotlin/text/Regex;

    .line 60
    .line 61
    const-string v1, "(?:REFUSED/FAILED: |^)(vivo_[a-z0-9_]+)\\b"

    .line 62
    .line 63
    sget-object v2, Lkotlin/text/RegexOption;->MULTILINE:Lkotlin/text/RegexOption;

    .line 64
    .line 65
    invoke-direct {v0, v1, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;Lkotlin/text/RegexOption;)V

    .line 66
    .line 67
    .line 68
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->VIVO_FAILURE_CODE_RE:Lkotlin/text/Regex;

    .line 69
    .line 70
    new-instance v0, Ljava/lang/Object;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->jvmLeaseProbeLock:Ljava/lang/Object;

    .line 76
    .line 77
    const-string v16, "reboot"

    .line 78
    .line 79
    const-string v17, "reboot-check"

    .line 80
    .line 81
    const-string v1, "run"

    .line 82
    .line 83
    const-string v2, "vivo-run"

    .line 84
    .line 85
    const-string v3, "post-fix"

    .line 86
    .line 87
    const-string v4, "vivo-post-fix"

    .line 88
    .line 89
    const-string v5, "vivo-backup-dump"

    .line 90
    .line 91
    const-string v6, "preflight"

    .line 92
    .line 93
    const-string v7, "quarantine"

    .line 94
    .line 95
    const-string v8, "prepare"

    .line 96
    .line 97
    const-string v9, "write"

    .line 98
    .line 99
    const-string v10, "verify"

    .line 100
    .line 101
    const-string v11, "finalize"

    .line 102
    .line 103
    const-string v12, "activate"

    .line 104
    .line 105
    const-string v13, "engine-cancel"

    .line 106
    .line 107
    const-string v14, "cleanup"

    .line 108
    .line 109
    const-string v15, "ota-reset"

    .line 110
    .line 111
    filled-new-array/range {v1 .. v17}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->EXECUTION_LEASE_PHASES:Ljava/util/Set;

    .line 120
    .line 121
    const-string v81, "vivo.device_notice.failed"

    .line 122
    .line 123
    const-string v82, "vivo.device_notice.finalized.json"

    .line 124
    .line 125
    const-string v1, "write.started"

    .line 126
    .line 127
    const-string v2, "quarantine.requested"

    .line 128
    .line 129
    const-string v3, "quarantine.ok"

    .line 130
    .line 131
    const-string v4, "begin.requested"

    .line 132
    .line 133
    const-string v5, "allocate.requested"

    .line 134
    .line 135
    const-string v6, "cow.allocate.requested"

    .line 136
    .line 137
    const-string v7, "allocated.ok"

    .line 138
    .line 139
    const-string v8, "prepared.ok"

    .line 140
    .line 141
    const-string v9, "cow.mode"

    .line 142
    .line 143
    const-string v10, "labels.ok"

    .line 144
    .line 145
    const-string v11, "userdata.reserve.ok"

    .line 146
    .line 147
    const-string v12, "verified.ok"

    .line 148
    .line 149
    const-string v13, "art.prepare.requested"

    .line 150
    .line 151
    const-string v14, "art-run.json"

    .line 152
    .line 153
    const-string v15, "art-cleanup.json"

    .line 154
    .line 155
    const-string v16, "art-target-boot.json"

    .line 156
    .line 157
    const-string v17, "art-postboot.json"

    .line 158
    .line 159
    const-string v18, "finalize.requested"

    .line 160
    .line 161
    const-string v19, "finalized.ok"

    .line 162
    .line 163
    const-string v20, "activate.requested"

    .line 164
    .line 165
    const-string v21, "activated.ok"

    .line 166
    .line 167
    const-string v22, "apex.late.requested"

    .line 168
    .line 169
    const-string v23, "apex.late.ok"

    .line 170
    .line 171
    const-string v24, "wipe.requested"

    .line 172
    .line 173
    const-string v25, "wipe.ok"

    .line 174
    .line 175
    const-string v26, "misc.before-wipe"

    .line 176
    .line 177
    const-string v27, "resize.ok"

    .line 178
    .line 179
    const-string v28, "rescue.installed"

    .line 180
    .line 181
    const-string v29, "snapshot.cleanup.requested"

    .line 182
    .line 183
    const-string v30, "snapshot.cleanup.plan"

    .line 184
    .line 185
    const-string v31, "snapshot.cleanup.ok"

    .line 186
    .line 187
    const-string v32, "snapshot.cleanup.cancelled"

    .line 188
    .line 189
    const-string v33, "sim-done.pending"

    .line 190
    .line 191
    const-string v34, "capacity.started"

    .line 192
    .line 193
    const-string v35, "x10-guard.started"

    .line 194
    .line 195
    const-string v36, "recovery.armed.json"

    .line 196
    .line 197
    const-string v37, "recovery-status.json"

    .line 198
    .line 199
    const-string v38, "recovery.binding"

    .line 200
    .line 201
    const-string v39, "recovery.armed.sha"

    .line 202
    .line 203
    const-string v40, "keep-display.json"

    .line 204
    .line 205
    const-string v41, "keep-display.intent"

    .line 206
    .line 207
    const-string v42, "keep-display.ok"

    .line 208
    .line 209
    const-string v43, "keep-display-preboot.log"

    .line 210
    .line 211
    const-string v44, "keep-display-preboot.intent"

    .line 212
    .line 213
    const-string v45, "keep-display-preboot.ok"

    .line 214
    .line 215
    const-string v46, "postboot-display.before"

    .line 216
    .line 217
    const-string v47, "postboot-display.ok"

    .line 218
    .line 219
    const-string v48, "postboot.json"

    .line 220
    .line 221
    const-string v49, "install.commit.json"

    .line 222
    .line 223
    const-string v50, "reboot.requested"

    .line 224
    .line 225
    const-string v51, "done"

    .line 226
    .line 227
    const-string v52, "x9u.started"

    .line 228
    .line 229
    const-string v53, "x9u.super_sync.started"

    .line 230
    .line 231
    const-string v54, "x9u-verify.json"

    .line 232
    .line 233
    const-string v55, "vivo.stock.cert"

    .line 234
    .line 235
    const-string v56, "vivo.ue.ksuccess"

    .line 236
    .line 237
    const-string v57, "vivo.postfix.ok"

    .line 238
    .line 239
    const-string v58, "vivo.postfix.failed"

    .line 240
    .line 241
    const-string v59, "vivo.trust.failed"

    .line 242
    .line 243
    const-string v60, "vivo.region_switch.started"

    .line 244
    .line 245
    const-string v61, "vivo.region_switch.ok"

    .line 246
    .line 247
    const-string v62, "vivo.region_switch.failed"

    .line 248
    .line 249
    const-string v63, "vivo.sm31.started"

    .line 250
    .line 251
    const-string v64, "vivo.sm31.ok"

    .line 252
    .line 253
    const-string v65, "vivo.sm31.failed"

    .line 254
    .line 255
    const-string v66, "vivo.sm31.finalized.json"

    .line 256
    .line 257
    const-string v67, "vivo.rf_upgrade.started"

    .line 258
    .line 259
    const-string v68, "vivo.rf_upgrade.ok"

    .line 260
    .line 261
    const-string v69, "vivo.rf_upgrade.failed"

    .line 262
    .line 263
    const-string v70, "vivo.preload_stage2.started"

    .line 264
    .line 265
    const-string v71, "vivo.preload_stage2.ok"

    .line 266
    .line 267
    const-string v72, "vivo.preload_stage2.failed"

    .line 268
    .line 269
    const-string v73, "vivo.cn_camera.started"

    .line 270
    .line 271
    const-string v74, "vivo.cn_camera.ok"

    .line 272
    .line 273
    const-string v75, "vivo.cn_camera.failed"

    .line 274
    .line 275
    const-string v76, "vivo.zalo_audio.started"

    .line 276
    .line 277
    const-string v77, "vivo.zalo_audio.ok"

    .line 278
    .line 279
    const-string v78, "vivo.zalo_audio.failed"

    .line 280
    .line 281
    const-string v79, "vivo.device_notice.started"

    .line 282
    .line 283
    const-string v80, "vivo.device_notice.ok"

    .line 284
    .line 285
    filled-new-array/range {v1 .. v82}, [Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->TIER2_MUTATION_MARKERS:Ljava/util/Set;

    .line 294
    .line 295
    const-string v15, "engine.cancel.intent"

    .line 296
    .line 297
    const-string v16, "engine.cancelled"

    .line 298
    .line 299
    const-string v1, "engine.session"

    .line 300
    .line 301
    const-string v2, "engine.step"

    .line 302
    .line 303
    const-string v3, "engine.reconcile"

    .line 304
    .line 305
    const-string v4, "engine.trust.lock"

    .line 306
    .line 307
    const-string v5, "engine.trust.failed"

    .line 308
    .line 309
    const-string v6, "engine.stock.cert"

    .line 310
    .line 311
    const-string v7, "engine.capacity.done"

    .line 312
    .line 313
    const-string v8, "engine.verify.log"

    .line 314
    .line 315
    const-string v9, "engine.update.log"

    .line 316
    .line 317
    const-string v10, "engine.update.ok"

    .line 318
    .line 319
    const-string v11, "engine.installed"

    .line 320
    .line 321
    const-string v12, "engine.snapshot.before_switch"

    .line 322
    .line 323
    const-string v13, "engine.switch.requested"

    .line 324
    .line 325
    const-string v14, "engine.activated"

    .line 326
    .line 327
    filled-new-array/range {v1 .. v16}, [Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_TIER2_MUTATION_MARKERS:Ljava/util/Set;

    .line 336
    .line 337
    const-string v10, "keep-canary.bin"

    .line 338
    .line 339
    const-string v11, "key-generation.requested"

    .line 340
    .line 341
    const-string v1, "run.admission.requested"

    .line 342
    .line 343
    const-string v2, "worker.requested"

    .line 344
    .line 345
    const-string v3, "executor.request"

    .line 346
    .line 347
    const-string v4, "executor.state"

    .line 348
    .line 349
    const-string v5, "operation.prepare"

    .line 350
    .line 351
    const-string v6, "preflight.ok"

    .line 352
    .line 353
    const-string v7, "identity.admitted"

    .line 354
    .line 355
    const-string v8, "keep-canary.requested"

    .line 356
    .line 357
    const-string v9, "keep-canary.json"

    .line 358
    .line 359
    filled-new-array/range {v1 .. v11}, [Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->TIER1_PREWRITE_MARKERS:Ljava/util/Set;

    .line 368
    .line 369
    const-string v12, "key-generation.requested"

    .line 370
    .line 371
    const-string v13, "vivo.outer.staged"

    .line 372
    .line 373
    const-string v1, "package.ok"

    .line 374
    .line 375
    const-string v2, "rescue.ok"

    .line 376
    .line 377
    const-string v3, "ota.prepare.requested"

    .line 378
    .line 379
    const-string v4, "ota.prepare.ok"

    .line 380
    .line 381
    const-string v5, "ota.reset.requested"

    .line 382
    .line 383
    const-string v6, "ota.reset.ok"

    .line 384
    .line 385
    const-string v7, "run.admission.requested"

    .line 386
    .line 387
    const-string v8, "worker.requested"

    .line 388
    .line 389
    const-string v9, "root.requested"

    .line 390
    .line 391
    const-string v10, "preflight.ok"

    .line 392
    .line 393
    const-string v11, "keep-canary.requested"

    .line 394
    .line 395
    filled-new-array/range {v1 .. v13}, [Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->NON_IMAGE_REQUESTED_OR_OK:Ljava/util/Set;

    .line 404
    .line 405
    const-string v14, "vivo_cn_camera"

    .line 406
    .line 407
    const-string v15, "vivo_done"

    .line 408
    .line 409
    const-string v1, "vivo_update_engine"

    .line 410
    .line 411
    const-string v2, "vivo_post_fix"

    .line 412
    .line 413
    const-string v3, "vivo_region_switch"

    .line 414
    .line 415
    const-string v4, "vivo_sm31_stage2"

    .line 416
    .line 417
    const-string v5, "vivo_sm31_safety_backup"

    .line 418
    .line 419
    const-string v6, "vivo_sm31_discover"

    .line 420
    .line 421
    const-string v7, "vivo_sm31_mint"

    .line 422
    .line 423
    const-string v8, "vivo_sm31_restore"

    .line 424
    .line 425
    const-string v9, "vivo_sm31_md1_wait"

    .line 426
    .line 427
    const-string v10, "vivo_sm31_done"

    .line 428
    .line 429
    const-string v11, "vivo_rf_upgrade"

    .line 430
    .line 431
    const-string v12, "vivo_rf_upgrade_done"

    .line 432
    .line 433
    const-string v13, "vivo_preload_stage2"

    .line 434
    .line 435
    filled-new-array/range {v1 .. v15}, [Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->VIVO_STARTED_STEPS:Ljava/util/Set;

    .line 444
    .line 445
    const-string v7, "vivo.rf_upgrade.started"

    .line 446
    .line 447
    const-string v8, "vivo.preload_stage2.started"

    .line 448
    .line 449
    const-string v1, "engine.update.ok"

    .line 450
    .line 451
    const-string v2, "engine.installed"

    .line 452
    .line 453
    const-string v3, "engine.activated"

    .line 454
    .line 455
    const-string v4, "vivo.ue.ksuccess"

    .line 456
    .line 457
    const-string v5, "vivo.region_switch.started"

    .line 458
    .line 459
    const-string v6, "vivo.sm31.started"

    .line 460
    .line 461
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_UPDATE_STARTED_MARKERS:Ljava/util/List;

    .line 470
    .line 471
    const-string v19, "vivo_cn_camera"

    .line 472
    .line 473
    const-string v20, "vivo_done"

    .line 474
    .line 475
    const-string v1, "update"

    .line 476
    .line 477
    const-string v2, "readback"

    .line 478
    .line 479
    const-string v3, "activate_guard"

    .line 480
    .line 481
    const-string v4, "switch"

    .line 482
    .line 483
    const-string v5, "activate_check"

    .line 484
    .line 485
    const-string v6, "vivo_update_engine"

    .line 486
    .line 487
    const-string v7, "vivo_post_fix"

    .line 488
    .line 489
    const-string v8, "vivo_region_switch"

    .line 490
    .line 491
    const-string v9, "vivo_sm31_stage2"

    .line 492
    .line 493
    const-string v10, "vivo_sm31_safety_backup"

    .line 494
    .line 495
    const-string v11, "vivo_sm31_discover"

    .line 496
    .line 497
    const-string v12, "vivo_sm31_mint"

    .line 498
    .line 499
    const-string v13, "vivo_sm31_restore"

    .line 500
    .line 501
    const-string v14, "vivo_sm31_md1_wait"

    .line 502
    .line 503
    const-string v15, "vivo_sm31_done"

    .line 504
    .line 505
    const-string v16, "vivo_rf_upgrade"

    .line 506
    .line 507
    const-string v17, "vivo_rf_upgrade_done"

    .line 508
    .line 509
    const-string v18, "vivo_preload_stage2"

    .line 510
    .line 511
    filled-new-array/range {v1 .. v20}, [Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_UPDATE_STARTED_STEPS:Ljava/util/Set;

    .line 520
    .line 521
    const-string v12, "snapshot.cleanup.requested"

    .line 522
    .line 523
    const-string v13, "snapshot.cleanup.ok"

    .line 524
    .line 525
    const-string v1, "run.admission.requested"

    .line 526
    .line 527
    const-string v2, "worker.requested"

    .line 528
    .line 529
    const-string v3, "preflight.ok"

    .line 530
    .line 531
    const-string v4, "allocated.ok"

    .line 532
    .line 533
    const-string v5, "write.started"

    .line 534
    .line 535
    const-string v6, "verified.ok"

    .line 536
    .line 537
    const-string v7, "finalize.requested"

    .line 538
    .line 539
    const-string v8, "finalized.ok"

    .line 540
    .line 541
    const-string v9, "activate.requested"

    .line 542
    .line 543
    const-string v10, "activated.ok"

    .line 544
    .line 545
    const-string v11, "done"

    .line 546
    .line 547
    filled-new-array/range {v1 .. v13}, [Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->BASE_DIAGNOSTIC_MARKER_NAMES:Ljava/util/List;

    .line 556
    .line 557
    const-string v5, "engine.installed"

    .line 558
    .line 559
    const-string v6, "engine.activated"

    .line 560
    .line 561
    const-string v1, "engine.session"

    .line 562
    .line 563
    const-string v2, "engine.step"

    .line 564
    .line 565
    const-string v3, "engine.reconcile"

    .line 566
    .line 567
    const-string v4, "engine.trust.failed"

    .line 568
    .line 569
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_DIAGNOSTIC_MARKER_NAMES:Ljava/util/List;

    .line 578
    .line 579
    const-string v26, "engine.identity"

    .line 580
    .line 581
    const-string v27, "engine.verify.log"

    .line 582
    .line 583
    const-string v1, "worker.requested"

    .line 584
    .line 585
    const-string v2, "worker.failure"

    .line 586
    .line 587
    const-string v3, "worker.first-failure"

    .line 588
    .line 589
    const-string v4, "status.json"

    .line 590
    .line 591
    const-string v5, "worker-observation.json"

    .line 592
    .line 593
    const-string v6, "written.boot-count"

    .line 594
    .line 595
    const-string v7, "keep.auto-retire"

    .line 596
    .line 597
    const-string v8, "run.admission.requested"

    .line 598
    .line 599
    const-string v9, "executor.request"

    .line 600
    .line 601
    const-string v10, "executor.state"

    .line 602
    .line 603
    const-string v11, "execution.jsonl"

    .line 604
    .line 605
    const-string v12, "operation.prepare"

    .line 606
    .line 607
    const-string v13, "operation.write"

    .line 608
    .line 609
    const-string v14, "preflight.ok"

    .line 610
    .line 611
    const-string v15, "misc.before"

    .line 612
    .line 613
    const-string v16, "engine.client.sha"

    .line 614
    .line 615
    const-string v17, "dryrun.boot"

    .line 616
    .line 617
    const-string v18, "write.started"

    .line 618
    .line 619
    const-string v19, "engine.session"

    .line 620
    .line 621
    const-string v20, "engine.stock.cert"

    .line 622
    .line 623
    const-string v21, "engine.step"

    .line 624
    .line 625
    const-string v22, "engine.reconcile"

    .line 626
    .line 627
    const-string v23, "engine.gpt.before"

    .line 628
    .line 629
    const-string v24, "engine.protected.before"

    .line 630
    .line 631
    const-string v25, "engine.trust.lock"

    .line 632
    .line 633
    filled-new-array/range {v1 .. v27}, [Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 638
    .line 639
    .line 640
    move-result-object v0

    .line 641
    sput-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_PRE_UPDATE_ABORT_STALE_MARKERS:Ljava/util/List;

    .line 642
    .line 643
    return-void
.end method

.method public static clearUnlockedWorkerLease(Ljava/io/File;)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->jvmLeaseProbeLock:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_6
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->probeLeaseLocked(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/LeaseProof;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    instance-of v1, v1, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;

    .line 12
    .line 13
    if-nez v1, :cond_31

    .line 14
    .line 15
    new-instance v1, Ljava/io/File;

    .line 16
    .line 17
    const-string v2, "worker.lease"

    .line 18
    .line 19
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 23
    .line 24
    .line 25
    move-result-object p0
    :try_end_19
    .catchall {:try_start_6 .. :try_end_19} :catchall_2f

    .line 26
    :try_start_19
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 27
    .line 28
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {p0, v1}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_2d

    .line 37
    .line 38
    invoke-static {p0}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z
    :try_end_28
    .catchall {:try_start_19 .. :try_end_28} :catchall_29

    .line 39
    .line 40
    .line 41
    goto :goto_2d

    .line 42
    :catchall_29
    move-exception p0

    .line 43
    :try_start_2a
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;
    :try_end_2d
    .catchall {:try_start_2a .. :try_end_2d} :catchall_2f

    .line 44
    .line 45
    .line 46
    :cond_2d
    :goto_2d
    monitor-exit v0

    .line 47
    return-void

    .line 48
    :catchall_2f
    move-exception p0

    .line 49
    goto :goto_39

    .line 50
    :cond_31
    :try_start_31
    const-string p0, "CMT_WORKER_RUNNING_THIS_JOB: ki\u1ec3m tra tr\u1ea1ng th\u00e1i phi\u00ean tr\u01b0\u1edbc khi ti\u1ebfp t\u1ee5c"

    .line 51
    .line 52
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    invoke-direct {v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v1
    :try_end_39
    .catchall {:try_start_31 .. :try_end_39} :catchall_2f

    .line 58
    :goto_39
    monitor-exit v0

    .line 59
    throw p0
.end method

.method public static computeEngineResume(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZZZZZZZZ)Lcom/xuannguyen/cmtoppo/core/EngineResume;
    .registers 36

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move/from16 v5, p8

    if-nez p1, :cond_11

    .line 1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 2
    :cond_11
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v6

    if-nez v6, :cond_41

    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRegionSwitch()Z

    move-result v6

    if-nez v6, :cond_41

    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    move-result v6

    if-nez v6, :cond_41

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    move-result v6

    if-nez v6, :cond_41

    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoPreloadStage2()Z

    move-result v6

    if-nez v6, :cond_41

    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    move-result v6

    if-nez v6, :cond_41

    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    move-result v6

    if-nez v6, :cond_41

    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    move-result v6

    if-eqz v6, :cond_51

    .line 4
    :cond_41
    const-string v6, "done"

    invoke-virtual {v0, v6}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    move-result v6

    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sourceSlot:Ljava/lang/String;

    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->probeBoot:Ljava/lang/String;

    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineStepRaw:Ljava/lang/String;

    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    if-eqz v6, :cond_54

    :cond_51
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_54
    if-eqz p6, :cond_59

    .line 5
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CANCELLED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 6
    :cond_59
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    move-result v6

    const-string v11, "write.started"

    const-string v12, "worker.requested"

    const-string v13, ""

    const-string v15, "b"

    const/16 p6, 0xa

    const-string v14, "a"

    move/from16 v16, v6

    const/16 v17, 0x0

    const/16 v18, 0x0

    if-eqz v16, :cond_23b

    .line 7
    const-string v6, "vivo.trust.failed"

    .line 8
    invoke-interface {v10, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7c

    .line 9
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 10
    :cond_7c
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    move-result v6

    if-nez v6, :cond_231

    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    move-result v6

    if-nez v6, :cond_231

    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    move-result v6

    if-eqz v6, :cond_90

    goto/16 :goto_231

    :cond_90
    if-eqz p10, :cond_9c

    .line 11
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_99

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_99
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 12
    :cond_9c
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    move-result v6

    if-eqz v6, :cond_ae

    if-eqz p7, :cond_ae

    .line 13
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_ab

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_ab
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 14
    :cond_ae
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v6

    if-eqz v6, :cond_c0

    if-eqz v5, :cond_c0

    .line 15
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_bd

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_bd
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 16
    :cond_c0
    invoke-virtual/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    move-result v6

    if-eqz v6, :cond_d2

    if-eqz p9, :cond_d2

    .line 17
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_cf

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_cf
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_d2
    move-object/from16 v19, v13

    if-eqz v9, :cond_e7

    const/4 v6, 0x1

    .line 18
    new-array v13, v6, [C

    aput-char p6, v13, v17

    invoke-static {v9, v13}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_e7

    move/from16 v9, p6

    invoke-static {v6, v9}, Lkotlin/text/StringsKt;->substringAfterLast$default(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v18

    :cond_e7
    if-nez v18, :cond_ec

    move-object/from16 v13, v19

    goto :goto_ee

    :cond_ec
    move-object/from16 v13, v18

    .line 19
    :goto_ee
    invoke-static {v0, v5}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Z)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 20
    invoke-interface {v10, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 21
    const-string v0, "vivo.region_switch.started"

    .line 22
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 23
    const-string v0, "vivo.sm31.started"

    .line 24
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 25
    const-string v0, "vivo.rf_upgrade.started"

    .line 26
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 27
    const-string v0, "vivo.preload_stage2.started"

    .line 28
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 29
    const-string v0, "vivo.cn_camera.started"

    .line 30
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 31
    const-string v0, "vivo.ue.ksuccess"

    .line 32
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 33
    const-string v0, "vivo.postfix.failed"

    .line 34
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 35
    const-string v0, "vivo.sm31.failed"

    .line 36
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 37
    const-string v0, "vivo.rf_upgrade.failed"

    .line 38
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 39
    const-string v0, "vivo.preload_stage2.failed"

    .line 40
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 41
    const-string v0, "vivo.cn_camera.failed"

    .line 42
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15e

    .line 43
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->VIVO_STARTED_STEPS:Ljava/util/Set;

    invoke-interface {v0, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15b

    goto :goto_15e

    :cond_15b
    move/from16 v6, v17

    goto :goto_15f

    :cond_15e
    :goto_15e
    const/4 v6, 0x1

    :goto_15f
    if-nez v6, :cond_16b

    .line 44
    invoke-interface {v10, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_168

    goto :goto_16b

    .line 45
    :cond_168
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_16b
    :goto_16b
    if-nez v8, :cond_170

    .line 46
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 47
    :cond_170
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_17b

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 48
    :cond_17b
    filled-new-array {v14, v15}, [Ljava/lang/String;

    move-result-object v0

    .line 49
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    .line 50
    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v7}, Lkotlin/collections/CollectionsKt;->contains(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_22e

    filled-new-array {v14, v15}, [Ljava/lang/String;

    move-result-object v0

    .line 51
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    .line 52
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v0, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a4

    goto/16 :goto_22e

    .line 53
    :cond_1a4
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1f0

    .line 54
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_1b1

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 55
    :cond_1b1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1cc

    .line 56
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1c2

    .line 57
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->TARGET_UNCOMMITTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_1c2
    if-nez v6, :cond_1c9

    if-nez p12, :cond_1c9

    .line 58
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_1c9
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->SOURCE_REBOOTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_1cc
    if-nez v6, :cond_1db

    if-nez p12, :cond_1db

    if-eqz p13, :cond_1db

    .line 59
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1db

    .line 60
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_1db
    if-eqz v6, :cond_1ed

    .line 61
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1ea

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_1ea

    goto :goto_1ed

    .line 62
    :cond_1ea
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 63
    :cond_1ed
    :goto_1ed
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CHECK_WORKER:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 64
    :cond_1f0
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1f9

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 65
    :cond_1f9
    invoke-virtual {v2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_212

    .line 66
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_208

    .line 67
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->TARGET_UNCOMMITTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_208
    if-nez v6, :cond_20f

    if-nez p12, :cond_20f

    .line 68
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_20f
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->SOURCE_REBOOTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 69
    :cond_212
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_21b

    .line 70
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 71
    :cond_21b
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_222

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_222
    if-eqz v6, :cond_22b

    .line 72
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_22b

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CHECK_WORKER:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 73
    :cond_22b
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 74
    :cond_22e
    :goto_22e
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 75
    :cond_231
    :goto_231
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_238

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_238
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_23b
    move-object/from16 v19, v13

    .line 76
    invoke-static {v0, v5}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Z)Z

    move-result v5

    .line 77
    const-string v6, "engine.session"

    const-string v13, "engine.step"

    if-nez v5, :cond_276

    filled-new-array {v6, v13, v11}, [Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    .line 78
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    move-result v20

    if-eqz v20, :cond_256

    goto :goto_276

    .line 79
    :cond_256
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_25a
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_276

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move/from16 p1, v5

    move-object/from16 v5, v20

    check-cast v5, Ljava/lang/String;

    .line 80
    invoke-virtual {v0, v5}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_273

    .line 81
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_273
    move/from16 v5, p1

    goto :goto_25a

    :cond_276
    :goto_276
    move/from16 p1, v5

    .line 82
    invoke-interface {v10, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_292

    .line 83
    const-string v5, "operation.prepare"

    .line 84
    invoke-interface {v10, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_292

    .line 85
    const-string v5, "preflight.ok"

    .line 86
    invoke-interface {v10, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_28f

    goto :goto_292

    :cond_28f
    move/from16 v5, v17

    goto :goto_293

    :cond_292
    :goto_292
    const/4 v5, 0x1

    :goto_293
    if-nez p1, :cond_29a

    if-nez v5, :cond_29a

    .line 87
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 88
    :cond_29a
    invoke-interface {v10, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2a7

    .line 89
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineSessionRaw:Ljava/lang/String;

    if-nez v6, :cond_2a9

    .line 90
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_2a7
    move-object/from16 v6, v19

    :cond_2a9
    if-nez v5, :cond_2b4

    .line 91
    invoke-interface {v10, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2b4

    .line 92
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_2b4
    move/from16 p7, v5

    const/4 v11, 0x1

    .line 93
    new-array v5, v11, [C

    const/16 v20, 0xa

    aput-char v20, v5, v17

    invoke-static {v6, v5}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v21, v7

    new-array v7, v11, [C

    aput-char v20, v7, v17

    invoke-static {v5, v7}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    move-result-object v5

    if-eqz p7, :cond_336

    .line 94
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    const/4 v11, 0x5

    if-ne v7, v11, :cond_333

    move/from16 v7, v17

    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    const-string v7, "CMT_ENGINE_2"

    invoke-static {v11, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_333

    const/4 v7, 0x3

    const/4 v11, 0x1

    invoke-interface {v5, v11, v7}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v20

    if-eqz v20, :cond_2f1

    .line 95
    invoke-interface/range {v20 .. v20}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_2f1

    goto :goto_30f

    .line 96
    :cond_2f1
    invoke-interface/range {v20 .. v20}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_2f5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_30f

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    move-object/from16 p9, v7

    .line 97
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    invoke-virtual {v7, v11}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_30c

    goto :goto_333

    :cond_30c
    move-object/from16 v7, p9

    goto :goto_2f5

    .line 98
    :cond_30f
    :goto_30f
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    const/4 v7, 0x3

    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-static {v11}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_333

    filled-new-array {v14, v15}, [Ljava/lang/String;

    move-result-object v7

    .line 99
    invoke-static {v7}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v7

    move-object/from16 v20, v8

    const/4 v11, 0x4

    .line 100
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_338

    .line 101
    :cond_333
    :goto_333
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_336
    move-object/from16 v20, v8

    :cond_338
    if-eqz p7, :cond_343

    const/4 v7, 0x3

    .line 102
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ljava/lang/String;

    goto :goto_356

    :cond_343
    if-nez v20, :cond_354

    if-nez p1, :cond_351

    .line 103
    invoke-interface {v10, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_34e

    goto :goto_351

    .line 104
    :cond_34e
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_351
    :goto_351
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_354
    move-object/from16 v8, v20

    .line 105
    :goto_356
    sget-object v7, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_361

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_361
    if-eqz p7, :cond_36c

    const/4 v11, 0x4

    .line 106
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Ljava/lang/String;

    goto :goto_36e

    :cond_36c
    move-object/from16 v7, v21

    .line 107
    :goto_36e
    filled-new-array {v14, v15}, [Ljava/lang/String;

    move-result-object v5

    .line 108
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    .line 109
    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5, v7}, Lkotlin/collections/CollectionsKt;->contains(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_58f

    filled-new-array {v14, v15}, [Ljava/lang/String;

    move-result-object v5

    .line 110
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    .line 111
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v5, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_397

    goto/16 :goto_58f

    .line 112
    :cond_397
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3ca

    if-nez p1, :cond_3ca

    .line 113
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_3a6

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_3a6
    if-nez p12, :cond_3c7

    .line 114
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3bc

    .line 115
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3b9

    .line 116
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_3b9
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->TARGET_UNCOMMITTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_3bc
    if-eqz p13, :cond_3c7

    .line 117
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3c7

    .line 118
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 119
    :cond_3c7
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CHECK_WORKER:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 120
    :cond_3ca
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_416

    if-eqz p1, :cond_416

    .line 121
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3ef

    .line 122
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3ec

    if-eqz p11, :cond_3e9

    .line 123
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-eq v1, v0, :cond_3e9

    .line 124
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CONTINUE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 125
    :cond_3e9
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->SOURCE_REBOOTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 126
    :cond_3ec
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->TARGET_UNCOMMITTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_3ef
    if-eqz p11, :cond_400

    if-nez p13, :cond_3f7

    .line 127
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v2, :cond_400

    .line 128
    :cond_3f7
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_400

    .line 129
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CONTINUE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 130
    :cond_400
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_40f

    sget-object v2, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v2, :cond_40f

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CHECK_WORKER:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 131
    :cond_40f
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-eq v1, v2, :cond_463

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 132
    :cond_416
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_41f

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 133
    :cond_41f
    invoke-virtual {v2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_463

    if-nez p1, :cond_435

    if-nez p12, :cond_435

    .line 134
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_432

    .line 135
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_432
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->TARGET_UNCOMMITTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 136
    :cond_435
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_460

    if-eqz p11, :cond_45d

    .line 137
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_45a

    const/4 v11, 0x1

    if-eq v0, v11, :cond_457

    if-nez p13, :cond_454

    .line 138
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_451

    goto :goto_454

    :cond_451
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CHECK_WORKER:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_454
    :goto_454
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CONTINUE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 139
    :cond_457
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 140
    :cond_45a
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CONTINUE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 141
    :cond_45d
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->SOURCE_REBOOTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 142
    :cond_460
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->TARGET_UNCOMMITTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 143
    :cond_463
    invoke-virtual {v3, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_46c

    .line 144
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_46c
    if-nez p1, :cond_478

    .line 145
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v0, :cond_475

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    :cond_475
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->NONE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 146
    :cond_478
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->workerFailureRaw:Ljava/lang/String;

    if-eqz v2, :cond_485

    .line 147
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    const/16 v16, 0x1

    xor-int/lit8 v3, v3, 0x1

    goto :goto_48b

    :cond_485
    const-string v3, "worker.failure"

    .line 148
    invoke-interface {v10, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    .line 149
    :goto_48b
    invoke-interface {v10, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_494

    move-object/from16 v4, v19

    goto :goto_4e2

    :cond_494
    if-eqz v9, :cond_58c

    const/4 v7, 0x0

    .line 150
    invoke-static {v9, v6, v7}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    .line 151
    const-string v5, "\n"

    if-eqz v4, :cond_4a6

    .line 152
    invoke-static {v9, v5, v7}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_4a6

    goto :goto_4a8

    :cond_4a6
    move-object/from16 v9, v18

    :goto_4a8
    if-eqz v9, :cond_58c

    .line 153
    invoke-static {v6, v9}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5}, Lkotlin/text/StringsKt;->removeSuffix(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 154
    const-string v5, "switch"

    const-string v6, "activate_check"

    const-string v7, "guard"

    const-string v8, "verify"

    const-string v9, "update"

    const-string v11, "readback"

    const-string v12, "activate_guard"

    move-object/from16 p8, v5

    move-object/from16 p9, v6

    move-object/from16 p3, v7

    move-object/from16 p4, v8

    move-object/from16 p5, v9

    move-object/from16 p6, v11

    move-object/from16 p7, v12

    filled-new-array/range {p3 .. p9}, [Ljava/lang/String;

    move-result-object v5

    .line 155
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    .line 156
    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4de

    move-object/from16 v18, v4

    :cond_4de
    if-eqz v18, :cond_58c

    move-object/from16 v4, v18

    .line 157
    :goto_4e2
    const-string v5, "engine.cancel.intent"

    .line 158
    invoke-interface {v10, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4fc

    .line 159
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_4f9

    const/4 v11, 0x1

    if-eq v0, v11, :cond_4f6

    .line 160
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CHECK_WORKER:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 161
    :cond_4f6
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 162
    :cond_4f9
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 163
    :cond_4fc
    const-string v5, "engine.trust.failed"

    .line 164
    invoke-interface {v10, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_589

    .line 165
    const-string v5, "\\bengine_(reconcile_stop|trust_restore|capacity_[a-z_]+)\\b"

    .line 166
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v2, :cond_512

    move-object/from16 v13, v19

    goto :goto_513

    :cond_512
    move-object v13, v2

    .line 167
    :goto_513
    invoke-virtual {v5, v13}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-nez v2, :cond_589

    .line 168
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineReconcile:Ljava/lang/String;

    .line 169
    const-string v2, "STOP_AND_REPORT"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_589

    .line 170
    const-string v0, "update"

    if-eqz v3, :cond_542

    const-string v2, "switch"

    const-string v3, "activate_check"

    const-string v5, "readback"

    const-string v6, "activate_guard"

    filled-new-array {v0, v5, v6, v2, v3}, [Ljava/lang/String;

    move-result-object v2

    .line 171
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    .line 172
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_542

    goto :goto_589

    .line 173
    :cond_542
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-ne v1, v2, :cond_549

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->RUNNING:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 174
    :cond_549
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    if-eq v1, v2, :cond_550

    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CHECK_WORKER:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 175
    :cond_550
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_559

    .line 176
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 177
    :cond_559
    const-string v0, "switch"

    const-string v1, "activate_check"

    const-string v2, ""

    const-string v3, "guard"

    const-string v5, "verify"

    const-string v6, "readback"

    const-string v7, "activate_guard"

    move-object/from16 p5, v0

    move-object/from16 p6, v1

    move-object/from16 p0, v2

    move-object/from16 p1, v3

    move-object/from16 p2, v5

    move-object/from16 p3, v6

    move-object/from16 p4, v7

    filled-new-array/range {p0 .. p6}, [Ljava/lang/String;

    move-result-object v0

    .line 178
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    .line 179
    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_586

    .line 180
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->CONTINUE:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 181
    :cond_586
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 182
    :cond_589
    :goto_589
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 183
    :cond_58c
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0

    .line 184
    :cond_58f
    :goto_58f
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    return-object v0
.end method

.method public static currentBootStamp()Ljava/lang/String;
    .registers 6

    .line 1
    const-string v0, "btime "

    .line 2
    .line 3
    :try_start_2
    new-instance v1, Ljava/io/File;

    .line 4
    .line 5
    const-string v2, "/proc/stat"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 11
    .line 12
    new-instance v3, Ljava/io/InputStreamReader;

    .line 13
    .line 14
    new-instance v4, Ljava/io/FileInputStream;

    .line 15
    .line 16
    invoke-direct {v4, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v3, v4, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Ljava/io/BufferedReader;

    .line 23
    .line 24
    const/16 v2, 0x2000

    .line 25
    .line 26
    invoke-direct {v1, v3, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_1c
    .catchall {:try_start_2 .. :try_end_1c} :catchall_7d

    .line 27
    .line 28
    .line 29
    :try_start_1c
    invoke-static {v1}, Lkotlin/UnsignedKt;->lineSequence(Ljava/io/BufferedReader;)Lkotlin/sequences/Sequence;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lkotlin/sequences/ConstrainedOnceSequence;

    .line 34
    .line 35
    invoke-virtual {v2}, Lkotlin/sequences/ConstrainedOnceSequence;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    :cond_26
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_6f

    .line 44
    .line 45
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    move-object v4, v3

    .line 50
    check-cast v4, Ljava/lang/String;

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    invoke-static {v4, v0, v5}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_26

    .line 58
    .line 59
    check-cast v3, Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v0, v3}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0
    :try_end_48
    .catchall {:try_start_1c .. :try_end_48} :catchall_6d

    .line 73
    :try_start_48
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    .line 74
    .line 75
    .line 76
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v2, "btime:"

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 94
    .line 95
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_65

    .line 100
    .line 101
    goto :goto_82

    .line 102
    :cond_65
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 103
    .line 104
    const-string v1, "Check failed."

    .line 105
    .line 106
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw v0
    :try_end_6d
    .catchall {:try_start_48 .. :try_end_6d} :catchall_7d

    .line 110
    :catchall_6d
    move-exception v0

    .line 111
    goto :goto_77

    .line 112
    :cond_6f
    :try_start_6f
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 113
    .line 114
    const-string v2, "Sequence contains no element matching the predicate."

    .line 115
    .line 116
    invoke-direct {v0, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw v0
    :try_end_77
    .catchall {:try_start_6f .. :try_end_77} :catchall_6d

    .line 120
    :goto_77
    :try_start_77
    throw v0
    :try_end_78
    .catchall {:try_start_77 .. :try_end_78} :catchall_78

    .line 121
    :catchall_78
    move-exception v2

    .line 122
    :try_start_79
    invoke-static {v1, v0}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 123
    .line 124
    .line 125
    throw v2
    :try_end_7d
    .catchall {:try_start_79 .. :try_end_7d} :catchall_7d

    .line 126
    :catchall_7d
    move-exception v0

    .line 127
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    :goto_82
    instance-of v1, v0, Lkotlin/Result$Failure;

    .line 132
    .line 133
    if-eqz v1, :cond_88

    .line 134
    .line 135
    const-string v0, ""

    .line 136
    .line 137
    :cond_88
    check-cast v0, Ljava/lang/String;

    .line 138
    .line 139
    return-object v0
.end method

.method public static detectCrossedWriteBoundary(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z
    .registers 15

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->executionJsonlRaw:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->executorStateRaw:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    if-nez v0, :cond_17

    .line 12
    .line 13
    if-eqz p1, :cond_15

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-ne v0, v5, :cond_15

    .line 20
    .line 21
    goto :goto_17

    .line 22
    :cond_15
    move v0, v4

    .line 23
    goto :goto_18

    .line 24
    :cond_17
    :goto_17
    move v0, v5

    .line 25
    :goto_18
    iget-boolean v6, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isVivoContract:Z

    .line 26
    .line 27
    if-nez v6, :cond_27

    .line 28
    .line 29
    if-eqz p1, :cond_25

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-ne v6, v5, :cond_25

    .line 36
    .line 37
    goto :goto_27

    .line 38
    :cond_25
    move v6, v4

    .line 39
    goto :goto_28

    .line 40
    :cond_27
    :goto_27
    move v6, v5

    .line 41
    :goto_28
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineStepRaw:Ljava/lang/String;

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    if-eqz p0, :cond_3e

    .line 45
    .line 46
    new-array v8, v5, [C

    .line 47
    .line 48
    const/16 v9, 0xa

    .line 49
    .line 50
    aput-char v9, v8, v4

    .line 51
    .line 52
    invoke-static {p0, v8}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-eqz p0, :cond_3e

    .line 57
    .line 58
    invoke-static {p0, v9}, Lkotlin/text/StringsKt;->substringAfterLast$default(Ljava/lang/String;C)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    goto :goto_3f

    .line 63
    :cond_3e
    move-object p0, v7

    .line 64
    :goto_3f
    if-nez p0, :cond_43

    .line 65
    .line 66
    const-string p0, ""

    .line 67
    .line 68
    :cond_43
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    :cond_4b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v9

    .line 80
    const-string v10, ".ok"

    .line 81
    .line 82
    const-string v11, ".requested"

    .line 83
    .line 84
    if-eqz v9, :cond_bf

    .line 85
    .line 86
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    check-cast v9, Ljava/lang/String;

    .line 91
    .line 92
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->TIER2_MUTATION_MARKERS:Ljava/util/Set;

    .line 93
    .line 94
    invoke-interface {v12, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v12

    .line 98
    if-eqz v12, :cond_65

    .line 99
    .line 100
    goto/16 :goto_1a0

    .line 101
    .line 102
    :cond_65
    const-string v12, "engine.step"

    .line 103
    .line 104
    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v12

    .line 108
    if-eqz v12, :cond_7b

    .line 109
    .line 110
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->VIVO_STARTED_STEPS:Ljava/util/Set;

    .line 111
    .line 112
    invoke-interface {v9, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    if-nez v9, :cond_1a0

    .line 117
    .line 118
    if-eqz v0, :cond_4b

    .line 119
    .line 120
    if-nez v6, :cond_4b

    .line 121
    .line 122
    goto/16 :goto_1a0

    .line 123
    .line 124
    :cond_7b
    if-eqz v0, :cond_87

    .line 125
    .line 126
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_TIER2_MUTATION_MARKERS:Ljava/util/Set;

    .line 127
    .line 128
    invoke-interface {v12, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v12

    .line 132
    if-eqz v12, :cond_87

    .line 133
    .line 134
    goto/16 :goto_1a0

    .line 135
    .line 136
    :cond_87
    const-string v12, "operation."

    .line 137
    .line 138
    invoke-static {v9, v12, v4}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 139
    .line 140
    .line 141
    move-result v12

    .line 142
    if-eqz v12, :cond_99

    .line 143
    .line 144
    const-string v12, "operation.prepare"

    .line 145
    .line 146
    invoke-virtual {v9, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v12

    .line 150
    if-nez v12, :cond_99

    .line 151
    .line 152
    goto/16 :goto_1a0

    .line 153
    .line 154
    :cond_99
    invoke-static {v9, v11, v4}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 155
    .line 156
    .line 157
    move-result v11

    .line 158
    if-nez v11, :cond_a5

    .line 159
    .line 160
    invoke-static {v9, v10, v4}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    if-eqz v10, :cond_4b

    .line 165
    .line 166
    :cond_a5
    sget-object v10, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->NON_IMAGE_REQUESTED_OR_OK:Ljava/util/Set;

    .line 167
    .line 168
    invoke-interface {v10, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v10

    .line 172
    if-nez v10, :cond_4b

    .line 173
    .line 174
    const-string v10, "boot-check-"

    .line 175
    .line 176
    invoke-static {v9, v10, v4}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 177
    .line 178
    .line 179
    move-result v10

    .line 180
    if-nez v10, :cond_4b

    .line 181
    .line 182
    const-string v10, "interrupted-access-"

    .line 183
    .line 184
    invoke-static {v9, v10, v4}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 185
    .line 186
    .line 187
    move-result v9

    .line 188
    if-nez v9, :cond_4b

    .line 189
    .line 190
    goto/16 :goto_1a0

    .line 191
    .line 192
    :cond_bf
    const-string p0, "prepare"

    .line 193
    .line 194
    if-eqz v2, :cond_f1

    .line 195
    .line 196
    const/4 v0, 0x2

    .line 197
    new-array v0, v0, [C

    .line 198
    .line 199
    fill-array-data v0, :array_1a2

    .line 200
    .line 201
    .line 202
    invoke-static {v2, v0}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-static {v0}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    const/4 v8, 0x7

    .line 215
    if-lt v6, v8, :cond_1a0

    .line 216
    .line 217
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    const-string v8, "CMT_OPERATION_2"

    .line 222
    .line 223
    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    if-eqz v6, :cond_1a0

    .line 228
    .line 229
    const/4 v6, 0x6

    .line 230
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-nez v0, :cond_f1

    .line 239
    .line 240
    goto/16 :goto_1a0

    .line 241
    .line 242
    :cond_f1
    const-string v0, "executor.state"

    .line 243
    .line 244
    invoke-interface {v3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-eqz v0, :cond_fd

    .line 249
    .line 250
    if-nez v2, :cond_fd

    .line 251
    .line 252
    goto/16 :goto_1a0

    .line 253
    .line 254
    :cond_fd
    if-eqz v1, :cond_153

    .line 255
    .line 256
    invoke-static {v1}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-virtual {v0}, Lkotlin/io/LinesSequence;->iterator()Ljava/util/Iterator;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    :cond_107
    :goto_107
    move-object v2, v0

    .line 265
    check-cast v2, Lkotlin/text/LinesIterator;

    .line 266
    .line 267
    invoke-virtual {v2}, Lkotlin/text/LinesIterator;->hasNext()Z

    .line 268
    .line 269
    .line 270
    move-result v6

    .line 271
    if-eqz v6, :cond_153

    .line 272
    .line 273
    invoke-virtual {v2}, Lkotlin/text/LinesIterator;->next()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    check-cast v2, Ljava/lang/String;

    .line 278
    .line 279
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 288
    .line 289
    .line 290
    move-result v6

    .line 291
    if-nez v6, :cond_125

    .line 292
    .line 293
    goto :goto_107

    .line 294
    :cond_125
    :try_start_125
    new-instance v6, Lorg/json/JSONObject;

    .line 295
    .line 296
    invoke-direct {v6, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_12a
    .catchall {:try_start_125 .. :try_end_12a} :catchall_12b

    .line 297
    .line 298
    .line 299
    goto :goto_130

    .line 300
    :catchall_12b
    move-exception v2

    .line 301
    invoke-static {v2}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    :goto_130
    instance-of v2, v6, Lkotlin/Result$Failure;

    .line 306
    .line 307
    if-eqz v2, :cond_135

    .line 308
    .line 309
    move-object v6, v7

    .line 310
    :cond_135
    check-cast v6, Lorg/json/JSONObject;

    .line 311
    .line 312
    if-nez v6, :cond_13a

    .line 313
    .line 314
    goto :goto_1a0

    .line 315
    :cond_13a
    const-string v2, "verb"

    .line 316
    .line 317
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 322
    .line 323
    .line 324
    move-result v8

    .line 325
    if-nez v8, :cond_14c

    .line 326
    .line 327
    const-string v2, "operation"

    .line 328
    .line 329
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    :cond_14c
    invoke-static {v2, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-nez v2, :cond_107

    .line 338
    .line 339
    goto :goto_1a0

    .line 340
    :cond_153
    const-string p0, "execution.jsonl"

    .line 341
    .line 342
    invoke-interface {v3, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result p0

    .line 346
    if-eqz p0, :cond_15e

    .line 347
    .line 348
    if-nez v1, :cond_15e

    .line 349
    .line 350
    goto :goto_1a0

    .line 351
    :cond_15e
    if-eqz p1, :cond_1a1

    .line 352
    .line 353
    iget-object p0, p1, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 354
    .line 355
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 356
    .line 357
    .line 358
    move-result-object p0

    .line 359
    :cond_166
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 360
    .line 361
    .line 362
    move-result p1

    .line 363
    if-eqz p1, :cond_1a1

    .line 364
    .line 365
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object p1

    .line 369
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 370
    .line 371
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 372
    .line 373
    new-instance v1, Ljava/lang/StringBuilder;

    .line 374
    .line 375
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-interface {v3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v0

    .line 392
    if-nez v0, :cond_1a0

    .line 393
    .line 394
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 395
    .line 396
    new-instance v0, Ljava/lang/StringBuilder;

    .line 397
    .line 398
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    invoke-interface {v3, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result p1

    .line 415
    if-eqz p1, :cond_166

    .line 416
    .line 417
    :cond_1a0
    :goto_1a0
    return v5

    .line 418
    :cond_1a1
    return v4

    .line 419
    :array_1a2
    .array-data 2
        0xds
        0xas
    .end array-data
.end method

.method public static evaluateCanCancelEngine(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/EngineResume;Ljava/lang/String;)Z
    .registers 13

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned$default(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p1, :cond_10e

    .line 11
    .line 12
    if-eqz v0, :cond_10e

    .line 13
    .line 14
    sget-object p1, Lcom/xuannguyen/cmtoppo/core/EngineResume;->STOP:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 15
    .line 16
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/EngineResume;->SOURCE_REBOOTED:Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 17
    .line 18
    filled-new-array {p1, v0}, [Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_21

    .line 31
    .line 32
    goto/16 :goto_10e

    .line 33
    .line 34
    :cond_21
    iget-object p1, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineSessionRaw:Ljava/lang/String;

    .line 35
    .line 36
    if-nez p1, :cond_27

    .line 37
    .line 38
    goto/16 :goto_10e

    .line 39
    .line 40
    :cond_27
    const-string p2, "\n"

    .line 41
    .line 42
    invoke-static {p1, p2}, Lkotlin/text/StringsKt;->removeSuffix(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const/4 v0, 0x1

    .line 47
    new-array v2, v0, [C

    .line 48
    .line 49
    const/16 v3, 0xa

    .line 50
    .line 51
    aput-char v3, v2, v1

    .line 52
    .line 53
    invoke-static {p2, v2}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    const/4 v3, 0x5

    .line 62
    if-ne v2, v3, :cond_10e

    .line 63
    .line 64
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const-string v3, "CMT_ENGINE_2"

    .line 69
    .line 70
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_10e

    .line 75
    .line 76
    const/4 v2, 0x3

    .line 77
    invoke-interface {p2, v0, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-eqz v0, :cond_59

    .line 82
    .line 83
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_59

    .line 88
    .line 89
    goto :goto_73

    .line 90
    :cond_59
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    :cond_5d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_73

    .line 99
    .line 100
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    check-cast v3, Ljava/lang/String;

    .line 105
    .line 106
    sget-object v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 107
    .line 108
    invoke-virtual {v4, v3}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-nez v3, :cond_5d

    .line 113
    .line 114
    goto/16 :goto_10e

    .line 115
    .line 116
    :cond_73
    :goto_73
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 117
    .line 118
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Ljava/lang/String;

    .line 123
    .line 124
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_10e

    .line 129
    .line 130
    const-string v0, "a"

    .line 131
    .line 132
    const-string v2, "b"

    .line 133
    .line 134
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    const/4 v2, 0x4

    .line 143
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_10e

    .line 152
    .line 153
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    check-cast p2, Ljava/lang/String;

    .line 158
    .line 159
    invoke-static {p3, p2}, Lkotlin/text/StringsKt__StringsJVMKt;->equals(Ljava/lang/String;Ljava/lang/String;)Z

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    if-nez p2, :cond_a5

    .line 164
    .line 165
    goto :goto_10e

    .line 166
    :cond_a5
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineStepRaw:Ljava/lang/String;

    .line 167
    .line 168
    if-nez p2, :cond_aa

    .line 169
    .line 170
    goto :goto_10e

    .line 171
    :cond_aa
    invoke-static {p2, p1, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 172
    .line 173
    .line 174
    move-result p3

    .line 175
    if-eqz p3, :cond_10e

    .line 176
    .line 177
    const-string p3, "guard\n"

    .line 178
    .line 179
    const-string v0, "verify\n"

    .line 180
    .line 181
    const-string v2, "update\n"

    .line 182
    .line 183
    const-string v3, "readback\n"

    .line 184
    .line 185
    const-string v4, "activate_guard\n"

    .line 186
    .line 187
    filled-new-array {p3, v0, v2, v3, v4}, [Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    invoke-static {p3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    invoke-static {p1, p2}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    invoke-interface {p3, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-nez p1, :cond_cd

    .line 204
    .line 205
    goto :goto_10e

    .line 206
    :cond_cd
    const-string v2, "engine.switch.requested"

    .line 207
    .line 208
    const-string v3, "engine.activated"

    .line 209
    .line 210
    const-string v4, "activated.ok"

    .line 211
    .line 212
    const-string v5, "apex.late.requested"

    .line 213
    .line 214
    const-string v6, "apex.late.ok"

    .line 215
    .line 216
    const-string v7, "engine.trust.failed"

    .line 217
    .line 218
    const-string v8, "done"

    .line 219
    .line 220
    filled-new-array/range {v2 .. v8}, [Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-static {p1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 229
    .line 230
    .line 231
    move-result p2

    .line 232
    if-eqz p2, :cond_ea

    .line 233
    .line 234
    goto :goto_101

    .line 235
    :cond_ea
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    :cond_ee
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 240
    .line 241
    .line 242
    move-result p2

    .line 243
    if-eqz p2, :cond_101

    .line 244
    .line 245
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    check-cast p2, Ljava/lang/String;

    .line 250
    .line 251
    invoke-virtual {p0, p2}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 252
    .line 253
    .line 254
    move-result p2

    .line 255
    if-eqz p2, :cond_ee

    .line 256
    .line 257
    goto :goto_10e

    .line 258
    :cond_101
    :goto_101
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->contractHasCapacity:Ljava/lang/Boolean;

    .line 259
    .line 260
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 261
    .line 262
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result p0

    .line 266
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 267
    .line 268
    .line 269
    move-result-object p0
    :try_end_10d
    .catchall {:try_start_0 .. :try_end_10d} :catchall_10f

    .line 270
    goto :goto_115

    .line 271
    :cond_10e
    :goto_10e
    return v1

    .line 272
    :catchall_10f
    move-exception v0

    .line 273
    move-object p0, v0

    .line 274
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    :goto_115
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 279
    .line 280
    instance-of p2, p0, Lkotlin/Result$Failure;

    .line 281
    .line 282
    if-eqz p2, :cond_11c

    .line 283
    .line 284
    move-object p0, p1

    .line 285
    :cond_11c
    check-cast p0, Ljava/lang/Boolean;

    .line 286
    .line 287
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 288
    .line 289
    .line 290
    move-result p0

    .line 291
    return p0
.end method

.method public static evaluateEngineCancelled(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z
    .registers 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "|"

    .line 4
    .line 5
    :try_start_4
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->jobDir:Ljava/io/File;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_a

    .line 9
    .line 10
    goto :goto_14

    .line 11
    :cond_a
    iget-boolean v4, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z
    :try_end_c
    .catchall {:try_start_4 .. :try_end_c} :catchall_36a

    .line 12
    .line 13
    const-string v5, "Check failed."

    .line 14
    .line 15
    if-eqz v4, :cond_364

    .line 16
    .line 17
    :try_start_10
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineCancelledRaw:Ljava/lang/String;

    .line 18
    .line 19
    if-nez v4, :cond_15

    .line 20
    .line 21
    :goto_14
    return v3

    .line 22
    :cond_15
    new-instance v6, Lorg/json/JSONObject;

    .line 23
    .line 24
    invoke-direct {v6, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->profileSha:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->effectiveContractSha:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sessionSha:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->usersProfileRaw:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 48
    .line 49
    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 50
    .line 51
    .line 52
    move-result-object v12

    .line 53
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {v12}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v12

    .line 60
    invoke-virtual {v12, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v12

    .line 64
    if-eqz v12, :cond_35e

    .line 65
    .line 66
    new-instance v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 67
    .line 68
    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 69
    .line 70
    .line 71
    move-result-object v14

    .line 72
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    const/16 v18, 0x0

    .line 76
    .line 77
    const/16 v19, 0x1e

    .line 78
    .line 79
    const/4 v15, 0x0

    .line 80
    const/16 v16, 0x0

    .line 81
    .line 82
    const/16 v17, 0x0

    .line 83
    .line 84
    invoke-direct/range {v13 .. v19}, Lcom/xuannguyen/cmtoppo/core/RomProfile;-><init>([BLjava/lang/String;Lcom/xuannguyen/cmtoppo/core/RuntimePackage;Lcom/xuannguyen/cmtoppo/core/UeCatalog$LiteRuntime;Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v13}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-eqz v7, :cond_358

    .line 92
    .line 93
    iget-object v7, v13, Lcom/xuannguyen/cmtoppo/core/RomProfile;->effectiveContractHash:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_358

    .line 100
    .line 101
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->effectiveContractRaw:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    invoke-virtual {v7, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-eqz v7, :cond_352

    .line 122
    .line 123
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sessionPlanRaw:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    invoke-virtual {v7, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    if-eqz v7, :cond_34c

    .line 144
    .line 145
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineSessionRaw:Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    const-string v12, "\n"

    .line 151
    .line 152
    invoke-static {v7, v12}, Lkotlin/text/StringsKt;->removeSuffix(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v12

    .line 156
    const/4 v13, 0x1

    .line 157
    new-array v14, v13, [C

    .line 158
    .line 159
    const/16 v15, 0xa

    .line 160
    .line 161
    aput-char v15, v14, v3

    .line 162
    .line 163
    invoke-static {v12, v14}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 164
    .line 165
    .line 166
    move-result-object v12

    .line 167
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 168
    .line 169
    .line 170
    move-result v14

    .line 171
    const/4 v15, 0x5

    .line 172
    if-ne v14, v15, :cond_346

    .line 173
    .line 174
    invoke-interface {v12, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    const-string v14, "CMT_ENGINE_2"

    .line 179
    .line 180
    invoke-static {v3, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    if-eqz v3, :cond_346

    .line 185
    .line 186
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 187
    .line 188
    const/4 v3, 0x3

    .line 189
    invoke-interface {v12, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    check-cast v14, Ljava/lang/String;

    .line 194
    .line 195
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v14

    .line 199
    if-eqz v14, :cond_346

    .line 200
    .line 201
    const-string v14, "contract.json"

    .line 202
    .line 203
    const/high16 v15, 0x40000

    .line 204
    .line 205
    invoke-static {v2, v14, v15}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v14

    .line 209
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    const-string v15, "engine.approval"

    .line 213
    .line 214
    const/16 v3, 0x400

    .line 215
    .line 216
    invoke-static {v2, v15, v3}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    invoke-interface {v12, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v15

    .line 227
    invoke-virtual {v14, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 228
    .line 229
    .line 230
    move-result-object v14

    .line 231
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v14

    .line 238
    invoke-static {v15, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v14

    .line 242
    if-eqz v14, :cond_340

    .line 243
    .line 244
    const/4 v14, 0x2

    .line 245
    invoke-interface {v12, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v14

    .line 249
    invoke-virtual {v3, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    invoke-static {v14, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    if-eqz v3, :cond_340

    .line 265
    .line 266
    const-string v3, "schema"

    .line 267
    .line 268
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    if-ne v3, v13, :cond_33a

    .line 273
    .line 274
    const-string v3, "phase"

    .line 275
    .line 276
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    const-string v14, "CANCELLED"

    .line 281
    .line 282
    invoke-static {v3, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    if-eqz v3, :cond_33a

    .line 287
    .line 288
    const-string v3, "session"

    .line 289
    .line 290
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v14

    .line 298
    invoke-static {v3, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    if-eqz v3, :cond_33a

    .line 303
    .line 304
    const-string v3, "profileSha256"

    .line 305
    .line 306
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    if-eqz v3, :cond_33a

    .line 315
    .line 316
    const-string v3, "contractSha256"

    .line 317
    .line 318
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v3

    .line 326
    if-eqz v3, :cond_33a

    .line 327
    .line 328
    const-string v3, "planSha256"

    .line 329
    .line 330
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    invoke-static {v3, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v3

    .line 338
    if-eqz v3, :cond_33a

    .line 339
    .line 340
    const-string v3, "engineSessionSha256"

    .line 341
    .line 342
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 347
    .line 348
    .line 349
    move-result-object v7

    .line 350
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 351
    .line 352
    .line 353
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v7

    .line 357
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    if-eqz v3, :cond_33a

    .line 362
    .line 363
    const-string v3, "sourceSlot"

    .line 364
    .line 365
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    const/4 v7, 0x4

    .line 370
    invoke-interface {v12, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v8

    .line 374
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v3

    .line 378
    if-eqz v3, :cond_33a

    .line 379
    .line 380
    invoke-interface {v12, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sourceSlot:Ljava/lang/String;

    .line 385
    .line 386
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v3

    .line 390
    if-eqz v3, :cond_33a

    .line 391
    .line 392
    const-string v3, "a"

    .line 393
    .line 394
    const-string v8, "b"

    .line 395
    .line 396
    filled-new-array {v3, v8}, [Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    invoke-interface {v12, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v7

    .line 408
    invoke-interface {v3, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v3

    .line 412
    if-eqz v3, :cond_33a

    .line 413
    .line 414
    const-string v3, "bootStamp"

    .line 415
    .line 416
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v3

    .line 420
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 421
    .line 422
    .line 423
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 424
    .line 425
    .line 426
    move-result v7

    .line 427
    if-eqz v7, :cond_334

    .line 428
    .line 429
    const-string v7, "bootChanged"

    .line 430
    .line 431
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 432
    .line 433
    .line 434
    move-result v7

    .line 435
    const/4 v8, 0x3

    .line 436
    invoke-interface {v12, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v8

    .line 440
    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v3

    .line 444
    xor-int/2addr v3, v13

    .line 445
    if-ne v7, v3, :cond_334

    .line 446
    .line 447
    const-string v3, "engine"

    .line 448
    .line 449
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    const-string v7, "IDLE"

    .line 454
    .line 455
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v3

    .line 459
    if-eqz v3, :cond_32e

    .line 460
    .line 461
    const-string v3, "snapshot"

    .line 462
    .line 463
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 464
    .line 465
    .line 466
    move-result v3

    .line 467
    if-nez v3, :cond_32e

    .line 468
    .line 469
    const-string v3, "merge"

    .line 470
    .line 471
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 472
    .line 473
    .line 474
    move-result v3

    .line 475
    if-nez v3, :cond_32e

    .line 476
    .line 477
    const-string v18, "bcbEmpty"

    .line 478
    .line 479
    const-string v19, "sourceSuccessful"

    .line 480
    .line 481
    const-string v20, "hashesUnchanged"

    .line 482
    .line 483
    const-string v21, "gptUnchanged"

    .line 484
    .line 485
    const-string v22, "stockCert"

    .line 486
    .line 487
    const-string v23, "allocationsReleased"

    .line 488
    .line 489
    filled-new-array/range {v18 .. v23}, [Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v3

    .line 493
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 494
    .line 495
    .line 496
    move-result-object v3

    .line 497
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 498
    .line 499
    .line 500
    move-result-object v3

    .line 501
    :goto_1f4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 502
    .line 503
    .line 504
    move-result v7

    .line 505
    if-eqz v7, :cond_20d

    .line 506
    .line 507
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v7

    .line 511
    check-cast v7, Ljava/lang/String;

    .line 512
    .line 513
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 514
    .line 515
    .line 516
    move-result v7

    .line 517
    if-eqz v7, :cond_207

    .line 518
    .line 519
    goto :goto_1f4

    .line 520
    :cond_207
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 521
    .line 522
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    throw v0

    .line 526
    :cond_20d
    const-string v3, "helperSha256"

    .line 527
    .line 528
    invoke-virtual {v6, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v12

    .line 532
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 533
    .line 534
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v3, v12}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 538
    .line 539
    .line 540
    move-result v3

    .line 541
    if-eqz v3, :cond_328

    .line 542
    .line 543
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->executorRequestRaw:Ljava/lang/String;

    .line 544
    .line 545
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 546
    .line 547
    .line 548
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v3

    .line 556
    invoke-static {v3}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 561
    .line 562
    .line 563
    move-result v6

    .line 564
    const/4 v7, 0x7

    .line 565
    if-ne v6, v7, :cond_322

    .line 566
    .line 567
    const/4 v6, 0x5

    .line 568
    invoke-static {v3, v6}, Lkotlin/collections/CollectionsKt;->take(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 569
    .line 570
    .line 571
    move-result-object v3

    .line 572
    const-string v6, "CMT_EXECUTOR_REQUEST_2"

    .line 573
    .line 574
    filled-new-array {v6, v9, v10, v11, v12}, [Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v6

    .line 578
    invoke-static {v6}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 579
    .line 580
    .line 581
    move-result-object v6

    .line 582
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v3

    .line 586
    if-eqz v3, :cond_322

    .line 587
    .line 588
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->operationEngineCancelRaw:Ljava/lang/String;

    .line 589
    .line 590
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 591
    .line 592
    .line 593
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    invoke-static {v3}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 602
    .line 603
    .line 604
    move-result-object v3

    .line 605
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 606
    .line 607
    .line 608
    move-result v6

    .line 609
    const/16 v7, 0xb

    .line 610
    .line 611
    if-ne v6, v7, :cond_31c

    .line 612
    .line 613
    const/16 v6, 0x8

    .line 614
    .line 615
    invoke-static {v3, v6}, Lkotlin/collections/CollectionsKt;->take(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 616
    .line 617
    .line 618
    move-result-object v15

    .line 619
    const-string v7, "CMT_OPERATION_2"

    .line 620
    .line 621
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    new-instance v8, Ljava/lang/StringBuilder;

    .line 626
    .line 627
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 634
    .line 635
    .line 636
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 637
    .line 638
    .line 639
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 640
    .line 641
    .line 642
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 643
    .line 644
    .line 645
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 646
    .line 647
    .line 648
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 649
    .line 650
    .line 651
    const-string v1, "|engine_cancel"

    .line 652
    .line 653
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 654
    .line 655
    .line 656
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v1

    .line 660
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 661
    .line 662
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 663
    .line 664
    .line 665
    move-result-object v1

    .line 666
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 667
    .line 668
    .line 669
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 670
    .line 671
    .line 672
    move-result-object v8

    .line 673
    const-string v13, "engine_cancel"

    .line 674
    .line 675
    const-string v14, "14"

    .line 676
    .line 677
    filled-new-array/range {v7 .. v14}, [Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 682
    .line 683
    .line 684
    move-result-object v1

    .line 685
    invoke-virtual {v15, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 686
    .line 687
    .line 688
    move-result v1

    .line 689
    if-eqz v1, :cond_31c

    .line 690
    .line 691
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX32:Lkotlin/text/Regex;

    .line 692
    .line 693
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v6

    .line 697
    check-cast v6, Ljava/lang/CharSequence;

    .line 698
    .line 699
    invoke-virtual {v1, v6}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 700
    .line 701
    .line 702
    move-result v1

    .line 703
    if-eqz v1, :cond_31c

    .line 704
    .line 705
    const/16 v1, 0x9

    .line 706
    .line 707
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 708
    .line 709
    .line 710
    move-result-object v1

    .line 711
    const-string v6, "COMMITTED"

    .line 712
    .line 713
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 714
    .line 715
    .line 716
    move-result v1

    .line 717
    if-eqz v1, :cond_31c

    .line 718
    .line 719
    const/16 v1, 0xa

    .line 720
    .line 721
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 722
    .line 723
    .line 724
    move-result-object v1

    .line 725
    invoke-virtual {v4, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 726
    .line 727
    .line 728
    move-result-object v2

    .line 729
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 730
    .line 731
    .line 732
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 733
    .line 734
    .line 735
    move-result-object v2

    .line 736
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 737
    .line 738
    .line 739
    move-result v1

    .line 740
    if-eqz v1, :cond_31c

    .line 741
    .line 742
    const-string v1, "engine.switch.requested"

    .line 743
    .line 744
    const-string v2, "engine.activated"

    .line 745
    .line 746
    const-string v3, "activated.ok"

    .line 747
    .line 748
    const-string v4, "done"

    .line 749
    .line 750
    filled-new-array {v1, v2, v3, v4}, [Ljava/lang/String;

    .line 751
    .line 752
    .line 753
    move-result-object v1

    .line 754
    invoke-static {v1}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 755
    .line 756
    .line 757
    move-result-object v1

    .line 758
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 759
    .line 760
    .line 761
    move-result v2

    .line 762
    if-eqz v2, :cond_2fc

    .line 763
    .line 764
    goto :goto_319

    .line 765
    :cond_2fc
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 766
    .line 767
    .line 768
    move-result-object v1

    .line 769
    :goto_300
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 770
    .line 771
    .line 772
    move-result v2

    .line 773
    if-eqz v2, :cond_319

    .line 774
    .line 775
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v2

    .line 779
    check-cast v2, Ljava/lang/String;

    .line 780
    .line 781
    invoke-virtual {v0, v2}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 782
    .line 783
    .line 784
    move-result v2

    .line 785
    if-nez v2, :cond_313

    .line 786
    .line 787
    goto :goto_300

    .line 788
    :cond_313
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 789
    .line 790
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 791
    .line 792
    .line 793
    throw v0

    .line 794
    :cond_319
    :goto_319
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 795
    .line 796
    goto :goto_36f

    .line 797
    :cond_31c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 798
    .line 799
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 800
    .line 801
    .line 802
    throw v0

    .line 803
    :cond_322
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 804
    .line 805
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 806
    .line 807
    .line 808
    throw v0

    .line 809
    :cond_328
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 810
    .line 811
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 812
    .line 813
    .line 814
    throw v0

    .line 815
    :cond_32e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 816
    .line 817
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 818
    .line 819
    .line 820
    throw v0

    .line 821
    :cond_334
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 822
    .line 823
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    throw v0

    .line 827
    :cond_33a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 828
    .line 829
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 830
    .line 831
    .line 832
    throw v0

    .line 833
    :cond_340
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 834
    .line 835
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 836
    .line 837
    .line 838
    throw v0

    .line 839
    :cond_346
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 840
    .line 841
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 842
    .line 843
    .line 844
    throw v0

    .line 845
    :cond_34c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 846
    .line 847
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 848
    .line 849
    .line 850
    throw v0

    .line 851
    :cond_352
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 852
    .line 853
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 854
    .line 855
    .line 856
    throw v0

    .line 857
    :cond_358
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 858
    .line 859
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 860
    .line 861
    .line 862
    throw v0

    .line 863
    :cond_35e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 864
    .line 865
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 866
    .line 867
    .line 868
    throw v0

    .line 869
    :cond_364
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 870
    .line 871
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 872
    .line 873
    .line 874
    throw v0
    :try_end_36a
    .catchall {:try_start_10 .. :try_end_36a} :catchall_36a

    .line 875
    :catchall_36a
    move-exception v0

    .line 876
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 877
    .line 878
    .line 879
    move-result-object v0

    .line 880
    :goto_36f
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 881
    .line 882
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 883
    .line 884
    if-eqz v2, :cond_376

    .line 885
    .line 886
    move-object v0, v1

    .line 887
    :cond_376
    check-cast v0, Ljava/lang/Boolean;

    .line 888
    .line 889
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 890
    .line 891
    .line 892
    move-result v0

    .line 893
    return v0
.end method

.method public static evaluateIncompleteLauncherPrepare(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Z)Z
    .registers 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 6
    .line 7
    const-string v3, "\n"

    .line 8
    .line 9
    const-string v4, "users.before.json"

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    if-nez p2, :cond_e

    .line 13
    .line 14
    return v6

    .line 15
    :cond_e
    :try_start_e
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned$default(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 16
    .line 17
    .line 18
    move-result v5
    :try_end_12
    .catchall {:try_start_e .. :try_end_12} :catchall_3b1

    .line 19
    iget-object v7, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 20
    .line 21
    const-string v8, "Failed requirement."

    .line 22
    .line 23
    if-nez v5, :cond_3ab

    .line 24
    .line 25
    :try_start_18
    const-string v5, "users.apk.sha"

    .line 26
    .line 27
    const/16 v9, 0x80

    .line 28
    .line 29
    invoke-static {v0, v5, v9}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    if-eqz v5, :cond_2b

    .line 34
    .line 35
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5
    :try_end_2a
    .catchall {:try_start_18 .. :try_end_2a} :catchall_3b1

    .line 43
    goto :goto_2c

    .line 44
    :cond_2b
    const/4 v5, 0x0

    .line 45
    :goto_2c
    const-string v10, ""

    .line 46
    .line 47
    if-nez v5, :cond_31

    .line 48
    .line 49
    move-object v5, v10

    .line 50
    :cond_31
    :try_start_31
    invoke-virtual {v2, v5}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    if-eqz v11, :cond_3a5

    .line 55
    .line 56
    sget-object v11, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->TIER1_PREWRITE_MARKERS:Ljava/util/Set;

    .line 57
    .line 58
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->TIER2_MUTATION_MARKERS:Ljava/util/Set;

    .line 59
    .line 60
    check-cast v12, Ljava/lang/Iterable;

    .line 61
    .line 62
    invoke-static {v11, v12}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 63
    .line 64
    .line 65
    move-result-object v11

    .line 66
    sget-object v12, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_TIER2_MUTATION_MARKERS:Ljava/util/Set;

    .line 67
    .line 68
    check-cast v12, Ljava/lang/Iterable;

    .line 69
    .line 70
    invoke-static {v11, v12}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    const-string v12, "users.prepared.json"

    .line 75
    .line 76
    const-string v13, "ota.prepare.ok"

    .line 77
    .line 78
    const-string v14, "prepare.apk"

    .line 79
    .line 80
    const-string v15, "prepare.apk.sha"

    .line 81
    .line 82
    const-string v16, "preservation-private"

    .line 83
    .line 84
    const-string v17, "preservation.backup.json"

    .line 85
    .line 86
    const-string v18, "preservation.prepared.json"

    .line 87
    .line 88
    const-string v19, "art-source.json"

    .line 89
    .line 90
    filled-new-array/range {v12 .. v19}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    invoke-static {v12}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 95
    .line 96
    .line 97
    move-result-object v12

    .line 98
    check-cast v12, Ljava/lang/Iterable;

    .line 99
    .line 100
    invoke-static {v11, v12}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 101
    .line 102
    .line 103
    move-result-object v11

    .line 104
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 105
    .line 106
    .line 107
    move-result v12

    .line 108
    if-eqz v12, :cond_6e

    .line 109
    .line 110
    goto :goto_8b

    .line 111
    :cond_6e
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    :goto_72
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v12

    .line 119
    if-eqz v12, :cond_8b

    .line 120
    .line 121
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    check-cast v12, Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v1, v12}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    if-nez v12, :cond_85

    .line 132
    .line 133
    goto :goto_72

    .line 134
    :cond_85
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 135
    .line 136
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw v0

    .line 140
    :cond_8b
    :goto_8b
    iget-object v11, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->profileSha:Ljava/lang/String;

    .line 141
    .line 142
    if-nez v11, :cond_90

    .line 143
    .line 144
    move-object v11, v10

    .line 145
    :cond_90
    iget-object v12, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->effectiveContractSha:Ljava/lang/String;

    .line 146
    .line 147
    if-nez v12, :cond_95

    .line 148
    .line 149
    move-object v12, v10

    .line 150
    :cond_95
    iget-object v13, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sessionSha:Ljava/lang/String;

    .line 151
    .line 152
    if-nez v13, :cond_9a

    .line 153
    .line 154
    goto :goto_9b

    .line 155
    :cond_9a
    move-object v10, v13

    .line 156
    :goto_9b
    filled-new-array {v11, v12, v10}, [Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v13

    .line 160
    invoke-static {v13}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v13

    .line 164
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 165
    .line 166
    .line 167
    move-result v14

    .line 168
    if-eqz v14, :cond_aa

    .line 169
    .line 170
    goto :goto_c7

    .line 171
    :cond_aa
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object v13

    .line 175
    :goto_ae
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v14

    .line 179
    if-eqz v14, :cond_c7

    .line 180
    .line 181
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v14

    .line 185
    check-cast v14, Ljava/lang/String;

    .line 186
    .line 187
    invoke-virtual {v2, v14}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 188
    .line 189
    .line 190
    move-result v14

    .line 191
    if-eqz v14, :cond_c1

    .line 192
    .line 193
    goto :goto_ae

    .line 194
    :cond_c1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 195
    .line 196
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw v0

    .line 200
    :cond_c7
    :goto_c7
    const-string v2, "ota.prepare.requested"

    .line 201
    .line 202
    const/16 v13, 0x100

    .line 203
    .line 204
    invoke-static {v0, v2, v13}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    new-instance v14, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    if-eqz v2, :cond_39f

    .line 240
    .line 241
    const-string v2, "ota.before.json"

    .line 242
    .line 243
    const-string v3, "ota.after.json"

    .line 244
    .line 245
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    :goto_100
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    const-wide/16 v14, 0x1

    .line 262
    .line 263
    if-eqz v3, :cond_12a

    .line 264
    .line 265
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    check-cast v3, Ljava/lang/String;

    .line 270
    .line 271
    invoke-virtual {v1, v3}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    .line 272
    .line 273
    .line 274
    move-result v16

    .line 275
    if-eqz v16, :cond_124

    .line 276
    .line 277
    invoke-virtual {v1, v3}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sizeOf(Ljava/lang/String;)J

    .line 278
    .line 279
    .line 280
    move-result-wide v16

    .line 281
    cmp-long v3, v14, v16

    .line 282
    .line 283
    if-gtz v3, :cond_124

    .line 284
    .line 285
    const-wide/32 v14, 0x40001

    .line 286
    .line 287
    .line 288
    cmp-long v3, v16, v14

    .line 289
    .line 290
    if-gez v3, :cond_124

    .line 291
    .line 292
    goto :goto_100

    .line 293
    :cond_124
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 294
    .line 295
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw v0

    .line 299
    :cond_12a
    invoke-interface {v7, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    const-wide/32 v16, 0x200001

    .line 304
    .line 305
    .line 306
    const/4 v3, 0x1

    .line 307
    if-eqz v2, :cond_16e

    .line 308
    .line 309
    invoke-virtual {v1, v4}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    if-eqz v2, :cond_168

    .line 314
    .line 315
    invoke-virtual {v1, v4}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sizeOf(Ljava/lang/String;)J

    .line 316
    .line 317
    .line 318
    move-result-wide v1

    .line 319
    cmp-long v9, v14, v1

    .line 320
    .line 321
    if-gtz v9, :cond_168

    .line 322
    .line 323
    cmp-long v1, v1, v16

    .line 324
    .line 325
    if-gez v1, :cond_168

    .line 326
    .line 327
    new-instance v1, Lorg/json/JSONObject;

    .line 328
    .line 329
    new-instance v2, Ljava/io/File;

    .line 330
    .line 331
    invoke-direct {v2, v0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 335
    .line 336
    invoke-static {v2, v4}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    move-object v2, v10

    .line 344
    move v10, v3

    .line 345
    move-object v3, v2

    .line 346
    move-object v4, v1

    .line 347
    move-object v1, v11

    .line 348
    move-object v2, v12

    .line 349
    invoke-static/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateIncompleteLauncherPrepare$lambda$68$requireBound(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    move-object v12, v2

    .line 353
    move-object v11, v5

    .line 354
    move-object v2, v1

    .line 355
    move-object v1, v2

    .line 356
    move-object v2, v12

    .line 357
    move-wide/from16 v20, v14

    .line 358
    .line 359
    goto/16 :goto_24d

    .line 360
    .line 361
    :cond_168
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 362
    .line 363
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    throw v0

    .line 367
    :cond_16e
    move-object v2, v10

    .line 368
    move v10, v3

    .line 369
    move-object v3, v2

    .line 370
    move-object v2, v11

    .line 371
    move-object v11, v5

    .line 372
    invoke-interface {v7}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 373
    .line 374
    .line 375
    move-result-object v4

    .line 376
    check-cast v4, Ljava/lang/Iterable;

    .line 377
    .line 378
    new-instance v5, Ljava/util/ArrayList;

    .line 379
    .line 380
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 381
    .line 382
    .line 383
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    :goto_182
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 388
    .line 389
    .line 390
    move-result v18

    .line 391
    if-eqz v18, :cond_19d

    .line 392
    .line 393
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v18

    .line 397
    move-object/from16 v6, v18

    .line 398
    .line 399
    check-cast v6, Ljava/lang/String;

    .line 400
    .line 401
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->LAUNCHER_BACKUP_RE:Lkotlin/text/Regex;

    .line 402
    .line 403
    invoke-virtual {v9, v6}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 404
    .line 405
    .line 406
    move-result-object v6

    .line 407
    if-eqz v6, :cond_19b

    .line 408
    .line 409
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    :cond_19b
    const/4 v6, 0x0

    .line 413
    goto :goto_182

    .line 414
    :cond_19d
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 415
    .line 416
    .line 417
    move-result v4

    .line 418
    if-ne v4, v10, :cond_399

    .line 419
    .line 420
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->single(Ljava/util/List;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v4

    .line 424
    check-cast v4, Lkotlin/text/MatcherMatchResult;

    .line 425
    .line 426
    invoke-virtual {v4}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 431
    .line 432
    invoke-virtual {v4, v10}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v4

    .line 436
    check-cast v4, Ljava/lang/String;

    .line 437
    .line 438
    invoke-static {v4, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v6

    .line 442
    if-nez v6, :cond_1fe

    .line 443
    .line 444
    sget-object v6, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 445
    .line 446
    invoke-virtual {v4, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 447
    .line 448
    .line 449
    move-result-object v6

    .line 450
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 451
    .line 452
    .line 453
    invoke-static {v6}, Lcom/xuannguyen/cmtoppo/core/RomProfileKt;->sha256([B)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v6

    .line 457
    new-instance v9, Ljava/lang/StringBuilder;

    .line 458
    .line 459
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 460
    .line 461
    .line 462
    move-wide/from16 v20, v14

    .line 463
    .line 464
    const-string v14, "users.apk.sha.before-"

    .line 465
    .line 466
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v6

    .line 476
    invoke-virtual {v1, v6}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    if-eqz v1, :cond_1f8

    .line 481
    .line 482
    invoke-static {v0, v6, v13}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v1

    .line 486
    if-eqz v1, :cond_1f0

    .line 487
    .line 488
    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v9

    .line 496
    goto :goto_1f1

    .line 497
    :cond_1f0
    const/4 v9, 0x0

    .line 498
    :goto_1f1
    invoke-static {v9, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    if-eqz v1, :cond_1f8

    .line 503
    .line 504
    goto :goto_200

    .line 505
    :cond_1f8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 506
    .line 507
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    throw v0

    .line 511
    :cond_1fe
    move-wide/from16 v20, v14

    .line 512
    .line 513
    :goto_200
    new-instance v1, Ljava/io/File;

    .line 514
    .line 515
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->single(Ljava/util/List;)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v5

    .line 519
    check-cast v5, Lkotlin/text/MatcherMatchResult;

    .line 520
    .line 521
    invoke-virtual {v5}, Lkotlin/text/MatcherMatchResult;->getValue()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v5

    .line 525
    new-instance v6, Ljava/lang/StringBuilder;

    .line 526
    .line 527
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 531
    .line 532
    .line 533
    const-string v5, "/users.before.json"

    .line 534
    .line 535
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 536
    .line 537
    .line 538
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v5

    .line 542
    invoke-direct {v1, v0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 546
    .line 547
    .line 548
    move-result-object v5

    .line 549
    sget-object v6, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 550
    .line 551
    filled-new-array {v6}, [Ljava/nio/file/LinkOption;

    .line 552
    .line 553
    .line 554
    move-result-object v6

    .line 555
    invoke-static {v5, v6}, Ljava/nio/file/Files;->isRegularFile(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 556
    .line 557
    .line 558
    move-result v5

    .line 559
    if-eqz v5, :cond_393

    .line 560
    .line 561
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 562
    .line 563
    .line 564
    move-result-wide v5

    .line 565
    cmp-long v9, v20, v5

    .line 566
    .line 567
    if-gtz v9, :cond_393

    .line 568
    .line 569
    cmp-long v5, v5, v16

    .line 570
    .line 571
    if-gez v5, :cond_393

    .line 572
    .line 573
    move-object v5, v4

    .line 574
    new-instance v4, Lorg/json/JSONObject;

    .line 575
    .line 576
    sget-object v6, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 577
    .line 578
    invoke-static {v1, v6}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v1

    .line 582
    invoke-direct {v4, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    move-object v1, v2

    .line 586
    move-object v2, v12

    .line 587
    invoke-static/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateIncompleteLauncherPrepare$lambda$68$requireBound(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    :goto_24d
    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 591
    .line 592
    .line 593
    move-result-object v4

    .line 594
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 595
    .line 596
    .line 597
    move-result-object v6

    .line 598
    const/4 v7, 0x0

    .line 599
    :goto_256
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 600
    .line 601
    .line 602
    move-result v4

    .line 603
    if-eqz v4, :cond_388

    .line 604
    .line 605
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v4

    .line 609
    check-cast v4, Ljava/util/Map$Entry;

    .line 610
    .line 611
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 612
    .line 613
    .line 614
    move-result-object v5

    .line 615
    check-cast v5, Ljava/lang/String;

    .line 616
    .line 617
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v4

    .line 621
    check-cast v4, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;

    .line 622
    .line 623
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->USER_ALL_RE:Lkotlin/text/Regex;

    .line 624
    .line 625
    invoke-virtual {v9, v5}, Lkotlin/text/Regex;->matchEntire(Ljava/lang/String;)Lkotlin/text/MatcherMatchResult;

    .line 626
    .line 627
    .line 628
    move-result-object v9

    .line 629
    if-nez v9, :cond_278

    .line 630
    .line 631
    goto/16 :goto_373

    .line 632
    .line 633
    :cond_278
    invoke-virtual {v9}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 634
    .line 635
    .line 636
    move-result-object v12

    .line 637
    check-cast v12, Lkotlin/collections/ReversedListReadOnly;

    .line 638
    .line 639
    invoke-virtual {v12, v10}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v12

    .line 643
    check-cast v12, Ljava/lang/String;

    .line 644
    .line 645
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 646
    .line 647
    .line 648
    move-result v12

    .line 649
    invoke-virtual {v9}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 650
    .line 651
    .line 652
    move-result-object v9

    .line 653
    check-cast v9, Lkotlin/collections/ReversedListReadOnly;

    .line 654
    .line 655
    const/4 v13, 0x2

    .line 656
    invoke-virtual {v9, v13}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object v9

    .line 660
    check-cast v9, Ljava/lang/String;

    .line 661
    .line 662
    const/16 v14, 0x3e8

    .line 663
    .line 664
    const/16 v15, 0x3e3

    .line 665
    .line 666
    if-eqz v12, :cond_2a6

    .line 667
    .line 668
    if-gt v15, v12, :cond_2a0

    .line 669
    .line 670
    if-ge v12, v14, :cond_2a0

    .line 671
    .line 672
    goto :goto_2a6

    .line 673
    :cond_2a0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 674
    .line 675
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 676
    .line 677
    .line 678
    throw v0

    .line 679
    :cond_2a6
    :goto_2a6
    iget-object v10, v4, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->kind:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 680
    .line 681
    sget-object v13, Lcom/xuannguyen/cmtoppo/core/EntryKind;->REGULAR:Lcom/xuannguyen/cmtoppo/core/EntryKind;
    :try_end_2aa
    .catchall {:try_start_31 .. :try_end_2aa} :catchall_3b1

    .line 682
    .line 683
    if-ne v10, v13, :cond_2ae

    .line 684
    .line 685
    const/4 v10, 0x1

    .line 686
    goto :goto_2af

    .line 687
    :cond_2ae
    const/4 v10, 0x0

    .line 688
    :goto_2af
    iget-wide v14, v4, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->size:J

    .line 689
    .line 690
    if-eqz v10, :cond_382

    .line 691
    .line 692
    :try_start_2b3
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 693
    .line 694
    .line 695
    move-result v4
    :try_end_2b7
    .catchall {:try_start_2b3 .. :try_end_2b7} :catchall_3b1

    .line 696
    const v10, -0x53e0f060

    .line 697
    .line 698
    .line 699
    const-string v13, "userId"

    .line 700
    .line 701
    if-eq v4, v10, :cond_322

    .line 702
    .line 703
    const v10, -0x468ec964

    .line 704
    .line 705
    .line 706
    const-wide/16 v17, 0x4001

    .line 707
    .line 708
    if-eq v4, v10, :cond_2e8

    .line 709
    .line 710
    const v5, 0x65fc944

    .line 711
    .line 712
    .line 713
    if-eq v4, v5, :cond_2cc

    .line 714
    .line 715
    goto/16 :goto_373

    .line 716
    .line 717
    :cond_2cc
    :try_start_2cc
    const-string v4, "proof"

    .line 718
    .line 719
    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 720
    .line 721
    .line 722
    move-result v4

    .line 723
    if-nez v4, :cond_2d6

    .line 724
    .line 725
    goto/16 :goto_373

    .line 726
    .line 727
    :cond_2d6
    if-nez v12, :cond_2e2

    .line 728
    .line 729
    cmp-long v4, v20, v14

    .line 730
    .line 731
    if-gtz v4, :cond_2e2

    .line 732
    .line 733
    cmp-long v4, v14, v17

    .line 734
    .line 735
    if-gez v4, :cond_2e2

    .line 736
    .line 737
    goto/16 :goto_373

    .line 738
    .line 739
    :cond_2e2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 740
    .line 741
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 742
    .line 743
    .line 744
    throw v0

    .line 745
    :cond_2e8
    const-string v4, "intent"

    .line 746
    .line 747
    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 748
    .line 749
    .line 750
    move-result v4

    .line 751
    if-nez v4, :cond_2f2

    .line 752
    .line 753
    goto/16 :goto_373

    .line 754
    .line 755
    :cond_2f2
    cmp-long v4, v20, v14

    .line 756
    .line 757
    if-gtz v4, :cond_31c

    .line 758
    .line 759
    cmp-long v4, v14, v17

    .line 760
    .line 761
    if-gez v4, :cond_31c

    .line 762
    .line 763
    new-instance v4, Lorg/json/JSONObject;

    .line 764
    .line 765
    new-instance v9, Ljava/io/File;

    .line 766
    .line 767
    invoke-direct {v9, v0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 768
    .line 769
    .line 770
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 771
    .line 772
    invoke-static {v9, v5}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 773
    .line 774
    .line 775
    move-result-object v5

    .line 776
    invoke-direct {v4, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 777
    .line 778
    .line 779
    move-object v5, v11

    .line 780
    invoke-static/range {v0 .. v5}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateIncompleteLauncherPrepare$lambda$68$requireBound(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    move-object v11, v5

    .line 784
    invoke-virtual {v4, v13}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 785
    .line 786
    .line 787
    move-result v4

    .line 788
    if-ne v4, v12, :cond_316

    .line 789
    .line 790
    goto :goto_373

    .line 791
    :cond_316
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 792
    .line 793
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 794
    .line 795
    .line 796
    throw v0

    .line 797
    :cond_31c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 798
    .line 799
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 800
    .line 801
    .line 802
    throw v0

    .line 803
    :cond_322
    const-string v4, "launcher"

    .line 804
    .line 805
    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 806
    .line 807
    .line 808
    move-result v4

    .line 809
    if-nez v4, :cond_32b

    .line 810
    .line 811
    goto :goto_373

    .line 812
    :cond_32b
    const/16 v4, 0x3e3

    .line 813
    .line 814
    if-gt v4, v12, :cond_37c

    .line 815
    .line 816
    const/16 v4, 0x3e8

    .line 817
    .line 818
    if-ge v12, v4, :cond_37c

    .line 819
    .line 820
    cmp-long v4, v20, v14

    .line 821
    .line 822
    if-gtz v4, :cond_37c

    .line 823
    .line 824
    const-wide/16 v9, 0x401

    .line 825
    .line 826
    cmp-long v4, v14, v9

    .line 827
    .line 828
    if-gez v4, :cond_37c

    .line 829
    .line 830
    new-instance v4, Lorg/json/JSONObject;

    .line 831
    .line 832
    new-instance v9, Ljava/io/File;

    .line 833
    .line 834
    invoke-direct {v9, v0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 835
    .line 836
    .line 837
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 838
    .line 839
    invoke-static {v9, v5}, Lkotlin/io/FilesKt;->readText(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 840
    .line 841
    .line 842
    move-result-object v5

    .line 843
    invoke-direct {v4, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    invoke-virtual {v4, v13}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 847
    .line 848
    .line 849
    move-result v5

    .line 850
    if-ne v5, v12, :cond_376

    .line 851
    .line 852
    const-string v5, "before"

    .line 853
    .line 854
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 855
    .line 856
    .line 857
    move-result v5

    .line 858
    if-nez v5, :cond_376

    .line 859
    .line 860
    const-string v5, "after"

    .line 861
    .line 862
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 863
    .line 864
    .line 865
    move-result v5

    .line 866
    const/4 v9, 0x2

    .line 867
    if-ne v5, v9, :cond_376

    .line 868
    .line 869
    const-string v5, "state"

    .line 870
    .line 871
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 872
    .line 873
    .line 874
    move-result-object v4

    .line 875
    const-string v5, "INTENT"

    .line 876
    .line 877
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 878
    .line 879
    .line 880
    move-result v4

    .line 881
    if-eqz v4, :cond_373

    .line 882
    .line 883
    const/4 v7, 0x1

    .line 884
    :cond_373
    :goto_373
    const/4 v10, 0x1

    .line 885
    goto/16 :goto_256

    .line 886
    .line 887
    :cond_376
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 888
    .line 889
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    throw v0

    .line 893
    :cond_37c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 894
    .line 895
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 896
    .line 897
    .line 898
    throw v0

    .line 899
    :cond_382
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 900
    .line 901
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 902
    .line 903
    .line 904
    throw v0

    .line 905
    :cond_388
    if-eqz v7, :cond_38d

    .line 906
    .line 907
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 908
    .line 909
    goto :goto_3b6

    .line 910
    :cond_38d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 911
    .line 912
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 913
    .line 914
    .line 915
    throw v0

    .line 916
    :cond_393
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 917
    .line 918
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 919
    .line 920
    .line 921
    throw v0

    .line 922
    :cond_399
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 923
    .line 924
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 925
    .line 926
    .line 927
    throw v0

    .line 928
    :cond_39f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 929
    .line 930
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 931
    .line 932
    .line 933
    throw v0

    .line 934
    :cond_3a5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 935
    .line 936
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 937
    .line 938
    .line 939
    throw v0

    .line 940
    :cond_3ab
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 941
    .line 942
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 943
    .line 944
    .line 945
    throw v0
    :try_end_3b1
    .catchall {:try_start_2cc .. :try_end_3b1} :catchall_3b1

    .line 946
    :catchall_3b1
    move-exception v0

    .line 947
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 948
    .line 949
    .line 950
    move-result-object v0

    .line 951
    :goto_3b6
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 952
    .line 953
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 954
    .line 955
    if-eqz v2, :cond_3bd

    .line 956
    .line 957
    move-object v0, v1

    .line 958
    :cond_3bd
    check-cast v0, Ljava/lang/Boolean;

    .line 959
    .line 960
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 961
    .line 962
    .line 963
    move-result v0

    .line 964
    return v0
.end method

.method public static final evaluateIncompleteLauncherPrepare$lambda$68$requireBound(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V
    .registers 7

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-virtual {p4, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_41

    .line 16
    .line 17
    const-string p0, "profileSha256"

    .line 18
    .line 19
    invoke-virtual {p4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_41

    .line 28
    .line 29
    const-string p0, "contractSha256"

    .line 30
    .line 31
    invoke-virtual {p4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_41

    .line 40
    .line 41
    const-string p0, "planSha256"

    .line 42
    .line 43
    invoke-virtual {p4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_41

    .line 52
    .line 53
    const-string p0, "probeApkSha256"

    .line 54
    .line 55
    invoke-virtual {p4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0, p5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_41

    .line 64
    .line 65
    return-void

    .line 66
    :cond_41
    const-string p0, "Failed requirement."

    .line 67
    .line 68
    invoke-static {p0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public static evaluateOemPreUpdateAbort(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z
    .registers 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "\n"

    .line 4
    .line 5
    const-string v2, "write.started"

    .line 6
    .line 7
    :try_start_6
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->jobDir:Ljava/io/File;
    :try_end_8
    .catchall {:try_start_6 .. :try_end_8} :catchall_33a

    .line 8
    .line 9
    iget-object v4, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sourceSlot:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    if-nez v3, :cond_11

    .line 15
    .line 16
    goto/16 :goto_339

    .line 17
    .line 18
    :cond_11
    :try_start_11
    iget-boolean v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z

    .line 19
    .line 20
    if-eqz v7, :cond_339

    .line 21
    .line 22
    iget-boolean v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isVivoContract:Z

    .line 23
    .line 24
    if-eqz v7, :cond_1b

    .line 25
    .line 26
    goto/16 :goto_339

    .line 27
    .line 28
    :cond_1b
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->lease:Lcom/xuannguyen/cmtoppo/core/LeaseProof;

    .line 29
    .line 30
    instance-of v7, v7, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;

    .line 31
    .line 32
    if-eqz v7, :cond_23

    .line 33
    .line 34
    goto/16 :goto_339

    .line 35
    .line 36
    :cond_23
    const-string v7, "worker.failure"

    .line 37
    .line 38
    invoke-virtual {v0, v7}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-nez v7, :cond_2d

    .line 43
    .line 44
    goto/16 :goto_339

    .line 45
    .line 46
    :cond_2d
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->workerFailureRaw:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v7, :cond_3a

    .line 49
    .line 50
    invoke-static {v7}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    goto :goto_3b

    .line 59
    :cond_3a
    const/4 v7, 0x0

    .line 60
    :goto_3b
    if-nez v7, :cond_3f

    .line 61
    .line 62
    const-string v7, ""

    .line 63
    .line 64
    :cond_3f
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-nez v8, :cond_47

    .line 69
    .line 70
    goto/16 :goto_339

    .line 71
    .line 72
    :cond_47
    const-string v8, "\\bengine_(reconcile_stop|trust_restore|capacity_[a-z_]+)\\b"

    .line 73
    .line 74
    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v8, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->find()Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    if-eqz v7, :cond_5c

    .line 90
    .line 91
    goto/16 :goto_339

    .line 92
    .line 93
    :cond_5c
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineReconcile:Ljava/lang/String;

    .line 94
    .line 95
    const-string v8, "STOP_AND_REPORT"

    .line 96
    .line 97
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-eqz v7, :cond_68

    .line 102
    .line 103
    goto/16 :goto_339

    .line 104
    .line 105
    :cond_68
    invoke-interface {v5, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v7
    :try_end_6c
    .catchall {:try_start_11 .. :try_end_6c} :catchall_33a

    .line 109
    const-string v8, "engine.step"

    .line 110
    .line 111
    const-string v9, "engine.session"

    .line 112
    .line 113
    const-string v10, "operation.write"

    .line 114
    .line 115
    if-nez v7, :cond_86

    .line 116
    .line 117
    :try_start_74
    invoke-interface {v5, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-nez v7, :cond_86

    .line 122
    .line 123
    invoke-interface {v5, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-nez v7, :cond_86

    .line 128
    .line 129
    invoke-interface {v5, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    if-eqz v7, :cond_339

    .line 134
    .line 135
    :cond_86
    const-string v11, "done"

    .line 136
    .line 137
    const-string v12, "quarantine.requested"

    .line 138
    .line 139
    const-string v13, "quarantine.ok"

    .line 140
    .line 141
    const-string v14, "keep.refused"

    .line 142
    .line 143
    const-string v15, "engine.update.log"

    .line 144
    .line 145
    const-string v16, "engine.update.ok"

    .line 146
    .line 147
    const-string v17, "engine.installed"

    .line 148
    .line 149
    const-string v18, "engine.snapshot.before_switch"

    .line 150
    .line 151
    const-string v19, "engine.switch.requested"

    .line 152
    .line 153
    const-string v20, "engine.activated"

    .line 154
    .line 155
    const-string v21, "activated.ok"

    .line 156
    .line 157
    const-string v22, "verified.ok"

    .line 158
    .line 159
    const-string v23, "finalized.ok"

    .line 160
    .line 161
    const-string v24, "apex.late.requested"

    .line 162
    .line 163
    const-string v25, "apex.late.ok"

    .line 164
    .line 165
    const-string v26, "install.commit.json"

    .line 166
    .line 167
    const-string v27, "engine.trust.failed"

    .line 168
    .line 169
    const-string v28, "engine.capacity.done"

    .line 170
    .line 171
    const-string v29, "capacity.started"

    .line 172
    .line 173
    const-string v30, "x10-guard.started"

    .line 174
    .line 175
    const-string v31, "resize.ok"

    .line 176
    .line 177
    const-string v32, "engine.cancel.intent"

    .line 178
    .line 179
    const-string v33, "engine.cancelled"

    .line 180
    .line 181
    const-string v34, "reboot.requested"

    .line 182
    .line 183
    filled-new-array/range {v11 .. v34}, [Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    invoke-static {v7}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 192
    .line 193
    .line 194
    move-result v11

    .line 195
    if-eqz v11, :cond_c5

    .line 196
    .line 197
    goto :goto_dd

    .line 198
    :cond_c5
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    :cond_c9
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 203
    .line 204
    .line 205
    move-result v11

    .line 206
    if-eqz v11, :cond_dd

    .line 207
    .line 208
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v11

    .line 212
    check-cast v11, Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {v0, v11}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 215
    .line 216
    .line 217
    move-result v11

    .line 218
    if-eqz v11, :cond_c9

    .line 219
    .line 220
    goto/16 :goto_339

    .line 221
    .line 222
    :cond_dd
    :goto_dd
    invoke-interface {v5}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    check-cast v7, Ljava/lang/Iterable;

    .line 227
    .line 228
    instance-of v11, v7, Ljava/util/Collection;

    .line 229
    .line 230
    if-eqz v11, :cond_f1

    .line 231
    .line 232
    move-object v11, v7

    .line 233
    check-cast v11, Ljava/util/Collection;

    .line 234
    .line 235
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 236
    .line 237
    .line 238
    move-result v11

    .line 239
    if-eqz v11, :cond_f1

    .line 240
    .line 241
    goto :goto_12b

    .line 242
    :cond_f1
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    :cond_f5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 247
    .line 248
    .line 249
    move-result v11

    .line 250
    if-eqz v11, :cond_12b

    .line 251
    .line 252
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v11

    .line 256
    check-cast v11, Ljava/lang/String;

    .line 257
    .line 258
    const-string v12, "ec."

    .line 259
    .line 260
    invoke-static {v11, v12, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 261
    .line 262
    .line 263
    move-result v12

    .line 264
    if-nez v12, :cond_339

    .line 265
    .line 266
    const-string v12, "capacity."

    .line 267
    .line 268
    invoke-static {v11, v12, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 269
    .line 270
    .line 271
    move-result v12

    .line 272
    if-nez v12, :cond_339

    .line 273
    .line 274
    const-string v12, "operation."

    .line 275
    .line 276
    invoke-static {v11, v12, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 277
    .line 278
    .line 279
    move-result v12

    .line 280
    if-eqz v12, :cond_f5

    .line 281
    .line 282
    const-string v12, "operation.prepare"

    .line 283
    .line 284
    filled-new-array {v12, v10}, [Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v12

    .line 288
    invoke-static {v12}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 289
    .line 290
    .line 291
    move-result-object v12

    .line 292
    invoke-interface {v12, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v11

    .line 296
    if-nez v11, :cond_f5

    .line 297
    .line 298
    goto/16 :goto_339

    .line 299
    .line 300
    :cond_12b
    :goto_12b
    invoke-interface {v5, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v7

    .line 304
    if-eqz v7, :cond_141

    .line 305
    .line 306
    const/16 v7, 0x80

    .line 307
    .line 308
    invoke-static {v3, v2, v7}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    const-string v7, "OEM update dispatch admitted\n"

    .line 313
    .line 314
    invoke-static {v2, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    if-nez v2, :cond_141

    .line 319
    .line 320
    goto/16 :goto_339

    .line 321
    .line 322
    :cond_141
    invoke-interface {v5, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v2
    :try_end_145
    .catchall {:try_start_74 .. :try_end_145} :catchall_33a

    .line 326
    const/4 v7, 0x2

    .line 327
    const/16 v12, 0xb

    .line 328
    .line 329
    const-string v13, "INTENT"

    .line 330
    .line 331
    const-string v14, "write"

    .line 332
    .line 333
    const/4 v15, 0x6

    .line 334
    const-string v11, "CMT_OPERATION_2"

    .line 335
    .line 336
    if-eqz v2, :cond_190

    .line 337
    .line 338
    const/16 v2, 0x800

    .line 339
    .line 340
    :try_start_153
    invoke-static {v3, v10, v2}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    if-nez v2, :cond_15b

    .line 345
    .line 346
    goto/16 :goto_339

    .line 347
    .line 348
    :cond_15b
    new-array v3, v7, [C

    .line 349
    .line 350
    fill-array-data v3, :array_34e

    .line 351
    .line 352
    .line 353
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    invoke-static {v2}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-ne v3, v12, :cond_339

    .line 366
    .line 367
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    invoke-static {v3, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    if-eqz v3, :cond_339

    .line 376
    .line 377
    invoke-interface {v2, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-static {v3, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result v3

    .line 385
    if-eqz v3, :cond_339

    .line 386
    .line 387
    const/16 v3, 0x9

    .line 388
    .line 389
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    invoke-static {v2, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v2

    .line 397
    if-nez v2, :cond_190

    .line 398
    .line 399
    goto/16 :goto_339

    .line 400
    .line 401
    :cond_190
    const-string v2, "executor.state"

    .line 402
    .line 403
    invoke-interface {v5, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v2
    :try_end_196
    .catchall {:try_start_153 .. :try_end_196} :catchall_33a

    .line 407
    const-string v3, "prepare"

    .line 408
    .line 409
    if-eqz v2, :cond_1fa

    .line 410
    .line 411
    :try_start_19a
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->executorStateRaw:Ljava/lang/String;

    .line 412
    .line 413
    if-nez v2, :cond_1a0

    .line 414
    .line 415
    goto/16 :goto_339

    .line 416
    .line 417
    :cond_1a0
    new-array v7, v7, [C

    .line 418
    .line 419
    fill-array-data v7, :array_354

    .line 420
    .line 421
    .line 422
    invoke-static {v2, v7}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    invoke-static {v2}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 431
    .line 432
    .line 433
    move-result v7

    .line 434
    const/4 v10, 0x7

    .line 435
    if-lt v7, v10, :cond_1ca

    .line 436
    .line 437
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v7

    .line 441
    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result v7

    .line 445
    if-eqz v7, :cond_1ca

    .line 446
    .line 447
    invoke-interface {v2, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v7

    .line 451
    invoke-static {v7, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result v7

    .line 455
    if-eqz v7, :cond_1ca

    .line 456
    .line 457
    const/4 v7, 0x1

    .line 458
    goto :goto_1cb

    .line 459
    :cond_1ca
    move v7, v6

    .line 460
    :goto_1cb
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 461
    .line 462
    .line 463
    move-result v10

    .line 464
    if-ne v10, v12, :cond_1f3

    .line 465
    .line 466
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v10

    .line 470
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 471
    .line 472
    .line 473
    move-result v10

    .line 474
    if-eqz v10, :cond_1f3

    .line 475
    .line 476
    invoke-interface {v2, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v10

    .line 480
    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v10

    .line 484
    if-eqz v10, :cond_1f3

    .line 485
    .line 486
    const/16 v10, 0x9

    .line 487
    .line 488
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v2

    .line 492
    invoke-static {v2, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    if-eqz v2, :cond_1f3

    .line 497
    .line 498
    const/4 v2, 0x1

    .line 499
    goto :goto_1f4

    .line 500
    :cond_1f3
    move v2, v6

    .line 501
    :goto_1f4
    if-nez v7, :cond_1fa

    .line 502
    .line 503
    if-nez v2, :cond_1fa

    .line 504
    .line 505
    goto/16 :goto_339

    .line 506
    .line 507
    :cond_1fa
    const-string v2, "execution.jsonl"

    .line 508
    .line 509
    invoke-interface {v5, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 510
    .line 511
    .line 512
    move-result v2

    .line 513
    if-eqz v2, :cond_25e

    .line 514
    .line 515
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->executionJsonlRaw:Ljava/lang/String;

    .line 516
    .line 517
    if-nez v2, :cond_208

    .line 518
    .line 519
    goto/16 :goto_339

    .line 520
    .line 521
    :cond_208
    invoke-static {v2}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    invoke-virtual {v2}, Lkotlin/io/LinesSequence;->iterator()Ljava/util/Iterator;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    :cond_210
    :goto_210
    move-object v7, v2

    .line 530
    check-cast v7, Lkotlin/text/LinesIterator;

    .line 531
    .line 532
    invoke-virtual {v7}, Lkotlin/text/LinesIterator;->hasNext()Z

    .line 533
    .line 534
    .line 535
    move-result v10

    .line 536
    if-eqz v10, :cond_25e

    .line 537
    .line 538
    invoke-virtual {v7}, Lkotlin/text/LinesIterator;->next()Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v7

    .line 542
    check-cast v7, Ljava/lang/String;

    .line 543
    .line 544
    invoke-static {v7}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 545
    .line 546
    .line 547
    move-result-object v7

    .line 548
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v7

    .line 552
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 553
    .line 554
    .line 555
    move-result v10

    .line 556
    if-nez v10, :cond_22e

    .line 557
    .line 558
    goto :goto_210

    .line 559
    :cond_22e
    new-instance v10, Lorg/json/JSONObject;

    .line 560
    .line 561
    invoke-direct {v10, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    const-string v7, "verb"

    .line 565
    .line 566
    invoke-virtual {v10, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v7

    .line 570
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 571
    .line 572
    .line 573
    move-result v11

    .line 574
    if-nez v11, :cond_245

    .line 575
    .line 576
    const-string v7, "operation"

    .line 577
    .line 578
    invoke-virtual {v10, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v7

    .line 582
    :cond_245
    invoke-static {v7, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v11

    .line 586
    if-nez v11, :cond_210

    .line 587
    .line 588
    invoke-static {v7, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    move-result v7

    .line 592
    if-eqz v7, :cond_339

    .line 593
    .line 594
    const-string v7, "outcome"

    .line 595
    .line 596
    invoke-virtual {v10, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v7

    .line 600
    invoke-static {v7, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    move-result v7

    .line 604
    if-eqz v7, :cond_339

    .line 605
    .line 606
    goto :goto_210

    .line 607
    :cond_25e
    invoke-interface {v5, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    move-result v2

    .line 611
    if-eqz v2, :cond_26c

    .line 612
    .line 613
    invoke-interface {v5, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    move-result v2

    .line 617
    if-nez v2, :cond_26c

    .line 618
    .line 619
    goto/16 :goto_339

    .line 620
    .line 621
    :cond_26c
    invoke-interface {v5, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 622
    .line 623
    .line 624
    move-result v2

    .line 625
    if-eqz v2, :cond_336

    .line 626
    .line 627
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineSessionRaw:Ljava/lang/String;

    .line 628
    .line 629
    if-nez v2, :cond_278

    .line 630
    .line 631
    goto/16 :goto_339

    .line 632
    .line 633
    :cond_278
    const/4 v3, 0x1

    .line 634
    new-array v7, v3, [C

    .line 635
    .line 636
    const/16 v9, 0xa

    .line 637
    .line 638
    aput-char v9, v7, v6

    .line 639
    .line 640
    invoke-static {v2, v7}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v7

    .line 644
    new-array v10, v3, [C

    .line 645
    .line 646
    aput-char v9, v10, v6

    .line 647
    .line 648
    invoke-static {v7, v10}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 649
    .line 650
    .line 651
    move-result-object v3

    .line 652
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 653
    .line 654
    .line 655
    move-result v7

    .line 656
    const/4 v9, 0x5

    .line 657
    if-ne v7, v9, :cond_339

    .line 658
    .line 659
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v7

    .line 663
    const-string v9, "CMT_ENGINE_2"

    .line 664
    .line 665
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 666
    .line 667
    .line 668
    move-result v7

    .line 669
    if-eqz v7, :cond_339

    .line 670
    .line 671
    const/4 v7, 0x3

    .line 672
    const/4 v9, 0x1

    .line 673
    invoke-interface {v3, v9, v7}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 674
    .line 675
    .line 676
    move-result-object v9

    .line 677
    if-eqz v9, :cond_2ad

    .line 678
    .line 679
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 680
    .line 681
    .line 682
    move-result v10

    .line 683
    if-eqz v10, :cond_2ad

    .line 684
    .line 685
    goto :goto_2c7

    .line 686
    :cond_2ad
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 687
    .line 688
    .line 689
    move-result-object v9

    .line 690
    :cond_2b1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 691
    .line 692
    .line 693
    move-result v10

    .line 694
    if-eqz v10, :cond_2c7

    .line 695
    .line 696
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    move-result-object v10

    .line 700
    check-cast v10, Ljava/lang/String;

    .line 701
    .line 702
    sget-object v11, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 703
    .line 704
    invoke-virtual {v11, v10}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 705
    .line 706
    .line 707
    move-result v10

    .line 708
    if-nez v10, :cond_2b1

    .line 709
    .line 710
    goto/16 :goto_339

    .line 711
    .line 712
    :cond_2c7
    :goto_2c7
    sget-object v9, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 713
    .line 714
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 715
    .line 716
    .line 717
    move-result-object v7

    .line 718
    check-cast v7, Ljava/lang/String;

    .line 719
    .line 720
    invoke-static {v7}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 721
    .line 722
    .line 723
    move-result v7

    .line 724
    if-eqz v7, :cond_339

    .line 725
    .line 726
    const-string v7, "a"

    .line 727
    .line 728
    const-string v9, "b"

    .line 729
    .line 730
    filled-new-array {v7, v9}, [Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object v7

    .line 734
    invoke-static {v7}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 735
    .line 736
    .line 737
    move-result-object v7

    .line 738
    const/4 v9, 0x4

    .line 739
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    move-result-object v10

    .line 743
    invoke-interface {v7, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 744
    .line 745
    .line 746
    move-result v7

    .line 747
    if-nez v7, :cond_2ed

    .line 748
    .line 749
    goto :goto_339

    .line 750
    :cond_2ed
    if-eqz v4, :cond_303

    .line 751
    .line 752
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 753
    .line 754
    .line 755
    move-result v7

    .line 756
    if-eqz v7, :cond_2f6

    .line 757
    .line 758
    goto :goto_303

    .line 759
    :cond_2f6
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v3

    .line 763
    check-cast v3, Ljava/lang/String;

    .line 764
    .line 765
    invoke-virtual {v4, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 766
    .line 767
    .line 768
    move-result v3

    .line 769
    if-nez v3, :cond_303

    .line 770
    .line 771
    goto :goto_339

    .line 772
    :cond_303
    :goto_303
    invoke-interface {v5, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 773
    .line 774
    .line 775
    move-result v3

    .line 776
    if-eqz v3, :cond_336

    .line 777
    .line 778
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineStepRaw:Ljava/lang/String;

    .line 779
    .line 780
    if-nez v0, :cond_30e

    .line 781
    .line 782
    goto :goto_339

    .line 783
    :cond_30e
    invoke-static {v0, v2, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 784
    .line 785
    .line 786
    move-result v3

    .line 787
    if-eqz v3, :cond_339

    .line 788
    .line 789
    invoke-static {v0, v1, v6}, Lkotlin/text/StringsKt__StringsJVMKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 790
    .line 791
    .line 792
    move-result v3

    .line 793
    if-nez v3, :cond_31b

    .line 794
    .line 795
    goto :goto_339

    .line 796
    :cond_31b
    invoke-static {v2, v0}, Lkotlin/text/StringsKt;->removePrefix(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->removeSuffix(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 801
    .line 802
    .line 803
    move-result-object v0

    .line 804
    const-string v1, "guard"

    .line 805
    .line 806
    const-string v2, "verify"

    .line 807
    .line 808
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v1

    .line 812
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 813
    .line 814
    .line 815
    move-result-object v1

    .line 816
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 817
    .line 818
    .line 819
    move-result v0

    .line 820
    if-nez v0, :cond_336

    .line 821
    .line 822
    goto :goto_339

    .line 823
    :cond_336
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_338
    .catchall {:try_start_19a .. :try_end_338} :catchall_33a

    .line 824
    .line 825
    goto :goto_33f

    .line 826
    :cond_339
    :goto_339
    return v6

    .line 827
    :catchall_33a
    move-exception v0

    .line 828
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 829
    .line 830
    .line 831
    move-result-object v0

    .line 832
    :goto_33f
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 833
    .line 834
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 835
    .line 836
    if-eqz v2, :cond_346

    .line 837
    .line 838
    move-object v0, v1

    .line 839
    :cond_346
    check-cast v0, Ljava/lang/Boolean;

    .line 840
    .line 841
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 842
    .line 843
    .line 844
    move-result v0

    .line 845
    return v0

    .line 846
    nop

    .line 847
    :array_34e
    .array-data 2
        0xds
        0xas
    .end array-data

    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    :array_354
    .array-data 2
        0xds
        0xas
    .end array-data
.end method

.method public static evaluateVivoSm31CleanRollback(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z
    .registers 8

    .line 1
    :try_start_0
    const-string v0, "done"

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v0, :cond_72

    .line 14
    .line 15
    const-string v0, "vivo.sm31.ok"

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_72

    .line 22
    .line 23
    const-string v0, "vivo.trust.failed"

    .line 24
    .line 25
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1f

    .line 30
    .line 31
    goto :goto_72

    .line 32
    :cond_1f
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->vivoSm31FailedRaw:Ljava/lang/String;

    .line 33
    .line 34
    if-nez p0, :cond_24

    .line 35
    .line 36
    goto :goto_72

    .line 37
    :cond_24
    new-instance v0, Lorg/json/JSONObject;

    .line 38
    .line 39
    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string p0, "schema"

    .line 43
    .line 44
    invoke-virtual {v0, p0, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    const/4 v1, 0x1

    .line 49
    if-ne p0, v1, :cond_6d

    .line 50
    .line 51
    const-string p0, "direction"

    .line 52
    .line 53
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v3, "global_sm31_stage2"

    .line 58
    .line 59
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_6d

    .line 64
    .line 65
    const-string p0, "detail"

    .line 66
    .line 67
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string v3, "rollback_ok"

    .line 72
    .line 73
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-eqz p0, :cond_6d

    .line 78
    .line 79
    const-string p0, "vivo_sm31_discover_timeout"

    .line 80
    .line 81
    const-string v3, "vivo_sm31_mint_timeout"

    .line 82
    .line 83
    const-string v4, "vivo_sm31_invalid_bin"

    .line 84
    .line 85
    const-string v5, "vivo_sm31_arm"

    .line 86
    .line 87
    const-string v6, "vivo_sm31_stage"

    .line 88
    .line 89
    filled-new-array {p0, v3, v4, v5, v6}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-static {p0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const-string v3, "reason"

    .line 98
    .line 99
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-eqz p0, :cond_6d

    .line 108
    .line 109
    move v2, v1

    .line 110
    :cond_6d
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    .line 112
    .line 113
    move-result-object p0
    :try_end_71
    .catchall {:try_start_0 .. :try_end_71} :catchall_73

    .line 114
    goto :goto_78

    .line 115
    :cond_72
    :goto_72
    return v2

    .line 116
    :catchall_73
    move-exception p0

    .line 117
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    :goto_78
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 122
    .line 123
    instance-of v1, p0, Lkotlin/Result$Failure;

    .line 124
    .line 125
    if-eqz v1, :cond_7f

    .line 126
    .line 127
    move-object p0, v0

    .line 128
    :cond_7f
    check-cast p0, Ljava/lang/Boolean;

    .line 129
    .line 130
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    return p0
.end method

.method public static evaluateVivoUeOverheatAbort(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z
    .registers 13

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_7

    .line 5
    .line 6
    goto/16 :goto_101

    .line 7
    .line 8
    :cond_7
    const-string v2, "done"

    .line 9
    .line 10
    const-string v3, "write.started"

    .line 11
    .line 12
    const-string v4, "engine.session"

    .line 13
    .line 14
    const-string v5, "engine.update.ok"

    .line 15
    .line 16
    const-string v6, "engine.installed"

    .line 17
    .line 18
    const-string v7, "engine.activated"

    .line 19
    .line 20
    const-string v8, "vivo.ue.ksuccess"

    .line 21
    .line 22
    const-string v9, "vivo.postfix.ok"

    .line 23
    .line 24
    const-string v10, "vivo.postfix.failed"

    .line 25
    .line 26
    const-string v11, "vivo.trust.failed"

    .line 27
    .line 28
    filled-new-array/range {v2 .. v11}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2a

    .line 41
    .line 42
    goto :goto_42

    .line 43
    :cond_2a
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :cond_2e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_42

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p0, v2}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_2e

    .line 64
    .line 65
    goto/16 :goto_101

    .line 66
    .line 67
    :cond_42
    :goto_42
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineStepRaw:Ljava/lang/String;

    .line 68
    .line 69
    const/4 v2, 0x1

    .line 70
    const/4 v3, 0x0

    .line 71
    if-eqz v0, :cond_59

    .line 72
    .line 73
    new-array v4, v2, [C

    .line 74
    .line 75
    const/16 v5, 0xa

    .line 76
    .line 77
    aput-char v5, v4, v1

    .line 78
    .line 79
    invoke-static {v0, v4}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-eqz v0, :cond_59

    .line 84
    .line 85
    invoke-static {v0, v5}, Lkotlin/text/StringsKt;->substringAfterLast$default(Ljava/lang/String;C)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0
    :try_end_58
    .catchall {:try_start_0 .. :try_end_58} :catchall_102

    .line 89
    goto :goto_5a

    .line 90
    :cond_59
    move-object v0, v3

    .line 91
    :goto_5a
    const-string v4, ""

    .line 92
    .line 93
    if-nez v0, :cond_5f

    .line 94
    .line 95
    move-object v0, v4

    .line 96
    :cond_5f
    :try_start_5f
    const-string v5, "vivo_update_engine"

    .line 97
    .line 98
    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_69

    .line 103
    .line 104
    goto/16 :goto_101

    .line 105
    .line 106
    :cond_69
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->workerFailureRaw:Ljava/lang/String;

    .line 107
    .line 108
    if-eqz v0, :cond_75

    .line 109
    .line 110
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    :cond_75
    if-nez v3, :cond_78

    .line 119
    .line 120
    move-object v3, v4

    .line 121
    :cond_78
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_80

    .line 126
    .line 127
    goto/16 :goto_101

    .line 128
    .line 129
    :cond_80
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->VIVO_FAILURE_CODE_RE:Lkotlin/text/Regex;

    .line 130
    .line 131
    invoke-static {v0, v3}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;)Lkotlin/text/MatcherMatchResult;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-eqz v0, :cond_101

    .line 136
    .line 137
    invoke-virtual {v0}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Lkotlin/collections/ReversedListReadOnly;

    .line 142
    .line 143
    invoke-virtual {v0, v2}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Ljava/lang/String;

    .line 148
    .line 149
    if-nez v0, :cond_98

    .line 150
    .line 151
    goto/16 :goto_101

    .line 152
    .line 153
    :cond_98
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineUpdateLogRaw:Ljava/lang/String;

    .line 154
    .line 155
    if-eqz p0, :cond_ad

    .line 156
    .line 157
    const-string v3, "ErrorCode::kSuccess"

    .line 158
    .line 159
    invoke-static {p0, v3, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-nez v3, :cond_101

    .line 164
    .line 165
    const-string v3, "kSuccess (0)"

    .line 166
    .line 167
    invoke-static {p0, v3, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    if-eqz v3, :cond_ad

    .line 172
    .line 173
    goto :goto_101

    .line 174
    :cond_ad
    const-string v3, "vivo_update_engine_overheat"

    .line 175
    .line 176
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-eqz v3, :cond_b6

    .line 181
    .line 182
    return v2

    .line 183
    :cond_b6
    const-string v3, "vivo_update_engine_failed"

    .line 184
    .line 185
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_bf

    .line 190
    .line 191
    goto :goto_101

    .line 192
    :cond_bf
    if-nez p0, :cond_c2

    .line 193
    .line 194
    goto :goto_101

    .line 195
    :cond_c2
    const-string v0, "onPayloadApplicationComplete(ErrorCode::kOverHeat (86))"

    .line 196
    .line 197
    invoke-static {p0, v0, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-nez v0, :cond_dd

    .line 202
    .line 203
    const-string v0, "onPayloadApplicationComplete\\([^)\\n]*(?:kOverHeat|\\(86\\))[^)\\n]*\\)"

    .line 204
    .line 205
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_101

    .line 221
    .line 222
    :cond_dd
    invoke-static {p0}, Lkotlin/text/StringsKt;->lineSequence(Ljava/lang/CharSequence;)Lkotlin/io/LinesSequence;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;

    .line 227
    .line 228
    const/4 v3, 0x7

    .line 229
    invoke-direct {v0, v3}, Lcom/xuannguyen/cmtoppo/core/RootLog$$ExternalSyntheticLambda0;-><init>(B)V

    .line 230
    .line 231
    .line 232
    new-instance v3, Lkotlin/sequences/FilteringSequence;

    .line 233
    .line 234
    invoke-direct {v3, p0, v2, v0}, Lkotlin/sequences/FilteringSequence;-><init>(Lkotlin/sequences/Sequence;ZLkotlin/jvm/functions/Function1;)V

    .line 235
    .line 236
    .line 237
    invoke-static {v3}, Lkotlin/sequences/SequencesKt;->lastOrNull(Lkotlin/sequences/Sequence;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    check-cast p0, Ljava/lang/String;

    .line 242
    .line 243
    if-nez p0, :cond_f5

    .line 244
    .line 245
    goto :goto_f6

    .line 246
    :cond_f5
    move-object v4, p0

    .line 247
    :goto_f6
    const-string p0, "UPDATE_STATUS_IDLE (0)"

    .line 248
    .line 249
    invoke-static {v4, p0, v1}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 250
    .line 251
    .line 252
    move-result p0

    .line 253
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 254
    .line 255
    .line 256
    move-result-object p0
    :try_end_100
    .catchall {:try_start_5f .. :try_end_100} :catchall_102

    .line 257
    goto :goto_108

    .line 258
    :cond_101
    :goto_101
    return v1

    .line 259
    :catchall_102
    move-exception v0

    .line 260
    move-object p0, v0

    .line 261
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    :goto_108
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 266
    .line 267
    instance-of v1, p0, Lkotlin/Result$Failure;

    .line 268
    .line 269
    if-eqz v1, :cond_10f

    .line 270
    .line 271
    move-object p0, v0

    .line 272
    :cond_10f
    check-cast p0, Ljava/lang/Boolean;

    .line 273
    .line 274
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 275
    .line 276
    .line 277
    move-result p0

    .line 278
    return p0
.end method

.method public static evaluateVivoUePreKSuccessReboot(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)Z
    .registers 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "b"

    .line 8
    .line 9
    const-string v4, "a"

    .line 10
    .line 11
    :try_start_a
    iget-boolean v5, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    if-nez v5, :cond_11

    .line 15
    .line 16
    goto/16 :goto_f6

    .line 17
    .line 18
    :cond_11
    const-string v7, "done"

    .line 19
    .line 20
    const-string v8, "write.started"

    .line 21
    .line 22
    const-string v9, "engine.session"

    .line 23
    .line 24
    const-string v10, "engine.update.ok"

    .line 25
    .line 26
    const-string v11, "engine.installed"

    .line 27
    .line 28
    const-string v12, "engine.activated"

    .line 29
    .line 30
    const-string v13, "vivo.ue.ksuccess"

    .line 31
    .line 32
    const-string v14, "vivo.postfix.ok"

    .line 33
    .line 34
    const-string v15, "vivo.postfix.failed"

    .line 35
    .line 36
    const-string v16, "vivo.trust.failed"

    .line 37
    .line 38
    const-string v17, "worker.failure"

    .line 39
    .line 40
    filled-new-array/range {v7 .. v17}, [Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-static {v5}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-eqz v7, :cond_36

    .line 53
    .line 54
    goto :goto_4e

    .line 55
    :cond_36
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    :cond_3a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_4e

    .line 64
    .line 65
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    check-cast v7, Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v0, v7}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-eqz v7, :cond_3a

    .line 76
    .line 77
    goto/16 :goto_f6

    .line 78
    .line 79
    :cond_4e
    :goto_4e
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineStepRaw:Ljava/lang/String;

    .line 80
    .line 81
    const/4 v7, 0x1

    .line 82
    if-eqz v5, :cond_64

    .line 83
    .line 84
    new-array v8, v7, [C

    .line 85
    .line 86
    const/16 v9, 0xa

    .line 87
    .line 88
    aput-char v9, v8, v6

    .line 89
    .line 90
    invoke-static {v5, v8}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    if-eqz v5, :cond_64

    .line 95
    .line 96
    invoke-static {v5, v9}, Lkotlin/text/StringsKt;->substringAfterLast$default(Ljava/lang/String;C)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    goto :goto_65

    .line 101
    :cond_64
    const/4 v5, 0x0

    .line 102
    :goto_65
    if-nez v5, :cond_69

    .line 103
    .line 104
    const-string v5, ""

    .line 105
    .line 106
    :cond_69
    const-string v8, "vivo_update_engine"

    .line 107
    .line 108
    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-nez v5, :cond_73

    .line 113
    .line 114
    goto/16 :goto_f6

    .line 115
    .line 116
    :cond_73
    const-string v5, "engine.update.log"

    .line 117
    .line 118
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 119
    .line 120
    invoke-interface {v8, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_9c

    .line 125
    .line 126
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineUpdateLogRaw:Ljava/lang/String;

    .line 127
    .line 128
    if-nez v5, :cond_83

    .line 129
    .line 130
    goto/16 :goto_f6

    .line 131
    .line 132
    :cond_83
    const-string v8, "ErrorCode::kSuccess"

    .line 133
    .line 134
    invoke-static {v5, v8, v6}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-nez v8, :cond_f6

    .line 139
    .line 140
    const-string v8, "kSuccess (0)"

    .line 141
    .line 142
    invoke-static {v5, v8, v6}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 143
    .line 144
    .line 145
    move-result v8

    .line 146
    if-nez v8, :cond_f6

    .line 147
    .line 148
    const-string v8, "UPDATE_STATUS_UPDATED_NEED_REBOOT"

    .line 149
    .line 150
    invoke-static {v5, v8, v6}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    if-eqz v5, :cond_9c

    .line 155
    .line 156
    goto :goto_f6

    .line 157
    :cond_9c
    iget-object v5, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->probeBoot:Ljava/lang/String;

    .line 158
    .line 159
    if-nez v5, :cond_a1

    .line 160
    .line 161
    goto :goto_f6

    .line 162
    :cond_a1
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 163
    .line 164
    invoke-static {v5}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-nez v8, :cond_aa

    .line 169
    .line 170
    goto :goto_f6

    .line 171
    :cond_aa
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sourceSlot:Ljava/lang/String;

    .line 172
    .line 173
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v8

    .line 177
    invoke-static {v8}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    check-cast v8, Ljava/lang/Iterable;

    .line 182
    .line 183
    invoke-static {v8, v0}, Lkotlin/collections/CollectionsKt;->contains(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    if-nez v8, :cond_bd

    .line 188
    .line 189
    goto :goto_f6

    .line 190
    :cond_bd
    if-eqz p4, :cond_dd

    .line 191
    .line 192
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 201
    .line 202
    invoke-virtual {v1, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-eqz v3, :cond_f6

    .line 214
    .line 215
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-nez v0, :cond_ea

    .line 220
    .line 221
    goto :goto_f6

    .line 222
    :cond_dd
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    if-nez v3, :cond_ea

    .line 227
    .line 228
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-nez v0, :cond_ea

    .line 233
    .line 234
    goto :goto_f6

    .line 235
    :cond_ea
    invoke-static/range {p1 .. p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-nez v0, :cond_111

    .line 240
    .line 241
    invoke-static/range {p1 .. p1}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-nez v0, :cond_f7

    .line 246
    .line 247
    :cond_f6
    :goto_f6
    return v6

    .line 248
    :cond_f7
    move-object/from16 v0, p1

    .line 249
    .line 250
    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-nez v0, :cond_107

    .line 255
    .line 256
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 257
    .line 258
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_10f

    .line 263
    .line 264
    :cond_107
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 265
    .line 266
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-eqz v0, :cond_117

    .line 271
    .line 272
    :cond_10f
    move v6, v7

    .line 273
    goto :goto_117

    .line 274
    :cond_111
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 275
    .line 276
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    :cond_117
    :goto_117
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 281
    .line 282
    .line 283
    move-result-object v0
    :try_end_11b
    .catchall {:try_start_a .. :try_end_11b} :catchall_11c

    .line 284
    goto :goto_121

    .line 285
    :catchall_11c
    move-exception v0

    .line 286
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    :goto_121
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 291
    .line 292
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 293
    .line 294
    if-eqz v2, :cond_128

    .line 295
    .line 296
    move-object v0, v1

    .line 297
    :cond_128
    check-cast v0, Ljava/lang/Boolean;

    .line 298
    .line 299
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    return v0
.end method

.method public static hasDoneMarker(Ljava/io/File;)Z
    .registers 4

    .line 1
    const-string v0, "done"

    .line 2
    .line 3
    if-eqz p0, :cond_33

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    :try_start_5
    new-instance v2, Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {v2, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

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
    invoke-static {p0, v0}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    xor-int/2addr p0, v1

    .line 26
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_1d
    .catchall {:try_start_5 .. :try_end_1d} :catchall_1e

    .line 30
    goto :goto_23

    .line 31
    :catchall_1e
    move-exception p0

    .line 32
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :goto_23
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 37
    .line 38
    instance-of v2, p0, Lkotlin/Result$Failure;

    .line 39
    .line 40
    if-eqz v2, :cond_2a

    .line 41
    .line 42
    move-object p0, v0

    .line 43
    :cond_2a
    check-cast p0, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_33

    .line 50
    .line 51
    goto :goto_34

    .line 52
    :cond_33
    const/4 v1, 0x0

    .line 53
    :goto_34
    return v1
.end method

.method public static hasWriteStarted(Ljava/io/File;)Z
    .registers 4

    .line 1
    const-string v0, "write.started"

    .line 2
    .line 3
    if-eqz p0, :cond_33

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    :try_start_5
    new-instance v2, Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {v2, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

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
    invoke-static {p0, v0}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    xor-int/2addr p0, v1

    .line 26
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_1d
    .catchall {:try_start_5 .. :try_end_1d} :catchall_1e

    .line 30
    goto :goto_23

    .line 31
    :catchall_1e
    move-exception p0

    .line 32
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :goto_23
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 37
    .line 38
    instance-of v2, p0, Lkotlin/Result$Failure;

    .line 39
    .line 40
    if-eqz v2, :cond_2a

    .line 41
    .line 42
    move-object p0, v0

    .line 43
    :cond_2a
    check-cast p0, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_33

    .line 50
    .line 51
    goto :goto_34

    .line 52
    :cond_33
    const/4 v1, 0x0

    .line 53
    :goto_34
    return v1
.end method

.method public static isOemEngineOwned(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Z)Z
    .registers 3

    .line 1
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z

    .line 2
    .line 3
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 4
    .line 5
    if-eqz v0, :cond_22

    .line 6
    .line 7
    const-string v0, "engine.session"

    .line 8
    .line 9
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1e

    .line 14
    .line 15
    const-string v0, "engine.step"

    .line 16
    .line 17
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1e

    .line 22
    .line 23
    const-string v0, "write.started"

    .line 24
    .line 25
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_22

    .line 30
    .line 31
    :cond_1e
    if-nez p1, :cond_22

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_22
    const/4 p0, 0x0

    .line 36
    return p0
.end method

.method public static synthetic isOemEngineOwned$default(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z
    .registers 2

    .line 1
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateVivoUeOverheatAbort(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Z)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static isOemPreUpdateFailedAbort(Ljava/io/File;)Z
    .registers 2

    .line 1
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isDirectory:Z

    .line 6
    .line 7
    if-nez v0, :cond_a

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_a
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateOemPreUpdateAbort(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static isReplaceableBeforeWriteOrEngine(Ljava/io/File;Z)Z
    .registers 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    iget-boolean v0, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isDirectory:Z

    .line 9
    .line 10
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 11
    .line 12
    if-nez v0, :cond_e

    .line 13
    .line 14
    goto :goto_39

    .line 15
    :cond_e
    if-eqz p1, :cond_19

    .line 16
    .line 17
    const-string p1, "done"

    .line 18
    .line 19
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_19

    .line 24
    .line 25
    goto :goto_39

    .line 26
    :cond_19
    const-string p1, "write.started"

    .line 27
    .line 28
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_39

    .line 33
    .line 34
    const-string p1, "engine.session"

    .line 35
    .line 36
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_39

    .line 41
    .line 42
    const-string p1, "engine.step"

    .line 43
    .line 44
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_39

    .line 49
    .line 50
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned$default(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_39

    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    return p0

    .line 58
    :cond_39
    :goto_39
    const/4 p0, 0x0

    .line 59
    return p0
.end method

.method public static isVerifiedExitedExecutionLease$app(Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;ZLjava/lang/String;Ljava/lang/String;)Z
    .registers 15

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;->bootStamp:Ljava/lang/String;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;->profileHash:Ljava/lang/String;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;->phase:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->EXECUTION_LEASE_PHASES:Ljava/util/Set;

    .line 14
    .line 15
    invoke-interface {v2, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x1

    .line 21
    if-eqz v2, :cond_18

    .line 22
    .line 23
    move v2, v4

    .line 24
    goto :goto_3b

    .line 25
    :cond_18
    const-string v2, "x9u_"

    .line 26
    .line 27
    invoke-static {p0, v2, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_3a

    .line 32
    .line 33
    const-string v9, "x9u_running"

    .line 34
    .line 35
    const-string v10, "x9u_status"

    .line 36
    .line 37
    const-string v5, "x9u_probe"

    .line 38
    .line 39
    const-string v6, "x9u_inspect"

    .line 40
    .line 41
    const-string v7, "x9u_plan"

    .line 42
    .line 43
    const-string v8, "x9u_dry-run"

    .line 44
    .line 45
    filled-new-array/range {v5 .. v10}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v2, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    xor-int/2addr v2, v4

    .line 58
    goto :goto_3b

    .line 59
    :cond_3a
    move v2, v3

    .line 60
    :goto_3b
    if-nez v2, :cond_3e

    .line 61
    .line 62
    goto :goto_74

    .line 63
    :cond_3e
    if-eqz p2, :cond_54

    .line 64
    .line 65
    invoke-static {p2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_47

    .line 70
    .line 71
    goto :goto_54

    .line 72
    :cond_47
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_54

    .line 77
    .line 78
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-nez p2, :cond_54

    .line 83
    .line 84
    goto :goto_74

    .line 85
    :cond_54
    :goto_54
    if-eqz p3, :cond_6a

    .line 86
    .line 87
    invoke-static {p3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    if-eqz p2, :cond_5d

    .line 92
    .line 93
    goto :goto_6a

    .line 94
    :cond_5d
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-nez p2, :cond_6a

    .line 99
    .line 100
    invoke-virtual {v0, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-nez p2, :cond_6a

    .line 105
    .line 106
    goto :goto_74

    .line 107
    :cond_6a
    :goto_6a
    if-eqz p1, :cond_75

    .line 108
    .line 109
    const-string p1, "engine-cancel"

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-nez p0, :cond_75

    .line 116
    .line 117
    :goto_74
    return v3

    .line 118
    :cond_75
    return v4
.end method

.method public static observeViaBridge(Lcom/xuannguyen/cmtoppo/core/IShellBridge;Ljava/io/File;ZLkotlin/jvm/functions/Function0;)Lcom/xuannguyen/cmtoppo/core/WorkerProbeReading;
    .registers 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p0, v0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->workerStatus(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->parse(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :try_start_17
    new-instance v2, Lorg/json/JSONObject;

    .line 25
    .line 26
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v3, "observation"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-string v3, "retained_worker_v1"

    .line 36
    .line 37
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v2
    :try_end_2c
    .catchall {:try_start_17 .. :try_end_2c} :catchall_2d

    .line 45
    goto :goto_32

    .line 46
    :catchall_2d
    move-exception v2

    .line 47
    invoke-static {v2}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    :goto_32
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 52
    .line 53
    instance-of v4, v2, Lkotlin/Result$Failure;

    .line 54
    .line 55
    if-eqz v4, :cond_39

    .line 56
    .line 57
    move-object v2, v3

    .line 58
    :cond_39
    check-cast v2, Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 65
    .line 66
    if-ne v1, v3, :cond_94

    .line 67
    .line 68
    if-nez v2, :cond_94

    .line 69
    .line 70
    if-eqz p3, :cond_94

    .line 71
    .line 72
    :try_start_47
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    check-cast p3, Ljava/lang/String;
    :try_end_4d
    .catchall {:try_start_47 .. :try_end_4d} :catchall_4e

    .line 77
    .line 78
    goto :goto_53

    .line 79
    :catchall_4e
    move-exception p3

    .line 80
    invoke-static {p3}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    :goto_53
    invoke-static {p3}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-nez v0, :cond_5a

    .line 89
    .line 90
    goto :goto_91

    .line 91
    :cond_5a
    const-string p3, "state"

    .line 92
    .line 93
    const-string v1, "UNKNOWN"

    .line 94
    .line 95
    invoke-static {p3, v1}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 96
    .line 97
    .line 98
    move-result-object p3

    .line 99
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const-string v2, "cause"

    .line 108
    .line 109
    invoke-virtual {p3, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->files:Ljava/util/List;

    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    if-nez v0, :cond_7a

    .line 120
    .line 121
    const-string v0, ""

    .line 122
    .line 123
    :cond_7a
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/ErrorReport;->redact$app(Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    const/16 v1, 0x5dc

    .line 128
    .line 129
    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->take(ILjava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v1, "detail"

    .line 134
    .line 135
    invoke-virtual {p3, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 136
    .line 137
    .line 138
    move-result-object p3

    .line 139
    invoke-virtual {p3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p3

    .line 143
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    :goto_91
    move-object v0, p3

    .line 147
    check-cast v0, Ljava/lang/String;

    .line 148
    .line 149
    :cond_94
    sget-object p3, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 150
    .line 151
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    invoke-static {v0}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->parse(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    sget-object v1, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 159
    .line 160
    const/4 v2, 0x0

    .line 161
    if-ne p3, v1, :cond_b7

    .line 162
    .line 163
    invoke-static {p1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->probeLease(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/LeaseProof;

    .line 164
    .line 165
    .line 166
    move-result-object p3

    .line 167
    instance-of v1, p3, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;

    .line 168
    .line 169
    if-eqz v1, :cond_b9

    .line 170
    .line 171
    check-cast p3, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;

    .line 172
    .line 173
    iget-object p1, p3, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;->bootStamp:Ljava/lang/String;

    .line 174
    .line 175
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 176
    .line 177
    .line 178
    move-result p3

    .line 179
    const-string v0, "RUNNING_THIS_JOB"

    .line 180
    .line 181
    if-nez p3, :cond_b7

    .line 182
    .line 183
    goto :goto_f6

    .line 184
    :cond_b7
    :goto_b7
    move-object p1, v2

    .line 185
    goto :goto_f6

    .line 186
    :cond_b9
    instance-of v1, p3, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;

    .line 187
    .line 188
    if-eqz v1, :cond_b7

    .line 189
    .line 190
    check-cast p3, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;

    .line 191
    .line 192
    const-string v1, "engine.cancel.intent"

    .line 193
    .line 194
    :try_start_c1
    new-instance v3, Ljava/io/File;

    .line 195
    .line 196
    invoke-direct {v3, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    sget-object v1, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 204
    .line 205
    filled-new-array {v1}, [Ljava/nio/file/LinkOption;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    invoke-static {p1, v1}, Ljava/nio/file/Files;->notExists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    xor-int/lit8 p1, p1, 0x1

    .line 214
    .line 215
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 216
    .line 217
    .line 218
    move-result-object p1
    :try_end_da
    .catchall {:try_start_c1 .. :try_end_da} :catchall_db

    .line 219
    goto :goto_e0

    .line 220
    :catchall_db
    move-exception p1

    .line 221
    invoke-static {p1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    :goto_e0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 226
    .line 227
    instance-of v3, p1, Lkotlin/Result$Failure;

    .line 228
    .line 229
    if-eqz v3, :cond_e7

    .line 230
    .line 231
    move-object p1, v1

    .line 232
    :cond_e7
    check-cast p1, Ljava/lang/Boolean;

    .line 233
    .line 234
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    invoke-static {p3, p1, v2, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isVerifiedExitedExecutionLease$app(Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;ZLjava/lang/String;Ljava/lang/String;)Z

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    if-eqz p1, :cond_b7

    .line 243
    .line 244
    const-string v0, "IDLE"

    .line 245
    .line 246
    goto :goto_b7

    .line 247
    :goto_f6
    if-eqz p2, :cond_120

    .line 248
    .line 249
    :try_start_f8
    new-instance p2, Lorg/json/JSONObject;

    .line 250
    .line 251
    invoke-interface {p0}, Lcom/xuannguyen/cmtoppo/core/IShellBridge;->identity()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-direct {p2, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    const-string p0, "bootStamp"

    .line 259
    .line 260
    invoke-virtual {p2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p0
    :try_end_107
    .catchall {:try_start_f8 .. :try_end_107} :catchall_108

    .line 264
    goto :goto_10d

    .line 265
    :catchall_108
    move-exception p0

    .line 266
    invoke-static {p0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    :goto_10d
    instance-of p2, p0, Lkotlin/Result$Failure;

    .line 271
    .line 272
    if-eqz p2, :cond_112

    .line 273
    .line 274
    move-object p0, v2

    .line 275
    :cond_112
    check-cast p0, Ljava/lang/String;

    .line 276
    .line 277
    if-eqz p0, :cond_120

    .line 278
    .line 279
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 280
    .line 281
    .line 282
    move-result p2

    .line 283
    if-nez p2, :cond_11d

    .line 284
    .line 285
    move-object v2, p0

    .line 286
    :cond_11d
    if-eqz v2, :cond_120

    .line 287
    .line 288
    move-object p1, v2

    .line 289
    :cond_120
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/WorkerProbeReading;

    .line 290
    .line 291
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    invoke-direct {p0, v0, p1}, Lcom/xuannguyen/cmtoppo/core/WorkerProbeReading;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    return-object p0
.end method

.method public static parseLeaseWire(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;
    .registers 9

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [C

    .line 3
    .line 4
    fill-array-data v0, :array_dc

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lkotlin/text/StringsKt;->lines(Ljava/lang/String;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_c8

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "CMT_WORKER_LEASE_1"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_23

    .line 33
    .line 34
    goto/16 :goto_c8

    .line 35
    .line 36
    :cond_23
    const/4 v1, 0x1

    .line 37
    invoke-static {p0, v1}, Lkotlin/collections/CollectionsKt;->drop(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-string v1, ""

    .line 46
    .line 47
    const/4 v2, -0x1

    .line 48
    move-object v3, v1

    .line 49
    move v4, v2

    .line 50
    move-object v2, v3

    .line 51
    :goto_32
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_90

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Ljava/lang/String;

    .line 62
    .line 63
    const/16 v6, 0x3d

    .line 64
    .line 65
    const/4 v7, 0x6

    .line 66
    invoke-static {v5, v6, v0, v7}, Lkotlin/text/StringsKt;->indexOf$default(Ljava/lang/CharSequence;CII)I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-gtz v6, :cond_49

    .line 71
    .line 72
    goto/16 :goto_c8

    .line 73
    .line 74
    :cond_49
    invoke-virtual {v5, v0, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    add-int/lit8 v6, v6, 0x1

    .line 79
    .line 80
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    sparse-switch v6, :sswitch_data_ca

    .line 89
    .line 90
    .line 91
    goto :goto_32

    .line 92
    :sswitch_5b
    const-string v6, "phase"

    .line 93
    .line 94
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-nez v6, :cond_64

    .line 99
    .line 100
    goto :goto_32

    .line 101
    :cond_64
    move-object v2, v5

    .line 102
    goto :goto_32

    .line 103
    :sswitch_66
    const-string v6, "boot"

    .line 104
    .line 105
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-nez v6, :cond_6f

    .line 110
    .line 111
    goto :goto_32

    .line 112
    :cond_6f
    move-object v3, v5

    .line 113
    goto :goto_32

    .line 114
    :sswitch_71
    const-string v6, "pid"

    .line 115
    .line 116
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-nez v6, :cond_7a

    .line 121
    .line 122
    goto :goto_32

    .line 123
    :cond_7a
    invoke-static {v5}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    if-eqz v4, :cond_c8

    .line 128
    .line 129
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    goto :goto_32

    .line 134
    :sswitch_85
    const-string v6, "profile"

    .line 135
    .line 136
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-nez v6, :cond_8e

    .line 141
    .line 142
    goto :goto_32

    .line 143
    :cond_8e
    move-object v1, v5

    .line 144
    goto :goto_32

    .line 145
    :cond_90
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-lez p0, :cond_9f

    .line 150
    .line 151
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->HEX64:Lkotlin/text/Regex;

    .line 152
    .line 153
    invoke-virtual {p0, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-nez p0, :cond_9f

    .line 158
    .line 159
    goto :goto_c8

    .line 160
    :cond_9f
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    if-nez p0, :cond_c8

    .line 165
    .line 166
    if-gtz v4, :cond_a8

    .line 167
    .line 168
    goto :goto_c8

    .line 169
    :cond_a8
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-lez p0, :cond_b7

    .line 174
    .line 175
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 176
    .line 177
    invoke-static {v3}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    if-nez p0, :cond_b7

    .line 182
    .line 183
    goto :goto_c8

    .line 184
    :cond_b7
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;

    .line 185
    .line 186
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 187
    .line 188
    .line 189
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->profileHash:Ljava/lang/String;

    .line 190
    .line 191
    iput-object v2, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->phase:Ljava/lang/String;

    .line 192
    .line 193
    iput v4, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->pid:I

    .line 194
    .line 195
    iput-object v3, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->bootStamp:Ljava/lang/String;

    .line 196
    .line 197
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 198
    .line 199
    .line 200
    return-object p0

    .line 201
    :cond_c8
    :goto_c8
    const/4 p0, 0x0

    .line 202
    return-object p0

    .line 203
    :sswitch_data_ca
    .sparse-switch
        -0x12717657 -> :sswitch_85
        0x1b18b -> :sswitch_71
        0x2e3af2 -> :sswitch_66
        0x65b097b -> :sswitch_5b
    .end sparse-switch

    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    :array_dc
    .array-data 2
        0xds
        0xas
    .end array-data
.end method

.method public static probeLease(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/LeaseProof;
    .registers 2

    .line 1
    if-nez p0, :cond_5

    .line 2
    .line 3
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Absent;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/LeaseProof$Absent;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_5
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->jvmLeaseProbeLock:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_8
    invoke-static {p0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->probeLeaseLocked(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/LeaseProof;

    .line 10
    .line 11
    .line 12
    move-result-object p0
    :try_end_c
    .catchall {:try_start_8 .. :try_end_c} :catchall_e

    .line 13
    monitor-exit v0

    .line 14
    return-object p0

    .line 15
    :catchall_e
    move-exception p0

    .line 16
    monitor-exit v0

    .line 17
    throw p0
.end method

.method public static probeLeaseLocked(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/LeaseProof;
    .registers 13

    .line 1
    const-class v1, Ljava/nio/file/attribute/BasicFileAttributes;

    .line 2
    .line 3
    :try_start_2
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v2, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 8
    .line 9
    filled-new-array {v2}, [Ljava/nio/file/LinkOption;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v0, v2}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v0
    :try_end_14
    .catchall {:try_start_2 .. :try_end_14} :catchall_15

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
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 28
    .line 29
    instance-of v3, v0, Lkotlin/Result$Failure;

    .line 30
    .line 31
    if-eqz v3, :cond_21

    .line 32
    .line 33
    move-object v0, v2

    .line 34
    :cond_21
    check-cast v0, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2b

    .line 41
    .line 42
    goto/16 :goto_1b8

    .line 43
    .line 44
    :cond_2b
    const-string v0, "worker.lease"

    .line 45
    .line 46
    invoke-static {p0, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Ljava/lang/String;)Ljava/nio/file/Path;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const/4 v2, 0x0

    .line 51
    move v3, v2

    .line 52
    :goto_33
    const/4 v0, 0x2

    .line 53
    if-ge v3, v0, :cond_1bb

    .line 54
    .line 55
    :try_start_36
    sget-object v0, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 56
    .line 57
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-static {p0, v1, v4}, Ljava/nio/file/Files;->readAttributes(Ljava/nio/file/Path;Ljava/lang/Class;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/BasicFileAttributes;

    .line 62
    .line 63
    .line 64
    move-result-object v4
    :try_end_40
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_36 .. :try_end_40} :catch_1b8
    .catch Ljava/io/IOException; {:try_start_36 .. :try_end_40} :catch_1a3

    .line 65
    invoke-interface {v4}, Ljava/nio/file/attribute/BasicFileAttributes;->isRegularFile()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_196

    .line 70
    .line 71
    invoke-interface {v4}, Ljava/nio/file/attribute/BasicFileAttributes;->isSymbolicLink()Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-nez v5, :cond_196

    .line 76
    .line 77
    invoke-interface {v4}, Ljava/nio/file/attribute/BasicFileAttributes;->size()J

    .line 78
    .line 79
    .line 80
    move-result-wide v5

    .line 81
    const-wide/16 v7, 0x1

    .line 82
    .line 83
    cmp-long v7, v7, v5

    .line 84
    .line 85
    if-gtz v7, :cond_196

    .line 86
    .line 87
    const-wide/16 v7, 0x801

    .line 88
    .line 89
    cmp-long v5, v5, v7

    .line 90
    .line 91
    if-gez v5, :cond_196

    .line 92
    .line 93
    const/4 v5, 0x0

    .line 94
    :try_start_5d
    const-string v6, "unix:nlink"

    .line 95
    .line 96
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {p0, v6, v0}, Ljava/nio/file/Files;->getAttribute(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    instance-of v6, v0, Ljava/lang/Integer;

    .line 105
    .line 106
    if-eqz v6, :cond_70

    .line 107
    .line 108
    check-cast v0, Ljava/lang/Integer;
    :try_end_6d
    .catchall {:try_start_5d .. :try_end_6d} :catchall_6e

    .line 109
    .line 110
    goto :goto_76

    .line 111
    :catchall_6e
    move-exception v0

    .line 112
    goto :goto_72

    .line 113
    :cond_70
    move-object v0, v5

    .line 114
    goto :goto_76

    .line 115
    :goto_72
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    :goto_76
    instance-of v6, v0, Lkotlin/Result$Failure;

    .line 120
    .line 121
    if-eqz v6, :cond_7b

    .line 122
    .line 123
    move-object v0, v5

    .line 124
    :cond_7b
    check-cast v0, Ljava/lang/Integer;

    .line 125
    .line 126
    if-eqz v0, :cond_93

    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    const/4 v6, 0x1

    .line 133
    if-eq v0, v6, :cond_93

    .line 134
    .line 135
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 136
    .line 137
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 138
    .line 139
    .line 140
    const-string v0, "hardlink"

    .line 141
    .line 142
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 143
    .line 144
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 145
    .line 146
    .line 147
    return-object p0

    .line 148
    :cond_93
    invoke-interface {v4}, Ljava/nio/file/attribute/BasicFileAttributes;->fileKey()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    :try_start_97
    sget-object v4, Ljava/nio/file/StandardOpenOption;->READ:Ljava/nio/file/StandardOpenOption;

    .line 153
    .line 154
    sget-object v6, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 155
    .line 156
    filled-new-array {v4, v6}, [Ljava/nio/file/OpenOption;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-static {p0, v4}, Ljava/nio/channels/FileChannel;->open(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/nio/channels/FileChannel;

    .line 161
    .line 162
    .line 163
    move-result-object v6
    :try_end_a3
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_97 .. :try_end_a3} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_97 .. :try_end_a3} :catch_181

    .line 164
    const/16 v4, 0x800

    .line 165
    .line 166
    :try_start_a5
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    move v7, v2

    .line 171
    :goto_aa
    invoke-virtual {v4}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    if-eqz v8, :cond_bd

    .line 176
    .line 177
    int-to-long v8, v7

    .line 178
    invoke-virtual {v6, v4, v8, v9}, Ljava/nio/channels/FileChannel;->read(Ljava/nio/ByteBuffer;J)I

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    if-lez v8, :cond_bd

    .line 183
    .line 184
    add-int/2addr v7, v8

    .line 185
    goto :goto_aa

    .line 186
    :catchall_b9
    move-exception v0

    .line 187
    move-object p0, v0

    .line 188
    goto/16 :goto_17b

    .line 189
    .line 190
    :cond_bd
    if-gtz v7, :cond_cf

    .line 191
    .line 192
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 193
    .line 194
    const-string v0, "empty"

    .line 195
    .line 196
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 197
    .line 198
    .line 199
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 200
    .line 201
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V
    :try_end_cb
    .catchall {:try_start_a5 .. :try_end_cb} :catchall_b9

    .line 202
    .line 203
    .line 204
    :try_start_cb
    invoke-static {v6, v5}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_ce
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_cb .. :try_end_ce} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_cb .. :try_end_ce} :catch_181

    .line 205
    .line 206
    .line 207
    return-object p0

    .line 208
    :cond_cf
    :try_start_cf
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->array()[B

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 216
    .line 217
    new-instance v9, Ljava/lang/String;

    .line 218
    .line 219
    invoke-direct {v9, v4, v2, v7, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->parseLeaseWire(Ljava/lang/String;)Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    if-nez v4, :cond_f3

    .line 227
    .line 228
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 229
    .line 230
    const-string v0, "malformed_wire"

    .line 231
    .line 232
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 233
    .line 234
    .line 235
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 236
    .line 237
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V
    :try_end_ef
    .catchall {:try_start_cf .. :try_end_ef} :catchall_b9

    .line 238
    .line 239
    .line 240
    :try_start_ef
    invoke-static {v6, v5}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_f2
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_ef .. :try_end_f2} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_ef .. :try_end_f2} :catch_181

    .line 241
    .line 242
    .line 243
    return-object p0

    .line 244
    :cond_f3
    const-wide v9, 0x7fffffffffffffffL

    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    const/4 v11, 0x1

    .line 250
    const-wide/16 v7, 0x0

    .line 251
    .line 252
    :try_start_fb
    invoke-virtual/range {v6 .. v11}, Ljava/nio/channels/FileChannel;->tryLock(JJZ)Ljava/nio/channels/FileLock;

    .line 253
    .line 254
    .line 255
    move-result-object v7
    :try_end_ff
    .catch Ljava/nio/channels/OverlappingFileLockException; {:try_start_fb .. :try_end_ff} :catch_16b
    .catchall {:try_start_fb .. :try_end_ff} :catchall_b9

    .line 256
    if-nez v7, :cond_11d

    .line 257
    .line 258
    :try_start_101
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;

    .line 259
    .line 260
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->profileHash:Ljava/lang/String;

    .line 261
    .line 262
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->phase:Ljava/lang/String;

    .line 263
    .line 264
    iget v2, v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->pid:I

    .line 265
    .line 266
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->bootStamp:Ljava/lang/String;

    .line 267
    .line 268
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 269
    .line 270
    .line 271
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;->profileHash:Ljava/lang/String;

    .line 272
    .line 273
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;->phase:Ljava/lang/String;

    .line 274
    .line 275
    iput v2, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;->pid:I

    .line 276
    .line 277
    iput-object v3, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;->bootStamp:Ljava/lang/String;

    .line 278
    .line 279
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V
    :try_end_119
    .catchall {:try_start_101 .. :try_end_119} :catchall_b9

    .line 280
    .line 281
    .line 282
    :try_start_119
    invoke-interface {v6}, Ljava/io/Closeable;->close()V
    :try_end_11c
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_119 .. :try_end_11c} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_119 .. :try_end_11c} :catch_181

    .line 283
    .line 284
    .line 285
    return-object p0

    .line 286
    :cond_11d
    :try_start_11d
    invoke-virtual {v7}, Ljava/nio/channels/FileLock;->release()V
    :try_end_120
    .catchall {:try_start_11d .. :try_end_120} :catchall_b9

    .line 287
    .line 288
    .line 289
    :try_start_120
    sget-object v7, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 290
    .line 291
    filled-new-array {v7}, [Ljava/nio/file/LinkOption;

    .line 292
    .line 293
    .line 294
    move-result-object v7

    .line 295
    invoke-static {p0, v1, v7}, Ljava/nio/file/Files;->readAttributes(Ljava/nio/file/Path;Ljava/lang/Class;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/BasicFileAttributes;

    .line 296
    .line 297
    .line 298
    move-result-object v7

    .line 299
    invoke-interface {v7}, Ljava/nio/file/attribute/BasicFileAttributes;->fileKey()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v5
    :try_end_12e
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_120 .. :try_end_12e} :catch_12e
    .catchall {:try_start_120 .. :try_end_12e} :catchall_b9

    .line 303
    :catch_12e
    if-eqz v0, :cond_14f

    .line 304
    .line 305
    :try_start_130
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v0
    :try_end_134
    .catchall {:try_start_130 .. :try_end_134} :catchall_b9

    .line 309
    if-nez v0, :cond_14f

    .line 310
    .line 311
    if-nez v3, :cond_13f

    .line 312
    .line 313
    :try_start_138
    invoke-interface {v6}, Ljava/io/Closeable;->close()V
    :try_end_13b
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_138 .. :try_end_13b} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_138 .. :try_end_13b} :catch_181

    .line 314
    .line 315
    .line 316
    add-int/lit8 v3, v3, 0x1

    .line 317
    .line 318
    goto/16 :goto_33

    .line 319
    .line 320
    :cond_13f
    :try_start_13f
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 321
    .line 322
    const-string v0, "inode_rotated"

    .line 323
    .line 324
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 325
    .line 326
    .line 327
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 328
    .line 329
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V
    :try_end_14b
    .catchall {:try_start_13f .. :try_end_14b} :catchall_b9

    .line 330
    .line 331
    .line 332
    :try_start_14b
    invoke-interface {v6}, Ljava/io/Closeable;->close()V
    :try_end_14e
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_14b .. :try_end_14e} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_14b .. :try_end_14e} :catch_181

    .line 333
    .line 334
    .line 335
    return-object p0

    .line 336
    :cond_14f
    :try_start_14f
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;

    .line 337
    .line 338
    iget-object v0, v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->profileHash:Ljava/lang/String;

    .line 339
    .line 340
    iget-object v1, v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->phase:Ljava/lang/String;

    .line 341
    .line 342
    iget v2, v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->pid:I

    .line 343
    .line 344
    iget-object v3, v4, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->bootStamp:Ljava/lang/String;

    .line 345
    .line 346
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 347
    .line 348
    .line 349
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;->profileHash:Ljava/lang/String;

    .line 350
    .line 351
    iput-object v1, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;->phase:Ljava/lang/String;

    .line 352
    .line 353
    iput v2, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;->pid:I

    .line 354
    .line 355
    iput-object v3, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;->bootStamp:Ljava/lang/String;

    .line 356
    .line 357
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V
    :try_end_167
    .catchall {:try_start_14f .. :try_end_167} :catchall_b9

    .line 358
    .line 359
    .line 360
    :try_start_167
    invoke-interface {v6}, Ljava/io/Closeable;->close()V
    :try_end_16a
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_167 .. :try_end_16a} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_167 .. :try_end_16a} :catch_181

    .line 361
    .line 362
    .line 363
    return-object p0

    .line 364
    :catch_16b
    :try_start_16b
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 365
    .line 366
    const-string v0, "overlapping_lock"

    .line 367
    .line 368
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 369
    .line 370
    .line 371
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 372
    .line 373
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V
    :try_end_177
    .catchall {:try_start_16b .. :try_end_177} :catchall_b9

    .line 374
    .line 375
    .line 376
    :try_start_177
    invoke-static {v6, v5}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_17a
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_177 .. :try_end_17a} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_177 .. :try_end_17a} :catch_181

    .line 377
    .line 378
    .line 379
    return-object p0

    .line 380
    :goto_17b
    :try_start_17b
    throw p0
    :try_end_17c
    .catchall {:try_start_17b .. :try_end_17c} :catchall_17c

    .line 381
    :catchall_17c
    move-exception v0

    .line 382
    :try_start_17d
    invoke-static {v6, p0}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 383
    .line 384
    .line 385
    throw v0
    :try_end_181
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_17d .. :try_end_181} :catch_1b8
    .catch Ljava/lang/Exception; {:try_start_17d .. :try_end_181} :catch_181

    .line 386
    :catch_181
    move-exception v0

    .line 387
    move-object p0, v0

    .line 388
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 389
    .line 390
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 391
    .line 392
    .line 393
    move-result-object p0

    .line 394
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p0

    .line 398
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 399
    .line 400
    .line 401
    iput-object p0, v0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 402
    .line 403
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 404
    .line 405
    .line 406
    return-object v0

    .line 407
    :cond_196
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 408
    .line 409
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 410
    .line 411
    .line 412
    const-string v0, "invalid_stat"

    .line 413
    .line 414
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 415
    .line 416
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 417
    .line 418
    .line 419
    return-object p0

    .line 420
    :catch_1a3
    move-exception v0

    .line 421
    move-object p0, v0

    .line 422
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 423
    .line 424
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 425
    .line 426
    .line 427
    move-result-object p0

    .line 428
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object p0

    .line 432
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 433
    .line 434
    .line 435
    iput-object p0, v0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 436
    .line 437
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 438
    .line 439
    .line 440
    return-object v0

    .line 441
    :catch_1b8
    :goto_1b8
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Absent;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/LeaseProof$Absent;

    .line 442
    .line 443
    return-object p0

    .line 444
    :cond_1bb
    new-instance p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;

    .line 445
    .line 446
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 447
    .line 448
    .line 449
    const-string v0, "retry_exhausted"

    .line 450
    .line 451
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Unreadable;->reason:Ljava/lang/String;

    .line 452
    .line 453
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 454
    .line 455
    .line 456
    return-object p0
.end method

.method public static project(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;
    .registers 110

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    iget-object v2, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->bridgeObservation:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 6
    .line 7
    iget-object v3, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->currentSlot:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->jobDir:Ljava/io/File;

    .line 10
    .line 11
    iget-object v5, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineStepRaw:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 14
    .line 15
    if-eqz v4, :cond_14

    .line 16
    .line 17
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isDirectory:Z

    .line 18
    .line 19
    if-nez v0, :cond_18

    .line 20
    .line 21
    :cond_14
    move-object v12, v2

    .line 22
    move-object v8, v4

    .line 23
    goto/16 :goto_a4d

    .line 24
    .line 25
    :cond_18
    iget-object v7, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->profile:Lcom/xuannguyen/cmtoppo/core/RomProfile;

    .line 26
    .line 27
    iget-object v0, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->knownBootStamp:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v8, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->lease:Lcom/xuannguyen/cmtoppo/core/LeaseProof;

    .line 30
    .line 31
    iget-boolean v9, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z

    .line 32
    .line 33
    const-string v10, "engine.session"

    .line 34
    .line 35
    invoke-interface {v6, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v11

    .line 39
    const-string v12, "engine.step"

    .line 40
    .line 41
    if-nez v11, :cond_34

    .line 42
    .line 43
    invoke-interface {v6, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v11

    .line 47
    if-eqz v11, :cond_31

    .line 48
    .line 49
    goto :goto_34

    .line 50
    :cond_31
    const/16 v26, 0x0

    .line 51
    .line 52
    goto :goto_36

    .line 53
    :cond_34
    :goto_34
    const/16 v26, 0x1

    .line 54
    .line 55
    :goto_36
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateVivoSm31CleanRollback(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 56
    .line 57
    .line 58
    move-result v31

    .line 59
    move/from16 v25, v9

    .line 60
    .line 61
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateVivoUeOverheatAbort(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateEngineCancelled(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 66
    .line 67
    .line 68
    move-result v28

    .line 69
    invoke-static {v1, v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isOemEngineOwned(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v16

    .line 73
    iget-object v11, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->explicitRebooted:Ljava/lang/Boolean;

    .line 74
    .line 75
    const/16 v17, 0x0

    .line 76
    .line 77
    if-nez v11, :cond_66

    .line 78
    .line 79
    iget v11, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->writtenBootCount:I

    .line 80
    .line 81
    const/16 v18, 0x0

    .line 82
    .line 83
    if-ltz v11, :cond_63

    .line 84
    .line 85
    iget v14, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->bootCount:I

    .line 86
    .line 87
    if-ltz v14, :cond_63

    .line 88
    .line 89
    if-le v14, v11, :cond_5c

    .line 90
    .line 91
    const/4 v11, 0x1

    .line 92
    goto :goto_5e

    .line 93
    :cond_5c
    move/from16 v11, v18

    .line 94
    .line 95
    :goto_5e
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 96
    .line 97
    .line 98
    move-result-object v11

    .line 99
    goto :goto_68

    .line 100
    :cond_63
    move-object/from16 v11, v17

    .line 101
    .line 102
    goto :goto_68

    .line 103
    :cond_66
    const/16 v18, 0x0

    .line 104
    .line 105
    :goto_68
    iget-object v14, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->localProcBootStamp:Ljava/lang/String;

    .line 106
    .line 107
    if-nez v14, :cond_70

    .line 108
    .line 109
    invoke-static {}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->currentBootStamp()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v14

    .line 113
    :cond_70
    instance-of v13, v8, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;

    .line 114
    .line 115
    if-eqz v13, :cond_7f

    .line 116
    .line 117
    move-object/from16 v20, v8

    .line 118
    .line 119
    check-cast v20, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;

    .line 120
    .line 121
    move-object/from16 v107, v20

    .line 122
    .line 123
    move-object/from16 v20, v0

    .line 124
    .line 125
    move-object/from16 v0, v107

    .line 126
    .line 127
    goto :goto_83

    .line 128
    :cond_7f
    move-object/from16 v20, v0

    .line 129
    .line 130
    move-object/from16 v0, v17

    .line 131
    .line 132
    :goto_83
    if-eqz v0, :cond_88

    .line 133
    .line 134
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$LockedLive;->bootStamp:Ljava/lang/String;

    .line 135
    .line 136
    goto :goto_8a

    .line 137
    :cond_88
    move-object/from16 v0, v17

    .line 138
    .line 139
    :goto_8a
    const-string v21, ""

    .line 140
    .line 141
    if-nez v0, :cond_90

    .line 142
    .line 143
    move-object/from16 v0, v21

    .line 144
    .line 145
    :cond_90
    invoke-static {v14}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 146
    .line 147
    .line 148
    move-result v22

    .line 149
    if-nez v22, :cond_97

    .line 150
    .line 151
    goto :goto_aa

    .line 152
    :cond_97
    invoke-static/range {v20 .. v20}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 153
    .line 154
    .line 155
    move-result v14

    .line 156
    if-nez v14, :cond_a0

    .line 157
    .line 158
    move-object/from16 v14, v20

    .line 159
    .line 160
    goto :goto_aa

    .line 161
    :cond_a0
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 162
    .line 163
    .line 164
    move-result v14

    .line 165
    if-nez v14, :cond_a8

    .line 166
    .line 167
    move-object v14, v0

    .line 168
    goto :goto_aa

    .line 169
    :cond_a8
    move-object/from16 v14, v21

    .line 170
    .line 171
    :goto_aa
    invoke-interface {v6, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    sget-object v20, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 176
    .line 177
    move/from16 v32, v9

    .line 178
    .line 179
    if-eqz v0, :cond_f6

    .line 180
    .line 181
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->engineSessionRaw:Ljava/lang/String;

    .line 182
    .line 183
    move-object/from16 v23, v12

    .line 184
    .line 185
    if-eqz v0, :cond_d0

    .line 186
    .line 187
    const/4 v9, 0x1

    .line 188
    const/16 v22, 0xa

    .line 189
    .line 190
    new-array v12, v9, [C

    .line 191
    .line 192
    aput-char v22, v12, v18

    .line 193
    .line 194
    invoke-static {v0, v12}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    if-eqz v0, :cond_d2

    .line 199
    .line 200
    new-array v12, v9, [C

    .line 201
    .line 202
    aput-char v22, v12, v18

    .line 203
    .line 204
    invoke-static {v0, v12}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    goto :goto_d4

    .line 209
    :cond_d0
    const/16 v22, 0xa

    .line 210
    .line 211
    :cond_d2
    move-object/from16 v0, v17

    .line 212
    .line 213
    :goto_d4
    if-nez v0, :cond_d8

    .line 214
    .line 215
    move-object/from16 v0, v20

    .line 216
    .line 217
    :cond_d8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 218
    .line 219
    .line 220
    move-result v9

    .line 221
    const/4 v12, 0x5

    .line 222
    if-ne v9, v12, :cond_fa

    .line 223
    .line 224
    move/from16 v9, v18

    .line 225
    .line 226
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v12

    .line 230
    const-string v9, "CMT_ENGINE_2"

    .line 231
    .line 232
    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v9

    .line 236
    if-eqz v9, :cond_fa

    .line 237
    .line 238
    const/4 v9, 0x3

    .line 239
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    check-cast v0, Ljava/lang/String;

    .line 244
    .line 245
    :cond_f4
    move-object v9, v0

    .line 246
    goto :goto_100

    .line 247
    :cond_f6
    move-object/from16 v23, v12

    .line 248
    .line 249
    const/16 v22, 0xa

    .line 250
    .line 251
    :cond_fa
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->probeBoot:Ljava/lang/String;

    .line 252
    .line 253
    if-nez v0, :cond_f4

    .line 254
    .line 255
    move-object/from16 v9, v21

    .line 256
    .line 257
    :goto_100
    invoke-static {v14}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-nez v0, :cond_127

    .line 262
    .line 263
    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-nez v0, :cond_127

    .line 268
    .line 269
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->temporarySuHashes:Ljava/util/Set;

    .line 270
    .line 271
    invoke-static {v14}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_127

    .line 276
    .line 277
    invoke-static {v9}, Lcom/xuannguyen/cmtoppo/core/KeepDataFinish;->validBootStamp(Ljava/lang/String;)Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_127

    .line 282
    .line 283
    invoke-virtual {v14, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    const/16 v19, 0x1

    .line 288
    .line 289
    xor-int/lit8 v0, v0, 0x1

    .line 290
    .line 291
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    goto :goto_129

    .line 296
    :cond_127
    move-object/from16 v0, v17

    .line 297
    .line 298
    :goto_129
    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 299
    .line 300
    invoke-static {v0, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v24

    .line 304
    if-nez v24, :cond_137

    .line 305
    .line 306
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v24

    .line 310
    if-eqz v24, :cond_13a

    .line 311
    .line 312
    :cond_137
    move-object/from16 v42, v9

    .line 313
    .line 314
    goto :goto_14e

    .line 315
    :cond_13a
    move-object/from16 v42, v9

    .line 316
    .line 317
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 318
    .line 319
    invoke-static {v0, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    if-nez v0, :cond_14f

    .line 324
    .line 325
    invoke-static {v11, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-eqz v0, :cond_14b

    .line 330
    .line 331
    goto :goto_14f

    .line 332
    :cond_14b
    move-object/from16 v9, v17

    .line 333
    .line 334
    goto :goto_14f

    .line 335
    :goto_14e
    move-object v9, v12

    .line 336
    :cond_14f
    :goto_14f
    if-nez v11, :cond_153

    .line 337
    .line 338
    move-object v0, v9

    .line 339
    goto :goto_154

    .line 340
    :cond_153
    move-object v0, v11

    .line 341
    :goto_154
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 342
    .line 343
    .line 344
    move-result v24

    .line 345
    move/from16 v27, v13

    .line 346
    .line 347
    const/16 v19, 0x1

    .line 348
    .line 349
    xor-int/lit8 v13, v24, 0x1

    .line 350
    .line 351
    invoke-static {v1, v14, v3, v0, v13}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateVivoUePreKSuccessReboot(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)Z

    .line 352
    .line 353
    .line 354
    move-result v33

    .line 355
    const-string v13, "vivo.trust.failed"

    .line 356
    .line 357
    if-eqz v7, :cond_18d

    .line 358
    .line 359
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v0

    .line 363
    if-eqz v0, :cond_18d

    .line 364
    .line 365
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoRfUpgrade()Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-nez v0, :cond_184

    .line 370
    .line 371
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoCnCamera()Z

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    if-nez v0, :cond_184

    .line 376
    .line 377
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoZaloAudio()Z

    .line 378
    .line 379
    .line 380
    move-result v0

    .line 381
    if-nez v0, :cond_184

    .line 382
    .line 383
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoDeviceNotice()Z

    .line 384
    .line 385
    .line 386
    move-result v0

    .line 387
    if-eqz v0, :cond_18d

    .line 388
    .line 389
    :cond_184
    invoke-interface {v6, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    if-nez v0, :cond_18d

    .line 394
    .line 395
    const/16 v34, 0x1

    .line 396
    .line 397
    goto :goto_18f

    .line 398
    :cond_18d
    const/16 v34, 0x0

    .line 399
    .line 400
    :goto_18f
    iget-object v0, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->completedOverride:Ljava/lang/Boolean;

    .line 401
    .line 402
    if-eqz v0, :cond_19a

    .line 403
    .line 404
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    :goto_197
    move/from16 v24, v0

    .line 409
    .line 410
    goto :goto_1ae

    .line 411
    :cond_19a
    if-eqz v7, :cond_1a7

    .line 412
    .line 413
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-eqz v0, :cond_1a7

    .line 418
    .line 419
    invoke-static {v7, v4}, Lcom/xuannguyen/cmtoppo/core/InstallCompletion;->accepted(Lcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;)Z

    .line 420
    .line 421
    .line 422
    move-result v0

    .line 423
    goto :goto_197

    .line 424
    :cond_1a7
    const-string v0, "done"

    .line 425
    .line 426
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    goto :goto_197

    .line 431
    :goto_1ae
    const-string v0, "keep.refused"

    .line 432
    .line 433
    invoke-virtual {v1, v0}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isRegular(Ljava/lang/String;)Z

    .line 434
    .line 435
    .line 436
    move-result v40

    .line 437
    invoke-static {v1, v7}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->detectCrossedWriteBoundary(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/RomProfile;)Z

    .line 438
    .line 439
    .line 440
    move-result v29

    .line 441
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->statusJsonRaw:Ljava/lang/String;

    .line 442
    .line 443
    if-eqz v0, :cond_1ed

    .line 444
    .line 445
    :try_start_1bc
    new-instance v12, Lorg/json/JSONObject;

    .line 446
    .line 447
    invoke-direct {v12, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    const-string v0, "pid"
    :try_end_1c3
    .catchall {:try_start_1bc .. :try_end_1c3} :catchall_1d3

    .line 451
    .line 452
    move-object/from16 v30, v13

    .line 453
    .line 454
    const/4 v13, 0x0

    .line 455
    :try_start_1c6
    invoke-virtual {v12, v0, v13}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 460
    .line 461
    .line 462
    move-result-object v0
    :try_end_1ce
    .catchall {:try_start_1c6 .. :try_end_1ce} :catchall_1d1

    .line 463
    :goto_1ce
    const/16 v18, 0x0

    .line 464
    .line 465
    goto :goto_1db

    .line 466
    :catchall_1d1
    move-exception v0

    .line 467
    goto :goto_1d6

    .line 468
    :catchall_1d3
    move-exception v0

    .line 469
    move-object/from16 v30, v13

    .line 470
    .line 471
    :goto_1d6
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    goto :goto_1ce

    .line 476
    :goto_1db
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 477
    .line 478
    .line 479
    move-result-object v12

    .line 480
    instance-of v13, v0, Lkotlin/Result$Failure;

    .line 481
    .line 482
    if-eqz v13, :cond_1e4

    .line 483
    .line 484
    move-object v0, v12

    .line 485
    :cond_1e4
    check-cast v0, Ljava/lang/Number;

    .line 486
    .line 487
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 488
    .line 489
    .line 490
    move-result v0

    .line 491
    move/from16 v47, v0

    .line 492
    .line 493
    goto :goto_1f1

    .line 494
    :cond_1ed
    move-object/from16 v30, v13

    .line 495
    .line 496
    const/16 v47, 0x0

    .line 497
    .line 498
    :goto_1f1
    instance-of v0, v8, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;

    .line 499
    .line 500
    if-eqz v0, :cond_20e

    .line 501
    .line 502
    move-object v0, v8

    .line 503
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;

    .line 504
    .line 505
    const-string v12, "engine.cancel.intent"

    .line 506
    .line 507
    invoke-interface {v6, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    move-result v12

    .line 511
    if-eqz v7, :cond_203

    .line 512
    .line 513
    iget-object v13, v7, Lcom/xuannguyen/cmtoppo/core/RomProfile;->hash:Ljava/lang/String;

    .line 514
    .line 515
    goto :goto_205

    .line 516
    :cond_203
    move-object/from16 v13, v17

    .line 517
    .line 518
    :goto_205
    invoke-static {v0, v12, v13, v14}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->isVerifiedExitedExecutionLease$app(Lcom/xuannguyen/cmtoppo/core/LeaseProof$UnlockedExited;ZLjava/lang/String;Ljava/lang/String;)Z

    .line 519
    .line 520
    .line 521
    move-result v0

    .line 522
    if-eqz v0, :cond_20e

    .line 523
    .line 524
    const/4 v12, 0x1

    .line 525
    :goto_20c
    const/4 v13, 0x1

    .line 526
    goto :goto_210

    .line 527
    :cond_20e
    const/4 v12, 0x0

    .line 528
    goto :goto_20c

    .line 529
    :goto_210
    invoke-static {v1, v14, v3, v11, v13}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateVivoUePreKSuccessReboot(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)Z

    .line 530
    .line 531
    .line 532
    move-result v35

    .line 533
    if-eqz v24, :cond_219

    .line 534
    .line 535
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->NONE:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 536
    .line 537
    goto :goto_262

    .line 538
    :cond_219
    if-eqz v28, :cond_21e

    .line 539
    .line 540
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->ENGINE_CANCELLED:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 541
    .line 542
    goto :goto_262

    .line 543
    :cond_21e
    if-nez v27, :cond_260

    .line 544
    .line 545
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 546
    .line 547
    if-ne v2, v0, :cond_225

    .line 548
    .line 549
    goto :goto_260

    .line 550
    :cond_225
    if-eqz v7, :cond_238

    .line 551
    .line 552
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 553
    .line 554
    .line 555
    move-result v0

    .line 556
    if-eqz v0, :cond_238

    .line 557
    .line 558
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 559
    .line 560
    .line 561
    move-result v0

    .line 562
    if-eqz v0, :cond_238

    .line 563
    .line 564
    if-eqz v35, :cond_238

    .line 565
    .line 566
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->VIVO_UE_PRE_KSUCCESS_REBOOT:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 567
    .line 568
    goto :goto_262

    .line 569
    :cond_238
    if-eqz v7, :cond_246

    .line 570
    .line 571
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->isVivo()Z

    .line 572
    .line 573
    .line 574
    move-result v0

    .line 575
    if-eqz v0, :cond_24b

    .line 576
    .line 577
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getOemEngine()Z

    .line 578
    .line 579
    .line 580
    move-result v0

    .line 581
    if-eqz v0, :cond_24b

    .line 582
    .line 583
    :cond_246
    if-eqz v32, :cond_24b

    .line 584
    .line 585
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->VIVO_UE_OVERHEAT_ABORT:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 586
    .line 587
    goto :goto_262

    .line 588
    :cond_24b
    if-eqz v7, :cond_253

    .line 589
    .line 590
    invoke-virtual {v7}, Lcom/xuannguyen/cmtoppo/core/RomProfile;->getVivoSm31Stage2()Z

    .line 591
    .line 592
    .line 593
    move-result v0

    .line 594
    if-eqz v0, :cond_258

    .line 595
    .line 596
    :cond_253
    if-eqz v31, :cond_258

    .line 597
    .line 598
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->SM31_CLEAN_ROLLBACK:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 599
    .line 600
    goto :goto_262

    .line 601
    :cond_258
    if-eqz v34, :cond_25d

    .line 602
    .line 603
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->VIVO_IN_PLACE_REBOOT:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 604
    .line 605
    goto :goto_262

    .line 606
    :cond_25d
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->NONE:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 607
    .line 608
    goto :goto_262

    .line 609
    :cond_260
    :goto_260
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->NONE:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 610
    .line 611
    :goto_262
    sget-object v13, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->TIER1_PREWRITE_MARKERS:Ljava/util/Set;

    .line 612
    .line 613
    check-cast v13, Ljava/lang/Iterable;

    .line 614
    .line 615
    move-object/from16 v36, v7

    .line 616
    .line 617
    instance-of v7, v13, Ljava/util/Collection;

    .line 618
    .line 619
    move/from16 v37, v7

    .line 620
    .line 621
    const-string v7, "operation."

    .line 622
    .line 623
    if-eqz v37, :cond_27d

    .line 624
    .line 625
    move-object/from16 v37, v13

    .line 626
    .line 627
    check-cast v37, Ljava/util/Collection;

    .line 628
    .line 629
    invoke-interface/range {v37 .. v37}, Ljava/util/Collection;->isEmpty()Z

    .line 630
    .line 631
    .line 632
    move-result v37

    .line 633
    if-eqz v37, :cond_27d

    .line 634
    .line 635
    :cond_27a
    move-object/from16 v38, v8

    .line 636
    .line 637
    goto :goto_29b

    .line 638
    :cond_27d
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 639
    .line 640
    .line 641
    move-result-object v13

    .line 642
    :goto_281
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 643
    .line 644
    .line 645
    move-result v37

    .line 646
    if-eqz v37, :cond_27a

    .line 647
    .line 648
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v37

    .line 652
    move-object/from16 v38, v8

    .line 653
    .line 654
    move-object/from16 v8, v37

    .line 655
    .line 656
    check-cast v8, Ljava/lang/String;

    .line 657
    .line 658
    invoke-virtual {v1, v8}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 659
    .line 660
    .line 661
    move-result v8

    .line 662
    if-eqz v8, :cond_298

    .line 663
    .line 664
    goto :goto_2c8

    .line 665
    :cond_298
    move-object/from16 v8, v38

    .line 666
    .line 667
    goto :goto_281

    .line 668
    :goto_29b
    invoke-interface {v6}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 669
    .line 670
    .line 671
    move-result-object v8

    .line 672
    check-cast v8, Ljava/lang/Iterable;

    .line 673
    .line 674
    instance-of v13, v8, Ljava/util/Collection;

    .line 675
    .line 676
    if-eqz v13, :cond_2af

    .line 677
    .line 678
    move-object v13, v8

    .line 679
    check-cast v13, Ljava/util/Collection;

    .line 680
    .line 681
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 682
    .line 683
    .line 684
    move-result v13

    .line 685
    if-eqz v13, :cond_2af

    .line 686
    .line 687
    goto :goto_2ce

    .line 688
    :cond_2af
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 689
    .line 690
    .line 691
    move-result-object v8

    .line 692
    :goto_2b3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 693
    .line 694
    .line 695
    move-result v13

    .line 696
    if-eqz v13, :cond_2ce

    .line 697
    .line 698
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 699
    .line 700
    .line 701
    move-result-object v13

    .line 702
    check-cast v13, Ljava/lang/String;

    .line 703
    .line 704
    move-object/from16 v37, v8

    .line 705
    .line 706
    const/4 v8, 0x0

    .line 707
    invoke-static {v13, v7, v8}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 708
    .line 709
    .line 710
    move-result v13

    .line 711
    if-eqz v13, :cond_2cb

    .line 712
    .line 713
    :goto_2c8
    const/16 v37, 0x1

    .line 714
    .line 715
    goto :goto_2d0

    .line 716
    :cond_2cb
    move-object/from16 v8, v37

    .line 717
    .line 718
    goto :goto_2b3

    .line 719
    :cond_2ce
    :goto_2ce
    const/16 v37, 0x0

    .line 720
    .line 721
    :goto_2d0
    const-string v8, "ota.prepare.requested"

    .line 722
    .line 723
    invoke-interface {v6, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 724
    .line 725
    .line 726
    move-result v13

    .line 727
    move-object/from16 v39, v8

    .line 728
    .line 729
    const-string v8, "prepare.apk.sha"

    .line 730
    .line 731
    move-object/from16 v45, v11

    .line 732
    .line 733
    const-string v11, "prepare.apk"

    .line 734
    .line 735
    move/from16 v41, v12

    .line 736
    .line 737
    const-string v12, "users.before.json"

    .line 738
    .line 739
    move/from16 v43, v13

    .line 740
    .line 741
    const-string v13, "ota.prepare.ok"

    .line 742
    .line 743
    move-object/from16 v44, v14

    .line 744
    .line 745
    const-string v14, "users.prepared.json"

    .line 746
    .line 747
    if-nez v43, :cond_30e

    .line 748
    .line 749
    invoke-interface {v6, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 750
    .line 751
    .line 752
    move-result v43

    .line 753
    if-nez v43, :cond_30e

    .line 754
    .line 755
    invoke-interface {v6, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 756
    .line 757
    .line 758
    move-result v43

    .line 759
    if-nez v43, :cond_30e

    .line 760
    .line 761
    invoke-interface {v6, v14}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 762
    .line 763
    .line 764
    move-result v43

    .line 765
    if-nez v43, :cond_30e

    .line 766
    .line 767
    invoke-interface {v6, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 768
    .line 769
    .line 770
    move-result v43

    .line 771
    if-nez v43, :cond_30e

    .line 772
    .line 773
    invoke-interface {v6, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 774
    .line 775
    .line 776
    move-result v43

    .line 777
    if-eqz v43, :cond_30b

    .line 778
    .line 779
    goto :goto_30e

    .line 780
    :cond_30b
    const/16 v43, 0x0

    .line 781
    .line 782
    goto :goto_310

    .line 783
    :cond_30e
    :goto_30e
    const/16 v43, 0x1

    .line 784
    .line 785
    :goto_310
    if-nez v37, :cond_31a

    .line 786
    .line 787
    if-eqz v43, :cond_315

    .line 788
    .line 789
    goto :goto_31a

    .line 790
    :cond_315
    const/16 v43, 0x0

    .line 791
    .line 792
    :goto_317
    move-object/from16 v46, v8

    .line 793
    .line 794
    goto :goto_31d

    .line 795
    :cond_31a
    :goto_31a
    const/16 v43, 0x1

    .line 796
    .line 797
    goto :goto_317

    .line 798
    :goto_31d
    iget-object v8, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sourceSlot:Ljava/lang/String;

    .line 799
    .line 800
    move-object/from16 v48, v11

    .line 801
    .line 802
    if-eqz v8, :cond_32d

    .line 803
    .line 804
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 805
    .line 806
    invoke-virtual {v8, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 807
    .line 808
    .line 809
    move-result-object v8

    .line 810
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 811
    .line 812
    .line 813
    goto :goto_32f

    .line 814
    :cond_32d
    move-object/from16 v8, v17

    .line 815
    .line 816
    :goto_32f
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 817
    .line 818
    invoke-virtual {v3, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v11

    .line 822
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 823
    .line 824
    .line 825
    move-object/from16 v49, v3

    .line 826
    .line 827
    const-string v3, "a"

    .line 828
    .line 829
    move-object/from16 v50, v12

    .line 830
    .line 831
    const-string v12, "b"

    .line 832
    .line 833
    filled-new-array {v3, v12}, [Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v51

    .line 837
    invoke-static/range {v51 .. v51}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 838
    .line 839
    .line 840
    move-result-object v51

    .line 841
    move-object/from16 v52, v13

    .line 842
    .line 843
    move-object/from16 v13, v51

    .line 844
    .line 845
    check-cast v13, Ljava/lang/Iterable;

    .line 846
    .line 847
    invoke-static {v13, v8}, Lkotlin/collections/CollectionsKt;->contains(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 848
    .line 849
    .line 850
    move-result v13

    .line 851
    if-eqz v13, :cond_36b

    .line 852
    .line 853
    filled-new-array {v3, v12}, [Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v13

    .line 857
    invoke-static {v13}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 858
    .line 859
    .line 860
    move-result-object v13

    .line 861
    invoke-interface {v13, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 862
    .line 863
    .line 864
    move-result v13

    .line 865
    if-eqz v13, :cond_36b

    .line 866
    .line 867
    invoke-virtual {v11, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 868
    .line 869
    .line 870
    move-result v13

    .line 871
    if-eqz v13, :cond_369

    .line 872
    .line 873
    goto :goto_36b

    .line 874
    :cond_369
    const/4 v13, 0x0

    .line 875
    goto :goto_36c

    .line 876
    :cond_36b
    :goto_36b
    const/4 v13, 0x1

    .line 877
    :goto_36c
    filled-new-array {v3, v12}, [Ljava/lang/String;

    .line 878
    .line 879
    .line 880
    move-result-object v51

    .line 881
    invoke-static/range {v51 .. v51}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 882
    .line 883
    .line 884
    move-result-object v51

    .line 885
    move/from16 v53, v13

    .line 886
    .line 887
    move-object/from16 v13, v51

    .line 888
    .line 889
    check-cast v13, Ljava/lang/Iterable;

    .line 890
    .line 891
    invoke-static {v13, v8}, Lkotlin/collections/CollectionsKt;->contains(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 892
    .line 893
    .line 894
    move-result v13

    .line 895
    if-eqz v13, :cond_397

    .line 896
    .line 897
    filled-new-array {v3, v12}, [Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v3

    .line 901
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 902
    .line 903
    .line 904
    move-result-object v3

    .line 905
    invoke-interface {v3, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 906
    .line 907
    .line 908
    move-result v3

    .line 909
    if-eqz v3, :cond_397

    .line 910
    .line 911
    invoke-virtual {v11, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 912
    .line 913
    .line 914
    move-result v3

    .line 915
    if-nez v3, :cond_397

    .line 916
    .line 917
    const/16 v51, 0x1

    .line 918
    .line 919
    goto :goto_399

    .line 920
    :cond_397
    const/16 v51, 0x0

    .line 921
    .line 922
    :goto_399
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateOemPreUpdateAbort(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 923
    .line 924
    .line 925
    move-result v3

    .line 926
    if-eqz v3, :cond_3a3

    .line 927
    .line 928
    if-nez v51, :cond_3a3

    .line 929
    .line 930
    const/4 v12, 0x1

    .line 931
    goto :goto_3a4

    .line 932
    :cond_3a3
    const/4 v12, 0x0

    .line 933
    :goto_3a4
    if-nez v24, :cond_3c4

    .line 934
    .line 935
    if-nez v40, :cond_3c4

    .line 936
    .line 937
    if-nez v29, :cond_3c4

    .line 938
    .line 939
    if-eqz v37, :cond_3c4

    .line 940
    .line 941
    if-nez v27, :cond_3c4

    .line 942
    .line 943
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 944
    .line 945
    if-eq v2, v3, :cond_3c4

    .line 946
    .line 947
    if-eqz v53, :cond_3c4

    .line 948
    .line 949
    if-nez v41, :cond_3c2

    .line 950
    .line 951
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 952
    .line 953
    invoke-static {v9, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 954
    .line 955
    .line 956
    move-result v3

    .line 957
    if-nez v3, :cond_3c2

    .line 958
    .line 959
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 960
    .line 961
    if-ne v2, v3, :cond_3c4

    .line 962
    .line 963
    :cond_3c2
    const/4 v3, 0x1

    .line 964
    goto :goto_3c5

    .line 965
    :cond_3c4
    const/4 v3, 0x0

    .line 966
    :goto_3c5
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->NONE:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 967
    .line 968
    const-string v11, "preflight.ok"

    .line 969
    .line 970
    const-string v13, "worker.requested"

    .line 971
    .line 972
    if-eq v0, v8, :cond_3d0

    .line 973
    .line 974
    :goto_3cd
    move-object/from16 v54, v0

    .line 975
    .line 976
    goto :goto_3eb

    .line 977
    :cond_3d0
    if-eqz v3, :cond_3e9

    .line 978
    .line 979
    invoke-interface {v6, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 980
    .line 981
    .line 982
    move-result v0

    .line 983
    if-nez v0, :cond_3e6

    .line 984
    .line 985
    const-string v0, "operation.prepare"

    .line 986
    .line 987
    invoke-interface {v6, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 988
    .line 989
    .line 990
    move-result v0

    .line 991
    if-nez v0, :cond_3e6

    .line 992
    .line 993
    invoke-interface {v6, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 994
    .line 995
    .line 996
    move-result v0

    .line 997
    if-eqz v0, :cond_3e9

    .line 998
    .line 999
    :cond_3e6
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->PRE_WRITE_INTERRUPTED:Lcom/xuannguyen/cmtoppo/core/CleanRecovery;

    .line 1000
    .line 1001
    goto :goto_3cd

    .line 1002
    :cond_3e9
    move-object/from16 v54, v8

    .line 1003
    .line 1004
    :goto_3eb
    if-eqz v29, :cond_3f6

    .line 1005
    .line 1006
    invoke-virtual/range {v54 .. v54}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isActive()Z

    .line 1007
    .line 1008
    .line 1009
    move-result v0

    .line 1010
    if-nez v0, :cond_3f6

    .line 1011
    .line 1012
    move-object v3, v13

    .line 1013
    const/4 v13, 0x1

    .line 1014
    goto :goto_3f8

    .line 1015
    :cond_3f6
    move-object v3, v13

    .line 1016
    const/4 v13, 0x0

    .line 1017
    :goto_3f8
    if-nez v24, :cond_41f

    .line 1018
    .line 1019
    if-nez v40, :cond_41f

    .line 1020
    .line 1021
    if-nez v13, :cond_41f

    .line 1022
    .line 1023
    if-eqz v43, :cond_41f

    .line 1024
    .line 1025
    if-nez v27, :cond_41f

    .line 1026
    .line 1027
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1028
    .line 1029
    if-eq v2, v0, :cond_41f

    .line 1030
    .line 1031
    if-eqz v53, :cond_41f

    .line 1032
    .line 1033
    if-nez v41, :cond_41c

    .line 1034
    .line 1035
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1036
    .line 1037
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1038
    .line 1039
    .line 1040
    move-result v0

    .line 1041
    if-nez v0, :cond_41c

    .line 1042
    .line 1043
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1044
    .line 1045
    if-eq v2, v0, :cond_41c

    .line 1046
    .line 1047
    invoke-virtual/range {v54 .. v54}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isRetryableAbortOrReboot()Z

    .line 1048
    .line 1049
    .line 1050
    move-result v0

    .line 1051
    if-eqz v0, :cond_41f

    .line 1052
    .line 1053
    :cond_41c
    const/16 v43, 0x1

    .line 1054
    .line 1055
    goto :goto_421

    .line 1056
    :cond_41f
    const/16 v43, 0x0

    .line 1057
    .line 1058
    :goto_421
    const-string v8, "Check failed."

    .line 1059
    .line 1060
    move-object/from16 v53, v3

    .line 1061
    .line 1062
    const-string v3, "engine.trust.failed"

    .line 1063
    .line 1064
    if-eqz v27, :cond_434

    .line 1065
    .line 1066
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1067
    .line 1068
    :goto_42b
    move-object/from16 v55, v2

    .line 1069
    .line 1070
    move-object v7, v5

    .line 1071
    move-object/from16 v19, v9

    .line 1072
    .line 1073
    const/4 v10, 0x0

    .line 1074
    move-object v2, v0

    .line 1075
    goto/16 :goto_5bd

    .line 1076
    .line 1077
    :cond_434
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1078
    .line 1079
    if-ne v2, v0, :cond_439

    .line 1080
    .line 1081
    :goto_438
    goto :goto_42b

    .line 1082
    :cond_439
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_OTHER_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1083
    .line 1084
    if-ne v2, v0, :cond_43e

    .line 1085
    .line 1086
    goto :goto_438

    .line 1087
    :cond_43e
    invoke-virtual/range {v54 .. v54}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isRetryableAbortOrReboot()Z

    .line 1088
    .line 1089
    .line 1090
    move-result v0

    .line 1091
    if-eqz v0, :cond_44c

    .line 1092
    .line 1093
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1094
    .line 1095
    if-ne v2, v0, :cond_449

    .line 1096
    .line 1097
    goto :goto_438

    .line 1098
    :cond_449
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->NOT_STARTED:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1099
    .line 1100
    goto :goto_42b

    .line 1101
    :cond_44c
    if-eqz v43, :cond_451

    .line 1102
    .line 1103
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1104
    .line 1105
    goto :goto_42b

    .line 1106
    :cond_451
    if-eqz v41, :cond_456

    .line 1107
    .line 1108
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->IDLE:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1109
    .line 1110
    goto :goto_42b

    .line 1111
    :cond_456
    iget-boolean v0, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->bridgeRetained:Z

    .line 1112
    .line 1113
    if-eqz v0, :cond_45b

    .line 1114
    .line 1115
    goto :goto_45f

    .line 1116
    :cond_45b
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1117
    .line 1118
    if-eq v2, v0, :cond_467

    .line 1119
    .line 1120
    :goto_45f
    move-object/from16 v55, v2

    .line 1121
    .line 1122
    move-object v7, v5

    .line 1123
    move-object/from16 v19, v9

    .line 1124
    .line 1125
    const/4 v10, 0x0

    .line 1126
    goto/16 :goto_5bd

    .line 1127
    .line 1128
    :cond_467
    iget-object v0, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->dormantSecondaryTrial:Lorg/json/JSONObject;

    .line 1129
    .line 1130
    :try_start_469
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateVivoSm31CleanRollback(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 1131
    .line 1132
    .line 1133
    move-result v55

    .line 1134
    if-nez v55, :cond_475

    .line 1135
    .line 1136
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateVivoUeOverheatAbort(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;)Z

    .line 1137
    .line 1138
    .line 1139
    move-result v55
    :try_end_473
    .catchall {:try_start_469 .. :try_end_473} :catchall_5a4

    .line 1140
    if-eqz v55, :cond_47c

    .line 1141
    .line 1142
    :cond_475
    move-object/from16 v55, v2

    .line 1143
    .line 1144
    move-object/from16 v19, v9

    .line 1145
    .line 1146
    const/4 v10, 0x0

    .line 1147
    goto/16 :goto_5ab

    .line 1148
    .line 1149
    :cond_47c
    move-object/from16 v55, v2

    .line 1150
    .line 1151
    iget-boolean v2, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z

    .line 1152
    .line 1153
    if-eqz v5, :cond_4a5

    .line 1154
    .line 1155
    move/from16 v56, v2

    .line 1156
    .line 1157
    move-object/from16 v19, v9

    .line 1158
    .line 1159
    const/4 v2, 0x1

    .line 1160
    :try_start_487
    new-array v9, v2, [C

    .line 1161
    .line 1162
    const/16 v18, 0x0

    .line 1163
    .line 1164
    aput-char v22, v9, v18

    .line 1165
    .line 1166
    invoke-static {v5, v9}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 1167
    .line 1168
    .line 1169
    move-result-object v9
    :try_end_491
    .catchall {:try_start_487 .. :try_end_491} :catchall_4a1

    .line 1170
    if-eqz v9, :cond_49e

    .line 1171
    .line 1172
    move/from16 v2, v22

    .line 1173
    .line 1174
    :try_start_495
    invoke-static {v9, v2}, Lkotlin/text/StringsKt;->substringAfterLast$default(Ljava/lang/String;C)Ljava/lang/String;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v9

    .line 1178
    goto :goto_4ac

    .line 1179
    :catchall_49a
    move-exception v0

    .line 1180
    :goto_49b
    const/4 v10, 0x0

    .line 1181
    goto/16 :goto_5ae

    .line 1182
    .line 1183
    :cond_49e
    :goto_49e
    move/from16 v2, v22

    .line 1184
    .line 1185
    goto :goto_4aa

    .line 1186
    :catchall_4a1
    move-exception v0

    .line 1187
    move/from16 v2, v22

    .line 1188
    .line 1189
    goto :goto_49b

    .line 1190
    :cond_4a5
    move/from16 v56, v2

    .line 1191
    .line 1192
    move-object/from16 v19, v9

    .line 1193
    .line 1194
    goto :goto_49e

    .line 1195
    :goto_4aa
    move-object/from16 v9, v17

    .line 1196
    .line 1197
    :goto_4ac
    if-nez v9, :cond_4b0

    .line 1198
    .line 1199
    move-object/from16 v9, v21

    .line 1200
    .line 1201
    :cond_4b0
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->VIVO_STARTED_STEPS:Ljava/util/Set;

    .line 1202
    .line 1203
    invoke-interface {v2, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1204
    .line 1205
    .line 1206
    move-result v2

    .line 1207
    if-nez v2, :cond_4c1

    .line 1208
    .line 1209
    if-eqz v56, :cond_4bf

    .line 1210
    .line 1211
    iget-boolean v2, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isVivoContract:Z

    .line 1212
    .line 1213
    if-nez v2, :cond_4bf

    .line 1214
    .line 1215
    goto :goto_4c1

    .line 1216
    :cond_4bf
    const/4 v9, 0x0

    .line 1217
    goto :goto_4c2

    .line 1218
    :cond_4c1
    :goto_4c1
    const/4 v9, 0x1

    .line 1219
    :goto_4c2
    const-string v57, "run.admission.requested"

    .line 1220
    .line 1221
    const-string v58, "worker.requested"

    .line 1222
    .line 1223
    const-string v59, "preflight.ok"

    .line 1224
    .line 1225
    const-string v60, "quarantine.requested"

    .line 1226
    .line 1227
    const-string v61, "quarantine.ok"

    .line 1228
    .line 1229
    const-string v62, "begin.requested"

    .line 1230
    .line 1231
    const-string v63, "allocate.requested"

    .line 1232
    .line 1233
    const-string v64, "cow.allocate.requested"

    .line 1234
    .line 1235
    const-string v65, "allocated.ok"

    .line 1236
    .line 1237
    const-string v66, "prepared.ok"

    .line 1238
    .line 1239
    const-string v67, "write.started"

    .line 1240
    .line 1241
    const-string v68, "verified.ok"

    .line 1242
    .line 1243
    const-string v69, "art.prepare.requested"

    .line 1244
    .line 1245
    const-string v70, "finalize.requested"

    .line 1246
    .line 1247
    const-string v71, "finalized.ok"

    .line 1248
    .line 1249
    const-string v72, "activate.requested"

    .line 1250
    .line 1251
    const-string v73, "activated.ok"

    .line 1252
    .line 1253
    const-string v74, "done"

    .line 1254
    .line 1255
    const-string v75, "executor.request"

    .line 1256
    .line 1257
    const-string v76, "executor.state"

    .line 1258
    .line 1259
    const-string v77, "snapshot.cleanup.requested"

    .line 1260
    .line 1261
    const-string v78, "snapshot.cleanup.plan"

    .line 1262
    .line 1263
    const-string v79, "resize.ok"

    .line 1264
    .line 1265
    const-string v80, "rescue.installed"

    .line 1266
    .line 1267
    const-string v81, "identity.admitted"

    .line 1268
    .line 1269
    const-string v82, "keep-canary.requested"

    .line 1270
    .line 1271
    const-string v83, "keep-canary.json"

    .line 1272
    .line 1273
    const-string v84, "keep-canary.bin"

    .line 1274
    .line 1275
    const-string v85, "x9u.started"

    .line 1276
    .line 1277
    const-string v86, "x9u.super_sync.started"

    .line 1278
    .line 1279
    const-string v87, "sim-done.pending"

    .line 1280
    .line 1281
    const-string v88, "capacity.started"

    .line 1282
    .line 1283
    const-string v89, "x10-guard.started"

    .line 1284
    .line 1285
    const-string v90, "vivo.stock.cert"

    .line 1286
    .line 1287
    filled-new-array/range {v57 .. v90}, [Ljava/lang/String;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v2

    .line 1291
    invoke-static {v2}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v2

    .line 1295
    if-eqz v56, :cond_519

    .line 1296
    .line 1297
    filled-new-array {v10, v3}, [Ljava/lang/String;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v10

    .line 1301
    invoke-static {v10}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v10

    .line 1305
    goto :goto_51b

    .line 1306
    :cond_519
    move-object/from16 v10, v20

    .line 1307
    .line 1308
    :goto_51b
    invoke-static {v2, v10}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 1309
    .line 1310
    .line 1311
    move-result-object v2

    .line 1312
    if-eqz v9, :cond_526

    .line 1313
    .line 1314
    invoke-static/range {v23 .. v23}, Lkotlin/UnsignedKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v9

    .line 1318
    goto :goto_528

    .line 1319
    :cond_526
    move-object/from16 v9, v20

    .line 1320
    .line 1321
    :goto_528
    invoke-static {v2, v9}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v2

    .line 1325
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1326
    .line 1327
    .line 1328
    move-result v9

    .line 1329
    if-eqz v9, :cond_533

    .line 1330
    .line 1331
    goto :goto_555

    .line 1332
    :cond_533
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1333
    .line 1334
    .line 1335
    move-result v9

    .line 1336
    const/4 v10, 0x0

    .line 1337
    :goto_538
    if-ge v10, v9, :cond_555

    .line 1338
    .line 1339
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v23

    .line 1343
    add-int/lit8 v10, v10, 0x1

    .line 1344
    .line 1345
    move-object/from16 v56, v2

    .line 1346
    .line 1347
    move-object/from16 v2, v23

    .line 1348
    .line 1349
    check-cast v2, Ljava/lang/String;

    .line 1350
    .line 1351
    invoke-virtual {v1, v2}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 1352
    .line 1353
    .line 1354
    move-result v2

    .line 1355
    if-nez v2, :cond_54f

    .line 1356
    .line 1357
    move-object/from16 v2, v56

    .line 1358
    .line 1359
    goto :goto_538

    .line 1360
    :cond_54f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1361
    .line 1362
    invoke-direct {v0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1363
    .line 1364
    .line 1365
    throw v0

    .line 1366
    :cond_555
    :goto_555
    invoke-interface {v6}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v2

    .line 1370
    check-cast v2, Ljava/lang/Iterable;

    .line 1371
    .line 1372
    instance-of v9, v2, Ljava/util/Collection;

    .line 1373
    .line 1374
    if-eqz v9, :cond_56a

    .line 1375
    .line 1376
    move-object v9, v2

    .line 1377
    check-cast v9, Ljava/util/Collection;

    .line 1378
    .line 1379
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 1380
    .line 1381
    .line 1382
    move-result v9

    .line 1383
    if-eqz v9, :cond_56a

    .line 1384
    .line 1385
    :cond_568
    const/4 v10, 0x0

    .line 1386
    goto :goto_58a

    .line 1387
    :cond_56a
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v2

    .line 1391
    :goto_56e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1392
    .line 1393
    .line 1394
    move-result v9

    .line 1395
    if-eqz v9, :cond_568

    .line 1396
    .line 1397
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1398
    .line 1399
    .line 1400
    move-result-object v9

    .line 1401
    check-cast v9, Ljava/lang/String;
    :try_end_57a
    .catchall {:try_start_495 .. :try_end_57a} :catchall_49a

    .line 1402
    .line 1403
    const/4 v10, 0x0

    .line 1404
    :try_start_57b
    invoke-static {v9, v7, v10}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1405
    .line 1406
    .line 1407
    move-result v9

    .line 1408
    if-nez v9, :cond_582

    .line 1409
    .line 1410
    goto :goto_56e

    .line 1411
    :cond_582
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1412
    .line 1413
    invoke-direct {v0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1414
    .line 1415
    .line 1416
    throw v0

    .line 1417
    :catchall_588
    move-exception v0

    .line 1418
    goto :goto_5ae

    .line 1419
    :goto_58a
    const-string v2, "identity.wire"

    .line 1420
    .line 1421
    invoke-interface {v6, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1422
    .line 1423
    .line 1424
    move-result v2

    .line 1425
    if-nez v2, :cond_59a

    .line 1426
    .line 1427
    const-string v2, "identity.sig"

    .line 1428
    .line 1429
    invoke-interface {v6, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1430
    .line 1431
    .line 1432
    move-result v2

    .line 1433
    if-eqz v2, :cond_5a1

    .line 1434
    .line 1435
    :cond_59a
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 1436
    .line 1437
    const/16 v7, 0xc

    .line 1438
    .line 1439
    invoke-static {v2, v4, v0, v7}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->requireObserverRefreshReady$default(Lcom/xuannguyen/cmtoppo/core/SimUpgrade;Ljava/io/File;Lorg/json/JSONObject;I)V

    .line 1440
    .line 1441
    .line 1442
    :cond_5a1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->NOT_STARTED:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1443
    .line 1444
    goto :goto_5b2

    .line 1445
    :catchall_5a4
    move-exception v0

    .line 1446
    move-object/from16 v55, v2

    .line 1447
    .line 1448
    move-object/from16 v19, v9

    .line 1449
    .line 1450
    goto/16 :goto_49b

    .line 1451
    .line 1452
    :goto_5ab
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->NOT_STARTED:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;
    :try_end_5ad
    .catchall {:try_start_57b .. :try_end_5ad} :catchall_588

    .line 1453
    .line 1454
    goto :goto_5bb

    .line 1455
    :goto_5ae
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v0

    .line 1459
    :goto_5b2
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1460
    .line 1461
    instance-of v7, v0, Lkotlin/Result$Failure;

    .line 1462
    .line 1463
    if-eqz v7, :cond_5b9

    .line 1464
    .line 1465
    move-object v0, v2

    .line 1466
    :cond_5b9
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1467
    .line 1468
    :goto_5bb
    move-object v2, v0

    .line 1469
    move-object v7, v5

    .line 1470
    :goto_5bd
    iget-object v5, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->currentSlot:Ljava/lang/String;

    .line 1471
    .line 1472
    move-object/from16 v94, v6

    .line 1473
    .line 1474
    if-nez v45, :cond_5fb

    .line 1475
    .line 1476
    move-object/from16 v6, v19

    .line 1477
    .line 1478
    move-object/from16 v95, v6

    .line 1479
    .line 1480
    :goto_5c7
    move-object/from16 v102, v3

    .line 1481
    .line 1482
    move-object/from16 v92, v4

    .line 1483
    .line 1484
    move-object/from16 v93, v7

    .line 1485
    .line 1486
    move-object/from16 v96, v8

    .line 1487
    .line 1488
    move/from16 v18, v10

    .line 1489
    .line 1490
    move-object/from16 v103, v11

    .line 1491
    .line 1492
    move-object/from16 v104, v14

    .line 1493
    .line 1494
    move/from16 v7, v28

    .line 1495
    .line 1496
    move-object/from16 v105, v30

    .line 1497
    .line 1498
    move/from16 v8, v31

    .line 1499
    .line 1500
    move/from16 v9, v32

    .line 1501
    .line 1502
    move/from16 v11, v34

    .line 1503
    .line 1504
    move/from16 v10, v35

    .line 1505
    .line 1506
    move-object/from16 v22, v38

    .line 1507
    .line 1508
    move-object/from16 v101, v39

    .line 1509
    .line 1510
    move/from16 v14, v41

    .line 1511
    .line 1512
    move-object/from16 v4, v44

    .line 1513
    .line 1514
    move-object/from16 v97, v46

    .line 1515
    .line 1516
    move-object/from16 v98, v48

    .line 1517
    .line 1518
    move-object/from16 v15, v49

    .line 1519
    .line 1520
    move-object/from16 v99, v50

    .line 1521
    .line 1522
    move-object/from16 v100, v52

    .line 1523
    .line 1524
    move-object/from16 v106, v53

    .line 1525
    .line 1526
    move-object/from16 v91, v55

    .line 1527
    .line 1528
    move-object v3, v2

    .line 1529
    move-object/from16 v2, v36

    .line 1530
    .line 1531
    goto :goto_600

    .line 1532
    :cond_5fb
    move-object/from16 v95, v19

    .line 1533
    .line 1534
    move-object/from16 v6, v45

    .line 1535
    .line 1536
    goto :goto_5c7

    .line 1537
    :goto_600
    invoke-static/range {v1 .. v14}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->computeEngineResume(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZZZZZZZZ)Lcom/xuannguyen/cmtoppo/core/EngineResume;

    .line 1538
    .line 1539
    .line 1540
    move-result-object v5

    .line 1541
    move/from16 v31, v8

    .line 1542
    .line 1543
    move/from16 v32, v9

    .line 1544
    .line 1545
    move/from16 v34, v11

    .line 1546
    .line 1547
    if-eqz v2, :cond_615

    .line 1548
    .line 1549
    invoke-static {v1, v2, v5, v15}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateCanCancelEngine(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/RomProfile;Lcom/xuannguyen/cmtoppo/core/EngineResume;Ljava/lang/String;)Z

    .line 1550
    .line 1551
    .line 1552
    move-result v0

    .line 1553
    if-eqz v0, :cond_615

    .line 1554
    .line 1555
    const/16 v30, 0x1

    .line 1556
    .line 1557
    goto :goto_617

    .line 1558
    :cond_615
    move/from16 v30, v18

    .line 1559
    .line 1560
    :goto_617
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_UPDATE_STARTED_MARKERS:Ljava/util/List;

    .line 1561
    .line 1562
    if-eqz v0, :cond_624

    .line 1563
    .line 1564
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 1565
    .line 1566
    .line 1567
    move-result v6

    .line 1568
    if-eqz v6, :cond_624

    .line 1569
    .line 1570
    :cond_621
    move-object/from16 v6, v93

    .line 1571
    .line 1572
    goto :goto_63e

    .line 1573
    :cond_624
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1574
    .line 1575
    .line 1576
    move-result-object v0

    .line 1577
    :cond_628
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1578
    .line 1579
    .line 1580
    move-result v6

    .line 1581
    if-eqz v6, :cond_621

    .line 1582
    .line 1583
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1584
    .line 1585
    .line 1586
    move-result-object v6

    .line 1587
    check-cast v6, Ljava/lang/String;

    .line 1588
    .line 1589
    invoke-virtual {v1, v6}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->has(Ljava/lang/String;)Z

    .line 1590
    .line 1591
    .line 1592
    move-result v6

    .line 1593
    if-eqz v6, :cond_628

    .line 1594
    .line 1595
    const/4 v6, 0x1

    .line 1596
    :goto_63b
    move-object/from16 v15, p1

    .line 1597
    .line 1598
    goto :goto_660

    .line 1599
    :goto_63e
    if-eqz v6, :cond_652

    .line 1600
    .line 1601
    const/4 v9, 0x1

    .line 1602
    new-array v0, v9, [C

    .line 1603
    .line 1604
    const/16 v8, 0xa

    .line 1605
    .line 1606
    aput-char v8, v0, v18

    .line 1607
    .line 1608
    invoke-static {v6, v0}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v0

    .line 1612
    if-eqz v0, :cond_652

    .line 1613
    .line 1614
    invoke-static {v0, v8}, Lkotlin/text/StringsKt;->substringAfterLast$default(Ljava/lang/String;C)Ljava/lang/String;

    .line 1615
    .line 1616
    .line 1617
    move-result-object v0

    .line 1618
    goto :goto_654

    .line 1619
    :cond_652
    move-object/from16 v0, v17

    .line 1620
    .line 1621
    :goto_654
    if-nez v0, :cond_658

    .line 1622
    .line 1623
    move-object/from16 v0, v21

    .line 1624
    .line 1625
    :cond_658
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_UPDATE_STARTED_STEPS:Ljava/util/Set;

    .line 1626
    .line 1627
    invoke-interface {v6, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1628
    .line 1629
    .line 1630
    move-result v0

    .line 1631
    move v6, v0

    .line 1632
    goto :goto_63b

    .line 1633
    :goto_660
    iget-boolean v0, v15, Lcom/xuannguyen/cmtoppo/core/LedgerQuery;->allowLauncherRecovery:Z

    .line 1634
    .line 1635
    move-object/from16 v8, v92

    .line 1636
    .line 1637
    invoke-static {v8, v1, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->evaluateIncompleteLauncherPrepare(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Z)Z

    .line 1638
    .line 1639
    .line 1640
    move-result v9

    .line 1641
    if-eqz v9, :cond_675

    .line 1642
    .line 1643
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/PrepProgress;->KEEP_LAUNCHER_INTENT_INTERRUPTED:Lcom/xuannguyen/cmtoppo/core/PrepProgress;

    .line 1644
    .line 1645
    move-object/from16 v44, v4

    .line 1646
    .line 1647
    move-object/from16 v10, v94

    .line 1648
    .line 1649
    move-object/from16 v11, v104

    .line 1650
    .line 1651
    :goto_672
    move-object v4, v0

    .line 1652
    goto/16 :goto_73c

    .line 1653
    .line 1654
    :cond_675
    move-object/from16 v10, v94

    .line 1655
    .line 1656
    move-object/from16 v11, v99

    .line 1657
    .line 1658
    invoke-interface {v10, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1659
    .line 1660
    .line 1661
    move-result v0

    .line 1662
    if-nez v0, :cond_734

    .line 1663
    .line 1664
    move-object/from16 v11, v104

    .line 1665
    .line 1666
    invoke-interface {v10, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1667
    .line 1668
    .line 1669
    move-result v0

    .line 1670
    move-object/from16 v44, v4

    .line 1671
    .line 1672
    if-nez v0, :cond_738

    .line 1673
    .line 1674
    move-object/from16 v4, v101

    .line 1675
    .line 1676
    invoke-interface {v10, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1677
    .line 1678
    .line 1679
    move-result v0

    .line 1680
    if-nez v0, :cond_738

    .line 1681
    .line 1682
    move-object/from16 v4, v100

    .line 1683
    .line 1684
    invoke-interface {v10, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1685
    .line 1686
    .line 1687
    move-result v0

    .line 1688
    if-nez v0, :cond_738

    .line 1689
    .line 1690
    const-string v0, "ota.before.json"

    .line 1691
    .line 1692
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1693
    .line 1694
    .line 1695
    move-result v0

    .line 1696
    if-nez v0, :cond_738

    .line 1697
    .line 1698
    const-string v0, "ota.after.json"

    .line 1699
    .line 1700
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1701
    .line 1702
    .line 1703
    move-result v0

    .line 1704
    if-nez v0, :cond_738

    .line 1705
    .line 1706
    move-object/from16 v4, v98

    .line 1707
    .line 1708
    invoke-interface {v10, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1709
    .line 1710
    .line 1711
    move-result v0

    .line 1712
    if-nez v0, :cond_738

    .line 1713
    .line 1714
    move-object/from16 v4, v97

    .line 1715
    .line 1716
    invoke-interface {v10, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1717
    .line 1718
    .line 1719
    move-result v0

    .line 1720
    if-nez v0, :cond_738

    .line 1721
    .line 1722
    const-string v0, "preservation-private"

    .line 1723
    .line 1724
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1725
    .line 1726
    .line 1727
    move-result v0

    .line 1728
    if-nez v0, :cond_738

    .line 1729
    .line 1730
    const-string v0, "preservation.backup.json"

    .line 1731
    .line 1732
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1733
    .line 1734
    .line 1735
    move-result v0

    .line 1736
    if-nez v0, :cond_738

    .line 1737
    .line 1738
    const-string v0, "preservation.prepared.json"

    .line 1739
    .line 1740
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1741
    .line 1742
    .line 1743
    move-result v0

    .line 1744
    if-nez v0, :cond_738

    .line 1745
    .line 1746
    invoke-interface {v10}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 1747
    .line 1748
    .line 1749
    move-result-object v0

    .line 1750
    check-cast v0, Ljava/lang/Iterable;

    .line 1751
    .line 1752
    instance-of v4, v0, Ljava/util/Collection;

    .line 1753
    .line 1754
    if-eqz v4, :cond_6e5

    .line 1755
    .line 1756
    move-object v4, v0

    .line 1757
    check-cast v4, Ljava/util/Collection;

    .line 1758
    .line 1759
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 1760
    .line 1761
    .line 1762
    move-result v4

    .line 1763
    if-eqz v4, :cond_6e5

    .line 1764
    .line 1765
    goto :goto_703

    .line 1766
    :cond_6e5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1767
    .line 1768
    .line 1769
    move-result-object v0

    .line 1770
    :goto_6e9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1771
    .line 1772
    .line 1773
    move-result v4

    .line 1774
    if-eqz v4, :cond_703

    .line 1775
    .line 1776
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1777
    .line 1778
    .line 1779
    move-result-object v4

    .line 1780
    check-cast v4, Ljava/lang/String;

    .line 1781
    .line 1782
    move-object/from16 v21, v0

    .line 1783
    .line 1784
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->USER_ALL_RE:Lkotlin/text/Regex;

    .line 1785
    .line 1786
    invoke-virtual {v0, v4}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    .line 1787
    .line 1788
    .line 1789
    move-result v0

    .line 1790
    if-eqz v0, :cond_700

    .line 1791
    .line 1792
    goto :goto_738

    .line 1793
    :cond_700
    move-object/from16 v0, v21

    .line 1794
    .line 1795
    goto :goto_6e9

    .line 1796
    :cond_703
    :goto_703
    const-string v0, "session.plan"

    .line 1797
    .line 1798
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1799
    .line 1800
    .line 1801
    move-result v0

    .line 1802
    if-nez v0, :cond_730

    .line 1803
    .line 1804
    const-string v0, "session.sha"

    .line 1805
    .line 1806
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1807
    .line 1808
    .line 1809
    move-result v0

    .line 1810
    if-nez v0, :cond_730

    .line 1811
    .line 1812
    const-string v0, "resolved-session.json"

    .line 1813
    .line 1814
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1815
    .line 1816
    .line 1817
    move-result v0

    .line 1818
    if-nez v0, :cond_730

    .line 1819
    .line 1820
    const-string v0, "sim-session.json"

    .line 1821
    .line 1822
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1823
    .line 1824
    .line 1825
    move-result v0

    .line 1826
    if-nez v0, :cond_730

    .line 1827
    .line 1828
    const-string v0, "x9u-plan.json"

    .line 1829
    .line 1830
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1831
    .line 1832
    .line 1833
    move-result v0

    .line 1834
    if-eqz v0, :cond_72c

    .line 1835
    .line 1836
    goto :goto_730

    .line 1837
    :cond_72c
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/PrepProgress;->CLEAN_DRAFT:Lcom/xuannguyen/cmtoppo/core/PrepProgress;

    .line 1838
    .line 1839
    goto/16 :goto_672

    .line 1840
    .line 1841
    :cond_730
    :goto_730
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/PrepProgress;->PLAN_SEALED:Lcom/xuannguyen/cmtoppo/core/PrepProgress;

    .line 1842
    .line 1843
    goto/16 :goto_672

    .line 1844
    .line 1845
    :cond_734
    move-object/from16 v44, v4

    .line 1846
    .line 1847
    move-object/from16 v11, v104

    .line 1848
    .line 1849
    :cond_738
    :goto_738
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/PrepProgress;->KEEP_STAGED:Lcom/xuannguyen/cmtoppo/core/PrepProgress;

    .line 1850
    .line 1851
    goto/16 :goto_672

    .line 1852
    .line 1853
    :goto_73c
    if-eqz v24, :cond_747

    .line 1854
    .line 1855
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->COMMITTED:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1856
    .line 1857
    :goto_740
    move-object/from16 v21, v4

    .line 1858
    .line 1859
    :goto_742
    move-object/from16 v23, v5

    .line 1860
    .line 1861
    move-object v4, v0

    .line 1862
    goto/16 :goto_7a9

    .line 1863
    .line 1864
    :cond_747
    if-eqz v7, :cond_74c

    .line 1865
    .line 1866
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->ENGINE_CANCELLED:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1867
    .line 1868
    goto :goto_740

    .line 1869
    :cond_74c
    if-eqz v40, :cond_751

    .line 1870
    .line 1871
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->STOPPED_NEEDS_SUPPORT:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1872
    .line 1873
    goto :goto_740

    .line 1874
    :cond_751
    invoke-virtual {v5}, Lcom/xuannguyen/cmtoppo/core/EngineResume;->getSupportOnly()Z

    .line 1875
    .line 1876
    .line 1877
    move-result v0

    .line 1878
    move-object/from16 v21, v4

    .line 1879
    .line 1880
    if-nez v0, :cond_766

    .line 1881
    .line 1882
    if-eqz v25, :cond_763

    .line 1883
    .line 1884
    move-object/from16 v4, v102

    .line 1885
    .line 1886
    invoke-interface {v10, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1887
    .line 1888
    .line 1889
    move-result v0

    .line 1890
    if-nez v0, :cond_766

    .line 1891
    .line 1892
    :cond_763
    move-object/from16 v4, v105

    .line 1893
    .line 1894
    goto :goto_769

    .line 1895
    :cond_766
    :goto_766
    move-object/from16 v4, v95

    .line 1896
    .line 1897
    goto :goto_7a6

    .line 1898
    :goto_769
    invoke-interface {v10, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1899
    .line 1900
    .line 1901
    move-result v0

    .line 1902
    if-eqz v0, :cond_770

    .line 1903
    .line 1904
    goto :goto_766

    .line 1905
    :cond_770
    if-nez v13, :cond_785

    .line 1906
    .line 1907
    if-eqz v51, :cond_785

    .line 1908
    .line 1909
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1910
    .line 1911
    move-object/from16 v4, v95

    .line 1912
    .line 1913
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1914
    .line 1915
    .line 1916
    move-result v0

    .line 1917
    if-nez v0, :cond_780

    .line 1918
    .line 1919
    if-eqz v37, :cond_787

    .line 1920
    .line 1921
    :cond_780
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->STOPPED_NEEDS_SUPPORT:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1922
    .line 1923
    :goto_782
    move-object/from16 v95, v4

    .line 1924
    .line 1925
    goto :goto_742

    .line 1926
    :cond_785
    move-object/from16 v4, v95

    .line 1927
    .line 1928
    :cond_787
    invoke-virtual/range {v54 .. v54}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isRetryableAbortOrReboot()Z

    .line 1929
    .line 1930
    .line 1931
    move-result v0

    .line 1932
    if-eqz v0, :cond_790

    .line 1933
    .line 1934
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->PRE_WRITE_RETRYABLE:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1935
    .line 1936
    goto :goto_782

    .line 1937
    :cond_790
    if-nez v13, :cond_797

    .line 1938
    .line 1939
    if-eqz v43, :cond_797

    .line 1940
    .line 1941
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->PRE_WRITE_RETRYABLE:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1942
    .line 1943
    goto :goto_782

    .line 1944
    :cond_797
    if-nez v13, :cond_79e

    .line 1945
    .line 1946
    if-eqz v37, :cond_79e

    .line 1947
    .line 1948
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->PRE_WRITE_IN_FLIGHT:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1949
    .line 1950
    goto :goto_782

    .line 1951
    :cond_79e
    if-nez v13, :cond_7a3

    .line 1952
    .line 1953
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->UNSTARTED:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1954
    .line 1955
    goto :goto_782

    .line 1956
    :cond_7a3
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->WRITE_ACTIVE_OR_RESUMABLE:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1957
    .line 1958
    goto :goto_782

    .line 1959
    :goto_7a6
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->STOPPED_NEEDS_SUPPORT:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1960
    .line 1961
    goto :goto_782

    .line 1962
    :goto_7a9
    const-string v5, "quarantine.requested"

    .line 1963
    .line 1964
    if-nez v24, :cond_7be

    .line 1965
    .line 1966
    invoke-virtual/range {v54 .. v54}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isActive()Z

    .line 1967
    .line 1968
    .line 1969
    move-result v0

    .line 1970
    if-nez v0, :cond_7be

    .line 1971
    .line 1972
    if-eqz v12, :cond_7c1

    .line 1973
    .line 1974
    if-nez v27, :cond_7c1

    .line 1975
    .line 1976
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->RUNNING_THIS_JOB:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 1977
    .line 1978
    move-object/from16 v12, v91

    .line 1979
    .line 1980
    if-ne v12, v0, :cond_7be

    .line 1981
    .line 1982
    goto :goto_7c1

    .line 1983
    :cond_7be
    move-object/from16 v12, v106

    .line 1984
    .line 1985
    goto :goto_7dc

    .line 1986
    :cond_7c1
    :goto_7c1
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->PRE_WRITE_RETRYABLE:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 1987
    .line 1988
    if-eq v4, v0, :cond_7be

    .line 1989
    .line 1990
    move-object/from16 v12, v106

    .line 1991
    .line 1992
    invoke-interface {v10, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1993
    .line 1994
    .line 1995
    move-result v0

    .line 1996
    if-nez v0, :cond_7d9

    .line 1997
    .line 1998
    invoke-interface {v10, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1999
    .line 2000
    .line 2001
    move-result v0

    .line 2002
    if-nez v0, :cond_7d9

    .line 2003
    .line 2004
    invoke-interface {v10, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2005
    .line 2006
    .line 2007
    move-result v0

    .line 2008
    if-eqz v0, :cond_7dc

    .line 2009
    .line 2010
    :cond_7d9
    const/16 v49, 0x1

    .line 2011
    .line 2012
    goto :goto_7de

    .line 2013
    :cond_7dc
    :goto_7dc
    move/from16 v49, v18

    .line 2014
    .line 2015
    :goto_7de
    if-nez v24, :cond_7fe

    .line 2016
    .line 2017
    if-nez v7, :cond_7fe

    .line 2018
    .line 2019
    if-nez v31, :cond_7fe

    .line 2020
    .line 2021
    if-nez v34, :cond_7fe

    .line 2022
    .line 2023
    if-nez v40, :cond_7fe

    .line 2024
    .line 2025
    if-nez v37, :cond_7fb

    .line 2026
    .line 2027
    if-nez v29, :cond_7fb

    .line 2028
    .line 2029
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 2030
    .line 2031
    invoke-virtual {v0, v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->canRefreshSource(Ljava/io/File;)Z

    .line 2032
    .line 2033
    .line 2034
    move-result v11

    .line 2035
    if-nez v11, :cond_7fe

    .line 2036
    .line 2037
    invoke-virtual {v0, v8}, Lcom/xuannguyen/cmtoppo/core/SimUpgrade;->unstartedReplaceableOrderDraft(Ljava/io/File;)Z

    .line 2038
    .line 2039
    .line 2040
    move-result v0

    .line 2041
    if-eqz v0, :cond_7fb

    .line 2042
    .line 2043
    goto :goto_7fe

    .line 2044
    :cond_7fb
    move/from16 v50, v18

    .line 2045
    .line 2046
    goto :goto_800

    .line 2047
    :cond_7fe
    :goto_7fe
    const/16 v50, 0x1

    .line 2048
    .line 2049
    :goto_800
    if-nez v24, :cond_839

    .line 2050
    .line 2051
    invoke-virtual/range {v54 .. v54}, Lcom/xuannguyen/cmtoppo/core/CleanRecovery;->isActive()Z

    .line 2052
    .line 2053
    .line 2054
    move-result v0

    .line 2055
    if-nez v0, :cond_839

    .line 2056
    .line 2057
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->UNSTARTED:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 2058
    .line 2059
    sget-object v11, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->PRE_WRITE_RETRYABLE:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 2060
    .line 2061
    move/from16 v29, v6

    .line 2062
    .line 2063
    sget-object v6, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->ENGINE_CANCELLED:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 2064
    .line 2065
    filled-new-array {v0, v11, v6}, [Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 2066
    .line 2067
    .line 2068
    move-result-object v0

    .line 2069
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->toSet([Ljava/lang/Object;)Ljava/util/Set;

    .line 2070
    .line 2071
    .line 2072
    move-result-object v0

    .line 2073
    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2074
    .line 2075
    .line 2076
    move-result v0

    .line 2077
    if-nez v0, :cond_83b

    .line 2078
    .line 2079
    if-nez v27, :cond_83b

    .line 2080
    .line 2081
    if-eqz v14, :cond_82a

    .line 2082
    .line 2083
    if-eqz v16, :cond_83b

    .line 2084
    .line 2085
    invoke-static/range {v44 .. v44}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 2086
    .line 2087
    .line 2088
    move-result v0

    .line 2089
    if-eqz v0, :cond_83b

    .line 2090
    .line 2091
    :cond_82a
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 2092
    .line 2093
    if-eq v3, v0, :cond_836

    .line 2094
    .line 2095
    if-eqz v16, :cond_83b

    .line 2096
    .line 2097
    invoke-static/range {v44 .. v44}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 2098
    .line 2099
    .line 2100
    move-result v0

    .line 2101
    if-eqz v0, :cond_83b

    .line 2102
    .line 2103
    :cond_836
    const/16 v52, 0x1

    .line 2104
    .line 2105
    goto :goto_83d

    .line 2106
    :cond_839
    move/from16 v29, v6

    .line 2107
    .line 2108
    :cond_83b
    move/from16 v52, v18

    .line 2109
    .line 2110
    :goto_83d
    if-eqz v2, :cond_864

    .line 2111
    .line 2112
    iget-object v0, v2, Lcom/xuannguyen/cmtoppo/core/RomProfile;->images:Ljava/util/List;

    .line 2113
    .line 2114
    if-eqz v0, :cond_864

    .line 2115
    .line 2116
    new-instance v2, Ljava/util/ArrayList;

    .line 2117
    .line 2118
    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 2119
    .line 2120
    .line 2121
    move-result v6

    .line 2122
    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 2123
    .line 2124
    .line 2125
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2126
    .line 2127
    .line 2128
    move-result-object v0

    .line 2129
    :goto_850
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 2130
    .line 2131
    .line 2132
    move-result v6

    .line 2133
    if-eqz v6, :cond_862

    .line 2134
    .line 2135
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2136
    .line 2137
    .line 2138
    move-result-object v6

    .line 2139
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/RomImage;

    .line 2140
    .line 2141
    iget-object v6, v6, Lcom/xuannguyen/cmtoppo/core/RomImage;->name:Ljava/lang/String;

    .line 2142
    .line 2143
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2144
    .line 2145
    .line 2146
    goto :goto_850

    .line 2147
    :cond_862
    move-object/from16 v17, v2

    .line 2148
    .line 2149
    :cond_864
    if-nez v17, :cond_868

    .line 2150
    .line 2151
    move-object/from16 v17, v20

    .line 2152
    .line 2153
    :cond_868
    const-string v0, ":"

    .line 2154
    .line 2155
    :try_start_86a
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    .line 2156
    .line 2157
    .line 2158
    move-result v2
    :try_end_86e
    .catchall {:try_start_86a .. :try_end_86e} :catchall_8b6

    .line 2159
    const/16 v6, 0x80

    .line 2160
    .line 2161
    const-string v11, "Failed requirement."

    .line 2162
    .line 2163
    if-gt v2, v6, :cond_8a2

    .line 2164
    .line 2165
    :try_start_874
    invoke-interface/range {v17 .. v17}, Ljava/util/Collection;->isEmpty()Z

    .line 2166
    .line 2167
    .line 2168
    move-result v2

    .line 2169
    if-eqz v2, :cond_87b

    .line 2170
    .line 2171
    goto :goto_8b8

    .line 2172
    :cond_87b
    invoke-interface/range {v17 .. v17}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2173
    .line 2174
    .line 2175
    move-result-object v2

    .line 2176
    :goto_87f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2177
    .line 2178
    .line 2179
    move-result v6

    .line 2180
    if-eqz v6, :cond_8b8

    .line 2181
    .line 2182
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2183
    .line 2184
    .line 2185
    move-result-object v6

    .line 2186
    check-cast v6, Ljava/lang/String;

    .line 2187
    .line 2188
    const-string v14, "[A-Za-z0-9_]{1,64}"

    .line 2189
    .line 2190
    invoke-static {v14}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2191
    .line 2192
    .line 2193
    move-result-object v14

    .line 2194
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2195
    .line 2196
    .line 2197
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2198
    .line 2199
    .line 2200
    invoke-virtual {v14, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2201
    .line 2202
    .line 2203
    move-result-object v6

    .line 2204
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->matches()Z

    .line 2205
    .line 2206
    .line 2207
    move-result v6

    .line 2208
    if-eqz v6, :cond_8a2

    .line 2209
    .line 2210
    goto :goto_87f

    .line 2211
    :cond_8a2
    move-object/from16 v17, v3

    .line 2212
    .line 2213
    move-object/from16 v24, v4

    .line 2214
    .line 2215
    move/from16 v28, v7

    .line 2216
    .line 2217
    move-object/from16 v92, v8

    .line 2218
    .line 2219
    goto/16 :goto_9e4

    .line 2220
    .line 2221
    :goto_8ac
    move-object/from16 v17, v3

    .line 2222
    .line 2223
    :goto_8ae
    move-object/from16 v24, v4

    .line 2224
    .line 2225
    :goto_8b0
    move/from16 v28, v7

    .line 2226
    .line 2227
    :goto_8b2
    move-object/from16 v92, v8

    .line 2228
    .line 2229
    goto/16 :goto_9ea

    .line 2230
    .line 2231
    :catchall_8b6
    move-exception v0

    .line 2232
    goto :goto_8ac

    .line 2233
    :cond_8b8
    :goto_8b8
    iget-boolean v2, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isDirectory:Z

    .line 2234
    .line 2235
    if-eqz v2, :cond_9d6

    .line 2236
    .line 2237
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->BASE_DIAGNOSTIC_MARKER_NAMES:Ljava/util/List;

    .line 2238
    .line 2239
    new-instance v6, Ljava/util/ArrayList;

    .line 2240
    .line 2241
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 2242
    .line 2243
    .line 2244
    invoke-interface/range {v17 .. v17}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2245
    .line 2246
    .line 2247
    move-result-object v11

    .line 2248
    :goto_8c7
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 2249
    .line 2250
    .line 2251
    move-result v14

    .line 2252
    if-eqz v14, :cond_90d

    .line 2253
    .line 2254
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2255
    .line 2256
    .line 2257
    move-result-object v14

    .line 2258
    check-cast v14, Ljava/lang/String;
    :try_end_8d3
    .catchall {:try_start_874 .. :try_end_8d3} :catchall_8b6

    .line 2259
    .line 2260
    move-object/from16 v17, v3

    .line 2261
    .line 2262
    :try_start_8d5
    new-instance v3, Ljava/lang/StringBuilder;

    .line 2263
    .line 2264
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 2265
    .line 2266
    .line 2267
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_8dd
    .catchall {:try_start_8d5 .. :try_end_8dd} :catchall_90b

    .line 2268
    .line 2269
    .line 2270
    move-object/from16 v24, v4

    .line 2271
    .line 2272
    :try_start_8df
    const-string v4, ".requested"

    .line 2273
    .line 2274
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2275
    .line 2276
    .line 2277
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2278
    .line 2279
    .line 2280
    move-result-object v3

    .line 2281
    new-instance v4, Ljava/lang/StringBuilder;

    .line 2282
    .line 2283
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 2284
    .line 2285
    .line 2286
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2287
    .line 2288
    .line 2289
    const-string v14, ".ok"

    .line 2290
    .line 2291
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2292
    .line 2293
    .line 2294
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2295
    .line 2296
    .line 2297
    move-result-object v4

    .line 2298
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 2299
    .line 2300
    .line 2301
    move-result-object v3

    .line 2302
    invoke-static {v3}, Lkotlin/UnsignedKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    .line 2303
    .line 2304
    .line 2305
    move-result-object v3

    .line 2306
    invoke-static {v3, v6}, Lkotlin/collections/CollectionsKt__MutableCollectionsKt;->addAll(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    .line 2307
    .line 2308
    .line 2309
    move-object/from16 v3, v17

    .line 2310
    .line 2311
    move-object/from16 v4, v24

    .line 2312
    .line 2313
    goto :goto_8c7

    .line 2314
    :catchall_909
    move-exception v0

    .line 2315
    goto :goto_8b0

    .line 2316
    :catchall_90b
    move-exception v0

    .line 2317
    goto :goto_8ae

    .line 2318
    :cond_90d
    move-object/from16 v17, v3

    .line 2319
    .line 2320
    move-object/from16 v24, v4

    .line 2321
    .line 2322
    invoke-static {v2, v6}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 2323
    .line 2324
    .line 2325
    move-result-object v2

    .line 2326
    iget-boolean v3, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->isOemContract:Z

    .line 2327
    .line 2328
    if-eqz v3, :cond_91b

    .line 2329
    .line 2330
    sget-object v20, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->OEM_DIAGNOSTIC_MARKER_NAMES:Ljava/util/List;

    .line 2331
    .line 2332
    :cond_91b
    move-object/from16 v3, v20

    .line 2333
    .line 2334
    invoke-static {v2, v3}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 2335
    .line 2336
    .line 2337
    move-result-object v2

    .line 2338
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->distinct(Ljava/lang/Iterable;)Ljava/util/List;

    .line 2339
    .line 2340
    .line 2341
    move-result-object v2

    .line 2342
    new-instance v3, Lorg/json/JSONObject;

    .line 2343
    .line 2344
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 2345
    .line 2346
    .line 2347
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2348
    .line 2349
    .line 2350
    move-result-object v2

    .line 2351
    move/from16 v14, v18

    .line 2352
    .line 2353
    :goto_930
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2354
    .line 2355
    .line 2356
    move-result v4

    .line 2357
    if-eqz v4, :cond_99b

    .line 2358
    .line 2359
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2360
    .line 2361
    .line 2362
    move-result-object v4

    .line 2363
    check-cast v4, Ljava/lang/String;

    .line 2364
    .line 2365
    iget-object v6, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->entries:Ljava/util/Map;

    .line 2366
    .line 2367
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2368
    .line 2369
    .line 2370
    move-result-object v6

    .line 2371
    check-cast v6, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;

    .line 2372
    .line 2373
    if-nez v6, :cond_94f

    .line 2374
    .line 2375
    add-int/lit8 v14, v14, 0x1

    .line 2376
    .line 2377
    move-object/from16 v20, v2

    .line 2378
    .line 2379
    move/from16 v28, v7

    .line 2380
    .line 2381
    move-object/from16 v92, v8

    .line 2382
    .line 2383
    goto :goto_98f

    .line 2384
    :cond_94f
    iget-object v11, v6, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->kind:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 2385
    .line 2386
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 2387
    .line 2388
    .line 2389
    move-result v11

    .line 2390
    if-eqz v11, :cond_964

    .line 2391
    .line 2392
    move-object/from16 v20, v2

    .line 2393
    .line 2394
    const/4 v2, 0x1

    .line 2395
    if-eq v11, v2, :cond_961

    .line 2396
    .line 2397
    const-string v11, "other"

    .line 2398
    .line 2399
    :goto_95e
    move-object/from16 v27, v3

    .line 2400
    .line 2401
    goto :goto_96a

    .line 2402
    :cond_961
    const-string v11, "symlink"

    .line 2403
    .line 2404
    goto :goto_95e

    .line 2405
    :cond_964
    move-object/from16 v20, v2

    .line 2406
    .line 2407
    const/4 v2, 0x1

    .line 2408
    const-string v11, "file"

    .line 2409
    .line 2410
    goto :goto_95e

    .line 2411
    :goto_96a
    iget-wide v2, v6, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->size:J
    :try_end_96c
    .catchall {:try_start_8df .. :try_end_96c} :catchall_909

    .line 2412
    .line 2413
    move/from16 v28, v7

    .line 2414
    .line 2415
    :try_start_96e
    iget-wide v6, v6, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->mtimeMs:J
    :try_end_970
    .catchall {:try_start_96e .. :try_end_970} :catchall_998

    .line 2416
    .line 2417
    move-object/from16 v92, v8

    .line 2418
    .line 2419
    :try_start_972
    new-instance v8, Ljava/lang/StringBuilder;

    .line 2420
    .line 2421
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 2422
    .line 2423
    .line 2424
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2425
    .line 2426
    .line 2427
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2428
    .line 2429
    .line 2430
    invoke-virtual {v8, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 2431
    .line 2432
    .line 2433
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2434
    .line 2435
    .line 2436
    invoke-virtual {v8, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 2437
    .line 2438
    .line 2439
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2440
    .line 2441
    .line 2442
    move-result-object v2

    .line 2443
    move-object/from16 v3, v27

    .line 2444
    .line 2445
    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2446
    .line 2447
    .line 2448
    :goto_98f
    move-object/from16 v2, v20

    .line 2449
    .line 2450
    move/from16 v7, v28

    .line 2451
    .line 2452
    move-object/from16 v8, v92

    .line 2453
    .line 2454
    goto :goto_930

    .line 2455
    :catchall_996
    move-exception v0

    .line 2456
    goto :goto_9ea

    .line 2457
    :catchall_998
    move-exception v0

    .line 2458
    goto/16 :goto_8b2

    .line 2459
    .line 2460
    :cond_99b
    move/from16 v28, v7

    .line 2461
    .line 2462
    move-object/from16 v92, v8

    .line 2463
    .line 2464
    new-instance v0, Lorg/json/JSONObject;

    .line 2465
    .line 2466
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 2467
    .line 2468
    .line 2469
    const-string v2, "scope"

    .line 2470
    .line 2471
    const-string v4, "local_markers_only"

    .line 2472
    .line 2473
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2474
    .line 2475
    .line 2476
    move-result-object v0

    .line 2477
    const-string v2, "present"

    .line 2478
    .line 2479
    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 2480
    .line 2481
    .line 2482
    move-result-object v0

    .line 2483
    const-string v2, "absentCount"

    .line 2484
    .line 2485
    invoke-virtual {v0, v2, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 2486
    .line 2487
    .line 2488
    move-result-object v0

    .line 2489
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 2490
    .line 2491
    .line 2492
    move-result-object v0

    .line 2493
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2494
    .line 2495
    .line 2496
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2497
    .line 2498
    invoke-virtual {v0, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 2499
    .line 2500
    .line 2501
    move-result-object v2

    .line 2502
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2503
    .line 2504
    .line 2505
    array-length v2, v2

    .line 2506
    const/16 v3, 0x2000

    .line 2507
    .line 2508
    if-gt v2, v3, :cond_9ce

    .line 2509
    .line 2510
    goto :goto_9ee

    .line 2511
    :cond_9ce
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2512
    .line 2513
    move-object/from16 v2, v96

    .line 2514
    .line 2515
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2516
    .line 2517
    .line 2518
    throw v0

    .line 2519
    :cond_9d6
    move-object/from16 v17, v3

    .line 2520
    .line 2521
    move-object/from16 v24, v4

    .line 2522
    .line 2523
    move/from16 v28, v7

    .line 2524
    .line 2525
    move-object/from16 v92, v8

    .line 2526
    .line 2527
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2528
    .line 2529
    invoke-direct {v0, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2530
    .line 2531
    .line 2532
    throw v0

    .line 2533
    :goto_9e4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2534
    .line 2535
    invoke-direct {v0, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2536
    .line 2537
    .line 2538
    throw v0
    :try_end_9ea
    .catchall {:try_start_972 .. :try_end_9ea} :catchall_996

    .line 2539
    :goto_9ea
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 2540
    .line 2541
    .line 2542
    move-result-object v0

    .line 2543
    :goto_9ee
    instance-of v2, v0, Lkotlin/Result$Failure;

    .line 2544
    .line 2545
    if-eqz v2, :cond_9f4

    .line 2546
    .line 2547
    const-string v0, "{\"scope\":\"local_markers_only\",\"present\":{},\"absentCount\":0}"

    .line 2548
    .line 2549
    :cond_9f4
    move-object/from16 v53, v0

    .line 2550
    .line 2551
    check-cast v53, Ljava/lang/String;

    .line 2552
    .line 2553
    move/from16 v2, v16

    .line 2554
    .line 2555
    new-instance v16, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 2556
    .line 2557
    if-eqz v2, :cond_a05

    .line 2558
    .line 2559
    if-nez v33, :cond_a05

    .line 2560
    .line 2561
    const/16 v27, 0x1

    .line 2562
    .line 2563
    :goto_a02
    move-object/from16 v2, v103

    .line 2564
    .line 2565
    goto :goto_a08

    .line 2566
    :cond_a05
    move/from16 v27, v18

    .line 2567
    .line 2568
    goto :goto_a02

    .line 2569
    :goto_a08
    invoke-interface {v10, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2570
    .line 2571
    .line 2572
    move-result v35

    .line 2573
    const-string v0, "probe.boot"

    .line 2574
    .line 2575
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2576
    .line 2577
    .line 2578
    move-result v36

    .line 2579
    invoke-interface {v10, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2580
    .line 2581
    .line 2582
    move-result v37

    .line 2583
    invoke-interface {v10, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2584
    .line 2585
    .line 2586
    move-result v38

    .line 2587
    const-string v0, "root.requested"

    .line 2588
    .line 2589
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2590
    .line 2591
    .line 2592
    move-result v39

    .line 2593
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->sourceSlot:Ljava/lang/String;

    .line 2594
    .line 2595
    iget v2, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->writtenBootCount:I

    .line 2596
    .line 2597
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->statusJsonRaw:Ljava/lang/String;

    .line 2598
    .line 2599
    move-object/from16 v41, v0

    .line 2600
    .line 2601
    move-object/from16 v48, v3

    .line 2602
    .line 2603
    move/from16 v51, v9

    .line 2604
    .line 2605
    move/from16 v20, v13

    .line 2606
    .line 2607
    move-object/from16 v19, v21

    .line 2608
    .line 2609
    move-object/from16 v18, v24

    .line 2610
    .line 2611
    move-object/from16 v43, v44

    .line 2612
    .line 2613
    move-object/from16 v46, v95

    .line 2614
    .line 2615
    move/from16 v44, v2

    .line 2616
    .line 2617
    move-object/from16 v21, v17

    .line 2618
    .line 2619
    move-object/from16 v24, v23

    .line 2620
    .line 2621
    move-object/from16 v23, v54

    .line 2622
    .line 2623
    move-object/from16 v17, v92

    .line 2624
    .line 2625
    invoke-direct/range {v16 .. v53}, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;-><init>(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/LedgerStage;Lcom/xuannguyen/cmtoppo/core/PrepProgress;ZLcom/xuannguyen/cmtoppo/core/WorkerObservation;Lcom/xuannguyen/cmtoppo/core/LeaseProof;Lcom/xuannguyen/cmtoppo/core/CleanRecovery;Lcom/xuannguyen/cmtoppo/core/EngineResume;ZZZZZZZZZZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Ljava/lang/Boolean;ILjava/lang/String;ZZZZLjava/lang/String;)V

    .line 2626
    .line 2627
    .line 2628
    move-object/from16 v0, v16

    .line 2629
    .line 2630
    new-instance v2, Lcom/xuannguyen/cmtoppo/ErrorState;

    .line 2631
    .line 2632
    invoke-direct {v2, v1, v15}, Lcom/xuannguyen/cmtoppo/ErrorState;-><init>(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)V

    .line 2633
    .line 2634
    .line 2635
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->contextToken:Lcom/xuannguyen/cmtoppo/ErrorState;

    .line 2636
    .line 2637
    return-object v0

    .line 2638
    :goto_a4d
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->UNKNOWN:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 2639
    .line 2640
    if-ne v12, v0, :cond_a52

    .line 2641
    .line 2642
    goto :goto_a54

    .line 2643
    :cond_a52
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/WorkerObservation;->NOT_STARTED:Lcom/xuannguyen/cmtoppo/core/WorkerObservation;

    .line 2644
    .line 2645
    :goto_a54
    new-instance v2, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;

    .line 2646
    .line 2647
    sget-object v3, Lcom/xuannguyen/cmtoppo/core/LedgerStage;->ABSENT:Lcom/xuannguyen/cmtoppo/core/LedgerStage;

    .line 2648
    .line 2649
    const/16 v3, -0x14

    .line 2650
    .line 2651
    invoke-direct {v2, v8, v0, v3}, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;-><init>(Ljava/io/File;Lcom/xuannguyen/cmtoppo/core/WorkerObservation;I)V

    .line 2652
    .line 2653
    .line 2654
    new-instance v0, Lcom/xuannguyen/cmtoppo/ErrorState;

    .line 2655
    .line 2656
    invoke-direct {v0, v1, v15}, Lcom/xuannguyen/cmtoppo/ErrorState;-><init>(Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;Lcom/xuannguyen/cmtoppo/core/LedgerQuery;)V

    .line 2657
    .line 2658
    .line 2659
    iput-object v0, v2, Lcom/xuannguyen/cmtoppo/core/LedgerVerdict;->contextToken:Lcom/xuannguyen/cmtoppo/ErrorState;

    .line 2660
    .line 2661
    return-object v2
.end method

.method public static scanDiskFacts(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;
    .registers 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    if-nez v1, :cond_7

    .line 4
    .line 5
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;->EMPTY:Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_7
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    :try_start_b
    sget-object v0, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 13
    .line 14
    filled-new-array {v0}, [Ljava/nio/file/LinkOption;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v2, v0}, Ljava/nio/file/Files;->isDirectory(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v0
    :try_end_19
    .catchall {:try_start_b .. :try_end_19} :catchall_1a

    .line 26
    goto :goto_1f

    .line 27
    :catchall_1a
    move-exception v0

    .line 28
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_1f
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 33
    .line 34
    instance-of v4, v0, Lkotlin/Result$Failure;

    .line 35
    .line 36
    if-eqz v4, :cond_26

    .line 37
    .line 38
    move-object v0, v3

    .line 39
    :cond_26
    check-cast v0, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_37

    .line 46
    .line 47
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 48
    .line 49
    const v2, 0x3ffffffc    # 1.9999995f

    .line 50
    .line 51
    .line 52
    invoke-direct {v0, v1, v2}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;-><init>(Ljava/io/File;I)V

    .line 53
    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_37
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 57
    .line 58
    const/16 v4, 0x20

    .line 59
    .line 60
    invoke-direct {v3, v4}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 61
    .line 62
    .line 63
    :try_start_3e
    invoke-static {v2}, Ljava/nio/file/Files;->newDirectoryStream(Ljava/nio/file/Path;)Ljava/nio/file/DirectoryStream;

    .line 64
    .line 65
    .line 66
    move-result-object v2
    :try_end_42
    .catchall {:try_start_3e .. :try_end_42} :catchall_c0

    .line 67
    :try_start_42
    invoke-interface {v2}, Ljava/nio/file/DirectoryStream;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    :cond_49
    :goto_49
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_bc

    .line 79
    .line 80
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Ljava/nio/file/Path;

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/nio/file/Path;->getFileName()Ljava/nio/file/Path;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    if-eqz v7, :cond_49

    .line 91
    .line 92
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v7
    :try_end_5f
    .catchall {:try_start_42 .. :try_end_5f} :catchall_87

    .line 96
    if-nez v7, :cond_62

    .line 97
    .line 98
    goto :goto_49

    .line 99
    :cond_62
    :try_start_62
    const-class v8, Ljava/nio/file/attribute/BasicFileAttributes;

    .line 100
    .line 101
    sget-object v9, Ljava/nio/file/LinkOption;->NOFOLLOW_LINKS:Ljava/nio/file/LinkOption;

    .line 102
    .line 103
    filled-new-array {v9}, [Ljava/nio/file/LinkOption;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    invoke-static {v0, v8, v9}, Ljava/nio/file/Files;->readAttributes(Ljava/nio/file/Path;Ljava/lang/Class;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/BasicFileAttributes;

    .line 108
    .line 109
    .line 110
    move-result-object v0
    :try_end_6e
    .catchall {:try_start_62 .. :try_end_6e} :catchall_6f

    .line 111
    goto :goto_74

    .line 112
    :catchall_6f
    move-exception v0

    .line 113
    :try_start_70
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    :goto_74
    instance-of v8, v0, Lkotlin/Result$Failure;

    .line 118
    .line 119
    if-eqz v8, :cond_79

    .line 120
    .line 121
    const/4 v0, 0x0

    .line 122
    :cond_79
    check-cast v0, Ljava/nio/file/attribute/BasicFileAttributes;

    .line 123
    .line 124
    if-nez v0, :cond_7e

    .line 125
    .line 126
    goto :goto_49

    .line 127
    :cond_7e
    invoke-interface {v0}, Ljava/nio/file/attribute/BasicFileAttributes;->isSymbolicLink()Z

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-eqz v8, :cond_8a

    .line 132
    .line 133
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/EntryKind;->SYMLINK:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 134
    .line 135
    goto :goto_9e

    .line 136
    :catchall_87
    move-exception v0

    .line 137
    move-object v6, v0

    .line 138
    goto :goto_c2

    .line 139
    :cond_8a
    invoke-interface {v0}, Ljava/nio/file/attribute/BasicFileAttributes;->isRegularFile()Z

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    if-eqz v8, :cond_93

    .line 144
    .line 145
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/EntryKind;->REGULAR:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 146
    .line 147
    goto :goto_9e

    .line 148
    :cond_93
    invoke-interface {v0}, Ljava/nio/file/attribute/BasicFileAttributes;->isDirectory()Z

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    if-eqz v8, :cond_9c

    .line 153
    .line 154
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/EntryKind;->DIRECTORY:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 155
    .line 156
    goto :goto_9e

    .line 157
    :cond_9c
    sget-object v8, Lcom/xuannguyen/cmtoppo/core/EntryKind;->OTHER:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 158
    .line 159
    :goto_9e
    new-instance v9, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;

    .line 160
    .line 161
    invoke-interface {v0}, Ljava/nio/file/attribute/BasicFileAttributes;->size()J

    .line 162
    .line 163
    .line 164
    move-result-wide v10

    .line 165
    invoke-interface {v0}, Ljava/nio/file/attribute/BasicFileAttributes;->lastModifiedTime()Ljava/nio/file/attribute/FileTime;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v0}, Ljava/nio/file/attribute/FileTime;->toMillis()J

    .line 170
    .line 171
    .line 172
    move-result-wide v12

    .line 173
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 174
    .line 175
    .line 176
    iput-object v8, v9, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->kind:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 177
    .line 178
    iput-wide v10, v9, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->size:J

    .line 179
    .line 180
    iput-wide v12, v9, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->mtimeMs:J

    .line 181
    .line 182
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 183
    .line 184
    .line 185
    invoke-interface {v3, v7, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_bb
    .catchall {:try_start_70 .. :try_end_bb} :catchall_87

    .line 186
    .line 187
    .line 188
    goto :goto_49

    .line 189
    :cond_bc
    :try_start_bc
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_bf
    .catchall {:try_start_bc .. :try_end_bf} :catchall_c0

    .line 190
    .line 191
    .line 192
    goto :goto_cb

    .line 193
    :catchall_c0
    move-exception v0

    .line 194
    goto :goto_c8

    .line 195
    :goto_c2
    :try_start_c2
    throw v6
    :try_end_c3
    .catchall {:try_start_c2 .. :try_end_c3} :catchall_c3

    .line 196
    :catchall_c3
    move-exception v0

    .line 197
    :try_start_c4
    invoke-static {v2, v6}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 198
    .line 199
    .line 200
    throw v0
    :try_end_c8
    .catchall {:try_start_c4 .. :try_end_c8} :catchall_c0

    .line 201
    :goto_c8
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 202
    .line 203
    .line 204
    :goto_cb
    const-string v0, "effective-contract.json"

    .line 205
    .line 206
    const/high16 v2, 0x40000

    .line 207
    .line 208
    invoke-static {v3, v1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    if-eqz v6, :cond_e8

    .line 213
    .line 214
    :try_start_d5
    new-instance v0, Lorg/json/JSONObject;

    .line 215
    .line 216
    invoke-direct {v0, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_da
    .catchall {:try_start_d5 .. :try_end_da} :catchall_db

    .line 217
    .line 218
    .line 219
    goto :goto_e0

    .line 220
    :catchall_db
    move-exception v0

    .line 221
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    :goto_e0
    instance-of v7, v0, Lkotlin/Result$Failure;

    .line 226
    .line 227
    if-eqz v7, :cond_e5

    .line 228
    .line 229
    const/4 v0, 0x0

    .line 230
    :cond_e5
    check-cast v0, Lorg/json/JSONObject;

    .line 231
    .line 232
    goto :goto_e9

    .line 233
    :cond_e8
    const/4 v0, 0x0

    .line 234
    :goto_e9
    if-eqz v0, :cond_f2

    .line 235
    .line 236
    const-string v7, "snapshotBackend"

    .line 237
    .line 238
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    goto :goto_f3

    .line 243
    :cond_f2
    const/4 v7, 0x0

    .line 244
    :goto_f3
    const-string v8, ""

    .line 245
    .line 246
    if-nez v7, :cond_f8

    .line 247
    .line 248
    move-object v7, v8

    .line 249
    :cond_f8
    const-string v9, "oem_update_engine"

    .line 250
    .line 251
    invoke-virtual {v7, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v12

    .line 255
    const-string v9, "vivo_"

    .line 256
    .line 257
    const/4 v10, 0x0

    .line 258
    invoke-static {v7, v9, v10}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    const/4 v9, 0x1

    .line 263
    if-nez v7, :cond_11d

    .line 264
    .line 265
    if-eqz v0, :cond_111

    .line 266
    .line 267
    const-string v7, "oem"

    .line 268
    .line 269
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    goto :goto_112

    .line 274
    :cond_111
    const/4 v0, 0x0

    .line 275
    :goto_112
    const-string v7, "vivo"

    .line 276
    .line 277
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_11b

    .line 282
    .line 283
    goto :goto_11d

    .line 284
    :cond_11b
    move v13, v10

    .line 285
    goto :goto_11e

    .line 286
    :cond_11d
    :goto_11d
    move v13, v9

    .line 287
    :goto_11e
    const-string v0, "engine.step"

    .line 288
    .line 289
    const/16 v7, 0x400

    .line 290
    .line 291
    invoke-static {v3, v1, v0, v7}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v15

    .line 295
    if-eqz v15, :cond_139

    .line 296
    .line 297
    new-array v0, v9, [C

    .line 298
    .line 299
    const/16 v11, 0xa

    .line 300
    .line 301
    aput-char v11, v0, v10

    .line 302
    .line 303
    invoke-static {v15, v0}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    if-eqz v0, :cond_139

    .line 308
    .line 309
    invoke-static {v0, v11}, Lkotlin/text/StringsKt;->substringAfterLast$default(Ljava/lang/String;C)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    goto :goto_13a

    .line 314
    :cond_139
    const/4 v0, 0x0

    .line 315
    :goto_13a
    if-nez v0, :cond_13d

    .line 316
    .line 317
    goto :goto_13e

    .line 318
    :cond_13d
    move-object v8, v0

    .line 319
    :goto_13e
    const-string v0, "vivo_update_engine"

    .line 320
    .line 321
    invoke-virtual {v8, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_151

    .line 326
    .line 327
    const-string v0, "engine.update.log"

    .line 328
    .line 329
    const/high16 v8, 0x20000

    .line 330
    .line 331
    invoke-static {v3, v1, v0, v8}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    move-object/from16 v25, v0

    .line 336
    .line 337
    goto :goto_153

    .line 338
    :cond_151
    const/16 v25, 0x0

    .line 339
    .line 340
    :goto_153
    const-string v8, "engine.session"

    .line 341
    .line 342
    invoke-virtual {v3, v8}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    const-string v11, "engine.cancelled"

    .line 347
    .line 348
    if-nez v0, :cond_166

    .line 349
    .line 350
    invoke-virtual {v3, v11}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    if-eqz v0, :cond_164

    .line 355
    .line 356
    goto :goto_166

    .line 357
    :cond_164
    const/4 v0, 0x0

    .line 358
    goto :goto_16c

    .line 359
    :cond_166
    :goto_166
    const-string v0, "contract.json"

    .line 360
    .line 361
    invoke-static {v3, v1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    :goto_16c
    if-eqz v0, :cond_18d

    .line 366
    .line 367
    :try_start_16e
    new-instance v14, Lorg/json/JSONObject;

    .line 368
    .line 369
    invoke-direct {v14, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    const-string v0, "capacity"

    .line 373
    .line 374
    invoke-virtual {v14, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 379
    .line 380
    .line 381
    move-result-object v0
    :try_end_17d
    .catchall {:try_start_16e .. :try_end_17d} :catchall_17e

    .line 382
    goto :goto_183

    .line 383
    :catchall_17e
    move-exception v0

    .line 384
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    :goto_183
    instance-of v14, v0, Lkotlin/Result$Failure;

    .line 389
    .line 390
    if-eqz v14, :cond_188

    .line 391
    .line 392
    const/4 v0, 0x0

    .line 393
    :cond_188
    check-cast v0, Ljava/lang/Boolean;

    .line 394
    .line 395
    move-object/from16 v26, v0

    .line 396
    .line 397
    goto :goto_18f

    .line 398
    :cond_18d
    const/16 v26, 0x0

    .line 399
    .line 400
    :goto_18f
    invoke-virtual {v3, v11}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    check-cast v0, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;

    .line 405
    .line 406
    if-eqz v0, :cond_19e

    .line 407
    .line 408
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->kind:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 409
    .line 410
    sget-object v14, Lcom/xuannguyen/cmtoppo/core/EntryKind;->REGULAR:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 411
    .line 412
    if-ne v0, v14, :cond_19e

    .line 413
    .line 414
    move v10, v9

    .line 415
    :cond_19e
    if-eqz v10, :cond_1a9

    .line 416
    .line 417
    const-string v0, "users.profile.json"

    .line 418
    .line 419
    invoke-static {v3, v1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    move-object/from16 v27, v0

    .line 424
    .line 425
    goto :goto_1ab

    .line 426
    :cond_1a9
    const/16 v27, 0x0

    .line 427
    .line 428
    :goto_1ab
    if-eqz v10, :cond_1b8

    .line 429
    .line 430
    const-string v0, "session.plan"

    .line 431
    .line 432
    const/high16 v2, 0x10000

    .line 433
    .line 434
    invoke-static {v3, v1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    move-object/from16 v29, v0

    .line 439
    .line 440
    goto :goto_1ba

    .line 441
    :cond_1b8
    const/16 v29, 0x0

    .line 442
    .line 443
    :goto_1ba
    const-string v0, "worker.lease"

    .line 444
    .line 445
    invoke-virtual {v3, v0}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v0

    .line 449
    if-eqz v0, :cond_1c7

    .line 450
    .line 451
    invoke-static {v1}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->probeLease(Ljava/io/File;)Lcom/xuannguyen/cmtoppo/core/LeaseProof;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    goto :goto_1c9

    .line 456
    :cond_1c7
    sget-object v0, Lcom/xuannguyen/cmtoppo/core/LeaseProof$Absent;->INSTANCE:Lcom/xuannguyen/cmtoppo/core/LeaseProof$Absent;

    .line 457
    .line 458
    :goto_1c9
    const-string v2, "profile.sha"

    .line 459
    .line 460
    const/16 v9, 0x100

    .line 461
    .line 462
    invoke-static {v3, v1, v2, v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    if-eqz v2, :cond_1dc

    .line 467
    .line 468
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 469
    .line 470
    .line 471
    move-result-object v2

    .line 472
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    goto :goto_1dd

    .line 477
    :cond_1dc
    const/4 v2, 0x0

    .line 478
    :goto_1dd
    const-string v14, "effective-contract.sha"

    .line 479
    .line 480
    invoke-static {v3, v1, v14, v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v14

    .line 484
    if-eqz v14, :cond_1ee

    .line 485
    .line 486
    invoke-static {v14}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 487
    .line 488
    .line 489
    move-result-object v14

    .line 490
    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v14

    .line 494
    goto :goto_1ef

    .line 495
    :cond_1ee
    const/4 v14, 0x0

    .line 496
    :goto_1ef
    const-string v5, "session.sha"

    .line 497
    .line 498
    invoke-static {v3, v1, v5, v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v5

    .line 502
    if-eqz v5, :cond_200

    .line 503
    .line 504
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 505
    .line 506
    .line 507
    move-result-object v5

    .line 508
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v5

    .line 512
    goto :goto_201

    .line 513
    :cond_200
    const/4 v5, 0x0

    .line 514
    :goto_201
    const-string v7, "source.slot"

    .line 515
    .line 516
    invoke-static {v3, v1, v7, v4}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v7

    .line 520
    if-eqz v7, :cond_212

    .line 521
    .line 522
    invoke-static {v7}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 523
    .line 524
    .line 525
    move-result-object v7

    .line 526
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v7

    .line 530
    goto :goto_213

    .line 531
    :cond_212
    const/4 v7, 0x0

    .line 532
    :goto_213
    const-string v4, "probe.boot"

    .line 533
    .line 534
    invoke-static {v3, v1, v4, v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v4

    .line 538
    if-eqz v4, :cond_226

    .line 539
    .line 540
    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 541
    .line 542
    .line 543
    move-result-object v4

    .line 544
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v4

    .line 548
    :goto_223
    move-object/from16 v19, v0

    .line 549
    .line 550
    goto :goto_228

    .line 551
    :cond_226
    const/4 v4, 0x0

    .line 552
    goto :goto_223

    .line 553
    :goto_228
    const-string v0, "dryrun.boot"

    .line 554
    .line 555
    invoke-static {v3, v1, v0, v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    if-eqz v0, :cond_239

    .line 560
    .line 561
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    goto :goto_23a

    .line 570
    :cond_239
    const/4 v0, 0x0

    .line 571
    :goto_23a
    const-string v9, "written.boot-count"

    .line 572
    .line 573
    move-object/from16 v21, v2

    .line 574
    .line 575
    const/16 v2, 0x20

    .line 576
    .line 577
    invoke-static {v3, v1, v9, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v9

    .line 581
    if-eqz v9, :cond_269

    .line 582
    .line 583
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 584
    .line 585
    .line 586
    move-result-object v2

    .line 587
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v2

    .line 591
    if-eqz v2, :cond_269

    .line 592
    .line 593
    const-string v9, "[0-9]{1,10}"

    .line 594
    .line 595
    invoke-static {v9, v2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 596
    .line 597
    .line 598
    move-result v9

    .line 599
    if-eqz v9, :cond_259

    .line 600
    .line 601
    goto :goto_25a

    .line 602
    :cond_259
    const/4 v2, 0x0

    .line 603
    :goto_25a
    if-eqz v2, :cond_269

    .line 604
    .line 605
    invoke-static {v2}, Lkotlin/text/StringsKt__StringsJVMKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 606
    .line 607
    .line 608
    move-result-object v2

    .line 609
    if-eqz v2, :cond_269

    .line 610
    .line 611
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 612
    .line 613
    .line 614
    move-result v2

    .line 615
    :goto_266
    const/16 v9, 0x400

    .line 616
    .line 617
    goto :goto_26b

    .line 618
    :cond_269
    const/4 v2, -0x1

    .line 619
    goto :goto_266

    .line 620
    :goto_26b
    invoke-static {v3, v1, v8, v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v8

    .line 624
    const-string v9, "engine.reconcile"

    .line 625
    .line 626
    move-object/from16 v17, v0

    .line 627
    .line 628
    const/16 v0, 0x100

    .line 629
    .line 630
    invoke-static {v3, v1, v9, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v0

    .line 634
    if-eqz v0, :cond_284

    .line 635
    .line 636
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v0

    .line 644
    goto :goto_285

    .line 645
    :cond_284
    const/4 v0, 0x0

    .line 646
    :goto_285
    const/16 v9, 0x1000

    .line 647
    .line 648
    invoke-static {v3, v1, v11, v9}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v11

    .line 652
    const-string v9, "executor.request"

    .line 653
    .line 654
    move-object/from16 v22, v0

    .line 655
    .line 656
    const/16 v0, 0x800

    .line 657
    .line 658
    invoke-static {v3, v1, v9, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v9

    .line 662
    move/from16 v23, v2

    .line 663
    .line 664
    const-string v2, "executor.state"

    .line 665
    .line 666
    invoke-static {v3, v1, v2, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v2

    .line 670
    const-string v0, "execution.jsonl"

    .line 671
    .line 672
    move-object/from16 v28, v2

    .line 673
    .line 674
    const v2, 0xbb80

    .line 675
    .line 676
    .line 677
    invoke-static {v3, v1, v0, v2}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v0

    .line 681
    if-eqz v10, :cond_2b3

    .line 682
    .line 683
    const-string v2, "operation.engine_cancel"

    .line 684
    .line 685
    const/16 v10, 0x800

    .line 686
    .line 687
    invoke-static {v3, v1, v2, v10}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v2

    .line 691
    goto :goto_2b4

    .line 692
    :cond_2b3
    const/4 v2, 0x0

    .line 693
    :goto_2b4
    const-string v10, "worker.failure"

    .line 694
    .line 695
    move-object/from16 v24, v0

    .line 696
    .line 697
    const/16 v0, 0x4000

    .line 698
    .line 699
    invoke-static {v3, v1, v10, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v10

    .line 703
    move-object/from16 v30, v2

    .line 704
    .line 705
    const-string v2, "status.json"

    .line 706
    .line 707
    invoke-static {v3, v1, v2, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 708
    .line 709
    .line 710
    move-result-object v0

    .line 711
    const-string v2, "vivo.sm31.failed"

    .line 712
    .line 713
    move-object/from16 v31, v0

    .line 714
    .line 715
    const/16 v0, 0x1000

    .line 716
    .line 717
    invoke-static {v3, v1, v2, v0}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object v0

    .line 721
    const-string v2, "data.policy"

    .line 722
    .line 723
    move-object/from16 v20, v4

    .line 724
    .line 725
    const/16 v4, 0x20

    .line 726
    .line 727
    invoke-static {v3, v1, v2, v4}, Lcom/xuannguyen/cmtoppo/core/SessionLedger;->scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v2

    .line 731
    if-eqz v2, :cond_2ef

    .line 732
    .line 733
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 734
    .line 735
    .line 736
    move-result-object v2

    .line 737
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v2

    .line 741
    move-object/from16 v16, v2

    .line 742
    .line 743
    :goto_2e6
    move-object/from16 v18, v9

    .line 744
    .line 745
    move-object/from16 v9, v20

    .line 746
    .line 747
    move-object/from16 v20, v24

    .line 748
    .line 749
    move-object/from16 v24, v0

    .line 750
    .line 751
    goto :goto_2f2

    .line 752
    :cond_2ef
    const/16 v16, 0x0

    .line 753
    .line 754
    goto :goto_2e6

    .line 755
    :goto_2f2
    new-instance v0, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;

    .line 756
    .line 757
    const/4 v2, 0x1

    .line 758
    move-object/from16 v4, v19

    .line 759
    .line 760
    move-object/from16 v19, v28

    .line 761
    .line 762
    move-object/from16 v28, v6

    .line 763
    .line 764
    move-object v6, v14

    .line 765
    move-object v14, v8

    .line 766
    move-object v8, v7

    .line 767
    move-object v7, v5

    .line 768
    move-object/from16 v5, v21

    .line 769
    .line 770
    move-object/from16 v21, v30

    .line 771
    .line 772
    move-object/from16 v30, v16

    .line 773
    .line 774
    move-object/from16 v16, v22

    .line 775
    .line 776
    move-object/from16 v22, v10

    .line 777
    .line 778
    move-object/from16 v10, v17

    .line 779
    .line 780
    move-object/from16 v17, v11

    .line 781
    .line 782
    move/from16 v11, v23

    .line 783
    .line 784
    move-object/from16 v23, v31

    .line 785
    .line 786
    invoke-direct/range {v0 .. v30}, Lcom/xuannguyen/cmtoppo/core/RawJobDiskFacts;-><init>(Ljava/io/File;ZLjava/util/Map;Lcom/xuannguyen/cmtoppo/core/LeaseProof;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 787
    .line 788
    .line 789
    return-object v0
.end method

.method public static final scanDiskFacts$readIfPresent(Ljava/util/LinkedHashMap;Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;
    .registers 11

    .line 1
    invoke-virtual {p0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p0, :cond_a

    .line 9
    .line 10
    goto :goto_22

    .line 11
    :cond_a
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->kind:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 12
    .line 13
    sget-object v2, Lcom/xuannguyen/cmtoppo/core/EntryKind;->REGULAR:Lcom/xuannguyen/cmtoppo/core/EntryKind;

    .line 14
    .line 15
    if-ne v1, v2, :cond_22

    .line 16
    .line 17
    int-to-long v1, p3

    .line 18
    iget-wide v3, p0, Lcom/xuannguyen/cmtoppo/core/DiskEntryMeta;->size:J

    .line 19
    .line 20
    const-wide/16 v5, 0x1

    .line 21
    .line 22
    cmp-long p0, v5, v3

    .line 23
    .line 24
    if-gtz p0, :cond_22

    .line 25
    .line 26
    cmp-long p0, v3, v1

    .line 27
    .line 28
    if-gtz p0, :cond_22

    .line 29
    .line 30
    invoke-static {p1, p2, p3}, Lkotlin/TuplesKt;->readBoundedText(Ljava/io/File;Ljava/lang/String;I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_22
    :goto_22
    return-object v0
.end method

###### Class com.xuannguyen.cmtoppo.core.SessionLedger.ParsedLeaseWire (com.xuannguyen.cmtoppo.core.SessionLedger$ParsedLeaseWire)
.class public final Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public bootStamp:Ljava/lang/String;

.field public phase:Ljava/lang/String;

.field public pid:I

.field public profileHash:Ljava/lang/String;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 4

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_33

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;

    .line 5
    .line 6
    if-nez v0, :cond_8

    .line 7
    .line 8
    goto :goto_31

    .line 9
    :cond_8
    check-cast p1, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->profileHash:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->profileHash:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_15

    .line 20
    .line 21
    goto :goto_31

    .line 22
    :cond_15
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->phase:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->phase:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_20

    .line 31
    .line 32
    goto :goto_31

    .line 33
    :cond_20
    iget v0, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->pid:I

    .line 34
    .line 35
    iget v1, p1, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->pid:I

    .line 36
    .line 37
    if-eq v0, v1, :cond_27

    .line 38
    .line 39
    goto :goto_31

    .line 40
    :cond_27
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->bootStamp:Ljava/lang/String;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->bootStamp:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_33

    .line 49
    .line 50
    :goto_31
    const/4 p0, 0x0

    .line 51
    return p0

    .line 52
    :cond_33
    :goto_33
    const/4 p0, 0x1

    .line 53
    return p0
.end method

.method public final hashCode()I
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->profileHash:Ljava/lang/String;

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
    iget-object v2, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->phase:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(IILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->pid:I

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(III)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->bootStamp:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, v0

    .line 29
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 7

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->profileHash:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->phase:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->pid:I

    .line 6
    .line 7
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/core/SessionLedger$ParsedLeaseWire;->bootStamp:Ljava/lang/String;

    .line 8
    .line 9
    const-string v3, ", phase="

    .line 10
    .line 11
    const-string v4, ", pid="

    .line 12
    .line 13
    const-string v5, "ParsedLeaseWire(profileHash="

    .line 14
    .line 15
    invoke-static {v5, v0, v3, v1, v4}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ", bootStamp="

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, ")"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method
