package com.xuannguyen.cmtoppo;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.service.ApkInstaller;
import java.io.IOException;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$$ExternalSyntheticLambda29 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Context f$0;

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda29(Context context, byte b) {
        this.$r8$classId = b;
        this.f$0 = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Context context = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                ((ActivityResult) obj).getClass();
                ApkInstaller.refresh(context);
                return unit;
            case 1:
                Intent intent = (Intent) obj;
                intent.getClass();
                context.startActivity(intent);
                return unit;
            default:
                String str = (String) obj;
                str.getClass();
                InputStream inputStreamOpen = context.getAssets().open(str);
                try {
                    inputStreamOpen.getClass();
                    byte[] bytes = UnsignedKt.readBytes(inputStreamOpen);
                    ResultKt.closeFinally(inputStreamOpen, (Throwable) null);
                    return bytes;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ResultKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
        }
    }

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda29() {
        this.$r8$classId = (byte) 0;
    }
}
