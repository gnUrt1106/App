package com.xuannguyen.cmtoppo.core;

import android.content.Context;
import android.widget.Toast;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel;
import com.xuannguyen.cmtoppo.Screen;
import com.xuannguyen.cmtoppo.UiTextKt;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda4(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException, IOException {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                JobStore jobStore = (JobStore) this.f$0;
                File file = (File) this.f$1;
                boolean z = this.f$2;
                SimUpgrade simUpgrade = JobStore.Companion;
                RomProfile romProfile = jobStore.profile;
                if (romProfile.optionalWipe) {
                    file.getClass();
                    Regex regex = SessionLedger.HEX64;
                    if (SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(null, null, 0, null, "", null, false, null, null, 4079)).engineCancelled || SimUpgrade.keepRefused(file)) {
                        if (!Intrinsics.areEqual(jobStore.current(), file)) {
                            UiTextKt.failText(R.string.error_rom_locked, new Object[0]);
                            throw null;
                        }
                        String upperCase = ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "source.slot"), Charsets.UTF_8).toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        return JobStore.create$default(jobStore, upperCase, z, SimUpgrade.rescueSetupHash(romProfile, file) != null, null, 24);
                    }
                    LedgerVerdict ledgerVerdictProject = SessionLedger.project(SessionLedger.scanDiskFacts(file), new LedgerQuery(jobStore.profile, null, 0, null, "", null, false, null, null, 4078));
                    if (!ledgerVerdictProject.isUnstartedBeforeKeepOrDataPolicyChange()) {
                        Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                    } else if (SessionLedger.isOemEngineOwned$default(SessionLedger.scanDiskFacts(file)) || (romProfile.getPublicOem() && ledgerVerdictProject.hasEngineJournal)) {
                        Util$$ExternalSyntheticLambda2.m("engine_owned_session");
                    } else {
                        if (romProfile.getPublicOem() && ErrorCode$EnumUnboxingLocalUtility.m725m(file, "engine-package.json")) {
                            if ((!simUpgrade.canRefreshSource(file) && !simUpgrade.unstartedReplaceableOrderDraft(file)) || !Intrinsics.areEqual(jobStore.current(), file)) {
                                UiTextKt.failText(R.string.error_rom_locked, new Object[0]);
                                throw null;
                            }
                            String upperCase2 = ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "source.slot"), Charsets.UTF_8).toUpperCase(Locale.ROOT);
                            upperCase2.getClass();
                            File fileCreate$default = JobStore.create$default(jobStore, upperCase2, z, false, null, 28);
                            Files.deleteIfExists(new File(file, "package.ok").toPath());
                            JobStore.log$default(jobStore, file, ObjectListKt$$ExternalSyntheticOutline0.m("Unstarted preparation superseded by ", fileCreate$default.getName(), "; signed package metadata retained"), null, 12);
                            return fileCreate$default;
                        }
                        SimUpgrade.atomic(new File(file, "data.policy"), z ? "wipe" : "keep");
                        if (romProfile.getLegacyLayoutSession()) {
                            SimUpgrade.atomic(new File(file, "session.request"), SimUpgrade.ultraRequest(ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "source.slot"), Charsets.UTF_8), romProfile, file, SimUpgrade.rescueSetupHash(romProfile, file)));
                        }
                        Iterator it = UnsignedKt.listOf((Object[]) new String[]{"session.plan", "session.sha", "resolved-session.json", "approved", "approval.pending", "wipe.authorized", "dryrun.boot", "license.wire", "license.sig"}).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                JobStore.log$default(jobStore, file, "Đổi chính sách dữ liệu; cần kiểm tra và xin token phiên mới", null, 12);
                                return file;
                            }
                            String str = (String) it.next();
                            File file2 = new File(file, str);
                            if (file2.exists() && !file2.delete()) {
                                UiTextKt.failText(R.string.error_plan_remove, str);
                                throw null;
                            }
                        }
                    }
                } else {
                    Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                }
                return null;
            case 1:
                boolean z2 = this.f$2;
                Context context = (Context) this.f$0;
                MainViewModel mainViewModel = (MainViewModel) this.f$1;
                if (z2) {
                    Toast.makeText(context, R.string.back_blocked_working, 0).show();
                } else if (!mainViewModel.getBusy() && !mainViewModel.currentSessionView$app().workerBlocked) {
                    mainViewModel.setScreen(Screen.Home);
                }
                return unit;
            case 2:
                return KeepUsersMain.main$lambda$78((File) this.f$1, this.f$2, (RomProfile) this.f$0);
            default:
                boolean z3 = this.f$2;
                Function1 function1 = (Function1) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                if (z3) {
                    function1.invoke("deep_reoptimize");
                }
                function0.invoke();
                return unit;
        }
    }
}
