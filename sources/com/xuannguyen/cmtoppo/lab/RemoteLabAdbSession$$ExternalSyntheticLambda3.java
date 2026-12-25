package com.xuannguyen.cmtoppo.lab;

import io.github.muntashirakon.adb.AdbStream;
import java.io.ByteArrayOutputStream;
import java.net.ConnectException;
import java.util.concurrent.Callable;
import kotlin.ResultKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabAdbSession$$ExternalSyntheticLambda3 implements Callable {
    public /* synthetic */ RemoteLabAdbSession f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.concurrent.Callable
    public final Object call() throws ConnectException {
        String string;
        int i;
        AdbStream adbStreamOpen = this.f$0.adb.open("shell:".concat(this.f$1));
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (byteArrayOutputStream.size() < 2048 && (i = adbStreamOpen.read(bArr, 0, Math.min(1024, 2048 - byteArrayOutputStream.size()))) > 0) {
                byteArrayOutputStream.write(bArr, 0, i);
            }
            string = byteArrayOutputStream.toString(Charsets.UTF_8.name());
        } catch (Exception unused) {
            string = "";
        } catch (Throwable th) {
            try {
                adbStreamOpen.close();
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
            throw th;
        }
        try {
            adbStreamOpen.close();
        } catch (Throwable th3) {
            ResultKt.createFailure(th3);
        }
        return string;
    }
}
