package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CleanRecovery {
    public static final /* synthetic */ CleanRecovery[] $VALUES;
    public static final CleanRecovery ENGINE_CANCELLED;
    public static final CleanRecovery NONE;
    public static final CleanRecovery PRE_WRITE_INTERRUPTED;
    public static final CleanRecovery SM31_CLEAN_ROLLBACK;
    public static final CleanRecovery VIVO_IN_PLACE_REBOOT;
    public static final CleanRecovery VIVO_UE_OVERHEAT_ABORT;
    public static final CleanRecovery VIVO_UE_PRE_KSUCCESS_REBOOT;

    static {
        CleanRecovery cleanRecovery = new CleanRecovery("NONE", 0);
        NONE = cleanRecovery;
        CleanRecovery cleanRecovery2 = new CleanRecovery("ENGINE_CANCELLED", 1);
        ENGINE_CANCELLED = cleanRecovery2;
        CleanRecovery cleanRecovery3 = new CleanRecovery("PRE_WRITE_INTERRUPTED", 2);
        PRE_WRITE_INTERRUPTED = cleanRecovery3;
        CleanRecovery cleanRecovery4 = new CleanRecovery("SM31_CLEAN_ROLLBACK", 3);
        SM31_CLEAN_ROLLBACK = cleanRecovery4;
        CleanRecovery cleanRecovery5 = new CleanRecovery("VIVO_UE_OVERHEAT_ABORT", 4);
        VIVO_UE_OVERHEAT_ABORT = cleanRecovery5;
        CleanRecovery cleanRecovery6 = new CleanRecovery("VIVO_UE_PRE_KSUCCESS_REBOOT", 5);
        VIVO_UE_PRE_KSUCCESS_REBOOT = cleanRecovery6;
        CleanRecovery cleanRecovery7 = new CleanRecovery("VIVO_IN_PLACE_REBOOT", 6);
        VIVO_IN_PLACE_REBOOT = cleanRecovery7;
        CleanRecovery[] cleanRecoveryArr = {cleanRecovery, cleanRecovery2, cleanRecovery3, cleanRecovery4, cleanRecovery5, cleanRecovery6, cleanRecovery7};
        $VALUES = cleanRecoveryArr;
        ResultKt.enumEntries(cleanRecoveryArr);
    }

    public static CleanRecovery valueOf(String str) {
        return (CleanRecovery) Enum.valueOf(CleanRecovery.class, str);
    }

    public static CleanRecovery[] values() {
        return (CleanRecovery[]) $VALUES.clone();
    }

    public final boolean isActive() {
        return this != NONE;
    }

    public final boolean isRetryableAbortOrReboot() {
        return (this == NONE || this == ENGINE_CANCELLED) ? false : true;
    }
}
