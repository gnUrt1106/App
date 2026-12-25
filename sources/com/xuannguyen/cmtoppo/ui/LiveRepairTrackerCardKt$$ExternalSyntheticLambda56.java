package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda56 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ short f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        Function1 function1 = this.f$3;
        short s = this.f$4;
        ((Integer) obj2).getClass();
        KitKt.m677RepairCopyCodeChipRIQooxk(str, j, j2, function1, (Composer) obj, Updater.updateChangedFlags(s | 1));
        return Unit.INSTANCE;
    }
}
