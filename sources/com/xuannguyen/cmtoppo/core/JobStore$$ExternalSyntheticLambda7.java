package com.xuannguyen.cmtoppo.core;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ JobStore f$0;
    public /* synthetic */ File f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda7(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        boolean z;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                return Boolean.valueOf(this.f$0.clearRetryableFailedAttemptLocked(this.f$1, this.f$2));
            case 1:
                File file = this.f$1;
                JobStore jobStore = this.f$0;
                int i = this.f$2;
                String text = FilesKt.readText(new File(file, "profile.sha"), Charsets.UTF_8);
                RomProfile romProfile = jobStore.profile;
                if (!text.equals(romProfile.hash) || !Files.isRegularFile(ErrorCode$EnumUnboxingLocalUtility.m(file, "done"), LinkOption.NOFOLLOW_LINKS)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return null;
                }
                if (JobStore.rebootPending(file)) {
                    z = false;
                } else {
                    SimUpgrade simUpgrade = JobStore.Companion;
                    File file2 = new File(file, "reboot.pending");
                    String string = new JSONObject().put("profileHash", romProfile.hash).put("bootCount", i).put("requestedAt", System.currentTimeMillis()).toString();
                    string.getClass();
                    SimUpgrade.atomic(file2, string);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                int i2 = this.f$2;
                File file3 = this.f$1;
                JobStore jobStore2 = this.f$0;
                if (i2 < 0 || !FilesKt.readText(new File(file3, "profile.sha"), Charsets.UTF_8).equals(jobStore2.profile.hash)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return null;
                }
                SimUpgrade simUpgrade2 = JobStore.Companion;
                SimUpgrade.atomic(new File(file3, "art.restart.boot"), String.valueOf(i2));
                return Unit.INSTANCE;
        }
    }
}
