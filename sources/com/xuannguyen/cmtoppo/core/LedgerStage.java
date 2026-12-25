package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LedgerStage {
    public static final /* synthetic */ LedgerStage[] $VALUES;
    public static final LedgerStage ABSENT;
    public static final LedgerStage COMMITTED;
    public static final LedgerStage ENGINE_CANCELLED;
    public static final LedgerStage PRE_WRITE_IN_FLIGHT;
    public static final LedgerStage PRE_WRITE_RETRYABLE;
    public static final LedgerStage STOPPED_NEEDS_SUPPORT;
    public static final LedgerStage UNSTARTED;
    public static final LedgerStage WRITE_ACTIVE_OR_RESUMABLE;

    static {
        LedgerStage ledgerStage = new LedgerStage("ABSENT", 0);
        ABSENT = ledgerStage;
        LedgerStage ledgerStage2 = new LedgerStage("UNSTARTED", 1);
        UNSTARTED = ledgerStage2;
        LedgerStage ledgerStage3 = new LedgerStage("PRE_WRITE_IN_FLIGHT", 2);
        PRE_WRITE_IN_FLIGHT = ledgerStage3;
        LedgerStage ledgerStage4 = new LedgerStage("PRE_WRITE_RETRYABLE", 3);
        PRE_WRITE_RETRYABLE = ledgerStage4;
        LedgerStage ledgerStage5 = new LedgerStage("WRITE_ACTIVE_OR_RESUMABLE", 4);
        WRITE_ACTIVE_OR_RESUMABLE = ledgerStage5;
        LedgerStage ledgerStage6 = new LedgerStage("ENGINE_CANCELLED", 5);
        ENGINE_CANCELLED = ledgerStage6;
        LedgerStage ledgerStage7 = new LedgerStage("STOPPED_NEEDS_SUPPORT", 6);
        STOPPED_NEEDS_SUPPORT = ledgerStage7;
        LedgerStage ledgerStage8 = new LedgerStage("COMMITTED", 7);
        COMMITTED = ledgerStage8;
        LedgerStage[] ledgerStageArr = {ledgerStage, ledgerStage2, ledgerStage3, ledgerStage4, ledgerStage5, ledgerStage6, ledgerStage7, ledgerStage8};
        $VALUES = ledgerStageArr;
        ResultKt.enumEntries(ledgerStageArr);
    }

    public static LedgerStage valueOf(String str) {
        return (LedgerStage) Enum.valueOf(LedgerStage.class, str);
    }

    public static LedgerStage[] values() {
        return (LedgerStage[]) $VALUES.clone();
    }
}
