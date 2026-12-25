package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WorkflowUiKt$$ExternalSyntheticLambda39 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ WorkflowUiKt$$ExternalSyntheticLambda39(Function1 function1, byte b) {
        this.$r8$classId = b;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        JourneyEvent.DismissRequestConfirmation dismissRequestConfirmation = JourneyEvent.DismissRequestConfirmation.INSTANCE;
        UiAction.SendReport sendReport = UiAction.SendReport.INSTANCE;
        UiAction.OpenStorageSettings openStorageSettings = UiAction.OpenStorageSettings.INSTANCE;
        UiAction.ConnectPhone connectPhone = UiAction.ConnectPhone.INSTANCE;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                function1.invoke(dismissRequestConfirmation);
                break;
            case 1:
                function1.invoke(UiAction.PauseDownload.INSTANCE);
                break;
            case 2:
                function1.invoke(UiAction.CheckPayment.INSTANCE);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                function1.invoke(UiAction.Reboot.INSTANCE);
                break;
            case 4:
                function1.invoke(dismissRequestConfirmation);
                break;
            case 5:
                function1.invoke(sendReport);
                break;
            case 6:
                function1.invoke(UiAction.CheckTemporaryRoot.INSTANCE);
                break;
            case 7:
                function1.invoke(connectPhone);
                break;
            case 8:
                function1.invoke(UiAction.RestartPhoneForRoot.INSTANCE);
                break;
            case 9:
                function1.invoke(UiAction.ResetPendingOta.INSTANCE);
                break;
            case 10:
                function1.invoke(UiAction.CleanupSnapshot.INSTANCE);
                break;
            case 11:
                function1.invoke(openStorageSettings);
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                function1.invoke(connectPhone);
                break;
            case 13:
                function1.invoke(connectPhone);
                break;
            case 14:
                function1.invoke(UiAction.OpenSupport.INSTANCE);
                break;
            case 15:
                function1.invoke(sendReport);
                break;
            case 16:
                function1.invoke(UiAction.ExportLogs.INSTANCE);
                break;
            case 17:
                function1.invoke(UiAction.CheckAppUpdate.INSTANCE);
                break;
            case 18:
                function1.invoke(UiAction.CheckKeepProfiles.INSTANCE);
                break;
            case 19:
                function1.invoke(UiAction.AllowMobileDownload.INSTANCE);
                break;
            default:
                function1.invoke(openStorageSettings);
                break;
        }
        return unit;
    }
}
