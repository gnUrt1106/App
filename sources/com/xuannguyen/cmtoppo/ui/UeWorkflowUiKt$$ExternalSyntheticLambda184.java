package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda184 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ byte f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        String str2 = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        String str3 = this.f$4;
        Modifier modifier = this.f$5;
        boolean z3 = this.f$6;
        Function0 function0 = this.f$7;
        int i = this.f$8;
        byte b = this.f$9;
        ((Integer) obj2).getClass();
        UeWorkflowUiKt.UeDataTile(str, str2, z, z2, str3, modifier, z3, function0, (Composer) obj, Updater.updateChangedFlags(i | 1), b);
        return Unit.INSTANCE;
    }
}
