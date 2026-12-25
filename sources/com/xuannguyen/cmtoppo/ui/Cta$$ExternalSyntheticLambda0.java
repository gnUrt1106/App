package com.xuannguyen.cmtoppo.ui;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.service.OperationKeepAliveService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.Util;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Cta$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
            case 1:
            case 2:
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
            case 4:
                return unit;
            case 5:
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.protocols(UnsignedKt.listOf(Protocol.HTTP_1_1));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                timeUnit.getClass();
                builder.connectTimeout = Util.checkDuration(15L, timeUnit);
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                timeUnit2.getClass();
                builder.readTimeout = Util.checkDuration(0L, timeUnit2);
                builder.writeTimeout = Util.checkDuration(30L, timeUnit);
                builder.followRedirects = false;
                builder.followSslRedirects = false;
                return builder.build();
            case 6:
                return Updater.mutableStateOf$default(null);
            case 7:
                return Updater.mutableStateOf$default("");
            case 8:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 9:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 10:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 11:
                return unit;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                return Long.valueOf(System.nanoTime() / 1000000);
            case 13:
                AtomicBoolean atomicBoolean = OperationKeepAliveService.running;
                return new Handler(Looper.getMainLooper());
            case 14:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 15:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 16:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 17:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 18:
                return Updater.mutableStateOf$default("");
            case 19:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 20:
                return Updater.mutableStateOf$default(Boolean.valueOf(!Intrinsics.areEqual(Resources.getSystem().getConfiguration().getLocales().get(0).getLanguage(), "vi")));
            case 21:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 22:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 23:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 24:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 25:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 26:
                return Updater.mutableStateOf$default(Boolean.valueOf(!Intrinsics.areEqual(Resources.getSystem().getConfiguration().getLocales().get(0).getLanguage(), "vi")));
            case 27:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            case 28:
                return Updater.mutableStateOf$default(Boolean.FALSE);
            default:
                return Updater.mutableStateOf$default(Boolean.FALSE);
        }
    }
}
