package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ BorderStroke f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ byte f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        long j = this.f$3;
        BorderStroke borderStroke = this.f$4;
        Function0 function0 = this.f$5;
        int i = this.f$6;
        byte b = this.f$7;
        ((Integer) obj2).getClass();
        KitKt.m679SecondaryButtonfWhpE4E(str, modifier, z, j, borderStroke, function0, (Composer) obj, Updater.updateChangedFlags(i | 1), b);
        return Unit.INSTANCE;
    }
}
