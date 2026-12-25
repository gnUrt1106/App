package com.xuannguyen.cmtoppo.ui;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.MainViewModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeWorkflowUiKt$UeActivationCard$5$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $expired$delegate;
    public final /* synthetic */ MutableState $qr$delegate;
    public final /* synthetic */ int $qrAttempt;
    public final /* synthetic */ MutableState $qrError$delegate;
    public final /* synthetic */ String $qrUrl;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UeWorkflowUiKt$UeActivationCard$5$1(String str, int i, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Continuation continuation) {
        super(2, continuation);
        this.$qrUrl = str;
        this.$qrAttempt = i;
        this.$qrError$delegate = mutableState;
        this.$expired$delegate = mutableState2;
        this.$qr$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UeWorkflowUiKt$UeActivationCard$5$1(this.$qrUrl, this.$qrAttempt, this.$qrError$delegate, this.$expired$delegate, this.$qr$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UeWorkflowUiKt$UeActivationCard$5$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        MutableState mutableState = this.$qrError$delegate;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState2 = this.$qr$delegate;
        String str = this.$qrUrl;
        Continuation continuation = null;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            Map map = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
            mutableState.setValue(Boolean.FALSE);
            if (StringsKt.isBlank(str) || ((Boolean) this.$expired$delegate.getValue()).booleanValue()) {
                mutableState2.setValue(null);
                return unit;
            }
            Bitmap bitmap = this.$qrAttempt == 0 ? (Bitmap) UeWorkflowUiKt.ueQrBitmapCache.get(str) : null;
            if (bitmap != null) {
                mutableState2.setValue(bitmap);
                return unit;
            }
            mutableState2.setValue(null);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            MainViewModel.C00553 c00553 = new MainViewModel.C00553(str, continuation, (byte) 10);
            this.label = true;
            obj = DelayKt.withContext(defaultIoScheduler, c00553, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (!z) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap2 = (Bitmap) obj;
        if (bitmap2 != null) {
            UeWorkflowUiKt.ueQrBitmapCache.put(str, bitmap2);
        }
        Map map2 = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
        mutableState2.setValue(bitmap2);
        mutableState.setValue(Boolean.valueOf(bitmap2 == null));
        return unit;
    }
}
