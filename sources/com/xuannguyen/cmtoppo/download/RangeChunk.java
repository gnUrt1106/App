package com.xuannguyen.cmtoppo.download;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class RangeChunk {
    public final long end;
    public final int id;
    public final AtomicLong next;
    public final AtomicInteger attempts = new AtomicInteger(0);
    public final AtomicInteger lastMirrorIndex = new AtomicInteger(-1);

    public RangeChunk(int i, long j, long j2) {
        this.id = i;
        this.end = j;
        this.next = new AtomicLong(j2);
    }

    public final long getRemaining() {
        long j = (this.end + 1) - this.next.get();
        if (j < 0) {
            return 0L;
        }
        return j;
    }

    public final boolean isComplete() {
        return this.next.get() > this.end;
    }
}
