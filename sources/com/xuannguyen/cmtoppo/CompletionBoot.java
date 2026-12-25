package com.xuannguyen.cmtoppo;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class CompletionBoot {
    public static final /* synthetic */ CompletionBoot[] $VALUES;
    public static final CompletionBoot AwaitingReboot;
    public static final CompletionBoot BootedTarget;
    public static final CompletionBoot NeedsSupport;
    public static final CompletionBoot StartingTarget;

    static {
        CompletionBoot completionBoot = new CompletionBoot("AwaitingReboot", 0);
        AwaitingReboot = completionBoot;
        CompletionBoot completionBoot2 = new CompletionBoot("StartingTarget", 1);
        StartingTarget = completionBoot2;
        CompletionBoot completionBoot3 = new CompletionBoot("BootedTarget", 2);
        BootedTarget = completionBoot3;
        CompletionBoot completionBoot4 = new CompletionBoot("NeedsSupport", 3);
        NeedsSupport = completionBoot4;
        CompletionBoot[] completionBootArr = {completionBoot, completionBoot2, completionBoot3, completionBoot4};
        $VALUES = completionBootArr;
        ResultKt.enumEntries(completionBootArr);
    }

    public static CompletionBoot valueOf(String str) {
        return (CompletionBoot) Enum.valueOf(CompletionBoot.class, str);
    }

    public static CompletionBoot[] values() {
        return (CompletionBoot[]) $VALUES.clone();
    }
}
