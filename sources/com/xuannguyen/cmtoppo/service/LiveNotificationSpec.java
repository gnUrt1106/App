package com.xuannguyen.cmtoppo.service;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LiveNotificationSpec {
    public final String badgeText;
    public final String companionCopy;
    public final boolean indeterminate;
    public final LiveNotificationMode mode;
    public final boolean ongoing;
    public final int progressPoints;
    public final boolean requestPromotedOngoing;
    public final List segments;
    public final String shortCriticalText;
    public final String subtitle;
    public final String title;
    public final boolean usesRemoteViews;

    public LiveNotificationSpec(LiveNotificationMode liveNotificationMode, String str, String str2, String str3, String str4, String str5, int i, boolean z, boolean z2, boolean z3, boolean z4, List list) {
        this.mode = liveNotificationMode;
        this.title = str;
        this.subtitle = str2;
        this.companionCopy = str3;
        this.badgeText = str4;
        this.shortCriticalText = str5;
        this.progressPoints = i;
        this.indeterminate = z;
        this.ongoing = z2;
        this.requestPromotedOngoing = z3;
        this.usesRemoteViews = z4;
        this.segments = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveNotificationSpec)) {
            return false;
        }
        LiveNotificationSpec liveNotificationSpec = (LiveNotificationSpec) obj;
        return this.mode == liveNotificationSpec.mode && this.title.equals(liveNotificationSpec.title) && this.subtitle.equals(liveNotificationSpec.subtitle) && this.companionCopy.equals(liveNotificationSpec.companionCopy) && this.badgeText.equals(liveNotificationSpec.badgeText) && this.shortCriticalText.equals(liveNotificationSpec.shortCriticalText) && this.progressPoints == liveNotificationSpec.progressPoints && this.indeterminate == liveNotificationSpec.indeterminate && this.ongoing == liveNotificationSpec.ongoing && this.requestPromotedOngoing == liveNotificationSpec.requestPromotedOngoing && this.usesRemoteViews == liveNotificationSpec.usesRemoteViews && this.segments.equals(liveNotificationSpec.segments);
    }

    public final int hashCode() {
        return this.segments.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(100, ObjectListKt$$ExternalSyntheticOutline0.m(this.progressPoints, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.mode.hashCode() * 31, 31, this.title), 31, this.subtitle), 31, this.companionCopy), 31, this.badgeText), 31, this.shortCriticalText), 31), 31), 31, this.indeterminate), 31, this.ongoing), 31, this.requestPromotedOngoing), 31, this.usesRemoteViews);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LiveNotificationSpec(mode=");
        sb.append(this.mode);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.subtitle, ", companionCopy=", this.companionCopy, ", badgeText=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.badgeText, ", shortCriticalText=", this.shortCriticalText, ", progressPoints=");
        sb.append(this.progressPoints);
        sb.append(", maxPoints=100, indeterminate=");
        sb.append(this.indeterminate);
        sb.append(", ongoing=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.ongoing, ", requestPromotedOngoing=", this.requestPromotedOngoing, ", usesRemoteViews=");
        sb.append(this.usesRemoteViews);
        sb.append(", segments=");
        sb.append(this.segments);
        sb.append(")");
        return sb.toString();
    }
}
