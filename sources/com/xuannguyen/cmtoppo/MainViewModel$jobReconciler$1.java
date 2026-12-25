package com.xuannguyen.cmtoppo;

import android.os.SystemClock;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.ErrorReport;
import com.xuannguyen.cmtoppo.core.FlashPhaseProgress;
import com.xuannguyen.cmtoppo.core.IShellBridge;
import com.xuannguyen.cmtoppo.core.JobStore$$ExternalSyntheticLambda2;
import com.xuannguyen.cmtoppo.core.OrderWakeupResult;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.RomProfileKt;
import com.xuannguyen.cmtoppo.core.RuntimePackage;
import com.xuannguyen.cmtoppo.core.ShellBroker;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.core.UeCatalog;
import com.xuannguyen.cmtoppo.core.VivoGnssQuickFixResult;
import com.xuannguyen.cmtoppo.core.VivoRfAiUiUpdate;
import com.xuannguyen.cmtoppo.core.VivoVerifiedBomsBundle;
import com.xuannguyen.cmtoppo.core.VivoZaloAudioFix;
import com.xuannguyen.cmtoppo.core.VivoZaloAudioFixResult;
import com.xuannguyen.cmtoppo.service.ServiceOffer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;
import org.conscrypt.FileClientSessionCache;
import org.conscrypt.ct.CTConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MainViewModel$jobReconciler$1 {
    public /* synthetic */ MainViewModel this$0;

    public /* synthetic */ MainViewModel$jobReconciler$1(MainViewModel mainViewModel) {
        this.this$0 = mainViewModel;
    }

    public void maybeRunBundledVivoZaloAudioFix(IShellBridge iShellBridge, String str) throws JSONException {
        String strResolveTierADeviceId;
        Object obj;
        boolean z;
        boolean z2;
        Object next;
        Object objCreateFailure;
        iShellBridge.getClass();
        MainViewModel mainViewModel = this.this$0;
        Set set = VivoZaloAudioFix.TIER_A_DEVICE_IDS;
        DeviceInfo info = mainViewModel.getInfo();
        ArrayList arrayListSelectableProfiles$default = RomProfileKt.selectableProfiles$default(mainViewModel.getProfiles());
        List offers = mainViewModel.getOffers();
        String str2 = mainViewModel.getProfile().deviceId;
        info.getClass();
        offers.getClass();
        str2.getClass();
        if (info.isVivo() && StringsKt__StringsJVMKt.equals(info.region, "GLO") && (strResolveTierADeviceId = VivoZaloAudioFix.resolveTierADeviceId(str2, info.projectId, info.modelCode)) != null) {
            int size = arrayListSelectableProfiles$default.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayListSelectableProfiles$default.get(i);
                i++;
                RomProfile romProfile = (RomProfile) obj;
                if (romProfile.getVivoZaloAudio() && Intrinsics.areEqual(romProfile.deviceId, strResolveTierADeviceId)) {
                    break;
                }
            }
            RomProfile romProfile2 = (RomProfile) obj;
            if (romProfile2 == null) {
                return;
            }
            UeCatalog.LiteRuntime liteRuntime = romProfile2.ueLite;
            RuntimePackage runtimePackage = romProfile2.runtime;
            if (runtimePackage != null) {
                z = runtimePackage.enabled;
            } else {
                z = liteRuntime != null ? liteRuntime.enabled : false;
            }
            if (runtimePackage != null) {
                z2 = runtimePackage.approvalOnly;
            } else {
                z2 = liteRuntime != null ? liteRuntime.approvalOnly : true;
            }
            if (!z || z2) {
                return;
            }
            Iterator it = offers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((ServiceOffer) next).id.equals(romProfile2.id));
            ServiceOffer serviceOffer = (ServiceOffer) next;
            if (serviceOffer != null) {
                if (serviceOffer.paused) {
                    return;
                }
                if (!serviceOffer.qrAvailable && !serviceOffer.usdtAvailable) {
                    return;
                }
            }
            try {
                String strRunVivoZaloAudioFix = iShellBridge.runVivoZaloAudioFix("", false);
                strRunVivoZaloAudioFix.getClass();
                objCreateFailure = TuplesKt.m697fromJson(strRunVivoZaloAudioFix);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            boolean z3 = objCreateFailure instanceof Result.Failure;
            if (!z3) {
                VivoZaloAudioFixResult vivoZaloAudioFixResult = (VivoZaloAudioFixResult) objCreateFailure;
                mainViewModel.vivoZaloAudioResult$delegate.setValue(vivoZaloAudioFixResult);
                mainViewModel.reversibleFlowSession.persistZaloAudioStatusToDisk(true, "auto_hook", StringsKt.trim(mainViewModel.getInfo().version).toString(), Integer.valueOf(mainViewModel.bootCount), vivoZaloAudioFixResult);
                MainViewModel$$ExternalSyntheticLambda4 mainViewModel$$ExternalSyntheticLambda4 = new MainViewModel$$ExternalSyntheticLambda4((byte) 14);
                mainViewModel$$ExternalSyntheticLambda4.f$0 = mainViewModel;
                VarHandle.storeStoreFence();
                mainViewModel.postMain(mainViewModel$$ExternalSyntheticLambda4);
                boolean allPassed = vivoZaloAudioFixResult.getAllPassed();
                String str3 = vivoZaloAudioFixResult.product;
                String strJoinToString$default = CollectionsKt.joinToString$default(vivoZaloAudioFixResult.voipPatchedIds, ",", null, null, null, 62);
                boolean z4 = vivoZaloAudioFixResult.halReloadObserved;
                StringBuilder sb = new StringBuilder("VIVO_ZALO_AUDIO_AUTO_HOOK source=");
                sb.append(str);
                sb.append(" passed=");
                sb.append(allPassed);
                sb.append(" prod=");
                ObjectListKt$$ExternalSyntheticOutline0.m(sb, str3, " ids=", strJoinToString$default, " reload=");
                sb.append(z4);
                mainViewModel.log(sb.toString());
            }
            Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
            if (thM691exceptionOrNullimpl != null) {
                List list = ErrorReport.files;
                String message = thM691exceptionOrNullimpl.getMessage();
                mainViewModel.log("VIVO_ZALO_AUDIO_AUTO_HOOK_SKIPPED source=" + str + " " + StringsKt.take(200, ErrorReport.redact$app(message != null ? message : "")));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object observeLiveEngineProgress(ContinuationImpl continuationImpl) throws Throwable {
        MainViewModel$jobReconciler$1$observeLiveEngineProgress$1 mainViewModel$jobReconciler$1$observeLiveEngineProgress$1;
        Object objCreateFailure;
        if (continuationImpl instanceof MainViewModel$jobReconciler$1$observeLiveEngineProgress$1) {
            mainViewModel$jobReconciler$1$observeLiveEngineProgress$1 = (MainViewModel$jobReconciler$1$observeLiveEngineProgress$1) continuationImpl;
            int i = mainViewModel$jobReconciler$1$observeLiveEngineProgress$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mainViewModel$jobReconciler$1$observeLiveEngineProgress$1.label = i - Integer.MIN_VALUE;
            } else {
                mainViewModel$jobReconciler$1$observeLiveEngineProgress$1 = new MainViewModel$jobReconciler$1$observeLiveEngineProgress$1(this, continuationImpl);
            }
        } else {
            mainViewModel$jobReconciler$1$observeLiveEngineProgress$1 = new MainViewModel$jobReconciler$1$observeLiveEngineProgress$1(this, continuationImpl);
        }
        Object objConnect = mainViewModel$jobReconciler$1$observeLiveEngineProgress$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = mainViewModel$jobReconciler$1$observeLiveEngineProgress$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objConnect);
                ShellBroker shellBroker = this.this$0.broker;
                mainViewModel$jobReconciler$1$observeLiveEngineProgress$1.label = 1;
                AtomicInteger atomicInteger = ShellBroker.workerSeq;
                objConnect = shellBroker.connect(null, mainViewModel$jobReconciler$1$observeLiveEngineProgress$1);
                if (objConnect == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(objConnect);
            }
            objCreateFailure = new JSONObject(((IShellBridge) objConnect).observeEngineProgress());
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            return null;
        }
        return objCreateFailure;
    }

    public void onLog(String str) {
        str.getClass();
        this.this$0.log(str);
    }

    public void onPhaseProgress(FlashPhaseProgress flashPhaseProgress) {
        UiText uiTextText;
        MainViewModel mainViewModel = this.this$0;
        switch (flashPhaseProgress.key.ordinal()) {
            case ShellDaemon.$stable /* 0 */:
                uiTextText = UiTextKt.text(R.string.status_dry_run, new Object[0]);
                break;
            case 1:
                uiTextText = UiTextKt.text(R.string.status_worker_start, new Object[0]);
                break;
            case 2:
                uiTextText = UiTextKt.text(R.string.vivo_status_nv_backup, new Object[0]);
                break;
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                uiTextText = UiTextKt.text(R.string.vivo_status_restore_backup, new Object[0]);
                break;
            case 4:
                uiTextText = UiTextKt.text(R.string.vivo_status_sm31_fetching_calibrat, new Object[0]);
                break;
            case 5:
                uiTextText = UiTextKt.text(R.string.vivo_status_sm31_backup, new Object[0]);
                break;
            case 6:
                uiTextText = UiTextKt.text(R.string.vivo_status_sm31_minting, new Object[0]);
                break;
            case 7:
                uiTextText = UiTextKt.text(R.string.vivo_status_sm31_uploading, new Object[0]);
                break;
            case 8:
                uiTextText = UiTextKt.text(R.string.vivo_status_sm31_purging, new Object[0]);
                break;
            case 9:
                uiTextText = UiTextKt.text(R.string.vivo_status_preload_stage2_backup, new Object[0]);
                break;
            case 10:
                uiTextText = UiTextKt.text(R.string.vivo_status_preload_stage2_applying, new Object[0]);
                break;
            case 11:
                uiTextText = UiTextKt.text(R.string.vivo_status_preload_stage2_purging, new Object[0]);
                break;
            case FileClientSessionCache.MAX_SIZE /* 12 */:
                uiTextText = UiTextKt.text(R.string.vivo_status_cn_camera_backup, new Object[0]);
                break;
            case 13:
                uiTextText = UiTextKt.text(R.string.vivo_status_cn_camera_applying, new Object[0]);
                break;
            case 14:
                uiTextText = UiTextKt.text(R.string.vivo_status_cn_camera_restoring, new Object[0]);
                break;
            case 15:
                uiTextText = UiTextKt.text(R.string.vivo_status_cn_camera_purging, new Object[0]);
                break;
            case 16:
                uiTextText = UiTextKt.text(R.string.vivo_status_zalo_audio_applying, new Object[0]);
                break;
            case 17:
                uiTextText = UiTextKt.text(R.string.vivo_status_zalo_audio_reverting, new Object[0]);
                break;
            case 18:
                uiTextText = UiTextKt.text(R.string.vivo_status_zalo_audio_purging, new Object[0]);
                break;
            case 19:
                uiTextText = UiTextKt.text(R.string.vivo_status_device_notice_applying, new Object[0]);
                break;
            case 20:
                uiTextText = UiTextKt.text(R.string.vivo_status_device_notice_purging, new Object[0]);
                break;
            case 21:
                uiTextText = UiTextKt.text(R.string.vivo_status_rf_backup, new Object[0]);
                break;
            case 22:
                uiTextText = UiTextKt.text(R.string.vivo_status_rf_applying, new Object[0]);
                break;
            case 23:
                uiTextText = UiTextKt.text(R.string.vivo_status_rf_reverting, new Object[0]);
                break;
            case 24:
                uiTextText = UiTextKt.text(R.string.vivo_status_rf_ai_optimizing, new Object[0]);
                break;
            case 25:
                uiTextText = UiTextKt.text(R.string.vivo_status_rf_purging, new Object[0]);
                break;
            default:
                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                return;
        }
        JobStore$$ExternalSyntheticLambda2 jobStore$$ExternalSyntheticLambda2 = new JobStore$$ExternalSyntheticLambda2((byte) 11);
        jobStore$$ExternalSyntheticLambda2.f$0 = mainViewModel;
        jobStore$$ExternalSyntheticLambda2.f$1 = uiTextText;
        jobStore$$ExternalSyntheticLambda2.f$2 = flashPhaseProgress;
        VarHandle.storeStoreFence();
        mainViewModel.postMain(jobStore$$ExternalSyntheticLambda2);
    }

    public void onVivoRfAiStateChanged(VivoRfAiUiUpdate vivoRfAiUiUpdate) {
        MainViewModel mainViewModel = this.this$0;
        Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6((byte) 22);
        recomposer$$ExternalSyntheticLambda6.f$0 = vivoRfAiUiUpdate;
        recomposer$$ExternalSyntheticLambda6.f$1 = mainViewModel;
        VarHandle.storeStoreFence();
        mainViewModel.postMain(recomposer$$ExternalSyntheticLambda6);
    }

    public void onVivoRfLiveLog(String str) throws JSONException {
        str.getClass();
        this.this$0.appendVivoRfLiveLog(str);
    }

    public void onVivoRfLiveLogReset() {
        MainViewModel mainViewModel = this.this$0;
        mainViewModel.vivoRfRunStartedAtMs = SystemClock.elapsedRealtime();
        mainViewModel.pendingVivoRfUserCommand.set(null);
        StandaloneCoroutine standaloneCoroutine = mainViewModel.vivoRfFollowUpTask;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        MainViewModel$$ExternalSyntheticLambda4 mainViewModel$$ExternalSyntheticLambda4 = new MainViewModel$$ExternalSyntheticLambda4((byte) 15);
        mainViewModel$$ExternalSyntheticLambda4.f$0 = mainViewModel;
        VarHandle.storeStoreFence();
        mainViewModel.postMain(mainViewModel$$ExternalSyntheticLambda4);
    }

    public void onVivoRfVerifiedProfilesFetched(VivoVerifiedBomsBundle vivoVerifiedBomsBundle) {
        this.this$0.cachedVerifiedBoms = vivoVerifiedBomsBundle;
        MainViewModel mainViewModel = this.this$0;
        Recomposer$$ExternalSyntheticLambda6 recomposer$$ExternalSyntheticLambda6 = new Recomposer$$ExternalSyntheticLambda6((byte) 21);
        recomposer$$ExternalSyntheticLambda6.f$0 = mainViewModel;
        recomposer$$ExternalSyntheticLambda6.f$1 = vivoVerifiedBomsBundle;
        VarHandle.storeStoreFence();
        mainViewModel.postMain(recomposer$$ExternalSyntheticLambda6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object requireNoPendingStagedSessions(kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.xuannguyen.cmtoppo.MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1
            if (r0 == 0) goto L13
            r0 = r8
            com.xuannguyen.cmtoppo.MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1 r0 = (com.xuannguyen.cmtoppo.MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.xuannguyen.cmtoppo.MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1 r0 = new com.xuannguyen.cmtoppo.MainViewModel$createFlashLaunchCoordinator$1$requireNoPendingStagedSessions$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L37
            if (r2 == r6) goto L33
            if (r2 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5e
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okhttp3.internal.Util$$ExternalSyntheticLambda2.m$1(r7)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            return r4
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            com.xuannguyen.cmtoppo.MainViewModel r7 = r7.this$0
            boolean r8 = r7.ue
            if (r8 == 0) goto L51
            com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0 r8 = new com.xuannguyen.cmtoppo.UiTextKt$$ExternalSyntheticLambda0
            r2 = 8
            r8.<init>(r2)
            r0.label = r6
            java.lang.Object r7 = r7.withWritableShellBridge(r8, r0)
            if (r7 != r1) goto L50
            goto L5d
        L50:
            return r4
        L51:
            com.xuannguyen.cmtoppo.core.ShellBroker r7 = r7.broker
            r0.label = r5
            java.util.concurrent.atomic.AtomicInteger r8 = com.xuannguyen.cmtoppo.core.ShellBroker.workerSeq
            java.lang.Object r8 = r7.connect(r3, r0)
            if (r8 != r1) goto L5e
        L5d:
            return r1
        L5e:
            com.xuannguyen.cmtoppo.core.IShellBridge r8 = (com.xuannguyen.cmtoppo.core.IShellBridge) r8
            r8.requireNoPendingStagedSessions()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xuannguyen.cmtoppo.MainViewModel$jobReconciler$1.requireNoPendingStagedSessions(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public VivoGnssQuickFixResult runInPlaceAutoGnssQuickFix(IShellBridge iShellBridge, String str) throws JSONException {
        Object objCreateFailure;
        Object objCreateFailure2;
        iShellBridge.getClass();
        MainViewModel mainViewModel = this.this$0;
        try {
            try {
                objCreateFailure2 = iShellBridge.runVivoGnssQuickFixV3(false, mainViewModel.uiPrefs.getBoolean("vivo_gnss_isolate_car_gps", ((Boolean) mainViewModel.vivoGnssIsolateCarGps$delegate.getValue()).booleanValue()));
            } catch (Throwable th) {
                objCreateFailure2 = ResultKt.createFailure(th);
            }
            if (Result.m691exceptionOrNullimpl(objCreateFailure2) != null) {
                objCreateFailure2 = iShellBridge.runVivoGnssQuickFixEx(false);
            }
            String str2 = (String) objCreateFailure2;
            str2.getClass();
            objCreateFailure = ResultKt.fromJson(str2);
        } catch (Throwable th2) {
            objCreateFailure = ResultKt.createFailure(th2);
        }
        boolean z = objCreateFailure instanceof Result.Failure;
        if (!z) {
            VivoGnssQuickFixResult vivoGnssQuickFixResult = (VivoGnssQuickFixResult) objCreateFailure;
            Boolean boolProbeVivoGnssTier1LiveReady = DeviceKt.probeVivoGnssTier1LiveReady(mainViewModel.app);
            if (!Intrinsics.areEqual(boolProbeVivoGnssTier1LiveReady, mainViewModel.getInfo().vivoGnssTier1LiveReady)) {
                mainViewModel.setInfo(DeviceInfo.copy$default(mainViewModel.getInfo(), null, boolProbeVivoGnssTier1LiveReady, null, -1, 3839));
            }
            mainViewModel.persistVivoGnssQuickFixResult(vivoGnssQuickFixResult, mainViewModel.getInfo().version);
            boolean allPassed = vivoGnssQuickFixResult.getAllPassed();
            String str3 = vivoGnssQuickFixResult.suplHost;
            String str4 = vivoGnssQuickFixResult.suplPort;
            String str5 = vivoGnssQuickFixResult.carrierLocationState;
            boolean z2 = vivoGnssQuickFixResult.satelliteL1CutSuspected;
            StringBuilder sb = new StringBuilder("VIVO_GNSS_QUICKFIX auto=true source=");
            sb.append(str);
            sb.append(" passed=");
            sb.append(allPassed);
            sb.append(" supl=");
            ObjectListKt$$ExternalSyntheticOutline0.m(sb, str3, ":", str4, " nfw=");
            sb.append(str5);
            sb.append(" satL1Cut=");
            sb.append(z2);
            mainViewModel.log(sb.toString());
        }
        Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
        if (thM691exceptionOrNullimpl != null) {
            List list = ErrorReport.files;
            String message = thM691exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            mainViewModel.log("VIVO_GNSS_QUICKFIX_ERROR auto=true source=" + str + " " + StringsKt.take(200, ErrorReport.redact$app(message)));
        }
        if (z) {
            objCreateFailure = null;
        }
        return (VivoGnssQuickFixResult) objCreateFailure;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object waitOrderChange(String str, String str2, int i, ContinuationImpl continuationImpl) throws Throwable {
        MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1 mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1;
        if (continuationImpl instanceof MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1) {
            mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1 = (MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1) continuationImpl;
            int i2 = mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1.label = i2 - Integer.MIN_VALUE;
            } else {
                mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1 = new MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1(this, continuationImpl);
            }
        } else {
            mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1 = new MainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1(this, continuationImpl);
        }
        Object objWithContext = mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            MainViewModel$paymentOrderMonitor$2$1$res$1 mainViewModel$paymentOrderMonitor$2$1$res$1 = new MainViewModel$paymentOrderMonitor$2$1$res$1(this.this$0, str, str2, i, null);
            mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1.label = 1;
            objWithContext = DelayKt.withContext(defaultIoScheduler, mainViewModel$paymentOrderMonitor$2$1$res$1, mainViewModel$paymentOrderMonitor$2$1$waitOrderChange$1);
            if (objWithContext == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                Util$$ExternalSyntheticLambda2.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Pair pair = (Pair) objWithContext;
        if (pair == null) {
            return new OrderWakeupResult.Failed();
        }
        String str3 = (String) pair.first;
        boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
        str3.getClass();
        OrderWakeupResult.Ok ok = new OrderWakeupResult.Ok();
        ok.etag = str3;
        ok.changed = zBooleanValue;
        VarHandle.storeStoreFence();
        return ok;
    }
}
