package com.xuannguyen.cmtoppo;

import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainViewModel$importRom$2$2$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ File f$0;

    public /* synthetic */ MainViewModel$importRom$2$2$$ExternalSyntheticLambda1(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        boolean zExists;
        String strSha256;
        byte b = this.$r8$classId;
        File file = this.f$0;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                zExists = new File(file, "cancel.preparation").exists();
                break;
            case 1:
                zExists = new File(file, "cancel.preparation").exists();
                break;
            default:
                file.mkdirs();
                FileChannel channel = new FileOutputStream(new File(file, ".identity.lock"), true).getChannel();
                try {
                    FileLock fileLockLock = channel.lock();
                    try {
                        File file2 = new File(file, "installation");
                        File file3 = file2.isFile() ? file2 : null;
                        if (file3 != null) {
                            strSha256 = FilesKt.readText(file3, Charsets.UTF_8);
                            Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                            patternCompile.getClass();
                            if (!patternCompile.matcher(strSha256).matches()) {
                                strSha256 = null;
                            }
                            if (strSha256 == null) {
                                String string = UUID.randomUUID().toString();
                                string.getClass();
                                byte[] bytes = string.getBytes(Charsets.UTF_8);
                                bytes.getClass();
                                strSha256 = RomProfileKt.sha256(bytes);
                                SimUpgrade simUpgrade = JobStore.Companion;
                                SimUpgrade.atomic(file2, strSha256);
                            }
                            break;
                        } else {
                            String string2 = UUID.randomUUID().toString();
                            string2.getClass();
                            byte[] bytes2 = string2.getBytes(Charsets.UTF_8);
                            bytes2.getClass();
                            strSha256 = RomProfileKt.sha256(bytes2);
                            SimUpgrade simUpgrade2 = JobStore.Companion;
                            SimUpgrade.atomic(file2, strSha256);
                            break;
                        }
                        ResultKt.closeFinally(fileLockLock, (Throwable) null);
                        channel.close();
                        return strSha256;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ResultKt.closeFinally(fileLockLock, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ResultKt.closeFinally(channel, th3);
                        throw th4;
                    }
                }
        }
        return Boolean.valueOf(zExists);
    }
}
