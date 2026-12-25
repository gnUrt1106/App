package com.xuannguyen.cmtoppo.service;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UpdateStage {
    public static final /* synthetic */ UpdateStage[] $VALUES;
    public static final UpdateStage Cancelling;
    public static final UpdateStage Downloading;
    public static final UpdateStage Installing;
    public static final UpdateStage Paused;
    public static final UpdateStage Ready;
    public static final UpdateStage Verifying;

    static {
        UpdateStage updateStage = new UpdateStage("Downloading", 0);
        Downloading = updateStage;
        UpdateStage updateStage2 = new UpdateStage("Paused", 1);
        Paused = updateStage2;
        UpdateStage updateStage3 = new UpdateStage("Verifying", 2);
        Verifying = updateStage3;
        UpdateStage updateStage4 = new UpdateStage("Ready", 3);
        Ready = updateStage4;
        UpdateStage updateStage5 = new UpdateStage("Installing", 4);
        Installing = updateStage5;
        UpdateStage updateStage6 = new UpdateStage("Cancelling", 5);
        Cancelling = updateStage6;
        UpdateStage[] updateStageArr = {updateStage, updateStage2, updateStage3, updateStage4, updateStage5, updateStage6};
        $VALUES = updateStageArr;
        ResultKt.enumEntries(updateStageArr);
    }

    public static UpdateStage valueOf(String str) {
        return (UpdateStage) Enum.valueOf(UpdateStage.class, str);
    }

    public static UpdateStage[] values() {
        return (UpdateStage[]) $VALUES.clone();
    }
}
