package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$sendVivoRfFollowUp$1$res$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $devHash;
    public final /* synthetic */ String $diagId;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$sendVivoRfFollowUp$1$res$1(MainViewModel mainViewModel, String str, String str2, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$diagId = str;
        this.$devHash = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$sendVivoRfFollowUp$1$res$1(this.this$0, this.$diagId, this.$devHash, continuation, (byte) 0);
            case 1:
                return new MainViewModel$sendVivoRfFollowUp$1$res$1(this.this$0, this.$diagId, this.$devHash, continuation, (byte) 1);
            default:
                return new MainViewModel$sendVivoRfFollowUp$1$res$1(this.this$0, this.$diagId, this.$devHash, continuation, (byte) 2);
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
        return ((MainViewModel$sendVivoRfFollowUp$1$res$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        String str = this.$devHash;
        String str2 = this.$diagId;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                break;
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                break;
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                break;
        }
        return mainViewModel.getServiceClient().pollVivoRfDiagnosisStatus(str2, str);
    }
}
