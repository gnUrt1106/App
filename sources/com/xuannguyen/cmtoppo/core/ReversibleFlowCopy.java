package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class ReversibleFlowCopy {
    public final int actionStartRes;
    public final int awaitRebootBodyRes;
    public final int awaitRebootTitleRes;
    public final int bootedBodyRes;
    public final int bootedTitleRes;
    public final int confirmDescRes;
    public final int confirmMethodKeepRes;
    public final FlowDirection direction;
    public final int doneHeroRes;
    public final int preparePillRes;
    public final int stage1SubRes;
    public final int stage1TitleRes;

    public ReversibleFlowCopy(FlowDirection flowDirection, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.direction = flowDirection;
        this.preparePillRes = i;
        this.confirmDescRes = i2;
        this.confirmMethodKeepRes = i3;
        this.actionStartRes = i4;
        this.stage1TitleRes = i5;
        this.stage1SubRes = i6;
        this.doneHeroRes = i7;
        this.awaitRebootTitleRes = i8;
        this.awaitRebootBodyRes = i9;
        this.bootedTitleRes = i10;
        this.bootedBodyRes = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReversibleFlowCopy)) {
            return false;
        }
        ReversibleFlowCopy reversibleFlowCopy = (ReversibleFlowCopy) obj;
        return this.direction == reversibleFlowCopy.direction && this.preparePillRes == reversibleFlowCopy.preparePillRes && this.confirmDescRes == reversibleFlowCopy.confirmDescRes && this.confirmMethodKeepRes == reversibleFlowCopy.confirmMethodKeepRes && this.actionStartRes == reversibleFlowCopy.actionStartRes && this.stage1TitleRes == reversibleFlowCopy.stage1TitleRes && this.stage1SubRes == reversibleFlowCopy.stage1SubRes && this.doneHeroRes == reversibleFlowCopy.doneHeroRes && this.awaitRebootTitleRes == reversibleFlowCopy.awaitRebootTitleRes && this.awaitRebootBodyRes == reversibleFlowCopy.awaitRebootBodyRes && this.bootedTitleRes == reversibleFlowCopy.bootedTitleRes && this.bootedBodyRes == reversibleFlowCopy.bootedBodyRes;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bootedBodyRes) + ObjectListKt$$ExternalSyntheticOutline0.m(this.bootedTitleRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.awaitRebootBodyRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.awaitRebootTitleRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.doneHeroRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.stage1SubRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.stage1TitleRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.actionStartRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.confirmMethodKeepRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.confirmDescRes, ObjectListKt$$ExternalSyntheticOutline0.m(this.preparePillRes, this.direction.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReversibleFlowCopy(direction=");
        sb.append(this.direction);
        sb.append(", preparePillRes=");
        sb.append(this.preparePillRes);
        sb.append(", confirmDescRes=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.confirmDescRes, ", confirmMethodKeepRes=", this.confirmMethodKeepRes, ", actionStartRes=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.actionStartRes, ", stage1TitleRes=", this.stage1TitleRes, ", stage1SubRes=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.stage1SubRes, ", doneHeroRes=", this.doneHeroRes, ", awaitRebootTitleRes=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, this.awaitRebootTitleRes, ", awaitRebootBodyRes=", this.awaitRebootBodyRes, ", bootedTitleRes=");
        sb.append(this.bootedTitleRes);
        sb.append(", bootedBodyRes=");
        sb.append(this.bootedBodyRes);
        sb.append(")");
        return sb.toString();
    }
}
