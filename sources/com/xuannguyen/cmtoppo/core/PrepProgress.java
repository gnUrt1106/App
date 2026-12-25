package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class PrepProgress {
    public static final /* synthetic */ PrepProgress[] $VALUES;
    public static final PrepProgress CLEAN_DRAFT;
    public static final PrepProgress KEEP_LAUNCHER_INTENT_INTERRUPTED;
    public static final PrepProgress KEEP_STAGED;
    public static final PrepProgress PLAN_SEALED;

    static {
        PrepProgress prepProgress = new PrepProgress("CLEAN_DRAFT", 0);
        CLEAN_DRAFT = prepProgress;
        PrepProgress prepProgress2 = new PrepProgress("PLAN_SEALED", 1);
        PLAN_SEALED = prepProgress2;
        PrepProgress prepProgress3 = new PrepProgress("KEEP_STAGED", 2);
        KEEP_STAGED = prepProgress3;
        PrepProgress prepProgress4 = new PrepProgress("KEEP_LAUNCHER_INTENT_INTERRUPTED", 3);
        KEEP_LAUNCHER_INTENT_INTERRUPTED = prepProgress4;
        PrepProgress[] prepProgressArr = {prepProgress, prepProgress2, prepProgress3, prepProgress4};
        $VALUES = prepProgressArr;
        ResultKt.enumEntries(prepProgressArr);
    }

    public static PrepProgress valueOf(String str) {
        return (PrepProgress) Enum.valueOf(PrepProgress.class, str);
    }

    public static PrepProgress[] values() {
        return (PrepProgress[]) $VALUES.clone();
    }
}
