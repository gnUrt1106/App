package com.xuannguyen.cmtoppo.download;

import android.content.Context;
import com.xuannguyen.cmtoppo.core.RomProfile;
import java.io.File;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RomDownloadService$Companion$runStagingSession$staged$2 extends FunctionReferenceImpl implements Function1 {
    public final /* synthetic */ Function0 $checkStopped;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function0 $currentState;
    public final /* synthetic */ Function0 $isStopped;
    public final /* synthetic */ File $job;
    public final /* synthetic */ long $preparedBytes;
    public final /* synthetic */ RomProfile $profile;
    public final /* synthetic */ Function4 $progress;
    public final /* synthetic */ DownloadState $saved;
    public final /* synthetic */ Ref$ObjectRef $store;
    public final /* synthetic */ Function1 $update;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RomDownloadService$Companion$runStagingSession$staged$2(Function1 function1, Function0 function0, DownloadState downloadState, long j, RomProfile romProfile, File file, Function0 function2, Function0 function3, Ref$ObjectRef ref$ObjectRef, Context context, Function4 function4) {
        super(1, Intrinsics.Kotlin.class, "stageExtracted", "runStagingSession$stageExtracted(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/xuannguyen/cmtoppo/download/DownloadState;JLcom/xuannguyen/cmtoppo/core/RomProfile;Ljava/io/File;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/Ref$ObjectRef;Landroid/content/Context;Lkotlin/jvm/functions/Function4;Ljava/io/File;)V", 0);
        this.$update = function1;
        this.$currentState = function0;
        this.$saved = downloadState;
        this.$preparedBytes = j;
        this.$profile = romProfile;
        this.$job = file;
        this.$isStopped = function2;
        this.$checkStopped = function3;
        this.$store = ref$ObjectRef;
        this.$context = context;
        this.$progress = function4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        File file = (File) obj;
        file.getClass();
        TuplesKt.runStagingSession$stageExtracted(this.$update, this.$currentState, this.$saved, this.$preparedBytes, this.$profile, this.$job, this.$isStopped, this.$checkStopped, this.$store, this.$context, this.$progress, file);
        return Unit.INSTANCE;
    }
}
