package com.xuannguyen.cmtoppo.ui;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class Status {
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status Fail;
    public static final Status Ok;
    public static final Status Pending;
    public static final Status Running;

    static {
        Status status = new Status("Ok", 0);
        Ok = status;
        Status status2 = new Status("Fail", 1);
        Fail = status2;
        Status status3 = new Status("Pending", 2);
        Pending = status3;
        Status status4 = new Status("Running", 3);
        Running = status4;
        Status[] statusArr = {status, status2, status3, status4};
        $VALUES = statusArr;
        ResultKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }
}
