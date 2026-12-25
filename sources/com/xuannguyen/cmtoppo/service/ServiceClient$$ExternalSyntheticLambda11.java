package com.xuannguyen.cmtoppo.service;

import android.provider.Settings;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.RetainedWorker;
import com.xuannguyen.cmtoppo.core.RetainedWorker$$ExternalSyntheticLambda0;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.SessionLedger;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.SimUpgrade;
import com.xuannguyen.cmtoppo.core.WorkerObservation;
import com.xuannguyen.cmtoppo.core.WorkerProbeReading;
import com.xuannguyen.cmtoppo.ui.WorkflowUiKt$$ExternalSyntheticLambda26;
import java.io.File;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ServiceClient$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ String f$6;

    public /* synthetic */ ServiceClient$$ExternalSyntheticLambda11(byte b) {
        this.$r8$classId = b;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objCreateFailure;
        boolean z;
        Object objCreateFailure2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case ShellDaemon.$stable /* 0 */:
                String str = this.f$0;
                String str2 = this.f$1;
                boolean z2 = this.f$2;
                File file = (File) this.f$3;
                ServiceClient serviceClient = (ServiceClient) this.f$4;
                RuntimePackage runtimePackage = ((RomProfile) this.f$5).runtime;
                String str3 = this.f$6;
                IShellBridge iShellBridge = (IShellBridge) obj;
                iShellBridge.getClass();
                if (str == null) {
                    return unit;
                }
                if (str2.equals("root") || z2) {
                    SimUpgrade simUpgrade = JobStore.Companion;
                    try {
                        objCreateFailure = Integer.valueOf(Settings.Global.getInt(serviceClient.app.getContentResolver(), "boot_count", -1));
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                    }
                    if (objCreateFailure instanceof Result.Failure) {
                        objCreateFailure = -1;
                    }
                    if (SimUpgrade.canPrepareRootWithoutWorker(file, ((Number) objCreateFailure).intValue())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
                } else {
                    z = false;
                }
                if (!str2.equals("engine-cancel") || runtimePackage == null || !runtimePackage.getX9proUeCancelRepair$app()) {
                    if (z || !iShellBridge.running(file.getAbsolutePath())) {
                        return unit;
                    }
                    Util$$ExternalSyntheticLambda2.m$1("Worker is still running; keep the current helper");
                    return null;
                }
                Regex regex = RetainedWorker.HEX_64;
                runtimePackage.getClass();
                try {
                    objCreateFailure2 = Integer.valueOf(new JSONObject(new String(RetainedWorker.read(new File(file, "status.json"), 16384), Charsets.UTF_8)).optInt("pid", 0));
                    break;
                } catch (Throwable th2) {
                    objCreateFailure2 = ResultKt.createFailure(th2);
                }
                if (objCreateFailure2 instanceof Result.Failure) {
                    objCreateFailure2 = 0;
                }
                int iIntValue = ((Number) objCreateFailure2).intValue();
                Regex regex2 = SessionLedger.HEX64;
                RetainedWorker$$ExternalSyntheticLambda0 retainedWorker$$ExternalSyntheticLambda0 = new RetainedWorker$$ExternalSyntheticLambda0();
                retainedWorker$$ExternalSyntheticLambda0.f$0 = iShellBridge;
                retainedWorker$$ExternalSyntheticLambda0.f$1 = file;
                retainedWorker$$ExternalSyntheticLambda0.f$2 = runtimePackage;
                retainedWorker$$ExternalSyntheticLambda0.f$3 = str3;
                retainedWorker$$ExternalSyntheticLambda0.f$4 = iIntValue;
                VarHandle.storeStoreFence();
                WorkerProbeReading workerProbeReadingObserveViaBridge = SessionLedger.observeViaBridge(iShellBridge, file, false, retainedWorker$$ExternalSyntheticLambda0);
                SimUpgrade simUpgrade2 = WorkerObservation.Companion;
                String str4 = workerProbeReadingObserveViaBridge.rawStatusJson;
                simUpgrade2.getClass();
                SimUpgrade.parse(str4).requireIdle();
                return unit;
            default:
                boolean z3 = this.f$2;
                SheetState sheetState = (SheetState) this.f$3;
                AnchoredDraggableState anchoredDraggableState = sheetState.anchoredDraggableState;
                String str5 = this.f$0;
                String str6 = this.f$1;
                String str7 = this.f$6;
                Function0 function0 = (Function0) this.f$4;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$5;
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                if (z3) {
                    WorkflowUiKt$$ExternalSyntheticLambda26 workflowUiKt$$ExternalSyntheticLambda26 = new WorkflowUiKt$$ExternalSyntheticLambda26((byte) 2);
                    workflowUiKt$$ExternalSyntheticLambda26.f$0 = function0;
                    VarHandle.storeStoreFence();
                    KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                    semanticsPropertyReceiver.set(SemanticsActions.Dismiss, new AccessibilityAction(str5, workflowUiKt$$ExternalSyntheticLambda26));
                    SheetValue sheetValue = (SheetValue) anchoredDraggableState.currentValue$delegate.getValue();
                    SheetValue sheetValue2 = SheetValue.PartiallyExpanded;
                    if (sheetValue == sheetValue2) {
                        JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 4);
                        jobStore$$ExternalSyntheticLambda2.f$0 = sheetState;
                        jobStore$$ExternalSyntheticLambda2.f$1 = coroutineScope;
                        jobStore$$ExternalSyntheticLambda2.f$2 = sheetState;
                        VarHandle.storeStoreFence();
                        semanticsPropertyReceiver.set(SemanticsActions.Expand, new AccessibilityAction(str6, jobStore$$ExternalSyntheticLambda2));
                    } else if (anchoredDraggableState.getAnchors().anchors.containsKey(sheetValue2)) {
                        Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6((byte) 15);
                        recomposer$$ExternalSyntheticLambda6.f$0 = sheetState;
                        recomposer$$ExternalSyntheticLambda6.f$1 = coroutineScope;
                        VarHandle.storeStoreFence();
                        semanticsPropertyReceiver.set(SemanticsActions.Collapse, new AccessibilityAction(str7, recomposer$$ExternalSyntheticLambda6));
                    }
                }
                return unit;
        }
    }
}
