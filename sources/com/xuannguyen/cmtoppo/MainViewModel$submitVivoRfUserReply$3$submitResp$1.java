package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.VivoSessionLicenseProof;
import com.xuannguyen.cmtoppo.service.ServiceClient;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$submitVivoRfUserReply$3$submitResp$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $cleanText;
    public final /* synthetic */ String $devHash;
    public final /* synthetic */ String $diagId;
    public final /* synthetic */ boolean $grantVoiceCallConsent;
    public final /* synthetic */ String $optionId;
    public final /* synthetic */ VivoSessionLicenseProof $proof;
    public final /* synthetic */ boolean $resolved;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$submitVivoRfUserReply$3$submitResp$1(MainViewModel mainViewModel, String str, String str2, String str3, String str4, boolean z, boolean z2, VivoSessionLicenseProof vivoSessionLicenseProof, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mainViewModel;
        this.$diagId = str;
        this.$devHash = str2;
        this.$optionId = str3;
        this.$cleanText = str4;
        this.$resolved = z;
        this.$grantVoiceCallConsent = z2;
        this.$proof = vivoSessionLicenseProof;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$submitVivoRfUserReply$3$submitResp$1(this.this$0, this.$diagId, this.$devHash, this.$optionId, this.$cleanText, this.$resolved, this.$grantVoiceCallConsent, this.$proof, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$submitVivoRfUserReply$3$submitResp$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        ServiceClient serviceClient = this.this$0.getServiceClient();
        String str = this.$optionId;
        return ServiceClient.submitVivoRfUserReply$default(serviceClient, this.$diagId, this.$devHash, (str == null || StringsKt.isBlank(str)) ? null : str, this.$cleanText, this.$resolved, false, this.$grantVoiceCallConsent, null, this.$proof, false, 160);
    }
}
