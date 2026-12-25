package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.VivoSessionLicenseProof;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$sendVivoRfFollowUp$1$submitResp$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $cleanText;
    public final /* synthetic */ String $devHash;
    public final /* synthetic */ String $diagId;
    public final /* synthetic */ VivoSessionLicenseProof $proof;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$sendVivoRfFollowUp$1$submitResp$1(MainViewModel mainViewModel, String str, String str2, VivoSessionLicenseProof vivoSessionLicenseProof, String str3, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 2;
        this.this$0 = mainViewModel;
        this.$diagId = str;
        this.$devHash = str2;
        this.$proof = vivoSessionLicenseProof;
        this.$cleanText = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new MainViewModel$sendVivoRfFollowUp$1$submitResp$1(this.this$0, this.$diagId, this.$devHash, this.$cleanText, this.$proof, continuation, (byte) 0);
            case 1:
                return new MainViewModel$sendVivoRfFollowUp$1$submitResp$1(this.this$0, this.$diagId, this.$devHash, this.$cleanText, this.$proof, continuation, (byte) 1);
            default:
                return new MainViewModel$sendVivoRfFollowUp$1$submitResp$1(this.this$0, this.$diagId, this.$devHash, this.$proof, this.$cleanText, continuation);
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
                return ((MainViewModel$sendVivoRfFollowUp$1$submitResp$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            case 1:
                ((MainViewModel$sendVivoRfFollowUp$1$submitResp$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return unit;
            default:
                return ((MainViewModel$sendVivoRfFollowUp$1$submitResp$1) create(coroutineScope, continuation)).invokeSuspend(unit);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.$r8$classId;
        MainViewModel mainViewModel = this.this$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                return ServiceClient.submitVivoRfUserReply$default(mainViewModel.getServiceClient(), this.$diagId, this.$devHash, null, this.$cleanText, false, false, false, null, this.$proof, true, 228);
            case 1:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                ServiceClient.submitVivoRfDiagnosisVerify$default(mainViewModel.getServiceClient(), this.$diagId, this.$devHash, this.$cleanText, this.$proof);
                return Unit.INSTANCE;
            default:
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                return ServiceClient.submitVivoRfDiagnosticSnapshot$default(mainViewModel.getServiceClient(), this.$diagId, this.$devHash, this.$proof, false, this.$cleanText, 40);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainViewModel$sendVivoRfFollowUp$1$submitResp$1(MainViewModel mainViewModel, String str, String str2, String str3, VivoSessionLicenseProof vivoSessionLicenseProof, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = mainViewModel;
        this.$diagId = str;
        this.$devHash = str2;
        this.$cleanText = str3;
        this.$proof = vivoSessionLicenseProof;
    }
}
