package com.xuannguyen.cmtoppo.service;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LiveNotificationMode {
    public static final /* synthetic */ LiveNotificationMode[] $VALUES;
    public static final LiveNotificationMode DECORATED_CUSTOM_VIEW;
    public static final LiveNotificationMode PROMOTED_PROGRESS_STYLE;

    static {
        LiveNotificationMode liveNotificationMode = new LiveNotificationMode("PROMOTED_PROGRESS_STYLE", 0);
        PROMOTED_PROGRESS_STYLE = liveNotificationMode;
        LiveNotificationMode liveNotificationMode2 = new LiveNotificationMode("DECORATED_CUSTOM_VIEW", 1);
        DECORATED_CUSTOM_VIEW = liveNotificationMode2;
        LiveNotificationMode[] liveNotificationModeArr = {liveNotificationMode, liveNotificationMode2};
        $VALUES = liveNotificationModeArr;
        ResultKt.enumEntries(liveNotificationModeArr);
    }

    public static LiveNotificationMode valueOf(String str) {
        return (LiveNotificationMode) Enum.valueOf(LiveNotificationMode.class, str);
    }

    public static LiveNotificationMode[] values() {
        return (LiveNotificationMode[]) $VALUES.clone();
    }
}
