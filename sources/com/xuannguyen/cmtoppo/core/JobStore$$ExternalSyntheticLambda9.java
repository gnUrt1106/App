package com.xuannguyen.cmtoppo.core;

import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.UiTextKt;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ File f$0;
    public /* synthetic */ JobStore f$1;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda9(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        boolean z = false;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                File file = this.f$0;
                JobStore jobStore = this.f$1;
                SimUpgrade simUpgrade = JobStore.Companion;
                RomProfile romProfile = jobStore.profile;
                SimUpgrade.requestHash(romProfile, file);
                if (SimUpgrade.rescueSetupHash(romProfile, file) != null) {
                    Files.deleteIfExists(new File(file, "package.ok").toPath());
                    if (!DpKt.ready(romProfile, file)) {
                        UiTextKt.failText(R.string.error_rescue_package, new Object[0]);
                        throw null;
                    }
                    DpKt.verifyFiles(romProfile, new File(file, "rescue"));
                }
                EnginePackage enginePackage = romProfile.getPublicOem() ? jobStore.enginePackage(file) : null;
                if (enginePackage != null) {
                    JSONObject jSONObject = enginePackage.files;
                    Iterator<String> itKeys = jSONObject.keys();
                    itKeys.getClass();
                    Iterator it = ((ConstrainedOnceSequence) SequencesKt.asSequence(itKeys)).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String str = (String) it.next();
                        str.getClass();
                        File file2 = new File(file, enginePackage.stagedFileName$app(str));
                        if (!Files.isRegularFile(file2.toPath(), LinkOption.NOFOLLOW_LINKS) || file2.length() != jSONObject.getJSONObject(str).getLong("bytes")) {
                            Util$$ExternalSyntheticLambda2.m("engine_package_incomplete");
                            return null;
                        }
                    }
                }
                SimUpgrade.atomic(new File(file, "package.ok"), romProfile.hash + (enginePackage != null ? ErrorCode$EnumUnboxingLocalUtility.m("\n", enginePackage.archive.hash, "\n", enginePackage.approval) : ""));
                return Unit.INSTANCE;
            default:
                File file3 = this.f$0;
                if (!FilesKt.readText(new File(file3, "profile.sha"), Charsets.UTF_8).equals(this.f$1.profile.hash)) {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    return null;
                }
                List listListOf = UnsignedKt.listOf((Object[]) new String[]{"keep-power.json", "keep-power.json.tmp"});
                if (!listListOf.isEmpty()) {
                    Iterator it2 = listListOf.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (!Files.notExists(ErrorCode$EnumUnboxingLocalUtility.m(file3, (String) it2.next()), LinkOption.NOFOLLOW_LINKS)) {
                        }
                    }
                    if (Files.deleteIfExists(new File(file3, "reboot.pending").toPath())) {
                        z = true;
                    }
                } else if (Files.deleteIfExists(new File(file3, "reboot.pending").toPath())) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
