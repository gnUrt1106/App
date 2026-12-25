package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda310 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ ElapsedTimerSlice f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda310(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                WorkflowUiKt.FlashElapsedLine(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(49));
                break;
            default:
                ((Integer) obj2).getClass();
                WorkflowUiKt.FlashElapsedLine(this.f$0, this.f$1, (Composer) obj, Updater.updateChangedFlags(49));
                break;
        }
        return unit;
    }
}
