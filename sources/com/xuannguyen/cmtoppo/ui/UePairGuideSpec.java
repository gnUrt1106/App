package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.devsync.app.R;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UePairGuideSpec {
    public final int s1Body;
    public final int s1Title;
    public final int s2Body;
    public final int s2Title;
    public final int s3Body;
    public final boolean showColorOsPhotos;
    public final int splitSub;

    public UePairGuideSpec(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.splitSub = i;
        this.s1Title = i2;
        this.s1Body = i3;
        this.s2Title = i4;
        this.s2Body = i5;
        this.s3Body = i6;
        this.showColorOsPhotos = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UePairGuideSpec)) {
            return false;
        }
        UePairGuideSpec uePairGuideSpec = (UePairGuideSpec) obj;
        return this.splitSub == uePairGuideSpec.splitSub && this.s1Title == uePairGuideSpec.s1Title && this.s1Body == uePairGuideSpec.s1Body && this.s2Title == uePairGuideSpec.s2Title && this.s2Body == uePairGuideSpec.s2Body && this.s3Body == uePairGuideSpec.s3Body && this.showColorOsPhotos == uePairGuideSpec.showColorOsPhotos;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showColorOsPhotos) + ObjectListKt$$ExternalSyntheticOutline0.m(this.s3Body, ObjectListKt$$ExternalSyntheticOutline0.m(R.string.ue_conn_pair_s3_title, ObjectListKt$$ExternalSyntheticOutline0.m(this.s2Body, ObjectListKt$$ExternalSyntheticOutline0.m(this.s2Title, ObjectListKt$$ExternalSyntheticOutline0.m(this.s1Body, ObjectListKt$$ExternalSyntheticOutline0.m(this.s1Title, Integer.hashCode(this.splitSub) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("UePairGuideSpec(splitSub=", this.splitSub, ", s1Title=", this.s1Title, ", s1Body=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM, this.s1Body, ", s2Title=", this.s2Title, ", s2Body=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM, this.s2Body, ", s3Title=", R.string.ue_conn_pair_s3_title, ", s3Body=");
        sbM.append(this.s3Body);
        sbM.append(", showColorOsPhotos=");
        sbM.append(this.showColorOsPhotos);
        sbM.append(")");
        return sbM.toString();
    }
}
