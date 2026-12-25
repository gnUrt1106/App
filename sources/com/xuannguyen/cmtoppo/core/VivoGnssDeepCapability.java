package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoGnssDeepCapability {
    public static final /* synthetic */ VivoGnssDeepCapability[] $VALUES;
    public static final VivoGnssDeepCapability BUNDLED_IN_RF_UPGRADE;
    public static final VivoGnssDeepCapability NONE;
    public static final VivoGnssDeepCapability STANDALONE_GNSS_V2;

    static {
        VivoGnssDeepCapability vivoGnssDeepCapability = new VivoGnssDeepCapability("NONE", 0);
        NONE = vivoGnssDeepCapability;
        VivoGnssDeepCapability vivoGnssDeepCapability2 = new VivoGnssDeepCapability("STANDALONE_GNSS_V2", 1);
        STANDALONE_GNSS_V2 = vivoGnssDeepCapability2;
        VivoGnssDeepCapability vivoGnssDeepCapability3 = new VivoGnssDeepCapability("BUNDLED_IN_RF_UPGRADE", 2);
        BUNDLED_IN_RF_UPGRADE = vivoGnssDeepCapability3;
        VivoGnssDeepCapability[] vivoGnssDeepCapabilityArr = {vivoGnssDeepCapability, vivoGnssDeepCapability2, vivoGnssDeepCapability3};
        $VALUES = vivoGnssDeepCapabilityArr;
        ResultKt.enumEntries(vivoGnssDeepCapabilityArr);
    }

    public static VivoGnssDeepCapability valueOf(String str) {
        return (VivoGnssDeepCapability) Enum.valueOf(VivoGnssDeepCapability.class, str);
    }

    public static VivoGnssDeepCapability[] values() {
        return (VivoGnssDeepCapability[]) $VALUES.clone();
    }
}
