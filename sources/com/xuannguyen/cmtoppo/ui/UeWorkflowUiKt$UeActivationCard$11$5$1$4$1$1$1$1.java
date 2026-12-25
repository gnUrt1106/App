package com.xuannguyen.cmtoppo.ui;

import android.content.Context;
import android.graphics.Bitmap;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Bitmap $qrBitmap;
    public final /* synthetic */ byte $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1(Context context, Bitmap bitmap, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$context = context;
        this.$qrBitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return new UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1(this.$context, this.$qrBitmap, continuation, (byte) 0);
            default:
                return new UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1(this.$context, this.$qrBitmap, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
            default:
                ((UeWorkflowUiKt$UeActivationCard$11$5$1$4$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                break;
        }
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Bitmap bitmap = this.$qrBitmap;
        Context context = this.$context;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                if (bitmap != null) {
                    KitKt.savePaymentQr(context, bitmap);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                ResultKt.throwOnFailure(obj);
                if (bitmap != null) {
                    KitKt.savePaymentQr(context, bitmap);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m$1("Required value was null.");
                return null;
        }
    }
}
