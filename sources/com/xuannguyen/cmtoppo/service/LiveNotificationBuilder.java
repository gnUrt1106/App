package com.xuannguyen.cmtoppo.service;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.widget.RemoteViews;
import com.devsync.app.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public abstract class LiveNotificationBuilder {
    public static Notification buildAndroidNotification(Context context, String str, LiveNotificationSpec liveNotificationSpec, PendingIntent pendingIntent, int i, List list) {
        context.getClass();
        String str2 = liveNotificationSpec.shortCriticalText;
        int i2 = liveNotificationSpec.progressPoints;
        boolean z = liveNotificationSpec.indeterminate;
        list.getClass();
        Notification.Builder color = new Notification.Builder(context, str).setSmallIcon(i).setContentTitle(liveNotificationSpec.title).setContentText(liveNotificationSpec.subtitle).setSubText(liveNotificationSpec.badgeText).setContentIntent(pendingIntent).setOnlyAlertOnce(true).setOngoing(liveNotificationSpec.ongoing).setVisibility(1).setColor(-15304705);
        color.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            color.addAction((Notification.Action) it.next());
        }
        if (liveNotificationSpec.mode != LiveNotificationMode.PROMOTED_PROGRESS_STYLE || Build.VERSION.SDK_INT < 36) {
            color.setStyle(new Notification.DecoratedCustomViewStyle()).setCustomContentView(buildAndroidNotification$buildRemoteViews(context, liveNotificationSpec, true)).setCustomBigContentView(buildAndroidNotification$buildRemoteViews(context, liveNotificationSpec, false)).setProgress(100, UnsignedKt.coerceIn(i2, 0, 100), z).getClass();
        } else {
            Notification.ProgressStyle progress = new Notification.ProgressStyle().setStyledByProgress(true).setProgressIndeterminate(z).setProgress(UnsignedKt.coerceIn(i2, 0, 100));
            progress.getClass();
            List<LiveProgressSegment> list2 = liveNotificationSpec.segments;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2));
            for (LiveProgressSegment liveProgressSegment : list2) {
                arrayList.add(new Notification.ProgressStyle.Segment(liveProgressSegment.length).setColor(liveProgressSegment.colorArgb));
            }
            if (!arrayList.isEmpty()) {
                progress.setProgressSegments(arrayList);
            }
            color.setStyle(progress);
            if (!StringsKt.isBlank(str2)) {
                color.setShortCriticalText(str2);
            }
            if (liveNotificationSpec.requestPromotedOngoing) {
                try {
                    color.setRequestPromotedOngoing(true);
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
            }
        }
        Notification notificationBuild = color.build();
        notificationBuild.getClass();
        return notificationBuild;
    }

    public static final RemoteViews buildAndroidNotification$buildRemoteViews(Context context, LiveNotificationSpec liveNotificationSpec, boolean z) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notification_live_custom);
        remoteViews.setTextViewText(R.id.notif_title, liveNotificationSpec.title);
        String str = liveNotificationSpec.badgeText;
        remoteViews.setTextViewText(R.id.notif_badge, str);
        remoteViews.setTextViewText(R.id.notif_subtitle, liveNotificationSpec.subtitle);
        String str2 = liveNotificationSpec.companionCopy;
        remoteViews.setTextViewText(R.id.notif_companion, str2);
        remoteViews.setProgressBar(R.id.notif_progress, 100, UnsignedKt.coerceIn(liveNotificationSpec.progressPoints, 0, 100), liveNotificationSpec.indeterminate);
        remoteViews.setViewVisibility(R.id.notif_badge, !StringsKt.isBlank(str) ? 0 : 8);
        remoteViews.setViewVisibility(R.id.notif_companion, (z || StringsKt.isBlank(str2)) ? 8 : 0);
        if (z) {
            remoteViews.setInt(R.id.notif_subtitle, "setMaxLines", 1);
        }
        return remoteViews;
    }

    public static boolean isVietnameseLocale(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return StringsKt__StringsJVMKt.startsWith(lowerCase, "vi", false);
    }
}
