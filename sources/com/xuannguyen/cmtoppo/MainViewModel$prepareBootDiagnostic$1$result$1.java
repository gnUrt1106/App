package com.xuannguyen.cmtoppo;

import android.provider.Settings;
import androidx.compose.ui.unit.DpKt;
import androidx.tracing.Trace;
import com.xuannguyen.cmtoppo.core.HistoricalSessionPolicy;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import java.io.File;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$prepareBootDiagnostic$1$result$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $boot;
    public final /* synthetic */ JSONObject $commit;
    public final /* synthetic */ File $j;
    public final /* synthetic */ String $plan;
    public final /* synthetic */ boolean $restoringWorker;
    public final /* synthetic */ IShellBridge $service;
    public final /* synthetic */ MainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel$prepareBootDiagnostic$1$result$1(IShellBridge iShellBridge, File file, String str, MainViewModel mainViewModel, boolean z, JSONObject jSONObject, int i, Continuation continuation) {
        super(2, continuation);
        this.$service = iShellBridge;
        this.$j = file;
        this.$plan = str;
        this.this$0 = mainViewModel;
        this.$restoringWorker = z;
        this.$commit = jSONObject;
        this.$boot = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainViewModel$prepareBootDiagnostic$1$result$1(this.$service, this.$j, this.$plan, this.this$0, this.$restoringWorker, this.$commit, this.$boot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainViewModel$prepareBootDiagnostic$1$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ResultKt.throwOnFailure(obj);
        File file = this.$j;
        String absolutePath = file.getAbsolutePath();
        IShellBridge iShellBridge = this.$service;
        String str = this.$plan;
        String bootDiagnostic = iShellBridge.readBootDiagnostic(absolutePath, str);
        MainViewModel mainViewModel = this.this$0;
        int i = Settings.Global.getInt(mainViewModel.app.getContentResolver(), "boot_count", -1);
        HistoricalSessionPolicy historicalSessionPolicy = HistoricalSessionPolicy.INSTANCE;
        RomProfile profile = mainViewModel.getProfile();
        str.getClass();
        bootDiagnostic.getClass();
        DeviceInfo deviceInfo = DeviceKt.readDeviceInfo(null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        profile.getClass();
        JSONObject jSONObject = this.$commit;
        jSONObject.getClass();
        JSONObject jSONObjectPut = new JSONObject(bootDiagnostic).put("boot", this.$boot).put("observedAt", jCurrentTimeMillis);
        if (!Intrinsics.areEqual(jSONObjectPut.getString("session"), file.getName()) || !Intrinsics.areEqual(jSONObjectPut.getString("profileSha256"), profile.hash) || !Intrinsics.areEqual(jSONObjectPut.getString("planSha256"), str)) {
            Util$$ExternalSyntheticLambda2.m$1("Check failed.");
            return null;
        }
        boolean z = this.$restoringWorker;
        JSONObject jSONObjectReceipt = z ? Trace.receipt(file, profile, deviceInfo, i) : DpKt.receipt(file, profile, deviceInfo, i);
        if (!Intrinsics.areEqual(jSONObjectReceipt.getString("planSha256"), str) || !Intrinsics.areEqual(jSONObjectReceipt.getString("helperSha256"), jSONObject.getString("helperSha256"))) {
            Util$$ExternalSyntheticLambda2.m$1("CMT_BOOT_CHECK_BINDING");
            return null;
        }
        if (!z) {
            String boundedText = TuplesKt.readBoundedText(file, "activated.ok", 8192);
            if (boundedText == null) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_BOOT_CHECK_ACTIVATION_MISSING");
                return null;
            }
            byte[] bytes = boundedText.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (!RomProfileKt.sha256(bytes).equals(jSONObject.getString("activationSha256"))) {
                Util$$ExternalSyntheticLambda2.m$1("CMT_BOOT_CHECK_ACTIVATION_CHANGED");
                return null;
            }
            jSONObjectPut.put("activationReceipt", boundedText);
        }
        SimUpgrade simUpgrade = JobStore.Companion;
        ErrorCode$EnumUnboxingLocalUtility.m(new File(file, "boot-diagnostic.json"), jSONObjectPut);
        return jSONObjectPut;
    }
}
