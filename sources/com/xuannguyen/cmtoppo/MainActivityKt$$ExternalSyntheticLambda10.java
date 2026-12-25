package com.xuannguyen.cmtoppo;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.widget.Toast;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.core.os.BundleKt;
import androidx.lifecycle.ViewModelKt;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.core.CnCameraMode;
import com.xuannguyen.cmtoppo.core.PhotosAiLabel;
import com.xuannguyen.cmtoppo.core.ReversibleFlowUi;
import com.xuannguyen.cmtoppo.core.RomProfile;
import com.xuannguyen.cmtoppo.core.SessionLedger;
import com.xuannguyen.cmtoppo.core.UpgradeHintPolicy;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.download.RomDownload;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import com.xuannguyen.cmtoppo.download.RomStagingPipeline;
import com.xuannguyen.cmtoppo.lab.RemoteLabAdbHelper;
import com.xuannguyen.cmtoppo.lab.RemoteLabProtocol;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabUiKt;
import com.xuannguyen.cmtoppo.service.Access;
import com.xuannguyen.cmtoppo.service.AppUpdate;
import com.xuannguyen.cmtoppo.service.DebugSessionHandle;
import com.xuannguyen.cmtoppo.service.DebugSessionView;
import com.xuannguyen.cmtoppo.service.ServiceReceipt;
import com.xuannguyen.cmtoppo.service.SupportTicket;
import com.xuannguyen.cmtoppo.service.UpdateStage;
import com.xuannguyen.cmtoppo.ui.UiAction;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.StandaloneCoroutine;
import okhttp3.MediaType;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ MainViewModel f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ MutableState f$10;
    public /* synthetic */ MutableState f$11;
    public /* synthetic */ MutableState f$12;
    public /* synthetic */ MutableState f$13;
    public /* synthetic */ MutableState f$14;
    public /* synthetic */ ManagedActivityResultLauncher f$2;
    public /* synthetic */ ManagedActivityResultLauncher f$3;
    public /* synthetic */ WorkflowState f$4;
    public /* synthetic */ ManagedActivityResultLauncher f$5;
    public /* synthetic */ ManagedActivityResultLauncher f$6;
    public /* synthetic */ ManagedActivityResultLauncher f$7;
    public /* synthetic */ MutableState f$8;
    public /* synthetic */ MutableState f$9;

    /* JADX WARN: Code duplicated, block: B:370:0x077f  */
    /* JADX WARN: Code duplicated, block: B:373:0x078e  */
    /* JADX WARN: Code duplicated, block: B:437:0x087f  */
    /* JADX WARN: Code duplicated, block: B:459:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:525:0x09f4  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object objCreateFailure;
        Object objCreateFailure2;
        File job;
        String str;
        Object objCreateFailure3;
        boolean z;
        boolean zStart$app;
        Pair pair;
        ServiceReceipt serviceReceipt;
        boolean z2;
        Object objCreateFailure4;
        AppUpdate appUpdate;
        RomStagingPipeline romStagingPipeline;
        File job2;
        MainViewModel mainViewModel = this.f$0;
        Context context = this.f$1;
        ManagedActivityResultLauncher managedActivityResultLauncher = this.f$2;
        ManagedActivityResultLauncher managedActivityResultLauncher2 = this.f$3;
        WorkflowState workflowState = this.f$4;
        ManagedActivityResultLauncher managedActivityResultLauncher3 = this.f$5;
        ManagedActivityResultLauncher managedActivityResultLauncher4 = this.f$6;
        ManagedActivityResultLauncher managedActivityResultLauncher5 = this.f$7;
        MutableState mutableState = this.f$8;
        MutableState mutableState2 = this.f$9;
        MutableState mutableState3 = this.f$10;
        MutableState mutableState4 = this.f$11;
        MutableState mutableState5 = this.f$12;
        MutableState mutableState6 = this.f$13;
        MutableState mutableState7 = this.f$14;
        UiAction uiAction = (UiAction) obj;
        Unit unit = Unit.INSTANCE;
        uiAction.getClass();
        if (uiAction.equals(UiAction.ConfirmSimLock.INSTANCE)) {
            if (mainViewModel.getProfile().getSimLockUpgrade() && !mainViewModel.getBusy() && !mainViewModel.getRootBusy() && !mainViewModel.currentSessionView$app().workerBlocked && !mainViewModel.getActivationBusy() && !mainViewModel.getResumable() && !mainViewModel.getPendingWorker() && ((job2 = mainViewModel.getJob()) == null || !ErrorCode$EnumUnboxingLocalUtility.m725m(job2, "done"))) {
                mainViewModel.setSimLockConfirmed(!mainViewModel.getSimLockConfirmed());
                SharedPreferences sharedPreferences = mainViewModel.uiPrefs;
                sharedPreferences.getClass();
                ResultKt.write(sharedPreferences, mainViewModel.getProfile(), mainViewModel.getInfo().fingerprint, mainViewModel.getSimLockConfirmed());
                return unit;
            }
        } else if (uiAction.equals(UiAction.CheckAppUpdate.INSTANCE)) {
            if (mainViewModel.currentSessionView$app().canUpdateApp) {
                DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$checkAppUpdate$1(mainViewModel, true, null, (byte) 0), 3);
                return unit;
            }
        } else if (uiAction.equals(UiAction.CancelAppUpdate.INSTANCE)) {
            if (mainViewModel.getCanCancelUpdate() && (appUpdate = (AppUpdate) mainViewModel.appUpdate$delegate.getValue()) != null) {
                mainViewModel.setError(ErrorSource.Update, new UiText(0, (List) null, (String) null, 15), "Update");
                mainViewModel.updateCancelled = true;
                try {
                    mainViewModel.updateStore.save(appUpdate, UpdateStage.Cancelling);
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                mainViewModel.setUpdateStage(UpdateStage.Cancelling);
                mainViewModel.setUpdateStatus(UiTextKt.text(R.string.update_cancelling, new Object[0]));
                RomDownload romDownload = mainViewModel.updateDownloader;
                if (romDownload != null && (romStagingPipeline = romDownload.activePipeline) != null) {
                    romStagingPipeline.disconnect();
                }
                StandaloneCoroutine standaloneCoroutine = mainViewModel.updateTask;
                if (standaloneCoroutine != null) {
                    standaloneCoroutine.cancel(null);
                }
                if (!mainViewModel.getUpdateDownloading()) {
                    mainViewModel.clearAppUpdate();
                }
            }
        } else if (!uiAction.equals(UiAction.UpdateApp.INSTANCE)) {
            if (uiAction.equals(UiAction.DownloadRom.INSTANCE)) {
                if (context.checkPermission("android.permission.POST_NOTIFICATIONS", Process.myPid(), Process.myUid()) != 0) {
                    managedActivityResultLauncher.launch("android.permission.POST_NOTIFICATIONS");
                    return unit;
                }
                mainViewModel.downloadRom();
                return unit;
            }
            if (uiAction.equals(UiAction.PauseDownload.INSTANCE)) {
                Application application = mainViewModel.app;
                if (mainViewModel.getDownloadPending() && RomDownloadService.running.get()) {
                    application.startService(new Intent(application, (Class<?>) RomDownloadService.class).setAction("download.pause"));
                    return unit;
                }
            } else {
                if (uiAction.equals(UiAction.ResumeDownload.INSTANCE)) {
                    mainViewModel.resumeDownload();
                    return unit;
                }
                if (uiAction.equals(UiAction.AllowMobileDownload.INSTANCE)) {
                    Application application2 = mainViewModel.app;
                    if (mainViewModel.getDownloadPending()) {
                        if (RomDownloadService.running.get()) {
                            application2.startService(new Intent(application2, (Class<?>) RomDownloadService.class).setAction("download.allow_metered"));
                            return unit;
                        }
                        DownloadState downloadState = mainViewModel.getDownloadState();
                        if (downloadState != null) {
                            DownloadState.copy$default(downloadState, null, 0L, 0L, 0L, null, 3583).save(application2);
                        }
                        mainViewModel.resumeDownload();
                        return unit;
                    }
                } else if (uiAction.equals(UiAction.PrepareDevicePackage.INSTANCE)) {
                    if (mainViewModel.getChecksBusy() || ((List) mainViewModel.basicChecks$delegate.getValue()).isEmpty()) {
                        z2 = !mainViewModel.getProfile().getSuperSync() && ((List) mainViewModel.basicChecks$delegate.getValue()).isEmpty() && mainViewModel.getSupportedSource();
                    } else {
                        List list = (List) mainViewModel.basicChecks$delegate.getValue();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (((Check) obj2).kind != CheckKind.Battery) {
                                arrayList.add(obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i = 0;
                            while (true) {
                                if (i < size) {
                                    Object obj3 = arrayList.get(i);
                                    i++;
                                    if (!((Check) obj3).ok) {
                                        if (mainViewModel.getProfile().getSuperSync()) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    RomProfile profile = mainViewModel.getProfile();
                    ReversibleFlowUi ui = mainViewModel.reversibleFlowSession.getUi();
                    ui.getClass();
                    profile.getClass();
                    if (!profile.getLocalPreparation() && (!profile.getVivoCnCamera() || ui.cnCameraMode != CnCameraMode.Rollback)) {
                        return unit;
                    }
                    if ((!mainViewModel.getPackageReady() || mainViewModel.getJob() == null) && !mainViewModel.getBusy() && z2 && mainViewModel.getConnectionReady()) {
                        mainViewModel.setOperationBusy(true);
                        mainViewModel.setError(new UiText(0, (List) null, (String) null, 15));
                        DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel.C00411(mainViewModel, (Continuation) null, (byte) 6), 3);
                        return unit;
                    }
                } else {
                    if (uiAction.equals(UiAction.CheckPayment.INSTANCE)) {
                        MainViewModel.activate$default(mainViewModel, "status", null, null, null, null, null, 126);
                        return unit;
                    }
                    if (!uiAction.equals(UiAction.ShowRecovery.INSTANCE)) {
                        if (uiAction.equals(UiAction.ExportRecovery.INSTANCE)) {
                            managedActivityResultLauncher2.launch("CMTOppo-recovery.txt");
                            return unit;
                        }
                        if (uiAction.equals(UiAction.OpenReportSupport.INSTANCE)) {
                            ParcelableSnapshotMutableState parcelableSnapshotMutableState = mainViewModel.reportContactPending$delegate;
                            if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                                parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                                SupportTicket ticket = mainViewModel.getTicket();
                                pair = new Pair(ticket != null ? ticket.code : mainViewModel.getReportCode(), mainViewModel.reportContactChannel);
                            } else {
                                pair = new Pair("", "zalo");
                            }
                            String str2 = (String) pair.first;
                            String str3 = (String) pair.second;
                            if (!StringsKt.isBlank(str2)) {
                                Set set = UpgradeHintPolicy.ROOT_PREPARE_FAILURE_RESOURCES;
                                String deviceSupportSummary = UpgradeHintPolicy.formatDeviceSupportSummary(mainViewModel.getInfo(), str2);
                                if (Intrinsics.areEqual(str3, "telegram")) {
                                    MainActivityKt.openTelegramSupport(R.string.report_telegram_ready, context, deviceSupportSummary);
                                    return unit;
                                }
                                MainActivityKt.openSupport$default(4, context, deviceSupportSummary);
                                return unit;
                            }
                        } else if (uiAction.equals(UiAction.OpenTutorial.INSTANCE)) {
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://youtu.be/W015-i7Kdmo")));
                                objCreateFailure = unit;
                            } catch (Throwable th2) {
                                objCreateFailure = ResultKt.createFailure(th2);
                            }
                            if (Result.m691exceptionOrNullimpl(objCreateFailure) != null) {
                                Toast.makeText(context, R.string.tutorial_open_failed, 0).show();
                            }
                            Result.m690boximpl(objCreateFailure);
                        } else {
                            if (uiAction.equals(UiAction.OpenSupport.INSTANCE)) {
                                MainActivityKt.openSupport$default(6, context, null);
                                return unit;
                            }
                            if (uiAction.equals(UiAction.OpenSupportWithSummary.INSTANCE)) {
                                Set set2 = UpgradeHintPolicy.ROOT_PREPARE_FAILURE_RESOURCES;
                                MainActivityKt.openSupport(R.string.ue_device_summary_copied, context, UpgradeHintPolicy.formatDeviceSupportSummary(mainViewModel.getInfo(), ""));
                                return unit;
                            }
                            if (uiAction.equals(UiAction.OpenRemoteLab.INSTANCE)) {
                                mutableState.setValue(Boolean.valueOf(false));
                                mutableState2.setValue(Boolean.valueOf(true));
                                return unit;
                            }
                            if (uiAction.equals(UiAction.RequestUnsupportedBuildSupport.INSTANCE)) {
                                String str4 = mainViewModel.getInfo().name;
                                if (StringsKt.isBlank(str4)) {
                                    str4 = mainViewModel.getInfo().reportedName;
                                    if (StringsKt.isBlank(str4)) {
                                        str4 = mainViewModel.getInfo().projectId;
                                        if (StringsKt.isBlank(str4)) {
                                            str4 = "Device";
                                        }
                                    }
                                }
                                String str5 = mainViewModel.getInfo().version;
                                if (StringsKt.isBlank(str5)) {
                                    str5 = "?";
                                }
                                String str6 = mainViewModel.getInfo().kernel;
                                if (StringsKt.isBlank(str6)) {
                                    str6 = "?";
                                }
                                String str7 = mainViewModel.getInfo().projectId;
                                mainViewModel.sendSupportRequestChannel("unsupported", "[Hỗ trợ bản mới] " + str4 + " · ROM=" + ((Object) str5) + " · Kernel=" + ((Object) str6) + " · Prj=" + ((Object) (StringsKt.isBlank(str7) ? "?" : str7)), "app");
                                return unit;
                            }
                            if (uiAction instanceof UiAction.AcceptRemoteLabInvite) {
                                UiAction.AcceptRemoteLabInvite acceptRemoteLabInvite = (UiAction.AcceptRemoteLabInvite) uiAction;
                                mutableState3.setValue(acceptRemoteLabInvite.sessionId);
                                Regex regex = RemoteLabProtocol.DEEP_LINK_CODE_REGEX;
                                String strNormalizeCode = RemoteLabProtocol.normalizeCode(acceptRemoteLabInvite.code);
                                if (strNormalizeCode != null) {
                                    String code = RemoteLabProtocol.formatCode(strNormalizeCode);
                                    boolean zHasLocalNetworkPermission = RemoteLabAdbHelper.hasLocalNetworkPermission(context);
                                    boolean z3 = mainViewModel.getConnectionReady() || !workflowState.getNeedsPairing() || RemoteLabAdbHelper.isPaired(context);
                                    boolean z4 = workflowState.getConnectPort() != null || mainViewModel.getConnectionReady() || RemoteLabAdbHelper.hasWriteSecureSettings(context);
                                    if (((Boolean) mutableState4.getValue()).booleanValue() && zHasLocalNetworkPermission && z3 && z4) {
                                        mutableState5.setValue(strNormalizeCode);
                                        MediaType mediaType = RemoteLabService.JSON_MEDIA;
                                        RemoteLabUiKt.clearError$app();
                                        try {
                                            z = true;
                                            try {
                                                zStart$app = RemoteLabUiKt.start$app(context, code, workflowState.getConnectPort(), true);
                                            } catch (IllegalStateException unused) {
                                                zStart$app = false;
                                            }
                                        } catch (IllegalStateException unused2) {
                                            z = true;
                                        }
                                        if (!zStart$app) {
                                            mutableState5.setValue(null);
                                            mutableState6.setValue(strNormalizeCode);
                                            mutableState.setValue(Boolean.valueOf(z));
                                            mutableState2.setValue(Boolean.valueOf(z));
                                        }
                                    } else {
                                        mutableState5.setValue(null);
                                        mutableState6.setValue(strNormalizeCode);
                                        mutableState.setValue(Boolean.valueOf(true));
                                        mutableState2.setValue(Boolean.valueOf(true));
                                    }
                                }
                            } else {
                                if (uiAction.equals(UiAction.OpenTelegramSupport.INSTANCE)) {
                                    MainActivityKt.openTelegramSupport(R.string.report_telegram_ready, context, "");
                                    return unit;
                                }
                                if (uiAction.equals(UiAction.OpenTelegramSupportWithSummary.INSTANCE)) {
                                    Set set3 = UpgradeHintPolicy.ROOT_PREPARE_FAILURE_RESOURCES;
                                    MainActivityKt.openTelegramSupport(R.string.ue_device_summary_copied, context, UpgradeHintPolicy.formatDeviceSupportSummary(mainViewModel.getInfo(), ""));
                                    return unit;
                                }
                                if (uiAction.equals(UiAction.CopyDeviceSupportSummary.INSTANCE)) {
                                    Set set4 = UpgradeHintPolicy.ROOT_PREPARE_FAILURE_RESOURCES;
                                    String deviceSupportSummary2 = UpgradeHintPolicy.formatDeviceSupportSummary(mainViewModel.getInfo(), "");
                                    if (!StringsKt.isBlank(deviceSupportSummary2)) {
                                        ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("CMT device", deviceSupportSummary2));
                                        Toast.makeText(context, R.string.ue_device_summary_copied, 0).show();
                                        return unit;
                                    }
                                } else if (uiAction.equals(UiAction.OpenSystemUpdateSettings.INSTANCE)) {
                                    Activity activity = context instanceof Activity ? (Activity) context : null;
                                    int i2 = (activity == null || !activity.isInMultiWindowMode()) ? 268468224 : 268472320;
                                    ArrayList arrayListFilterNotNull = ArraysKt.filterNotNull(new Intent[]{context.getPackageManager().getLaunchIntentForPackage("com.oplus.ota"), context.getPackageManager().getLaunchIntentForPackage("com.coloros.ota"), context.getPackageManager().getLaunchIntentForPackage("com.bbk.updater"), new Intent("android.settings.SYSTEM_UPDATE_SETTINGS"), new Intent("android.settings.DEVICE_INFO_SETTINGS"), new Intent("android.settings.SETTINGS")});
                                    int size2 = arrayListFilterNotNull.size();
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= size2) {
                                            mainViewModel.externalError(UiTextKt.text(R.string.external_open_failed, new Object[0]));
                                            break;
                                        }
                                        int i4 = i3 + 1;
                                        try {
                                            context.startActivity(new Intent((Intent) arrayListFilterNotNull.get(i3)).addFlags(i2));
                                            objCreateFailure3 = Boolean.TRUE;
                                        } catch (Throwable th3) {
                                            objCreateFailure3 = ResultKt.createFailure(th3);
                                        }
                                        Object obj4 = Boolean.FALSE;
                                        if (objCreateFailure3 instanceof Result.Failure) {
                                            objCreateFailure3 = obj4;
                                        }
                                        if (((Boolean) objCreateFailure3).booleanValue()) {
                                            mainViewModel.externalError(new UiText(0, (List) null, (String) null, 15));
                                            break;
                                        }
                                        i3 = i4;
                                    }
                                } else {
                                    if (Intrinsics.areEqual(uiAction, UiAction.OpenLegacyCmtApp.INSTANCE)) {
                                        mainViewModel.externalError(UiTextKt.text(R.string.external_open_failed, new Object[0]));
                                        return unit;
                                    }
                                    if (Intrinsics.areEqual(uiAction, UiAction.RefreshDevice.INSTANCE)) {
                                        mainViewModel.getClass();
                                        DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$refreshDeviceAndCatalog$1(mainViewModel, true, null), 3);
                                        return unit;
                                    }
                                    if (Intrinsics.areEqual(uiAction, UiAction.CopySupport.INSTANCE)) {
                                        ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("Zalo", BuildConfig.SUPPORT_ZALO_DIGITS));
                                        Toast.makeText(context, R.string.action_copied, 0).show();
                                        return unit;
                                    }
                                    if (Intrinsics.areEqual(uiAction, UiAction.OpenDeviceSettings.INSTANCE)) {
                                        MainActivityKt.App$openSettings(context, mainViewModel, new Intent("android.settings.DEVICE_INFO_SETTINGS"));
                                        return unit;
                                    }
                                    if (Intrinsics.areEqual(uiAction, UiAction.OpenWirelessDebugging.INSTANCE)) {
                                        Intent intentPutExtra = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS").putExtra(":settings:fragment_args_key", "toggle_adb_wireless");
                                        intentPutExtra.getClass();
                                        MainActivityKt.App$openSettings(context, mainViewModel, intentPutExtra);
                                        return unit;
                                    }
                                    if (Intrinsics.areEqual(uiAction, UiAction.OpenWifiSettings.INSTANCE)) {
                                        MainActivityKt.App$openSettings(context, mainViewModel, new Intent("android.settings.WIFI_SETTINGS"));
                                        return unit;
                                    }
                                    if (Intrinsics.areEqual(uiAction, UiAction.OpenStorageSettings.INSTANCE)) {
                                        MainActivityKt.App$openSettings(context, mainViewModel, new Intent("android.settings.INTERNAL_STORAGE_SETTINGS"));
                                        return unit;
                                    }
                                    if (Intrinsics.areEqual(uiAction, UiAction.OpenBatterySettings.INSTANCE)) {
                                        try {
                                            MainActivityKt.App$openSettings(context, mainViewModel, new Intent("android.intent.action.POWER_USAGE_SUMMARY"));
                                            objCreateFailure2 = unit;
                                        } catch (Throwable th4) {
                                            objCreateFailure2 = ResultKt.createFailure(th4);
                                        }
                                        if (Result.m691exceptionOrNullimpl(objCreateFailure2) != null) {
                                            MainActivityKt.App$openSettings(context, mainViewModel, new Intent("android.settings.SETTINGS"));
                                        }
                                        Result.m690boximpl(objCreateFailure2);
                                    } else {
                                        if (Intrinsics.areEqual(uiAction, UiAction.OpenDebugBridge.INSTANCE)) {
                                            DebugSessionView liveDebugSession = mainViewModel.getLiveDebugSession();
                                            if (liveDebugSession != null) {
                                                str = liveDebugSession.bridgeUrl;
                                                if (!StringsKt__StringsJVMKt.startsWith(str, "https://", false)) {
                                                    str = null;
                                                }
                                                if (str == null) {
                                                    str = (String) mainViewModel.pendingTier3UninstallUrl$delegate.getValue();
                                                    if (!StringsKt__StringsJVMKt.startsWith(str, "https://", false)) {
                                                        str = null;
                                                    }
                                                }
                                            } else {
                                                str = (String) mainViewModel.pendingTier3UninstallUrl$delegate.getValue();
                                                if (!StringsKt__StringsJVMKt.startsWith(str, "https://", false)) {
                                                    str = null;
                                                }
                                            }
                                            if (str != null && !StringsKt.isBlank(str)) {
                                                MainActivityKt.App$open(context, mainViewModel, new Intent("android.intent.action.VIEW", Uri.parse(str)));
                                                return unit;
                                            }
                                            DebugSessionHandle debugSession = mainViewModel.getDebugSession();
                                            String str8 = debugSession != null ? debugSession.code : null;
                                            MainActivityKt.openSupport$default(4, context, str8 != null ? str8 : "");
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.ChooseRom.INSTANCE)) {
                                            managedActivityResultLauncher3.launch(new String[]{"application/zip", "application/octet-stream"});
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.PrepareBootDiagnostic.INSTANCE)) {
                                            if (!mainViewModel.getEngineOwned()) {
                                                boolean z5 = mainViewModel.currentSessionView$app().workerAccessRecovery;
                                                if (!mainViewModel.getBusy() && !mainViewModel.getRootBusy() && mainViewModel.getConnectionReady() && ((z5 || (!mainViewModel.currentSessionView$app().workerBlocked && mainViewModel.currentSessionView$app().completionBoot == CompletionBoot.NeedsSupport)) && (job = mainViewModel.getJob()) != null)) {
                                                    mainViewModel.setOperationBusy(true);
                                                    mainViewModel.bootDiagnosticStatus$delegate.setValue(UiTextKt.text(R.string.boot_diagnostic_preparing, new Object[0]));
                                                    DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel.C00462(mainViewModel, job, z5, null), 3);
                                                }
                                            }
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RetryCompletion.INSTANCE)) {
                                            MainViewModel.activate$default(mainViewModel, "complete", null, null, null, null, null, 126);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RestartForStagedUpdate.INSTANCE)) {
                                            if (!mainViewModel.getBusy() && !mainViewModel.getRootBusy() && !mainViewModel.currentSessionView$app().workerBlocked && !mainViewModel.getEngineOwned()) {
                                                File job3 = mainViewModel.getJob();
                                                if (job3 != null) {
                                                    Regex regex2 = SessionLedger.HEX64;
                                                    if (!SessionLedger.hasWriteStarted(job3) && !SessionLedger.hasDoneMarker(job3)) {
                                                        mainViewModel.setOperationBusy(true);
                                                        DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$selectRescue$1.AnonymousClass1(mainViewModel, job3, (Continuation) null, (byte) 5), 3);
                                                    }
                                                } else {
                                                    mainViewModel.setOperationBusy(true);
                                                    DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$selectRescue$1.AnonymousClass1(mainViewModel, job3, (Continuation) null, (byte) 5), 3);
                                                }
                                            }
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RestartPhoneForRoot.INSTANCE)) {
                                            if (!mainViewModel.getBusy() && !mainViewModel.getRootBusy() && !mainViewModel.getWorkerRunning() && !mainViewModel.getEngineOwned() && !mainViewModel.getPendingWorker()) {
                                                File job4 = mainViewModel.getJob();
                                                if (job4 != null) {
                                                    Regex regex3 = SessionLedger.HEX64;
                                                    if (!SessionLedger.hasWriteStarted(job4) && !SessionLedger.hasDoneMarker(job4)) {
                                                        mainViewModel.setOperationBusy(true);
                                                        DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$selectRescue$1.AnonymousClass1(mainViewModel, job4, (Continuation) null, (byte) 6), 3);
                                                    }
                                                } else {
                                                    mainViewModel.setOperationBusy(true);
                                                    DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$selectRescue$1.AnonymousClass1(mainViewModel, job4, (Continuation) null, (byte) 6), 3);
                                                }
                                            }
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.Check.INSTANCE)) {
                                            mainViewModel.runChecks();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CheckWorker.INSTANCE)) {
                                            File job5 = mainViewModel.getJob();
                                            if (job5 != null && !mainViewModel.getBusy() && !mainViewModel.getRootBusy() && !mainViewModel.getChecksBusy() && ((!mainViewModel.getActivationBusy() || ((Boolean) mainViewModel.activationPolling$delegate.getValue()).booleanValue()) && !mainViewModel.getWorkerRunning())) {
                                                mainViewModel.setWorkerCheckFeedback(new UiText(0, (List) null, (String) null, 15));
                                                mainViewModel.setChecksBusy(true);
                                                DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$checkWorker$1(mainViewModel, job5, (Continuation) null, (byte) 0), 3);
                                            }
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CheckSimLock.INSTANCE)) {
                                            mainViewModel.checkSimLock();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.ProbeRoot.INSTANCE)) {
                                            Throwable th5 = mainViewModel.preloadRecoveryFailure;
                                            if (th5 != null) {
                                                mainViewModel.setError(UiTextKt.userText(th5));
                                            } else if (mainViewModel.currentSessionView$app().disk.awaitingArtRestart) {
                                                mainViewModel.setError(UiText.copy$default(UiTextKt.text(R.string.error_art_restart, new Object[0]), 0, null, "CMT_ERROR=ART_RESTORE_WAIT", null, 11));
                                            } else {
                                                File job6 = mainViewModel.getJob();
                                                if ((job6 == null || !ErrorCode$EnumUnboxingLocalUtility.m725m(job6, "done")) && !mainViewModel.getDownloadPending() && !mainViewModel.getBusy() && !mainViewModel.currentSessionView$app().workerBlocked && !mainViewModel.getActivationBusy() && !mainViewModel.getResumable() && !mainViewModel.getPendingWorker()) {
                                                    if (mainViewModel.getAccess() != Access.Active) {
                                                        RomProfile profile2 = mainViewModel.getProfile();
                                                        ReversibleFlowUi ui2 = mainViewModel.reversibleFlowSession.getUi();
                                                        ui2.getClass();
                                                        profile2.getClass();
                                                        if ((profile2.getLocalPreparation() || (profile2.getVivoCnCamera() && ui2.cnCameraMode == CnCameraMode.Rollback)) && !mainViewModel.getPackageReady()) {
                                                            mainViewModel.setWorkerCheckFeedback(new UiText(0, (List) null, (String) null, 15));
                                                            mainViewModel.setOperationBusy(true);
                                                            mainViewModel.setError(new UiText(0, (List) null, (String) null, 15));
                                                            mainViewModel.setError(ErrorSource.Worker, new UiText(0, (List) null, (String) null, 15), "Install");
                                                            mainViewModel.operationGuarded = true;
                                                            mainViewModel.syncOperationKeepAlive(true);
                                                            DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$probeRoot$3(mainViewModel, null), 3);
                                                        }
                                                    } else {
                                                        mainViewModel.setWorkerCheckFeedback(new UiText(0, (List) null, (String) null, 15));
                                                        mainViewModel.setOperationBusy(true);
                                                        mainViewModel.setError(new UiText(0, (List) null, (String) null, 15));
                                                        mainViewModel.setError(ErrorSource.Worker, new UiText(0, (List) null, (String) null, 15), "Install");
                                                        mainViewModel.operationGuarded = true;
                                                        mainViewModel.syncOperationKeepAlive(true);
                                                        DelayKt.launch$default(ViewModelKt.getViewModelScope(mainViewModel), null, new MainViewModel$probeRoot$3(mainViewModel, null), 3);
                                                    }
                                                }
                                            }
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.PrepareConnection.INSTANCE) || Intrinsics.areEqual(uiAction, UiAction.ConnectPhone.INSTANCE) || Intrinsics.areEqual(uiAction, UiAction.PairPhone.INSTANCE)) {
                                            mutableState7.setValue(uiAction);
                                            if (Build.VERSION.SDK_INT < 37 || context.checkSelfPermission("android.permission.ACCESS_LOCAL_NETWORK") == 0) {
                                                MainActivityKt.App$connect(mainViewModel, uiAction);
                                                return unit;
                                            }
                                            SharedPreferences sharedPreferences2 = context.getSharedPreferences("ui", 0);
                                            Activity activity2 = context instanceof Activity ? (Activity) context : null;
                                            if (!sharedPreferences2.getBoolean("connection_network_requested", false) || activity2 == null || activity2.shouldShowRequestPermissionRationale("android.permission.ACCESS_LOCAL_NETWORK")) {
                                                sharedPreferences2.edit().putBoolean("connection_network_requested", true).apply();
                                                managedActivityResultLauncher4.launch("android.permission.ACCESS_LOCAL_NETWORK");
                                                return unit;
                                            }
                                            MainActivityKt.App$open(context, mainViewModel, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + ((Activity) context).getPackageName())));
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CancelConnection.INSTANCE)) {
                                            mainViewModel.cancelConnection();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CreateOrder.INSTANCE)) {
                                            MainViewModel.activate$default(mainViewModel, "create", null, null, null, null, null, 126);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CreateUsdtOrder.INSTANCE)) {
                                            MainViewModel.activate$default(mainViewModel, "usdt-create", null, null, null, null, null, 126);
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SubmitUsdt) {
                                            UiAction.SubmitUsdt submitUsdt = (UiAction.SubmitUsdt) uiAction;
                                            String str9 = submitUsdt.network;
                                            String str10 = submitUsdt.txId;
                                            mainViewModel.getClass();
                                            MainViewModel.activate$default(mainViewModel, "usdt-submit", null, null, str9, ErrorCode$EnumUnboxingLocalUtility.m(str10, str10), null, 102);
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SelectVivoMarket) {
                                            mainViewModel.selectVivoMarket(((UiAction.SelectVivoMarket) uiAction).market);
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SelectVivoRfMode) {
                                            mainViewModel.selectVivoRfMode(((UiAction.SelectVivoRfMode) uiAction).mode);
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SetVivoRfUserSymptom) {
                                            mainViewModel.updateVivoRfUserSymptom(((UiAction.SetVivoRfUserSymptom) uiAction).symptom);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CheckVivoRfHistory.INSTANCE)) {
                                            mainViewModel.checkVivoRfHistory();
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SelectVivoCnCameraMode) {
                                            mainViewModel.selectVivoCnCameraMode(((UiAction.SelectVivoCnCameraMode) uiAction).mode);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.StartVivoCnCameraRollback.INSTANCE)) {
                                            mainViewModel.startVivoCnCameraRollback();
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SetVivoZaloAudioRevert) {
                                            mainViewModel.setVivoZaloAudioRevert(((UiAction.SetVivoZaloAudioRevert) uiAction).revert);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.SelectVivoZaloAudioFlow.INSTANCE)) {
                                            mainViewModel.selectVivoZaloAudioFlow();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.SelectVivoRfUpgradeFlow.INSTANCE)) {
                                            mainViewModel.selectVivoRfUpgradeFlow();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RetryVivoPostFix.INSTANCE)) {
                                            mainViewModel.retryVivoPostFix();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.VerifyVivoStage2Postboot.INSTANCE)) {
                                            mainViewModel.verifyVivoStage2Postboot();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.OpenVivoGnssSheet.INSTANCE) || Intrinsics.areEqual(uiAction, UiAction.SelectVivoGnssCard.INSTANCE)) {
                                            mainViewModel.selectVivoGnssCard();
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SelectVivoGnssMethod) {
                                            mainViewModel.selectVivoGnssMethod(((UiAction.SelectVivoGnssMethod) uiAction).method);
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SetVivoGnssColdReset) {
                                            mainViewModel.vivoGnssColdReset$delegate.setValue(Boolean.valueOf(((UiAction.SetVivoGnssColdReset) uiAction).enabled));
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SetVivoGnssIsolateCarGps) {
                                            mainViewModel.setVivoGnssIsolateCarGpsChoice(((UiAction.SetVivoGnssIsolateCarGps) uiAction).enabled);
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SetVivoGnssDeepRevert) {
                                            mainViewModel.vivoGnssDeepRevert$delegate.setValue(Boolean.valueOf(((UiAction.SetVivoGnssDeepRevert) uiAction).revert));
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RunVivoGnssQuickFix.INSTANCE)) {
                                            mainViewModel.runVivoGnssQuickFix(false, false);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RunVivoGnssQuickFixReset.INSTANCE)) {
                                            mainViewModel.runVivoGnssQuickFix(false, true);
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.StartVivoDeepGnss) {
                                            mainViewModel.startVivoDeepGnss(((UiAction.StartVivoDeepGnss) uiAction).revert);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.ConsumeVivoDeepGnssAdvance.INSTANCE)) {
                                            mainViewModel.consumeVivoDeepGnssStepAdvance();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RunVivoRfAiDiagnosis.INSTANCE)) {
                                            mainViewModel.runVivoRfAiDiagnosis(false);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RefreshVivoRfAiDiagnosis.INSTANCE)) {
                                            mainViewModel.runVivoRfAiDiagnosis(true);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.ApplyVivoRfAiRecipe.INSTANCE)) {
                                            mainViewModel.applyVivoRfAiRecipe();
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SubmitVivoRfUserReply) {
                                            UiAction.SubmitVivoRfUserReply submitVivoRfUserReply = (UiAction.SubmitVivoRfUserReply) uiAction;
                                            mainViewModel.submitVivoRfUserReply(submitVivoRfUserReply.optionId, submitVivoRfUserReply.freeText, submitVivoRfUserReply.resolved, submitVivoRfUserReply.grantVoiceCallConsent);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RunVivoRfQuickRecheck.INSTANCE)) {
                                            mainViewModel.runVivoRfQuickRecheck();
                                            return unit;
                                        }
                                        if (uiAction instanceof UiAction.SendVivoRfFollowUp) {
                                            mainViewModel.sendVivoRfFollowUp(((UiAction.SendVivoRfFollowUp) uiAction).text);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.SendRequest.INSTANCE)) {
                                            MainViewModel.activate$default(mainViewModel, "request", null, null, null, null, null, 126);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.Start.INSTANCE)) {
                                            mainViewModel.startFlash();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.Reboot.INSTANCE) || Intrinsics.areEqual(uiAction, UiAction.AutoRebootStage2.INSTANCE)) {
                                            mainViewModel.reboot();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CheckKeepProfiles.INSTANCE)) {
                                            mainViewModel.checkKeepProfiles();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CheckTemporaryRoot.INSTANCE)) {
                                            mainViewModel.checkTemporaryRoot();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CleanTemporaryRoot.INSTANCE)) {
                                            mainViewModel.cleanTemporaryRoot();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CheckPhotosAiLabel.INSTANCE)) {
                                            mainViewModel.checkPhotosAiLabel();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RequestPhotosAiLabel.INSTANCE)) {
                                            mainViewModel.requestPhotosAiLabel();
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.ApplyPhotosAiLabel.INSTANCE)) {
                                            mainViewModel.photosAiLabel(Boolean.FALSE, false);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.RemovePhotosAiLabel.INSTANCE)) {
                                            mainViewModel.photosAiLabel(Boolean.TRUE, false);
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.OpenPhotos.INSTANCE)) {
                                            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(PhotosAiLabel.PACKAGE);
                                            if (launchIntentForPackage != null) {
                                                MainActivityKt.App$open(context, mainViewModel, launchIntentForPackage);
                                                return unit;
                                            }
                                            mainViewModel.externalError(UiTextKt.text(R.string.external_open_failed, new Object[0]));
                                            return unit;
                                        }
                                        if (Intrinsics.areEqual(uiAction, UiAction.CancelPreparation.INSTANCE)) {
                                            mainViewModel.cancelPreparation();
                                            return unit;
                                        }
                                        if (!Intrinsics.areEqual(uiAction, UiAction.Home.INSTANCE)) {
                                            if (Intrinsics.areEqual(uiAction, UiAction.ShowSession.INSTANCE)) {
                                                mainViewModel.showSession();
                                                return unit;
                                            }
                                            if (Intrinsics.areEqual(uiAction, UiAction.ExportLogs.INSTANCE)) {
                                                mainViewModel.exportLogs(new MainActivityKt$$ExternalSyntheticLambda29(context, (byte) 1));
                                                return unit;
                                            }
                                            if (Intrinsics.areEqual(uiAction, UiAction.SendReport.INSTANCE)) {
                                                MainViewModel.sendErrorReport$default(mainViewModel);
                                                return unit;
                                            }
                                            if (!Intrinsics.areEqual(uiAction, UiAction.RequestSupport.INSTANCE)) {
                                                if (Intrinsics.areEqual(uiAction, UiAction.DismissTicket.INSTANCE)) {
                                                    mainViewModel.dismissTicket();
                                                    return unit;
                                                }
                                                if (Intrinsics.areEqual(uiAction, UiAction.ContactTicket.INSTANCE)) {
                                                    SupportTicket ticket2 = mainViewModel.getTicket();
                                                    String str11 = ticket2 != null ? ticket2.code : null;
                                                    MainActivityKt.openSupport$default(4, context, str11 != null ? str11 : "");
                                                    return unit;
                                                }
                                                if (Intrinsics.areEqual(uiAction, UiAction.CancelEngine.INSTANCE)) {
                                                    mainViewModel.cancelEngine();
                                                    return unit;
                                                }
                                                if (Intrinsics.areEqual(uiAction, UiAction.ResetPendingOta.INSTANCE)) {
                                                    mainViewModel.resetPendingOta();
                                                    return unit;
                                                }
                                                if (Intrinsics.areEqual(uiAction, UiAction.CleanupSnapshot.INSTANCE)) {
                                                    mainViewModel.cleanupSnapshot();
                                                    return unit;
                                                }
                                                ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.m$1();
                                                return null;
                                            }
                                        } else if (!mainViewModel.getBusy() && !mainViewModel.currentSessionView$app().workerBlocked) {
                                            mainViewModel.setScreen(Screen.Home);
                                            return unit;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (!mainViewModel.getBusy() && !mainViewModel.currentSessionView$app().workerBlocked && !mainViewModel.getActivationBusy() && !mainViewModel.getPendingWorker() && !mainViewModel.getResumable()) {
                        File job7 = mainViewModel.getJob();
                        String str12 = (job7 == null || (serviceReceipt = mainViewModel.getServiceReceipt()) == null) ? null : BundleKt.read(job7, serviceReceipt.orderId);
                        if (str12 == null) {
                            mainViewModel.setError(UiTextKt.text(R.string.activation_unavailable_help, new Object[0]));
                            return unit;
                        }
                        mainViewModel.recoveryDisplay$delegate.setValue(str12);
                        mainViewModel.recoverySaveStatus$delegate.setValue(new UiText(0, (List) null, (String) null, 15));
                        return unit;
                    }
                }
            }
        } else if (mainViewModel.currentSessionView$app().canUpdateApp) {
            if (context.getPackageManager().canRequestPackageInstalls()) {
                mainViewModel.downloadAppUpdate();
            } else {
                try {
                    managedActivityResultLauncher5.launch(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                    objCreateFailure4 = unit;
                } catch (Throwable th6) {
                    objCreateFailure4 = ResultKt.createFailure(th6);
                }
                Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure4);
                if (thM691exceptionOrNullimpl != null) {
                    mainViewModel.externalError(UiText.copy$default(UiTextKt.text(R.string.external_open_failed, new Object[0]), 0, null, TuplesKt.stackTraceToString(thM691exceptionOrNullimpl), null, 11));
                }
                Result.m690boximpl(objCreateFailure4);
            }
        }
        return unit;
    }
}
