package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.enums.EnumEntriesList;
import okhttp3.internal.Util$$ExternalSyntheticLambda2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerObservation {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ WorkerObservation[] $VALUES;
    public static final SimUpgrade Companion;
    public static final WorkerObservation IDLE;
    public static final WorkerObservation NOT_STARTED;
    public static final WorkerObservation RUNNING_OTHER_JOB;
    public static final WorkerObservation RUNNING_THIS_JOB;
    public static final WorkerObservation UNKNOWN;

    static {
        WorkerObservation workerObservation = new WorkerObservation("IDLE", 0);
        IDLE = workerObservation;
        WorkerObservation workerObservation2 = new WorkerObservation("RUNNING_THIS_JOB", 1);
        RUNNING_THIS_JOB = workerObservation2;
        WorkerObservation workerObservation3 = new WorkerObservation("RUNNING_OTHER_JOB", 2);
        RUNNING_OTHER_JOB = workerObservation3;
        WorkerObservation workerObservation4 = new WorkerObservation("UNKNOWN", 3);
        UNKNOWN = workerObservation4;
        WorkerObservation workerObservation5 = new WorkerObservation("NOT_STARTED", 4);
        NOT_STARTED = workerObservation5;
        WorkerObservation[] workerObservationArr = {workerObservation, workerObservation2, workerObservation3, workerObservation4, workerObservation5};
        $VALUES = workerObservationArr;
        $ENTRIES = ResultKt.enumEntries(workerObservationArr);
        Companion = new SimUpgrade();
    }

    public static WorkerObservation valueOf(String str) {
        return (WorkerObservation) Enum.valueOf(WorkerObservation.class, str);
    }

    public static WorkerObservation[] values() {
        return (WorkerObservation[]) $VALUES.clone();
    }

    public final boolean getAllowsPreparation() {
        return this == IDLE || this == NOT_STARTED;
    }

    public final boolean getNeedsCheck() {
        return this == UNKNOWN || this == RUNNING_OTHER_JOB;
    }

    public final void requireIdle() {
        if (this == IDLE) {
            return;
        }
        Util$$ExternalSyntheticLambda2.m((Object) ObjectListKt$$ExternalSyntheticOutline0.m("CMT_WORKER_", name(), ": kiểm tra trạng thái phiên trước khi tiếp tục"));
    }
}
