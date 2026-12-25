package com.xuannguyen.cmtoppo.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda214 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ ElapsedTimerSlice f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda214(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        ElapsedTimerSlice elapsedTimerSlice = this.f$0;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                int iIntValue = num.intValue();
                ComposerImpl composerImpl = (ComposerImpl) composer;
                if (!composerImpl.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composerImpl.skipToGroupEnd();
                } else {
                    WorkflowUiKt.BootWaitNotice(elapsedTimerSlice, composerImpl, 0);
                }
                break;
            case 1:
                num.getClass();
                WorkflowUiKt.BootWaitNotice(elapsedTimerSlice, composer, Updater.updateChangedFlags(1));
                break;
            case 2:
                num.getClass();
                WorkflowUiKt.BootDiagnosticElapsedLine(elapsedTimerSlice, composer, Updater.updateChangedFlags(1));
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                num.getClass();
                WorkflowUiKt.PreparationBytesAndEta(elapsedTimerSlice, composer, Updater.updateChangedFlags(1));
                break;
            default:
                num.getClass();
                WorkflowUiKt.PreparationBytesAndEta(elapsedTimerSlice, composer, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
