package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;
import kotlin.collections.ArraysKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class EngineResume {
    public static final /* synthetic */ EngineResume[] $VALUES;
    public static final EngineResume CANCELLED;
    public static final EngineResume CHECK_WORKER;
    public static final EngineResume CONTINUE;
    public static final EngineResume NONE;
    public static final EngineResume RUNNING;
    public static final EngineResume SOURCE_REBOOTED;
    public static final EngineResume STOP;
    public static final EngineResume TARGET_UNCOMMITTED;

    static {
        EngineResume engineResume = new EngineResume("NONE", 0);
        NONE = engineResume;
        EngineResume engineResume2 = new EngineResume("CANCELLED", 1);
        CANCELLED = engineResume2;
        EngineResume engineResume3 = new EngineResume("RUNNING", 2);
        RUNNING = engineResume3;
        EngineResume engineResume4 = new EngineResume("CHECK_WORKER", 3);
        CHECK_WORKER = engineResume4;
        EngineResume engineResume5 = new EngineResume("CONTINUE", 4);
        CONTINUE = engineResume5;
        EngineResume engineResume6 = new EngineResume("STOP", 5);
        STOP = engineResume6;
        EngineResume engineResume7 = new EngineResume("SOURCE_REBOOTED", 6);
        SOURCE_REBOOTED = engineResume7;
        EngineResume engineResume8 = new EngineResume("TARGET_UNCOMMITTED", 7);
        TARGET_UNCOMMITTED = engineResume8;
        EngineResume[] engineResumeArr = {engineResume, engineResume2, engineResume3, engineResume4, engineResume5, engineResume6, engineResume7, engineResume8};
        $VALUES = engineResumeArr;
        ResultKt.enumEntries(engineResumeArr);
    }

    public static EngineResume valueOf(String str) {
        return (EngineResume) Enum.valueOf(EngineResume.class, str);
    }

    public static EngineResume[] values() {
        return (EngineResume[]) $VALUES.clone();
    }

    public final boolean getSupportOnly() {
        return ArraysKt.toSet(new EngineResume[]{STOP, SOURCE_REBOOTED, TARGET_UNCOMMITTED}).contains(this);
    }
}
