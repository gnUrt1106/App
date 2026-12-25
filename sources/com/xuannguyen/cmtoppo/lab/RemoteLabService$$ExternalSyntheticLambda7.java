package com.xuannguyen.cmtoppo.lab;

import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.jvm.functions.Function2;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabService$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ RemoteLabService f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        RemoteLabService remoteLabService = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                Long l = (Long) obj;
                l.getClass();
                String str = (String) obj2;
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                str.getClass();
                String string = remoteLabService.getString(R.string.remote_lab_status_reconnecting_in, l, str);
                string.getClass();
                return string;
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                String str2 = (String) obj2;
                MediaType mediaType2 = RemoteLabService.JSON_MEDIA;
                str2.getClass();
                String string2 = remoteLabService.getString(R.string.remote_lab_log_closed, num, str2);
                string2.getClass();
                return string2;
            case 2:
                Integer num2 = (Integer) obj;
                num2.getClass();
                Integer num3 = (Integer) obj2;
                num3.getClass();
                MediaType mediaType3 = RemoteLabService.JSON_MEDIA;
                String string3 = remoteLabService.getString(R.string.remote_lab_log_adb_ok, num2, num3);
                string3.getClass();
                return string3;
            default:
                Integer num4 = (Integer) obj;
                num4.getClass();
                Integer num5 = (Integer) obj2;
                num5.getClass();
                MediaType mediaType4 = RemoteLabService.JSON_MEDIA;
                String string4 = remoteLabService.getString(R.string.remote_lab_log_adb_reconnected, num4, num5);
                string4.getClass();
                return string4;
        }
    }
}
