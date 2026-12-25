package com.xuannguyen.cmtoppo;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class Check {
    public final UiText detail;
    public final CheckKind kind;
    public final boolean ok;
    public final boolean pending;

    public Check(CheckKind checkKind, boolean z, UiText uiText, boolean z2) {
        this.kind = checkKind;
        this.ok = z;
        this.detail = uiText;
        this.pending = z2;
    }

    public static Check copy$default(Check check, boolean z, UiText uiText, int i) {
        CheckKind checkKind = check.kind;
        if ((i & 4) != 0) {
            uiText = check.detail;
        }
        boolean z2 = check.pending;
        checkKind.getClass();
        uiText.getClass();
        return new Check(checkKind, z, uiText, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Check)) {
            return false;
        }
        Check check = (Check) obj;
        return this.kind == check.kind && this.ok == check.ok && Intrinsics.areEqual(this.detail, check.detail) && this.pending == check.pending;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.pending) + ((this.detail.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.kind.hashCode() * 31, 31, this.ok)) * 31);
    }

    public final String toString() {
        return "Check(kind=" + this.kind + ", ok=" + this.ok + ", detail=" + this.detail + ", pending=" + this.pending + ")";
    }
}
