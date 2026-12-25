package com.xuannguyen.cmtoppo.lab;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.BuildConfig;
import com.xuannguyen.cmtoppo.DeviceKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.MediaType;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Context f$0;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda2(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objCreateFailure;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Context context = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                RemoteLabUiKt.stop$app(context);
                return unit;
            case 1:
                return Long.valueOf(DeviceKt.freeBytes(context));
            case 2:
                MediaType mediaType2 = RemoteLabService.JSON_MEDIA;
                RemoteLabUiKt.stop$app(context);
                return unit;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                MediaType mediaType3 = RemoteLabService.JSON_MEDIA;
                RemoteLabUiKt.stopPairWatch$app(context);
                return unit;
            case 4:
                try {
                    context.startActivity(new Intent("android.settings.USER_SETTINGS").addFlags(268435456));
                    objCreateFailure = unit;
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                }
                if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                    try {
                        context.startActivity(new Intent("android.settings.SETTINGS").addFlags(268435456));
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                    break;
                }
                return unit;
            default:
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("Zalo", BuildConfig.SUPPORT_ZALO_DIGITS));
                    }
                    break;
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                }
                Toast.makeText(context, R.string.ue_vivo_done_notice_stage2_zalo_copied, 0).show();
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://zalo.me/0899813596")));
                    break;
                } catch (Throwable th4) {
                    ResultKt.createFailure(th4);
                }
                return unit;
        }
    }
}
