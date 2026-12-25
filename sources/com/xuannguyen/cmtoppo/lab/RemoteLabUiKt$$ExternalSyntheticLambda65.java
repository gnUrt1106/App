package com.xuannguyen.cmtoppo.lab;

import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.text.TextStyle;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda65 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ short f$3;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda65(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) this.f$0;
                String str2 = (String) this.f$1;
                long j = this.f$2;
                short s = this.f$3;
                ((Integer) obj2).getClass();
                RemoteLabUiKt.m671ActiveStatusRowXOJAsU(str, str2, j, (Composer) obj, Updater.updateChangedFlags(s | 1));
                break;
            case 1:
                long j2 = this.f$2;
                TextStyle textStyle = (TextStyle) this.f$0;
                Function2 function2 = (Function2) this.f$1;
                short s2 = this.f$3;
                ((Integer) obj2).getClass();
                LayoutUtilKt.m251ProvideContentColorTextStyle3JVO9M(j2, textStyle, function2, (Composer) obj, Updater.updateChangedFlags(s2 | 1));
                break;
            default:
                long j3 = this.f$2;
                TextStyle textStyle2 = (TextStyle) this.f$0;
                Function2 function3 = (Function2) this.f$1;
                short s3 = this.f$3;
                ((Integer) obj2).getClass();
                LayoutUtilKt.m249Decoration3JVO9M(j3, textStyle2, function3, (Composer) obj, Updater.updateChangedFlags(s3 | 1));
                break;
        }
        return unit;
    }
}
