package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivationCardKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MutableState mutableState = this.f$0;
                MutableState mutableState2 = this.f$1;
                String str = (String) obj;
                str.getClass();
                mutableState.setValue(str);
                mutableState2.setValue(Boolean.FALSE);
                break;
            default:
                MutableState mutableState3 = this.f$0;
                MutableState mutableState4 = this.f$1;
                String str2 = (String) obj;
                str2.getClass();
                mutableState3.setValue(str2);
                mutableState4.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }
}
