package com.xuannguyen.cmtoppo;

import androidx.compose.runtime.Composer;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MainActivity f$0;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        MainActivity mainActivity = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                return MainActivity.onCreate$lambda$3(mainActivity, composer, iIntValue);
            default:
                return MainActivity.onCreate$lambda$3$lambda$2(mainActivity, composer, iIntValue);
        }
    }
}
