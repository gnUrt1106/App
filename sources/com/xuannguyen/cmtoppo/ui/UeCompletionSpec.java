package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeCompletionSpec {
    public final int bodyRes;
    public final Integer noFormatRes;
    public final boolean supportBox;
    public final String tag;
    public final Integer titleRes;

    public UeCompletionSpec(String str, Integer num, int i, Integer num2, int i2) {
        num2 = (i2 & 8) != 0 ? null : num2;
        boolean z = (i2 & 16) == 0;
        this.tag = str;
        this.titleRes = num;
        this.bodyRes = i;
        this.noFormatRes = num2;
        this.supportBox = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UeCompletionSpec)) {
            return false;
        }
        UeCompletionSpec ueCompletionSpec = (UeCompletionSpec) obj;
        return this.tag.equals(ueCompletionSpec.tag) && this.titleRes.equals(ueCompletionSpec.titleRes) && this.bodyRes == ueCompletionSpec.bodyRes && Intrinsics.areEqual(this.noFormatRes, ueCompletionSpec.noFormatRes) && this.supportBox == ueCompletionSpec.supportBox;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.bodyRes, (this.titleRes.hashCode() + (this.tag.hashCode() * 31)) * 31, 31);
        Integer num = this.noFormatRes;
        return Boolean.hashCode(this.supportBox) + ((iM + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UeCompletionSpec(tag=");
        sb.append(this.tag);
        sb.append(", titleRes=");
        sb.append(this.titleRes);
        sb.append(", bodyRes=");
        sb.append(this.bodyRes);
        sb.append(", noFormatRes=");
        sb.append(this.noFormatRes);
        sb.append(", supportBox=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.supportBox, ")");
    }
}
