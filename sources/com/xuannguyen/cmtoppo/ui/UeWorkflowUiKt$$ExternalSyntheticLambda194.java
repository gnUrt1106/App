package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.text.AndroidCursorHandle_androidKt;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda194 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ UeWorkflowUiKt$$ExternalSyntheticLambda194(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((Integer) obj2).getClass();
                UeWorkflowUiKt.UeDownloadTargetHeaderCard((WorkflowState) this.f$0, this.f$1, (ComposableLambdaImpl) this.f$2, (Composer) obj, Updater.updateChangedFlags(385));
                break;
            default:
                ((Integer) obj2).getClass();
                AndroidCursorHandle_androidKt.m153CursorHandleUSBMPiE((OffsetProvider) this.f$0, (Modifier) this.f$2, this.f$1, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
