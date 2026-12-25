package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda26 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ byte f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ byte f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        Object obj3 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        byte b = this.f$4;
        Function1 function1 = this.f$5;
        Function1 function2 = this.f$6;
        int i = this.f$7;
        byte b2 = this.f$8;
        ((Integer) obj2).getClass();
        KitKt.m681SegmentedControlVKlzAeY(list, obj3, modifier, z, b, function1, function2, (Composer) obj, Updater.updateChangedFlags(i | 1), b2);
        return Unit.INSTANCE;
    }
}
