package com.xuannguyen.cmtoppo.lab;

import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.ui.UiAction;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda22 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        UiAction.RequestSupport requestSupport = UiAction.RequestSupport.INSTANCE;
        UiAction.ConnectPhone connectPhone = UiAction.ConnectPhone.INSTANCE;
        UiAction.SendReport sendReport = UiAction.SendReport.INSTANCE;
        UiAction.OpenWirelessDebugging openWirelessDebugging = UiAction.OpenWirelessDebugging.INSTANCE;
        UiAction.RefreshDevice refreshDevice = UiAction.RefreshDevice.INSTANCE;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                function1.invoke(UiAction.OpenDeviceSettings.INSTANCE);
                break;
            case 1:
                function1.invoke(openWirelessDebugging);
                break;
            case 2:
                function1.invoke(UiAction.PairPhone.INSTANCE);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                function1.invoke(openWirelessDebugging);
                break;
            case 4:
                function1.invoke(UiAction.ExportRecovery.INSTANCE);
                break;
            case 5:
                function1.invoke(UiAction.RequestUnsupportedBuildSupport.INSTANCE);
                break;
            case 6:
                function1.invoke(refreshDevice);
                break;
            case 7:
                function1.invoke(UiAction.OpenSupport.INSTANCE);
                break;
            case 8:
                function1.invoke(refreshDevice);
                break;
            case 9:
                function1.invoke(refreshDevice);
                break;
            case 10:
                function1.invoke(requestSupport);
                break;
            case 11:
                function1.invoke(refreshDevice);
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                function1.invoke(requestSupport);
                break;
            case 13:
                function1.invoke(refreshDevice);
                break;
            case 14:
                function1.invoke(sendReport);
                break;
            case 15:
                function1.invoke(UiAction.RestartForStagedUpdate.INSTANCE);
                break;
            case 16:
                function1.invoke(UiAction.ResetPendingOta.INSTANCE);
                break;
            case 17:
                function1.invoke(UiAction.RestartPhoneForRoot.INSTANCE);
                break;
            case 18:
                function1.invoke(connectPhone);
                break;
            case 19:
                function1.invoke(UiAction.OpenStorageSettings.INSTANCE);
                break;
            case 20:
                function1.invoke(UiAction.OpenBatterySettings.INSTANCE);
                break;
            case 21:
                function1.invoke(connectPhone);
                break;
            case 22:
                function1.invoke(openWirelessDebugging);
                break;
            case 23:
                function1.invoke(UiAction.OpenWifiSettings.INSTANCE);
                break;
            case 24:
                function1.invoke(UiAction.UpdateApp.INSTANCE);
                break;
            case 25:
                function1.invoke(UiAction.OpenDebugBridge.INSTANCE);
                break;
            case 26:
                function1.invoke(UiAction.DismissTicket.INSTANCE);
                break;
            case 27:
                function1.invoke(sendReport);
                break;
            case 28:
                function1.invoke(UiAction.OpenTelegramSupport.INSTANCE);
                break;
            default:
                UiAction.SelectVivoGnssMethod selectVivoGnssMethod = new UiAction.SelectVivoGnssMethod();
                selectVivoGnssMethod.method = "quick";
                VarHandle.storeStoreFence();
                function1.invoke(selectVivoGnssMethod);
                break;
        }
        return unit;
    }
}
