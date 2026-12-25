package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class AppError {
    public ErrorSource source;
    public String step;
    public UiText text;
    public long time;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppError)) {
            return false;
        }
        AppError appError = (AppError) obj;
        return this.source == appError.source && Intrinsics.areEqual(this.text, appError.text) && Intrinsics.areEqual(this.step, appError.step) && this.time == appError.time;
    }

    public final int hashCode() {
        return Long.hashCode(this.time) + ObjectListKt$$ExternalSyntheticOutline0.m((this.text.hashCode() + (this.source.hashCode() * 31)) * 31, 31, this.step);
    }

    public final String toString() {
        return "AppError(source=" + this.source + ", text=" + this.text + ", step=" + this.step + ", time=" + this.time + ")";
    }
}
