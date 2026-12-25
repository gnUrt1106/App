package com.xuannguyen.cmtoppo.ui;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RepairCardDisplayMode {
    public static final /* synthetic */ RepairCardDisplayMode[] $VALUES;
    public static final RepairCardDisplayMode COLLAPSED_BELOW;
    public static final RepairCardDisplayMode EXPANDED_TOP;

    static {
        RepairCardDisplayMode repairCardDisplayMode = new RepairCardDisplayMode("EXPANDED_TOP", 0);
        EXPANDED_TOP = repairCardDisplayMode;
        RepairCardDisplayMode repairCardDisplayMode2 = new RepairCardDisplayMode("COLLAPSED_BELOW", 1);
        COLLAPSED_BELOW = repairCardDisplayMode2;
        RepairCardDisplayMode[] repairCardDisplayModeArr = {repairCardDisplayMode, repairCardDisplayMode2};
        $VALUES = repairCardDisplayModeArr;
        ResultKt.enumEntries(repairCardDisplayModeArr);
    }

    public static RepairCardDisplayMode valueOf(String str) {
        return (RepairCardDisplayMode) Enum.valueOf(RepairCardDisplayMode.class, str);
    }

    public static RepairCardDisplayMode[] values() {
        return (RepairCardDisplayMode[]) $VALUES.clone();
    }
}
