package com.xuannguyen.cmtoppo.core;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.unit.DpKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.UiTextKt;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.VivoRfHistoryEligibility;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobStore$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ JobStore$$ExternalSyntheticLambda8(boolean z, Function1 function1, WorkflowState workflowState, MutableState mutableState) {
        this.$r8$classId = (byte) 2;
        this.f$1 = z;
        this.f$0 = function1;
        this.f$2 = workflowState;
        this.f$3 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        String str;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                JobStore jobStore = (JobStore) this.f$0;
                boolean z = this.f$1;
                File file = (File) this.f$2;
                InputStream inputStream = (InputStream) this.f$3;
                SimUpgrade simUpgrade = JobStore.Companion;
                RomProfile romProfile = jobStore.profile;
                if (romProfile.getBootSetupRequired() && !z) {
                    UiTextKt.failText(R.string.error_rescue_locked, new Object[0]);
                    throw null;
                }
                if (!SimUpgrade.rescueChoiceEditable(romProfile, file)) {
                    UiTextKt.failText(R.string.error_rescue_locked, new Object[0]);
                    throw null;
                }
                if ((SimUpgrade.rescueSetupHash(romProfile, file) != null) == z) {
                    return unit;
                }
                if (!z || inputStream != null) {
                    boolean zPackageReady = jobStore.packageReady(file, false);
                    JSONObject jSONObject = new JSONObject(FilesKt.readText(new File(file, "session.json"), Charsets.UTF_8));
                    if (z) {
                        str = romProfile.rescueSetupHash;
                        if (str == null) {
                            Util$$ExternalSyntheticLambda2.m("Required value was null.");
                        }
                    } else {
                        str = "none";
                    }
                    Iterator it = UnsignedKt.listOf((Object[]) new String[]{"package.ok", "session.plan", "session.sha", "resolved-session.json", "resize.policy", "resize.policy.sha", "approved", "approval.pending", "wipe.authorized", "dryrun.boot", "license.wire", "license.sig"}).iterator();
                    while (it.hasNext()) {
                        Files.deleteIfExists(new File(file, (String) it.next()).toPath());
                    }
                    SimUpgrade.atomic(new File(file, "rescue.policy"), str);
                    File file2 = new File(file, "session.json");
                    String string = jSONObject.put("rescueSetupSha256", str).toString();
                    string.getClass();
                    SimUpgrade.atomic(file2, string);
                    File file3 = new File(file, "session.request");
                    String strM = ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "source.slot"), Charsets.UTF_8);
                    if (str.equals("none")) {
                        str = null;
                    }
                    SimUpgrade.atomic(file3, SimUpgrade.ultraRequest(strM, romProfile, file, str));
                    if (z) {
                        if (inputStream != null) {
                            DpKt.prepare(inputStream, romProfile, file, new MainViewModel$$ExternalSyntheticLambda3((byte) 19));
                        } else {
                            Util$$ExternalSyntheticLambda2.m("Required value was null.");
                        }
                    }
                    if (!zPackageReady) {
                        return unit;
                    }
                    jobStore.markPackageReady(file);
                    return unit;
                }
                Util$$ExternalSyntheticLambda2.m("Failed requirement.");
                return null;
            case 1:
                SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.f$0;
                Function1 function1 = (Function1) this.f$2;
                boolean z2 = this.f$1;
                MutableState mutableState = (MutableState) this.f$3;
                String string2 = StringsKt.trim((String) mutableState.getValue()).toString();
                if (string2.length() > 0) {
                    if (softwareKeyboardController != null) {
                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController).hide();
                    }
                    mutableState.setValue("");
                    function1.invoke(new UiAction.SubmitVivoRfUserReply(null, string2, z2 && VivoRfDoctorSessionRunnerKt.isAffirmativeVerifyReplyVi(string2), false));
                }
                return unit;
            default:
                boolean z3 = this.f$1;
                Function1 function2 = (Function1) this.f$0;
                WorkflowState workflowState = (WorkflowState) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$3;
                if (z3) {
                    function2.invoke(UiAction.SelectVivoRfUpgradeFlow.INSTANCE);
                } else {
                    boolean z4 = workflowState.connectionReady;
                    UiAction.CheckVivoRfHistory checkVivoRfHistory = UiAction.CheckVivoRfHistory.INSTANCE;
                    if (z4 || workflowState.vivoRfHistoryEligibility == VivoRfHistoryEligibility.Error) {
                        function2.invoke(checkVivoRfHistory);
                    } else {
                        function2.invoke(checkVivoRfHistory);
                        mutableState2.setValue(Boolean.TRUE);
                    }
                }
                return unit;
        }
    }

    public /* synthetic */ JobStore$$ExternalSyntheticLambda8(byte b) {
        this.$r8$classId = b;
    }
}
