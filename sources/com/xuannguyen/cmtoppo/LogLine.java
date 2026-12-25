package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class LogLine {
    public final boolean advanced;
    public final UiText msg;
    public final String time;

    public LogLine(String str, UiText uiText, boolean z) {
        this.time = str;
        this.msg = uiText;
        this.advanced = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogLine)) {
            return false;
        }
        LogLine logLine = (LogLine) obj;
        return this.time.equals(logLine.time) && this.msg.equals(logLine.msg) && this.advanced == logLine.advanced;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.advanced) + ((this.msg.hashCode() + (this.time.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogLine(time=");
        sb.append(this.time);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", advanced=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.advanced, ")");
    }
}
