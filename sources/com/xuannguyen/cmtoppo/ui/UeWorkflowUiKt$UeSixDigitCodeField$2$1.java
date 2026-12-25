package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeWorkflowUiKt$UeSixDigitCodeField$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $autoSubmit;
    public final /* synthetic */ MutableState $autoSubmittedCode$delegate;
    public final /* synthetic */ String $code;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ SoftwareKeyboardController $keyboardController;
    public final /* synthetic */ Function0 $onSubmitPair;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UeWorkflowUiKt$UeSixDigitCodeField$2$1(boolean z, String str, boolean z2, SoftwareKeyboardController softwareKeyboardController, Function0 function0, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$enabled = z;
        this.$code = str;
        this.$autoSubmit = z2;
        this.$keyboardController = softwareKeyboardController;
        this.$onSubmitPair = function0;
        this.$autoSubmittedCode$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UeWorkflowUiKt$UeSixDigitCodeField$2$1(this.$enabled, this.$code, this.$autoSubmit, this.$keyboardController, this.$onSubmitPair, this.$autoSubmittedCode$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        UeWorkflowUiKt$UeSixDigitCodeField$2$1 ueWorkflowUiKt$UeSixDigitCodeField$2$1 = (UeWorkflowUiKt$UeSixDigitCodeField$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        ueWorkflowUiKt$UeSixDigitCodeField$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        MutableState mutableState = this.$autoSubmittedCode$delegate;
        if (!this.$enabled || this.$code.length() < 6) {
            mutableState.setValue(null);
        } else {
            String str = this.$code;
            if (str.length() == 6 && this.$autoSubmit) {
                Map map = UeWorkflowUiKt.VN_CARRIER_VOLTE_SMS_MAP;
                if (!Intrinsics.areEqual((String) mutableState.getValue(), str)) {
                    mutableState.setValue(str);
                    SoftwareKeyboardController softwareKeyboardController = this.$keyboardController;
                    if (softwareKeyboardController != null) {
                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
                    }
                    Function0 function0 = this.$onSubmitPair;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
