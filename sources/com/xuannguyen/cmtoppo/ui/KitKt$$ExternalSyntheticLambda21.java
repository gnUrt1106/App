package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda21 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Modifier f$0;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda21(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Modifier modifier = this.f$0;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                KitKt.Hairline(modifier, composer, Updater.updateChangedFlags(1));
                break;
            default:
                BoxKt.Box(modifier, composer, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
