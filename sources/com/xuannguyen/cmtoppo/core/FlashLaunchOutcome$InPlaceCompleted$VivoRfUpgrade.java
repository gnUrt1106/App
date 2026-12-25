package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade implements FlashLaunchOutcome {
    public final String activeRfMode;
    public final VivoGnssQuickFixResult autoGnss;
    public final File localOriginFile;
    public final VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed outcome;

    public FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade(VivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed, String str, File file, VivoGnssQuickFixResult vivoGnssQuickFixResult) {
        str.getClass();
        file.getClass();
        this.outcome = vivoFlashOrchestrator$RfUpgradeLaunchOutcome$Completed;
        this.activeRfMode = str;
        this.localOriginFile = file;
        this.autoGnss = vivoGnssQuickFixResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade)) {
            return false;
        }
        FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade flashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade = (FlashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade) obj;
        return this.outcome.equals(flashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade.outcome) && Intrinsics.areEqual(this.activeRfMode, flashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade.activeRfMode) && Intrinsics.areEqual(this.localOriginFile, flashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade.localOriginFile) && Intrinsics.areEqual(this.autoGnss, flashLaunchOutcome$InPlaceCompleted$VivoRfUpgrade.autoGnss);
    }

    public final int hashCode() {
        int iHashCode = (this.localOriginFile.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m(this.outcome.hashCode() * 31, 31, this.activeRfMode)) * 31;
        VivoGnssQuickFixResult vivoGnssQuickFixResult = this.autoGnss;
        return iHashCode + (vivoGnssQuickFixResult == null ? 0 : vivoGnssQuickFixResult.hashCode());
    }

    public final String toString() {
        return "VivoRfUpgrade(outcome=" + this.outcome + ", activeRfMode=" + this.activeRfMode + ", localOriginFile=" + this.localOriginFile + ", autoGnss=" + this.autoGnss + ")";
    }
}
