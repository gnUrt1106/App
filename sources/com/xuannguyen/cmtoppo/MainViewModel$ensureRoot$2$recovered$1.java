package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$ensureRoot$2$recovered$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $j;
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$ensureRoot$2$recovered$1(File file, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$j = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        File file = this.$j;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MainViewModel$ensureRoot$2$recovered$1 mainViewModel$ensureRoot$2$recovered$1 = new MainViewModel$ensureRoot$2$recovered$1(file, continuation, (byte) 0);
                mainViewModel$ensureRoot$2$recovered$1.L$0 = obj;
                return mainViewModel$ensureRoot$2$recovered$1;
            default:
                MainViewModel$ensureRoot$2$recovered$1 mainViewModel$ensureRoot$2$recovered$2 = new MainViewModel$ensureRoot$2$recovered$1(file, continuation, (byte) 1);
                mainViewModel$ensureRoot$2$recovered$2.L$0 = obj;
                return mainViewModel$ensureRoot$2$recovered$2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((MainViewModel$ensureRoot$2$recovered$1) create((IShellBridge) obj, (Continuation) obj2)).invokeSuspend(unit);
                return unit;
            default:
                return ((MainViewModel$ensureRoot$2$recovered$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objCreateFailure;
        byte b = this.$r8$classId;
        File file = this.$j;
        Object obj2 = this.L$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ((IShellBridge) obj2).rootOnce(file.getAbsolutePath());
                return Unit.INSTANCE;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                try {
                    File file2 = new File(file, "vivo.postfix.failed");
                    if (!file2.isFile()) {
                        file2 = null;
                    }
                    objCreateFailure = file2 != null ? FilesKt.readText(file2, Charsets.UTF_8) : null;
                    break;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                String str = (String) (objCreateFailure instanceof Result.Failure ? null : objCreateFailure);
                return str == null ? "" : str;
        }
    }
}
