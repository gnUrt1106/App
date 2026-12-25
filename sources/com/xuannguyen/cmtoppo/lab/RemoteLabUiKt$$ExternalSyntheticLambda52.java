package com.xuannguyen.cmtoppo.lab;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.ui.KitKt;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda52 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ RemoteLabState f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ long f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z = this.f$0;
        RemoteLabState remoteLabState = this.f$1;
        String str = this.f$2;
        long j = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ColumnScopeInstance) obj).getClass();
        ComposerImpl composerImpl = (ComposerImpl) composer;
        if (composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            RemoteLabUiKt.m671ActiveStatusRowXOJAsU(DpKt.stringResource(R.string.remote_lab_status_label, composerImpl), DpKt.stringResource(z ? R.string.remote_lab_status_connected : R.string.remote_lab_status_reconnecting, composerImpl), z ? ColorKt.Success : ColorKt.Warning, composerImpl, 0);
            KitKt.Hairline(null, composerImpl, 0);
            RemoteLabUiKt.m671ActiveStatusRowXOJAsU(DpKt.stringResource(R.string.remote_lab_traffic_label, composerImpl), DpKt.stringResource(R.string.remote_lab_banner_metrics, new Object[]{Integer.valueOf(remoteLabState.activeStreams), RemoteLabUiKt.formatTransferBytes(remoteLabState.bytesFromPhone), RemoteLabUiKt.formatTransferBytes(remoteLabState.bytesFromOperator)}, composerImpl), ColorKt.Ink, composerImpl, 384);
            KitKt.Hairline(null, composerImpl, 0);
            RemoteLabUiKt.m671ActiveStatusRowXOJAsU(DpKt.stringResource(R.string.remote_lab_auto_resume_title, composerImpl), str, j, composerImpl, 0);
        } else {
            composerImpl.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
