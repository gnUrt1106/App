package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$prepareBootDiagnostic$1$6 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $boot;
    public final /* synthetic */ File $j;
    public final /* synthetic */ IShellBridge $service;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$prepareBootDiagnostic$1$6(File file, int i, IShellBridge iShellBridge, Continuation continuation) {
        super(2, continuation);
        this.$j = file;
        this.$boot = i;
        this.$service = iShellBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$prepareBootDiagnostic$1$6(this.$j, this.$boot, this.$service, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        MainViewModel$prepareBootDiagnostic$1$6 mainViewModel$prepareBootDiagnostic$1$6 = (MainViewModel$prepareBootDiagnostic$1$6) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        mainViewModel$prepareBootDiagnostic$1$6.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        File file = this.$j;
        if (Intrinsics.areEqual(file.getName(), "99559a68-bd62-4096-85de-9340ccd4c2b9")) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_BOOT_CHECK_ACCESS_PAUSED");
            return null;
        }
        int i = this.$boot;
        if (i < 0) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        File file2 = new File(file, ObjectListKt$$ExternalSyntheticOutline0.m("boot-check-", i, ".requested"));
        if (!file2.createNewFile()) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_BOOT_CHECK_ALREADY_REQUESTED");
            return null;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
        try {
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            this.$service.rootOnce(file.getAbsolutePath());
            return Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ResultKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
