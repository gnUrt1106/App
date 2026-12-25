package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoOfficialDynAssetSpec {
    public final String assetPath;
    public final String expectedDynVersion;
    public final String expectedSha256;

    public VivoOfficialDynAssetSpec(String str, String str2, String str3) {
        this.assetPath = str;
        this.expectedSha256 = str2;
        this.expectedDynVersion = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VivoOfficialDynAssetSpec)) {
            return false;
        }
        VivoOfficialDynAssetSpec vivoOfficialDynAssetSpec = (VivoOfficialDynAssetSpec) obj;
        return this.assetPath.equals(vivoOfficialDynAssetSpec.assetPath) && this.expectedSha256.equals(vivoOfficialDynAssetSpec.expectedSha256) && this.expectedDynVersion.equals(vivoOfficialDynAssetSpec.expectedDynVersion);
    }

    public final int hashCode() {
        return ((this.expectedDynVersion.hashCode() + ((((this.expectedSha256.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(348160L, ObjectListKt$$ExternalSyntheticOutline0.m(1649664389, 31, this.assetPath), 31)) * 31) - 1112318967) * 31)) * 31) + 2407815;
    }

    public final String toString() {
        return ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m3m("VivoOfficialDynAssetSpec(deviceId=vivo_x300_ultra, assetPath=", this.assetPath, ", expectedBytes=348160, expectedSha256=", this.expectedSha256, ", avbPubkeySha1=5722d220599ab92e24a860dfe83ce191fb0271f7, expectedDynVersion="), this.expectedDynVersion, ", expectedDynName=NULL)");
    }
}
