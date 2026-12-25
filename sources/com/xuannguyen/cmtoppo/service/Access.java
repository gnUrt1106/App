package com.xuannguyen.cmtoppo.service;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class Access {
    public static final /* synthetic */ Access[] $VALUES;
    public static final Access Active;
    public static final Access Completed;
    public static final Access Expired;
    public static final Access None;
    public static final Access Pending;
    public static final Access Revoked;

    static {
        Access access = new Access("None", 0);
        None = access;
        Access access2 = new Access("Pending", 1);
        Pending = access2;
        Access access3 = new Access("Active", 2);
        Active = access3;
        Access access4 = new Access("Expired", 3);
        Expired = access4;
        Access access5 = new Access("Revoked", 4);
        Revoked = access5;
        Access access6 = new Access("Completed", 5);
        Completed = access6;
        Access[] accessArr = {access, access2, access3, access4, access5, access6};
        $VALUES = accessArr;
        ResultKt.enumEntries(accessArr);
    }

    public static Access valueOf(String str) {
        return (Access) Enum.valueOf(Access.class, str);
    }

    public static Access[] values() {
        return (Access[]) $VALUES.clone();
    }
}
