package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.devsync.app.R;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeDevGuideSpec {
    public final int s1Body;
    public final int s1Title;
    public final int s2Body;
    public final int s2Title;
    public final boolean showColorOsPhotos;

    public UeDevGuideSpec(boolean z, int i, int i2, int i3, int i4) {
        this.s1Title = i;
        this.s1Body = i2;
        this.s2Title = i3;
        this.s2Body = i4;
        this.showColorOsPhotos = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UeDevGuideSpec)) {
            return false;
        }
        UeDevGuideSpec ueDevGuideSpec = (UeDevGuideSpec) obj;
        return this.s1Title == ueDevGuideSpec.s1Title && this.s1Body == ueDevGuideSpec.s1Body && this.s2Title == ueDevGuideSpec.s2Title && this.s2Body == ueDevGuideSpec.s2Body && this.showColorOsPhotos == ueDevGuideSpec.showColorOsPhotos;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showColorOsPhotos) + ObjectListKt$$ExternalSyntheticOutline0.m(R.string.ue_conn_dev_s3_body, ObjectListKt$$ExternalSyntheticOutline0.m(R.string.ue_conn_dev_s3_title, ObjectListKt$$ExternalSyntheticOutline0.m(this.s2Body, ObjectListKt$$ExternalSyntheticOutline0.m(this.s2Title, ObjectListKt$$ExternalSyntheticOutline0.m(this.s1Body, Integer.hashCode(this.s1Title) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("UeDevGuideSpec(s1Title=", this.s1Title, ", s1Body=", this.s1Body, ", s2Title=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM, this.s2Title, ", s2Body=", this.s2Body, ", s3Title=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM, R.string.ue_conn_dev_s3_title, ", s3Body=", R.string.ue_conn_dev_s3_body, ", showColorOsPhotos=");
        return ObjectListKt$$ExternalSyntheticOutline0.m(sbM, this.showColorOsPhotos, ")");
    }
}
