package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfPromptOptionUi {
    public final boolean grantsVoiceCallTest;
    public final String id;
    public final String labelVi;
    public final boolean resolvesVerifyPass;

    public /* synthetic */ VivoRfPromptOptionUi(String str, int i, String str2) {
        this(str, str2, (i & 4) == 0, (i & 8) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoRfPromptOptionUi)) {
            return false;
        }
        VivoRfPromptOptionUi vivoRfPromptOptionUi = (VivoRfPromptOptionUi) obj;
        return Intrinsics.areEqual(this.id, vivoRfPromptOptionUi.id) && Intrinsics.areEqual(this.labelVi, vivoRfPromptOptionUi.labelVi) && this.grantsVoiceCallTest == vivoRfPromptOptionUi.grantsVoiceCallTest && this.resolvesVerifyPass == vivoRfPromptOptionUi.resolvesVerifyPass;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.resolvesVerifyPass) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.labelVi), 31, this.grantsVoiceCallTest);
    }

    public final String toString() {
        StringBuilder sbM3m = ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoRfPromptOptionUi(id=", this.id, ", labelVi=", this.labelVi, ", grantsVoiceCallTest=");
        sbM3m.append(this.grantsVoiceCallTest);
        sbM3m.append(", resolvesVerifyPass=");
        sbM3m.append(this.resolvesVerifyPass);
        sbM3m.append(")");
        return sbM3m.toString();
    }

    public VivoRfPromptOptionUi(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.labelVi = str2;
        this.grantsVoiceCallTest = z;
        this.resolvesVerifyPass = z2;
    }
}
