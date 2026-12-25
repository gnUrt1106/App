package com.xuannguyen.cmtoppo.download;

import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class MirrorSelection {
    public final int index;
    public final URL url;
    public final long waitMs;

    public MirrorSelection(int i, URL url, long j) {
        this.index = i;
        this.url = url;
        this.waitMs = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MirrorSelection)) {
            return false;
        }
        MirrorSelection mirrorSelection = (MirrorSelection) obj;
        return this.index == mirrorSelection.index && this.url.equals(mirrorSelection.url) && this.waitMs == mirrorSelection.waitMs;
    }

    public final int hashCode() {
        return Long.hashCode(this.waitMs) + ((this.url.hashCode() + (Integer.hashCode(this.index) * 31)) * 31);
    }

    public final String toString() {
        return "MirrorSelection(index=" + this.index + ", url=" + this.url + ", waitMs=" + this.waitMs + ")";
    }
}
