package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoSessionLicenseProof {
    public String signatureB64;
    public String wire;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoSessionLicenseProof)) {
            return false;
        }
        VivoSessionLicenseProof vivoSessionLicenseProof = (VivoSessionLicenseProof) obj;
        return this.wire.equals(vivoSessionLicenseProof.wire) && this.signatureB64.equals(vivoSessionLicenseProof.signatureB64);
    }

    public final int hashCode() {
        return this.signatureB64.hashCode() + (this.wire.hashCode() * 31);
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m("VivoSessionLicenseProof(wire=", this.wire, ", signatureB64=", this.signatureB64, ")");
    }
}
