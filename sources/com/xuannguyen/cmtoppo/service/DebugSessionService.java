package com.xuannguyen.cmtoppo.service;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Updater;
import com.xuannguyen.cmtoppo.MainActivity;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DebugSessionService extends Service {
    public final AtomicLong sessionGen = new AtomicLong(0);
    public volatile boolean stopped;
    public PowerManager.WakeLock wakeLock;
    public static final AtomicBoolean running = new AtomicBoolean(false);
    public static final AtomicBoolean dataSyncTimedOut = new AtomicBoolean(false);
    public static final ParcelableSnapshotMutableState liveView$delegate = Updater.mutableStateOf$default(null);
    public static volatile String lastAlertedKey = "";
    public static volatile String lastAdminReplyId = "";

    public final Notification buildProgressNotification(String str, String str2, DebugSessionView debugSessionView) {
        String str3;
        int i;
        String strConcat;
        String strM;
        String str4;
        String str5;
        String strM2;
        String str6;
        DebugEtaView debugEtaView;
        Locale locale = getResources().getConfiguration().getLocales().get(0);
        String languageTag = locale != null ? locale.toLanguageTag() : null;
        if (languageTag == null) {
            languageTag = "";
        }
        boolean zIsVietnameseLocale = LiveNotificationBuilder.isVietnameseLocale(languageTag);
        if (debugSessionView == null || (debugEtaView = debugSessionView.eta) == null) {
            str3 = null;
        } else {
            str3 = zIsVietnameseLocale ? debugEtaView.labelVi : debugEtaView.labelEn;
        }
        String str7 = str3 != null ? str3 : "";
        int i2 = debugSessionView != null ? debugSessionView.phaseIndex : 0;
        String str8 = debugSessionView != null ? debugSessionView.state : "OPEN_DIAGNOSING";
        Integer num = debugSessionView != null ? debugSessionView.queuePosition : null;
        int i3 = debugSessionView != null ? debugSessionView.clusterSize : 1;
        int i4 = Build.VERSION.SDK_INT;
        str2.getClass();
        int iCoerceIn = UnsignedKt.coerceIn(i2, 0, 3);
        boolean zContains = ArraysKt.toSet(new String[]{"RESOLVED_COMMITTED", "VERIFIED_BOOTED"}).contains(str8);
        boolean zContains2 = ArraysKt.toSet(new String[]{"FIX_READY_TIER1", "FIX_READY_TIER2", "FIX_READY_TIER3"}).contains(str8);
        if (zContains || zContains2 || iCoerceIn >= 3) {
            i = 100;
        } else if (iCoerceIn == 2) {
            i = 75;
        } else {
            i = iCoerceIn == 1 ? 45 : 18;
        }
        int i5 = i;
        if (zContains2) {
            strConcat = (zIsVietnameseLocale ? "Bản sửa lỗi sẵn sàng · " : "Fix is ready · ").concat(str);
        } else if (zContains) {
            strConcat = (zIsVietnameseLocale ? "Hoàn tất cài đặt · " : "Install complete · ").concat(str);
        } else if (str8.equals("ESCALATED_HUMAN")) {
            strConcat = (zIsVietnameseLocale ? "Kỹ thuật viên đang xử lý · " : "Engineer reviewing · ").concat(str);
        } else if (str8.equals("DIAGNOSED_NEEDS_SHIP")) {
            strConcat = ObjectListKt$$ExternalSyntheticOutline0.m(zIsVietnameseLocale ? "Đã tìm ra lỗi · Chờ phát hành (" : "Fix diagnosed · Release pending (", str, ")");
        } else if (iCoerceIn == 2) {
            strConcat = (zIsVietnameseLocale ? "Đang đóng gói bản sửa · " : "Packaging safe fix · ").concat(str);
        } else if (iCoerceIn == 1) {
            strConcat = (zIsVietnameseLocale ? "Đang phân tích chẩn đoán · " : "Analyzing diagnostics · ").concat(str);
        } else {
            strConcat = (zIsVietnameseLocale ? "Đã tiếp nhận hỗ trợ · " : "Support received · ").concat(str);
        }
        String str9 = strConcat;
        ListBuilder listBuilderCreateListBuilder = UnsignedKt.createListBuilder();
        if (!StringsKt.isBlank(str7)) {
            listBuilderCreateListBuilder.add(str7);
        }
        if (num != null && num.intValue() > 1) {
            StringBuilder sb = zIsVietnameseLocale ? new StringBuilder("Hàng đợi #") : new StringBuilder("Queue #");
            sb.append(num);
            listBuilderCreateListBuilder.add(sb.toString());
        }
        if (!StringsKt.isBlank(str2)) {
            listBuilderCreateListBuilder.add(str2);
        }
        String strTake = StringsKt.take(160, CollectionsKt.joinToString$default(UnsignedKt.build(listBuilderCreateListBuilder), " · ", null, null, null, 62));
        if (zContains2) {
            strM = zIsVietnameseLocale ? "Chạm ngay để cập nhật 1 chạm — ROM và đơn vẫn giữ nguyên 100%." : "Tap to apply 1-tap update — ROM and order stay 100% intact.";
        } else if (i3 > 1) {
            if (zIsVietnameseLocale) {
                str4 = "Đang xử lý đồng bộ nhóm ";
                str5 = " máy · Bạn thoát app thoải mái.";
            } else {
                str4 = "Coordinated group fix (";
                str5 = " devices) — feel free to use other apps.";
            }
            strM = ObjectListKt$$ExternalSyntheticOutline0.m(str4, i3, str5);
        } else {
            strM = zIsVietnameseLocale ? "Bảo toàn 100% ROM & đơn · Bạn cứ dùng Zalo bình thường, xong sẽ báo chuông." : "100% ROM & order preserved — we'll chime as soon as it's ready.";
        }
        String str10 = strM;
        if (zContains2) {
            strM2 = zIsVietnameseLocale ? "Sẵn sàng" : "Ready";
        } else if (zContains) {
            strM2 = zIsVietnameseLocale ? "Xong" : "Done";
        } else if (num == null || num.intValue() <= 1) {
            strM2 = ObjectListKt$$ExternalSyntheticOutline0.m("B", iCoerceIn + 1, "/4");
        } else {
            strM2 = "#" + num;
        }
        String strTake2 = StringsKt.take(7, strM2);
        if (zContains2) {
            str6 = zIsVietnameseLocale ? "SẴN SÀNG" : "READY";
        } else if (zContains) {
            str6 = zIsVietnameseLocale ? "XONG" : "DONE";
        } else {
            str6 = (iCoerceIn + 1) + "/4";
        }
        String str11 = str6;
        boolean z = i4 >= 36;
        LiveNotificationSpec liveNotificationSpec = new LiveNotificationSpec(z ? LiveNotificationMode.PROMOTED_PROGRESS_STYLE : LiveNotificationMode.DECORATED_CUSTOM_VIEW, str9, StringsKt.isBlank(strTake) ? str10 : strTake, str10, str11, strTake2, i5, false, !zContains, z && !zContains, !z, UnsignedKt.listOf((Object[]) new LiveProgressSegment[]{new LiveProgressSegment(25, -15304705), new LiveProgressSegment(25, -7643914), new LiveProgressSegment(25, -680437), new LiveProgressSegment(25, -15681151)}));
        PendingIntent activity = PendingIntent.getActivity(this, 420, new Intent(this, (Class<?>) MainActivity.class).addFlags(603979776), 201326592);
        activity.getClass();
        return LiveNotificationBuilder.buildAndroidNotification(this, "debug-progress-ue", liveNotificationSpec, activity, ((debugSessionView == null || !debugSessionView.getFixReady()) && (debugSessionView == null || !debugSessionView.getTerminal())) ? R.drawable.stat_notify_sync : R.drawable.stat_sys_download_done, EmptyList.INSTANCE);
    }

    public final void handleForegroundTimeout$app() {
        dataSyncTimedOut.set(true);
        this.stopped = true;
        this.sessionGen.incrementAndGet();
        running.set(false);
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        try {
            stopForeground(1);
        } catch (Throwable th2) {
            ResultKt.createFailure(th2);
        }
        stopSelf();
    }

    public final void notifyAlert(String str, String str2) {
        Notification.Builder style = new Notification.Builder(this, "debug-ready-ue").setSmallIcon(R.drawable.stat_sys_download_done).setContentTitle(str).setContentText(str2).setStyle(new Notification.BigTextStyle().bigText(str2));
        PendingIntent activity = PendingIntent.getActivity(this, 420, new Intent(this, (Class<?>) MainActivity.class).addFlags(603979776), 201326592);
        activity.getClass();
        Notification notificationBuild = style.setContentIntent(activity).setAutoCancel(true).build();
        notificationBuild.getClass();
        try {
            ((NotificationManager) getSystemService(NotificationManager.class)).notify(421, notificationBuild);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        boolean isVi = java.util.Locale.getDefault().getLanguage().equals("vi");
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(new NotificationChannel("debug-progress-ue", isVi ? "Tiến độ tự động sửa lỗi" : "Auto-fix progress", 2));
        notificationManager.createNotificationChannel(new NotificationChannel("debug-ready-ue", isVi ? "Thông báo bản sửa lỗi sẵn sàng" : "Fix ready alerts", 4));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.stopped = true;
        running.set(false);
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean isVi = java.util.Locale.getDefault().getLanguage().equals("vi");
        DebugSessionView debugSessionView = null;
        byte b = 0;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "debug_session.stop")) {
            this.stopped = true;
            this.sessionGen.incrementAndGet();
            running.set(false);
            try {
                stopForeground(1);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            stopSelf();
            return 2;
        }
        Regex regex = DebugSessionHandle.HEX64;
        DebugSessionHandle debugSessionHandleLoad = PayloadDelivery.load(this);
        if (debugSessionHandleLoad == null || dataSyncTimedOut.get()) {
            try {
                startForeground(420, buildProgressNotification("", isVi ? "Đang hoàn tất phiên tự động sửa lỗi…" : "Finishing auto-fix session…", null), 1);
                stopForeground(1);
            } catch (Throwable th2) {
                ResultKt.createFailure(th2);
            }
            stopSelf(i2);
            return 2;
        }
        String str = isVi ? "Đang kết nối hệ thống tự động sửa lỗi…" : "Connecting to auto-fix service…";
        if (!running.compareAndSet(false, true)) {
            try {
                DebugSessionView liveView = PayloadDelivery.getLiveView();
                if (liveView != null && liveView.id.equals(debugSessionHandleLoad.id)) {
                    debugSessionView = liveView;
                }
                String str2 = debugSessionHandleLoad.code;
                if (debugSessionView != null) {
                    str = "Đang xử lý sự cố " + str2 + "…";
                }
                startForeground(420, buildProgressNotification(str2, str, debugSessionView), 1);
                return 2;
            } catch (Throwable th4) {
                ResultKt.createFailure(th4);
                return 2;
            }
        }
        this.stopped = false;
        long jIncrementAndGet = this.sessionGen.incrementAndGet();
        try {
            startForeground(420, buildProgressNotification(debugSessionHandleLoad.code, "Đang kết nối hệ thống tự động sửa lỗi…", null), 1);
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService(PowerManager.class)).newWakeLock(1, "CMTOplus:debug-session");
            wakeLockNewWakeLock.acquire(2700000L);
            this.wakeLock = wakeLockNewWakeLock;
            DebugSessionService$$ExternalSyntheticLambda0 debugSessionService$$ExternalSyntheticLambda0 = new DebugSessionService$$ExternalSyntheticLambda0(b);
            debugSessionService$$ExternalSyntheticLambda0.f$0 = this;
            debugSessionService$$ExternalSyntheticLambda0.f$1 = jIncrementAndGet;
            VarHandle.storeStoreFence();
            new Thread(debugSessionService$$ExternalSyntheticLambda0, "cmt-debug-session-stream").start();
            return 2;
        } catch (Exception unused) {
            running.set(false);
            try {
                stopForeground(1);
            } catch (Throwable th5) {
                ResultKt.createFailure(th5);
            }
            stopSelf();
            return 2;
        }
    }

    @Override // android.app.Service
    public final void onTimeout(int i) {
        handleForegroundTimeout$app();
    }

    public final void sleepInterruptible(long j, long j2) throws InterruptedException {
        if (j <= 0) {
            return;
        }
        long jNanoTime = (j * 1000000) + System.nanoTime();
        while (!this.stopped && this.sessionGen.get() == j2) {
            long jNanoTime2 = (jNanoTime - System.nanoTime()) / 1000000;
            if (jNanoTime2 <= 0) {
                return;
            } else {
                Thread.sleep(Math.min(jNanoTime2, 500L));
            }
        }
    }

    public final void onTimeout(int i, int i2) {
        handleForegroundTimeout$app();
    }
}
