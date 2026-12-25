package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public interface UiAction extends Serializable {

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AcceptRemoteLabInvite implements UiAction {
        public String code;
        public String sessionId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AcceptRemoteLabInvite)) {
                return false;
            }
            AcceptRemoteLabInvite acceptRemoteLabInvite = (AcceptRemoteLabInvite) obj;
            return this.code.equals(acceptRemoteLabInvite.code) && this.sessionId.equals(acceptRemoteLabInvite.sessionId);
        }

        public final int hashCode() {
            return this.sessionId.hashCode() + (this.code.hashCode() * 31);
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("AcceptRemoteLabInvite(code=", this.code, ", sessionId=", this.sessionId, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AllowMobileDownload implements UiAction {
        public static final AllowMobileDownload INSTANCE = new AllowMobileDownload();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AllowMobileDownload);
        }

        public final int hashCode() {
            return 1526306196;
        }

        public final String toString() {
            return "AllowMobileDownload";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ApplyPhotosAiLabel implements UiAction {
        public static final ApplyPhotosAiLabel INSTANCE = new ApplyPhotosAiLabel();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ApplyPhotosAiLabel);
        }

        public final int hashCode() {
            return -985939876;
        }

        public final String toString() {
            return "ApplyPhotosAiLabel";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ApplyVivoRfAiRecipe implements UiAction {
        public static final ApplyVivoRfAiRecipe INSTANCE = new ApplyVivoRfAiRecipe();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ApplyVivoRfAiRecipe);
        }

        public final int hashCode() {
            return 1073780133;
        }

        public final String toString() {
            return "ApplyVivoRfAiRecipe";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class AutoRebootStage2 implements UiAction {
        public static final AutoRebootStage2 INSTANCE = new AutoRebootStage2();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AutoRebootStage2);
        }

        public final int hashCode() {
            return -551820985;
        }

        public final String toString() {
            return "AutoRebootStage2";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CancelAppUpdate implements UiAction {
        public static final CancelAppUpdate INSTANCE = new CancelAppUpdate();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CancelAppUpdate);
        }

        public final int hashCode() {
            return -2069761007;
        }

        public final String toString() {
            return "CancelAppUpdate";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CancelConnection implements UiAction {
        public static final CancelConnection INSTANCE = new CancelConnection();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CancelConnection);
        }

        public final int hashCode() {
            return -1411807753;
        }

        public final String toString() {
            return "CancelConnection";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CancelEngine implements UiAction {
        public static final CancelEngine INSTANCE = new CancelEngine();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CancelEngine);
        }

        public final int hashCode() {
            return -1644792357;
        }

        public final String toString() {
            return "CancelEngine";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CancelPreparation implements UiAction {
        public static final CancelPreparation INSTANCE = new CancelPreparation();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CancelPreparation);
        }

        public final int hashCode() {
            return 438567582;
        }

        public final String toString() {
            return "CancelPreparation";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Check implements UiAction {
        public static final Check INSTANCE = new Check();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Check);
        }

        public final int hashCode() {
            return 2045034857;
        }

        public final String toString() {
            return "Check";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CheckAppUpdate implements UiAction {
        public static final CheckAppUpdate INSTANCE = new CheckAppUpdate();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckAppUpdate);
        }

        public final int hashCode() {
            return -888756511;
        }

        public final String toString() {
            return "CheckAppUpdate";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CheckKeepProfiles implements UiAction {
        public static final CheckKeepProfiles INSTANCE = new CheckKeepProfiles();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckKeepProfiles);
        }

        public final int hashCode() {
            return 1708533400;
        }

        public final String toString() {
            return "CheckKeepProfiles";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CheckPayment implements UiAction {
        public static final CheckPayment INSTANCE = new CheckPayment();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckPayment);
        }

        public final int hashCode() {
            return -266317731;
        }

        public final String toString() {
            return "CheckPayment";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CheckPhotosAiLabel implements UiAction {
        public static final CheckPhotosAiLabel INSTANCE = new CheckPhotosAiLabel();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckPhotosAiLabel);
        }

        public final int hashCode() {
            return -1795929854;
        }

        public final String toString() {
            return "CheckPhotosAiLabel";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CheckSimLock implements UiAction {
        public static final CheckSimLock INSTANCE = new CheckSimLock();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckSimLock);
        }

        public final int hashCode() {
            return -1681796871;
        }

        public final String toString() {
            return "CheckSimLock";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CheckTemporaryRoot implements UiAction {
        public static final CheckTemporaryRoot INSTANCE = new CheckTemporaryRoot();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckTemporaryRoot);
        }

        public final int hashCode() {
            return -2085510166;
        }

        public final String toString() {
            return "CheckTemporaryRoot";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CheckVivoRfHistory implements UiAction {
        public static final CheckVivoRfHistory INSTANCE = new CheckVivoRfHistory();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckVivoRfHistory);
        }

        public final int hashCode() {
            return -489426549;
        }

        public final String toString() {
            return "CheckVivoRfHistory";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CheckWorker implements UiAction {
        public static final CheckWorker INSTANCE = new CheckWorker();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckWorker);
        }

        public final int hashCode() {
            return 1590005319;
        }

        public final String toString() {
            return "CheckWorker";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ChooseRom implements UiAction {
        public static final ChooseRom INSTANCE = new ChooseRom();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ChooseRom);
        }

        public final int hashCode() {
            return -1283701734;
        }

        public final String toString() {
            return "ChooseRom";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CleanTemporaryRoot implements UiAction {
        public static final CleanTemporaryRoot INSTANCE = new CleanTemporaryRoot();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CleanTemporaryRoot);
        }

        public final int hashCode() {
            return -1204050871;
        }

        public final String toString() {
            return "CleanTemporaryRoot";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CleanupSnapshot implements UiAction {
        public static final CleanupSnapshot INSTANCE = new CleanupSnapshot();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CleanupSnapshot);
        }

        public final int hashCode() {
            return -1198701655;
        }

        public final String toString() {
            return "CleanupSnapshot";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ConfirmSimLock implements UiAction {
        public static final ConfirmSimLock INSTANCE = new ConfirmSimLock();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ConfirmSimLock);
        }

        public final int hashCode() {
            return -1186804607;
        }

        public final String toString() {
            return "ConfirmSimLock";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ConnectPhone implements UiAction {
        public static final ConnectPhone INSTANCE = new ConnectPhone();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ConnectPhone);
        }

        public final int hashCode() {
            return -1814136029;
        }

        public final String toString() {
            return "ConnectPhone";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ConsumeVivoDeepGnssAdvance implements UiAction {
        public static final ConsumeVivoDeepGnssAdvance INSTANCE = new ConsumeVivoDeepGnssAdvance();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ConsumeVivoDeepGnssAdvance);
        }

        public final int hashCode() {
            return 1179436742;
        }

        public final String toString() {
            return "ConsumeVivoDeepGnssAdvance";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ContactTicket implements UiAction {
        public static final ContactTicket INSTANCE = new ContactTicket();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ContactTicket);
        }

        public final int hashCode() {
            return 1467207341;
        }

        public final String toString() {
            return "ContactTicket";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CopyDeviceSupportSummary implements UiAction {
        public static final CopyDeviceSupportSummary INSTANCE = new CopyDeviceSupportSummary();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CopyDeviceSupportSummary);
        }

        public final int hashCode() {
            return -1380402719;
        }

        public final String toString() {
            return "CopyDeviceSupportSummary";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CopySupport implements UiAction {
        public static final CopySupport INSTANCE = new CopySupport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CopySupport);
        }

        public final int hashCode() {
            return -1766106565;
        }

        public final String toString() {
            return "CopySupport";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CreateOrder implements UiAction {
        public static final CreateOrder INSTANCE = new CreateOrder();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CreateOrder);
        }

        public final int hashCode() {
            return 203064147;
        }

        public final String toString() {
            return "CreateOrder";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class CreateUsdtOrder implements UiAction {
        public static final CreateUsdtOrder INSTANCE = new CreateUsdtOrder();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CreateUsdtOrder);
        }

        public final int hashCode() {
            return -1559283259;
        }

        public final String toString() {
            return "CreateUsdtOrder";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class DismissTicket implements UiAction {
        public static final DismissTicket INSTANCE = new DismissTicket();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DismissTicket);
        }

        public final int hashCode() {
            return 1033004439;
        }

        public final String toString() {
            return "DismissTicket";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class DownloadRom implements UiAction {
        public static final DownloadRom INSTANCE = new DownloadRom();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DownloadRom);
        }

        public final int hashCode() {
            return -499672119;
        }

        public final String toString() {
            return "DownloadRom";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ExportLogs implements UiAction {
        public static final ExportLogs INSTANCE = new ExportLogs();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ExportLogs);
        }

        public final int hashCode() {
            return 1340279746;
        }

        public final String toString() {
            return "ExportLogs";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ExportRecovery implements UiAction {
        public static final ExportRecovery INSTANCE = new ExportRecovery();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ExportRecovery);
        }

        public final int hashCode() {
            return -1551399896;
        }

        public final String toString() {
            return "ExportRecovery";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Home implements UiAction {
        public static final Home INSTANCE = new Home();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Home);
        }

        public final int hashCode() {
            return -903706530;
        }

        public final String toString() {
            return "Home";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenBatterySettings implements UiAction {
        public static final OpenBatterySettings INSTANCE = new OpenBatterySettings();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenBatterySettings);
        }

        public final int hashCode() {
            return -801799097;
        }

        public final String toString() {
            return "OpenBatterySettings";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenDebugBridge implements UiAction {
        public static final OpenDebugBridge INSTANCE = new OpenDebugBridge();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenDebugBridge);
        }

        public final int hashCode() {
            return 826671667;
        }

        public final String toString() {
            return "OpenDebugBridge";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenDeviceSettings implements UiAction {
        public static final OpenDeviceSettings INSTANCE = new OpenDeviceSettings();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenDeviceSettings);
        }

        public final int hashCode() {
            return -914179390;
        }

        public final String toString() {
            return "OpenDeviceSettings";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenLegacyCmtApp implements UiAction {
        public static final OpenLegacyCmtApp INSTANCE = new OpenLegacyCmtApp();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenLegacyCmtApp);
        }

        public final int hashCode() {
            return -753184247;
        }

        public final String toString() {
            return "OpenLegacyCmtApp";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenPhotos implements UiAction {
        public static final OpenPhotos INSTANCE = new OpenPhotos();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenPhotos);
        }

        public final int hashCode() {
            return 1382871978;
        }

        public final String toString() {
            return "OpenPhotos";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenRemoteLab implements UiAction {
        public static final OpenRemoteLab INSTANCE = new OpenRemoteLab();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenRemoteLab);
        }

        public final int hashCode() {
            return 1940478878;
        }

        public final String toString() {
            return "OpenRemoteLab";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenReportSupport implements UiAction {
        public static final OpenReportSupport INSTANCE = new OpenReportSupport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenReportSupport);
        }

        public final int hashCode() {
            return -1007442766;
        }

        public final String toString() {
            return "OpenReportSupport";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenStorageSettings implements UiAction {
        public static final OpenStorageSettings INSTANCE = new OpenStorageSettings();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenStorageSettings);
        }

        public final int hashCode() {
            return 1798818485;
        }

        public final String toString() {
            return "OpenStorageSettings";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenSupport implements UiAction {
        public static final OpenSupport INSTANCE = new OpenSupport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenSupport);
        }

        public final int hashCode() {
            return -1340114490;
        }

        public final String toString() {
            return "OpenSupport";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenSupportWithSummary implements UiAction {
        public static final OpenSupportWithSummary INSTANCE = new OpenSupportWithSummary();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenSupportWithSummary);
        }

        public final int hashCode() {
            return 1675934298;
        }

        public final String toString() {
            return "OpenSupportWithSummary";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenSystemUpdateSettings implements UiAction {
        public static final OpenSystemUpdateSettings INSTANCE = new OpenSystemUpdateSettings();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenSystemUpdateSettings);
        }

        public final int hashCode() {
            return 1800007556;
        }

        public final String toString() {
            return "OpenSystemUpdateSettings";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenTelegramSupport implements UiAction {
        public static final OpenTelegramSupport INSTANCE = new OpenTelegramSupport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenTelegramSupport);
        }

        public final int hashCode() {
            return -618246523;
        }

        public final String toString() {
            return "OpenTelegramSupport";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenTelegramSupportWithSummary implements UiAction {
        public static final OpenTelegramSupportWithSummary INSTANCE = new OpenTelegramSupportWithSummary();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenTelegramSupportWithSummary);
        }

        public final int hashCode() {
            return 328976443;
        }

        public final String toString() {
            return "OpenTelegramSupportWithSummary";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenTutorial implements UiAction {
        public static final OpenTutorial INSTANCE = new OpenTutorial();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenTutorial);
        }

        public final int hashCode() {
            return -1032359865;
        }

        public final String toString() {
            return "OpenTutorial";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenVivoGnssSheet implements UiAction {
        public static final OpenVivoGnssSheet INSTANCE = new OpenVivoGnssSheet();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenVivoGnssSheet);
        }

        public final int hashCode() {
            return 1528698243;
        }

        public final String toString() {
            return "OpenVivoGnssSheet";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenWifiSettings implements UiAction {
        public static final OpenWifiSettings INSTANCE = new OpenWifiSettings();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenWifiSettings);
        }

        public final int hashCode() {
            return -585723199;
        }

        public final String toString() {
            return "OpenWifiSettings";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class OpenWirelessDebugging implements UiAction {
        public static final OpenWirelessDebugging INSTANCE = new OpenWirelessDebugging();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OpenWirelessDebugging);
        }

        public final int hashCode() {
            return -1443685849;
        }

        public final String toString() {
            return "OpenWirelessDebugging";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PairPhone implements UiAction {
        public static final PairPhone INSTANCE = new PairPhone();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PairPhone);
        }

        public final int hashCode() {
            return 698050197;
        }

        public final String toString() {
            return "PairPhone";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PauseDownload implements UiAction {
        public static final PauseDownload INSTANCE = new PauseDownload();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PauseDownload);
        }

        public final int hashCode() {
            return 380495871;
        }

        public final String toString() {
            return "PauseDownload";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PrepareBootDiagnostic implements UiAction {
        public static final PrepareBootDiagnostic INSTANCE = new PrepareBootDiagnostic();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PrepareBootDiagnostic);
        }

        public final int hashCode() {
            return 1367697281;
        }

        public final String toString() {
            return "PrepareBootDiagnostic";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PrepareConnection implements UiAction {
        public static final PrepareConnection INSTANCE = new PrepareConnection();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PrepareConnection);
        }

        public final int hashCode() {
            return -487760346;
        }

        public final String toString() {
            return "PrepareConnection";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class PrepareDevicePackage implements UiAction {
        public static final PrepareDevicePackage INSTANCE = new PrepareDevicePackage();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PrepareDevicePackage);
        }

        public final int hashCode() {
            return 1888582856;
        }

        public final String toString() {
            return "PrepareDevicePackage";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ProbeRoot implements UiAction {
        public static final ProbeRoot INSTANCE = new ProbeRoot();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ProbeRoot);
        }

        public final int hashCode() {
            return 851781779;
        }

        public final String toString() {
            return "ProbeRoot";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Reboot implements UiAction {
        public static final Reboot INSTANCE = new Reboot();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Reboot);
        }

        public final int hashCode() {
            return -601839772;
        }

        public final String toString() {
            return "Reboot";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RefreshDevice implements UiAction {
        public static final RefreshDevice INSTANCE = new RefreshDevice();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RefreshDevice);
        }

        public final int hashCode() {
            return -1386956686;
        }

        public final String toString() {
            return "RefreshDevice";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RefreshVivoRfAiDiagnosis implements UiAction {
        public static final RefreshVivoRfAiDiagnosis INSTANCE = new RefreshVivoRfAiDiagnosis();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RefreshVivoRfAiDiagnosis);
        }

        public final int hashCode() {
            return -7765011;
        }

        public final String toString() {
            return "RefreshVivoRfAiDiagnosis";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RemovePhotosAiLabel implements UiAction {
        public static final RemovePhotosAiLabel INSTANCE = new RemovePhotosAiLabel();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RemovePhotosAiLabel);
        }

        public final int hashCode() {
            return 1958138984;
        }

        public final String toString() {
            return "RemovePhotosAiLabel";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RequestPhotosAiLabel implements UiAction {
        public static final RequestPhotosAiLabel INSTANCE = new RequestPhotosAiLabel();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RequestPhotosAiLabel);
        }

        public final int hashCode() {
            return -83993829;
        }

        public final String toString() {
            return "RequestPhotosAiLabel";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RequestSupport implements UiAction {
        public static final RequestSupport INSTANCE = new RequestSupport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RequestSupport);
        }

        public final int hashCode() {
            return 597325567;
        }

        public final String toString() {
            return "RequestSupport";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RequestUnsupportedBuildSupport implements UiAction {
        public static final RequestUnsupportedBuildSupport INSTANCE = new RequestUnsupportedBuildSupport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RequestUnsupportedBuildSupport);
        }

        public final int hashCode() {
            return 1527267206;
        }

        public final String toString() {
            return "RequestUnsupportedBuildSupport";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ResetPendingOta implements UiAction {
        public static final ResetPendingOta INSTANCE = new ResetPendingOta();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetPendingOta);
        }

        public final int hashCode() {
            return -1168299051;
        }

        public final String toString() {
            return "ResetPendingOta";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RestartForStagedUpdate implements UiAction {
        public static final RestartForStagedUpdate INSTANCE = new RestartForStagedUpdate();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RestartForStagedUpdate);
        }

        public final int hashCode() {
            return 1265530024;
        }

        public final String toString() {
            return "RestartForStagedUpdate";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RestartPhoneForRoot implements UiAction {
        public static final RestartPhoneForRoot INSTANCE = new RestartPhoneForRoot();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RestartPhoneForRoot);
        }

        public final int hashCode() {
            return -1508087219;
        }

        public final String toString() {
            return "RestartPhoneForRoot";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ResumeDownload implements UiAction {
        public static final ResumeDownload INSTANCE = new ResumeDownload();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ResumeDownload);
        }

        public final int hashCode() {
            return 197982356;
        }

        public final String toString() {
            return "ResumeDownload";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RetryCompletion implements UiAction {
        public static final RetryCompletion INSTANCE = new RetryCompletion();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RetryCompletion);
        }

        public final int hashCode() {
            return 1876838341;
        }

        public final String toString() {
            return "RetryCompletion";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RetryVivoPostFix implements UiAction {
        public static final RetryVivoPostFix INSTANCE = new RetryVivoPostFix();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RetryVivoPostFix);
        }

        public final int hashCode() {
            return -175484352;
        }

        public final String toString() {
            return "RetryVivoPostFix";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RunVivoGnssQuickFix implements UiAction {
        public static final RunVivoGnssQuickFix INSTANCE = new RunVivoGnssQuickFix();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RunVivoGnssQuickFix);
        }

        public final int hashCode() {
            return 383093671;
        }

        public final String toString() {
            return "RunVivoGnssQuickFix";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RunVivoGnssQuickFixReset implements UiAction {
        public static final RunVivoGnssQuickFixReset INSTANCE = new RunVivoGnssQuickFixReset();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RunVivoGnssQuickFixReset);
        }

        public final int hashCode() {
            return 966119912;
        }

        public final String toString() {
            return "RunVivoGnssQuickFixReset";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RunVivoRfAiDiagnosis implements UiAction {
        public static final RunVivoRfAiDiagnosis INSTANCE = new RunVivoRfAiDiagnosis();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RunVivoRfAiDiagnosis);
        }

        public final int hashCode() {
            return 540903869;
        }

        public final String toString() {
            return "RunVivoRfAiDiagnosis";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class RunVivoRfQuickRecheck implements UiAction {
        public static final RunVivoRfQuickRecheck INSTANCE = new RunVivoRfQuickRecheck();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RunVivoRfQuickRecheck);
        }

        public final int hashCode() {
            return -634896268;
        }

        public final String toString() {
            return "RunVivoRfQuickRecheck";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SelectVivoCnCameraMode implements UiAction {
        public String mode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SelectVivoCnCameraMode) && this.mode.equals(((SelectVivoCnCameraMode) obj).mode);
        }

        public final int hashCode() {
            return this.mode.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("SelectVivoCnCameraMode(mode=", this.mode, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SelectVivoGnssCard implements UiAction {
        public static final SelectVivoGnssCard INSTANCE = new SelectVivoGnssCard();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SelectVivoGnssCard);
        }

        public final int hashCode() {
            return -1410498978;
        }

        public final String toString() {
            return "SelectVivoGnssCard";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SelectVivoGnssMethod implements UiAction {
        public String method;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SelectVivoGnssMethod) && this.method.equals(((SelectVivoGnssMethod) obj).method);
        }

        public final int hashCode() {
            return this.method.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("SelectVivoGnssMethod(method=", this.method, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SelectVivoMarket implements UiAction {
        public String market;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SelectVivoMarket) && this.market.equals(((SelectVivoMarket) obj).market);
        }

        public final int hashCode() {
            return this.market.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("SelectVivoMarket(market=", this.market, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SelectVivoRfMode implements UiAction {
        public String mode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SelectVivoRfMode) && this.mode.equals(((SelectVivoRfMode) obj).mode);
        }

        public final int hashCode() {
            return this.mode.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("SelectVivoRfMode(mode=", this.mode, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SelectVivoRfUpgradeFlow implements UiAction {
        public static final SelectVivoRfUpgradeFlow INSTANCE = new SelectVivoRfUpgradeFlow();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SelectVivoRfUpgradeFlow);
        }

        public final int hashCode() {
            return 1469973967;
        }

        public final String toString() {
            return "SelectVivoRfUpgradeFlow";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SelectVivoZaloAudioFlow implements UiAction {
        public static final SelectVivoZaloAudioFlow INSTANCE = new SelectVivoZaloAudioFlow();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SelectVivoZaloAudioFlow);
        }

        public final int hashCode() {
            return -289177197;
        }

        public final String toString() {
            return "SelectVivoZaloAudioFlow";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SendReport implements UiAction {
        public static final SendReport INSTANCE = new SendReport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SendReport);
        }

        public final int hashCode() {
            return 1573782299;
        }

        public final String toString() {
            return "SendReport";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SendRequest implements UiAction {
        public static final SendRequest INSTANCE = new SendRequest();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SendRequest);
        }

        public final int hashCode() {
            return 1543700872;
        }

        public final String toString() {
            return "SendRequest";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SendVivoRfFollowUp implements UiAction {
        public String text;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SendVivoRfFollowUp) && this.text.equals(((SendVivoRfFollowUp) obj).text);
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("SendVivoRfFollowUp(text=", this.text, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SetVivoGnssColdReset implements UiAction {
        public boolean enabled;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetVivoGnssColdReset) && this.enabled == ((SetVivoGnssColdReset) obj).enabled;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        public final String toString() {
            return "SetVivoGnssColdReset(enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SetVivoGnssDeepRevert implements UiAction {
        public boolean revert;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetVivoGnssDeepRevert) && this.revert == ((SetVivoGnssDeepRevert) obj).revert;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.revert);
        }

        public final String toString() {
            return "SetVivoGnssDeepRevert(revert=" + this.revert + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SetVivoGnssIsolateCarGps implements UiAction {
        public final boolean enabled;

        public SetVivoGnssIsolateCarGps(boolean z) {
            this.enabled = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetVivoGnssIsolateCarGps) && this.enabled == ((SetVivoGnssIsolateCarGps) obj).enabled;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        public final String toString() {
            return "SetVivoGnssIsolateCarGps(enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SetVivoRfUserSymptom implements UiAction {
        public String symptom;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetVivoRfUserSymptom) && this.symptom.equals(((SetVivoRfUserSymptom) obj).symptom);
        }

        public final int hashCode() {
            return this.symptom.hashCode();
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("SetVivoRfUserSymptom(symptom=", this.symptom, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SetVivoZaloAudioRevert implements UiAction {
        public boolean revert;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetVivoZaloAudioRevert) && this.revert == ((SetVivoZaloAudioRevert) obj).revert;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.revert);
        }

        public final String toString() {
            return "SetVivoZaloAudioRevert(revert=" + this.revert + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ShowRecovery implements UiAction {
        public static final ShowRecovery INSTANCE = new ShowRecovery();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ShowRecovery);
        }

        public final int hashCode() {
            return -1070066127;
        }

        public final String toString() {
            return "ShowRecovery";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class ShowSession implements UiAction {
        public static final ShowSession INSTANCE = new ShowSession();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ShowSession);
        }

        public final int hashCode() {
            return -1210341254;
        }

        public final String toString() {
            return "ShowSession";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class Start implements UiAction {
        public static final Start INSTANCE = new Start();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Start);
        }

        public final int hashCode() {
            return 2060165315;
        }

        public final String toString() {
            return "Start";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class StartVivoCnCameraRollback implements UiAction {
        public static final StartVivoCnCameraRollback INSTANCE = new StartVivoCnCameraRollback();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof StartVivoCnCameraRollback);
        }

        public final int hashCode() {
            return 728363171;
        }

        public final String toString() {
            return "StartVivoCnCameraRollback";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class StartVivoDeepGnss implements UiAction {
        public final boolean revert;

        public StartVivoDeepGnss(boolean z) {
            this.revert = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StartVivoDeepGnss) && this.revert == ((StartVivoDeepGnss) obj).revert;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.revert);
        }

        public final String toString() {
            return "StartVivoDeepGnss(revert=" + this.revert + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SubmitUsdt implements UiAction {
        public String network;
        public String txId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubmitUsdt)) {
                return false;
            }
            SubmitUsdt submitUsdt = (SubmitUsdt) obj;
            return this.network.equals(submitUsdt.network) && Intrinsics.areEqual(this.txId, submitUsdt.txId);
        }

        public final int hashCode() {
            return this.txId.hashCode() + (this.network.hashCode() * 31);
        }

        public final String toString() {
            return ObjectListKt$$ExternalSyntheticOutline0.m("SubmitUsdt(network=", this.network, ", txId=", this.txId, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class SubmitVivoRfUserReply implements UiAction {
        public final String freeText;
        public final boolean grantVoiceCallConsent;
        public final String optionId;
        public final boolean resolved;

        public SubmitVivoRfUserReply(String str, String str2, boolean z, boolean z2) {
            str2.getClass();
            this.optionId = str;
            this.freeText = str2;
            this.resolved = z;
            this.grantVoiceCallConsent = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubmitVivoRfUserReply)) {
                return false;
            }
            SubmitVivoRfUserReply submitVivoRfUserReply = (SubmitVivoRfUserReply) obj;
            return Intrinsics.areEqual(this.optionId, submitVivoRfUserReply.optionId) && Intrinsics.areEqual(this.freeText, submitVivoRfUserReply.freeText) && this.resolved == submitVivoRfUserReply.resolved && this.grantVoiceCallConsent == submitVivoRfUserReply.grantVoiceCallConsent;
        }

        public final int hashCode() {
            String str = this.optionId;
            return Boolean.hashCode(this.grantVoiceCallConsent) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.freeText), 31, this.resolved);
        }

        public final String toString() {
            StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("SubmitVivoRfUserReply(optionId=", this.optionId, ", freeText=", this.freeText, ", resolved=");
            sbM3m.append(this.resolved);
            sbM3m.append(", grantVoiceCallConsent=");
            sbM3m.append(this.grantVoiceCallConsent);
            sbM3m.append(")");
            return sbM3m.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class UpdateApp implements UiAction {
        public static final UpdateApp INSTANCE = new UpdateApp();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof UpdateApp);
        }

        public final int hashCode() {
            return 26930297;
        }

        public final String toString() {
            return "UpdateApp";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
    public final class VerifyVivoStage2Postboot implements UiAction {
        public static final VerifyVivoStage2Postboot INSTANCE = new VerifyVivoStage2Postboot();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VerifyVivoStage2Postboot);
        }

        public final int hashCode() {
            return 853676746;
        }

        public final String toString() {
            return "VerifyVivoStage2Postboot";
        }
    }
}
