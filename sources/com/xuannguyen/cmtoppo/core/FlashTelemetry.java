package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.UiText;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashTelemetry {
    public final boolean clearFlashTiming;
    public final long flashStartedAtMs;
    public final int flashStep;
    public final int imagesDone;
    public final String phase;
    public final Float phaseProgress;
    public final List phaseRemaining;
    public final float progress;
    public final UiText progressDetail;
    public final UiText statusText;
    public final Long totalRemaining;
    public final Integer ueInstallPercent;

    public FlashTelemetry(String str, int i, float f, Float f2, Integer num, UiText uiText, UiText uiText2, int i2, List list, Long l, long j, boolean z) {
        uiText.getClass();
        this.phase = str;
        this.flashStep = i;
        this.progress = f;
        this.phaseProgress = f2;
        this.ueInstallPercent = num;
        this.statusText = uiText;
        this.progressDetail = uiText2;
        this.imagesDone = i2;
        this.phaseRemaining = list;
        this.totalRemaining = l;
        this.flashStartedAtMs = j;
        this.clearFlashTiming = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashTelemetry)) {
            return false;
        }
        FlashTelemetry flashTelemetry = (FlashTelemetry) obj;
        return this.phase.equals(flashTelemetry.phase) && this.flashStep == flashTelemetry.flashStep && Float.compare(this.progress, flashTelemetry.progress) == 0 && Intrinsics.areEqual(this.phaseProgress, flashTelemetry.phaseProgress) && Intrinsics.areEqual(this.ueInstallPercent, flashTelemetry.ueInstallPercent) && Intrinsics.areEqual(this.statusText, flashTelemetry.statusText) && this.progressDetail.equals(flashTelemetry.progressDetail) && this.imagesDone == flashTelemetry.imagesDone && this.phaseRemaining.equals(flashTelemetry.phaseRemaining) && Intrinsics.areEqual(this.totalRemaining, flashTelemetry.totalRemaining) && this.flashStartedAtMs == flashTelemetry.flashStartedAtMs && this.clearFlashTiming == flashTelemetry.clearFlashTiming;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.progress, ObjectListKt$$ExternalSyntheticOutline0.m(this.flashStep, this.phase.hashCode() * 31, 31), 31);
        Float f = this.phaseProgress;
        int iHashCode = (iM + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.ueInstallPercent;
        int iM2 = ObjectListKt$$ExternalSyntheticOutline0.m(this.phaseRemaining, ObjectListKt$$ExternalSyntheticOutline0.m(this.imagesDone, (this.progressDetail.hashCode() + ((this.statusText.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31, 31), 31);
        Long l = this.totalRemaining;
        return Boolean.hashCode(this.clearFlashTiming) + ObjectListKt$$ExternalSyntheticOutline0.m(this.flashStartedAtMs, (iM2 + (l != null ? l.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "FlashTelemetry(phase=" + this.phase + ", flashStep=" + this.flashStep + ", progress=" + this.progress + ", phaseProgress=" + this.phaseProgress + ", ueInstallPercent=" + this.ueInstallPercent + ", statusText=" + this.statusText + ", progressDetail=" + this.progressDetail + ", imagesDone=" + this.imagesDone + ", phaseRemaining=" + this.phaseRemaining + ", totalRemaining=" + this.totalRemaining + ", flashStartedAtMs=" + this.flashStartedAtMs + ", clearFlashTiming=" + this.clearFlashTiming + ")";
    }
}
