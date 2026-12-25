package com.xuannguyen.cmtoppo.ui;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfHistoryEligibility {
    public static final /* synthetic */ VivoRfHistoryEligibility[] $VALUES;
    public static final VivoRfHistoryEligibility Checking;
    public static final VivoRfHistoryEligibility Eligible;
    public static final VivoRfHistoryEligibility Error;
    public static final VivoRfHistoryEligibility Ineligible;
    public static final VivoRfHistoryEligibility Unknown;

    static {
        VivoRfHistoryEligibility vivoRfHistoryEligibility = new VivoRfHistoryEligibility("Unknown", 0);
        Unknown = vivoRfHistoryEligibility;
        VivoRfHistoryEligibility vivoRfHistoryEligibility2 = new VivoRfHistoryEligibility("Checking", 1);
        Checking = vivoRfHistoryEligibility2;
        VivoRfHistoryEligibility vivoRfHistoryEligibility3 = new VivoRfHistoryEligibility("Eligible", 2);
        Eligible = vivoRfHistoryEligibility3;
        VivoRfHistoryEligibility vivoRfHistoryEligibility4 = new VivoRfHistoryEligibility("Ineligible", 3);
        Ineligible = vivoRfHistoryEligibility4;
        VivoRfHistoryEligibility vivoRfHistoryEligibility5 = new VivoRfHistoryEligibility("Error", 4);
        Error = vivoRfHistoryEligibility5;
        VivoRfHistoryEligibility[] vivoRfHistoryEligibilityArr = {vivoRfHistoryEligibility, vivoRfHistoryEligibility2, vivoRfHistoryEligibility3, vivoRfHistoryEligibility4, vivoRfHistoryEligibility5};
        $VALUES = vivoRfHistoryEligibilityArr;
        ResultKt.enumEntries(vivoRfHistoryEligibilityArr);
    }

    public static VivoRfHistoryEligibility valueOf(String str) {
        return (VivoRfHistoryEligibility) Enum.valueOf(VivoRfHistoryEligibility.class, str);
    }

    public static VivoRfHistoryEligibility[] values() {
        return (VivoRfHistoryEligibility[]) $VALUES.clone();
    }
}
