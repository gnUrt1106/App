package com.xuannguyen.cmtoppo.service;

import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkWaitOutcome {
    public static final /* synthetic */ NetworkWaitOutcome[] $VALUES;
    public static final NetworkWaitOutcome ONLINE_NO_WAIT;
    public static final NetworkWaitOutcome RECOVERED;
    public static final NetworkWaitOutcome TIMED_OUT;

    static {
        NetworkWaitOutcome networkWaitOutcome = new NetworkWaitOutcome("ONLINE_NO_WAIT", 0);
        ONLINE_NO_WAIT = networkWaitOutcome;
        NetworkWaitOutcome networkWaitOutcome2 = new NetworkWaitOutcome("RECOVERED", 1);
        RECOVERED = networkWaitOutcome2;
        NetworkWaitOutcome networkWaitOutcome3 = new NetworkWaitOutcome("TIMED_OUT", 2);
        TIMED_OUT = networkWaitOutcome3;
        NetworkWaitOutcome[] networkWaitOutcomeArr = {networkWaitOutcome, networkWaitOutcome2, networkWaitOutcome3};
        $VALUES = networkWaitOutcomeArr;
        ResultKt.enumEntries(networkWaitOutcomeArr);
    }

    public static NetworkWaitOutcome valueOf(String str) {
        return (NetworkWaitOutcome) Enum.valueOf(NetworkWaitOutcome.class, str);
    }

    public static NetworkWaitOutcome[] values() {
        return (NetworkWaitOutcome[]) $VALUES.clone();
    }
}
