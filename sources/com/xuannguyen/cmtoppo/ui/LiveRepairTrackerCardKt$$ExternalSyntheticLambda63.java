package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.TicketCardState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveRepairTrackerCardKt$$ExternalSyntheticLambda63 implements Function2 {
    public /* synthetic */ WorkflowState f$0;
    public /* synthetic */ TicketCardState f$1;
    public /* synthetic */ DebugSessionView f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ List f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        KitKt.RepairTimelineAndFooter(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, (Composer) obj, Updater.updateChangedFlags(65));
        return Unit.INSTANCE;
    }
}
