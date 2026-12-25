package com.xuannguyen.cmtoppo.ui;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class InstallStage {
    public static final /* synthetic */ InstallStage[] $VALUES;
    public static final InstallStage Confirm;
    public static final InstallStage DryRun;
    public static final InstallStage Prepare;
    public static final InstallStage PreservationReview;
    public static final InstallStage Resume;
    public static final InstallStage Running;

    static {
        InstallStage installStage = new InstallStage("Prepare", 0);
        Prepare = installStage;
        InstallStage installStage2 = new InstallStage("Confirm", 1);
        Confirm = installStage2;
        InstallStage installStage3 = new InstallStage("Running", 2);
        Running = installStage3;
        InstallStage installStage4 = new InstallStage("Resume", 3);
        Resume = installStage4;
        InstallStage installStage5 = new InstallStage("DryRun", 4);
        DryRun = installStage5;
        InstallStage installStage6 = new InstallStage("PreservationReview", 5);
        PreservationReview = installStage6;
        InstallStage[] installStageArr = {installStage, installStage2, installStage3, installStage4, installStage5, installStage6};
        $VALUES = installStageArr;
        ResultKt.enumEntries(installStageArr);
    }

    public static InstallStage valueOf(String str) {
        return (InstallStage) Enum.valueOf(InstallStage.class, str);
    }

    public static InstallStage[] values() {
        return (InstallStage[]) $VALUES.clone();
    }
}
