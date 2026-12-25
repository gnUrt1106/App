package com.xuannguyen.cmtoppo.ui;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.Screen;
import com.xuannguyen.cmtoppo.UiText;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class DownloadStepSlice {
    public boolean busy;
    public boolean canPrepareRom;
    public boolean capacityGuard;
    public boolean copiesDevice;
    public boolean devicePolicy;
    public long downloadBytes;
    public long downloadBytesPerSecond;
    public UiText downloadDisplayText;
    public long downloadDone;
    public boolean downloadPending;
    public String downloadStage;
    public long downloadTotal;
    public boolean downloadsEnabled;
    public boolean editable;
    public Long importBytes;
    public String importName;
    public boolean isIntl;
    public boolean localPreparation;
    public boolean oemEngine;
    public Long offerAmount;
    public String offerCurrency;
    public int prepStage;
    public String profileId;
    public float progress;
    public Screen screen;
    public boolean simUpgrade;
    public boolean usesUeFlowUi;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadStepSlice)) {
            return false;
        }
        DownloadStepSlice downloadStepSlice = (DownloadStepSlice) obj;
        return Intrinsics.areEqual(this.profileId, downloadStepSlice.profileId) && this.localPreparation == downloadStepSlice.localPreparation && this.oemEngine == downloadStepSlice.oemEngine && this.devicePolicy == downloadStepSlice.devicePolicy && this.capacityGuard == downloadStepSlice.capacityGuard && this.simUpgrade == downloadStepSlice.simUpgrade && this.copiesDevice == downloadStepSlice.copiesDevice && this.usesUeFlowUi == downloadStepSlice.usesUeFlowUi && this.screen == downloadStepSlice.screen && this.editable == downloadStepSlice.editable && this.canPrepareRom == downloadStepSlice.canPrepareRom && this.downloadsEnabled == downloadStepSlice.downloadsEnabled && this.downloadBytes == downloadStepSlice.downloadBytes && this.busy == downloadStepSlice.busy && Intrinsics.areEqual(this.importName, downloadStepSlice.importName) && Intrinsics.areEqual(this.importBytes, downloadStepSlice.importBytes) && this.prepStage == downloadStepSlice.prepStage && Float.compare(this.progress, downloadStepSlice.progress) == 0 && this.downloadPending == downloadStepSlice.downloadPending && this.downloadStage.equals(downloadStepSlice.downloadStage) && Intrinsics.areEqual(this.downloadDisplayText, downloadStepSlice.downloadDisplayText) && this.downloadBytesPerSecond == downloadStepSlice.downloadBytesPerSecond && this.downloadDone == downloadStepSlice.downloadDone && this.downloadTotal == downloadStepSlice.downloadTotal && Intrinsics.areEqual(this.offerAmount, downloadStepSlice.offerAmount) && this.offerCurrency.equals(downloadStepSlice.offerCurrency) && this.isIntl == downloadStepSlice.isIntl;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.downloadBytes, ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m((this.screen.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.profileId.hashCode() * 31, 31, this.localPreparation), 31, this.oemEngine), 31, this.devicePolicy), 31, this.capacityGuard), 31, this.simUpgrade), 31, this.copiesDevice), 31, this.usesUeFlowUi)) * 31, 31, this.editable), 31, this.canPrepareRom), 31, this.downloadsEnabled), 31), 31, this.busy), 31, this.importName);
        Long l = this.importBytes;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.progress, ObjectListKt$$ExternalSyntheticOutline0.m(this.prepStage, (iM + (l == null ? 0 : l.hashCode())) * 31, 31), 31), 31, this.downloadPending), 31, this.downloadStage);
        UiText uiText = this.downloadDisplayText;
        int iM3 = ObjectListKt$$ExternalSyntheticOutline0.m(this.downloadTotal, ObjectListKt$$ExternalSyntheticOutline0.m(this.downloadDone, ObjectListKt$$ExternalSyntheticOutline0.m(this.downloadBytesPerSecond, (iM2 + (uiText == null ? 0 : uiText.hashCode())) * 31, 31), 31), 31);
        Long l2 = this.offerAmount;
        return Boolean.hashCode(this.isIntl) + ObjectListKt$$ExternalSyntheticOutline0.m((iM3 + (l2 != null ? l2.hashCode() : 0)) * 31, 31, this.offerCurrency);
    }

    public final String toString() {
        String str = this.profileId;
        boolean z = this.localPreparation;
        boolean z2 = this.oemEngine;
        boolean z3 = this.devicePolicy;
        boolean z4 = this.capacityGuard;
        boolean z5 = this.simUpgrade;
        boolean z6 = this.copiesDevice;
        boolean z7 = this.usesUeFlowUi;
        Screen screen = this.screen;
        boolean z8 = this.editable;
        boolean z9 = this.canPrepareRom;
        boolean z10 = this.downloadsEnabled;
        long j = this.downloadBytes;
        boolean z11 = this.busy;
        String str2 = this.importName;
        Long l = this.importBytes;
        int i = this.prepStage;
        float f = this.progress;
        boolean z12 = this.downloadPending;
        String str3 = this.downloadStage;
        UiText uiText = this.downloadDisplayText;
        long j2 = this.downloadBytesPerSecond;
        long j3 = this.downloadDone;
        long j4 = this.downloadTotal;
        Long l2 = this.offerAmount;
        String str4 = this.offerCurrency;
        boolean z13 = this.isIntl;
        StringBuilder sb = new StringBuilder("DownloadStepSlice(profileId=");
        sb.append(str);
        sb.append(", localPreparation=");
        sb.append(z);
        sb.append(", oemEngine=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, z2, ", devicePolicy=", z3, ", capacityGuard=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, z4, ", simUpgrade=", z5, ", copiesDevice=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, z6, ", usesUeFlowUi=", z7, ", screen=");
        sb.append(screen);
        sb.append(", editable=");
        sb.append(z8);
        sb.append(", canPrepareRom=");
        ErrorCode$EnumUnboxingLocalUtility.m(sb, z9, ", downloadsEnabled=", z10, ", downloadBytes=");
        sb.append(j);
        sb.append(", busy=");
        sb.append(z11);
        sb.append(", importName=");
        sb.append(str2);
        sb.append(", importBytes=");
        sb.append(l);
        sb.append(", prepStage=");
        sb.append(i);
        sb.append(", progress=");
        sb.append(f);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", downloadPending=", z12, ", downloadStage=", str3);
        sb.append(", downloadDisplayText=");
        sb.append(uiText);
        sb.append(", downloadBytesPerSecond=");
        sb.append(j2);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", downloadDone=", j3, ", downloadTotal=");
        sb.append(j4);
        sb.append(", offerAmount=");
        sb.append(l2);
        ErrorCode$EnumUnboxingLocalUtility.m(sb, ", offerCurrency=", str4, ", isIntl=", z13);
        sb.append(")");
        return sb.toString();
    }
}
