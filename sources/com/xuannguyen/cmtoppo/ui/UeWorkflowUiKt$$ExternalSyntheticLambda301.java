package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda301 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ short f$4;
    public /* synthetic */ byte f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        short s = this.f$4;
        byte b = this.f$5;
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UeAnnotatedGuidePhoto(i, str, z, (Composer) obj, Updater.updateChangedFlags(s | 1), b);
        return Unit.INSTANCE;
    }
}
