package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.KeepCompletion$Cleanup;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$refreshBody$4$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $jDone;
    public final /* synthetic */ String $outcome;
    public final /* synthetic */ byte $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$refreshBody$4$1(String str, File file, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 3;
        this.$outcome = str;
        this.$jDone = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        File file = this.$jDone;
        String str = this.$outcome;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$refreshBody$4$1(file, str, continuation, (byte) 0);
            case 1:
                return new MainViewModel$refreshBody$4$1(file, str, continuation, (byte) 1);
            case 2:
                return new MainViewModel$refreshBody$4$1(file, str, continuation, (byte) 2);
            default:
                return new MainViewModel$refreshBody$4$1(str, file, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((MainViewModel$refreshBody$4$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 1:
                ((MainViewModel$refreshBody$4$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            case 2:
                ((MainViewModel$refreshBody$4$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            default:
                return ((MainViewModel$refreshBody$4$1) create(coroutineScope, continuation)).invokeSuspend(unit);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        File file = this.$jDone;
        String str = this.$outcome;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                SimUpgrade.recordCleanup(file, KeepCompletion$Cleanup.Done, "POSTBOOT_ADB_" + str);
                return unit;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                SimUpgrade.recordCleanup(file, KeepCompletion$Cleanup.Done, Intrinsics.areEqual(str, "CLEAN_BOOT_OBSERVED") ? "MANUAL_CLEAN_BOOT_OBSERVED" : "MANUAL_CHECK_ABSENT");
                return unit;
            case 2:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                KeepCompletion$Cleanup keepCompletion$Cleanup = KeepCompletion$Cleanup.Done;
                str.getClass();
                SimUpgrade.recordCleanup(file, keepCompletion$Cleanup, str);
                return unit;
            default:
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                boolean zCleanupSettled = false;
                if (StringsKt.contains(str, "CMT_TEMP_ROOT", false)) {
                    file.getClass();
                    if (SimUpgrade.cleanupSettled(file)) {
                        zCleanupSettled = true;
                    } else {
                        SimUpgrade.recordCleanup(file, KeepCompletion$Cleanup.Failed, str);
                    }
                } else {
                    zCleanupSettled = SimUpgrade.cleanupSettled(file);
                }
                return Boolean.valueOf(zCleanupSettled);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$refreshBody$4$1(File file, String str, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$jDone = file;
        this.$outcome = str;
    }
}
