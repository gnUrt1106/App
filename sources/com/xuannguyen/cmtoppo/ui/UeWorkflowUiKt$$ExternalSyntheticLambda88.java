package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda88 implements Function2 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ byte f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1 = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        byte b = this.f$5;
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UeSupportChannelsRow(function1, modifier, z, i, (Composer) obj, Updater.updateChangedFlags(i2 | 1), b);
        return Unit.INSTANCE;
    }
}
