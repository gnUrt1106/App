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
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ WorkflowState f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ Function1 f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        RemoteLabUiKt.RemoteLabOverlay(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (Composer) obj, Updater.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
