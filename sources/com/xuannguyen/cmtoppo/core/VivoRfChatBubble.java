package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfChatBubble {
    public final String role;
    public final int round;
    public final String textVi;

    public VivoRfChatBubble(String str, int i, String str2) {
        str.getClass();
        str2.getClass();
        this.role = str;
        this.textVi = str2;
        this.round = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfChatBubble)) {
            return false;
        }
        VivoRfChatBubble vivoRfChatBubble = (VivoRfChatBubble) obj;
        return Intrinsics.areEqual(this.role, vivoRfChatBubble.role) && Intrinsics.areEqual(this.textVi, vivoRfChatBubble.textVi) && this.round == vivoRfChatBubble.round;
    }

    public final int hashCode() {
        return Integer.hashCode(this.round) + ObjectListKt$$ExternalSyntheticOutline0.m(this.role.hashCode() * 31, 31, this.textVi);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoRfChatBubble(role=", this.role, ", textVi=", this.textVi, ", round=");
        sbM3m.append(this.round);
        sbM3m.append(")");
        return sbM3m.toString();
    }
}
