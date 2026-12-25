package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.MutableState;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda37 implements Function0 {
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ MutableState f$2;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda37(String str, Function0 function0, MutableState mutableState) {
        this.f$0 = str;
        this.f$1 = function0;
        this.f$2 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = (String) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                MutableState mutableState = this.f$2;
                if (str.equals("recovery")) {
                    function0.invoke();
                } else if (Intrinsics.areEqual((String) mutableState.getValue(), str)) {
                    mutableState.setValue(null);
                }
                break;
            default:
                Function1 function1 = (Function1) this.f$0;
                Journey journey = (Journey) this.f$1;
                this.f$2.setValue(Boolean.FALSE);
                function1.invoke(journey);
                break;
        }
        return unit;
    }

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda37() {
    }
}
