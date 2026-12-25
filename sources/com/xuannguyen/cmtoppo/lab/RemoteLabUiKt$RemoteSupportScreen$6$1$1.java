package com.xuannguyen.cmtoppo.lab;

import android.content.Context;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabUiKt$RemoteSupportScreen$6$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ byte $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RemoteLabUiKt$RemoteSupportScreen$6$1$1(Context context, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new RemoteLabUiKt$RemoteSupportScreen$6$1$1(this.$context, continuation, (byte) 0);
            case 1:
                return new RemoteLabUiKt$RemoteSupportScreen$6$1$1(this.$context, continuation, (byte) 1);
            default:
                return new RemoteLabUiKt$RemoteSupportScreen$6$1$1(this.$context, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                break;
            case 1:
                break;
        }
        return ((RemoteLabUiKt$RemoteSupportScreen$6$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        Context context = this.$context;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ExecutorService executorService = RemoteLabAdbHelper.nsdExecutor;
                return Boolean.valueOf(RemoteLabAdbHelper.isPaired(context));
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                Regex regex = RemoteLabLeaseStore.HEX_64_REGEX;
                return RemoteLabLeaseStore.readValid$default(context);
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ExecutorService executorService2 = RemoteLabAdbHelper.nsdExecutor;
                return Boolean.valueOf(RemoteLabAdbHelper.isPaired(context));
        }
    }
}
