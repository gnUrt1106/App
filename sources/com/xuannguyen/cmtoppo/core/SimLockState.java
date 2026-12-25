package com.xuannguyen.cmtoppo.core;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SimLockState {
    public static final /* synthetic */ SimLockState[] $VALUES;
    public static final SimLockState Locked;
    public static final SimLockState NotDetected;
    public static final SimLockState Unknown;

    static {
        SimLockState simLockState = new SimLockState("Locked", 0);
        Locked = simLockState;
        SimLockState simLockState2 = new SimLockState("NotDetected", 1);
        NotDetected = simLockState2;
        SimLockState simLockState3 = new SimLockState("Unknown", 2);
        Unknown = simLockState3;
        SimLockState[] simLockStateArr = {simLockState, simLockState2, simLockState3};
        $VALUES = simLockStateArr;
        ResultKt.enumEntries(simLockStateArr);
    }

    public static SimLockState valueOf(String str) {
        return (SimLockState) Enum.valueOf(SimLockState.class, str);
    }

    public static SimLockState[] values() {
        return (SimLockState[]) $VALUES.clone();
    }
}
