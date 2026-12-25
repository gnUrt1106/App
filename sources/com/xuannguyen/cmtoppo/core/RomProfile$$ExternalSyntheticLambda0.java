package com.xuannguyen.cmtoppo.core;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.Updater;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabService$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.lab.RemoteLabService$$ExternalSyntheticLambda7;
import com.xuannguyen.cmtoppo.lab.RemoteLabService$createAndroidEnvironment$1;
import com.xuannguyen.cmtoppo.lab.RemoteLabStrings;
import com.xuannguyen.cmtoppo.service.AppUpdateStore;
import com.xuannguyen.cmtoppo.ui.Journey;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.nio.file.AccessDeniedException;
import java.util.List;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import okhttp3.MediaType;
import org.conscrypt.ct.CTConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RomProfile$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RomProfile$$ExternalSyntheticLambda0(Object obj, byte b) {
        this.$r8$classId = b;
        this.f$0 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0280 A[PHI: r5
      0x0280: PHI (r5v1 boolean) = (r5v2 boolean), (r5v3 boolean) binds: [B:31:0x027e, B:27:0x0276] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws AccessDeniedException {
        boolean z;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                RomProfile romProfile = (RomProfile) this.f$0;
                if (!romProfile.getModern()) {
                    return null;
                }
                JSONObject jSONObject = romProfile.json;
                RuntimePackage runtimePackage = romProfile.runtime;
                if (runtimePackage != null) {
                    z = true;
                    boolean z2 = runtimePackage.getManifestIdentityRepair() ? z : false;
                    return new SourceCompatibility(jSONObject, z2);
                }
                z = true;
                if (romProfile.getOemManifestAlias()) {
                }
                return new SourceCompatibility(jSONObject, z2);
            case 1:
                RemoteLabService remoteLabService = (RemoteLabService) this.f$0;
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                String string = remoteLabService.getString(R.string.remote_lab_err_code_invalid);
                string.getClass();
                String string2 = remoteLabService.getString(R.string.remote_lab_status_finding_port);
                string2.getClass();
                String string3 = remoteLabService.getString(R.string.remote_lab_status_preparing_postboot);
                string3.getClass();
                String string4 = remoteLabService.getString(R.string.remote_lab_status_verifying_code);
                string4.getClass();
                String string5 = remoteLabService.getString(R.string.remote_lab_status_opening_ws);
                string5.getClass();
                String string6 = remoteLabService.getString(R.string.remote_lab_status_connected_ready);
                string6.getClass();
                String string7 = remoteLabService.getString(R.string.remote_lab_status_expired);
                string7.getClass();
                String string8 = remoteLabService.getString(R.string.remote_lab_status_ended);
                string8.getClass();
                String string9 = remoteLabService.getString(R.string.remote_lab_status_closed_or_expired);
                string9.getClass();
                String string10 = remoteLabService.getString(R.string.remote_lab_status_resuming_wifi_adb);
                string10.getClass();
                String string11 = remoteLabService.getString(R.string.remote_lab_status_reconnecting_server);
                string11.getClass();
                String string12 = remoteLabService.getString(R.string.remote_lab_notif_connected_hint);
                string12.getClass();
                String string13 = remoteLabService.getString(R.string.remote_lab_notif_reconnecting_network);
                string13.getClass();
                String string14 = remoteLabService.getString(R.string.remote_lab_reason_local_adb_dropped);
                string14.getClass();
                RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda2 = new RemoteLabService$$ExternalSyntheticLambda2((byte) 7);
                remoteLabService$$ExternalSyntheticLambda2.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabService$$ExternalSyntheticLambda7 remoteLabService$$ExternalSyntheticLambda7 = new RemoteLabService$$ExternalSyntheticLambda7((byte) 2);
                remoteLabService$$ExternalSyntheticLambda7.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabService$$ExternalSyntheticLambda7 remoteLabService$$ExternalSyntheticLambda8 = new RemoteLabService$$ExternalSyntheticLambda7((byte) 3);
                remoteLabService$$ExternalSyntheticLambda8.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda3 = new RemoteLabService$$ExternalSyntheticLambda2((byte) 1);
                remoteLabService$$ExternalSyntheticLambda3.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                String string15 = remoteLabService.getString(R.string.remote_lab_log_postboot_handsfree);
                string15.getClass();
                String string16 = remoteLabService.getString(R.string.remote_lab_log_postboot_unlock);
                string16.getClass();
                String string17 = remoteLabService.getString(R.string.remote_lab_log_postboot_perm_off);
                string17.getClass();
                String string18 = remoteLabService.getString(R.string.remote_lab_log_expired_cleanup);
                string18.getClass();
                RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda4 = new RemoteLabService$$ExternalSyntheticLambda2((byte) 2);
                remoteLabService$$ExternalSyntheticLambda4.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda5 = new RemoteLabService$$ExternalSyntheticLambda2((byte) 3);
                remoteLabService$$ExternalSyntheticLambda5.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                String string19 = remoteLabService.getString(R.string.remote_lab_log_ws_resumed);
                string19.getClass();
                String string20 = remoteLabService.getString(R.string.remote_lab_log_ws_connected);
                string20.getClass();
                String string21 = remoteLabService.getString(R.string.remote_lab_log_local_adb_lost);
                string21.getClass();
                RemoteLabService$$ExternalSyntheticLambda7 remoteLabService$$ExternalSyntheticLambda9 = new RemoteLabService$$ExternalSyntheticLambda7((byte) 1);
                remoteLabService$$ExternalSyntheticLambda9.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda6 = new RemoteLabService$$ExternalSyntheticLambda2((byte) 4);
                remoteLabService$$ExternalSyntheticLambda6.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda10 = new RemoteLabService$$ExternalSyntheticLambda2((byte) 5);
                remoteLabService$$ExternalSyntheticLambda10.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                String string22 = remoteLabService.getString(R.string.remote_lab_log_wifi_restored);
                string22.getClass();
                RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda11 = new RemoteLabService$$ExternalSyntheticLambda2((byte) 6);
                remoteLabService$$ExternalSyntheticLambda11.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabService$$ExternalSyntheticLambda2 remoteLabService$$ExternalSyntheticLambda12 = new RemoteLabService$$ExternalSyntheticLambda2((byte) 8);
                remoteLabService$$ExternalSyntheticLambda12.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabService$$ExternalSyntheticLambda7 remoteLabService$$ExternalSyntheticLambda13 = new RemoteLabService$$ExternalSyntheticLambda7((byte) 0);
                remoteLabService$$ExternalSyntheticLambda13.f$0 = remoteLabService;
                VarHandle.storeStoreFence();
                RemoteLabStrings remoteLabStrings = new RemoteLabStrings();
                remoteLabStrings.errCodeInvalid = string;
                remoteLabStrings.statusFindingPort = string2;
                remoteLabStrings.statusPreparingPostboot = string3;
                remoteLabStrings.statusVerifyingCode = string4;
                remoteLabStrings.statusOpeningWs = string5;
                remoteLabStrings.statusConnectedReady = string6;
                remoteLabStrings.statusExpired = string7;
                remoteLabStrings.statusEnded = string8;
                remoteLabStrings.statusClosedOrExpired = string9;
                remoteLabStrings.statusResumingWifiAdb = string10;
                remoteLabStrings.statusReconnectingServer = string11;
                remoteLabStrings.notifConnectedHint = string12;
                remoteLabStrings.notifReconnectingNetwork = string13;
                remoteLabStrings.reasonLocalAdbDropped = string14;
                remoteLabStrings.logStarting = remoteLabService$$ExternalSyntheticLambda2;
                remoteLabStrings.logAdbOk = remoteLabService$$ExternalSyntheticLambda7;
                remoteLabStrings.logAdbReconnected = remoteLabService$$ExternalSyntheticLambda8;
                remoteLabStrings.logAdbResumeFailed = remoteLabService$$ExternalSyntheticLambda3;
                remoteLabStrings.logPostbootHandsfree = string15;
                remoteLabStrings.logPostbootUnlock = string16;
                remoteLabStrings.logPostbootPermOff = string17;
                remoteLabStrings.logExpiredCleanup = string18;
                remoteLabStrings.logResumingBoot = remoteLabService$$ExternalSyntheticLambda4;
                remoteLabStrings.logReconnecting = remoteLabService$$ExternalSyntheticLambda5;
                remoteLabStrings.logWsResumed = string19;
                remoteLabStrings.logWsConnected = string20;
                remoteLabStrings.logLocalAdbLost = string21;
                remoteLabStrings.logClosed = remoteLabService$$ExternalSyntheticLambda9;
                remoteLabStrings.logInvalidServer = remoteLabService$$ExternalSyntheticLambda6;
                remoteLabStrings.logTempDisconnect = remoteLabService$$ExternalSyntheticLambda10;
                remoteLabStrings.logWifiRestored = string22;
                remoteLabStrings.statusConnectingLocalAdb = remoteLabService$$ExternalSyntheticLambda11;
                remoteLabStrings.statusStreamsRunning = remoteLabService$$ExternalSyntheticLambda12;
                remoteLabStrings.statusReconnectingIn = remoteLabService$$ExternalSyntheticLambda13;
                VarHandle.storeStoreFence();
                RemoteLabService$createAndroidEnvironment$1 remoteLabService$createAndroidEnvironment$1 = new RemoteLabService$createAndroidEnvironment$1();
                remoteLabService$createAndroidEnvironment$1.this$0 = remoteLabService;
                remoteLabService$createAndroidEnvironment$1.strings = remoteLabStrings;
                VarHandle.storeStoreFence();
                return remoteLabService$createAndroidEnvironment$1;
            case 2:
                File file = ((AppUpdateStore) this.f$0).directory;
                if (!file.exists() || FilesKt.deleteRecursively(file)) {
                    return unit;
                }
                throw new AccessDeniedException(file.getPath());
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                return Updater.mutableStateOf$default((Journey) this.f$0);
            case 4:
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) this.f$0;
                parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
                return unit;
            case 5:
                return ((List) this.f$0).iterator();
            default:
                return this.f$0;
        }
    }

    public /* synthetic */ RomProfile$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }
}
