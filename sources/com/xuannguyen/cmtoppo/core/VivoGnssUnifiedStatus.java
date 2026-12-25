package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoGnssUnifiedStatus {
    public static final /* synthetic */ VivoGnssUnifiedStatus[] $VALUES;
    public static final VivoGnssUnifiedStatus NEEDS_OPTIMIZATION;
    public static final VivoGnssUnifiedStatus OPTIMIZED;
    public static final VivoGnssUnifiedStatus TIER1_ACTIVE_DEEP_AVAILABLE;

    static {
        VivoGnssUnifiedStatus vivoGnssUnifiedStatus = new VivoGnssUnifiedStatus("NEEDS_OPTIMIZATION", 0);
        NEEDS_OPTIMIZATION = vivoGnssUnifiedStatus;
        VivoGnssUnifiedStatus vivoGnssUnifiedStatus2 = new VivoGnssUnifiedStatus("TIER1_ACTIVE_DEEP_AVAILABLE", 1);
        TIER1_ACTIVE_DEEP_AVAILABLE = vivoGnssUnifiedStatus2;
        VivoGnssUnifiedStatus vivoGnssUnifiedStatus3 = new VivoGnssUnifiedStatus("OPTIMIZED", 2);
        OPTIMIZED = vivoGnssUnifiedStatus3;
        VivoGnssUnifiedStatus[] vivoGnssUnifiedStatusArr = {vivoGnssUnifiedStatus, vivoGnssUnifiedStatus2, vivoGnssUnifiedStatus3};
        $VALUES = vivoGnssUnifiedStatusArr;
        ResultKt.enumEntries(vivoGnssUnifiedStatusArr);
    }

    public static VivoGnssUnifiedStatus valueOf(String str) {
        return (VivoGnssUnifiedStatus) Enum.valueOf(VivoGnssUnifiedStatus.class, str);
    }

    public static VivoGnssUnifiedStatus[] values() {
        return (VivoGnssUnifiedStatus[]) $VALUES.clone();
    }
}
