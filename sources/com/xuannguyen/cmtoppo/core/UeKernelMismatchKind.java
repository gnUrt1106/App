package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeKernelMismatchKind {
    public static final /* synthetic */ UeKernelMismatchKind[] $VALUES;
    public static final UeKernelMismatchKind NEWER_AWAITING_SERVER;
    public static final UeKernelMismatchKind OLDER_NEEDS_OTA;

    static {
        UeKernelMismatchKind ueKernelMismatchKind = new UeKernelMismatchKind("OLDER_NEEDS_OTA", 0);
        OLDER_NEEDS_OTA = ueKernelMismatchKind;
        UeKernelMismatchKind ueKernelMismatchKind2 = new UeKernelMismatchKind("NEWER_AWAITING_SERVER", 1);
        NEWER_AWAITING_SERVER = ueKernelMismatchKind2;
        UeKernelMismatchKind[] ueKernelMismatchKindArr = {ueKernelMismatchKind, ueKernelMismatchKind2};
        $VALUES = ueKernelMismatchKindArr;
        ResultKt.enumEntries(ueKernelMismatchKindArr);
    }

    public static UeKernelMismatchKind valueOf(String str) {
        return (UeKernelMismatchKind) Enum.valueOf(UeKernelMismatchKind.class, str);
    }

    public static UeKernelMismatchKind[] values() {
        return (UeKernelMismatchKind[]) $VALUES.clone();
    }
}
