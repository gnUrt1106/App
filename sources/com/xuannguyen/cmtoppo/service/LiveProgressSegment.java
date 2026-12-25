package com.xuannguyen.cmtoppo.service;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LiveProgressSegment {
    public final int colorArgb;
    public final byte length;

    /* JADX WARN: Multi-variable type inference failed */
    public LiveProgressSegment(int i, int i2) {
        this.length = i;
        this.colorArgb = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveProgressSegment)) {
            return false;
        }
        LiveProgressSegment liveProgressSegment = (LiveProgressSegment) obj;
        return this.length == liveProgressSegment.length && this.colorArgb == liveProgressSegment.colorArgb;
    }

    public final int hashCode() {
        return Integer.hashCode(this.colorArgb) + (Integer.hashCode(this.length) * 31);
    }

    public final String toString() {
        return "LiveProgressSegment(length=" + ((int) this.length) + ", colorArgb=" + this.colorArgb + ")";
    }
}
