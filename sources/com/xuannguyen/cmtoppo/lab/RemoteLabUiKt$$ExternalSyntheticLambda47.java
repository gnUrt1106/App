package com.xuannguyen.cmtoppo.lab;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobParameters;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider;
import androidx.compose.foundation.text.contextmenu.internal.FloatingTextActionModeCallback;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.font.AndroidFontLoader;
import androidx.compose.ui.unit.DpKt;
import androidx.core.os.BundleKt;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import com.devsync.app.R;
import com.xuannguyen.cmtoppo.MainActivity;
import com.xuannguyen.cmtoppo.MainActivityKt$App$11$1$2$6$1;
import com.xuannguyen.cmtoppo.core.PostbootCompletionReceiver;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.download.DownloadState;
import com.xuannguyen.cmtoppo.download.RomDownloadJobService;
import com.xuannguyen.cmtoppo.download.RomDownloadJobService$$ExternalSyntheticLambda3;
import com.xuannguyen.cmtoppo.download.RomDownloadService;
import com.xuannguyen.cmtoppo.download.RomDownloadService$execute$7;
import com.xuannguyen.cmtoppo.download.RomStagingPipeline;
import com.xuannguyen.cmtoppo.download.StagingOutcome;
import com.xuannguyen.cmtoppo.service.ServiceClient$post$1;
import com.xuannguyen.cmtoppo.ui.WorkflowState;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;
import okhttp3.MediaType;
import org.conscrypt.ct.CTConstants;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteLabUiKt$$ExternalSyntheticLambda47 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ RemoteLabUiKt$$ExternalSyntheticLambda47(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        Object objCreateFailure;
        Object value;
        byte b = 1;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                DiscoveredAdbPorts discoveredAdbPorts = (DiscoveredAdbPorts) this.f$0;
                WorkflowState workflowState = (WorkflowState) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                Integer connectPort = discoveredAdbPorts.connectPort;
                if (connectPort != null || workflowState.getConnectPort() == null) {
                    if (connectPort == null) {
                        connectPort = workflowState.getConnectPort();
                    }
                    mutableState.setValue(connectPort);
                    return;
                }
                return;
            case 1:
                AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider = (AndroidTextContextMenuToolbarProvider) this.f$0;
                AndroidTextContextMenuToolbarProvider.TextActionModeCallbackImpl textActionModeCallbackImpl = (AndroidTextContextMenuToolbarProvider.TextActionModeCallbackImpl) this.f$1;
                AndroidTextContextMenuToolbarProvider.TextContextMenuSessionImpl textContextMenuSessionImpl = (AndroidTextContextMenuToolbarProvider.TextContextMenuSessionImpl) this.f$2;
                View view = androidTextContextMenuToolbarProvider.view;
                FloatingTextActionModeCallback floatingTextActionModeCallback = new FloatingTextActionModeCallback();
                floatingTextActionModeCallback.textActionModeCallback = textActionModeCallbackImpl;
                VarHandle.storeStoreFence();
                ActionMode actionModeStartActionMode = view.startActionMode(floatingTextActionModeCallback, 1);
                Intrinsics.areEqual(androidTextContextMenuToolbarProvider.actionMode, actionModeStartActionMode);
                if (actionModeStartActionMode == null) {
                    textContextMenuSessionImpl.close();
                    return;
                }
                return;
            case 2:
                AndroidFontLoader androidFontLoader = (AndroidFontLoader) this.f$0;
                DpKt dpKt = (DpKt) this.f$1;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f$2;
                try {
                    FontRequestEmojiCompatConfig fontRequestEmojiCompatConfigCreate = BundleKt.create(androidFontLoader.context);
                    if (fontRequestEmojiCompatConfigCreate == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = (FontRequestEmojiCompatConfig.FontRequestMetadataLoader) fontRequestEmojiCompatConfigCreate.mMetadataLoader;
                    synchronized (fontRequestMetadataLoader.mLock) {
                        fontRequestMetadataLoader.mExecutor = threadPoolExecutor;
                        break;
                    }
                    EmojiCompat.MetadataRepoLoader metadataRepoLoader = fontRequestEmojiCompatConfigCreate.mMetadataLoader;
                    EmojiCompatInitializer$BackgroundDefaultLoader$1 emojiCompatInitializer$BackgroundDefaultLoader$1 = new EmojiCompatInitializer$BackgroundDefaultLoader$1();
                    emojiCompatInitializer$BackgroundDefaultLoader$1.val$loaderCallback = dpKt;
                    emojiCompatInitializer$BackgroundDefaultLoader$1.val$executor = threadPoolExecutor;
                    VarHandle.storeStoreFence();
                    metadataRepoLoader.load(emojiCompatInitializer$BackgroundDefaultLoader$1);
                    return;
                } catch (Throwable th) {
                    dpKt.onFailed(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case CTConstants.CERTIFICATE_LENGTH_BYTES /* 3 */:
                Context context = (Context) this.f$0;
                File file = (File) this.f$1;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f$2;
                try {
                    PostbootCompletionReceiver.handlePostbootCheck(context, file);
                    return;
                } finally {
                    PostbootCompletionReceiver.clearInFlight();
                    pendingResult.finish();
                }
            case 4:
                RomDownloadJobService romDownloadJobService = (RomDownloadJobService) this.f$0;
                JobParameters jobParameters = (JobParameters) this.f$1;
                DownloadState downloadState = (DownloadState) this.f$2;
                AtomicBoolean atomicBoolean = RomDownloadJobService.running;
                byte b2 = 0;
                try {
                    AtomicBoolean atomicBoolean2 = RomDownloadService.running;
                    AbstractMap$$ExternalSyntheticLambda0 abstractMap$$ExternalSyntheticLambda0 = new AbstractMap$$ExternalSyntheticLambda0((byte) 13);
                    abstractMap$$ExternalSyntheticLambda0.f$0 = romDownloadJobService;
                    VarHandle.storeStoreFence();
                    Class<RomDownloadJobService> cls = RomDownloadJobService.class;
                    MainActivityKt$App$11$1$2$6$1 mainActivityKt$App$11$1$2$6$1 = new MainActivityKt$App$11$1$2$6$1(0, romDownloadJobService, cls, "checkStopped", "checkStopped()V", 0, (byte) 8);
                    RomDownloadJobService$$ExternalSyntheticLambda3 romDownloadJobService$$ExternalSyntheticLambda3 = new RomDownloadJobService$$ExternalSyntheticLambda3(b2);
                    romDownloadJobService$$ExternalSyntheticLambda3.f$0 = romDownloadJobService;
                    VarHandle.storeStoreFence();
                    RomDownloadJobService$$ExternalSyntheticLambda3 romDownloadJobService$$ExternalSyntheticLambda4 = new RomDownloadJobService$$ExternalSyntheticLambda3(b);
                    romDownloadJobService$$ExternalSyntheticLambda4.f$0 = romDownloadJobService;
                    VarHandle.storeStoreFence();
                    RomDownloadJobService$$ExternalSyntheticLambda3 romDownloadJobService$$ExternalSyntheticLambda5 = new RomDownloadJobService$$ExternalSyntheticLambda3((byte) 2);
                    romDownloadJobService$$ExternalSyntheticLambda5.f$0 = romDownloadJobService;
                    VarHandle.storeStoreFence();
                    try {
                        z = false;
                        try {
                            StagingOutcome stagingOutcomeRunStagingSession$app = TuplesKt.runStagingSession$app(romDownloadJobService, downloadState, abstractMap$$ExternalSyntheticLambda0, mainActivityKt$App$11$1$2$6$1, romDownloadJobService$$ExternalSyntheticLambda3, romDownloadJobService$$ExternalSyntheticLambda4, romDownloadJobService$$ExternalSyntheticLambda5, new ServiceClient$post$1(1, romDownloadJobService, cls, "update", "update(Lcom/xuannguyen/cmtoppo/download/DownloadState;)V", 0, (byte) 25), new RomDownloadService$execute$7(4, romDownloadJobService, cls, "progress", "progress(Ljava/lang/String;JJLcom/xuannguyen/cmtoppo/UiText;)V", 0, (byte) 1), new MainActivityKt$App$11$1$2$6$1(0, romDownloadJobService, cls, "networkAvailable", "networkAvailable()Z", 0, (byte) 9), new MainActivityKt$App$11$1$2$6$1(0, romDownloadJobService, cls, "isNetworkConnected", "isNetworkConnected()Z", 0, (byte) 10), new ServiceClient$post$1(1, romDownloadJobService, cls, "sleepChecked", "sleepChecked(J)V", 0, (byte) 24), true);
                            romDownloadJobService = romDownloadJobService;
                            try {
                                boolean z2 = stagingOutcomeRunStagingSession$app == StagingOutcome.RESCHEDULE_TRANSIENT && romDownloadJobService.control.length() == 0;
                                RomStagingPipeline romStagingPipeline = romDownloadJobService.activePipeline;
                                if (romStagingPipeline != null) {
                                    romStagingPipeline.disconnect();
                                }
                                romDownloadJobService.activePipeline = null;
                                romDownloadJobService.releaseLocks();
                                if (RomDownloadJobService.activeInstance == romDownloadJobService) {
                                    RomDownloadJobService.activeInstance = null;
                                }
                                romDownloadJobService.activeParams = null;
                                RomDownloadJobService.running.set(false);
                                ExecutorService executorService = romDownloadJobService.executor;
                                if (executorService != null) {
                                    executorService.shutdown();
                                }
                                romDownloadJobService.executor = null;
                                if (romDownloadJobService.stoppedBySystem) {
                                    return;
                                }
                                try {
                                    romDownloadJobService.jobFinished(jobParameters, z2);
                                    return;
                                } catch (Throwable th2) {
                                    ResultKt.createFailure(th2);
                                    return;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                Throwable th4 = th;
                                RomStagingPipeline romStagingPipeline2 = romDownloadJobService.activePipeline;
                                if (romStagingPipeline2 != null) {
                                    romStagingPipeline2.disconnect();
                                }
                                romDownloadJobService.activePipeline = null;
                                romDownloadJobService.releaseLocks();
                                if (RomDownloadJobService.activeInstance == romDownloadJobService) {
                                    RomDownloadJobService.activeInstance = null;
                                }
                                romDownloadJobService.activeParams = null;
                                RomDownloadJobService.running.set(z);
                                ExecutorService executorService2 = romDownloadJobService.executor;
                                if (executorService2 != null) {
                                    executorService2.shutdown();
                                }
                                romDownloadJobService.executor = null;
                                if (romDownloadJobService.stoppedBySystem) {
                                    throw th4;
                                }
                                try {
                                    romDownloadJobService.jobFinished(jobParameters, z);
                                    throw th4;
                                } catch (Throwable th5) {
                                    ResultKt.createFailure(th5);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            romDownloadJobService = romDownloadJobService;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        z = false;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    z = false;
                }
                break;
            default:
                RemoteLabService remoteLabService = (RemoteLabService) this.f$0;
                Integer num = (Integer) this.f$1;
                String str = (String) this.f$2;
                MediaType mediaType = RemoteLabService.JSON_MEDIA;
                try {
                    ExecutorService executorService3 = RemoteLabAdbHelper.nsdExecutor;
                    RemoteLabAdbHelper.pair(num.intValue(), remoteLabService, str);
                    objCreateFailure = Unit.INSTANCE;
                    break;
                } catch (Throwable th9) {
                    objCreateFailure = ResultKt.createFailure(th9);
                }
                if (objCreateFailure instanceof Result.Failure) {
                    Throwable thM691exceptionOrNullimpl = Result.m691exceptionOrNullimpl(objCreateFailure);
                    String message = thM691exceptionOrNullimpl != null ? thM691exceptionOrNullimpl.getMessage() : null;
                    if (message == null) {
                        message = "";
                    }
                    Log.w("CMT_REMOTE_LAB", "Notification 6-digit pairing failed: ".concat(message));
                    String string = remoteLabService.getString(R.string.remote_lab_pair_err_failed);
                    string.getClass();
                    StateFlowImpl stateFlowImpl = RemoteLabService._pairFeedbackOk;
                    Boolean bool = Boolean.FALSE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool);
                    StateFlowImpl stateFlowImpl2 = RemoteLabService._pairFeedback;
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, string);
                    NotificationManager notificationManager = (NotificationManager) remoteLabService.getSystemService(NotificationManager.class);
                    Integer num2 = remoteLabService.lastDetectedPairPort;
                    notificationManager.notify(442, remoteLabService.buildPairNotification(Integer.valueOf(num2 != null ? num2.intValue() : num.intValue()), string, true));
                    return;
                }
                Log.i("CMT_REMOTE_LAB", "Notification 6-digit pairing succeeded on port " + num);
                StateFlowImpl stateFlowImpl3 = RemoteLabService._pairFeedbackOk;
                Boolean bool2 = Boolean.TRUE;
                stateFlowImpl3.getClass();
                stateFlowImpl3.updateState(null, bool2);
                StateFlowImpl stateFlowImpl4 = RemoteLabService._pairFeedback;
                String string2 = remoteLabService.getString(R.string.remote_lab_pair_success_feedback);
                string2.getClass();
                stateFlowImpl4.getClass();
                stateFlowImpl4.updateState(null, string2);
                StateFlowImpl stateFlowImpl5 = RemoteLabService._pairSuccessCount;
                do {
                    value = stateFlowImpl5.getValue();
                } while (!stateFlowImpl5.compareAndSet(value, Integer.valueOf(((Number) value).intValue() + 1)));
                remoteLabService.stopPairWatchInternal();
                if (((RemoteLabState) RemoteLabService.controller.state.$$delegate_0.getValue()).getActive()) {
                    return;
                }
                try {
                    remoteLabService.stopForeground(1);
                    break;
                } catch (Throwable th10) {
                    ResultKt.createFailure(th10);
                }
                try {
                    remoteLabService.ensurePairChannel();
                    Notification notificationBuild = new Notification.Builder(remoteLabService, "remote-lab-pair-ue").setSmallIcon(android.R.drawable.stat_notify_sync).setContentTitle(remoteLabService.getString(R.string.remote_lab_pair_success_title)).setContentText(remoteLabService.getString(R.string.remote_lab_pair_success_text)).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(remoteLabService, 443, new Intent(remoteLabService, (Class<?>) MainActivity.class).addFlags(603979776), 201326592)).build();
                    notificationBuild.getClass();
                    ((NotificationManager) remoteLabService.getSystemService(NotificationManager.class)).notify(443, notificationBuild);
                    break;
                } catch (Throwable th11) {
                    ResultKt.createFailure(th11);
                }
                remoteLabService.stopSelf();
                return;
        }
    }
}
