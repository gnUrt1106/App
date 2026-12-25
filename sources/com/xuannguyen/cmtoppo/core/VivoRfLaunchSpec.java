package com.xuannguyen.cmtoppo.core;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import com.xuannguyen.cmtoppo.MainViewModel$$ExternalSyntheticLambda4;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class VivoRfLaunchSpec {
    public String activeWireMode;
    public File appFilesDir;
    public VivoSignedRfRecipeBundle armedRecipe;
    public VivoVerifiedBomsBundle cachedRfVerifiedProfiles;
    public MainViewModel$$ExternalSyntheticLambda4 currentAiDiagId;
    public MainViewModel$$ExternalSyntheticLambda4 currentAppliedRev;
    public MainViewModel$$ExternalSyntheticLambda4 currentInstallPercent;
    public RfMode effectiveSelectedMode;
    public MainViewModel$$ExternalSyntheticLambda4 pollUserReplyCommand;
    public String userSymptom;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VivoRfLaunchSpec) {
            VivoRfLaunchSpec vivoRfLaunchSpec = (VivoRfLaunchSpec) obj;
            return this.effectiveSelectedMode == vivoRfLaunchSpec.effectiveSelectedMode && this.activeWireMode.equals(vivoRfLaunchSpec.activeWireMode) && Intrinsics.areEqual(this.armedRecipe, vivoRfLaunchSpec.armedRecipe) && this.appFilesDir.equals(vivoRfLaunchSpec.appFilesDir) && Intrinsics.areEqual(this.cachedRfVerifiedProfiles, vivoRfLaunchSpec.cachedRfVerifiedProfiles) && this.userSymptom.equals(vivoRfLaunchSpec.userSymptom) && this.currentInstallPercent == vivoRfLaunchSpec.currentInstallPercent && this.currentAiDiagId == vivoRfLaunchSpec.currentAiDiagId && this.currentAppliedRev == vivoRfLaunchSpec.currentAppliedRev && this.pollUserReplyCommand == vivoRfLaunchSpec.pollUserReplyCommand;
        }
        return false;
    }

    public final int hashCode() {
        int iM = ObjectListKt$$ExternalSyntheticOutline0.m(this.effectiveSelectedMode.hashCode() * 31, 31, this.activeWireMode);
        VivoSignedRfRecipeBundle vivoSignedRfRecipeBundle = this.armedRecipe;
        int iHashCode = (this.appFilesDir.hashCode() + ((iM + (vivoSignedRfRecipeBundle == null ? 0 : vivoSignedRfRecipeBundle.hashCode())) * 31)) * 31;
        VivoVerifiedBomsBundle vivoVerifiedBomsBundle = this.cachedRfVerifiedProfiles;
        return this.pollUserReplyCommand.hashCode() + ((this.currentAppliedRev.hashCode() + ((this.currentAiDiagId.hashCode() + ((this.currentInstallPercent.hashCode() + ObjectListKt$$ExternalSyntheticOutline0.m((iHashCode + (vivoVerifiedBomsBundle != null ? vivoVerifiedBomsBundle.hashCode() : 0)) * 31, 31, this.userSymptom)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VivoRfLaunchSpec(effectiveSelectedMode=" + this.effectiveSelectedMode + ", activeWireMode=" + this.activeWireMode + ", armedRecipe=" + this.armedRecipe + ", appFilesDir=" + this.appFilesDir + ", cachedRfVerifiedProfiles=" + this.cachedRfVerifiedProfiles + ", userSymptom=" + this.userSymptom + ", currentInstallPercent=" + this.currentInstallPercent + ", currentAiDiagId=" + this.currentAiDiagId + ", currentAppliedRev=" + this.currentAppliedRev + ", pollUserReplyCommand=" + this.pollUserReplyCommand + ")";
    }
}
