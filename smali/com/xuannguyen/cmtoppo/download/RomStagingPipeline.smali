###### Class com.xuannguyen.cmtoppo.download.RomStagingPipeline (com.xuannguyen.cmtoppo.download.RomStagingPipeline)
.class public final Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public volatile aborted:Z

.field public volatile activeScheduler:Landroidx/compose/ui/graphics/vector/DrawCache;

.field public final connectMs:I

.field public final connections:I

.field public final etagLock:Ljava/lang/Object;

.field public final maxChunkRetries:I

.field public final mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

.field public final nowMs:Lkotlin/jvm/functions/Function0;

.field public final open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

.field public volatile primaryEtag:Ljava/lang/String;

.field public final readMs:I


# direct methods
.method public constructor <init>(IIII)V
    .registers 7

    .line 1
    and-int/lit8 p4, p4, 0x10

    .line 2
    .line 3
    if-eqz p4, :cond_6

    .line 4
    .line 5
    const/4 p4, 0x4

    .line 6
    goto :goto_7

    .line 7
    :cond_6
    const/4 p4, 0x0

    .line 8
    :goto_7
    new-instance v0, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda3;

    .line 9
    .line 10
    const/16 v1, 0x1b

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lcom/xuannguyen/cmtoppo/MainViewModel$$ExternalSyntheticLambda3;-><init>(B)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->connections:I

    .line 19
    .line 20
    iput p4, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->maxChunkRetries:I

    .line 21
    .line 22
    iput p2, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->connectMs:I

    .line 23
    .line 24
    iput p3, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->readMs:I

    .line 25
    .line 26
    iput-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->nowMs:Lkotlin/jvm/functions/Function0;

    .line 27
    .line 28
    invoke-static {}, Ljava/util/concurrent/ConcurrentHashMap;->newKeySet()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 33
    .line 34
    new-instance p1, Ljava/lang/Object;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->etagLock:Ljava/lang/Object;

    .line 40
    .line 41
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 42
    .line 43
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 47
    .line 48
    return-void
.end method

