package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda18 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ byte f$3;
    public /* synthetic */ byte f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        byte b = this.f$3;
        byte b2 = this.f$4;
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UeVivoTwoPhaseOverviewCard(modifier, z, z2, (Composer) obj, Updater.updateChangedFlags(b | 1), b2);
        return Unit.INSTANCE;
    }
}
