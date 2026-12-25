package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoLauncherProbeState {
    public final boolean hasFileManagerShortcut;
    public final boolean hasMmsShortcut;
    public final boolean hasVAppstoreShortcut;
    public final boolean mmsInstalled;
    public final boolean providerDumpPresent;

    public VivoLauncherProbeState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.mmsInstalled = z;
        this.providerDumpPresent = z2;
        this.hasMmsShortcut = z3;
        this.hasVAppstoreShortcut = z4;
        this.hasFileManagerShortcut = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoLauncherProbeState)) {
            return false;
        }
        VivoLauncherProbeState vivoLauncherProbeState = (VivoLauncherProbeState) obj;
        return this.mmsInstalled == vivoLauncherProbeState.mmsInstalled && this.providerDumpPresent == vivoLauncherProbeState.providerDumpPresent && this.hasMmsShortcut == vivoLauncherProbeState.hasMmsShortcut && this.hasVAppstoreShortcut == vivoLauncherProbeState.hasVAppstoreShortcut && this.hasFileManagerShortcut == vivoLauncherProbeState.hasFileManagerShortcut;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasFileManagerShortcut) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.mmsInstalled) * 31, 31, this.providerDumpPresent), 31, this.hasMmsShortcut), 31, this.hasVAppstoreShortcut);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VivoLauncherProbeState(mmsInstalled=");
        sb.append(this.mmsInstalled);
        sb.append(", providerDumpPresent=");
        sb.append(this.providerDumpPresent);
        sb.append(", hasMmsShortcut=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.hasMmsShortcut, ", hasVAppstoreShortcut=", this.hasVAppstoreShortcut, ", hasFileManagerShortcut=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.hasFileManagerShortcut, ")");
    }

    public /* synthetic */ VivoLauncherProbeState() {
        this(false, false, false, false, false);
    }
}
