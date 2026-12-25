package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda134 implements Function2 {
    public /* synthetic */ ElapsedTimerSlice f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ byte f$2;
    public /* synthetic */ byte f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ElapsedTimerSlice elapsedTimerSlice = this.f$0;
        boolean z = this.f$1;
        byte b = this.f$2;
        byte b2 = this.f$3;
        ((Integer) obj2).getClass();
        WorkflowUiKt.RootElapsedLine(elapsedTimerSlice, z, (Composer) obj, Updater.updateChangedFlags(b | 1), b2);
        return Unit.INSTANCE;
    }
}
