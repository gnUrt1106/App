package com.xuannguyen.cmtoppo;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ErrorKind {
    public static final /* synthetic */ ErrorKind[] $VALUES;
    public static final ErrorKind Battery;
    public static final ErrorKind Cancelled;
    public static final ErrorKind Compatibility;
    public static final ErrorKind Generic;
    public static final ErrorKind ManualRestart;
    public static final ErrorKind Network;
    public static final ErrorKind RootRestart;
    public static final ErrorKind Snapshot;
    public static final ErrorKind Storage;
    public static final ErrorKind Zip;

    static {
        ErrorKind errorKind = new ErrorKind("Generic", 0);
        Generic = errorKind;
        ErrorKind errorKind2 = new ErrorKind("Battery", 1);
        Battery = errorKind2;
        ErrorKind errorKind3 = new ErrorKind("Storage", 2);
        Storage = errorKind3;
        ErrorKind errorKind4 = new ErrorKind("Cancelled", 3);
        Cancelled = errorKind4;
        ErrorKind errorKind5 = new ErrorKind("Zip", 4);
        Zip = errorKind5;
        ErrorKind errorKind6 = new ErrorKind("Snapshot", 5);
        Snapshot = errorKind6;
        ErrorKind errorKind7 = new ErrorKind("Network", 6);
        Network = errorKind7;
        ErrorKind errorKind8 = new ErrorKind("Compatibility", 7);
        Compatibility = errorKind8;
        ErrorKind errorKind9 = new ErrorKind("RootRestart", 8);
        RootRestart = errorKind9;
        ErrorKind errorKind10 = new ErrorKind("ManualRestart", 9);
        ManualRestart = errorKind10;
        ErrorKind[] errorKindArr = {errorKind, errorKind2, errorKind3, errorKind4, errorKind5, errorKind6, errorKind7, errorKind8, errorKind9, errorKind10};
        $VALUES = errorKindArr;
        ResultKt.enumEntries(errorKindArr);
    }

    public static ErrorKind valueOf(String str) {
        return (ErrorKind) Enum.valueOf(ErrorKind.class, str);
    }

    public static ErrorKind[] values() {
        return (ErrorKind[]) $VALUES.clone();
    }
}
