package com.xuannguyen.cmtoppo.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeKernelMismatch {
    public final boolean isFamilyMismatch;
    public final UeKernelMismatchKind kind;
    public final String suggestedMaxVersion;
    public final String suggestedMinVersion;

    public /* synthetic */ UeKernelMismatch(UeKernelMismatchKind ueKernelMismatchKind, String str, String str2, int i) {
        this(ueKernelMismatchKind, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UeKernelMismatch)) {
            return false;
        }
        UeKernelMismatch ueKernelMismatch = (UeKernelMismatch) obj;
        return this.kind == ueKernelMismatch.kind && Intrinsics.areEqual(this.suggestedMinVersion, ueKernelMismatch.suggestedMinVersion) && Intrinsics.areEqual(this.suggestedMaxVersion, ueKernelMismatch.suggestedMaxVersion) && this.isFamilyMismatch == ueKernelMismatch.isFamilyMismatch;
    }

    public final int hashCode() {
        int iHashCode = this.kind.hashCode() * 31;
        String str = this.suggestedMinVersion;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.suggestedMaxVersion;
        return Boolean.hashCode(this.isFamilyMismatch) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "UeKernelMismatch(kind=" + this.kind + ", suggestedMinVersion=" + this.suggestedMinVersion + ", suggestedMaxVersion=" + this.suggestedMaxVersion + ", isFamilyMismatch=" + this.isFamilyMismatch + ")";
    }

    public UeKernelMismatch(UeKernelMismatchKind ueKernelMismatchKind, String str, String str2, boolean z) {
        this.kind = ueKernelMismatchKind;
        this.suggestedMinVersion = str;
        this.suggestedMaxVersion = str2;
        this.isFamilyMismatch = z;
    }
}
