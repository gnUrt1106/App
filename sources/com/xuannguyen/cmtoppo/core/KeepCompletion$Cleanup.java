package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class KeepCompletion$Cleanup {
    public static final /* synthetic */ KeepCompletion$Cleanup[] $VALUES;
    public static final KeepCompletion$Cleanup Done;
    public static final KeepCompletion$Cleanup Failed;
    public static final KeepCompletion$Cleanup Unconfirmed;

    static {
        KeepCompletion$Cleanup keepCompletion$Cleanup = new KeepCompletion$Cleanup("Done", 0);
        Done = keepCompletion$Cleanup;
        KeepCompletion$Cleanup keepCompletion$Cleanup2 = new KeepCompletion$Cleanup("Unconfirmed", 1);
        Unconfirmed = keepCompletion$Cleanup2;
        KeepCompletion$Cleanup keepCompletion$Cleanup3 = new KeepCompletion$Cleanup("Failed", 2);
        Failed = keepCompletion$Cleanup3;
        KeepCompletion$Cleanup[] keepCompletion$CleanupArr = {keepCompletion$Cleanup, keepCompletion$Cleanup2, keepCompletion$Cleanup3};
        $VALUES = keepCompletion$CleanupArr;
        ResultKt.enumEntries(keepCompletion$CleanupArr);
    }

    public static KeepCompletion$Cleanup valueOf(String str) {
        return (KeepCompletion$Cleanup) Enum.valueOf(KeepCompletion$Cleanup.class, str);
    }

    public static KeepCompletion$Cleanup[] values() {
        return (KeepCompletion$Cleanup[]) $VALUES.clone();
    }
}
