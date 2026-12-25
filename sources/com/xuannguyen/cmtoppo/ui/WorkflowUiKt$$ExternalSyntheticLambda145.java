package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda145 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Function1 function1 = this.f$0;
                String str = this.f$1;
                this.f$2.setValue(Boolean.FALSE);
                function1.invoke(str);
                break;
            default:
                String str2 = this.f$1;
                Function1 function2 = this.f$0;
                MutableState mutableState = this.f$2;
                String string = StringsKt.trim(str2).toString();
                if (string.length() > 0) {
                    mutableState.setValue(Boolean.TRUE);
                    function2.invoke(string);
                }
                break;
        }
        return unit;
    }
}
