package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoStagedRestoreArtifacts {
    public boolean hasCalibrat19;
    public boolean hasCnPreloadMeta;
    public boolean hasPreloadCommon;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoStagedRestoreArtifacts)) {
            return false;
        }
        VivoStagedRestoreArtifacts vivoStagedRestoreArtifacts = (VivoStagedRestoreArtifacts) obj;
        return this.hasPreloadCommon == vivoStagedRestoreArtifacts.hasPreloadCommon && this.hasCnPreloadMeta == vivoStagedRestoreArtifacts.hasCnPreloadMeta && this.hasCalibrat19 == vivoStagedRestoreArtifacts.hasCalibrat19;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasCalibrat19) + ObjectListKt$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.hasPreloadCommon) * 31, 31, this.hasCnPreloadMeta);
    }

    public final String toString() {
        boolean z = this.hasPreloadCommon;
        boolean z2 = this.hasCnPreloadMeta;
        boolean z3 = this.hasCalibrat19;
        StringBuilder sb = new StringBuilder("VivoStagedRestoreArtifacts(hasPreloadCommon=");
        sb.append(z);
        sb.append(", hasCnPreloadMeta=");
        sb.append(z2);
        sb.append(", hasCalibrat19=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sb, z3, ")");
    }
}
