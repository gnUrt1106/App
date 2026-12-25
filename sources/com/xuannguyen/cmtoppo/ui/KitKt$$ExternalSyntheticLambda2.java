package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Status f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ byte f$4;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda2(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Status status = this.f$0;
                float f = this.f$1;
                boolean z = this.f$2;
                int i = this.f$3;
                byte b2 = this.f$4;
                ((Integer) obj2).getClass();
                KitKt.m683StatusGlyphuFdPcIQ(status, f, z, (Composer) obj, Updater.updateChangedFlags(i | 1), b2);
                break;
            default:
                Status status2 = this.f$0;
                float f2 = this.f$1;
                boolean z2 = this.f$2;
                int i2 = this.f$3;
                byte b3 = this.f$4;
                ((Integer) obj2).getClass();
                KitKt.m683StatusGlyphuFdPcIQ(status2, f2, z2, (Composer) obj, Updater.updateChangedFlags(i2 | 1), b3);
                break;
        }
        return unit;
    }
}
