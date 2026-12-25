package com.xuannguyen.cmtoppo.ui;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.theme.ColorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda271 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ DownloadStepSlice f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda271(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        DownloadStepSlice downloadStepSlice = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    KitKt.m676Notice3IgeMak(DpKt.stringResource(R.string.x10_preparation_note, composerImpl), ColorKt.Warning, null, composerImpl, 48, 4);
                    WorkflowUiKt.RomPackageInfo(downloadStepSlice, composerImpl, 0);
                }
                break;
            default:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                if (!composerImpl2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    if (downloadStepSlice.downloadBytes > 0) {
                        composerImpl2.startReplaceGroup(-1590130240);
                        TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.service_download_size, new Object[]{WorkflowUiKt.fileSize(downloadStepSlice.downloadBytes, composerImpl2, 0)}, composerImpl2), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, composerImpl2, 384, 0, 262138);
                    } else {
                        composerImpl2.startReplaceGroup(2083255044);
                    }
                    composerImpl2.end(false);
                    composerImpl2.startReplaceGroup(-2049249157);
                    TextKt.m246TextNvy7gAk(DpKt.stringResource(R.string.ue_card_footer_price_qr, composerImpl2), null, ColorKt.Muted, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((Typography) composerImpl2.consume(TypographyKt.LocalTypography)).bodySmall, composerImpl2, 384, 0, 131066);
                    composerImpl2.end(false);
                }
                break;
        }
        return unit;
    }
}
