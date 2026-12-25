package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import java.time.Instant;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeWorkflowUiKt$UeActivationCard$4$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $expired$delegate;
    public final /* synthetic */ boolean $isIntl;
    public final /* synthetic */ ServiceReceipt $receipt;
    public final /* synthetic */ MutableState $remainingSec$delegate;
    public final /* synthetic */ boolean $renewing;
    public long J$0;
    public /* synthetic */ Object L$0;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UeWorkflowUiKt$UeActivationCard$4$1(boolean z, boolean z2, MutableState mutableState, ServiceReceipt serviceReceipt, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$renewing = z;
        this.$isIntl = z2;
        this.$remainingSec$delegate = mutableState;
        this.$receipt = serviceReceipt;
        this.$expired$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UeWorkflowUiKt$UeActivationCard$4$1 ueWorkflowUiKt$UeActivationCard$4$1 = new UeWorkflowUiKt$UeActivationCard$4$1(this.$renewing, this.$isIntl, this.$remainingSec$delegate, this.$receipt, this.$expired$delegate, continuation);
        ueWorkflowUiKt$UeActivationCard$4$1.L$0 = obj;
        return ueWorkflowUiKt$UeActivationCard$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UeWorkflowUiKt$UeActivationCard$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Object objCreateFailure;
        long jLongValue;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        MutableState mutableState = this.$remainingSec$delegate;
        Unit unit = Unit.INSTANCE;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            if (this.$renewing || this.$isIntl) {
                Map map = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
                mutableState.setValue(null);
                return unit;
            }
            ServiceReceipt serviceReceipt = this.$receipt;
            if (serviceReceipt != null) {
                try {
                    str = serviceReceipt.qrExpiresAt;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
            } else {
                str = null;
            }
            objCreateFailure = new Long(Instant.parse(str).toEpochMilli());
            if (objCreateFailure instanceof Result.Failure) {
                objCreateFailure = null;
            }
            Long l = (Long) objCreateFailure;
            if (l == null) {
                return unit;
            }
            jLongValue = l.longValue();
        } else {
            if (!z) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jLongValue = this.J$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            long jCurrentTimeMillis = jLongValue - System.currentTimeMillis();
            if (jCurrentTimeMillis <= 0) {
                Long l2 = new Long(0L);
                Map map2 = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
                mutableState.setValue(l2);
                this.$expired$delegate.setValue(Boolean.TRUE);
                return unit;
            }
            Long l3 = new Long((jCurrentTimeMillis + 999) / 1000);
            Map map3 = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
            mutableState.setValue(l3);
            this.L$0 = null;
            this.J$0 = jLongValue;
            this.label = true;
        } while (DelayKt.delay(1000L, this) != coroutineSingletons);
        return coroutineSingletons;
    }
}
