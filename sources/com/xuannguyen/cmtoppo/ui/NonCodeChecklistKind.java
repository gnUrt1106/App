package com.xuannguyen.cmtoppo.ui;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class NonCodeChecklistKind {
    public static final /* synthetic */ NonCodeChecklistKind[] $VALUES;
    public static final NonCodeChecklistKind APP_UPDATE;
    public static final NonCodeChecklistKind BATTERY;
    public static final NonCodeChecklistKind CONNECTION;
    public static final NonCodeChecklistKind NETWORK;
    public static final NonCodeChecklistKind NONE;
    public static final NonCodeChecklistKind OTA_PENDING;
    public static final NonCodeChecklistKind ROOT_RESTART;
    public static final NonCodeChecklistKind STAGED_UPDATE;
    public static final NonCodeChecklistKind STORAGE;
    public static final NonCodeChecklistKind USERS;

    static {
        NonCodeChecklistKind nonCodeChecklistKind = new NonCodeChecklistKind("ROOT_RESTART", 0);
        ROOT_RESTART = nonCodeChecklistKind;
        NonCodeChecklistKind nonCodeChecklistKind2 = new NonCodeChecklistKind("STORAGE", 1);
        STORAGE = nonCodeChecklistKind2;
        NonCodeChecklistKind nonCodeChecklistKind3 = new NonCodeChecklistKind("BATTERY", 2);
        BATTERY = nonCodeChecklistKind3;
        NonCodeChecklistKind nonCodeChecklistKind4 = new NonCodeChecklistKind("CONNECTION", 3);
        CONNECTION = nonCodeChecklistKind4;
        NonCodeChecklistKind nonCodeChecklistKind5 = new NonCodeChecklistKind("NETWORK", 4);
        NETWORK = nonCodeChecklistKind5;
        NonCodeChecklistKind nonCodeChecklistKind6 = new NonCodeChecklistKind("USERS", 5);
        USERS = nonCodeChecklistKind6;
        NonCodeChecklistKind nonCodeChecklistKind7 = new NonCodeChecklistKind("APP_UPDATE", 6);
        APP_UPDATE = nonCodeChecklistKind7;
        NonCodeChecklistKind nonCodeChecklistKind8 = new NonCodeChecklistKind("STAGED_UPDATE", 7);
        STAGED_UPDATE = nonCodeChecklistKind8;
        NonCodeChecklistKind nonCodeChecklistKind9 = new NonCodeChecklistKind("OTA_PENDING", 8);
        OTA_PENDING = nonCodeChecklistKind9;
        NonCodeChecklistKind nonCodeChecklistKind10 = new NonCodeChecklistKind("NONE", 9);
        NONE = nonCodeChecklistKind10;
        NonCodeChecklistKind[] nonCodeChecklistKindArr = {nonCodeChecklistKind, nonCodeChecklistKind2, nonCodeChecklistKind3, nonCodeChecklistKind4, nonCodeChecklistKind5, nonCodeChecklistKind6, nonCodeChecklistKind7, nonCodeChecklistKind8, nonCodeChecklistKind9, nonCodeChecklistKind10};
        $VALUES = nonCodeChecklistKindArr;
        ResultKt.enumEntries(nonCodeChecklistKindArr);
    }

    public static NonCodeChecklistKind valueOf(String str) {
        return (NonCodeChecklistKind) Enum.valueOf(NonCodeChecklistKind.class, str);
    }

    public static NonCodeChecklistKind[] values() {
        return (NonCodeChecklistKind[]) $VALUES.clone();
    }
}
