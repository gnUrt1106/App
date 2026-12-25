package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda330 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ short f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ short f$5;
    public /* synthetic */ byte f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        short s = this.f$3;
        String str2 = this.f$4;
        short s2 = this.f$5;
        byte b = this.f$6;
        ((Integer) obj2).getClass();
        WorkflowUiKt.Progress(f, str, z, s, str2, (Composer) obj, Updater.updateChangedFlags(s2 | 1), b);
        return Unit.INSTANCE;
    }
}
