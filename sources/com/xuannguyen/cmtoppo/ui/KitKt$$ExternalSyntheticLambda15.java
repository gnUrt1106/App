package com.xuannguyen.cmtoppo.ui;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KitKt$$ExternalSyntheticLambda15 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ HapticFeedback f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                HapticFeedback hapticFeedback = this.f$0;
                Function0 function0 = this.f$1;
                hapticFeedback.mo417performHapticFeedbackCdsT49E(6);
                function0.invoke();
                break;
            default:
                HapticFeedback hapticFeedback2 = this.f$0;
                Function0 function1 = this.f$1;
                hapticFeedback2.mo417performHapticFeedbackCdsT49E(6);
                function1.invoke();
                break;
        }
        return unit;
    }
}
