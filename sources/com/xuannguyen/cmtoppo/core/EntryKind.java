package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class EntryKind {
    public static final /* synthetic */ EntryKind[] $VALUES;
    public static final EntryKind DIRECTORY;
    public static final EntryKind OTHER;
    public static final EntryKind REGULAR;
    public static final EntryKind SYMLINK;

    static {
        EntryKind entryKind = new EntryKind("REGULAR", 0);
        REGULAR = entryKind;
        EntryKind entryKind2 = new EntryKind("SYMLINK", 1);
        SYMLINK = entryKind2;
        EntryKind entryKind3 = new EntryKind("DIRECTORY", 2);
        DIRECTORY = entryKind3;
        EntryKind entryKind4 = new EntryKind("OTHER", 3);
        OTHER = entryKind4;
        EntryKind[] entryKindArr = {entryKind, entryKind2, entryKind3, entryKind4};
        $VALUES = entryKindArr;
        ResultKt.enumEntries(entryKindArr);
    }

    public static EntryKind valueOf(String str) {
        return (EntryKind) Enum.valueOf(EntryKind.class, str);
    }

    public static EntryKind[] values() {
        return (EntryKind[]) $VALUES.clone();
    }
}
