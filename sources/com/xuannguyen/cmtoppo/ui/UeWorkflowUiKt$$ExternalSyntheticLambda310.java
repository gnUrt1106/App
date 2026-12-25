package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.text.KeyboardActionRunner;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda310 implements Function1 {
    public /* synthetic */ SoftwareKeyboardController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SoftwareKeyboardController softwareKeyboardController = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        Function0 function0 = this.f$3;
        ((KeyboardActionRunner) obj).getClass();
        if (softwareKeyboardController != null) {
            ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
        }
        if (z && z2 && function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
