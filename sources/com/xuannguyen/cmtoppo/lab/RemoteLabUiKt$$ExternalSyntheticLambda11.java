package com.xuannguyen.cmtoppo.lab;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda11 implements Function2 {
    public /* synthetic */ RemoteLabState f$0;
    public /* synthetic */ WorkflowState f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RemoteLabState remoteLabState = this.f$0;
        WorkflowState workflowState = this.f$1;
        String str = this.f$2;
        boolean z = this.f$3;
        Function0 function0 = this.f$4;
        Function0 function1 = this.f$5;
        Function3 function3 = this.f$6;
        Function1 function2 = this.f$7;
        int i = this.f$8;
        ((Integer) obj2).getClass();
        RemoteLabUiKt.RemoteSupportScreen(remoteLabState, workflowState, str, z, function0, function1, function3, function2, (Composer) obj, Updater.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
