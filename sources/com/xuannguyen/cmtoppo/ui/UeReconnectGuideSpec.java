package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.devsync.app.R;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class UeReconnectGuideSpec {
    public final int s1Body;
    public final int s1Title;
    public final int s2Body;
    public final boolean showColorOsPhotos;
    public final int title;

    public UeReconnectGuideSpec(boolean z, int i, int i2, int i3, int i4) {
        this.title = i;
        this.s1Title = i2;
        this.s1Body = i3;
        this.s2Body = i4;
        this.showColorOsPhotos = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UeReconnectGuideSpec)) {
            return false;
        }
        UeReconnectGuideSpec ueReconnectGuideSpec = (UeReconnectGuideSpec) obj;
        return this.title == ueReconnectGuideSpec.title && this.s1Title == ueReconnectGuideSpec.s1Title && this.s1Body == ueReconnectGuideSpec.s1Body && this.s2Body == ueReconnectGuideSpec.s2Body && this.showColorOsPhotos == ueReconnectGuideSpec.showColorOsPhotos;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showColorOsPhotos) + ObjectListKt$$ExternalSyntheticOutline0.m(this.s2Body, ObjectListKt$$ExternalSyntheticOutline0.m(R.string.ue_conn_reconnect_s2_title, ObjectListKt$$ExternalSyntheticOutline0.m(this.s1Body, ObjectListKt$$ExternalSyntheticOutline0.m(this.s1Title, Integer.hashCode(this.title) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = ObjectListKt$$ExternalSyntheticOutline0.m("UeReconnectGuideSpec(title=", this.title, ", s1Title=", this.s1Title, ", s1Body=");
        ErrorCode$EnumUnboxingLocalUtility.m(sbM, this.s1Body, ", s2Title=", R.string.ue_conn_reconnect_s2_title, ", s2Body=");
        sbM.append(this.s2Body);
        sbM.append(", showColorOsPhotos=");
        sbM.append(this.showColorOsPhotos);
        sbM.append(")");
        return sbM.toString();
    }
}
