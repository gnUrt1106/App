package com.xuannguyen.cmtoppo.service;

import android.app.NotificationManager;
import android.app.Service;
import androidx.core.os.BundleKt;
import com.xuannguyen.cmtoppo.core.RuntimeStore;
import com.xuannguyen.cmtoppo.core.ShellDaemon;
import com.xuannguyen.cmtoppo.lab.RemoteLabController;
import com.xuannguyen.cmtoppo.lab.RemoteLabService;
import com.xuannguyen.cmtoppo.lab.RemoteLabState;
import java.io.File;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DebugSessionService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Service f$0;
    public /* synthetic */ long f$1;

    public /* synthetic */ DebugSessionService$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        String str;
        String str2;
        long jNanoTime;
        DebugSessionView debugSessionView;
        String str3;
        Object objPrevious;
        switch (this.$r8$classId) {
            case ShellDaemon.$stable /* 0 */:
                DebugSessionService debugSessionService = (DebugSessionService) this.f$0;
                long j = this.f$1;
                AtomicBoolean atomicBoolean = DebugSessionService.running;
                debugSessionService.getClass();
                try {
                    Object obj = RuntimeStore.installationLock;
                    objCreateFailure = BundleKt.installation(new File(debugSessionService.getNoBackupFilesDir(), "runtime"));
                    loop0: while (true) {
                        int i = 0;
                        while (true) {
                            try {
                                if (debugSessionService.stopped || debugSessionService.sessionGen.get() != j) {
                                    break loop0;
                                }
                                Regex regex = DebugSessionHandle.HEX64;
                                DebugSessionHandle debugSessionHandleLoad = PayloadDelivery.load(debugSessionService);
                                if (debugSessionHandleLoad == null) {
                                    break loop0;
                                }
                                jNanoTime = System.nanoTime();
                                DebugSessionClient$PollResult debugSessionClient$PollResultPollOrWaitResult$app = PayloadDelivery.pollOrWaitResult$app(debugSessionHandleLoad, str2, str, 15000);
                                debugSessionView = debugSessionClient$PollResultPollOrWaitResult$app.view;
                                if (debugSessionView == null) {
                                    Long l = debugSessionClient$PollResultPollOrWaitResult$app.retryAfterMs;
                                    long jCoerceIn = l != null ? UnsignedKt.coerceIn(l.longValue(), 1000L, 60000L) : PayloadDelivery.fullJitterDelayMs$default(i, 4000L, 30000L, null, 1000L, 8);
                                    i++;
                                    if (i > 10) {
                                        i = 10;
                                    }
                                    debugSessionService.sleepInterruptible(jCoerceIn, j);
                                }
                            } catch (InterruptedException unused) {
                                if (debugSessionService.sessionGen.get() != j) {
                                    return;
                                } else {
                                    DebugSessionService.running.set(false);
                                }
                            } catch (Throwable th) {
                                if (debugSessionService.sessionGen.get() != j) {
                                    throw th;
                                }
                                DebugSessionService.running.set(false);
                                try {
                                    debugSessionService.stopForeground(1);
                                    break;
                                } catch (Throwable th2) {
                                    ResultKt.createFailure(th2);
                                }
                                debugSessionService.stopSelf();
                                throw th;
                            }
                        }
                        str = debugSessionView.etag;
                        AtomicBoolean atomicBoolean2 = DebugSessionService.running;
                        PayloadDelivery.publishLiveView(debugSessionView);
                        DebugTimelineItem debugTimelineItem = (DebugTimelineItem) CollectionsKt.lastOrNull(debugSessionView.timeline);
                        if (debugTimelineItem == null || (str3 = debugTimelineItem.text) == null) {
                            DebugProgressEntry debugProgressEntry = (DebugProgressEntry) CollectionsKt.lastOrNull(debugSessionView.progress);
                            str3 = debugProgressEntry != null ? debugProgressEntry.messageVi : "Đang xử lý…";
                        }
                        String str4 = str3;
                        try {
                            ((NotificationManager) debugSessionService.getSystemService(NotificationManager.class)).notify(420, debugSessionService.buildProgressNotification(debugSessionView.code, str4, debugSessionView));
                        } catch (Throwable th3) {
                            ResultKt.createFailure(th3);
                        }
                        String str5 = debugSessionView.id + ":" + debugSessionView.state;
                        boolean isViAlert = java.util.Locale.getDefault().getLanguage().equals("vi");
                        if (!str5.equals(DebugSessionService.lastAlertedKey) && (debugSessionView.getFixReady() || debugSessionView.getTerminal() || debugSessionView.state.equals("ESCALATED_HUMAN"))) {
                            DebugSessionService.lastAlertedKey = str5;
                            String alertTitle;
                            if (debugSessionView.getFixReady()) {
                                alertTitle = isViAlert ? "CMTOplus · Bản sửa lỗi đã sẵn sàng!" : "CMTOplus · Fix ready!";
                            } else if (debugSessionView.getTerminal()) {
                                alertTitle = isViAlert ? "CMTOplus · Cài đặt hoàn tất!" : "CMTOplus · Completed!";
                            } else {
                                alertTitle = isViAlert ? "CMTOplus · Kỹ thuật viên đã tiếp nhận" : "CMTOplus · Technician assigned";
                            }
                            debugSessionService.notifyAlert(alertTitle, str4);
                        }
                        ArrayList arrayList = debugSessionView.timeline;
                        ListIterator listIterator = arrayList.listIterator(arrayList.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                        } while (!Intrinsics.areEqual(((DebugTimelineItem) objPrevious).kind, "admin_reply"));
                        DebugTimelineItem debugTimelineItem2 = (DebugTimelineItem) objPrevious;
                        if (debugTimelineItem2 != null && !Intrinsics.areEqual(debugTimelineItem2.id, DebugSessionService.lastAdminReplyId)) {
                            boolean z = DebugSessionService.lastAdminReplyId.length() > 0;
                            DebugSessionService.lastAdminReplyId = debugTimelineItem2.id;
                            if (z) {
                                debugSessionService.notifyAlert((isViAlert ? "CMTOplus · Phản hồi mới (" : "CMTOplus · New reply (") + debugSessionView.code + ")", debugTimelineItem2.text);
                            }
                        }
                        if (debugSessionView.getTerminal()) {
                            break;
                        }
                        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
                        if (jNanoTime2 < 750) {
                            debugSessionService.sleepInterruptible(750 - jNanoTime2, j);
                        }
                        break;
                    }
                } catch (Throwable th4) {
                    objCreateFailure = ResultKt.createFailure(th4);
                }
                str = "";
                if (objCreateFailure instanceof Result.Failure) {
                    objCreateFailure = "";
                }
                str2 = (String) objCreateFailure;
                if (debugSessionService.sessionGen.get() == j) {
                    DebugSessionService.running.set(false);
                    try {
                        debugSessionService.stopForeground(1);
                        break;
                    } catch (Throwable th5) {
                        ResultKt.createFailure(th5);
                    }
                    debugSessionService.stopSelf();
                    return;
                }
                return;
            default:
                long j2 = this.f$1;
                RemoteLabService remoteLabService = (RemoteLabService) this.f$0;
                RemoteLabController remoteLabController = RemoteLabService.controller;
                if (j2 != remoteLabController.generation.get() || ((RemoteLabState) remoteLabController.state.$$delegate_0.getValue()).getActive() || ((Boolean) RemoteLabService._pairWatchActive.getValue()).booleanValue()) {
                    return;
                }
                try {
                    remoteLabService.stopForeground(1);
                } catch (Throwable th6) {
                    ResultKt.createFailure(th6);
                }
                int i2 = remoteLabService.lastSessionStartId;
                if (i2 > 0) {
                    remoteLabService.stopSelfResult(i2);
                    return;
                } else {
                    remoteLabService.stopSelf();
                    return;
                }
        }
    }
}
