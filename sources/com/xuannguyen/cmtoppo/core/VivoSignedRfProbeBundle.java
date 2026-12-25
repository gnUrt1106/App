package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoSignedRfProbeBundle {
    public int count;
    public long expiresAt;
    public String noteVi;
    public String probeId;
    public byte[] signature;
    public int step;
    public String wire;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoSignedRfProbeBundle)) {
            return false;
        }
        VivoSignedRfProbeBundle vivoSignedRfProbeBundle = (VivoSignedRfProbeBundle) obj;
        return this.probeId.equals(vivoSignedRfProbeBundle.probeId) && this.step == vivoSignedRfProbeBundle.step && this.noteVi.equals(vivoSignedRfProbeBundle.noteVi) && this.count == vivoSignedRfProbeBundle.count && this.wire.equals(vivoSignedRfProbeBundle.wire) && this.signature.equals(vivoSignedRfProbeBundle.signature) && this.expiresAt == vivoSignedRfProbeBundle.expiresAt;
    }

    public final int hashCode() {
        return Long.hashCode(this.expiresAt) + ((Arrays.hashCode(this.signature) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.count, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.step, this.probeId.hashCode() * 31, 31), 31, this.noteVi), 31), 31, this.wire)) * 31);
    }

    public final String toString() {
        String str = this.probeId;
        int i = this.step;
        String str2 = this.noteVi;
        int i2 = this.count;
        String str3 = this.wire;
        String string = Arrays.toString(this.signature);
        long j = this.expiresAt;
        StringBuilder sb = new StringBuilder("VivoSignedRfProbeBundle(probeId=");
        sb.append(str);
        sb.append(", step=");
        sb.append(i);
        sb.append(", noteVi=");
        sb.append(str2);
        sb.append(", count=");
        sb.append(i2);
        sb.append(", wire=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, str3, ", signature=", string, ", expiresAt=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }
}
