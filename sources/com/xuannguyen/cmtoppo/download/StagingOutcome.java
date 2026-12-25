package com.xuannguyen.cmtoppo.download;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class StagingOutcome {
    public static final /* synthetic */ StagingOutcome[] $VALUES;
    public static final StagingOutcome COMPLETED;
    public static final StagingOutcome FAILED;
    public static final StagingOutcome RESCHEDULE_TRANSIENT;
    public static final StagingOutcome STOPPED;

    static {
        StagingOutcome stagingOutcome = new StagingOutcome("COMPLETED", 0);
        COMPLETED = stagingOutcome;
        StagingOutcome stagingOutcome2 = new StagingOutcome("RESCHEDULE_TRANSIENT", 1);
        RESCHEDULE_TRANSIENT = stagingOutcome2;
        StagingOutcome stagingOutcome3 = new StagingOutcome("STOPPED", 2);
        STOPPED = stagingOutcome3;
        StagingOutcome stagingOutcome4 = new StagingOutcome("FAILED", 3);
        FAILED = stagingOutcome4;
        StagingOutcome[] stagingOutcomeArr = {stagingOutcome, stagingOutcome2, stagingOutcome3, stagingOutcome4};
        $VALUES = stagingOutcomeArr;
        ResultKt.enumEntries(stagingOutcomeArr);
    }

    public static StagingOutcome valueOf(String str) {
        return (StagingOutcome) Enum.valueOf(StagingOutcome.class, str);
    }

    public static StagingOutcome[] values() {
        return (StagingOutcome[]) $VALUES.clone();
    }
}
