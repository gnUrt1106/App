package com.xuannguyen.cmtoppo.ui;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UeWorkflowUiKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        UiAction.OpenStorageSettings openStorageSettings = UiAction.OpenStorageSettings.INSTANCE;
        UiAction.SelectVivoRfUpgradeFlow selectVivoRfUpgradeFlow = UiAction.SelectVivoRfUpgradeFlow.INSTANCE;
        UiAction.UpdateApp updateApp = UiAction.UpdateApp.INSTANCE;
        UiAction.OpenSystemUpdateSettings openSystemUpdateSettings = UiAction.OpenSystemUpdateSettings.INSTANCE;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                function1.invoke(UiAction.RunVivoRfQuickRecheck.INSTANCE);
                break;
            case 1:
                function1.invoke(openSystemUpdateSettings);
                break;
            case 2:
                function1.invoke(UiAction.RefreshDevice.INSTANCE);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                function1.invoke(openStorageSettings);
                break;
            case 4:
                function1.invoke(UiAction.StartVivoCnCameraRollback.INSTANCE);
                break;
            case 5:
                function1.invoke(UiAction.AllowMobileDownload.INSTANCE);
                break;
            case 6:
                function1.invoke(UiAction.PairPhone.INSTANCE);
                break;
            case 7:
                function1.invoke(UiAction.SendReport.INSTANCE);
                break;
            case 8:
                function1.invoke(openStorageSettings);
                break;
            case 9:
                function1.invoke(UiAction.ShowRecovery.INSTANCE);
                break;
            case 10:
                function1.invoke("");
                break;
            case 11:
                function1.invoke(UiAction.PrepareConnection.INSTANCE);
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                function1.invoke(UiAction.OpenWirelessDebugging.INSTANCE);
                break;
            case 13:
                function1.invoke(UiAction.CheckPayment.INSTANCE);
                break;
            case 14:
                function1.invoke(UiAction.OpenTelegramSupport.INSTANCE);
                break;
            case 15:
                function1.invoke(selectVivoRfUpgradeFlow);
                break;
            case 16:
                function1.invoke(UiAction.OpenRemoteLab.INSTANCE);
                break;
            case 17:
                function1.invoke(UiAction.SelectVivoZaloAudioFlow.INSTANCE);
                break;
            case 18:
                function1.invoke(selectVivoRfUpgradeFlow);
                break;
            case 19:
                function1.invoke(Boolean.FALSE);
                break;
            case 20:
                function1.invoke(Boolean.TRUE);
                break;
            case 21:
                function1.invoke(UiAction.CreateOrder.INSTANCE);
                break;
            case 22:
                function1.invoke(UiAction.SelectVivoGnssCard.INSTANCE);
                break;
            case 23:
                function1.invoke(openSystemUpdateSettings);
                break;
            case 24:
                function1.invoke(openSystemUpdateSettings);
                break;
            case 25:
                function1.invoke(UiAction.OpenPhotos.INSTANCE);
                break;
            case 26:
                function1.invoke(UiAction.RemovePhotosAiLabel.INSTANCE);
                break;
            case 27:
                function1.invoke(updateApp);
                break;
            case 28:
                function1.invoke(updateApp);
                break;
            default:
                function1.invoke(UiAction.CancelAppUpdate.INSTANCE);
                break;
        }
        return unit;
    }
}
