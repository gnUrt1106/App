package com.xuannguyen.cmtoppo;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CheckKind {
    public static final /* synthetic */ CheckKind[] $VALUES;
    public static final CheckKind Battery;
    public static final CheckKind Boot;
    public static final CheckKind Connection;
    public static final CheckKind Device;
    public static final CheckKind Kernel;
    public static final CheckKind Rom;
    public static final CheckKind Root;
    public static final CheckKind Slot;
    public static final CheckKind Snapshot;
    public static final CheckKind Storage;

    static {
        CheckKind checkKind = new CheckKind("Device", 0);
        Device = checkKind;
        CheckKind checkKind2 = new CheckKind("Kernel", 1);
        Kernel = checkKind2;
        CheckKind checkKind3 = new CheckKind("Boot", 2);
        Boot = checkKind3;
        CheckKind checkKind4 = new CheckKind("Battery", 3);
        Battery = checkKind4;
        CheckKind checkKind5 = new CheckKind("Storage", 4);
        Storage = checkKind5;
        CheckKind checkKind6 = new CheckKind("Slot", 5);
        Slot = checkKind6;
        CheckKind checkKind7 = new CheckKind("Rom", 6);
        Rom = checkKind7;
        CheckKind checkKind8 = new CheckKind("Connection", 7);
        Connection = checkKind8;
        CheckKind checkKind9 = new CheckKind("Root", 8);
        Root = checkKind9;
        CheckKind checkKind10 = new CheckKind("Snapshot", 9);
        Snapshot = checkKind10;
        CheckKind[] checkKindArr = {checkKind, checkKind2, checkKind3, checkKind4, checkKind5, checkKind6, checkKind7, checkKind8, checkKind9, checkKind10};
        $VALUES = checkKindArr;
        ResultKt.enumEntries(checkKindArr);
    }

    public static CheckKind valueOf(String str) {
        return (CheckKind) Enum.valueOf(CheckKind.class, str);
    }

    public static CheckKind[] values() {
        return (CheckKind[]) $VALUES.clone();
    }
}
