package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LogTailResult {
    public final long bytesRead;
    public final boolean changed;
    public final List lines;
    public final Set mappedImages;
    public final String mappedWorker;

    public LogTailResult(List list, String str, Set set, boolean z, long j) {
        this.lines = list;
        this.mappedWorker = str;
        this.mappedImages = set;
        this.changed = z;
        this.bytesRead = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogTailResult)) {
            return false;
        }
        LogTailResult logTailResult = (LogTailResult) obj;
        return this.lines.equals(logTailResult.lines) && this.mappedWorker.equals(logTailResult.mappedWorker) && this.mappedImages.equals(logTailResult.mappedImages) && this.changed == logTailResult.changed && this.bytesRead == logTailResult.bytesRead;
    }

    public final int hashCode() {
        return Long.hashCode(this.bytesRead) + ObjectListKt$$ExternalSyntheticOutline0.m((this.mappedImages.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.lines.hashCode() * 31, 31, this.mappedWorker)) * 31, 31, this.changed);
    }

    public final String toString() {
        return "LogTailResult(lines=" + this.lines + ", mappedWorker=" + this.mappedWorker + ", mappedImages=" + this.mappedImages + ", changed=" + this.changed + ", bytesRead=" + this.bytesRead + ")";
    }
}
