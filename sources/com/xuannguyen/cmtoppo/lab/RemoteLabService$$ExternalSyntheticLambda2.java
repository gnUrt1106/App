package com.xuannguyen.cmtoppo.lab;

import android.app.NotificationManager;
import android.util.Log;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.MediaType;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabService$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RemoteLabService f$0;

    public /* synthetic */ RemoteLabService$$ExternalSyntheticLambda2(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objCreateFailure;
        byte b = this.$r8$classId;
        RemoteLabService remoteLabService = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                DiscoveredAdbPorts discoveredAdbPorts = (DiscoveredAdbPorts) obj;
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                Unit unit = Unit.INSTANCE;
                discoveredAdbPorts.getClass();
                Integer num = discoveredAdbPorts.pairingPort;
                if (num == null || num.equals(remoteLabService.lastDetectedPairPort)) {
                    if (num == null && remoteLabService.lastDetectedPairPort != null) {
                        remoteLabService.lastDetectedPairPort = null;
                        try {
                            String string = remoteLabService.getString(R.string.remote_lab_pair_notif_closed);
                            string.getClass();
                            remoteLabService.startForeground(439, remoteLabService.buildPairNotification(null, string, false), 1073741824);
                            ((NotificationManager) remoteLabService.getSystemService(NotificationManager.class)).cancel(442);
                        } catch (Throwable th) {
                            ResultKt.createFailure(th);
                        }
                    }
                    break;
                } else {
                    remoteLabService.lastDetectedPairPort = num;
                    Log.i("CMT_REMOTE_LAB", "Pair watch detected pairing port " + num);
                    String string2 = remoteLabService.getString(R.string.remote_lab_pair_notif_found, num);
                    string2.getClass();
                    try {
                        remoteLabService.startForeground(442, remoteLabService.buildPairNotification(num, string2, true), 1073741824);
                        objCreateFailure = unit;
                    } catch (Throwable th2) {
                        objCreateFailure = ResultKt.createFailure(th2);
                    }
                    if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                        ((NotificationManager) remoteLabService.getSystemService(NotificationManager.class)).notify(442, remoteLabService.buildPairNotification(num, string2, true));
                    }
                }
                return unit;
            case 1:
                String str = (String) obj;
                MediaType mediaType2 = RemoteLabService.JSON_MEDIA;
                str.getClass();
                String string3 = remoteLabService.getString(R.string.remote_lab_log_adb_resume_failed, str);
                string3.getClass();
                return string3;
            case 2:
                String str2 = (String) obj;
                MediaType mediaType3 = RemoteLabService.JSON_MEDIA;
                str2.getClass();
                String string4 = remoteLabService.getString(R.string.remote_lab_log_resuming_boot, str2);
                string4.getClass();
                return string4;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                String str3 = (String) obj;
                MediaType mediaType4 = RemoteLabService.JSON_MEDIA;
                str3.getClass();
                String string5 = remoteLabService.getString(R.string.remote_lab_log_reconnecting, str3);
                string5.getClass();
                return string5;
            case 4:
                Integer num2 = (Integer) obj;
                num2.getClass();
                MediaType mediaType5 = RemoteLabService.JSON_MEDIA;
                String string6 = remoteLabService.getString(R.string.remote_lab_log_invalid_server, num2);
                string6.getClass();
                return string6;
            case 5:
                String str4 = (String) obj;
                MediaType mediaType6 = RemoteLabService.JSON_MEDIA;
                str4.getClass();
                String string7 = remoteLabService.getString(R.string.remote_lab_log_temp_disconnect, str4);
                string7.getClass();
                return string7;
            case 6:
                Integer num3 = (Integer) obj;
                num3.getClass();
                MediaType mediaType7 = RemoteLabService.JSON_MEDIA;
                String string8 = remoteLabService.getString(R.string.remote_lab_status_connecting_local_adb, num3);
                string8.getClass();
                return string8;
            case 7:
                String str5 = (String) obj;
                MediaType mediaType8 = RemoteLabService.JSON_MEDIA;
                str5.getClass();
                String string9 = remoteLabService.getString(R.string.remote_lab_log_starting, str5);
                string9.getClass();
                return string9;
            default:
                Integer num4 = (Integer) obj;
                num4.getClass();
                MediaType mediaType9 = RemoteLabService.JSON_MEDIA;
                String string10 = remoteLabService.getString(R.string.remote_lab_status_streams_running, num4);
                string10.getClass();
                return string10;
        }
    }
}
