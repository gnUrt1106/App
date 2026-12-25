package com.xuannguyen.cmtoppo;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ErrorSource {
    public static final /* synthetic */ ErrorSource[] $VALUES;
    public static final ErrorSource Connection;
    public static final ErrorSource Download;
    public static final ErrorSource External;
    public static final ErrorSource Operation;
    public static final ErrorSource Payment;
    public static final ErrorSource Permission;
    public static final ErrorSource Update;
    public static final ErrorSource Worker;

    static {
        ErrorSource errorSource = new ErrorSource("Operation", 0);
        Operation = errorSource;
        ErrorSource errorSource2 = new ErrorSource("Download", 1);
        Download = errorSource2;
        ErrorSource errorSource3 = new ErrorSource("Worker", 2);
        Worker = errorSource3;
        ErrorSource errorSource4 = new ErrorSource("Connection", 3);
        Connection = errorSource4;
        ErrorSource errorSource5 = new ErrorSource("Permission", 4);
        Permission = errorSource5;
        ErrorSource errorSource6 = new ErrorSource("Payment", 5);
        Payment = errorSource6;
        ErrorSource errorSource7 = new ErrorSource("External", 6);
        External = errorSource7;
        ErrorSource errorSource8 = new ErrorSource("Update", 7);
        Update = errorSource8;
        ErrorSource[] errorSourceArr = {errorSource, errorSource2, errorSource3, errorSource4, errorSource5, errorSource6, errorSource7, errorSource8};
        $VALUES = errorSourceArr;
        ResultKt.enumEntries(errorSourceArr);
    }

    public static ErrorSource valueOf(String str) {
        return (ErrorSource) Enum.valueOf(ErrorSource.class, str);
    }

    public static ErrorSource[] values() {
        return (ErrorSource[]) $VALUES.clone();
    }
}
