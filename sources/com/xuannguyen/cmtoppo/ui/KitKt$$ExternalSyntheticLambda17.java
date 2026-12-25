package com.xuannguyen.cmtoppo.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda17 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ byte f$6;

    public /* synthetic */ KitKt$$ExternalSyntheticLambda17(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) this.f$0;
                boolean z = this.f$1;
                Modifier modifier = this.f$2;
                boolean z2 = this.f$3;
                Function0 function0 = (Function0) this.f$4;
                int i = this.f$5;
                byte b2 = this.f$6;
                ((Integer) obj2).getClass();
                KitKt.PrimaryButton(str, z, modifier, z2, function0, (Composer) obj, Updater.updateChangedFlags(i | 1), b2);
                break;
            default:
                boolean z3 = this.f$1;
                Function1 function1 = (Function1) this.f$0;
                Modifier modifier2 = this.f$2;
                boolean z4 = this.f$3;
                CheckboxColors checkboxColors = (CheckboxColors) this.f$4;
                int i2 = this.f$5;
                byte b3 = this.f$6;
                ((Integer) obj2).getClass();
                ButtonKt.Checkbox(z3, function1, modifier2, z4, checkboxColors, (Composer) obj, Updater.updateChangedFlags(i2 | 1), b3);
                break;
        }
        return unit;
    }
}
