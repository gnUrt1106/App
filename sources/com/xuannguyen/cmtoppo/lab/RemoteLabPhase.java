package com.xuannguyen.cmtoppo.lab;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteLabPhase {
    public static final /* synthetic */ RemoteLabPhase[] $VALUES;
    public static final RemoteLabPhase Connected;
    public static final RemoteLabPhase Connecting;
    public static final RemoteLabPhase Error;
    public static final RemoteLabPhase Idle;

    static {
        RemoteLabPhase remoteLabPhase = new RemoteLabPhase("Idle", 0);
        Idle = remoteLabPhase;
        RemoteLabPhase remoteLabPhase2 = new RemoteLabPhase("Connecting", 1);
        Connecting = remoteLabPhase2;
        RemoteLabPhase remoteLabPhase3 = new RemoteLabPhase("Connected", 2);
        Connected = remoteLabPhase3;
        RemoteLabPhase remoteLabPhase4 = new RemoteLabPhase("Error", 3);
        Error = remoteLabPhase4;
        RemoteLabPhase[] remoteLabPhaseArr = {remoteLabPhase, remoteLabPhase2, remoteLabPhase3, remoteLabPhase4};
        $VALUES = remoteLabPhaseArr;
        ResultKt.enumEntries(remoteLabPhaseArr);
    }

    public static RemoteLabPhase valueOf(String str) {
        return (RemoteLabPhase) Enum.valueOf(RemoteLabPhase.class, str);
    }

    public static RemoteLabPhase[] values() {
        return (RemoteLabPhase[]) $VALUES.clone();
    }
}
