package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda296 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ DownloadStepSlice f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda296(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                DownloadStepSlice downloadStepSlice = this.f$0;
                int i = this.f$1;
                ((Integer) obj2).intValue();
                WorkflowUiKt.RomPackageInfo(downloadStepSlice, (Composer) obj, Updater.updateChangedFlags(i | 1));
                break;
            case 1:
                DownloadStepSlice downloadStepSlice2 = this.f$0;
                int i2 = this.f$1;
                ((Integer) obj2).intValue();
                WorkflowUiKt.RomPackageInfo(downloadStepSlice2, (Composer) obj, Updater.updateChangedFlags(i2 | 1));
                break;
            case 2:
                DownloadStepSlice downloadStepSlice3 = this.f$0;
                int i3 = this.f$1;
                ((Integer) obj2).intValue();
                WorkflowUiKt.RomPackageInfo(downloadStepSlice3, (Composer) obj, Updater.updateChangedFlags(i3 | 1));
                break;
            default:
                DownloadStepSlice downloadStepSlice4 = this.f$0;
                int i4 = this.f$1;
                ((Integer) obj2).intValue();
                WorkflowUiKt.RomPackageInfo(downloadStepSlice4, (Composer) obj, Updater.updateChangedFlags(i4 | 1));
                break;
        }
        return unit;
    }
}