.method public static download$default(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/util/List;Ljava/io/File;JLjava/io/File;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/collections/builders/SetBuilder;Ljava/lang/String;I)Lcom/xuannguyen/cmtoppo/download/TransferResult;
    .registers 36

    move-object/from16 v2, p0

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-wide/from16 v8, p3

    move-object/from16 v3, p5

    move-object/from16 v4, p7

    move/from16 v5, p11

    const/4 v6, 0x0

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    and-int/lit16 v10, v5, 0x80

    const/4 v11, 0x0

    if-eqz v10, :cond_1a

    move-object v10, v11

    goto :goto_1c

    :cond_1a
    move-object/from16 v10, p9

    :goto_1c
    and-int/lit16 v12, v5, 0x100

    if-eqz v12, :cond_22

    move-object v12, v11

    goto :goto_24

    :cond_22
    move-object/from16 v12, p10

    :goto_24
    and-int/lit16 v5, v5, 0x200

    if-eqz v5, :cond_29

    move-object v7, v11

    .line 1
    :cond_29
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_4a2

    if-eqz v10, :cond_6e

    .line 2
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_35
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_6e

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/net/URL;

    .line 3
    sget-object v14, Lcom/xuannguyen/cmtoppo/download/DownloadState;->HOST_LABEL_RE:Lkotlin/text/Regex;

    invoke-virtual {v13}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v13, v10, v12}, Lkotlin/UnsignedKt;->validDownloadUrl(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_51

    goto :goto_35

    .line 4
    :cond_51
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;

    const/16 v1, 0x193

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const v2, 0x7f0b013b

    invoke-static {v2, v1}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    move-result-object v1

    .line 5
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/UiText;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput-object v1, v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 6
    throw v0

    .line 7
    :cond_6e
    invoke-interface/range {p6 .. p6}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    iput-boolean v6, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 9
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->clear()V

    .line 10
    iget-object v5, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 11
    iput-object v11, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->primaryEtag:Ljava/lang/String;

    if-eqz v7, :cond_86

    .line 12
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_88

    :cond_86
    iget v5, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->maxChunkRetries:I

    :goto_88
    if-gez v5, :cond_8c

    move v12, v6

    goto :goto_8d

    :cond_8c
    move v12, v5

    .line 13
    :goto_8d
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/io/File;->mkdirs()Z

    .line 14
    iget v5, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->connections:I

    invoke-static {v3, v1, v8, v9, v5}, Lkotlin/ResultKt;->loadState$app(Ljava/io/File;Ljava/io/File;JI)Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;

    move-result-object v5

    .line 15
    new-instance v7, Landroidx/compose/ui/graphics/vector/DrawCache;

    if-eqz v5, :cond_a4

    .line 16
    iget-object v10, v5, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->chunks:Ljava/util/List;

    goto :goto_a5

    :cond_a4
    move-object v10, v11

    .line 17
    :goto_a5
    iget v13, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->connections:I

    .line 18
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-wide v8, v7, Landroidx/compose/ui/graphics/vector/DrawCache;->size:J

    .line 20
    new-instance v14, Ljava/lang/Object;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    iput-object v14, v7, Landroidx/compose/ui/graphics/vector/DrawCache;->mCachedImage:Ljava/lang/Object;

    const-wide/16 v14, 0x0

    if-nez v10, :cond_bb

    .line 21
    invoke-static {v13, v14, v15, v8, v9}, Lkotlin/TuplesKt;->split(IJJ)Ljava/util/List;

    move-result-object v10

    :cond_bb
    iput-object v10, v7, Landroidx/compose/ui/graphics/vector/DrawCache;->cachedCanvas:Ljava/lang/Object;

    .line 22
    new-instance v13, Lkotlin/collections/ArrayDeque;

    invoke-direct {v13}, Lkotlin/collections/ArrayDeque;-><init>()V

    iput-object v13, v7, Landroidx/compose/ui/graphics/vector/DrawCache;->cacheScope:Ljava/lang/Object;

    .line 23
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_c8
    :goto_c8
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_e6

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/xuannguyen/cmtoppo/download/RangeChunk;

    .line 24
    invoke-virtual {v13}, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->isComplete()Z

    move-result v16

    if-nez v16, :cond_c8

    move-object/from16 v16, v11

    iget-object v11, v7, Landroidx/compose/ui/graphics/vector/DrawCache;->cacheScope:Ljava/lang/Object;

    check-cast v11, Lkotlin/collections/ArrayDeque;

    invoke-virtual {v11, v13}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    move-object/from16 v11, v16

    goto :goto_c8

    :cond_e6
    move-object/from16 v16, v11

    .line 25
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 26
    iput-object v7, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->activeScheduler:Landroidx/compose/ui/graphics/vector/DrawCache;

    .line 27
    new-instance v10, Landroidx/emoji2/text/EmojiProcessor;

    .line 28
    iget-object v11, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->nowMs:Lkotlin/jvm/functions/Function0;

    .line 29
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object v11, v10, Landroidx/emoji2/text/EmojiProcessor;->mSpanFactory:Ljava/lang/Object;

    .line 31
    new-instance v11, Ljava/lang/Object;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    iput-object v11, v10, Landroidx/emoji2/text/EmojiProcessor;->mMetadataRepo:Ljava/lang/Object;

    .line 32
    new-instance v11, Ljava/util/HashSet;

    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    .line 33
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 34
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_10b
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_128

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    .line 35
    move-object v15, v14

    check-cast v15, Ljava/net/URL;

    .line 36
    invoke-virtual {v15}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v15

    .line 37
    invoke-virtual {v11, v15}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_125

    .line 38
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_125
    const-wide/16 v14, 0x0

    goto :goto_10b

    .line 39
    :cond_128
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_49a

    .line 40
    new-instance v11, Ljava/util/ArrayList;

    invoke-static {v13}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v14

    invoke-direct {v11, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 41
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v14

    move v15, v6

    :goto_13c
    if-ge v6, v14, :cond_16d

    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v18

    add-int/lit8 v6, v6, 0x1

    add-int/lit8 v19, v15, 0x1

    if-ltz v15, :cond_169

    move/from16 p11, v6

    .line 42
    move-object/from16 v6, v18

    check-cast v6, Ljava/net/URL;

    move/from16 v18, v12

    .line 43
    new-instance v12, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;

    .line 44
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    iput v15, v12, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->index:I

    iput-object v6, v12, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->url:Ljava/net/URL;

    .line 46
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 47
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v6, p11

    move/from16 v12, v18

    move/from16 v15, v19

    goto :goto_13c

    :cond_169
    invoke-static {}, Lkotlin/UnsignedKt;->throwIndexOverflow()V

    throw v16

    :cond_16d
    move/from16 v18, v12

    .line 48
    iput-object v11, v10, Landroidx/emoji2/text/EmojiProcessor;->mGlyphChecker:Ljava/lang/Object;

    .line 49
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    if-eqz v5, :cond_1ad

    .line 50
    iget-object v6, v5, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->primaryEtag:Ljava/lang/String;

    .line 51
    iput-object v6, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->primaryEtag:Ljava/lang/String;

    .line 52
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 53
    iget-object v11, v5, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->mirrorEtags:Ljava/util/Map;

    .line 54
    invoke-virtual {v6, v11}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    .line 55
    iget-object v6, v5, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->primaryEtag:Ljava/lang/String;

    .line 56
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_1ad

    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    const/4 v11, 0x0

    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/net/URL;

    invoke-virtual {v12}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v6, v12}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1ad

    .line 57
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/net/URL;

    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v0

    .line 58
    iget-object v11, v5, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->primaryEtag:Ljava/lang/String;

    .line 59
    invoke-virtual {v6, v0, v11}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1ad
    if-nez v5, :cond_1d4

    .line 60
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 61
    new-instance v5, Ljava/io/RandomAccessFile;

    const-string v0, "rw"

    invoke-direct {v5, v1, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const-wide/16 v11, 0x0

    :try_start_1bb
    invoke-virtual {v5, v11, v12}, Ljava/io/RandomAccessFile;->setLength(J)V

    invoke-virtual {v5, v8, v9}, Ljava/io/RandomAccessFile;->setLength(J)V

    invoke-virtual {v5}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_1c8
    .catchall {:try_start_1bb .. :try_end_1c8} :catchall_1cc

    .line 62
    invoke-virtual {v5}, Ljava/io/RandomAccessFile;->close()V

    goto :goto_1fb

    :catchall_1cc
    move-exception v0

    move-object v1, v0

    .line 63
    :try_start_1ce
    throw v1
    :try_end_1cf
    .catchall {:try_start_1ce .. :try_end_1cf} :catchall_1cf

    :catchall_1cf
    move-exception v0

    invoke-static {v5, v1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    :cond_1d4
    const-wide/16 v11, 0x0

    .line 64
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/vector/DrawCache;->snapshotPositions()Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v2, v3, v0}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$saveState(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/io/File;Ljava/util/ArrayList;)V

    .line 65
    invoke-virtual {v1}, Ljava/io/File;->length()J

    move-result-wide v5

    cmp-long v0, v5, v8

    if-gez v0, :cond_1fb

    new-instance v5, Ljava/io/RandomAccessFile;

    const-string v0, "rw"

    invoke-direct {v5, v1, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    :try_start_1ec
    invoke-virtual {v5, v8, v9}, Ljava/io/RandomAccessFile;->setLength(J)V
    :try_end_1ef
    .catchall {:try_start_1ec .. :try_end_1ef} :catchall_1f3

    .line 66
    invoke-virtual {v5}, Ljava/io/RandomAccessFile;->close()V

    goto :goto_1fb

    :catchall_1f3
    move-exception v0

    move-object v1, v0

    .line 67
    :try_start_1f5
    throw v1
    :try_end_1f6
    .catchall {:try_start_1f5 .. :try_end_1f6} :catchall_1f6

    :catchall_1f6
    move-exception v0

    invoke-static {v5, v1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    .line 68
    :cond_1fb
    :goto_1fb
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/vector/DrawCache;->allComplete()Z

    move-result v0

    if-eqz v0, :cond_22c

    .line 69
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {v4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v5, v16

    .line 70
    iput-object v5, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->activeScheduler:Landroidx/compose/ui/graphics/vector/DrawCache;

    .line 71
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/TransferResult;

    .line 72
    iget-object v1, v7, Landroidx/compose/ui/graphics/vector/DrawCache;->cachedCanvas:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    .line 73
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    .line 74
    invoke-virtual {v10}, Landroidx/emoji2/text/EmojiProcessor;->snapshot()Ljava/util/ArrayList;

    move-result-object v3

    const/4 v4, 0x0

    move-object/from16 p5, v0

    move/from16 p9, v1

    move/from16 p10, v2

    move-object/from16 p11, v3

    move/from16 p8, v4

    move-wide/from16 p6, v8

    .line 75
    invoke-direct/range {p5 .. p11}, Lcom/xuannguyen/cmtoppo/download/TransferResult;-><init>(JIIILjava/util/ArrayList;)V

    return-object v0

    :cond_22c
    move-object/from16 v5, v16

    .line 76
    new-instance v6, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v6}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 77
    new-instance v13, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v13}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 78
    new-instance v8, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v9, 0x0

    invoke-direct {v8, v9}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    move-wide v14, v11

    .line 79
    new-instance v11, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v11, v9}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 80
    new-instance v5, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v5, v9}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    move-wide/from16 v19, v14

    .line 81
    new-instance v14, Ljava/lang/Object;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 82
    new-instance v15, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v7}, Landroidx/compose/ui/graphics/vector/DrawCache;->downloadedBytes()J

    move-result-wide v0

    invoke-direct {v15, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 83
    new-instance v1, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3

    invoke-direct {v1, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 84
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    move-result-object v0

    sget-object v3, Ljava/nio/file/StandardOpenOption;->WRITE:Ljava/nio/file/StandardOpenOption;

    filled-new-array {v3}, [Ljava/nio/file/OpenOption;

    move-result-object v3

    invoke-static {v0, v3}, Ljava/nio/channels/FileChannel;->open(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/nio/channels/FileChannel;

    move-result-object v3

    .line 85
    :try_start_270
    iget v0, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->connections:I

    const/4 v4, 0x1

    if-ge v0, v4, :cond_276

    move v0, v4

    .line 86
    :cond_276
    iget-object v9, v7, Landroidx/compose/ui/graphics/vector/DrawCache;->mCachedImage:Ljava/lang/Object;

    monitor-enter v9
    :try_end_279
    .catchall {:try_start_270 .. :try_end_279} :catchall_30f

    :try_start_279
    iget-object v12, v7, Landroidx/compose/ui/graphics/vector/DrawCache;->cacheScope:Ljava/lang/Object;

    check-cast v12, Lkotlin/collections/ArrayDeque;

    .line 87
    iget v12, v12, Lkotlin/collections/ArrayDeque;->size:I
    :try_end_27f
    .catchall {:try_start_279 .. :try_end_27f} :catchall_490

    .line 88
    :try_start_27f
    monitor-exit v9

    if-ge v12, v4, :cond_283

    goto :goto_284

    :cond_283
    move v4, v12

    .line 89
    :goto_284
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    move-result v0

    const/4 v9, 0x0

    .line 90
    invoke-static {v9, v0}, Lkotlin/UnsignedKt;->until(II)Lkotlin/ranges/IntRange;

    move-result-object v0

    .line 91
    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    move-result v12

    invoke-direct {v4, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 92
    invoke-virtual {v0}, Lkotlin/ranges/IntProgression;->iterator()Ljava/util/Iterator;

    move-result-object v21

    :goto_29a
    move-object/from16 v0, v21

    check-cast v0, Lkotlin/ranges/IntProgressionIterator;

    .line 93
    iget-boolean v0, v0, Lkotlin/ranges/IntProgressionIterator;->hasNext:Z

    if-eqz v0, :cond_312

    .line 94
    move-object/from16 v0, v21

    check-cast v0, Lkotlin/ranges/IntProgressionIterator;

    invoke-virtual {v0}, Lkotlin/ranges/IntProgressionIterator;->nextInt()I

    move-result v0

    .line 95
    new-instance v12, Ljava/lang/Thread;
    :try_end_2ac
    .catchall {:try_start_27f .. :try_end_2ac} :catchall_30f

    move-object/from16 v17, v4

    move-object v4, v10

    move-object v10, v3

    move-object v3, v7

    move v7, v0

    .line 96
    :try_start_2b2
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;

    move-object/from16 v16, v1

    move-object v1, v2

    move-object v2, v6

    move-object/from16 v23, v12

    move-object/from16 v22, v17

    move/from16 v12, v18

    move-object/from16 v18, p5

    move-object/from16 v6, p8

    move-object/from16 v17, v8

    move-wide/from16 v8, p3

    invoke-direct/range {v0 .. v18}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;-><init>(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/compose/ui/graphics/vector/DrawCache;Landroidx/emoji2/text/EmojiProcessor;Ljava/util/concurrent/atomic/AtomicInteger;Lkotlin/jvm/functions/Function1;IJLjava/nio/channels/FileChannel;Ljava/util/concurrent/atomic/AtomicInteger;ILjava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/io/File;)V
    :try_end_2c9
    .catchall {:try_start_2b2 .. :try_end_2c9} :catchall_30c

    move-object v6, v10

    move-object v1, v14

    move-object v10, v4

    move-object v14, v11

    move-object v4, v15

    move-object v11, v2

    move-object v15, v5

    move-object/from16 v5, v16

    move-object v2, v0

    move v0, v7

    move-object/from16 v7, v17

    :try_start_2d6
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "cmt-rom-worker-"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v8, v23

    .line 97
    invoke-direct {v8, v2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 98
    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    move-object/from16 v2, v22

    .line 99
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2f4
    .catchall {:try_start_2d6 .. :try_end_2f4} :catchall_308

    move-object v8, v7

    move/from16 v18, v12

    const/4 v9, 0x0

    const/16 v16, 0x0

    const-wide/16 v19, 0x0

    move-object v7, v3

    move-object v3, v6

    move-object v6, v11

    move-object v11, v14

    move-object v14, v1

    move-object v1, v5

    move-object v5, v15

    move-object v15, v4

    move-object v4, v2

    move-object/from16 v2, p0

    goto :goto_29a

    :catchall_308
    move-exception v0

    :goto_309
    move-object v1, v0

    goto/16 :goto_494

    :catchall_30c
    move-exception v0

    move-object v6, v10

    goto :goto_309

    :catchall_30f
    move-exception v0

    move-object v6, v3

    goto :goto_309

    :cond_312
    move-object v2, v4

    move-object v4, v15

    move-object v15, v5

    move-object v5, v1

    move-object v1, v14

    move-object v14, v11

    move-object v11, v6

    move-object v6, v3

    move-object v3, v7

    move-object v7, v8

    .line 100
    :goto_31c
    :try_start_31c
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_329

    :cond_322
    move-object/from16 v12, p7

    move-object/from16 p1, v13

    move-object v13, v2

    goto/16 :goto_3ac

    .line 101
    :cond_329
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0
    :try_end_32d
    .catchall {:try_start_31c .. :try_end_32d} :catchall_34f

    const/4 v8, 0x0

    :goto_32e
    if-ge v8, v0, :cond_322

    :try_start_330
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    add-int/lit8 v8, v8, 0x1

    check-cast v9, Ljava/lang/Thread;

    .line 102
    invoke-virtual {v9}, Ljava/lang/Thread;->isAlive()Z

    move-result v9
    :try_end_33c
    .catchall {:try_start_330 .. :try_end_33c} :catchall_3a4

    if-eqz v9, :cond_3a7

    .line 103
    :try_start_33e
    invoke-interface/range {p6 .. p6}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_341
    .catchall {:try_start_33e .. :try_end_341} :catchall_343

    const/4 v12, 0x0

    goto :goto_356

    :catchall_343
    move-exception v0

    const/4 v12, 0x0

    .line 104
    :try_start_345
    invoke-virtual {v11, v12, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0
    :try_end_349
    .catchall {:try_start_345 .. :try_end_349} :catchall_3a4

    if-eqz v0, :cond_356

    :try_start_34b
    invoke-virtual/range {p0 .. p0}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->disconnect()V
    :try_end_34e
    .catchall {:try_start_34b .. :try_end_34e} :catchall_34f

    goto :goto_356

    :catchall_34f
    move-exception v0

    const/4 v9, 0x0

    move-object v13, v2

    :goto_352
    move-object/from16 v2, p0

    goto/16 :goto_469

    .line 105
    :cond_356
    :goto_356
    :try_start_356
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0
    :try_end_35a
    .catchall {:try_start_356 .. :try_end_35a} :catchall_3a4

    const/4 v8, 0x0

    :cond_35b
    if-ge v8, v0, :cond_36e

    :try_start_35d
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v16, v9

    check-cast v16, Ljava/lang/Thread;

    .line 106
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Thread;->isAlive()Z

    move-result v16
    :try_end_36b
    .catchall {:try_start_35d .. :try_end_36b} :catchall_34f

    if-eqz v16, :cond_35b

    goto :goto_36f

    :cond_36e
    move-object v9, v12

    :goto_36f
    :try_start_36f
    check-cast v9, Ljava/lang/Thread;
    :try_end_371
    .catchall {:try_start_36f .. :try_end_371} :catchall_3a4

    if-eqz v9, :cond_37b

    move-object/from16 p1, v13

    const-wide/16 v12, 0x96

    :try_start_377
    invoke-virtual {v9, v12, v13}, Ljava/lang/Thread;->join(J)V
    :try_end_37a
    .catchall {:try_start_377 .. :try_end_37a} :catchall_34f

    goto :goto_37d

    :cond_37b
    move-object/from16 p1, v13

    .line 107
    :goto_37d
    :try_start_37d
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0
    :try_end_381
    .catchall {:try_start_37d .. :try_end_381} :catchall_3a4

    if-nez v0, :cond_391

    :try_start_383
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/vector/DrawCache;->downloadedBytes()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    move-object/from16 v12, p7

    invoke-interface {v12, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_390
    .catchall {:try_start_383 .. :try_end_390} :catchall_34f

    goto :goto_393

    :cond_391
    move-object/from16 v12, p7

    :goto_393
    const/4 v9, 0x0

    move-object/from16 v8, p5

    move-object v13, v2

    move-object/from16 v2, p0

    .line 108
    :try_start_399
    invoke-static/range {v1 .. v9}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$lambda$18$checkpoint(Ljava/lang/Object;Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Landroidx/compose/ui/graphics/vector/DrawCache;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Ljava/nio/channels/FileChannel;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/io/File;Z)V
    :try_end_39c
    .catchall {:try_start_399 .. :try_end_39c} :catchall_3a1

    move-object v2, v13

    move-object/from16 v13, p1

    goto/16 :goto_31c

    :catchall_3a1
    move-exception v0

    :goto_3a2
    const/4 v9, 0x0

    goto :goto_352

    :catchall_3a4
    move-exception v0

    move-object v13, v2

    goto :goto_3a2

    :cond_3a7
    move-object/from16 v12, p7

    move-object/from16 p1, v13

    goto :goto_32e

    .line 109
    :goto_3ac
    :try_start_3ac
    invoke-virtual/range {p0 .. p0}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->disconnect()V

    .line 110
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v2, 0x0

    :goto_3b4
    if-ge v2, v0, :cond_3c2

    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    add-int/lit8 v2, v2, 0x1

    check-cast v8, Ljava/lang/Thread;

    .line 111
    invoke-virtual {v8}, Ljava/lang/Thread;->join()V

    goto :goto_3b4

    .line 112
    :cond_3c2
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed;

    if-nez v0, :cond_3d4

    const/4 v9, 0x1

    move-object/from16 v2, p0

    move-object/from16 v8, p5

    .line 113
    invoke-static/range {v1 .. v9}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$lambda$18$checkpoint(Ljava/lang/Object;Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Landroidx/compose/ui/graphics/vector/DrawCache;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Ljava/nio/channels/FileChannel;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/io/File;Z)V

    :goto_3d2
    const/4 v5, 0x0

    goto :goto_3d7

    :cond_3d4
    move-object/from16 v2, p0

    goto :goto_3d2

    .line 114
    :goto_3d7
    iput-object v5, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->activeScheduler:Landroidx/compose/ui/graphics/vector/DrawCache;
    :try_end_3d9
    .catchall {:try_start_3ac .. :try_end_3d9} :catchall_308

    .line 115
    invoke-static {v6, v5}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 116
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_41d

    .line 117
    instance-of v1, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed;

    if-eqz v1, :cond_41c

    .line 118
    invoke-virtual/range {p5 .. p5}, Ljava/io/File;->delete()Z

    .line 119
    new-instance v1, Ljava/io/RandomAccessFile;

    const-string v0, "rw"

    move-object/from16 v2, p2

    invoke-direct {v1, v2, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const-wide/16 v11, 0x0

    :try_start_3f6
    invoke-virtual {v1, v11, v12}, Ljava/io/RandomAccessFile;->setLength(J)V

    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_400
    .catchall {:try_start_3f6 .. :try_end_400} :catchall_414

    .line 120
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->close()V

    .line 121
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;

    const v1, 0x7f0b0136

    const/4 v9, 0x0

    new-array v2, v9, [Ljava/lang/Object;

    invoke-static {v1, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    move-result-object v1

    const/4 v5, 0x0

    .line 122
    invoke-direct {v0, v1, v5}, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;-><init>(Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/Long;)V

    .line 123
    throw v0

    :catchall_414
    move-exception v0

    move-object v2, v0

    .line 124
    :try_start_416
    throw v2
    :try_end_417
    .catchall {:try_start_416 .. :try_end_417} :catchall_417

    :catchall_417
    move-exception v0

    invoke-static {v1, v2}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    .line 125
    :cond_41c
    throw v0

    :cond_41d
    const/4 v9, 0x0

    .line 126
    invoke-interface/range {p6 .. p6}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 127
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/vector/DrawCache;->allComplete()Z

    move-result v0

    if-nez v0, :cond_440

    .line 128
    invoke-virtual/range {p1 .. p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_430

    throw v0

    .line 129
    :cond_430
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;

    const v1, 0x7f0b0137

    new-array v2, v9, [Ljava/lang/Object;

    invoke-static {v1, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    move-result-object v1

    const/4 v5, 0x0

    .line 130
    invoke-direct {v0, v1, v5}, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;-><init>(Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/Long;)V

    .line 131
    throw v0

    .line 132
    :cond_440
    invoke-static/range {p3 .. p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {v12, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/TransferResult;

    .line 134
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v1

    .line 135
    invoke-virtual {v14}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v2

    .line 136
    invoke-virtual {v15}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v3

    .line 137
    invoke-virtual {v10}, Landroidx/emoji2/text/EmojiProcessor;->snapshot()Ljava/util/ArrayList;

    move-result-object v4

    move-wide/from16 p6, p3

    move-object/from16 p5, v0

    move/from16 p8, v1

    move/from16 p9, v2

    move/from16 p10, v3

    move-object/from16 p11, v4

    .line 138
    invoke-direct/range {p5 .. p11}, Lcom/xuannguyen/cmtoppo/download/TransferResult;-><init>(JIIILjava/util/ArrayList;)V

    return-object v0

    .line 139
    :goto_469
    :try_start_469
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->disconnect()V

    .line 140
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v8

    :goto_470
    if-ge v9, v8, :cond_47e

    invoke-virtual {v13, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    add-int/lit8 v9, v9, 0x1

    check-cast v10, Ljava/lang/Thread;

    .line 141
    invoke-virtual {v10}, Ljava/lang/Thread;->join()V

    goto :goto_470

    .line 142
    :cond_47e
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v8

    instance-of v8, v8, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed;

    if-nez v8, :cond_48c

    const/4 v9, 0x1

    move-object/from16 v8, p5

    .line 143
    invoke-static/range {v1 .. v9}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$lambda$18$checkpoint(Ljava/lang/Object;Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Landroidx/compose/ui/graphics/vector/DrawCache;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Ljava/nio/channels/FileChannel;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/io/File;Z)V

    :cond_48c
    const/4 v5, 0x0

    .line 144
    iput-object v5, v2, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->activeScheduler:Landroidx/compose/ui/graphics/vector/DrawCache;

    throw v0

    :catchall_490
    move-exception v0

    move-object v6, v3

    .line 145
    monitor-exit v9

    throw v0
    :try_end_494
    .catchall {:try_start_469 .. :try_end_494} :catchall_308

    .line 146
    :goto_494
    :try_start_494
    throw v1
    :try_end_495
    .catchall {:try_start_494 .. :try_end_495} :catchall_495

    :catchall_495
    move-exception v0

    invoke-static {v6, v1}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    .line 147
    :cond_49a
    const-string v0, "MirrorSelector requires at least one URL"

    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    const/16 v16, 0x0

    return-object v16

    :cond_4a2
    move-object/from16 v16, v11

    .line 148
    const-string v0, "At least one ROM mirror URL is required"

    invoke-static {v0}, Lokhttp3/internal/Util$$ExternalSyntheticLambda2;->m(Ljava/lang/String;)V

    return-object v16
.end method

.method public static final download$lambda$18$checkpoint(Ljava/lang/Object;Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Landroidx/compose/ui/graphics/vector/DrawCache;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Ljava/nio/channels/FileChannel;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/io/File;Z)V
    .registers 21

    .line 1
    monitor-enter p0

    .line 2
    :try_start_1
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->primaryEtag:Ljava/lang/String;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-nez v0, :cond_3b

    .line 6
    .line 7
    iget-object v0, p1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    check-cast v0, Ljava/lang/Iterable;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_37

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    move-object v3, v2

    .line 33
    check-cast v3, Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-nez v4, :cond_15

    .line 43
    .line 44
    const-string v4, "W/"

    .line 45
    .line 46
    invoke-static {v3, v4, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_15

    .line 51
    .line 52
    goto :goto_38

    .line 53
    :catchall_34
    move-exception v0

    .line 54
    move-object p1, v0

    .line 55
    goto :goto_87

    .line 56
    :cond_37
    const/4 v2, 0x0

    .line 57
    :goto_38
    move-object v0, v2

    .line 58
    check-cast v0, Ljava/lang/String;

    .line 59
    .line 60
    :cond_3b
    if-eqz v0, :cond_85

    .line 61
    .line 62
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 63
    .line 64
    .line 65
    move-result-wide v2

    .line 66
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/vector/DrawCache;->downloadedBytes()J

    .line 67
    .line 68
    .line 69
    move-result-wide v4

    .line 70
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 71
    .line 72
    .line 73
    move-result-wide v6

    .line 74
    sub-long v6, v4, v6

    .line 75
    .line 76
    const-wide/16 v8, 0x0

    .line 77
    .line 78
    cmp-long v0, v6, v8

    .line 79
    .line 80
    if-gez v0, :cond_52

    .line 81
    .line 82
    move-wide v6, v8

    .line 83
    :cond_52
    invoke-virtual/range {p4 .. p4}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 84
    .line 85
    .line 86
    move-result-wide v8

    .line 87
    sub-long v8, v2, v8

    .line 88
    .line 89
    const-wide/32 v10, 0xf4240

    .line 90
    .line 91
    .line 92
    div-long/2addr v8, v10

    .line 93
    if-nez p8, :cond_6c

    .line 94
    .line 95
    const-wide/32 v10, 0x1000000

    .line 96
    .line 97
    .line 98
    cmp-long v0, v6, v10

    .line 99
    .line 100
    if-gez v0, :cond_6c

    .line 101
    .line 102
    const-wide/16 v6, 0x3a98

    .line 103
    .line 104
    cmp-long v0, v8, v6

    .line 105
    .line 106
    if-gez v0, :cond_6c

    .line 107
    .line 108
    goto :goto_85

    .line 109
    :cond_6c
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/vector/DrawCache;->snapshotPositions()Ljava/util/ArrayList;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    move-object/from16 v0, p5

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/nio/channels/FileChannel;->force(Z)V

    .line 116
    .line 117
    .line 118
    invoke-virtual/range {p6 .. p6}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 119
    .line 120
    .line 121
    move-object/from16 v0, p7

    .line 122
    .line 123
    invoke-static {p1, v0, p2}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$saveState(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/io/File;Ljava/util/ArrayList;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p3, v4, v5}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 127
    .line 128
    .line 129
    move-object/from16 p1, p4

    .line 130
    .line 131
    invoke-virtual {p1, v2, v3}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V
    :try_end_85
    .catchall {:try_start_1 .. :try_end_85} :catchall_34

    .line 132
    .line 133
    .line 134
    :cond_85
    :goto_85
    monitor-exit p0

    .line 135
    return-void

    .line 136
    :goto_87
    monitor-exit p0

    .line 137
    throw p1
.end method

.method public static final download$lambda$18$sleepInterruptible(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/util/concurrent/atomic/AtomicReference;J)V
    .registers 8

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->nowMs:Lkotlin/jvm/functions/Function0;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    add-long/2addr v0, p2

    .line 14
    :goto_d
    iget-boolean p2, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 15
    .line 16
    if-nez p2, :cond_3c

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_3c

    .line 23
    .line 24
    iget-object p2, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->nowMs:Lkotlin/jvm/functions/Function0;

    .line 25
    .line 26
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 33
    .line 34
    .line 35
    move-result-wide p2

    .line 36
    sub-long p2, v0, p2

    .line 37
    .line 38
    const-wide/16 v2, 0x0

    .line 39
    .line 40
    cmp-long v2, p2, v2

    .line 41
    .line 42
    if-lez v2, :cond_3c

    .line 43
    .line 44
    const-wide/16 v2, 0x32

    .line 45
    .line 46
    :try_start_2d
    invoke-static {p2, p3, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 47
    .line 48
    .line 49
    move-result-wide p2

    .line 50
    invoke-static {p2, p3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_34
    .catch Ljava/lang/InterruptedException; {:try_start_2d .. :try_end_34} :catch_35

    .line 51
    .line 52
    .line 53
    goto :goto_d

    .line 54
    :catch_35
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 59
    .line 60
    .line 61
    :cond_3c
    return-void
.end method

.method public static final download$saveState(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/io/File;Ljava/util/ArrayList;)V
    .registers 14

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->primaryEtag:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "W/"

    .line 5
    .line 6
    if-nez v0, :cond_3a

    .line 7
    .line 8
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    check-cast v0, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_33

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    move-object v4, v3

    .line 34
    check-cast v4, Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_16

    .line 44
    .line 45
    invoke-static {v4, v2, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_16

    .line 50
    .line 51
    goto :goto_34

    .line 52
    :cond_33
    const/4 v3, 0x0

    .line 53
    :goto_34
    move-object v0, v3

    .line 54
    check-cast v0, Ljava/lang/String;

    .line 55
    .line 56
    if-nez v0, :cond_3a

    .line 57
    .line 58
    return-void

    .line 59
    :cond_3a
    const-string v3, "etag"

    .line 60
    .line 61
    invoke-static {v3, v0}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v3, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-static {p2}, Lkotlin/collections/CollectionsKt__IterablesKt;->collectionSizeOrDefault(Ljava/lang/Iterable;)I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    move v5, v1

    .line 79
    :goto_4e
    if-ge v5, v4, :cond_79

    .line 80
    .line 81
    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    add-int/lit8 v5, v5, 0x1

    .line 86
    .line 87
    check-cast v6, Lkotlin/Pair;

    .line 88
    .line 89
    iget-object v7, v6, Lkotlin/Pair;->first:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v7, Ljava/lang/Number;

    .line 92
    .line 93
    invoke-virtual {v7}, Ljava/lang/Number;->longValue()J

    .line 94
    .line 95
    .line 96
    move-result-wide v7

    .line 97
    iget-object v6, v6, Lkotlin/Pair;->second:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v6, Ljava/lang/Number;

    .line 100
    .line 101
    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v9

    .line 105
    new-instance v6, Lorg/json/JSONArray;

    .line 106
    .line 107
    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6, v7, v8}, Lorg/json/JSONArray;->put(J)Lorg/json/JSONArray;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-virtual {v6, v9, v10}, Lorg/json/JSONArray;->put(J)Lorg/json/JSONArray;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    goto :goto_4e

    .line 122
    :cond_79
    new-instance p2, Lorg/json/JSONArray;

    .line 123
    .line 124
    invoke-direct {p2, v3}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 125
    .line 126
    .line 127
    const-string v3, "segments"

    .line 128
    .line 129
    invoke-virtual {v0, v3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 134
    .line 135
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_ce

    .line 140
    .line 141
    new-instance v0, Lorg/json/JSONObject;

    .line 142
    .line 143
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 144
    .line 145
    .line 146
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 147
    .line 148
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    :cond_9b
    :goto_9b
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-eqz v3, :cond_c3

    .line 161
    .line 162
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    check-cast v3, Ljava/util/Map$Entry;

    .line 167
    .line 168
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    check-cast v4, Ljava/lang/String;

    .line 173
    .line 174
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    check-cast v3, Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    if-nez v5, :cond_9b

    .line 185
    .line 186
    invoke-static {v3, v2, v1}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    if-nez v5, :cond_9b

    .line 191
    .line 192
    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 193
    .line 194
    .line 195
    goto :goto_9b

    .line 196
    :cond_c3
    invoke-virtual {v0}, Lorg/json/JSONObject;->length()I

    .line 197
    .line 198
    .line 199
    move-result p0

    .line 200
    if-lez p0, :cond_ce

    .line 201
    .line 202
    const-string p0, "mirrorEtags"

    .line 203
    .line 204
    invoke-virtual {p2, p0, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 205
    .line 206
    .line 207
    :cond_ce
    sget-object p0, Lcom/xuannguyen/cmtoppo/core/JobStore;->Companion:Lcom/xuannguyen/cmtoppo/core/SimUpgrade;

    .line 208
    .line 209
    invoke-static {p1, p2}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/io/File;Lorg/json/JSONObject;)V

    .line 210
    .line 211
    .line 212
    return-void
.end method

.method public static verifyAndStage(Ljava/io/File;Ljava/io/File;JLjava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/xuannguyen/cmtoppo/download/RomDownloadService$Companion$$ExternalSyntheticLambda4;Lcom/xuannguyen/cmtoppo/download/RomDownloadService$Companion$runStagingSession$staged$2;Ljava/io/File;)Lcom/xuannguyen/cmtoppo/download/StageResult;
    .registers 16

    .line 1
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-object v1, p0

    .line 5
    move-wide v2, p2

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    :try_start_8
    invoke-static/range {v1 .. v6}, Lkotlin/ResultKt;->verify(Ljava/io/File;JLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0
    :try_end_c
    .catch Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected; {:try_start_8 .. :try_end_c} :catch_5f

    .line 13
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p7, v1}, Lcom/xuannguyen/cmtoppo/download/RomDownloadService$Companion$runStagingSession$staged$2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    const/4 p3, 0x1

    .line 24
    if-eqz p8, :cond_40

    .line 25
    .line 26
    :try_start_19
    invoke-virtual {v1}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    invoke-virtual {p8}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 31
    .line 32
    .line 33
    move-result-object p5

    .line 34
    invoke-static {p4, p5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p4

    .line 38
    xor-int/2addr p4, p3

    .line 39
    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    .line 42
    move-result-object p4
    :try_end_2a
    .catchall {:try_start_19 .. :try_end_2a} :catchall_2b

    .line 43
    goto :goto_31

    .line 44
    :catchall_2b
    move-exception v0

    .line 45
    move-object p4, v0

    .line 46
    invoke-static {p4}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 47
    .line 48
    .line 49
    move-result-object p4

    .line 50
    :goto_31
    sget-object p5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 51
    .line 52
    instance-of p6, p4, Lkotlin/Result$Failure;

    .line 53
    .line 54
    if-eqz p6, :cond_38

    .line 55
    .line 56
    move-object p4, p5

    .line 57
    :cond_38
    check-cast p4, Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    .line 62
    move-result p4

    .line 63
    if-eqz p4, :cond_4d

    .line 64
    .line 65
    :cond_40
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 66
    .line 67
    .line 68
    move-result p4

    .line 69
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 70
    .line 71
    .line 72
    move-result p5

    .line 73
    if-nez p5, :cond_4c

    .line 74
    .line 75
    if-nez p4, :cond_4d

    .line 76
    .line 77
    :cond_4c
    move p2, p3

    .line 78
    :cond_4d
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 79
    .line 80
    .line 81
    new-instance p1, Lcom/xuannguyen/cmtoppo/download/StageResult;

    .line 82
    .line 83
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object p0, p1, Lcom/xuannguyen/cmtoppo/download/StageResult;->sha256:Ljava/lang/String;

    .line 87
    .line 88
    iput-wide v2, p1, Lcom/xuannguyen/cmtoppo/download/StageResult;->bytesVerified:J

    .line 89
    .line 90
    iput-boolean p2, p1, Lcom/xuannguyen/cmtoppo/download/StageResult;->partPurged:Z

    .line 91
    .line 92
    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    .line 93
    .line 94
    .line 95
    return-object p1

    .line 96
    :catch_5f
    move-exception v0

    .line 97
    move-object p0, v0

    .line 98
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 102
    .line 103
    .line 104
    throw p0
.end method


# virtual methods
.method public final disconnect()V
    .registers 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_21

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/net/HttpURLConnection;

    .line 24
    .line 25
    :try_start_18
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_1b
    .catchall {:try_start_18 .. :try_end_1b} :catchall_1c

    .line 26
    .line 27
    .line 28
    goto :goto_c

    .line 29
    :catchall_1c
    move-exception v1

    .line 30
    invoke-static {v1}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 31
    .line 32
    .line 33
    goto :goto_c

    .line 34
    :cond_21
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->activeScheduler:Landroidx/compose/ui/graphics/vector/DrawCache;

    .line 35
    .line 36
    if-eqz p0, :cond_32

    .line 37
    .line 38
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/DrawCache;->mCachedImage:Ljava/lang/Object;

    .line 39
    .line 40
    monitor-enter v0

    .line 41
    :try_start_28
    iget-object p0, p0, Landroidx/compose/ui/graphics/vector/DrawCache;->mCachedImage:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_2d
    .catchall {:try_start_28 .. :try_end_2d} :catchall_2f

    .line 44
    .line 45
    .line 46
    monitor-exit v0

    .line 47
    goto :goto_32

    .line 48
    :catchall_2f
    move-exception p0

    .line 49
    monitor-exit v0

    .line 50
    throw p0

    .line 51
    :cond_32
    :goto_32
    return-void
.end method

.method public final fetchChunk(Lcom/xuannguyen/cmtoppo/download/MirrorSelection;Lcom/xuannguyen/cmtoppo/download/RangeChunk;JLjava/nio/channels/FileChannel;[BLandroidx/emoji2/text/EmojiProcessor;Lkotlin/jvm/functions/Function1;)V
    .registers 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-wide/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v5, p6

    .line 10
    .line 11
    move-object/from16 v6, p7

    .line 12
    .line 13
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->url:Ljava/net/URL;

    .line 14
    .line 15
    invoke-virtual {v7}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    move v9, v8

    .line 24
    :goto_17
    iget-boolean v10, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 25
    .line 26
    if-nez v10, :cond_3cf

    .line 27
    .line 28
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->next:Ljava/util/concurrent/atomic/AtomicLong;

    .line 29
    .line 30
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 31
    .line 32
    .line 33
    move-result-wide v10

    .line 34
    iget-wide v12, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->end:J

    .line 35
    .line 36
    cmp-long v10, v10, v12

    .line 37
    .line 38
    if-gtz v10, :cond_3cf

    .line 39
    .line 40
    iget-object v10, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->next:Ljava/util/concurrent/atomic/AtomicLong;

    .line 41
    .line 42
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 43
    .line 44
    .line 45
    move-result-wide v10

    .line 46
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->url:Ljava/net/URL;

    .line 47
    .line 48
    invoke-virtual {v12}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 49
    .line 50
    .line 51
    move-result-object v12

    .line 52
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    check-cast v12, Ljava/net/HttpURLConnection;

    .line 56
    .line 57
    iget-object v13, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 58
    .line 59
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v13, v12}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :try_start_40
    iget v13, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->connectMs:I

    .line 66
    .line 67
    invoke-virtual {v12, v13}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 68
    .line 69
    .line 70
    iget v13, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->readMs:I

    .line 71
    .line 72
    invoke-virtual {v12, v13}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v12, v8}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 76
    .line 77
    .line 78
    const-string v13, "Accept-Encoding"

    .line 79
    .line 80
    const-string v14, "identity"

    .line 81
    .line 82
    invoke-virtual {v12, v13, v14}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v13, "Range"

    .line 86
    .line 87
    iget-wide v14, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->end:J

    .line 88
    .line 89
    new-instance v8, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    move/from16 v16, v9

    .line 95
    .line 96
    const-string v9, "bytes="

    .line 97
    .line 98
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v8, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v9, "-"

    .line 105
    .line 106
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v8, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-virtual {v12, v13, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iget-object v8, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 120
    .line 121
    invoke-virtual {v8, v7}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    check-cast v8, Ljava/lang/String;

    .line 126
    .line 127
    if-eqz v8, :cond_9c

    .line 128
    .line 129
    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 130
    .line 131
    .line 132
    move-result v13

    .line 133
    if-nez v13, :cond_94

    .line 134
    .line 135
    const-string v13, "W/"

    .line 136
    .line 137
    const/4 v14, 0x0

    .line 138
    invoke-static {v8, v13, v14}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 139
    .line 140
    .line 141
    move-result v13

    .line 142
    if-nez v13, :cond_94

    .line 143
    .line 144
    goto :goto_95

    .line 145
    :catchall_90
    move-exception v0

    .line 146
    move-object v10, v12

    .line 147
    goto/16 :goto_3c3

    .line 148
    .line 149
    :cond_94
    const/4 v8, 0x0

    .line 150
    :goto_95
    if-eqz v8, :cond_9c

    .line 151
    .line 152
    const-string v13, "If-Range"

    .line 153
    .line 154
    invoke-virtual {v12, v13, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    :cond_9c
    iget-boolean v8, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z
    :try_end_9e
    .catchall {:try_start_40 .. :try_end_9e} :catchall_90

    .line 158
    .line 159
    if-eqz v8, :cond_ac

    .line 160
    .line 161
    invoke-virtual {v12}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 162
    .line 163
    .line 164
    iget-object v0, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 165
    .line 166
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, v12}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->remove(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_ac
    :try_start_ac
    invoke-virtual {v12}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 174
    .line 175
    .line 176
    move-result v8

    .line 177
    iget v13, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 178
    .line 179
    iget v14, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->id:I

    .line 180
    .line 181
    move-wide/from16 v18, v10

    .line 182
    .line 183
    iget-wide v9, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->end:J

    .line 184
    .line 185
    new-instance v15, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 188
    .line 189
    .line 190
    const-string v11, "DOWNLOAD_HTTP mirror="

    .line 191
    .line 192
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v11, " chunk="

    .line 199
    .line 200
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v11, " status="

    .line 207
    .line 208
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string v11, " offset="

    .line 215
    .line 216
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    move-wide/from16 v13, v18

    .line 220
    .line 221
    invoke-virtual {v15, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v11, " end="

    .line 225
    .line 226
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v15, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    const-string v9, " expected="

    .line 233
    .line 234
    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v15, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v9

    .line 244
    move-object/from16 v10, p8

    .line 245
    .line 246
    invoke-interface {v10, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    const/16 v9, 0x1f4

    .line 250
    .line 251
    const/16 v11, 0x1ad

    .line 252
    .line 253
    if-gt v9, v8, :cond_106

    .line 254
    .line 255
    const/16 v9, 0x258

    .line 256
    .line 257
    if-ge v8, v9, :cond_106

    .line 258
    .line 259
    :cond_102
    :goto_102
    move-object v10, v12

    .line 260
    const/4 v3, 0x0

    .line 261
    goto/16 :goto_381

    .line 262
    .line 263
    :cond_106
    const/16 v9, 0x198

    .line 264
    .line 265
    if-eq v8, v9, :cond_102

    .line 266
    .line 267
    if-ne v8, v11, :cond_10d

    .line 268
    .line 269
    goto :goto_102

    .line 270
    :cond_10d
    const/16 v9, 0xc8

    .line 271
    .line 272
    if-eq v8, v9, :cond_131

    .line 273
    .line 274
    const/16 v11, 0xce

    .line 275
    .line 276
    if-ne v8, v11, :cond_116

    .line 277
    .line 278
    goto :goto_131

    .line 279
    :cond_116
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;

    .line 280
    .line 281
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    const v3, 0x7f0b013b

    .line 290
    .line 291
    .line 292
    invoke-static {v3, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/UiText;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    invoke-direct {v0, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 304
    .line 305
    throw v0

    .line 306
    :cond_131
    :goto_131
    const-string v11, "ETag"

    .line 307
    .line 308
    invoke-virtual {v12, v11}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v11

    .line 312
    if-nez v11, :cond_13b

    .line 313
    .line 314
    const-string v11, ""

    .line 315
    .line 316
    :cond_13b
    iget-object v15, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->etagLock:Ljava/lang/Object;

    .line 317
    .line 318
    monitor-enter v15
    :try_end_13e
    .catchall {:try_start_ac .. :try_end_13e} :catchall_90

    .line 319
    :try_start_13e
    iget-object v9, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 320
    .line 321
    invoke-virtual {v9, v7}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v9

    .line 325
    check-cast v9, Ljava/lang/String;

    .line 326
    .line 327
    if-nez v9, :cond_167

    .line 328
    .line 329
    iget-object v9, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->mirrorEtags:Ljava/util/concurrent/ConcurrentHashMap;

    .line 330
    .line 331
    invoke-virtual {v9, v7, v11}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    iget-object v9, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->primaryEtag:Ljava/lang/String;

    .line 335
    .line 336
    if-nez v9, :cond_16d

    .line 337
    .line 338
    invoke-static {v11}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 339
    .line 340
    .line 341
    move-result v9

    .line 342
    if-nez v9, :cond_16d

    .line 343
    .line 344
    const-string v9, "W/"

    .line 345
    .line 346
    const/4 v3, 0x0

    .line 347
    invoke-static {v11, v9, v3}, Lkotlin/text/StringsKt__StringsJVMKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 348
    .line 349
    .line 350
    move-result v4

    .line 351
    if-nez v4, :cond_16d

    .line 352
    .line 353
    iput-object v11, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->primaryEtag:Ljava/lang/String;

    .line 354
    .line 355
    goto :goto_16d

    .line 356
    :catchall_163
    move-exception v0

    .line 357
    move-object v10, v12

    .line 358
    goto/16 :goto_37f

    .line 359
    .line 360
    :cond_167
    invoke-virtual {v9, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v3
    :try_end_16b
    .catchall {:try_start_13e .. :try_end_16b} :catchall_163

    .line 364
    if-eqz v3, :cond_377

    .line 365
    .line 366
    :cond_16d
    :goto_16d
    :try_start_16d
    monitor-exit v15

    .line 367
    const/4 v3, 0x1

    .line 368
    const v4, 0x7f0b013e

    .line 369
    .line 370
    .line 371
    const/16 v9, 0xc8

    .line 372
    .line 373
    if-ne v8, v9, :cond_1f5

    .line 374
    .line 375
    const-string v8, "Retry-After"

    .line 376
    .line 377
    invoke-virtual {v12, v8}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v8

    .line 381
    invoke-static {v8}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->parseRetryAfterMs$default(Ljava/lang/String;)Ljava/lang/Long;

    .line 382
    .line 383
    .line 384
    move-result-object v8

    .line 385
    iget-object v9, v6, Landroidx/emoji2/text/EmojiProcessor;->mGlyphChecker:Ljava/lang/Object;

    .line 386
    .line 387
    check-cast v9, Ljava/util/ArrayList;

    .line 388
    .line 389
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 390
    .line 391
    .line 392
    move-result v9

    .line 393
    if-le v9, v3, :cond_18b

    .line 394
    .line 395
    goto :goto_18c

    .line 396
    :cond_18b
    const/4 v3, 0x0

    .line 397
    :goto_18c
    if-nez v3, :cond_1dc

    .line 398
    .line 399
    add-int/lit8 v3, v16, 0x1

    .line 400
    .line 401
    const/4 v9, 0x5

    .line 402
    if-gt v3, v9, :cond_1c8

    .line 403
    .line 404
    if-eqz v8, :cond_19c

    .line 405
    .line 406
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 407
    .line 408
    .line 409
    move-result-wide v8
    :try_end_199
    .catchall {:try_start_16d .. :try_end_199} :catchall_90

    .line 410
    move-wide v9, v8

    .line 411
    move-object v8, v12

    .line 412
    goto :goto_1ad

    .line 413
    :cond_19c
    move/from16 v9, v16

    .line 414
    .line 415
    const-wide/16 v15, 0xfa

    .line 416
    .line 417
    const/16 v17, 0x8

    .line 418
    .line 419
    const-wide/16 v10, 0x3e8

    .line 420
    .line 421
    move-object v4, v12

    .line 422
    const-wide/16 v12, 0x3a98

    .line 423
    .line 424
    const/4 v14, 0x0

    .line 425
    move-object v8, v4

    .line 426
    :try_start_1a9
    invoke-static/range {v9 .. v17}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->fullJitterDelayMs$default(IJJLjava/util/Random;JI)J

    .line 427
    .line 428
    .line 429
    move-result-wide v9

    .line 430
    :goto_1ad
    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 431
    .line 432
    .line 433
    invoke-static {v9, v10}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1b3
    .catchall {:try_start_1a9 .. :try_end_1b3} :catchall_1c4

    .line 434
    .line 435
    .line 436
    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 437
    .line 438
    .line 439
    iget-object v4, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 440
    .line 441
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v4, v8}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->remove(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    move v9, v3

    .line 448
    const/4 v8, 0x0

    .line 449
    move-wide/from16 v3, p3

    .line 450
    .line 451
    goto/16 :goto_17

    .line 452
    .line 453
    :catchall_1c4
    move-exception v0

    .line 454
    move-object v10, v8

    .line 455
    goto/16 :goto_3c3

    .line 456
    .line 457
    :cond_1c8
    move-object v8, v12

    .line 458
    :try_start_1c9
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;

    .line 459
    .line 460
    new-instance v2, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;

    .line 461
    .line 462
    const/4 v14, 0x0

    .line 463
    new-array v3, v14, [Ljava/lang/Object;

    .line 464
    .line 465
    invoke-static {v4, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 466
    .line 467
    .line 468
    move-result-object v3

    .line 469
    const/4 v11, 0x0

    .line 470
    invoke-direct {v2, v3, v11}, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;-><init>(Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/Long;)V

    .line 471
    .line 472
    .line 473
    invoke-direct {v0, v2, v11}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;-><init>(Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;Ljava/lang/Long;)V

    .line 474
    .line 475
    .line 476
    throw v0
    :try_end_1dc
    .catchall {:try_start_1c9 .. :try_end_1dc} :catchall_1c4

    .line 477
    :cond_1dc
    :try_start_1dc
    iget v0, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 478
    .line 479
    const-string v2, "range_ignored_200"

    .line 480
    .line 481
    invoke-virtual {v6, v0, v8, v2}, Landroidx/emoji2/text/EmojiProcessor;->recordFailure(ILjava/lang/Long;Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;

    .line 485
    .line 486
    new-instance v2, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;

    .line 487
    .line 488
    const/4 v14, 0x0

    .line 489
    new-array v3, v14, [Ljava/lang/Object;

    .line 490
    .line 491
    invoke-static {v4, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    invoke-direct {v2, v3, v8}, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;-><init>(Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/Long;)V

    .line 496
    .line 497
    .line 498
    invoke-direct {v0, v2, v8}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;-><init>(Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;Ljava/lang/Long;)V

    .line 499
    .line 500
    .line 501
    throw v0

    .line 502
    :cond_1f5
    move/from16 v9, v16

    .line 503
    .line 504
    const-string v8, "Content-Encoding"

    .line 505
    .line 506
    invoke-virtual {v12, v8}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v8

    .line 510
    if-eqz v8, :cond_21e

    .line 511
    .line 512
    const-string v10, "identity"

    .line 513
    .line 514
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 515
    .line 516
    .line 517
    move-result v8

    .line 518
    if-eqz v8, :cond_208

    .line 519
    .line 520
    goto :goto_21e

    .line 521
    :cond_208
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;

    .line 522
    .line 523
    const/4 v14, 0x0

    .line 524
    new-array v2, v14, [Ljava/lang/Object;

    .line 525
    .line 526
    const v3, 0x7f0b0138

    .line 527
    .line 528
    .line 529
    invoke-static {v3, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 530
    .line 531
    .line 532
    move-result-object v2

    .line 533
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/UiText;->toString()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v3

    .line 537
    invoke-direct {v0, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 541
    .line 542
    throw v0

    .line 543
    :cond_21e
    :goto_21e
    const-string v8, "bytes (\\d+)-(\\d+)/(\\d+)"

    .line 544
    .line 545
    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 546
    .line 547
    .line 548
    move-result-object v8

    .line 549
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 550
    .line 551
    .line 552
    const-string v10, "Content-Range"

    .line 553
    .line 554
    invoke-virtual {v12, v10}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v10

    .line 558
    if-nez v10, :cond_231

    .line 559
    .line 560
    const-string v10, ""

    .line 561
    .line 562
    :cond_231
    invoke-virtual {v8, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 563
    .line 564
    .line 565
    move-result-object v8

    .line 566
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 567
    .line 568
    .line 569
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->matches()Z

    .line 570
    .line 571
    .line 572
    move-result v15

    .line 573
    if-nez v15, :cond_241

    .line 574
    .line 575
    const/16 v17, 0x0

    .line 576
    .line 577
    goto :goto_248

    .line 578
    :cond_241
    new-instance v15, Lkotlin/text/MatcherMatchResult;

    .line 579
    .line 580
    invoke-direct {v15, v8, v10}, Lkotlin/text/MatcherMatchResult;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V

    .line 581
    .line 582
    .line 583
    move-object/from16 v17, v15

    .line 584
    .line 585
    :goto_248
    if-eqz v17, :cond_363

    .line 586
    .line 587
    invoke-virtual/range {v17 .. v17}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 588
    .line 589
    .line 590
    move-result-object v4

    .line 591
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 592
    .line 593
    invoke-virtual {v4, v3}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    check-cast v3, Ljava/lang/String;

    .line 598
    .line 599
    invoke-virtual/range {v17 .. v17}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 600
    .line 601
    .line 602
    move-result-object v4

    .line 603
    check-cast v4, Lkotlin/collections/ReversedListReadOnly;

    .line 604
    .line 605
    const/4 v8, 0x2

    .line 606
    invoke-virtual {v4, v8}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v4

    .line 610
    check-cast v4, Ljava/lang/String;

    .line 611
    .line 612
    invoke-virtual/range {v17 .. v17}, Lkotlin/text/MatcherMatchResult;->getGroupValues()Ljava/util/List;

    .line 613
    .line 614
    .line 615
    move-result-object v8

    .line 616
    check-cast v8, Lkotlin/collections/ReversedListReadOnly;

    .line 617
    .line 618
    const/4 v10, 0x3

    .line 619
    invoke-virtual {v8, v10}, Lkotlin/collections/ReversedListReadOnly;->get(I)Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v8

    .line 623
    check-cast v8, Ljava/lang/String;

    .line 624
    .line 625
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 626
    .line 627
    .line 628
    move-result-wide v15

    .line 629
    cmp-long v3, v15, v13

    .line 630
    .line 631
    if-nez v3, :cond_34c

    .line 632
    .line 633
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 634
    .line 635
    .line 636
    move-result-wide v3
    :try_end_27c
    .catchall {:try_start_1dc .. :try_end_27c} :catchall_90

    .line 637
    move-object v10, v12

    .line 638
    :try_start_27d
    iget-wide v11, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->end:J

    .line 639
    .line 640
    cmp-long v3, v3, v11

    .line 641
    .line 642
    if-nez v3, :cond_34d

    .line 643
    .line 644
    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 645
    .line 646
    .line 647
    move-result-wide v3

    .line 648
    cmp-long v3, v3, p3

    .line 649
    .line 650
    if-nez v3, :cond_34d

    .line 651
    .line 652
    const-string v3, "Content-Length"

    .line 653
    .line 654
    const-wide/16 v11, -0x1

    .line 655
    .line 656
    invoke-virtual {v10, v3, v11, v12}, Ljava/net/URLConnection;->getHeaderFieldLong(Ljava/lang/String;J)J

    .line 657
    .line 658
    .line 659
    move-result-wide v3

    .line 660
    cmp-long v8, v3, v11

    .line 661
    .line 662
    if-eqz v8, :cond_2bb

    .line 663
    .line 664
    const-wide/16 v15, 0x1

    .line 665
    .line 666
    iget-wide v11, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->end:J

    .line 667
    .line 668
    add-long/2addr v11, v15

    .line 669
    sub-long/2addr v11, v13

    .line 670
    cmp-long v3, v3, v11

    .line 671
    .line 672
    if-nez v3, :cond_2a2

    .line 673
    .line 674
    goto :goto_2bd

    .line 675
    :cond_2a2
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;

    .line 676
    .line 677
    const/4 v14, 0x0

    .line 678
    new-array v2, v14, [Ljava/lang/Object;

    .line 679
    .line 680
    const v3, 0x7f0b013f

    .line 681
    .line 682
    .line 683
    invoke-static {v3, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/UiText;->toString()Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v3

    .line 691
    invoke-direct {v0, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 695
    .line 696
    throw v0

    .line 697
    :catchall_2b8
    move-exception v0

    .line 698
    goto/16 :goto_3c3

    .line 699
    .line 700
    :cond_2bb
    const-wide/16 v15, 0x1

    .line 701
    .line 702
    :goto_2bd
    invoke-virtual {v10}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 703
    .line 704
    .line 705
    move-result-object v3
    :try_end_2c1
    .catchall {:try_start_27d .. :try_end_2c1} :catchall_2b8

    .line 706
    :goto_2c1
    :try_start_2c1
    invoke-virtual {v3, v5}, Ljava/io/InputStream;->read([B)I

    .line 707
    .line 708
    .line 709
    move-result v4

    .line 710
    if-ltz v4, :cond_309

    .line 711
    .line 712
    int-to-long v11, v4

    .line 713
    add-long/2addr v11, v13

    .line 714
    move-object/from16 v18, v7

    .line 715
    .line 716
    iget-wide v7, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->end:J

    .line 717
    .line 718
    add-long/2addr v7, v15

    .line 719
    cmp-long v7, v11, v7

    .line 720
    .line 721
    if-gtz v7, :cond_2f3

    .line 722
    .line 723
    const/4 v7, 0x0

    .line 724
    invoke-static {v5, v7, v4}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    .line 725
    .line 726
    .line 727
    move-result-object v4

    .line 728
    :goto_2d7
    invoke-virtual {v4}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 729
    .line 730
    .line 731
    move-result v7

    .line 732
    if-eqz v7, :cond_2e9

    .line 733
    .line 734
    move-object/from16 v7, p5

    .line 735
    .line 736
    invoke-virtual {v7, v4, v13, v14}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;J)I

    .line 737
    .line 738
    .line 739
    move-result v8

    .line 740
    int-to-long v11, v8

    .line 741
    add-long/2addr v13, v11

    .line 742
    goto :goto_2d7

    .line 743
    :catchall_2e6
    move-exception v0

    .line 744
    move-object v2, v0

    .line 745
    goto :goto_346

    .line 746
    :cond_2e9
    move-object/from16 v7, p5

    .line 747
    .line 748
    iget-object v4, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->next:Ljava/util/concurrent/atomic/AtomicLong;

    .line 749
    .line 750
    invoke-virtual {v4, v13, v14}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 751
    .line 752
    .line 753
    move-object/from16 v7, v18

    .line 754
    .line 755
    goto :goto_2c1

    .line 756
    :cond_2f3
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;

    .line 757
    .line 758
    const/4 v14, 0x0

    .line 759
    new-array v2, v14, [Ljava/lang/Object;

    .line 760
    .line 761
    const v4, 0x7f0b0139

    .line 762
    .line 763
    .line 764
    invoke-static {v4, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 765
    .line 766
    .line 767
    move-result-object v2

    .line 768
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/UiText;->toString()Ljava/lang/String;

    .line 769
    .line 770
    .line 771
    move-result-object v4

    .line 772
    invoke-direct {v0, v4}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 773
    .line 774
    .line 775
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 776
    .line 777
    throw v0
    :try_end_309
    .catchall {:try_start_2c1 .. :try_end_309} :catchall_2e6

    .line 778
    :cond_309
    move-object/from16 v18, v7

    .line 779
    .line 780
    move-object/from16 v7, p5

    .line 781
    .line 782
    :try_start_30d
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 783
    .line 784
    .line 785
    iget-wide v3, v2, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->end:J
    :try_end_312
    .catchall {:try_start_30d .. :try_end_312} :catchall_2b8

    .line 786
    .line 787
    add-long/2addr v3, v15

    .line 788
    cmp-long v3, v13, v3

    .line 789
    .line 790
    if-nez v3, :cond_329

    .line 791
    .line 792
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 793
    .line 794
    .line 795
    iget-object v3, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 796
    .line 797
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 798
    .line 799
    .line 800
    invoke-virtual {v3, v10}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->remove(Ljava/lang/Object;)Z

    .line 801
    .line 802
    .line 803
    move-wide/from16 v3, p3

    .line 804
    .line 805
    move-object/from16 v7, v18

    .line 806
    .line 807
    const/4 v8, 0x0

    .line 808
    goto/16 :goto_17

    .line 809
    .line 810
    :cond_329
    :try_start_329
    iget v0, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 811
    .line 812
    const-string v2, "truncated_stream"

    .line 813
    .line 814
    const/4 v3, 0x0

    .line 815
    invoke-virtual {v6, v0, v3, v2}, Landroidx/emoji2/text/EmojiProcessor;->recordFailure(ILjava/lang/Long;Ljava/lang/String;)V

    .line 816
    .line 817
    .line 818
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;

    .line 819
    .line 820
    new-instance v2, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;

    .line 821
    .line 822
    const/4 v14, 0x0

    .line 823
    new-array v4, v14, [Ljava/lang/Object;

    .line 824
    .line 825
    const v5, 0x7f0b0137

    .line 826
    .line 827
    .line 828
    invoke-static {v5, v4}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 829
    .line 830
    .line 831
    move-result-object v4

    .line 832
    invoke-direct {v2, v4, v3}, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;-><init>(Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/Long;)V

    .line 833
    .line 834
    .line 835
    invoke-direct {v0, v2, v3}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;-><init>(Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;Ljava/lang/Long;)V

    .line 836
    .line 837
    .line 838
    throw v0
    :try_end_346
    .catchall {:try_start_329 .. :try_end_346} :catchall_2b8

    .line 839
    :goto_346
    :try_start_346
    throw v2
    :try_end_347
    .catchall {:try_start_346 .. :try_end_347} :catchall_347

    .line 840
    :catchall_347
    move-exception v0

    .line 841
    :try_start_348
    invoke-static {v3, v2}, Lkotlin/ResultKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 842
    .line 843
    .line 844
    throw v0

    .line 845
    :cond_34c
    move-object v10, v12

    .line 846
    :cond_34d
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;

    .line 847
    .line 848
    const/4 v14, 0x0

    .line 849
    new-array v2, v14, [Ljava/lang/Object;

    .line 850
    .line 851
    const v3, 0x7f0b013d

    .line 852
    .line 853
    .line 854
    invoke-static {v3, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 855
    .line 856
    .line 857
    move-result-object v2

    .line 858
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/UiText;->toString()Ljava/lang/String;

    .line 859
    .line 860
    .line 861
    move-result-object v3

    .line 862
    invoke-direct {v0, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 863
    .line 864
    .line 865
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 866
    .line 867
    throw v0

    .line 868
    :cond_363
    move-object v10, v12

    .line 869
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;

    .line 870
    .line 871
    const/4 v14, 0x0

    .line 872
    new-array v2, v14, [Ljava/lang/Object;

    .line 873
    .line 874
    invoke-static {v4, v2}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 875
    .line 876
    .line 877
    move-result-object v2

    .line 878
    invoke-virtual {v2}, Lcom/xuannguyen/cmtoppo/UiText;->toString()Ljava/lang/String;

    .line 879
    .line 880
    .line 881
    move-result-object v3

    .line 882
    invoke-direct {v0, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 883
    .line 884
    .line 885
    iput-object v2, v0, Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected;->text:Lcom/xuannguyen/cmtoppo/UiText;

    .line 886
    .line 887
    throw v0
    :try_end_377
    .catchall {:try_start_348 .. :try_end_377} :catchall_2b8

    .line 888
    :cond_377
    move-object v10, v12

    .line 889
    :try_start_378
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed;

    .line 890
    .line 891
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 892
    .line 893
    .line 894
    throw v0
    :try_end_37e
    .catchall {:try_start_378 .. :try_end_37e} :catchall_37e

    .line 895
    :catchall_37e
    move-exception v0

    .line 896
    :goto_37f
    :try_start_37f
    monitor-exit v15

    .line 897
    throw v0

    .line 898
    :goto_381
    if-eq v8, v11, :cond_389

    .line 899
    .line 900
    const/16 v2, 0x1f7

    .line 901
    .line 902
    if-eq v8, v2, :cond_389

    .line 903
    .line 904
    move-object v9, v3

    .line 905
    goto :goto_393

    .line 906
    :cond_389
    const-string v2, "Retry-After"

    .line 907
    .line 908
    invoke-virtual {v10, v2}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    move-result-object v2

    .line 912
    invoke-static {v2}, Lcom/xuannguyen/cmtoppo/service/PayloadDelivery;->parseRetryAfterMs$default(Ljava/lang/String;)Ljava/lang/Long;

    .line 913
    .line 914
    .line 915
    move-result-object v9

    .line 916
    :goto_393
    iget v0, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 917
    .line 918
    new-instance v2, Ljava/lang/StringBuilder;

    .line 919
    .line 920
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 921
    .line 922
    .line 923
    const-string v3, "http_"

    .line 924
    .line 925
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 926
    .line 927
    .line 928
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 929
    .line 930
    .line 931
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 932
    .line 933
    .line 934
    move-result-object v2

    .line 935
    invoke-virtual {v6, v0, v9, v2}, Landroidx/emoji2/text/EmojiProcessor;->recordFailure(ILjava/lang/Long;Ljava/lang/String;)V

    .line 936
    .line 937
    .line 938
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;

    .line 939
    .line 940
    new-instance v2, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;

    .line 941
    .line 942
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 943
    .line 944
    .line 945
    move-result-object v3

    .line 946
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 947
    .line 948
    .line 949
    move-result-object v3

    .line 950
    const v4, 0x7f0b013c

    .line 951
    .line 952
    .line 953
    invoke-static {v4, v3}, Lcom/xuannguyen/cmtoppo/UiTextKt;->text(I[Ljava/lang/Object;)Lcom/xuannguyen/cmtoppo/UiText;

    .line 954
    .line 955
    .line 956
    move-result-object v3

    .line 957
    invoke-direct {v2, v3, v9}, Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;-><init>(Lcom/xuannguyen/cmtoppo/UiText;Ljava/lang/Long;)V

    .line 958
    .line 959
    .line 960
    invoke-direct {v0, v2, v9}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;-><init>(Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;Ljava/lang/Long;)V

    .line 961
    .line 962
    .line 963
    throw v0
    :try_end_3c3
    .catchall {:try_start_37f .. :try_end_3c3} :catchall_2b8

    .line 964
    :goto_3c3
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 965
    .line 966
    .line 967
    iget-object v1, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->open:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 968
    .line 969
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 970
    .line 971
    .line 972
    invoke-virtual {v1, v10}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->remove(Ljava/lang/Object;)Z

    .line 973
    .line 974
    .line 975
    throw v0

    .line 976
    :cond_3cf
    return-void
.end method

###### Class com.xuannguyen.cmtoppo.download.RomStagingPipeline.Changed (com.xuannguyen.cmtoppo.download.RomStagingPipeline$Changed)
.class public final Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed;
.super Ljava/io/IOException;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

###### Class com.xuannguyen.cmtoppo.download.RomStagingPipeline.ChunkTransientFailure (com.xuannguyen.cmtoppo.download.RomStagingPipeline$ChunkTransientFailure)
.class public final Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;
.super Ljava/io/IOException;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final retryAfterMs:Ljava/lang/Long;

.field public final retryable:Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;


# direct methods
.method public constructor <init>(Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;Ljava/lang/Long;)V
    .registers 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;->retryable:Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;->retryAfterMs:Ljava/lang/Long;

    .line 11
    .line 12
    return-void
.end method

###### Class com.xuannguyen.cmtoppo.download.RomStagingPipeline.LoadedState (com.xuannguyen.cmtoppo.download.RomStagingPipeline$LoadedState)
.class public final Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"


# instance fields
.field public final chunks:Ljava/util/List;

.field public final mirrorEtags:Ljava/util/Map;

.field public final primaryEtag:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->primaryEtag:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->mirrorEtags:Ljava/util/Map;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->chunks:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .registers 4

    .line 1
    if-ne p0, p1, :cond_3

    .line 2
    .line 3
    goto :goto_2c

    .line 4
    :cond_3
    instance-of v0, p1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;

    .line 5
    .line 6
    if-nez v0, :cond_8

    .line 7
    .line 8
    goto :goto_2a

    .line 9
    :cond_8
    check-cast p1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->primaryEtag:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->primaryEtag:Ljava/lang/String;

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
    goto :goto_2a

    .line 22
    :cond_15
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->mirrorEtags:Ljava/util/Map;

    .line 23
    .line 24
    iget-object v1, p1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->mirrorEtags:Ljava/util/Map;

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
    goto :goto_2a

    .line 33
    :cond_20
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->chunks:Ljava/util/List;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->chunks:Ljava/util/List;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_2c

    .line 42
    .line 43
    :goto_2a
    const/4 p0, 0x0

    .line 44
    return p0

    .line 45
    :cond_2c
    :goto_2c
    const/4 p0, 0x1

    .line 46
    return p0
.end method

.method public final hashCode()I
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->primaryEtag:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->mirrorEtags:Ljava/util/Map;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->chunks:Ljava/util/List;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    add-int/2addr p0, v1

    .line 25
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .registers 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "LoadedState(primaryEtag="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->primaryEtag:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", mirrorEtags="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->mirrorEtags:Ljava/util/Map;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", chunks="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$LoadedState;->chunks:Ljava/util/List;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string p0, ")"

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

###### Class com.xuannguyen.cmtoppo.download.RomStagingPipeline$$ExternalSyntheticLambda0 (com.xuannguyen.cmtoppo.download.RomStagingPipeline$$ExternalSyntheticLambda0)
.class public final synthetic Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;

.field public final synthetic f$1:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic f$10:I

.field public final synthetic f$11:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic f$12:Ljava/lang/Object;

.field public final synthetic f$13:Ljava/util/concurrent/atomic/AtomicLong;

.field public final synthetic f$14:Ljava/util/concurrent/atomic/AtomicLong;

.field public final synthetic f$15:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic f$16:Ljava/io/File;

.field public final synthetic f$2:Landroidx/compose/ui/graphics/vector/DrawCache;

.field public final synthetic f$3:Landroidx/emoji2/text/EmojiProcessor;

.field public final synthetic f$4:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic f$5:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$6:I

.field public final synthetic f$7:J

.field public final synthetic f$8:Ljava/nio/channels/FileChannel;

.field public final synthetic f$9:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public synthetic constructor <init>(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/compose/ui/graphics/vector/DrawCache;Landroidx/emoji2/text/EmojiProcessor;Ljava/util/concurrent/atomic/AtomicInteger;Lkotlin/jvm/functions/Function1;IJLjava/nio/channels/FileChannel;Ljava/util/concurrent/atomic/AtomicInteger;ILjava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/io/File;)V
    .registers 19

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$0:Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$2:Landroidx/compose/ui/graphics/vector/DrawCache;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$3:Landroidx/emoji2/text/EmojiProcessor;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$4:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$5:Lkotlin/jvm/functions/Function1;

    .line 15
    .line 16
    iput p7, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$6:I

    .line 17
    .line 18
    iput-wide p8, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$7:J

    .line 19
    .line 20
    iput-object p10, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$8:Ljava/nio/channels/FileChannel;

    .line 21
    .line 22
    iput-object p11, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$9:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    .line 24
    iput p12, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$10:I

    .line 25
    .line 26
    iput-object p13, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$11:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    .line 28
    iput-object p14, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$12:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object p15, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$13:Ljava/util/concurrent/atomic/AtomicLong;

    .line 31
    .line 32
    move-object/from16 p1, p16

    .line 33
    .line 34
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$14:Ljava/util/concurrent/atomic/AtomicLong;

    .line 35
    .line 36
    move-object/from16 p1, p17

    .line 37
    .line 38
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$15:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 39
    .line 40
    move-object/from16 p1, p18

    .line 41
    .line 42
    iput-object p1, p0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$16:Ljava/io/File;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final run()V
    .registers 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$0:Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;

    .line 4
    .line 5
    iget-object v10, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    iget-object v11, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$2:Landroidx/compose/ui/graphics/vector/DrawCache;

    .line 8
    .line 9
    iget-object v8, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$3:Landroidx/emoji2/text/EmojiProcessor;

    .line 10
    .line 11
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$4:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    iget-object v9, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$5:Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    iget v13, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$6:I

    .line 16
    .line 17
    iget-wide v4, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$7:J

    .line 18
    .line 19
    iget-object v6, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$8:Ljava/nio/channels/FileChannel;

    .line 20
    .line 21
    iget-object v14, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$9:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    iget v15, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$10:I

    .line 24
    .line 25
    iget-object v2, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$11:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    .line 27
    iget-object v3, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$12:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v7, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$13:Ljava/util/concurrent/atomic/AtomicLong;

    .line 30
    .line 31
    move-object/from16 v16, v12

    .line 32
    .line 33
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$14:Ljava/util/concurrent/atomic/AtomicLong;

    .line 34
    .line 35
    move-object/from16 v17, v12

    .line 36
    .line 37
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$15:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 38
    .line 39
    move-object/from16 v18, v12

    .line 40
    .line 41
    iget-object v12, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$$ExternalSyntheticLambda0;->f$16:Ljava/io/File;

    .line 42
    .line 43
    const/high16 v0, 0x100000

    .line 44
    .line 45
    move-object/from16 v19, v2

    .line 46
    .line 47
    new-array v2, v0, [B

    .line 48
    .line 49
    :goto_30
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 50
    .line 51
    if-nez v0, :cond_53a

    .line 52
    .line 53
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_53a

    .line 58
    .line 59
    move-object/from16 p0, v2

    .line 60
    .line 61
    iget-object v2, v11, Landroidx/compose/ui/graphics/vector/DrawCache;->mCachedImage:Ljava/lang/Object;

    .line 62
    .line 63
    monitor-enter v2

    .line 64
    :goto_3f
    :try_start_3f
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 65
    .line 66
    move-object/from16 v20, v12

    .line 67
    .line 68
    const/16 v21, 0x1

    .line 69
    .line 70
    if-nez v0, :cond_4d

    .line 71
    .line 72
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_51

    .line 77
    .line 78
    :cond_4d
    move-wide/from16 v22, v4

    .line 79
    .line 80
    move-object v5, v3

    .line 81
    goto :goto_9a

    .line 82
    :cond_51
    iget-object v0, v11, Landroidx/compose/ui/graphics/vector/DrawCache;->cacheScope:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lkotlin/collections/ArrayDeque;

    .line 85
    .line 86
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_74

    .line 91
    .line 92
    iget-object v0, v11, Landroidx/compose/ui/graphics/vector/DrawCache;->cacheScope:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v0, Lkotlin/collections/ArrayDeque;

    .line 95
    .line 96
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Lcom/xuannguyen/cmtoppo/download/RangeChunk;

    .line 101
    .line 102
    iget v12, v11, Landroidx/compose/ui/graphics/vector/DrawCache;->config:I

    .line 103
    .line 104
    add-int/lit8 v12, v12, 0x1

    .line 105
    .line 106
    iput v12, v11, Landroidx/compose/ui/graphics/vector/DrawCache;->config:I
    :try_end_6b
    .catchall {:try_start_3f .. :try_end_6b} :catchall_71

    .line 107
    .line 108
    monitor-exit v2

    .line 109
    move-wide/from16 v22, v4

    .line 110
    .line 111
    move-object v5, v3

    .line 112
    move-object v3, v0

    .line 113
    goto :goto_9c

    .line 114
    :catchall_71
    move-exception v0

    .line 115
    goto/16 :goto_538

    .line 116
    .line 117
    :cond_74
    :try_start_74
    iget v0, v11, Landroidx/compose/ui/graphics/vector/DrawCache;->config:I
    :try_end_76
    .catchall {:try_start_74 .. :try_end_76} :catchall_71

    .line 118
    .line 119
    if-nez v0, :cond_7e

    .line 120
    .line 121
    monitor-exit v2

    .line 122
    move-wide/from16 v22, v4

    .line 123
    .line 124
    move-object v5, v3

    .line 125
    :goto_7c
    const/4 v3, 0x0

    .line 126
    goto :goto_9c

    .line 127
    :cond_7e
    :try_start_7e
    iget-object v0, v11, Landroidx/compose/ui/graphics/vector/DrawCache;->mCachedImage:Ljava/lang/Object;
    :try_end_80
    .catch Ljava/lang/InterruptedException; {:try_start_7e .. :try_end_80} :catch_8e
    .catchall {:try_start_7e .. :try_end_80} :catchall_71

    .line 128
    .line 129
    move-wide/from16 v22, v4

    .line 130
    .line 131
    move-object v5, v3

    .line 132
    const-wide/16 v3, 0x64

    .line 133
    .line 134
    :try_start_85
    invoke-virtual {v0, v3, v4}, Ljava/lang/Object;->wait(J)V
    :try_end_88
    .catch Ljava/lang/InterruptedException; {:try_start_85 .. :try_end_88} :catch_91
    .catchall {:try_start_85 .. :try_end_88} :catchall_71

    .line 135
    .line 136
    .line 137
    move-object v3, v5

    .line 138
    move-object/from16 v12, v20

    .line 139
    .line 140
    move-wide/from16 v4, v22

    .line 141
    .line 142
    goto :goto_3f

    .line 143
    :catch_8e
    move-wide/from16 v22, v4

    .line 144
    .line 145
    move-object v5, v3

    .line 146
    :catch_91
    :try_start_91
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V
    :try_end_98
    .catchall {:try_start_91 .. :try_end_98} :catchall_71

    .line 151
    .line 152
    .line 153
    monitor-exit v2

    .line 154
    goto :goto_7c

    .line 155
    :goto_9a
    monitor-exit v2

    .line 156
    goto :goto_7c

    .line 157
    :goto_9c
    if-nez v3, :cond_a0

    .line 158
    .line 159
    goto/16 :goto_53a

    .line 160
    .line 161
    :cond_a0
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->lastMirrorIndex:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    if-ltz v0, :cond_ad

    .line 172
    .line 173
    goto :goto_ae

    .line 174
    :cond_ad
    const/4 v2, 0x0

    .line 175
    :goto_ae
    iget-object v4, v8, Landroidx/emoji2/text/EmojiProcessor;->mMetadataRepo:Ljava/lang/Object;

    .line 176
    .line 177
    monitor-enter v4

    .line 178
    :try_start_b1
    iget-object v0, v8, Landroidx/emoji2/text/EmojiProcessor;->mSpanFactory:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 181
    .line 182
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    check-cast v0, Ljava/lang/Number;

    .line 187
    .line 188
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 189
    .line 190
    .line 191
    move-result-wide v24

    .line 192
    move-object/from16 v26, v5

    .line 193
    .line 194
    move-object v12, v6

    .line 195
    if-eqz v2, :cond_11f

    .line 196
    .line 197
    iget-object v0, v8, Landroidx/emoji2/text/EmojiProcessor;->mGlyphChecker:Ljava/lang/Object;

    .line 198
    .line 199
    check-cast v0, Ljava/util/ArrayList;

    .line 200
    .line 201
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    move/from16 v5, v21

    .line 206
    .line 207
    if-le v0, v5, :cond_11f

    .line 208
    .line 209
    iget-object v0, v8, Landroidx/emoji2/text/EmojiProcessor;->mGlyphChecker:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v0, Ljava/util/ArrayList;

    .line 212
    .line 213
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    const/4 v6, 0x0

    .line 218
    :goto_d9
    if-ge v6, v5, :cond_107

    .line 219
    .line 220
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v30

    .line 224
    add-int/lit8 v6, v6, 0x1

    .line 225
    .line 226
    move-object/from16 v31, v0

    .line 227
    .line 228
    move-object/from16 v0, v30

    .line 229
    .line 230
    check-cast v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;

    .line 231
    .line 232
    move-object/from16 v32, v2

    .line 233
    .line 234
    iget v2, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->index:I

    .line 235
    .line 236
    move/from16 v33, v5

    .line 237
    .line 238
    invoke-virtual/range {v32 .. v32}, Ljava/lang/Integer;->intValue()I

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    if-eq v2, v5, :cond_fe

    .line 243
    .line 244
    move v2, v6

    .line 245
    iget-wide v5, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->cooldownUntilMs:J

    .line 246
    .line 247
    cmp-long v0, v5, v24

    .line 248
    .line 249
    if-gtz v0, :cond_ff

    .line 250
    .line 251
    goto :goto_109

    .line 252
    :catchall_fb
    move-exception v0

    .line 253
    goto/16 :goto_536

    .line 254
    .line 255
    :cond_fe
    move v2, v6

    .line 256
    :cond_ff
    move v6, v2

    .line 257
    move-object/from16 v0, v31

    .line 258
    .line 259
    move-object/from16 v2, v32

    .line 260
    .line 261
    move/from16 v5, v33

    .line 262
    .line 263
    goto :goto_d9

    .line 264
    :cond_107
    const/16 v30, 0x0

    .line 265
    .line 266
    :goto_109
    move-object/from16 v0, v30

    .line 267
    .line 268
    check-cast v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;

    .line 269
    .line 270
    if-eqz v0, :cond_11f

    .line 271
    .line 272
    new-instance v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;

    .line 273
    .line 274
    iget v5, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->index:I

    .line 275
    .line 276
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->url:Ljava/net/URL;

    .line 277
    .line 278
    move-object/from16 v30, v7

    .line 279
    .line 280
    const-wide/16 v6, 0x0

    .line 281
    .line 282
    invoke-direct {v2, v5, v0, v6, v7}, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;-><init>(ILjava/net/URL;J)V
    :try_end_11c
    .catchall {:try_start_b1 .. :try_end_11c} :catchall_fb

    .line 283
    .line 284
    .line 285
    monitor-exit v4

    .line 286
    goto/16 :goto_1aa

    .line 287
    .line 288
    :cond_11f
    move-object/from16 v30, v7

    .line 289
    .line 290
    :try_start_121
    iget-object v0, v8, Landroidx/emoji2/text/EmojiProcessor;->mGlyphChecker:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v0, Ljava/util/ArrayList;

    .line 293
    .line 294
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    const/4 v5, 0x0

    .line 299
    :goto_12a
    if-ge v5, v2, :cond_143

    .line 300
    .line 301
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    add-int/lit8 v5, v5, 0x1

    .line 306
    .line 307
    move-object v7, v6

    .line 308
    check-cast v7, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;

    .line 309
    .line 310
    move/from16 v31, v5

    .line 311
    .line 312
    move-object/from16 v27, v6

    .line 313
    .line 314
    iget-wide v5, v7, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->cooldownUntilMs:J

    .line 315
    .line 316
    cmp-long v5, v5, v24

    .line 317
    .line 318
    if-gtz v5, :cond_140

    .line 319
    .line 320
    goto :goto_145

    .line 321
    :cond_140
    move/from16 v5, v31

    .line 322
    .line 323
    goto :goto_12a

    .line 324
    :cond_143
    const/16 v27, 0x0

    .line 325
    .line 326
    :goto_145
    move-object/from16 v0, v27

    .line 327
    .line 328
    check-cast v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;

    .line 329
    .line 330
    if-eqz v0, :cond_158

    .line 331
    .line 332
    new-instance v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;

    .line 333
    .line 334
    iget v5, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->index:I

    .line 335
    .line 336
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->url:Ljava/net/URL;

    .line 337
    .line 338
    const-wide/16 v6, 0x0

    .line 339
    .line 340
    invoke-direct {v2, v5, v0, v6, v7}, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;-><init>(ILjava/net/URL;J)V
    :try_end_156
    .catchall {:try_start_121 .. :try_end_156} :catchall_fb

    .line 341
    .line 342
    .line 343
    monitor-exit v4

    .line 344
    goto :goto_1aa

    .line 345
    :cond_158
    :try_start_158
    iget-object v0, v8, Landroidx/emoji2/text/EmojiProcessor;->mGlyphChecker:Ljava/lang/Object;

    .line 346
    .line 347
    check-cast v0, Ljava/util/ArrayList;

    .line 348
    .line 349
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 354
    .line 355
    .line 356
    move-result v2

    .line 357
    if-eqz v2, :cond_530

    .line 358
    .line 359
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 364
    .line 365
    .line 366
    move-result v5

    .line 367
    if-nez v5, :cond_171

    .line 368
    .line 369
    goto :goto_191

    .line 370
    :cond_171
    move-object v5, v2

    .line 371
    check-cast v5, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;

    .line 372
    .line 373
    iget-wide v5, v5, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->cooldownUntilMs:J

    .line 374
    .line 375
    :goto_176
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v7

    .line 379
    move-object/from16 v27, v0

    .line 380
    .line 381
    move-object v0, v7

    .line 382
    check-cast v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;

    .line 383
    .line 384
    move-wide/from16 v31, v5

    .line 385
    .line 386
    iget-wide v5, v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->cooldownUntilMs:J

    .line 387
    .line 388
    cmp-long v0, v31, v5

    .line 389
    .line 390
    if-lez v0, :cond_189

    .line 391
    .line 392
    move-object v2, v7

    .line 393
    goto :goto_18b

    .line 394
    :cond_189
    move-wide/from16 v5, v31

    .line 395
    .line 396
    :goto_18b
    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->hasNext()Z

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    if-nez v0, :cond_50b

    .line 401
    .line 402
    :goto_191
    check-cast v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;

    .line 403
    .line 404
    iget-wide v5, v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->cooldownUntilMs:J

    .line 405
    .line 406
    sub-long v6, v5, v24

    .line 407
    .line 408
    const-wide/16 v28, 0x0

    .line 409
    .line 410
    cmp-long v0, v6, v28

    .line 411
    .line 412
    if-gez v0, :cond_19f

    .line 413
    .line 414
    const-wide/16 v6, 0x0

    .line 415
    .line 416
    :cond_19f
    new-instance v0, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;

    .line 417
    .line 418
    iget v5, v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->index:I

    .line 419
    .line 420
    iget-object v2, v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelector$Entry;->url:Ljava/net/URL;

    .line 421
    .line 422
    invoke-direct {v0, v5, v2, v6, v7}, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;-><init>(ILjava/net/URL;J)V
    :try_end_1a8
    .catchall {:try_start_158 .. :try_end_1a8} :catchall_fb

    .line 423
    .line 424
    .line 425
    monitor-exit v4

    .line 426
    move-object v2, v0

    .line 427
    :goto_1aa
    iget-wide v4, v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->waitMs:J

    .line 428
    .line 429
    const-wide/16 v28, 0x0

    .line 430
    .line 431
    cmp-long v0, v4, v28

    .line 432
    .line 433
    if-lez v0, :cond_1c4

    .line 434
    .line 435
    invoke-static {v1, v10, v4, v5}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$lambda$18$sleepInterruptible(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/util/concurrent/atomic/AtomicReference;J)V

    .line 436
    .line 437
    .line 438
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 439
    .line 440
    if-nez v0, :cond_1bf

    .line 441
    .line 442
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    if-eqz v0, :cond_1c4

    .line 447
    .line 448
    :cond_1bf
    invoke-virtual {v11, v3}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 449
    .line 450
    .line 451
    goto/16 :goto_53a

    .line 452
    .line 453
    :cond_1c4
    iget-object v0, v3, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->lastMirrorIndex:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 454
    .line 455
    iget v4, v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 456
    .line 457
    invoke-virtual {v0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 458
    .line 459
    .line 460
    move-result v0

    .line 461
    if-ltz v0, :cond_1fb

    .line 462
    .line 463
    iget v4, v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 464
    .line 465
    if-eq v0, v4, :cond_1fb

    .line 466
    .line 467
    invoke-virtual/range {v16 .. v16}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 468
    .line 469
    .line 470
    iget v4, v3, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->id:I

    .line 471
    .line 472
    iget v5, v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 473
    .line 474
    iget-object v6, v2, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->url:Ljava/net/URL;

    .line 475
    .line 476
    const-string v7, "DOWNLOAD_MIRROR_FAILOVER worker="

    .line 477
    .line 478
    move-object/from16 v31, v1

    .line 479
    .line 480
    const-string v1, " chunk="

    .line 481
    .line 482
    move-object/from16 v24, v2

    .line 483
    .line 484
    const-string v2, " from="

    .line 485
    .line 486
    invoke-static {v7, v13, v1, v4, v2}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    const-string v2, " to="

    .line 491
    .line 492
    const-string v4, " url="

    .line 493
    .line 494
    invoke-static {v1, v0, v2, v5, v4}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 498
    .line 499
    .line 500
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    invoke-interface {v9, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    goto :goto_1ff

    .line 508
    :cond_1fb
    move-object/from16 v31, v1

    .line 509
    .line 510
    move-object/from16 v24, v2

    .line 511
    .line 512
    :goto_1ff
    const-wide/16 v1, 0x5dc

    .line 513
    .line 514
    const-wide/16 v4, 0x96

    .line 515
    .line 516
    :try_start_203
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_206
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed; {:try_start_203 .. :try_end_206} :catch_4f7
    .catch Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected; {:try_start_203 .. :try_end_206} :catch_4e3
    .catch Ljavax/net/ssl/SSLException; {:try_start_203 .. :try_end_206} :catch_4ce
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure; {:try_start_203 .. :try_end_206} :catch_410
    .catch Ljava/io/IOException; {:try_start_203 .. :try_end_206} :catch_33d
    .catchall {:try_start_203 .. :try_end_206} :catchall_329

    .line 517
    .line 518
    .line 519
    move-object/from16 v7, p0

    .line 520
    .line 521
    move-object v6, v12

    .line 522
    move-object/from16 v12, v19

    .line 523
    .line 524
    move-wide/from16 v4, v22

    .line 525
    .line 526
    move-object/from16 v2, v24

    .line 527
    .line 528
    move-object/from16 v1, v31

    .line 529
    .line 530
    :try_start_211
    invoke-virtual/range {v1 .. v9}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->fetchChunk(Lcom/xuannguyen/cmtoppo/download/MirrorSelection;Lcom/xuannguyen/cmtoppo/download/RangeChunk;JLjava/nio/channels/FileChannel;[BLandroidx/emoji2/text/EmojiProcessor;Lkotlin/jvm/functions/Function1;)V
    :try_end_214
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed; {:try_start_211 .. :try_end_214} :catch_2e4
    .catch Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected; {:try_start_211 .. :try_end_214} :catch_2e0
    .catch Ljavax/net/ssl/SSLException; {:try_start_211 .. :try_end_214} :catch_2dc
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure; {:try_start_211 .. :try_end_214} :catch_311
    .catch Ljava/io/IOException; {:try_start_211 .. :try_end_214} :catch_2fa
    .catchall {:try_start_211 .. :try_end_214} :catchall_2b0

    .line 531
    .line 532
    .line 533
    move-wide/from16 v22, v4

    .line 534
    .line 535
    move-object/from16 v19, v7

    .line 536
    .line 537
    move-object v4, v2

    .line 538
    move-object v2, v8

    .line 539
    :try_start_21a
    iget-boolean v0, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 540
    .line 541
    if-nez v0, :cond_224

    .line 542
    .line 543
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    if-eqz v0, :cond_237

    .line 548
    .line 549
    :cond_224
    move-object v7, v6

    .line 550
    move-object/from16 v8, v17

    .line 551
    .line 552
    move-object/from16 v31, v20

    .line 553
    .line 554
    move-object/from16 v20, v9

    .line 555
    .line 556
    move-object/from16 v17, v14

    .line 557
    .line 558
    move-object/from16 v9, v18

    .line 559
    .line 560
    move-object v14, v4

    .line 561
    move-object/from16 v18, v12

    .line 562
    .line 563
    move-object v12, v3

    .line 564
    move-object v3, v11

    .line 565
    move-object v11, v2

    .line 566
    goto/16 :goto_2e8

    .line 567
    .line 568
    :cond_237
    iget v0, v4, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 569
    .line 570
    invoke-virtual {v2, v0}, Landroidx/emoji2/text/EmojiProcessor;->recordSuccess(I)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v11, v3}, Landroidx/compose/ui/graphics/vector/DrawCache;->markComplete(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 574
    .line 575
    .line 576
    invoke-virtual {v14}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I
    :try_end_242
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed; {:try_start_21a .. :try_end_242} :catch_2e4
    .catch Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected; {:try_start_21a .. :try_end_242} :catch_2e0
    .catch Ljavax/net/ssl/SSLException; {:try_start_21a .. :try_end_242} :catch_2dc
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure; {:try_start_21a .. :try_end_242} :catch_2c9
    .catch Ljava/io/IOException; {:try_start_21a .. :try_end_242} :catch_2b5
    .catchall {:try_start_21a .. :try_end_242} :catchall_2b0

    .line 577
    .line 578
    .line 579
    move-object v5, v9

    .line 580
    const/4 v9, 0x0

    .line 581
    move-object/from16 v7, v18

    .line 582
    .line 583
    move-object/from16 v8, v20

    .line 584
    .line 585
    move-object/from16 v20, v5

    .line 586
    .line 587
    move-object/from16 v18, v12

    .line 588
    .line 589
    move-object/from16 v5, v17

    .line 590
    .line 591
    move-object v12, v3

    .line 592
    move-object v3, v11

    .line 593
    move-object/from16 v17, v14

    .line 594
    .line 595
    move-object v11, v2

    .line 596
    move-object v14, v4

    .line 597
    move-object/from16 v4, v30

    .line 598
    .line 599
    move-object v2, v1

    .line 600
    move-object/from16 v1, v26

    .line 601
    .line 602
    :try_start_259
    invoke-static/range {v1 .. v9}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$lambda$18$checkpoint(Ljava/lang/Object;Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Landroidx/compose/ui/graphics/vector/DrawCache;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Ljava/nio/channels/FileChannel;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/io/File;Z)V
    :try_end_25c
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed; {:try_start_259 .. :try_end_25c} :catch_2ab
    .catch Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected; {:try_start_259 .. :try_end_25c} :catch_2a6
    .catch Ljavax/net/ssl/SSLException; {:try_start_259 .. :try_end_25c} :catch_2a1
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure; {:try_start_259 .. :try_end_25c} :catch_28c
    .catch Ljava/io/IOException; {:try_start_259 .. :try_end_25c} :catch_27f
    .catchall {:try_start_259 .. :try_end_25c} :catchall_27b

    .line 603
    .line 604
    .line 605
    move-object v1, v2

    .line 606
    move-object v9, v7

    .line 607
    move-object/from16 v31, v8

    .line 608
    .line 609
    move-object v8, v5

    .line 610
    move-object v7, v6

    .line 611
    move-object v6, v7

    .line 612
    move-object/from16 v14, v17

    .line 613
    .line 614
    move-object/from16 v2, v19

    .line 615
    .line 616
    move-wide/from16 v4, v22

    .line 617
    .line 618
    move-object/from16 v7, v30

    .line 619
    .line 620
    move-object/from16 v12, v31

    .line 621
    .line 622
    move-object/from16 v17, v8

    .line 623
    .line 624
    move-object v8, v11

    .line 625
    move-object/from16 v19, v18

    .line 626
    .line 627
    move-object v11, v3

    .line 628
    move-object/from16 v18, v9

    .line 629
    .line 630
    move-object/from16 v9, v20

    .line 631
    .line 632
    :goto_277
    move-object/from16 v3, v26

    .line 633
    .line 634
    goto/16 :goto_30

    .line 635
    .line 636
    :catchall_27b
    move-exception v0

    .line 637
    move-object v1, v2

    .line 638
    goto/16 :goto_32e

    .line 639
    .line 640
    :catch_27f
    move-exception v0

    .line 641
    move-object/from16 v26, v1

    .line 642
    .line 643
    move-object v1, v2

    .line 644
    move-object/from16 v30, v4

    .line 645
    .line 646
    move-object v9, v7

    .line 647
    move-object/from16 v31, v8

    .line 648
    .line 649
    move-object v8, v5

    .line 650
    move-object v7, v6

    .line 651
    goto/16 :goto_354

    .line 652
    .line 653
    :catch_28c
    move-exception v0

    .line 654
    move-object/from16 v26, v1

    .line 655
    .line 656
    move-object v1, v2

    .line 657
    move-object/from16 v30, v4

    .line 658
    .line 659
    move-object v9, v7

    .line 660
    move-object/from16 v31, v8

    .line 661
    .line 662
    move-object v8, v5

    .line 663
    move-object v7, v6

    .line 664
    :goto_297
    move-object/from16 p0, v7

    .line 665
    .line 666
    move-object/from16 v34, v18

    .line 667
    .line 668
    move-object/from16 v2, v20

    .line 669
    .line 670
    const-wide/16 v6, 0x96

    .line 671
    .line 672
    goto/16 :goto_429

    .line 673
    .line 674
    :catch_2a1
    move-exception v0

    .line 675
    move-object v1, v2

    .line 676
    :goto_2a3
    const/4 v9, 0x0

    .line 677
    goto/16 :goto_4d5

    .line 678
    .line 679
    :catch_2a6
    move-exception v0

    .line 680
    move-object v1, v2

    .line 681
    :goto_2a8
    const/4 v9, 0x0

    .line 682
    goto/16 :goto_4ea

    .line 683
    .line 684
    :catch_2ab
    move-exception v0

    .line 685
    move-object v1, v2

    .line 686
    :goto_2ad
    const/4 v9, 0x0

    .line 687
    goto/16 :goto_4fe

    .line 688
    .line 689
    :catchall_2b0
    move-exception v0

    .line 690
    move-object v12, v3

    .line 691
    move-object v3, v11

    .line 692
    goto/16 :goto_32e

    .line 693
    .line 694
    :catch_2b5
    move-exception v0

    .line 695
    move-object v7, v6

    .line 696
    move-object/from16 v8, v17

    .line 697
    .line 698
    move-object/from16 v31, v20

    .line 699
    .line 700
    move-object/from16 v20, v9

    .line 701
    .line 702
    move-object/from16 v17, v14

    .line 703
    .line 704
    move-object/from16 v9, v18

    .line 705
    .line 706
    move-object v14, v4

    .line 707
    move-object/from16 v18, v12

    .line 708
    .line 709
    move-object v12, v3

    .line 710
    move-object v3, v11

    .line 711
    move-object v11, v2

    .line 712
    goto/16 :goto_354

    .line 713
    .line 714
    :catch_2c9
    move-exception v0

    .line 715
    move-object v7, v6

    .line 716
    move-object/from16 v8, v17

    .line 717
    .line 718
    move-object/from16 v31, v20

    .line 719
    .line 720
    move-object/from16 v20, v9

    .line 721
    .line 722
    move-object/from16 v17, v14

    .line 723
    .line 724
    move-object/from16 v9, v18

    .line 725
    .line 726
    move-object v14, v4

    .line 727
    move-object/from16 v18, v12

    .line 728
    .line 729
    move-object v12, v3

    .line 730
    move-object v3, v11

    .line 731
    move-object v11, v2

    .line 732
    goto :goto_297

    .line 733
    :catch_2dc
    move-exception v0

    .line 734
    move-object v12, v3

    .line 735
    move-object v3, v11

    .line 736
    goto :goto_2a3

    .line 737
    :catch_2e0
    move-exception v0

    .line 738
    move-object v12, v3

    .line 739
    move-object v3, v11

    .line 740
    goto :goto_2a8

    .line 741
    :catch_2e4
    move-exception v0

    .line 742
    move-object v12, v3

    .line 743
    move-object v3, v11

    .line 744
    goto :goto_2ad

    .line 745
    :goto_2e8
    :try_start_2e8
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V
    :try_end_2eb
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$Changed; {:try_start_2e8 .. :try_end_2eb} :catch_2f8
    .catch Lcom/xuannguyen/cmtoppo/download/RomDownload$Rejected; {:try_start_2e8 .. :try_end_2eb} :catch_2f6
    .catch Ljavax/net/ssl/SSLException; {:try_start_2e8 .. :try_end_2eb} :catch_2f4
    .catch Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure; {:try_start_2e8 .. :try_end_2eb} :catch_2f2
    .catch Ljava/io/IOException; {:try_start_2e8 .. :try_end_2eb} :catch_2ef
    .catchall {:try_start_2e8 .. :try_end_2eb} :catchall_2ed

    .line 746
    .line 747
    .line 748
    goto/16 :goto_53a

    .line 749
    .line 750
    :catchall_2ed
    move-exception v0

    .line 751
    goto :goto_32e

    .line 752
    :catch_2ef
    move-exception v0

    .line 753
    goto/16 :goto_354

    .line 754
    .line 755
    :catch_2f2
    move-exception v0

    .line 756
    goto :goto_297

    .line 757
    :catch_2f4
    move-exception v0

    .line 758
    goto :goto_2a3

    .line 759
    :catch_2f6
    move-exception v0

    .line 760
    goto :goto_2a8

    .line 761
    :catch_2f8
    move-exception v0

    .line 762
    goto :goto_2ad

    .line 763
    :catch_2fa
    move-exception v0

    .line 764
    move-wide/from16 v22, v4

    .line 765
    .line 766
    move-object/from16 v19, v7

    .line 767
    .line 768
    move-object/from16 v31, v20

    .line 769
    .line 770
    move-object v7, v6

    .line 771
    move-object/from16 v20, v9

    .line 772
    .line 773
    move-object/from16 v9, v18

    .line 774
    .line 775
    move-object/from16 v18, v12

    .line 776
    .line 777
    move-object v12, v3

    .line 778
    move-object v3, v11

    .line 779
    move-object v11, v8

    .line 780
    move-object/from16 v8, v17

    .line 781
    .line 782
    move-object/from16 v17, v14

    .line 783
    .line 784
    move-object v14, v2

    .line 785
    goto :goto_354

    .line 786
    :catch_311
    move-exception v0

    .line 787
    move-wide/from16 v22, v4

    .line 788
    .line 789
    move-object/from16 v19, v7

    .line 790
    .line 791
    move-object/from16 v31, v20

    .line 792
    .line 793
    move-object v7, v6

    .line 794
    move-object/from16 v20, v9

    .line 795
    .line 796
    move-object/from16 v9, v18

    .line 797
    .line 798
    move-object/from16 v18, v12

    .line 799
    .line 800
    move-object v12, v3

    .line 801
    move-object v3, v11

    .line 802
    move-object v11, v8

    .line 803
    move-object/from16 v8, v17

    .line 804
    .line 805
    move-object/from16 v17, v14

    .line 806
    .line 807
    move-object v14, v2

    .line 808
    goto/16 :goto_297

    .line 809
    .line 810
    :catchall_329
    move-exception v0

    .line 811
    move-object v12, v3

    .line 812
    move-object v3, v11

    .line 813
    move-object/from16 v1, v31

    .line 814
    .line 815
    :goto_32e
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 816
    .line 817
    .line 818
    const/4 v2, 0x0

    .line 819
    invoke-virtual {v10, v2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 820
    .line 821
    .line 822
    move-result v0

    .line 823
    if-eqz v0, :cond_53a

    .line 824
    .line 825
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->disconnect()V

    .line 826
    .line 827
    .line 828
    goto/16 :goto_53a

    .line 829
    .line 830
    :catch_33d
    move-exception v0

    .line 831
    move-object v7, v12

    .line 832
    move-object/from16 v1, v31

    .line 833
    .line 834
    move-object v12, v3

    .line 835
    move-object v3, v11

    .line 836
    move-object/from16 v31, v20

    .line 837
    .line 838
    move-object v11, v8

    .line 839
    move-object/from16 v20, v9

    .line 840
    .line 841
    move-object/from16 v8, v17

    .line 842
    .line 843
    move-object/from16 v9, v18

    .line 844
    .line 845
    move-object/from16 v18, v19

    .line 846
    .line 847
    move-object/from16 v19, p0

    .line 848
    .line 849
    move-object/from16 v17, v14

    .line 850
    .line 851
    move-object/from16 v14, v24

    .line 852
    .line 853
    :goto_354
    iget-boolean v2, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 854
    .line 855
    if-nez v2, :cond_40b

    .line 856
    .line 857
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 858
    .line 859
    .line 860
    move-result-object v2

    .line 861
    if-eqz v2, :cond_360

    .line 862
    .line 863
    goto/16 :goto_40b

    .line 864
    .line 865
    :cond_360
    iget v2, v14, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 866
    .line 867
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 868
    .line 869
    .line 870
    move-result-object v4

    .line 871
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 872
    .line 873
    .line 874
    move-result-object v4

    .line 875
    const/4 v5, 0x0

    .line 876
    invoke-virtual {v11, v2, v5, v4}, Landroidx/emoji2/text/EmojiProcessor;->recordFailure(ILjava/lang/Long;Ljava/lang/String;)V

    .line 877
    .line 878
    .line 879
    if-lez v15, :cond_3e7

    .line 880
    .line 881
    invoke-virtual {v3, v12, v15}, Landroidx/compose/ui/graphics/vector/DrawCache;->requeue(Lcom/xuannguyen/cmtoppo/download/RangeChunk;I)Z

    .line 882
    .line 883
    .line 884
    move-result v2

    .line 885
    if-eqz v2, :cond_3e7

    .line 886
    .line 887
    iget v2, v12, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->id:I

    .line 888
    .line 889
    iget-object v4, v12, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->attempts:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 890
    .line 891
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 892
    .line 893
    .line 894
    move-result v4

    .line 895
    iget v5, v14, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 896
    .line 897
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 898
    .line 899
    .line 900
    move-result-object v0

    .line 901
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    const-string v6, "DOWNLOAD_CHUNK_IO_RETRY worker="

    .line 906
    .line 907
    const-string v12, " chunk="

    .line 908
    .line 909
    const-string v14, " attempt="

    .line 910
    .line 911
    invoke-static {v6, v13, v12, v2, v14}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 912
    .line 913
    .line 914
    move-result-object v2

    .line 915
    const-string v6, "/"

    .line 916
    .line 917
    const-string v12, " mirror="

    .line 918
    .line 919
    invoke-static {v2, v4, v6, v15, v12}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 920
    .line 921
    .line 922
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 923
    .line 924
    .line 925
    const-string v4, " err="

    .line 926
    .line 927
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 928
    .line 929
    .line 930
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 931
    .line 932
    .line 933
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v0

    .line 937
    move-object/from16 v2, v20

    .line 938
    .line 939
    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 940
    .line 941
    .line 942
    iget-object v0, v11, Landroidx/emoji2/text/EmojiProcessor;->mGlyphChecker:Ljava/lang/Object;

    .line 943
    .line 944
    check-cast v0, Ljava/util/ArrayList;

    .line 945
    .line 946
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 947
    .line 948
    .line 949
    move-result v0

    .line 950
    const/4 v5, 0x1

    .line 951
    if-le v0, v5, :cond_3cf

    .line 952
    .line 953
    move-object v4, v9

    .line 954
    move-object v9, v2

    .line 955
    move-object/from16 v2, v19

    .line 956
    .line 957
    move-object/from16 v19, v18

    .line 958
    .line 959
    move-object/from16 v18, v4

    .line 960
    .line 961
    move-object v6, v7

    .line 962
    :goto_3c1
    move-object/from16 v14, v17

    .line 963
    .line 964
    move-wide/from16 v4, v22

    .line 965
    .line 966
    move-object/from16 v7, v30

    .line 967
    .line 968
    move-object/from16 v12, v31

    .line 969
    .line 970
    move-object/from16 v17, v8

    .line 971
    .line 972
    :goto_3cb
    move-object v8, v11

    .line 973
    :goto_3cc
    move-object v11, v3

    .line 974
    goto/16 :goto_277

    .line 975
    .line 976
    :cond_3cf
    move-object/from16 p0, v7

    .line 977
    .line 978
    const-wide/16 v4, 0x5dc

    .line 979
    .line 980
    const-wide/16 v6, 0x96

    .line 981
    .line 982
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 983
    .line 984
    .line 985
    move-result-wide v4

    .line 986
    invoke-static {v1, v10, v4, v5}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$lambda$18$sleepInterruptible(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/util/concurrent/atomic/AtomicReference;J)V

    .line 987
    .line 988
    .line 989
    move-object v4, v9

    .line 990
    move-object v9, v2

    .line 991
    move-object/from16 v2, v19

    .line 992
    .line 993
    move-object/from16 v19, v18

    .line 994
    .line 995
    move-object/from16 v18, v4

    .line 996
    .line 997
    move-object/from16 v6, p0

    .line 998
    .line 999
    goto :goto_3c1

    .line 1000
    :cond_3e7
    move-object/from16 p0, v7

    .line 1001
    .line 1002
    move-object/from16 v2, v20

    .line 1003
    .line 1004
    move-object/from16 v4, v18

    .line 1005
    .line 1006
    const/4 v5, 0x0

    .line 1007
    invoke-virtual {v4, v5, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1008
    .line 1009
    .line 1010
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 1011
    .line 1012
    .line 1013
    move-object/from16 v6, p0

    .line 1014
    .line 1015
    move-object/from16 v18, v9

    .line 1016
    .line 1017
    move-object/from16 v14, v17

    .line 1018
    .line 1019
    move-object/from16 v7, v30

    .line 1020
    .line 1021
    move-object/from16 v12, v31

    .line 1022
    .line 1023
    move-object v9, v2

    .line 1024
    move-object/from16 v17, v8

    .line 1025
    .line 1026
    move-object v8, v11

    .line 1027
    move-object/from16 v2, v19

    .line 1028
    .line 1029
    move-object v11, v3

    .line 1030
    move-object/from16 v19, v4

    .line 1031
    .line 1032
    move-wide/from16 v4, v22

    .line 1033
    .line 1034
    goto/16 :goto_277

    .line 1035
    .line 1036
    :cond_40b
    :goto_40b
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 1037
    .line 1038
    .line 1039
    goto/16 :goto_53a

    .line 1040
    .line 1041
    :catch_410
    move-exception v0

    .line 1042
    move-wide v6, v4

    .line 1043
    move-object/from16 v34, v19

    .line 1044
    .line 1045
    move-object/from16 v19, p0

    .line 1046
    .line 1047
    move-wide v4, v1

    .line 1048
    move-object v2, v9

    .line 1049
    move-object/from16 p0, v12

    .line 1050
    .line 1051
    move-object/from16 v9, v18

    .line 1052
    .line 1053
    move-object/from16 v1, v31

    .line 1054
    .line 1055
    move-object v12, v3

    .line 1056
    move-object v3, v11

    .line 1057
    move-object/from16 v31, v20

    .line 1058
    .line 1059
    move-object v11, v8

    .line 1060
    move-object/from16 v8, v17

    .line 1061
    .line 1062
    move-object/from16 v17, v14

    .line 1063
    .line 1064
    move-object/from16 v14, v24

    .line 1065
    .line 1066
    :goto_429
    iget-boolean v4, v1, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->aborted:Z

    .line 1067
    .line 1068
    if-nez v4, :cond_4c9

    .line 1069
    .line 1070
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v4

    .line 1074
    if-eqz v4, :cond_435

    .line 1075
    .line 1076
    goto/16 :goto_4c9

    .line 1077
    .line 1078
    :cond_435
    if-lez v15, :cond_4a5

    .line 1079
    .line 1080
    invoke-virtual {v3, v12, v15}, Landroidx/compose/ui/graphics/vector/DrawCache;->requeue(Lcom/xuannguyen/cmtoppo/download/RangeChunk;I)Z

    .line 1081
    .line 1082
    .line 1083
    move-result v4

    .line 1084
    if-eqz v4, :cond_4a5

    .line 1085
    .line 1086
    iget v4, v12, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->id:I

    .line 1087
    .line 1088
    iget-object v5, v12, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->attempts:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1089
    .line 1090
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 1091
    .line 1092
    .line 1093
    move-result v5

    .line 1094
    iget-object v12, v12, Lcom/xuannguyen/cmtoppo/download/RangeChunk;->next:Ljava/util/concurrent/atomic/AtomicLong;

    .line 1095
    .line 1096
    invoke-virtual {v12}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 1097
    .line 1098
    .line 1099
    move-result-wide v6

    .line 1100
    iget v12, v14, Lcom/xuannguyen/cmtoppo/download/MirrorSelection;->index:I

    .line 1101
    .line 1102
    const-string v14, "DOWNLOAD_CHUNK_RETRY worker="

    .line 1103
    .line 1104
    move-object/from16 v18, v8

    .line 1105
    .line 1106
    const-string v8, " chunk="

    .line 1107
    .line 1108
    move-object/from16 v20, v9

    .line 1109
    .line 1110
    const-string v9, " attempt="

    .line 1111
    .line 1112
    invoke-static {v14, v13, v8, v4, v9}, Landroidx/collection/ObjectListKt$$ExternalSyntheticOutline0;->m(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v4

    .line 1116
    const-string v8, "/"

    .line 1117
    .line 1118
    const-string v9, " next="

    .line 1119
    .line 1120
    invoke-static {v4, v5, v8, v15, v9}, Lokhttp3/internal/http2/ErrorCode$EnumUnboxingLocalUtility;->m(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 1121
    .line 1122
    .line 1123
    invoke-virtual {v4, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1124
    .line 1125
    .line 1126
    const-string v5, " mirror="

    .line 1127
    .line 1128
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1132
    .line 1133
    .line 1134
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v4

    .line 1138
    invoke-interface {v2, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1139
    .line 1140
    .line 1141
    iget-object v4, v11, Landroidx/emoji2/text/EmojiProcessor;->mGlyphChecker:Ljava/lang/Object;

    .line 1142
    .line 1143
    check-cast v4, Ljava/util/ArrayList;

    .line 1144
    .line 1145
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1146
    .line 1147
    .line 1148
    move-result v4

    .line 1149
    const/4 v7, 0x1

    .line 1150
    if-le v4, v7, :cond_495

    .line 1151
    .line 1152
    :cond_47f
    :goto_47f
    move-object/from16 v6, p0

    .line 1153
    .line 1154
    move-object v9, v2

    .line 1155
    move-object v8, v11

    .line 1156
    move-object/from16 v14, v17

    .line 1157
    .line 1158
    move-object/from16 v17, v18

    .line 1159
    .line 1160
    move-object/from16 v2, v19

    .line 1161
    .line 1162
    move-object/from16 v18, v20

    .line 1163
    .line 1164
    move-wide/from16 v4, v22

    .line 1165
    .line 1166
    move-object/from16 v7, v30

    .line 1167
    .line 1168
    move-object/from16 v12, v31

    .line 1169
    .line 1170
    move-object/from16 v19, v34

    .line 1171
    .line 1172
    goto/16 :goto_3cc

    .line 1173
    .line 1174
    :cond_495
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;->retryAfterMs:Ljava/lang/Long;

    .line 1175
    .line 1176
    if-nez v0, :cond_47f

    .line 1177
    .line 1178
    const-wide/16 v4, 0x5dc

    .line 1179
    .line 1180
    const-wide/16 v6, 0x96

    .line 1181
    .line 1182
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 1183
    .line 1184
    .line 1185
    move-result-wide v4

    .line 1186
    invoke-static {v1, v10, v4, v5}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->download$lambda$18$sleepInterruptible(Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;Ljava/util/concurrent/atomic/AtomicReference;J)V

    .line 1187
    .line 1188
    .line 1189
    goto :goto_47f

    .line 1190
    :cond_4a5
    move-object/from16 v18, v8

    .line 1191
    .line 1192
    move-object/from16 v20, v9

    .line 1193
    .line 1194
    iget-object v0, v0, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline$ChunkTransientFailure;->retryable:Lcom/xuannguyen/cmtoppo/download/RomDownload$Retryable;

    .line 1195
    .line 1196
    move-object/from16 v8, v34

    .line 1197
    .line 1198
    const/4 v9, 0x0

    .line 1199
    invoke-virtual {v8, v9, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1200
    .line 1201
    .line 1202
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 1203
    .line 1204
    .line 1205
    move-object/from16 v6, p0

    .line 1206
    .line 1207
    move-object v9, v2

    .line 1208
    move-object/from16 v14, v17

    .line 1209
    .line 1210
    move-object/from16 v17, v18

    .line 1211
    .line 1212
    move-object/from16 v2, v19

    .line 1213
    .line 1214
    move-object/from16 v18, v20

    .line 1215
    .line 1216
    move-wide/from16 v4, v22

    .line 1217
    .line 1218
    move-object/from16 v7, v30

    .line 1219
    .line 1220
    move-object/from16 v12, v31

    .line 1221
    .line 1222
    move-object/from16 v19, v8

    .line 1223
    .line 1224
    goto/16 :goto_3cb

    .line 1225
    .line 1226
    :cond_4c9
    :goto_4c9
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 1227
    .line 1228
    .line 1229
    goto/16 :goto_53a

    .line 1230
    .line 1231
    :catch_4ce
    move-exception v0

    .line 1232
    move-object v12, v3

    .line 1233
    move-object v3, v11

    .line 1234
    move-object/from16 v1, v31

    .line 1235
    .line 1236
    goto/16 :goto_2a3

    .line 1237
    .line 1238
    :goto_4d5
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 1239
    .line 1240
    .line 1241
    invoke-virtual {v10, v9, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1242
    .line 1243
    .line 1244
    move-result v0

    .line 1245
    if-eqz v0, :cond_53a

    .line 1246
    .line 1247
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->disconnect()V

    .line 1248
    .line 1249
    .line 1250
    goto/16 :goto_53a

    .line 1251
    .line 1252
    :catch_4e3
    move-exception v0

    .line 1253
    move-object v12, v3

    .line 1254
    move-object v3, v11

    .line 1255
    move-object/from16 v1, v31

    .line 1256
    .line 1257
    goto/16 :goto_2a8

    .line 1258
    .line 1259
    :goto_4ea
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 1260
    .line 1261
    .line 1262
    invoke-virtual {v10, v9, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1263
    .line 1264
    .line 1265
    move-result v0

    .line 1266
    if-eqz v0, :cond_53a

    .line 1267
    .line 1268
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->disconnect()V

    .line 1269
    .line 1270
    .line 1271
    goto :goto_53a

    .line 1272
    :catch_4f7
    move-exception v0

    .line 1273
    move-object v12, v3

    .line 1274
    move-object v3, v11

    .line 1275
    move-object/from16 v1, v31

    .line 1276
    .line 1277
    goto/16 :goto_2ad

    .line 1278
    .line 1279
    :goto_4fe
    invoke-virtual {v3, v12}, Landroidx/compose/ui/graphics/vector/DrawCache;->failWithoutRetry(Lcom/xuannguyen/cmtoppo/download/RangeChunk;)V

    .line 1280
    .line 1281
    .line 1282
    invoke-virtual {v10, v9, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1283
    .line 1284
    .line 1285
    move-result v0

    .line 1286
    if-eqz v0, :cond_53a

    .line 1287
    .line 1288
    invoke-virtual {v1}, Lcom/xuannguyen/cmtoppo/download/RomStagingPipeline;->disconnect()V

    .line 1289
    .line 1290
    .line 1291
    goto :goto_53a

    .line 1292
    :cond_50b
    move-object/from16 v28, v19

    .line 1293
    .line 1294
    move-object/from16 v19, p0

    .line 1295
    .line 1296
    move-object/from16 p0, v12

    .line 1297
    .line 1298
    move-object v12, v3

    .line 1299
    move-object v3, v11

    .line 1300
    move-object v11, v8

    .line 1301
    move-object/from16 v8, v28

    .line 1302
    .line 1303
    move-object/from16 v31, v20

    .line 1304
    .line 1305
    const-wide/16 v28, 0x0

    .line 1306
    .line 1307
    move-object/from16 v20, v18

    .line 1308
    .line 1309
    move-object/from16 v18, v17

    .line 1310
    .line 1311
    move-object v0, v12

    .line 1312
    move-object/from16 v12, p0

    .line 1313
    .line 1314
    move-object/from16 p0, v19

    .line 1315
    .line 1316
    move-object/from16 v19, v8

    .line 1317
    .line 1318
    move-object v8, v11

    .line 1319
    move-object v11, v3

    .line 1320
    move-object v3, v0

    .line 1321
    move-object/from16 v18, v20

    .line 1322
    .line 1323
    move-object/from16 v0, v27

    .line 1324
    .line 1325
    move-object/from16 v20, v31

    .line 1326
    .line 1327
    goto/16 :goto_176

    .line 1328
    .line 1329
    :cond_530
    :try_start_530
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1330
    .line 1331
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1332
    .line 1333
    .line 1334
    throw v0
    :try_end_536
    .catchall {:try_start_530 .. :try_end_536} :catchall_fb

    .line 1335
    :goto_536
    monitor-exit v4

    .line 1336
    throw v0

    .line 1337
    :goto_538
    monitor-exit v2

    .line 1338
    throw v0

    .line 1339
    :cond_53a
    :goto_53a
    return-void
.end method
