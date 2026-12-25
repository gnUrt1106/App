package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRejectionReason {
    public static final /* synthetic */ VivoRejectionReason[] $VALUES;
    public static final VivoRejectionReason ALREADY_GLOBAL;
    public static final VivoRejectionReason BOOTLOADER_UNSUPPORTED;
    public static final VivoRejectionReason FACTORY_GLOBAL;

    static {
        VivoRejectionReason vivoRejectionReason = new VivoRejectionReason("BOOTLOADER_UNSUPPORTED", 0);
        BOOTLOADER_UNSUPPORTED = vivoRejectionReason;
        VivoRejectionReason vivoRejectionReason2 = new VivoRejectionReason("ALREADY_GLOBAL", 1);
        ALREADY_GLOBAL = vivoRejectionReason2;
        VivoRejectionReason vivoRejectionReason3 = new VivoRejectionReason("FACTORY_GLOBAL", 2);
        FACTORY_GLOBAL = vivoRejectionReason3;
        VivoRejectionReason[] vivoRejectionReasonArr = {vivoRejectionReason, vivoRejectionReason2, vivoRejectionReason3, new VivoRejectionReason("REJECTED_OEM_VARIANT", 3), new VivoRejectionReason("UNSUPPORTED_REGION_SWITCH_SOURCE", 4), new VivoRejectionReason("MODEL_MISMATCH", 5)};
        $VALUES = vivoRejectionReasonArr;
        ResultKt.enumEntries(vivoRejectionReasonArr);
    }

    public static VivoRejectionReason valueOf(String str) {
        return (VivoRejectionReason) Enum.valueOf(VivoRejectionReason.class, str);
    }

    public static VivoRejectionReason[] values() {
        return (VivoRejectionReason[]) $VALUES.clone();
    }
}
