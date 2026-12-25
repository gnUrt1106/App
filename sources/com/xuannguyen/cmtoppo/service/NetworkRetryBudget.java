package com.xuannguyen.cmtoppo.service;

import com.xuannguyen.cmtoppo.ui.Cta$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkRetryBudget {
    public final Function0 clockMs;
    public final char maxTotalWaitMs;
    public final byte maxWaits;
    public final long startedAtMs;
    public int waitsUsed;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [char, int] */
    public NetworkRetryBudget(long j, int i) {
        Cta$$ExternalSyntheticLambda0 cta$$ExternalSyntheticLambda0 = new Cta$$ExternalSyntheticLambda0((byte) 12);
        this.maxWaits = i;
        this.maxTotalWaitMs = (int) j;
        this.clockMs = cta$$ExternalSyntheticLambda0;
        this.startedAtMs = ((Number) cta$$ExternalSyntheticLambda0.invoke()).longValue();
    }

    public final boolean canWait() {
        return this.waitsUsed < this.maxWaits && remainingMs() > 0;
    }

    public final long remainingMs() {
        long j = this.maxTotalWaitMs;
        long jLongValue = ((Number) this.clockMs.invoke()).longValue() - this.startedAtMs;
        if (jLongValue < 0) {
            jLongValue = 0;
        }
        long j2 = j - jLongValue;
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }
}
